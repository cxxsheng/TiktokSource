package com.ss.android.ugc.aweme.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextAnimation implements Serializable {

    @SerializedName("duration")
    public final int duration;

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfoXXX materialInfo;

    @SerializedName("name")
    public final String name;

    public final TextAnimation copy(int i, String key, MaterialInfoXXX materialInfoXXX, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        return new TextAnimation(i, key, materialInfoXXX, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnimation)) {
            return false;
        }
        TextAnimation textAnimation = (TextAnimation) obj;
        return this.duration == textAnimation.duration && Intrinsics.areEqual(this.key, textAnimation.key) && Intrinsics.areEqual(this.materialInfo, textAnimation.materialInfo) && Intrinsics.areEqual(this.name, textAnimation.name);
    }

    public int hashCode() {
        int iHashCode = ((this.duration * 31) + this.key.hashCode()) * 31;
        MaterialInfoXXX materialInfoXXX = this.materialInfo;
        return ((iHashCode + (materialInfoXXX == null ? 0 : materialInfoXXX.hashCode())) * 31) + this.name.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextAnimation(duration=");
        sb.append(this.duration);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", materialInfo=");
        sb.append(this.materialInfo);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfoXXX getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getName() {
        return this.name;
    }

    public TextAnimation(int i, String key, MaterialInfoXXX materialInfoXXX, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        this.duration = i;
        this.key = key;
        this.materialInfo = materialInfoXXX;
        this.name = name;
    }
}
