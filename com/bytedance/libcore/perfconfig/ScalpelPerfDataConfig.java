package com.bytedance.libcore.perfconfig;

import X.C1274750jAU;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelPerfDataConfig {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("main_thread")
    public ScalpelPerfConfigItem mainThreadConfig;

    @SerializedName("sub_thread")
    public ScalpelPerfConfigItem subThreadConfig;

    public ScalpelPerfDataConfig() {
        this(null, null, null, 7, null);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final ScalpelPerfConfigItem getMainThreadConfig() {
        return this.mainThreadConfig;
    }

    public final ScalpelPerfConfigItem getSubThreadConfig() {
        return this.subThreadConfig;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setMainThreadConfig(ScalpelPerfConfigItem scalpelPerfConfigItem) {
        Intrinsics.checkNotNullParameter(scalpelPerfConfigItem, "<set-?>");
        this.mainThreadConfig = scalpelPerfConfigItem;
    }

    public final void setSubThreadConfig(ScalpelPerfConfigItem scalpelPerfConfigItem) {
        Intrinsics.checkNotNullParameter(scalpelPerfConfigItem, "<set-?>");
        this.subThreadConfig = scalpelPerfConfigItem;
    }

    public ScalpelPerfDataConfig(ScalpelPerfConfigItem mainThreadConfig, ScalpelPerfConfigItem subThreadConfig, String extra) {
        Intrinsics.checkNotNullParameter(mainThreadConfig, "mainThreadConfig");
        Intrinsics.checkNotNullParameter(subThreadConfig, "subThreadConfig");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.mainThreadConfig = mainThreadConfig;
        this.subThreadConfig = subThreadConfig;
        this.extra = extra;
    }

    public ScalpelPerfDataConfig(ScalpelPerfConfigItem scalpelPerfConfigItem, ScalpelPerfConfigItem scalpelPerfConfigItem2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C1274750jAU.LIZ : scalpelPerfConfigItem, (i & 2) != 0 ? C1274750jAU.LIZ : scalpelPerfConfigItem2, (i & 4) != 0 ? "" : str);
    }
}
