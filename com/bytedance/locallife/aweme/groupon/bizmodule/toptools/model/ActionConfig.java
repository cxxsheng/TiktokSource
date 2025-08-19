package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import X.C021T;
import X.C1009520cGh;
import X.C984240bbv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ActionConfig {
    public static final C984240bbv Companion = new Object() { // from class: X.0bbv
    };

    @SerializedName("type")
    public final Integer action;
    public List<PanelItemStruct> detailList;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("sub_entrance_list_json")
    public final String subEntranceStr;

    @SerializedName("switch_entrance_config")
    public final SwitchEntranceConfig switchEntranceConfig;

    public final ActionConfig copy(Integer num, String str, String str2, SwitchEntranceConfig switchEntranceConfig) {
        return new ActionConfig(num, str, str2, switchEntranceConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionConfig)) {
            return false;
        }
        ActionConfig actionConfig = (ActionConfig) obj;
        return Intrinsics.areEqual(this.action, actionConfig.action) && Intrinsics.areEqual(this.jumpUrl, actionConfig.jumpUrl) && Intrinsics.areEqual(this.subEntranceStr, actionConfig.subEntranceStr) && Intrinsics.areEqual(this.switchEntranceConfig, actionConfig.switchEntranceConfig);
    }

    public int hashCode() {
        Integer num = this.action;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subEntranceStr;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SwitchEntranceConfig switchEntranceConfig = this.switchEntranceConfig;
        return iHashCode3 + (switchEntranceConfig != null ? switchEntranceConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionConfig(action=");
        sb.append(this.action);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", subEntranceStr=");
        sb.append(this.subEntranceStr);
        sb.append(", switchEntranceConfig=");
        sb.append(this.switchEntranceConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAction() {
        return this.action;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getSubEntranceStr() {
        return this.subEntranceStr;
    }

    public final SwitchEntranceConfig getSwitchEntranceConfig() {
        return this.switchEntranceConfig;
    }

    public ActionConfig() {
        this(0, "", null, null);
    }

    public final synchronized List<PanelItemStruct> getDetailList() {
        Object objCreateFailure;
        if (this.detailList == null && C1009520cGh.LIZ(this.subEntranceStr)) {
            try {
                objCreateFailure = (List) GsonProtectorUtils.fromJson(C021T.LIZIZ(), this.subEntranceStr, new TypeToken<List<? extends PanelItemStruct>>() { // from class: X.0bbt
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.mo.ActionConfig", "getDetailList", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.detailList = (List) objCreateFailure;
        }
        return this.detailList;
    }

    public ActionConfig(Integer num, String str, String str2, SwitchEntranceConfig switchEntranceConfig) {
        this.action = num;
        this.jumpUrl = str;
        this.subEntranceStr = str2;
        this.switchEntranceConfig = switchEntranceConfig;
    }
}
