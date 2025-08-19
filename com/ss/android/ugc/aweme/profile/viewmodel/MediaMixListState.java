package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaMixListState implements State {
    public final String enterFrom;
    public final boolean hasRecentDeleteEntrance;
    public final List<Object> list;
    public final ListState<MixStruct, C2361021HNp> listState;
    public final String suid;
    public final String uid;

    private Object[] getObjects() {
        return new Object[]{this.uid, this.suid, this.enterFrom, this.list, this.listState, Boolean.valueOf(this.hasRecentDeleteEntrance)};
    }

    public final MediaMixListState copy(String uid, String suid, String enterFrom, List<? extends Object> list, ListState<MixStruct, C2361021HNp> listState, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(suid, "suid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new MediaMixListState(uid, suid, enterFrom, list, listState, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMixListState) {
            return CheckNpe.checkEqual(((MediaMixListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaMixListState:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getHasRecentDeleteEntrance() {
        return this.hasRecentDeleteEntrance;
    }

    public final List<Object> getList() {
        return this.list;
    }

    public final ListState<MixStruct, C2361021HNp> getListState() {
        return this.listState;
    }

    public final String getSuid() {
        return this.suid;
    }

    public final String getUid() {
        return this.uid;
    }

    public MediaMixListState() {
        this("", "", "", new ArrayList(), new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), false);
    }

    public MediaMixListState(String uid, String suid, String enterFrom, List<? extends Object> list, ListState<MixStruct, C2361021HNp> listState, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(suid, "suid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.uid = uid;
        this.suid = suid;
        this.enterFrom = enterFrom;
        this.list = list;
        this.listState = listState;
        this.hasRecentDeleteEntrance = z;
    }
}
