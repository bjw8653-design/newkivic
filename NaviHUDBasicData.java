package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDBasicData implements Parcelable {
    public int naviDisplayStatus = 1;
    public int naviStatus = 1;
    public int gpsMode = 1;
    public byte isNight = 0;
    public byte isGps = 1;
    public double posLon = 0.0;
    public double posLat = 0.0;
    public int posSpeed = 0;
    public int posZoom = 0;
    public int posRoadSpeedLimit = 0;
    public String posRoadName = "";
    public String nextRoadName = "";
    public int totalDistance = 0;
    public long totalTime = 0L;

    public NaviHUDBasicData() {}

    protected NaviHUDBasicData(Parcel in) {
        this.naviDisplayStatus = in.readInt();
        this.naviStatus = in.readInt();
        this.gpsMode = in.readInt();
        this.isNight = in.readByte();
        this.isGps = in.readByte();
        this.posLon = in.readDouble();
        this.posLat = in.readDouble();
        this.posSpeed = in.readInt();
        this.posZoom = in.readInt();
        this.posRoadSpeedLimit = in.readInt();
        this.posRoadName = in.readString();
        this.nextRoadName = in.readString();
        this.totalDistance = in.readInt();
        this.totalTime = in.readLong();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.naviDisplayStatus);
        dest.writeInt(this.naviStatus);
        dest.writeInt(this.gpsMode);
        dest.writeByte(this.isNight);
        dest.writeByte(this.isGps);
        dest.writeDouble(this.posLon);
        dest.writeDouble(this.posLat);
        dest.writeInt(this.posSpeed);
        dest.writeInt(this.posZoom);
        dest.writeInt(this.posRoadSpeedLimit);
        dest.writeString(this.posRoadName);
        dest.writeString(this.nextRoadName);
        dest.writeInt(this.totalDistance);
        dest.writeLong(this.totalTime);
    }

    @Override
    public int describeContents() { return 0; }

    public static final Creator<NaviHUDBasicData> CREATOR = new Creator<NaviHUDBasicData>() {
        @Override
        public NaviHUDBasicData createFromParcel(Parcel in) { return new NaviHUDBasicData(in); }
        @Override
        public NaviHUDBasicData[] newArray(int size) { return new NaviHUDBasicData[size]; }
    };
}
