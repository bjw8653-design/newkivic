package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDTbtData implements Parcelable {
    public double tbtLon = 0.0;
    public double tbtLat = 0.0;
    public int tbtDistance = 0;
    public int tbtTime = 0;
    public int tbtCode = 0;
    public int tollFee = 0;
    public String roadName = "";
    public String crossName = "";
    public String tbtName = "";

    public NaviHUDTbtData() {}

    protected NaviHUDTbtData(Parcel in) {
        this.tbtLon = in.readDouble();
        this.tbtLat = in.readDouble();
        this.tbtDistance = in.readInt();
        this.tbtTime = in.readInt();
        this.tbtCode = in.readInt();
        this.tollFee = in.readInt();
        this.roadName = in.readString();
        this.crossName = in.readString();
        this.tbtName = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeDouble(this.tbtLon);
        dest.writeDouble(this.tbtLat);
        dest.writeInt(this.tbtDistance);
        dest.writeInt(this.tbtTime);
        dest.writeInt(this.tbtCode);
        dest.writeInt(this.tollFee);
        dest.writeString(this.roadName);
        dest.writeString(this.crossName);
        dest.writeString(this.tbtName);
    }

    @Override
    public int describeContents() { return 0; }

    public static final Creator<NaviHUDTbtData> CREATOR = new Creator<NaviHUDTbtData>() {
        @Override
        public NaviHUDTbtData createFromParcel(Parcel in) { return new NaviHUDTbtData(in); }
        @Override
        public NaviHUDTbtData[] newArray(int size) { return new NaviHUDTbtData[size]; }
    };
}
