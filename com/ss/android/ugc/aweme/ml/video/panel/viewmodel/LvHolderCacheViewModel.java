package com.ss.android.ugc.aweme.ml.video.panel.viewmodel;

import X.C1695730u7U;
import X.InterfaceC850420XHp;
import androidx.lifecycle.ViewModel;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.EpisodeInfoList;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS35S0001000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LvHolderCacheViewModel extends ViewModel implements InterfaceC850420XHp {
    public final ConcurrentHashMap<String, MetaInfo2> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, EpisodeInfoList> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Aweme> c = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Aweme> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, AwemeListResp> e = new ConcurrentHashMap<>();
    public final LRUCache<String, AwemeListResp> f = new LRUCache<>(3);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        this.b.clear();
        this.e.clear();
        this.c.clear();
        this.d.clear();
    }

    @Override // X.InterfaceC850420XHp
    public final MetaInfo2 HQ0(String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        return this.a.get(albumId);
    }

    @Override // X.InterfaceC850420XHp
    public final Aweme sv(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.c.get(aid);
    }

    @Override // X.InterfaceC850420XHp
    public final boolean tx0(Aweme currentItem) {
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        if (yd0(currentItem) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC850420XHp
    public final void uN(String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.a.remove(albumId);
    }

    @Override // X.InterfaceC850420XHp
    public final Aweme yd0(Aweme currentItem) {
        List<Aweme> awemeList;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        int iBinarySearch$default;
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        AwemeListResp awemeListRespLIZIZ = this.f.LIZIZ(C1695730u7U.LJIIZILJ(currentItem));
        if (awemeListRespLIZIZ != null && (awemeList = awemeListRespLIZIZ.getAwemeList()) != null && (lVideoBriefStruct = currentItem.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(awemeList, 0, 0, new ALambdaS35S0001000_20(episodeInfoStructNew.rank, 4), 3, (Object) null)) >= 0) {
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, iBinarySearch$default + 1);
        }
        return null;
    }

    @Override // X.InterfaceC850420XHp
    public final void LLIIIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String strLJIJJ = C1695730u7U.LJIJJ(aweme);
        if (this.c.get(strLJIJJ) != null) {
            this.c.put(strLJIJJ, aweme);
        }
        if (this.d.get(strLJIJJ) != null) {
            this.d.put(strLJIJJ, aweme);
        }
        List<Aweme> awemeList = null;
        for (Map.Entry<String, AwemeListResp> entry : this.e.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), C1695730u7U.LJIIZILJ(aweme))) {
                awemeList = entry.getValue().getAwemeList();
            }
        }
        if (awemeList != null) {
            Iterator<Aweme> it = awemeList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(C1695730u7U.LJIJJ(it.next()), strLJIJJ)) {
                    if (i >= 0 && i < awemeList.size()) {
                        awemeList.remove(i);
                        awemeList.add(i, aweme);
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    @Override // X.InterfaceC850420XHp
    public final void WP(Aweme aweme, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.c.put(aid, aweme);
    }

    @Override // X.InterfaceC850420XHp
    public final void jK(String albumId, AwemeListResp awemeListResp) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(awemeListResp, "awemeListResp");
        this.f.LIZJ(albumId, awemeListResp);
    }

    @Override // X.InterfaceC850420XHp
    public final void ku0(String albumId, AwemeListResp list) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(list, "list");
        this.e.put(albumId, list);
    }

    @Override // X.InterfaceC850420XHp
    public final void tP(String albumId, EpisodeInfoList list) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(list, "list");
        this.b.put(albumId, list);
    }

    @Override // X.InterfaceC850420XHp
    public final void zA(Aweme aweme, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.d.put(aid, aweme);
    }

    @Override // X.InterfaceC850420XHp
    public final void pu(String albumId, MetaInfo2 metaInfo) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.a.put(albumId, metaInfo);
        EpisodeInfoList episodeInfoList = metaInfo.getEpisodeInfoList();
        if (episodeInfoList != null && metaInfo.getEpisodePageType() == 0) {
            tP(albumId, episodeInfoList);
        }
    }

    @Override // X.InterfaceC850420XHp
    public final EpisodeInfoList hi1(int i, String albumId) {
        List<EpisodeInfoStructNew> episodeList;
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        EpisodeInfoList episodeInfoList = this.b.get(albumId);
        if (episodeInfoList != null && (episodeList = episodeInfoList.getEpisodeList()) != null) {
            Iterator<T> it = episodeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((EpisodeInfoStructNew) next).rank == i) {
                    if (next != null) {
                        return episodeInfoList;
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC850420XHp
    public final AwemeListResp o00(int i, String albumId) {
        List<Aweme> awemeList;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        AwemeListResp awemeListResp = this.e.get(albumId);
        if (awemeListResp != null && (awemeList = awemeListResp.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                LVideoBriefStruct lVideoBriefStruct = ((Aweme) next).lvideoBrief;
                if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.rank == i) {
                    if (next != null) {
                        return awemeListResp;
                    }
                }
            }
        }
        return null;
    }
}
