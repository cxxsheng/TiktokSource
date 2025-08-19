package com.ss.android.ugc.aweme.setting.viewmodel;

import X.C0DWW;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.setting.model.AuthInfoModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuthInfoState implements State {
    public final ListState<AuthInfoModel, Payload> listState;

    private Object[] getObjects() {
        return new Object[]{this.listState};
    }

    public final AuthInfoState copy(ListState<AuthInfoModel, Payload> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new AuthInfoState(listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthInfoState) {
            return CheckNpe.checkEqual(((AuthInfoState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuthInfoState:%s", getObjects());
    }

    public final ListState<AuthInfoModel, Payload> getListState() {
        return this.listState;
    }

    public AuthInfoState() {
        this(new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public AuthInfoState(ListState<AuthInfoModel, Payload> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.listState = listState;
    }
}
