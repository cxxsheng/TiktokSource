package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C0DWW;
import X.C1656320t5v;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaMixState implements State {
    public final String enterFrom;
    public final String enterMethod;
    public final C1656320t5v lastSeenMix;
    public final ListState<MixStruct, C2361021HNp> listState;
    public final String searchKeyword;

    private Object[] getObjects() {
        return new Object[]{this.enterFrom, this.enterMethod, this.searchKeyword, this.listState, this.lastSeenMix};
    }

    public final MediaMixState copy(String enterFrom, String enterMethod, String searchKeyword, ListState<MixStruct, C2361021HNp> listState, C1656320t5v lastSeenMix) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(lastSeenMix, "lastSeenMix");
        return new MediaMixState(enterFrom, enterMethod, searchKeyword, listState, lastSeenMix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMixState) {
            return CheckNpe.checkEqual(((MediaMixState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaMixState:%s,%s,%s,%s,%s", getObjects());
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

    public final ListState<MixStruct, C2361021HNp> getListState() {
        return this.listState;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public MediaMixState() {
        this("", "", "", new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1656320t5v("", "", -1L));
    }

    public MediaMixState(String enterFrom, String enterMethod, String searchKeyword, ListState<MixStruct, C2361021HNp> listState, C1656320t5v lastSeenMix) {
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
