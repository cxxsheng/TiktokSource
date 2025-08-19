package com.ss.android.ugc.aweme.smartslice;

import X.C753420TaD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SmartSliceModel {
    public static final C753420TaD Companion = new Object() { // from class: X.0TaD
    };

    @SerializedName("base_number")
    public final int baseNumber;

    @SerializedName("max_slice_size")
    public final int maxSliceSize;

    @SerializedName("min_slice_size")
    public final int minSliceSize;

    @SerializedName("nearest_upper")
    public final boolean nearestUpper;

    @SerializedName("package_url")
    public String packageUrl;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("smart_config")
    public JsonObject smartConfig;

    @SerializedName("type")
    public final int type;

    public final SmartSliceModel copy(String scene, int i, String str, boolean z, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new SmartSliceModel(scene, i, str, z, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartSliceModel)) {
            return false;
        }
        SmartSliceModel smartSliceModel = (SmartSliceModel) obj;
        return Intrinsics.areEqual(this.scene, smartSliceModel.scene) && this.type == smartSliceModel.type && Intrinsics.areEqual(this.packageUrl, smartSliceModel.packageUrl) && this.nearestUpper == smartSliceModel.nearestUpper && this.minSliceSize == smartSliceModel.minSliceSize && this.maxSliceSize == smartSliceModel.maxSliceSize && this.baseNumber == smartSliceModel.baseNumber;
    }

    public int hashCode() {
        int iHashCode = ((this.scene.hashCode() * 31) + this.type) * 31;
        String str = this.packageUrl;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.nearestUpper ? 1231 : 1237)) * 31) + this.minSliceSize) * 31) + this.maxSliceSize) * 31) + this.baseNumber;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartSliceModel(scene=");
        sb.append(this.scene);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", packageUrl=");
        sb.append(this.packageUrl);
        sb.append(", nearestUpper=");
        sb.append(this.nearestUpper);
        sb.append(", minSliceSize=");
        sb.append(this.minSliceSize);
        sb.append(", maxSliceSize=");
        sb.append(this.maxSliceSize);
        sb.append(", baseNumber=");
        sb.append(this.baseNumber);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBaseNumber() {
        return this.baseNumber;
    }

    public final int getMaxSliceSize() {
        return this.maxSliceSize;
    }

    public final int getMinSliceSize() {
        return this.minSliceSize;
    }

    public final boolean getNearestUpper() {
        return this.nearestUpper;
    }

    public final String getPackageUrl() {
        return this.packageUrl;
    }

    public final String getScene() {
        return this.scene;
    }

    public final JsonObject getSmartConfig() {
        return this.smartConfig;
    }

    public final int getType() {
        return this.type;
    }

    public final int getValidMaxSliceSize() {
        int i = this.maxSliceSize;
        if (i <= 0) {
            return 4096;
        }
        return i;
    }

    public final int getValidMinSliceSize() {
        int i = this.minSliceSize;
        if (i <= 0) {
            return 256;
        }
        return i;
    }

    public final int getValidTimesBaseNumber() {
        int i = this.baseNumber;
        if (i <= 0) {
            return 16;
        }
        return i;
    }

    public final void setPackageUrl(String str) {
        this.packageUrl = str;
    }

    public final void setSmartConfig(JsonObject jsonObject) {
        this.smartConfig = jsonObject;
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public SmartSliceModel(String scene, int i, String str, boolean z, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.scene = scene;
        this.type = i;
        this.packageUrl = str;
        this.nearestUpper = z;
        this.minSliceSize = i2;
        this.maxSliceSize = i3;
        this.baseNumber = i4;
    }
}
