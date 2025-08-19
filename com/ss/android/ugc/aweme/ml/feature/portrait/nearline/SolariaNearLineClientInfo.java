package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SolariaNearLineClientInfo implements Serializable {

    @SerializedName("daily_info_list")
    public final ArrayList<DailyInfo> dailyInfoList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HashMap<String, String> extra;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final String messageType;

    @SerializedName("nearline_info_list")
    public final ArrayList<NearLineInfo> nearLineInfoList;

    @SerializedName("session_info_list")
    public final ArrayList<SessionInfo> sessionInfoList;

    public final SolariaNearLineClientInfo copy(String str, ArrayList<NearLineInfo> arrayList, ArrayList<SessionInfo> arrayList2, ArrayList<DailyInfo> arrayList3, HashMap<String, String> map) {
        return new SolariaNearLineClientInfo(str, arrayList, arrayList2, arrayList3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SolariaNearLineClientInfo)) {
            return false;
        }
        SolariaNearLineClientInfo solariaNearLineClientInfo = (SolariaNearLineClientInfo) obj;
        return Intrinsics.areEqual(this.messageType, solariaNearLineClientInfo.messageType) && Intrinsics.areEqual(this.nearLineInfoList, solariaNearLineClientInfo.nearLineInfoList) && Intrinsics.areEqual(this.sessionInfoList, solariaNearLineClientInfo.sessionInfoList) && Intrinsics.areEqual(this.dailyInfoList, solariaNearLineClientInfo.dailyInfoList) && Intrinsics.areEqual(this.extra, solariaNearLineClientInfo.extra);
    }

    public int hashCode() {
        String str = this.messageType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<NearLineInfo> arrayList = this.nearLineInfoList;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<SessionInfo> arrayList2 = this.sessionInfoList;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<DailyInfo> arrayList3 = this.dailyInfoList;
        int iHashCode4 = (iHashCode3 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        HashMap<String, String> map = this.extra;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SolariaNearLineClientInfo(messageType=");
        sb.append(this.messageType);
        sb.append(", nearLineInfoList=");
        sb.append(this.nearLineInfoList);
        sb.append(", sessionInfoList=");
        sb.append(this.sessionInfoList);
        sb.append(", dailyInfoList=");
        sb.append(this.dailyInfoList);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<DailyInfo> getDailyInfoList() {
        return this.dailyInfoList;
    }

    public final HashMap<String, String> getExtra() {
        return this.extra;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final ArrayList<NearLineInfo> getNearLineInfoList() {
        return this.nearLineInfoList;
    }

    public final ArrayList<SessionInfo> getSessionInfoList() {
        return this.sessionInfoList;
    }

    public SolariaNearLineClientInfo() {
        this(null, null, null, null, null);
    }

    public SolariaNearLineClientInfo(String str, ArrayList<NearLineInfo> arrayList, ArrayList<SessionInfo> arrayList2, ArrayList<DailyInfo> arrayList3, HashMap<String, String> map) {
        this.messageType = str;
        this.nearLineInfoList = arrayList;
        this.sessionInfoList = arrayList2;
        this.dailyInfoList = arrayList3;
        this.extra = map;
    }
}
