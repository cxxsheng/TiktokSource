package com.ss.android.ugc.aweme.life_service.im.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ImLynxSchemaConfigItem {

    @SerializedName("template_url")
    public String LIZ;

    @SerializedName("enable")
    public int LIZIZ;

    @SerializedName("blank_width")
    public float LIZJ;

    @SerializedName("max_width")
    public float LIZLLL;

    @SerializedName("height")
    public float LJ;

    @SerializedName("ratio")
    public float LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImLynxSchemaConfigItem) {
            return CheckNpe.checkEqual(((ImLynxSchemaConfigItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImLynxSchemaConfigItem:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final float getBlankWidth() {
        return this.LIZJ;
    }

    public final int getEnable() {
        return this.LIZIZ;
    }

    public final float getHeight() {
        return this.LJ;
    }

    public final float getMaxWidth() {
        return this.LIZLLL;
    }

    public final float getRatio() {
        return this.LJFF;
    }

    public final String getTemplateUrl() {
        return this.LIZ;
    }

    public ImLynxSchemaConfigItem() {
        this("", 0, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public ImLynxSchemaConfigItem(String templateUrl, int i, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        this.LIZ = templateUrl;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
