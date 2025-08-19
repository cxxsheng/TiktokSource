package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C0DWW;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PlayletState implements State {
    public final String enterFrom;
    public final String enterMethod;
    public final ListState<SeriesStructV2, C2361021HNp> listState;
    public final String searchKeyword;

    private Object[] getObjects() {
        return new Object[]{this.enterFrom, this.enterMethod, this.searchKeyword, this.listState};
    }

    public final PlayletState copy(String enterFrom, String enterMethod, String searchKeyword, ListState<SeriesStructV2, C2361021HNp> listState) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new PlayletState(enterFrom, enterMethod, searchKeyword, listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayletState) {
            return CheckNpe.checkEqual(((PlayletState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayletState:%s,%s,%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final ListState<SeriesStructV2, C2361021HNp> getListState() {
        return this.listState;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public PlayletState() {
        this("", "", "", new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public PlayletState(String enterFrom, String enterMethod, String searchKeyword, ListState<SeriesStructV2, C2361021HNp> listState) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.searchKeyword = searchKeyword;
        this.listState = listState;
    }
}
