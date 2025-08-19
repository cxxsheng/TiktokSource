package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

@ABKey("PhotosFlowPageOpenOpt2")
/* loaded from: classes18.dex */
public final class PhotosFlowPageOpenOpt2AB {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("delay_comment_list")
        public final boolean delayCommentList;

        @SerializedName("inflate_lock_opt")
        public final boolean inflateLockOpt;

        @SerializedName("nita_preload_inflate_opt")
        public final boolean nitaPreloadInflateOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.delayCommentList), Boolean.valueOf(this.inflateLockOpt), Boolean.valueOf(this.nitaPreloadInflateOpt)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3) {
            return new Config(z, z2, z3);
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
            return CheckNpe.toStringFormat("PhotosFlowPageOpenOpt2AB$Config:%s,%s,%s", getObjects());
        }

        public final boolean getDelayCommentList() {
            return this.delayCommentList;
        }

        public final boolean getInflateLockOpt() {
            return this.inflateLockOpt;
        }

        public final boolean getNitaPreloadInflateOpt() {
            return this.nitaPreloadInflateOpt;
        }

        public Config() {
            this(false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3) {
            this.delayCommentList = z;
            this.inflateLockOpt = z2;
            this.nitaPreloadInflateOpt = z3;
        }
    }

    static {
        Config config = new Config(false, false, false);
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "PhotosFlowPageOpenOpt2", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }
}
