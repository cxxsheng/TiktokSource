package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HintConfig implements Serializable {

    @SerializedName("down_config")
    public Config downConfig;

    @SerializedName("up_config")
    public Config upConfig;

    public final Object[] LIZ() {
        return new Object[]{this.upConfig, this.downConfig};
    }

    public final HintConfig copy(Config upConfig, Config downConfig) {
        Intrinsics.checkNotNullParameter(upConfig, "upConfig");
        Intrinsics.checkNotNullParameter(downConfig, "downConfig");
        return new HintConfig(upConfig, downConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HintConfig) {
            return CheckNpe.checkEqual(((HintConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HintConfig:%s,%s", LIZ());
    }

    public final Config getDownConfig() {
        return this.downConfig;
    }

    public final Config getUpConfig() {
        return this.upConfig;
    }

    public HintConfig() {
        this(new Config("继续下拉，加载上个问题", "松手加载上一个问题", null, null), new Config("继续上拉，加载下个问题", "松手加载下一个问题", null, null));
    }

    public final void setDownConfig(Config config) {
        Intrinsics.checkNotNullParameter(config, "<set-?>");
        this.downConfig = config;
    }

    public final void setUpConfig(Config config) {
        Intrinsics.checkNotNullParameter(config, "<set-?>");
        this.upConfig = config;
    }

    public HintConfig(Config upConfig, Config downConfig) {
        Intrinsics.checkNotNullParameter(upConfig, "upConfig");
        Intrinsics.checkNotNullParameter(downConfig, "downConfig");
        this.upConfig = upConfig;
        this.downConfig = downConfig;
    }
}
