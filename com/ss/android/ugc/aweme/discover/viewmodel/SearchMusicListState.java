package com.ss.android.ugc.aweme.discover.viewmodel;

import X.C0DWW;
import X.C1217300hfp;
import X.C2361091HNw;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SearchMusicListState implements State {
    public final ListState<SearchMusic, C2361091HNw> listState;
    public final C1217300hfp searchParam;

    private Object[] getObjects() {
        return new Object[]{this.listState, this.searchParam};
    }

    public final SearchMusicListState copy(ListState<SearchMusic, C2361091HNw> listState, C1217300hfp searchParam) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        return new SearchMusicListState(listState, searchParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchMusicListState) {
            return CheckNpe.checkEqual(((SearchMusicListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchMusicListState:%s,%s", getObjects());
    }

    public final ListState<SearchMusic, C2361091HNw> getListState() {
        return this.listState;
    }

    public final C1217300hfp getSearchParam() {
        return this.searchParam;
    }

    public SearchMusicListState() {
        this(new ListState(new C2361091HNw(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1217300hfp("", 0, 126));
    }

    public SearchMusicListState(ListState<SearchMusic, C2361091HNw> listState, C1217300hfp searchParam) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.listState = listState;
        this.searchParam = searchParam;
    }
}
