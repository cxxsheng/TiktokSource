package com.ss.android.ugc.aweme.services.camera;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeLocationModel {
    public final String avatarUrl;
    public final Map<String, Object> ext;
    public final Bitmap locationSnapshot;
    public final String poiName;

    public final ExchangeLocationModel copy(String str, Bitmap bitmap, String str2, Map<String, ? extends Object> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        return new ExchangeLocationModel(str, bitmap, str2, ext);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeLocationModel)) {
            return false;
        }
        ExchangeLocationModel exchangeLocationModel = (ExchangeLocationModel) obj;
        return Intrinsics.areEqual(this.avatarUrl, exchangeLocationModel.avatarUrl) && Intrinsics.areEqual(this.locationSnapshot, exchangeLocationModel.locationSnapshot) && Intrinsics.areEqual(this.poiName, exchangeLocationModel.poiName) && Intrinsics.areEqual(this.ext, exchangeLocationModel.ext);
    }

    public int hashCode() {
        String str = this.avatarUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.locationSnapshot;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.poiName;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ext.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExchangeLocationModel(avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", locationSnapshot=");
        sb.append(this.locationSnapshot);
        sb.append(", poiName=");
        sb.append(this.poiName);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Map<String, Object> getExt() {
        return this.ext;
    }

    public final Bitmap getLocationSnapshot() {
        return this.locationSnapshot;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public ExchangeLocationModel(String str, Bitmap bitmap, String str2, Map<String, ? extends Object> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.avatarUrl = str;
        this.locationSnapshot = bitmap;
        this.poiName = str2;
        this.ext = ext;
    }
}
