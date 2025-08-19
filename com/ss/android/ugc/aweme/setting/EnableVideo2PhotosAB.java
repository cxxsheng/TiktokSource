package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("AWEPublishEnableVideo2Photos")
/* loaded from: classes11.dex */
public final class EnableVideo2PhotosAB {
    public static final EnableVideo2PhotosAB INSTANCE = new EnableVideo2PhotosAB();

    @Group(isDefault = true, value = "不开启")
    public static final EnableVideo2PhotosConfig DEFAULT = new EnableVideo2PhotosConfig(false, 8, null, 480, null);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(350));
    public static final boolean enable = getConfig().getEnable();
    public static final long minVideoDurationMills = getConfig().getMinVideoDuration() * 1000;
    public static final long maxVideoDurationMills = getConfig().getMaxVideoDuration() * 1000;

    @JvmStatic
    public static /* synthetic */ void getConfig$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMaxVideoDurationMills$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMinVideoDurationMills$annotations() {
    }

    public static final class EnableVideo2PhotosConfig {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("maxVideoDuration")
        public final long maxVideoDuration;

        @SerializedName("maxVideoDurationTips")
        public final String maxVideoDurationTips;

        @SerializedName("minVideoDuration")
        public final long minVideoDuration;

        @SerializedName("minVideoDurationTips")
        public final String minVideoDurationTips;

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getMaxVideoDuration() {
            return this.maxVideoDuration;
        }

        public final String getMaxVideoDurationTips() {
            return this.maxVideoDurationTips;
        }

        public final long getMinVideoDuration() {
            return this.minVideoDuration;
        }

        public final String getMinVideoDurationTips() {
            return this.minVideoDurationTips;
        }

        public EnableVideo2PhotosConfig() {
            this(false, 8L, null, 480L, null);
        }

        public EnableVideo2PhotosConfig(boolean z, long j, String str, long j2, String str2) {
            this.enable = z;
            this.minVideoDuration = j;
            this.minVideoDurationTips = str;
            this.maxVideoDuration = j2;
            this.maxVideoDurationTips = str2;
        }
    }

    public static final boolean getEnable() {
        return enable;
    }

    public static final long getMaxVideoDurationMills() {
        return maxVideoDurationMills;
    }

    public static final long getMinVideoDurationMills() {
        return minVideoDurationMills;
    }

    public static final EnableVideo2PhotosConfig getConfig() {
        return (EnableVideo2PhotosConfig) config$delegate.getValue();
    }
}
