package com.ss.android.ugc.aweme.musiclist;

import X.C2194521Anv;
import X.C2194581Ao1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaSearchPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlaylistProvider implements IPlaylistProvider {
    public static PlaylistProvider LIZLLL() {
        return new PlaylistProvider();
    }

    public static IPlaylistProvider LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlaylistProvider.class, false);
        if (serviceFromMap != null) {
            return (IPlaylistProvider) serviceFromMap;
        }
        return new PlaylistProvider();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IPlaylistProvider
    public final LunaSearchPlaylist LIZ(List dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        return new LunaSearchPlaylist(dataSet);
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IPlaylistProvider
    public final RecommendPlaylist LIZIZ(List dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        RecommendPlaylist recommendPlaylist = new RecommendPlaylist();
        ArrayList arrayList = new ArrayList();
        Iterator it = dataSet.iterator();
        while (it.hasNext()) {
            C2194581Ao1 c2194581Ao1 = (C2194581Ao1) it.next();
            if ((c2194581Ao1 instanceof C2194521Anv) && c2194581Ao1 != null) {
                arrayList.add(c2194581Ao1);
            }
        }
        recommendPlaylist.LJFF(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        return recommendPlaylist;
    }
}
