package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDData implements Parcelable {
    public NaviHUDBasicData basicData = new NaviHUDBasicData();
    public NaviHUDTbtData currentTbt = new NaviHUDTbtData();
    public NaviHUDTbtData nextTbt = new NaviHUDTbtData();
    public NaviHUDSafeData safeData = new NaviHUDSafeData();
    public NaviHUDLaneData laneData = null;
    public NaviHUDHighwayData highwayData = null;

    public NaviHUDData() {}

    protected NaviHUDData(Parcel in) {
        this.basicData = in.readParcelable(NaviHUDBasicData.class.getClassLoader());
        this.currentTbt = in.readParcelable(NaviHUDTbtData.class.getClassLoader());
        this.nextTbt = in.readParcelable(NaviHUDTbtData.class.getClassLoader());
        this.safeData = in.readParcelable(NaviHUDSafeData.class.getClassLoader());
        this.laneData = in.readParcelable(NaviHUDLaneData.class.getClassLoader());
        this.highwayData = in.readParcelable(NaviHUDHighwayData.class.getClassLoader());
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.basicData, flags);
        dest.writeParcelable(this.currentTbt, flags);
        dest.writeParcelable(this.nextTbt, flags);
        dest.writeParcelable(this.safeData, flags);
        dest.writeParcelable(this.laneData, flags);
        dest.writeParcelable(this.highwayData, flags);
    }

    @Override
    public int describeContents() { return 0; }

    public static final Creator<NaviHUDData> CREATOR = new Creator<NaviHUDData>() {
        @Override
        public NaviHUDData createFromParcel(Parcel in) { return new NaviHUDData(in); }
        @Override
        public NaviHUDData[] newArray(int size) { return new NaviHUDData[size]; }
    };
}
