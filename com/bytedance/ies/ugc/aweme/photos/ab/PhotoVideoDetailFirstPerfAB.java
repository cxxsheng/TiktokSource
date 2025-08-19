package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("PhotoVideoDetailFirstPerfAB")
/* loaded from: classes15.dex */
public final class PhotoVideoDetailFirstPerfAB {

    @Group(isDefault = true, value = "线上，不优化")
    public static final FirstPerfConfig LIZ = new FirstPerfConfig(CollectionsKt__CollectionsKt.emptyList(), false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(2));

    public static final class FirstPerfConfig {

        @SerializedName("cover_opt")
        public final boolean coverOpt;

        @SerializedName("preload_bitmap")
        public final boolean preloadBitmap;

        @SerializedName(Scene.SCENE_SERVICE)
        public final List<String> scene;

        private Object[] getObjects() {
            return new Object[]{this.scene, Boolean.valueOf(this.preloadBitmap), Boolean.valueOf(this.coverOpt)};
        }

        public final FirstPerfConfig copy(List<String> scene, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            return new FirstPerfConfig(scene, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FirstPerfConfig) {
                return CheckNpe.checkEqual(((FirstPerfConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PhotoVideoDetailFirstPerfAB$FirstPerfConfig:%s,%s,%s", getObjects());
        }

        public final boolean getCoverOpt() {
            return this.coverOpt;
        }

        public final boolean getPreloadBitmap() {
            return this.preloadBitmap;
        }

        public final List<String> getScene() {
            return this.scene;
        }

        public FirstPerfConfig() {
            this(CollectionsKt__CollectionsKt.emptyList(), false, false);
        }

        public FirstPerfConfig(List<String> scene, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.scene = scene;
            this.preloadBitmap = z;
            this.coverOpt = z2;
        }
    }
}
