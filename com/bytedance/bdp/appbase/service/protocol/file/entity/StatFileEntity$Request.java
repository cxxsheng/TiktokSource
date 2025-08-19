package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class StatFileEntity$Request {
    public final String path;
    public final boolean recursive;

    public final String component1() {
        return this.path;
    }

    public final boolean component2() {
        return this.recursive;
    }

    public final StatFileEntity$Request copy(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new StatFileEntity$Request(path, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatFileEntity$Request)) {
            return false;
        }
        StatFileEntity$Request statFileEntity$Request = (StatFileEntity$Request) obj;
        return Intrinsics.areEqual(this.path, statFileEntity$Request.path) && this.recursive == statFileEntity$Request.recursive;
    }

    public int hashCode() {
        return (this.path.hashCode() * 31) + (this.recursive ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatFileEntity.Request(path='");
        sb.append(this.path);
        sb.append("', recursive='");
        sb.append(this.recursive);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public StatFileEntity$Request(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.recursive = z;
    }
}
