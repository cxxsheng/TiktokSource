package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HasReadData extends BaseResponse {
    public final List<Boolean> read_status;

    private Object[] getObjects() {
        return new Object[]{this.read_status};
    }

    public final HasReadData copy(List<Boolean> read_status) {
        Intrinsics.checkNotNullParameter(read_status, "read_status");
        return new HasReadData(read_status);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HasReadData) {
            return CheckNpe.checkEqual(((HasReadData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("HasReadData:%s", getObjects());
    }

    public final List<Boolean> getRead_status() {
        return this.read_status;
    }

    public HasReadData() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public HasReadData(List<Boolean> read_status) {
        Intrinsics.checkNotNullParameter(read_status, "read_status");
        this.read_status = read_status;
    }
}
