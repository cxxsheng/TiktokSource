package com.bytedance.im.core.client;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class IMSdkOptionsRetryConfig implements Parcelable {
    public static final Parcelable.Creator<IMSdkOptionsRetryConfig> CREATOR = new C445510HSg(IMSdkOptionsRetryConfig.class);

    @SerializedName("cmd_map")
    public Map<String, String> cmdMap;

    @SerializedName("enable")
    public boolean enable;
    public Map<String, Integer> httpRetryIntervalMap;
    public Map<String, Integer> httpRetryNumMap;

    @SerializedName("interval_map")
    public Map<String, Integer> intervalMap;

    @SerializedName("retry_num_http_map")
    public Map<String, Integer> retryNumHttpMap;

    @SerializedName("retry_num_ws_map")
    public Map<String, Integer> retryNumWsMap;

    @SerializedName("status_code_list")
    public ArrayList<Integer> statusCodeList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.httpRetryNumMap);
        parcel.writeMap(this.httpRetryIntervalMap);
        parcel.writeMap(this.cmdMap);
        parcel.writeMap(this.retryNumWsMap);
        parcel.writeMap(this.retryNumHttpMap);
        parcel.writeMap(this.intervalMap);
        parcel.writeList(this.statusCodeList);
    }

    public final Map<String, String> getCmdMap() {
        return this.cmdMap;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Map<String, Integer> getHttpRetryIntervalMap() {
        return this.httpRetryIntervalMap;
    }

    public final Map<String, Integer> getHttpRetryNumMap() {
        return this.httpRetryNumMap;
    }

    public final Map<String, Integer> getIntervalMap() {
        return this.intervalMap;
    }

    public final Map<String, Integer> getRetryNumHttpMap() {
        return this.retryNumHttpMap;
    }

    public final Map<String, Integer> getRetryNumWsMap() {
        return this.retryNumWsMap;
    }

    public final ArrayList<Integer> getStatusCodeList() {
        return this.statusCodeList;
    }

    public IMSdkOptionsRetryConfig() {
        this.enable = true;
        this.httpRetryNumMap = new HashMap();
        this.httpRetryIntervalMap = new HashMap();
        this.cmdMap = MapsKt__MapsKt.mapOf(TuplesKt.to("2002", "2"), TuplesKt.to("2031", "2"));
        this.retryNumWsMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 2), TuplesKt.to(ProfileManager.VERSION, 2), TuplesKt.to("2", 0));
        this.retryNumHttpMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 3), TuplesKt.to(ProfileManager.VERSION, 3), TuplesKt.to("2", 1));
        this.intervalMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 2500), TuplesKt.to(ProfileManager.VERSION, 2500), TuplesKt.to("2", 0));
        this.statusCodeList = new ArrayList<>();
    }

    public final void setCmdMap(Map<String, String> map) {
        this.cmdMap = map;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setIntervalMap(Map<String, Integer> map) {
        this.intervalMap = map;
    }

    public final void setRetryNumHttpMap(Map<String, Integer> map) {
        this.retryNumHttpMap = map;
    }

    public final void setRetryNumWsMap(Map<String, Integer> map) {
        this.retryNumWsMap = map;
    }

    public final void setStatusCodeList(ArrayList<Integer> arrayList) {
        this.statusCodeList = arrayList;
    }

    public final void setHttpRetryIntervalMap(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.httpRetryIntervalMap = map;
    }

    public final void setHttpRetryNumMap(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.httpRetryNumMap = map;
    }

    public IMSdkOptionsRetryConfig(Parcel parcel) {
        this.enable = true;
        this.httpRetryNumMap = new HashMap();
        this.httpRetryIntervalMap = new HashMap();
        this.cmdMap = MapsKt__MapsKt.mapOf(TuplesKt.to("2002", "2"), TuplesKt.to("2031", "2"));
        this.retryNumWsMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 2), TuplesKt.to(ProfileManager.VERSION, 2), TuplesKt.to("2", 0));
        this.retryNumHttpMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 3), TuplesKt.to(ProfileManager.VERSION, 3), TuplesKt.to("2", 1));
        this.intervalMap = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 2500), TuplesKt.to(ProfileManager.VERSION, 2500), TuplesKt.to("2", 0));
        this.statusCodeList = new ArrayList<>();
        this.enable = parcel.readByte() != 0;
        this.httpRetryNumMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.httpRetryIntervalMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.cmdMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.retryNumWsMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.retryNumHttpMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.intervalMap = parcel.readHashMap(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.statusCodeList = parcel.readArrayList(IMSdkOptionsRetryConfig.class.getClassLoader());
    }
}
