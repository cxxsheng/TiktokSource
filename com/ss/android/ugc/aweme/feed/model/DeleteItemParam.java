package com.ss.android.ugc.aweme.feed.model;

import X.C0LNP;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DeleteItemParam {
    public final Aweme aweme;
    public final C0LNP deleteItemCallback;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteItemParam)) {
            return false;
        }
        DeleteItemParam deleteItemParam = (DeleteItemParam) obj;
        return Intrinsics.areEqual(this.aweme, deleteItemParam.aweme) && Intrinsics.areEqual(this.deleteItemCallback, deleteItemParam.deleteItemCallback);
    }

    public final int hashCode() {
        int iHashCode = this.aweme.hashCode() * 31;
        C0LNP c0lnp = this.deleteItemCallback;
        return iHashCode + (c0lnp == null ? 0 : c0lnp.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteItemParam(aweme=");
        sb.append(this.aweme);
        sb.append(", deleteItemCallback=");
        sb.append(this.deleteItemCallback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZJ() {
        return this.aweme;
    }

    public final C0LNP LIZLLL() {
        return this.deleteItemCallback;
    }

    public DeleteItemParam(Aweme aweme, C0LNP c0lnp) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.aweme = aweme;
        this.deleteItemCallback = c0lnp;
    }
}
