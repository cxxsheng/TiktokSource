package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C0DWW;
import X.C1656320t5v;
import X.C2361071HNu;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaMixAndNewMixState implements State {
    public final String enterFrom;
    public final String enterMethod;
    public final C1656320t5v lastSeenMix;
    public final ListState<Object, C2361071HNu> listState;
    public final String searchKeyword;

    private Object[] getObjects() {
        return new Object[]{this.enterFrom, this.enterMethod, this.searchKeyword, this.listState, this.lastSeenMix};
    }

    public final MediaMixAndNewMixState copy(String enterFrom, String enterMethod, String searchKeyword, ListState<Object, C2361071HNu> listState, C1656320t5v lastSeenMix) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(lastSeenMix, "lastSeenMix");
        return new MediaMixAndNewMixState(enterFrom, enterMethod, searchKeyword, listState, lastSeenMix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMixAndNewMixState) {
            return CheckNpe.checkEqual(((MediaMixAndNewMixState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaMixAndNewMixState:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final C1656320t5v getLastSeenMix() {
        return this.lastSeenMix;
    }

    public final ListState<Object, C2361071HNu> getListState() {
        return this.listState;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public MediaMixAndNewMixState() {
        this("", "", "", new ListState(new C2361071HNu(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1656320t5v("", "", -1L));
    }

    public MediaMixAndNewMixState(String enterFrom, String enterMethod, String searchKeyword, ListState<Object, C2361071HNu> listState, C1656320t5v lastSeenMix) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(lastSeenMix, "lastSeenMix");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.searchKeyword = searchKeyword;
        this.listState = listState;
        this.lastSeenMix = lastSeenMix;
    }
}
