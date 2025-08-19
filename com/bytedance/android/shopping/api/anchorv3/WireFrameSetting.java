package com.bytedance.android.shopping.api.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class WireFrameSetting implements Serializable {

    @SerializedName("category")
    public final List<List<Integer>> category;

    @SerializedName(Scene.SCENE_SERVICE)
    public final List<Integer> scene;

    public final WireFrameSetting copy(List<Integer> list, List<? extends List<Integer>> list2) {
        return new WireFrameSetting(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WireFrameSetting)) {
            return false;
        }
        WireFrameSetting wireFrameSetting = (WireFrameSetting) obj;
        return Intrinsics.areEqual(this.scene, wireFrameSetting.scene) && Intrinsics.areEqual(this.category, wireFrameSetting.category);
    }

    public int hashCode() {
        List<Integer> list = this.scene;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<List<Integer>> list2 = this.category;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WireFrameSetting(scene=");
        sb.append(this.scene);
        sb.append(", category=");
        sb.append(this.category);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<Integer>> getCategory() {
        return this.category;
    }

    public final List<Integer> getScene() {
        return this.scene;
    }

    public WireFrameSetting() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WireFrameSetting(List<Integer> list, List<? extends List<Integer>> list2) {
        this.scene = list;
        this.category = list2;
    }
}
