package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReadOnceShow extends BaseResponse {
    public final List<ShowUserData> show_users;

    private Object[] getObjects() {
        return new Object[]{this.show_users};
    }

    public final ReadOnceShow copy(List<ShowUserData> show_users) {
        Intrinsics.checkNotNullParameter(show_users, "show_users");
        return new ReadOnceShow(show_users);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReadOnceShow) {
            return CheckNpe.checkEqual(((ReadOnceShow) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("ReadOnceShow:%s", getObjects());
    }

    public final List<ShowUserData> getShow_users() {
        return this.show_users;
    }

    public ReadOnceShow() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public ReadOnceShow(List<ShowUserData> show_users) {
        Intrinsics.checkNotNullParameter(show_users, "show_users");
        this.show_users = show_users;
    }
}
