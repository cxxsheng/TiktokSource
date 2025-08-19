package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FreqScene {

    @SerializedName("c2c_meta")
    public final C2CMeta c2cMeta;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    public final FreqScene copy(String str, C2CMeta c2CMeta) {
        return new FreqScene(str, c2CMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqScene)) {
            return false;
        }
        FreqScene freqScene = (FreqScene) obj;
        return Intrinsics.areEqual(this.scene, freqScene.scene) && Intrinsics.areEqual(this.c2cMeta, freqScene.c2cMeta);
    }

    public int hashCode() {
        String str = this.scene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2CMeta c2CMeta = this.c2cMeta;
        return iHashCode + (c2CMeta != null ? c2CMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqScene(scene=");
        sb.append(this.scene);
        sb.append(", c2cMeta=");
        sb.append(this.c2cMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2CMeta getC2cMeta() {
        return this.c2cMeta;
    }

    public final String getScene() {
        return this.scene;
    }

    public FreqScene() {
        this("", null);
    }

    public FreqScene(String str, C2CMeta c2CMeta) {
        this.scene = str;
        this.c2cMeta = c2CMeta;
    }
}
