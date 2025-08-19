package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextEffect implements Serializable {

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfo materialInfo;

    @SerializedName("name")
    public final String name;

    private Object[] getObjects() {
        return new Object[]{this.key, this.materialInfo, this.name};
    }

    public final TextEffect copy(String key, MaterialInfo materialInfo, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        return new TextEffect(key, materialInfo, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextEffect) {
            return CheckNpe.checkEqual(((TextEffect) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextEffect:%s,%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getName() {
        return this.name;
    }

    public TextEffect(String key, MaterialInfo materialInfo, String name) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
        Intrinsics.checkNotNullParameter(name, "name");
        this.key = key;
        this.materialInfo = materialInfo;
        this.name = name;
    }
}
