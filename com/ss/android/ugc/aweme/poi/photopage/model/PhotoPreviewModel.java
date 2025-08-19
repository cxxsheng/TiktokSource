package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PhotoPreviewModel {
    public final PhotoPreviewData data;
    public final int defaultIndex;
    public final JsonObject logParams;
    public final String scene;
    public final String traceSessionId;
    public final String uniqueId;
    public final Boolean useDefaultBounce;

    public final PhotoPreviewModel copy(String str, JsonObject jsonObject, int i, String str2, PhotoPreviewData photoPreviewData, String str3, Boolean bool) {
        return new PhotoPreviewModel(str, jsonObject, i, str2, photoPreviewData, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotoPreviewModel)) {
            return false;
        }
        PhotoPreviewModel photoPreviewModel = (PhotoPreviewModel) obj;
        return Intrinsics.areEqual(this.traceSessionId, photoPreviewModel.traceSessionId) && Intrinsics.areEqual(this.logParams, photoPreviewModel.logParams) && this.defaultIndex == photoPreviewModel.defaultIndex && Intrinsics.areEqual(this.scene, photoPreviewModel.scene) && Intrinsics.areEqual(this.data, photoPreviewModel.data) && Intrinsics.areEqual(this.uniqueId, photoPreviewModel.uniqueId) && Intrinsics.areEqual(this.useDefaultBounce, photoPreviewModel.useDefaultBounce);
    }

    public int hashCode() {
        String str = this.traceSessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.logParams;
        int iHashCode2 = (((iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31) + this.defaultIndex) * 31;
        String str2 = this.scene;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PhotoPreviewData photoPreviewData = this.data;
        int iHashCode4 = (iHashCode3 + (photoPreviewData == null ? 0 : photoPreviewData.hashCode())) * 31;
        String str3 = this.uniqueId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.useDefaultBounce;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoPreviewModel(traceSessionId=");
        sb.append(this.traceSessionId);
        sb.append(", logParams=");
        sb.append(this.logParams);
        sb.append(", defaultIndex=");
        sb.append(this.defaultIndex);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", useDefaultBounce=");
        sb.append(this.useDefaultBounce);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PhotoPreviewData getData() {
        return this.data;
    }

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public final JsonObject getLogParams() {
        return this.logParams;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTraceSessionId() {
        return this.traceSessionId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final Boolean getUseDefaultBounce() {
        return this.useDefaultBounce;
    }

    public PhotoPreviewModel() {
        this(null, null, 0, null, null, null, null);
    }

    public PhotoPreviewModel(String str, JsonObject jsonObject, int i, String str2, PhotoPreviewData photoPreviewData, String str3, Boolean bool) {
        this.traceSessionId = str;
        this.logParams = jsonObject;
        this.defaultIndex = i;
        this.scene = str2;
        this.data = photoPreviewData;
        this.uniqueId = str3;
        this.useDefaultBounce = bool;
    }
}
