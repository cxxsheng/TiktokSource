package com.ss.android.ugc.aweme.trends.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@ABKey("TrendsDetailMusicCut")
/* loaded from: classes22.dex */
public final class TrendsDetailMusicCutAB {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("cap_cut_enable")
        public final boolean capCutEnable;

        @SerializedName("douyin_enable")
        public final boolean douyinEnable;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.capCutEnable), Boolean.valueOf(this.douyinEnable)};
        }

        public final Config copy(boolean z, boolean z2) {
            return new Config(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TrendsDetailMusicCutAB$Config:%s,%s", getObjects());
        }

        public final boolean getCapCutEnable() {
            return this.capCutEnable;
        }

        public final boolean getDouyinEnable() {
            return this.douyinEnable;
        }

        public Config() {
            this(false, false);
        }

        public Config(boolean z, boolean z2) {
            this.capCutEnable = z;
            this.douyinEnable = z2;
        }
    }

    static {
        Config config = new Config(false, false);
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "TrendsDetailMusicCut", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        return LIZ(AwemeService.LJIJI().getAwemeById(str));
    }

    public static boolean LIZ(Aweme aweme) {
        String str;
        if (aweme != null && (str = aweme.shootWay) != null) {
            if (Intrinsics.areEqual(str, "lv_sync") && LIZ.getCapCutEnable()) {
                return true;
            }
            if (!Intrinsics.areEqual(str, "lv_sync") && LIZ.getDouyinEnable()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
