package com.bytedance.ies.bullet.service.base;

import android.net.Uri;
import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CacheItem {
    public String cacheKey;
    public final CacheType cacheType;
    public final Uri originSchema;
    public final Uri uniqueSchema;
    public final View view;

    private Object[] getObjects() {
        return new Object[]{this.originSchema, this.uniqueSchema, this.view, this.cacheType};
    }

    public final CacheItem copy(Uri originSchema, Uri uniqueSchema, View view, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        return new CacheItem(originSchema, uniqueSchema, view, cacheType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheItem) {
            return CheckNpe.checkEqual(((CacheItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CacheItem:%s,%s,%s,%s", getObjects());
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final CacheType getCacheType() {
        return this.cacheType;
    }

    public final Uri getOriginSchema() {
        return this.originSchema;
    }

    public final Uri getUniqueSchema() {
        return this.uniqueSchema;
    }

    public final View getView() {
        return this.view;
    }

    public final void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public CacheItem(Uri originSchema, Uri uniqueSchema, View view, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.originSchema = originSchema;
        this.uniqueSchema = uniqueSchema;
        this.view = view;
        this.cacheType = cacheType;
    }
}
