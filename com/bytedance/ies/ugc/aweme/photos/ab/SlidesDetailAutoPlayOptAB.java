package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_app_slides_detail_auto_play")
/* loaded from: classes28.dex */
public final class SlidesDetailAutoPlayOptAB {
    public static final String LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static final class Config {

        @SerializedName("search_app_mid_dc_loop")
        public final String midAutoLoop;

        @SerializedName("search_app_mid_dc_sound")
        public final String midAutoSound;

        @SerializedName("search_app_mid_dc_follow_previsous_mute")
        public final String midFollowMute;

        @SerializedName("search_app_mid_dc_loop_with_sound")
        public final String midLoopWitchSound;

        @SerializedName("opt_name")
        public final String optName;

        public final Config copy(String str, String str2, String str3, String str4, String str5) {
            return new Config(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.optName, config.optName) && Intrinsics.areEqual(this.midAutoLoop, config.midAutoLoop) && Intrinsics.areEqual(this.midAutoSound, config.midAutoSound) && Intrinsics.areEqual(this.midLoopWitchSound, config.midLoopWitchSound) && Intrinsics.areEqual(this.midFollowMute, config.midFollowMute);
        }

        public int hashCode() {
            String str = this.optName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.midAutoLoop;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.midAutoSound;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.midLoopWitchSound;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.midFollowMute;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(optName=");
            sb.append(this.optName);
            sb.append(", midAutoLoop=");
            sb.append(this.midAutoLoop);
            sb.append(", midAutoSound=");
            sb.append(this.midAutoSound);
            sb.append(", midLoopWitchSound=");
            sb.append(this.midLoopWitchSound);
            sb.append(", midFollowMute=");
            sb.append(this.midFollowMute);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getMidAutoLoop() {
            return this.midAutoLoop;
        }

        public final String getMidAutoSound() {
            return this.midAutoSound;
        }

        public final String getMidFollowMute() {
            return this.midFollowMute;
        }

        public final String getMidLoopWitchSound() {
            return this.midLoopWitchSound;
        }

        public final String getOptName() {
            return this.optName;
        }

        public Config() {
            this("v0", "0", "0", ProfileManager.VERSION, ProfileManager.VERSION);
        }

        public Config(String str, String str2, String str3, String str4, String str5) {
            this.optName = str;
            this.midAutoLoop = str2;
            this.midAutoSound = str3;
            this.midLoopWitchSound = str4;
            this.midFollowMute = str5;
        }
    }

    static {
        Config config = new Config("v0", "0", "0", ProfileManager.VERSION, ProfileManager.VERSION);
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "search_app_slides_detail_auto_play", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config.getOptName();
        LIZIZ = Intrinsics.areEqual(config.getMidAutoLoop(), ProfileManager.VERSION);
        LIZJ = Intrinsics.areEqual(config.getMidAutoSound(), ProfileManager.VERSION);
        LIZLLL = Intrinsics.areEqual(config.getMidLoopWitchSound(), ProfileManager.VERSION);
        LJ = Intrinsics.areEqual(config.getMidFollowMute(), ProfileManager.VERSION);
    }
}
