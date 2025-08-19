package com.ss.android.ugc.aweme.feed.location;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("locate_while_view_feed_v2")
/* loaded from: classes21.dex */
public final class FeedLocateExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(869));

    @Group(isDefault = true, value = "第三个视频定位，使用综合定位")
    public static final Config LIZIZ = new Config(2, false);

    public static final class Config {

        @SerializedName("onlyNetworkLocate")
        public boolean onlyNetworkLocate;

        @SerializedName("videoIndex")
        public int videoIndex;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.videoIndex), Boolean.valueOf(this.onlyNetworkLocate)};
        }

        public final Config copy(int i, boolean z) {
            return new Config(i, z);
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
            return CheckNpe.toStringFormat("FeedLocateExperiment$Config:%s,%s", getObjects());
        }

        public final boolean getOnlyNetworkLocate() {
            return this.onlyNetworkLocate;
        }

        public final int getVideoIndex() {
            return this.videoIndex;
        }

        public Config() {
            this(2, false);
        }

        public final void setOnlyNetworkLocate(boolean z) {
            this.onlyNetworkLocate = z;
        }

        public final void setVideoIndex(int i) {
            this.videoIndex = i;
        }

        public Config(int i, boolean z) {
            this.videoIndex = i;
            this.onlyNetworkLocate = z;
        }
    }
}
