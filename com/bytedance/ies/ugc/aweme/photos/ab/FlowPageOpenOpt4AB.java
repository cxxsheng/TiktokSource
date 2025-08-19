package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

@ABKey("PhotosFlowPageOpenOpt4")
/* loaded from: classes18.dex */
public final class FlowPageOpenOpt4AB {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("comment_cnt")
        public final int commentCnt;

        @SerializedName("create_view_opt")
        public final boolean creativeViewOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.creativeViewOpt), Integer.valueOf(this.commentCnt)};
        }

        public final Config copy(boolean z, int i) {
            return new Config(z, i);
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
            return CheckNpe.toStringFormat("FlowPageOpenOpt4AB$Config:%s,%s", getObjects());
        }

        public final int getCommentCnt() {
            return this.commentCnt;
        }

        public final boolean getCreativeViewOpt() {
            return this.creativeViewOpt;
        }

        public Config() {
            this(false, 20);
        }

        public Config(boolean z, int i) {
            this.creativeViewOpt = z;
            this.commentCnt = i;
        }
    }

    static {
        Config config = new Config(false, 20);
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "PhotosFlowPageOpenOpt4", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }
}
