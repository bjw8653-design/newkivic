package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDHighwayData implements Parcelable {
    public NaviHUDHighwayData() {}
    protected NaviHUDHighwayData(Parcel in) {}
    @Override public void writeToParcel(Parcel dest, int flags) {}
    @Override public int describeContents() { return 0; }
    public static final Creator<NaviHUDHighwayData> CREATOR = new Creator<NaviHUDHighwayData>() {
        @Override public NaviHUDHighwayData createFromParcel(Parcel in) { return new NaviHUDHighwayData(in); }
        @Override public NaviHUDHighwayData[] newArray(int size) { return new NaviHUDHighwayData[size]; }
    };
}
