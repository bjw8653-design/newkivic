package com.thinkware.smarthud;

import android.os.Parcel;
import android.os.Parcelable;

public class NaviHUDLaneData implements Parcelable {
    public NaviHUDLaneData() {}
    protected NaviHUDLaneData(Parcel in) {}
    @Override public void writeToParcel(Parcel dest, int flags) {}
    @Override public int describeContents() { return 0; }
    public static final Creator<NaviHUDLaneData> CREATOR = new Creator<NaviHUDLaneData>() {
        @Override public NaviHUDLaneData createFromParcel(Parcel in) { return new NaviHUDLaneData(in); }
        @Override public NaviHUDLaneData[] newArray(int size) { return new NaviHUDLaneData[size]; }
    };
}
