package com.ss.android.ugc.aweme.mvtheme;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BirthdayEffectTemplate implements Serializable {

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("name")
    public final String name;

    public final Object[] LIZ() {
        return new Object[]{this.effectId, this.name, this.iconUrl};
    }

    public final BirthdayEffectTemplate copy(String effectId, String name, String iconUrl) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new BirthdayEffectTemplate(effectId, name, iconUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BirthdayEffectTemplate) {
            return CheckNpe.checkEqual(((BirthdayEffectTemplate) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BirthdayEffectTemplate:%s,%s,%s", LIZ());
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public BirthdayEffectTemplate(String effectId, String name, String iconUrl) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.effectId = effectId;
        this.name = name;
        this.iconUrl = iconUrl;
    }
}
