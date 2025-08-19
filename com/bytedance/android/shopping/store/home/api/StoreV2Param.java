package com.bytedance.android.shopping.store.home.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV2Param extends StoreBaseParam {
    public final String authorId;
    public final String secAuthorId;

    public final Object[] LIZ() {
        return new Object[]{this.authorId, this.secAuthorId};
    }

    public final StoreV2Param copy(String authorId, String secAuthorId) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        return new StoreV2Param(authorId, secAuthorId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StoreV2Param) {
            return CheckNpe.checkEqual(((StoreV2Param) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StoreV2Param:%s,%s", LIZ());
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public StoreV2Param(String authorId, String secAuthorId) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
    }
}
