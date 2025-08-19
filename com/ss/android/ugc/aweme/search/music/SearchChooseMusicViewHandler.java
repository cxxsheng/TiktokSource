package com.ss.android.ugc.aweme.search.music;

import X.C0JY2;
import X.C0ZG4;
import X.C0ZG8;
import X.C0ZGF;
import X.C0ZGG;
import X.C0ZGH;
import X.C0ZGI;
import X.C0ZGN;
import X.C0ZGP;
import X.C0ZGV;
import X.C1335550kkY;
import X.C1DO7;
import X.C781720Uel;
import X.C812620VnV;
import X.C873610Y8u;
import X.C885600Yhv;
import X.C892830Yta;
import X.InterfaceC2194661Ao9;
import X.InterfaceC885660Yi1;
import X.InterfaceC900980ZGb;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.ISearchMusicDependService;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicFragment;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.music.player.SearchChooseMusicPlayer;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@SingleCreationIgnoreTag
/* loaded from: classes15.dex */
public final class SearchChooseMusicViewHandler implements C0ZGG {
    public final Fragment LIZ;
    public final C885600Yhv LIZIZ;
    public final IMusicExternalService LIZJ;
    public final ICollectMusicManager LIZLLL;
    public final ISearchMusicDependService LJ;
    public RecyclerView LJFF;
    public String LJI;
    public final C0ZG4 LJII;
    public C0JY2 LJIIIIZZ;
    public final C781720Uel LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public DynamicDocument LJIIL;
    public final C0ZGI LJIILIIL;

    public final SearchMusicBulletPlayerHelper LJ() {
        return (SearchMusicBulletPlayerHelper) this.LJIIJ.getValue();
    }

    @Override // X.C0JY2
    public final void pauseMusic() {
        LJFF(false);
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelperLJ = LJ();
        if (searchMusicBulletPlayerHelperLJ != null) {
            searchMusicBulletPlayerHelperLJ.fl1(2);
        }
        SearchJson.LIZ.getClass();
        EventBusWrapper.post(new C892830Yta(SearchJson.LJFF(null, "music_extra", SearchJson.LJFF(null, "id_str", -1))));
    }

    public final JSONObject LIZLLL() throws JSONException {
        long jLongValue;
        boolean z;
        SearchChooseMusicPlayer searchChooseMusicPlayer;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        Long lValueOf;
        Pair<C0ZGP, String> value;
        C0ZGP first;
        Pair<C0ZGP, String> value2;
        String second;
        JSONObject jSONObject = new JSONObject();
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelperLJ = LJ();
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        if (searchMusicBulletPlayerHelperLJ != null && (value2 = searchMusicBulletPlayerHelperLJ.a.getValue()) != null && (second = value2.getSecond()) != null) {
            str = second;
        }
        jSONObject.put("playing_music_id", str);
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelperLJ2 = LJ();
        int i = -1;
        if (searchMusicBulletPlayerHelperLJ2 != null && (value = searchMusicBulletPlayerHelperLJ2.a.getValue()) != null && (first = value.getFirst()) != null) {
            i = first.LIZ;
        }
        jSONObject.put("playing_music_status", i);
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelperLJ3 = LJ();
        JSONObject jSONObject2 = null;
        if (searchMusicBulletPlayerHelperLJ3 != null && (jSONObject2 = searchMusicBulletPlayerHelperLJ3.k) == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject.put("latest_playing_music_extra", jSONObject2);
        if (LJ() != null && (searchChooseMusicPlayer = C0ZGN.LIZ) != null && (interfaceC2194661Ao9LJ = searchChooseMusicPlayer.LIZ().LJ()) != null && (lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getCurrentPlaybackTime())) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("current_time", jLongValue / 1000);
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = this.LIZIZ.g;
        if (searchChooseMusicExtraInfo != null) {
            z = searchChooseMusicExtraInfo.p;
        } else {
            z = true;
        }
        jSONObject.put("showClipIcon", z);
        return jSONObject;
    }

    @Subscribe
    public final void updateMusicRawData(C0ZGH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJIIIZ.LIZIZ(event.LIZ, event.LIZIZ, event.LIZJ);
    }

    @Subscribe
    public final void updateMusicCollectStatus(C812620VnV event) {
        MusicModel.CollectionType collectionType;
        Intrinsics.checkNotNullParameter(event, "event");
        MusicModel musicModel = new MusicModel();
        musicModel.setMusicId(event.LIZ);
        if (event.LIZIZ == 1) {
            collectionType = MusicModel.CollectionType.COLLECTED;
        } else {
            collectionType = MusicModel.CollectionType.NOT_COLLECTED;
        }
        musicModel.setCollectionType(collectionType);
        EventBusWrapper.postSticky(new C1335550kkY(event.LIZIZ, musicModel));
    }

    public final C0ZGV LIZJ(String mid) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        String mid2;
        Music music;
        RecyclerView recyclerView = this.LJFF;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (iFindFirstVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C0ZGV) {
                        C0ZGV c0zgv = (C0ZGV) viewHolderFindViewHolderForAdapterPosition;
                        c0zgv.getClass();
                        Intrinsics.checkNotNullParameter(mid, "mid");
                        MusicModel musicModel = c0zgv.D;
                        if (musicModel != null && (music = musicModel.getMusic()) != null) {
                            mid2 = music.getMid();
                        } else {
                            mid2 = null;
                        }
                        if (Intrinsics.areEqual(mid, mid2)) {
                            return c0zgv;
                        }
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    }
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        return null;
    }

    public final void LJFF(boolean z) {
        String mid;
        C0ZGV c0zgvLIZJ;
        int i;
        Music music;
        SearchChooseMusicPlayer searchChooseMusicPlayer = C0ZGN.LIZ;
        String mid2 = null;
        if (searchChooseMusicPlayer != null && (((mid = searchChooseMusicPlayer.LIZIZ) != null || ((music = searchChooseMusicPlayer.LIZ) != null && (mid = music.getMid()) != null)) && (c0zgvLIZJ = LIZJ(mid)) != null)) {
            if (z) {
                i = 3;
            } else {
                i = 4;
            }
            int i2 = C0ZGV.I;
            c0zgvLIZJ.u2(i, true);
            C0ZGV.s2(mid);
        }
        if (z) {
            SearchChooseMusicPlayer searchChooseMusicPlayer2 = C0ZGN.LIZ;
            if (searchChooseMusicPlayer2 != null) {
                Music music2 = searchChooseMusicPlayer2.LIZ;
                if (music2 != null) {
                    mid2 = music2.getMid();
                }
                searchChooseMusicPlayer2.LIZIZ = mid2;
                searchChooseMusicPlayer2.LIZ().LJIIIIZZ();
                return;
            }
            return;
        }
        SearchChooseMusicPlayer searchChooseMusicPlayer3 = C0ZGN.LIZ;
        if (searchChooseMusicPlayer3 == null) {
            return;
        }
        searchChooseMusicPlayer3.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0ZG4] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0ZGI] */
    public SearchChooseMusicViewHandler(Fragment fragment, C885600Yhv host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = fragment;
        this.LIZIZ = host;
        this.LIZJ = (IMusicExternalService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IMusicExternalService.class));
        this.LIZLLL = (ICollectMusicManager) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ICollectMusicManager.class));
        this.LJ = (ISearchMusicDependService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchMusicDependService.class));
        this.LJII = new InterfaceC885660Yi1() { // from class: X.0ZG4
            @Override // X.InterfaceC885660Yi1
            public final void LIZ(String keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                C885600Yhv c885600Yhv = this.LIZ.LIZIZ;
                c885600Yhv.getClass();
                SearchChooseMusicFragment searchChooseMusicFragment = c885600Yhv.b;
                if (searchChooseMusicFragment != null) {
                    searchChooseMusicFragment.fL(keyword, "correct", null, null, null);
                }
            }
        };
        this.LJIIIZ = new C781720Uel();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 988));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 989));
        if (C0ZGN.LIZ == null) {
            C0ZGN.LIZ = new SearchChooseMusicPlayer();
        }
        C873610Y8u videoPlayManager = host.e;
        Intrinsics.checkNotNullParameter(videoPlayManager, "videoPlayManager");
        C0ZGN.LIZIZ = videoPlayManager;
        C0ZGN.LIZLLL = this;
        this.LJIILIIL = new InterfaceC900980ZGb() { // from class: X.0ZGI
            @Override // X.InterfaceC900980ZGb
            public final void c0(String mid) {
                Intrinsics.checkNotNullParameter(mid, "mid");
                C0ZGV c0zgvLIZJ = this.LIZ.LIZJ(mid);
                if (c0zgvLIZJ != null) {
                    int i = C0ZGV.I;
                    c0zgvLIZJ.u2(2, true);
                }
            }

            @Override // X.InterfaceC900980ZGb
            public final void onPlayCompleted(String mid) {
                Intrinsics.checkNotNullParameter(mid, "mid");
                C0ZGV c0zgvLIZJ = this.LIZ.LIZJ(mid);
                if (c0zgvLIZJ != null) {
                    int i = C0ZGV.I;
                    c0zgvLIZJ.u2(4, true);
                    C0ZGV.s2(mid);
                }
            }

            @Override // X.InterfaceC900980ZGb
            public final void onFailed(String mid, String failedMsg) {
                Intrinsics.checkNotNullParameter(mid, "mid");
                Intrinsics.checkNotNullParameter(failedMsg, "failedMsg");
                C0ZGV c0zgvLIZJ = this.LIZ.LIZJ(mid);
                if (c0zgvLIZJ != null) {
                    int i = C0ZGV.I;
                    c0zgvLIZJ.u2(5, true);
                }
            }

            @Override // X.InterfaceC900980ZGb
            public final void LIZ(long j, String mid) {
                MusicModel musicModel;
                Music music;
                Intrinsics.checkNotNullParameter(mid, "mid");
                C0ZGV c0zgvLIZJ = this.LIZ.LIZJ(mid);
                if (c0zgvLIZJ != null && !c0zgvLIZJ.F && (musicModel = c0zgvLIZJ.D) != null && (music = musicModel.getMusic()) != null && j > C0ZGJ.LIZ(music)) {
                    SearchChooseMusicPlayer searchChooseMusicPlayer = C0ZGN.LIZ;
                    if (searchChooseMusicPlayer != null) {
                        searchChooseMusicPlayer.LIZJ();
                    }
                    c0zgvLIZJ.w2(4, true);
                    String mid2 = music.getMid();
                    if (mid2 == null) {
                        mid2 = "";
                    }
                    C0ZGV.s2(mid2);
                }
            }
        };
    }

    @Override // X.C0ZGG
    public final void LIZIZ(MusicModel musicModel, C1DO7 editCallback, Map<String, Object> musicExtraParams) {
        C0ZGF c0zgf;
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
        if (musicModel == null) {
            return;
        }
        LJFF(false);
        C885600Yhv c885600Yhv = this.LIZIZ;
        c885600Yhv.getClass();
        SearchChooseMusicFragment searchChooseMusicFragment = c885600Yhv.b;
        if (searchChooseMusicFragment != null && (c0zgf = searchChooseMusicFragment.k) != null) {
            c0zgf.LIZ(musicModel, editCallback, searchChooseMusicFragment.d.e.LJ, musicExtraParams);
        }
    }

    @Override // X.C0JY2
    public final void LIZ(MusicModel musicModel, Integer num, String str, Map<String, Object> musicExtraParams) {
        C0ZGF c0zgf;
        Intrinsics.checkNotNullParameter(musicExtraParams, "musicExtraParams");
        if (musicModel == null) {
            return;
        }
        int iIntValue = 0;
        LJFF(false);
        C885600Yhv c885600Yhv = this.LIZIZ;
        c885600Yhv.getClass();
        SearchChooseMusicFragment searchChooseMusicFragment = c885600Yhv.b;
        if (searchChooseMusicFragment != null && (c0zgf = searchChooseMusicFragment.k) != null) {
            if (num != null) {
                iIntValue = num.intValue();
            }
            C0ZG8 c0zg8 = searchChooseMusicFragment.d.e;
            c0zgf.LIZIZ(musicModel, str, iIntValue, c0zg8.LIZLLL, c0zg8.LJ, musicExtraParams);
        }
    }
}
