package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$TaskDynamicExt {

    @SerializedName("action_bar_dynamic")
    public HuolongguoTaskListApi$ActionBarDynamicDataEntry actBarDynamic;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> extra;

    @SerializedName("floating_bar_dynamic")
    public HuolongguoTaskListApi$FloatingBarDynamicDataEntry floatBarDynamic;

    @SerializedName("task_business_status")
    public Integer taskBusinessStatus = 0;

    @SerializedName("status_version")
    public Long taskVersion = 0L;

    public final HuolongguoTaskListApi$ActionBarDynamicDataEntry getActBarDynamic() {
        return this.actBarDynamic;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final HuolongguoTaskListApi$FloatingBarDynamicDataEntry getFloatBarDynamic() {
        return this.floatBarDynamic;
    }

    public final Integer getTaskBusinessStatus() {
        return this.taskBusinessStatus;
    }

    public final Long getTaskVersion() {
        return this.taskVersion;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public final void setActBarDynamic(HuolongguoTaskListApi$ActionBarDynamicDataEntry huolongguoTaskListApi$ActionBarDynamicDataEntry) {
        this.actBarDynamic = huolongguoTaskListApi$ActionBarDynamicDataEntry;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setFloatBarDynamic(HuolongguoTaskListApi$FloatingBarDynamicDataEntry huolongguoTaskListApi$FloatingBarDynamicDataEntry) {
        this.floatBarDynamic = huolongguoTaskListApi$FloatingBarDynamicDataEntry;
    }

    public final void setTaskBusinessStatus(Integer num) {
        this.taskBusinessStatus = num;
    }

    public final void setTaskVersion(Long l) {
        this.taskVersion = l;
    }
}
