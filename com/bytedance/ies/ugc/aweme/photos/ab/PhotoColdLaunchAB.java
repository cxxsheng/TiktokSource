package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("PhotoColdLaunchAB")
/* loaded from: classes21.dex */
public final class PhotoColdLaunchAB {

    @Group(isDefault = true, value = "线上，不优化")
    public static final ColdLaunchConfig LIZ = new ColdLaunchConfig(-1, -1, CollectionsKt__CollectionsKt.emptyList(), -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(120));

    public static final class ColdLaunchConfig {

        @SerializedName("cover_opt_scene")
        public final List<String> coverOptScene;

        @SerializedName("preload_bitmap_bind_count")
        public final int preloadBitmapBindCnt;

        @SerializedName("preload_bitmap_count_for_cache")
        public final int preloadBitmapCntForCache;

        @SerializedName("preload_bitmap_count_for_net")
        public final int preloadBitmapCntForNet;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.preloadBitmapCntForCache), Integer.valueOf(this.preloadBitmapCntForNet), this.coverOptScene, Integer.valueOf(this.preloadBitmapBindCnt)};
        }

        public final ColdLaunchConfig copy(int i, int i2, List<String> coverOptScene, int i3) {
            Intrinsics.checkNotNullParameter(coverOptScene, "coverOptScene");
            return new ColdLaunchConfig(i, i2, coverOptScene, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ColdLaunchConfig) {
                return CheckNpe.checkEqual(((ColdLaunchConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PhotoColdLaunchAB$ColdLaunchConfig:%s,%s,%s,%s", getObjects());
        }

        public final List<String> getCoverOptScene() {
            return this.coverOptScene;
        }

        public final int getPreloadBitmapBindCnt() {
            return this.preloadBitmapBindCnt;
        }

        public final int getPreloadBitmapCntForCache() {
            return this.preloadBitmapCntForCache;
        }

        public final int getPreloadBitmapCntForNet() {
            return this.preloadBitmapCntForNet;
        }

        public ColdLaunchConfig() {
            this(-1, -1, CollectionsKt__CollectionsKt.emptyList(), -1);
        }

        public ColdLaunchConfig(int i, int i2, List<String> coverOptScene, int i3) {
            Intrinsics.checkNotNullParameter(coverOptScene, "coverOptScene");
            this.preloadBitmapCntForCache = i;
            this.preloadBitmapCntForNet = i2;
            this.coverOptScene = coverOptScene;
            this.preloadBitmapBindCnt = i3;
        }
    }

    public static ColdLaunchConfig LIZ() {
        return (ColdLaunchConfig) LIZIZ.getValue();
    }
}
