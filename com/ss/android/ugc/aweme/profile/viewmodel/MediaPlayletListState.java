package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaPlayletListState implements State {
    public final String enterFrom;
    public final ListState<SeriesStructV2, C2361021HNp> listState;
    public final MediaPlayletList mediaMixOfFirstPage;
    public final String suid;
    public final String uid;

    private Object[] getObjects() {
        return new Object[]{this.uid, this.suid, this.enterFrom, this.mediaMixOfFirstPage, this.listState};
    }

    public final MediaPlayletListState copy(String uid, String suid, String enterFrom, MediaPlayletList mediaMixOfFirstPage, ListState<SeriesStructV2, C2361021HNp> listState) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(suid, "suid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mediaMixOfFirstPage, "mediaMixOfFirstPage");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new MediaPlayletListState(uid, suid, enterFrom, mediaMixOfFirstPage, listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaPlayletListState) {
            return CheckNpe.checkEqual(((MediaPlayletListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaPlayletListState:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ListState<SeriesStructV2, C2361021HNp> getListState() {
        return this.listState;
    }

    public final MediaPlayletList getMediaMixOfFirstPage() {
        return this.mediaMixOfFirstPage;
    }

    public final String getSuid() {
        return this.suid;
    }

    public final String getUid() {
        return this.uid;
    }

    public MediaPlayletListState() {
        this("", "", "", new MediaPlayletList(null, 0L, 0, null), new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public MediaPlayletListState(String uid, String suid, String enterFrom, MediaPlayletList mediaMixOfFirstPage, ListState<SeriesStructV2, C2361021HNp> listState) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(suid, "suid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mediaMixOfFirstPage, "mediaMixOfFirstPage");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.uid = uid;
        this.suid = suid;
        this.enterFrom = enterFrom;
        this.mediaMixOfFirstPage = mediaMixOfFirstPage;
        this.listState = listState;
    }
}
