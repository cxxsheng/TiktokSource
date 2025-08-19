package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import X.C021T;
import X.C984180bbp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EntranceStruct {
    public static final C984180bbp Companion = new Object() { // from class: X.0bbp
    };

    @SerializedName("action")
    public final ActionConfig action;

    @SerializedName("btm_d_code")
    public final String btmDCode;

    @SerializedName("bubble")
    public final ElementGuideBubbleStruct bubble;

    @SerializedName("entrance_config")
    public final List<EntranceConfig> entranceConfigList;
    public int index;

    @SerializedName("red_dot")
    public final GrouponRedDotStruct redDot;
    public RefreshData refreshData;

    @SerializedName("refresh_data")
    public final String refreshDataStr;

    @SerializedName("show_name")
    public final String showName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_weight")
    public final Integer titleWeight;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final EntranceStruct copy(String str, Integer num, List<EntranceConfig> list, ActionConfig actionConfig, String str2, GrouponRedDotStruct grouponRedDotStruct, ElementGuideBubbleStruct elementGuideBubbleStruct, Map<String, ? extends Object> map, String str3, String str4) {
        return new EntranceStruct(str, num, list, actionConfig, str2, grouponRedDotStruct, elementGuideBubbleStruct, map, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceStruct)) {
            return false;
        }
        EntranceStruct entranceStruct = (EntranceStruct) obj;
        return Intrinsics.areEqual(this.title, entranceStruct.title) && Intrinsics.areEqual(this.titleWeight, entranceStruct.titleWeight) && Intrinsics.areEqual(this.entranceConfigList, entranceStruct.entranceConfigList) && Intrinsics.areEqual(this.action, entranceStruct.action) && Intrinsics.areEqual(this.showName, entranceStruct.showName) && Intrinsics.areEqual(this.redDot, entranceStruct.redDot) && Intrinsics.areEqual(this.bubble, entranceStruct.bubble) && Intrinsics.areEqual(this.trackParams, entranceStruct.trackParams) && Intrinsics.areEqual(this.refreshDataStr, entranceStruct.refreshDataStr) && Intrinsics.areEqual(this.btmDCode, entranceStruct.btmDCode);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.titleWeight;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<EntranceConfig> list = this.entranceConfigList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ActionConfig actionConfig = this.action;
        int iHashCode4 = (iHashCode3 + (actionConfig == null ? 0 : actionConfig.hashCode())) * 31;
        String str2 = this.showName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GrouponRedDotStruct grouponRedDotStruct = this.redDot;
        int iHashCode6 = (iHashCode5 + (grouponRedDotStruct == null ? 0 : grouponRedDotStruct.hashCode())) * 31;
        ElementGuideBubbleStruct elementGuideBubbleStruct = this.bubble;
        int iHashCode7 = (iHashCode6 + (elementGuideBubbleStruct == null ? 0 : elementGuideBubbleStruct.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.refreshDataStr;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btmDCode;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceStruct(title=");
        sb.append(this.title);
        sb.append(", titleWeight=");
        sb.append(this.titleWeight);
        sb.append(", entranceConfigList=");
        sb.append(this.entranceConfigList);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", showName=");
        sb.append(this.showName);
        sb.append(", redDot=");
        sb.append(this.redDot);
        sb.append(", bubble=");
        sb.append(this.bubble);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", refreshDataStr=");
        sb.append(this.refreshDataStr);
        sb.append(", btmDCode=");
        sb.append(this.btmDCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ActionConfig getAction() {
        return this.action;
    }

    public final String getBtmDCode() {
        return this.btmDCode;
    }

    public final ElementGuideBubbleStruct getBubble() {
        return this.bubble;
    }

    public final List<EntranceConfig> getEntranceConfigList() {
        return this.entranceConfigList;
    }

    public final int getIndex() {
        return this.index;
    }

    public final GrouponRedDotStruct getRedDot() {
        return this.redDot;
    }

    public final String getRefreshDataStr() {
        return this.refreshDataStr;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTitleWeight() {
        return this.titleWeight;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public EntranceStruct() {
        this("", 400, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, null);
    }

    public final RefreshData getFreshDataStruct() {
        RefreshData refreshData = this.refreshData;
        if (refreshData != null) {
            return refreshData;
        }
        try {
            RefreshData refreshData2 = (RefreshData) C021T.LIZ(this.refreshDataStr, RefreshData.class);
            this.refreshData = refreshData2;
            return refreshData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.mo.ent78", "gfre2dstr5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public EntranceStruct(String str, Integer num, List<EntranceConfig> list, ActionConfig actionConfig, String str2, GrouponRedDotStruct grouponRedDotStruct, ElementGuideBubbleStruct elementGuideBubbleStruct, Map<String, ? extends Object> map, String str3, String str4) {
        this.title = str;
        this.titleWeight = num;
        this.entranceConfigList = list;
        this.action = actionConfig;
        this.showName = str2;
        this.redDot = grouponRedDotStruct;
        this.bubble = elementGuideBubbleStruct;
        this.trackParams = map;
        this.refreshDataStr = str3;
        this.btmDCode = str4;
        this.index = -1;
    }
}
