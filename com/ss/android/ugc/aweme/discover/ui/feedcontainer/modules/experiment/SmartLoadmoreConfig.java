package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SmartLoadmoreConfig implements Serializable {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String packageName;

    @SerializedName("trigger_remain_rank")
    public final Integer triggerRemainRank;

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Integer getTriggerRemainRank() {
        return this.triggerRemainRank;
    }
}
