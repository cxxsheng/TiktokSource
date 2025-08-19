package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SchemaExtra {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    public final SchemaExtra copy(String str) {
        return new SchemaExtra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SchemaExtra) && Intrinsics.areEqual(this.scene, ((SchemaExtra) obj).scene);
    }

    public int hashCode() {
        String str = this.scene;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaExtra(scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getScene() {
        return this.scene;
    }

    public SchemaExtra() {
        this(null);
    }

    public SchemaExtra(String str) {
        this.scene = str;
    }
}
