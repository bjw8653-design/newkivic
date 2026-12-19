package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDSafeData implements Parcelable {
    public byte isSafe = 0;
    public int safeCode = 0;
    public double safeLon = 0.0;
    public double safeLat = 0.0;
    public int safeDistance = 0;
    public int safeId = 0;
    public int safeSpeedLimit = 0;
    public byte isBlock = 0;
    public int blockDistance = 0;
    public int blockSpeed = 0;
    public int blockAvgSpeed = 0;
    public int blockTime = 0;
    public int blockType = 0;
    public double blockEndLon = 0.0;
    public double blockEndLat = 0.0;

    public NaviHUDSafeData() {}

    protected NaviHUDSafeData(Parcel in) {
        this.isSafe = in.readByte();
        this.safeCode = in.readInt();
        this.safeLon = in.readDouble();
        this.safeLat = in.readDouble();
        this.safeDistance = in.readInt();
        this.safeId = in.readInt();
        this.safeSpeedLimit = in.readInt();
        this.isBlock = in.readByte();
        this.blockDistance = in.readInt();
        this.blockSpeed = in.readInt();
        this.blockAvgSpeed = in.readInt();
        this.blockTime = in.readInt();
        this.blockType = in.readInt();
        this.blockEndLon = in.readDouble();
        this.blockEndLat = in.readDouble();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByte(this.isSafe);
        dest.writeInt(this.safeCode);
        dest.writeDouble(this.safeLon);
        dest.writeDouble(this.safeLat);
        dest.writeInt(this.safeDistance);
        dest.writeInt(this.safeId);
        dest.writeInt(this.safeSpeedLimit);
        dest.writeByte(this.isBlock);
        dest.writeInt(this.blockDistance);
        dest.writeInt(this.blockSpeed);
        dest.writeInt(this.blockAvgSpeed);
        dest.writeInt(this.blockTime);
        dest.writeInt(this.blockType);
        dest.writeDouble(this.blockEndLon);
        dest.writeDouble(this.blockEndLat);
    }

    @Override
    public int describeContents() { return 0; }

    public static final Creator<NaviHUDSafeData> CREATOR = new Creator<NaviHUDSafeData>() {
        @Override
        public NaviHUDSafeData createFromParcel(Parcel in) { return new NaviHUDSafeData(in); }
        @Override
        public NaviHUDSafeData[] newArray(int size) { return new NaviHUDSafeData[size]; }
    };
}
