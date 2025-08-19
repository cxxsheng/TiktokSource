package com.bytedance.ies.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("photo_detail_large_screen_use_scale_anim")
/* loaded from: classes17.dex */
public final class PhotoDetailLargeScreenUseScaleAnimExp {

    @Group(isDefault = true, value = "线上，大屏设备只能使用Slide动画")
    public static final Config LIZ = new Config(false, CollectionsKt__CollectionsKt.emptyList(), false);
    public static final Lazy LIZIZ;

    public static final class Config {

        @SerializedName("all_scene_enable")
        public final boolean allSceneEnable;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("scene_list")
        public final List<String> sceneList;

        public final Config copy(boolean z, List<String> list, boolean z2) {
            return new Config(z, list, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && Intrinsics.areEqual(this.sceneList, config.sceneList) && this.allSceneEnable == config.allSceneEnable;
        }

        public int hashCode() {
            int i = (this.enable ? 1231 : 1237) * 31;
            List<String> list = this.sceneList;
            return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.allSceneEnable ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", sceneList=");
            sb.append(this.sceneList);
            sb.append(", allSceneEnable=");
            sb.append(this.allSceneEnable);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getAllSceneEnable() {
            return this.allSceneEnable;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<String> getSceneList() {
            return this.sceneList;
        }

        public Config() {
            this(false, CollectionsKt__CollectionsKt.emptyList(), false);
        }

        public Config(boolean z, List<String> list, boolean z2) {
            this.enable = z;
            this.sceneList = list;
            this.allSceneEnable = z2;
        }
    }

    static {
        new Config(true, CollectionsKt__CollectionsJVMKt.listOf("homepage_square"), false);
        new Config(true, CollectionsKt__CollectionsKt.emptyList(), true);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(33));
    }
}
