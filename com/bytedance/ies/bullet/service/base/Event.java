package com.bytedance.ies.bullet.service.base;

import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class Event {
    public String cacheKey;
    public final CacheType cacheType;
    public final Uri originSchema;
    public final Uri uniqueSchema;

    private Object[] getObjects() {
        return new Object[]{this.originSchema, this.uniqueSchema, this.cacheType};
    }

    public final Event copy(Uri originSchema, Uri uniqueSchema, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        return new Event(originSchema, uniqueSchema, cacheType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Event) {
            return CheckNpe.checkEqual(((Event) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Event:%s,%s,%s", getObjects());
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

    public final void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public Event(Uri originSchema, Uri uniqueSchema, CacheType cacheType) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.originSchema = originSchema;
        this.uniqueSchema = uniqueSchema;
        this.cacheType = cacheType;
    }
}
