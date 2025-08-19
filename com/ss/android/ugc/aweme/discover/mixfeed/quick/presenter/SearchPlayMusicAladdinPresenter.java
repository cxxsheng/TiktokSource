package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.C1337660knx;
import X.C2194581Ao1;
import X.C2201791Aze;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class SearchPlayMusicAladdinPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 335));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 336));

    public final PlayListsViewModel T() {
        return (PlayListsViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        IMusicListPlayerController iMusicListPlayerController = (IMusicListPlayerController) this.b.getValue();
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.detach();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws JSONException {
        ItemMobParam itemMobParam;
        C2201791Aze c2201791Aze;
        a0 a0Var;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
        SearchMusicAladdinPlayList value;
        List<MDMediaStruct> mediaList;
        IMusicListPlayerController iMusicListPlayerController;
        C2194581Ao1 current;
        String str;
        String str2;
        String strInvoke;
        Function1<? super Aweme, String> function1;
        C2201791Aze c2201791Aze2;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData2;
        SearchMusicAladdinPlayList value2;
        List<MDMediaStruct> mediaList2;
        String musicName;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Object objFirst;
        NextLiveData<List<SearchMusicAladdinPlayList>> nextLiveData3;
        boolean z = qModel instanceof C2201791Aze;
        if (z && (c2201791Aze2 = (C2201791Aze) qModel) != null) {
            PlayListsViewModel playListsViewModelT = T();
            if (playListsViewModelT != null) {
                playListsViewModelT.j = c2201791Aze2.d;
            }
            PlayListsViewModel playListsViewModelT2 = T();
            if (playListsViewModelT2 != null && (nextLiveData3 = playListsViewModelT2.a) != null) {
                nextLiveData3.setValue(c2201791Aze2.a);
            }
            PlayListsViewModel playListsViewModelT3 = T();
            if (playListsViewModelT3 != null && (mutableLiveData = playListsViewModelT3.b) != null) {
                Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) c2201791Aze2.a);
                SearchMusicAladdinPlayList searchMusicAladdinPlayList = (SearchMusicAladdinPlayList) objFirst2;
                PlayListsViewModel playListsViewModelT4 = T();
                if (playListsViewModelT4 != null && (mutableLiveData2 = playListsViewModelT4.c) != null) {
                    List<MDMediaStruct> mediaList3 = searchMusicAladdinPlayList.getMediaList();
                    if (mediaList3 != null) {
                        objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) mediaList3);
                    } else {
                        objFirst = null;
                    }
                    mutableLiveData2.setValue(objFirst);
                }
                mutableLiveData.setValue(objFirst2);
            }
            PlayListsViewModel playListsViewModelT5 = T();
            if (playListsViewModelT5 != null && (nextLiveData2 = playListsViewModelT5.b) != null && (value2 = nextLiveData2.getValue()) != null && (mediaList2 = value2.getMediaList()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaList2, 10));
                Iterator<T> it = mediaList2.iterator();
                while (it.hasNext()) {
                    MDMusic music = ((MDMediaStruct) it.next()).getMusic();
                    if (music != null) {
                        musicName = music.getMusicName();
                    } else {
                        musicName = null;
                    }
                    arrayList.add(musicName);
                }
                CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
            }
        }
        PlayListsViewModel playListsViewModelT6 = T();
        if (playListsViewModelT6 != null) {
            itemMobParam = playListsViewModelT6.j;
        } else {
            itemMobParam = null;
        }
        IMusicListPlayerController iMusicListPlayerController2 = (IMusicListPlayerController) this.b.getValue();
        if (iMusicListPlayerController2 != null) {
            iMusicListPlayerController2.LJIJJ(T());
            C1337660knx c1337660knx = new C1337660knx(5, "music_songlist");
            c1337660knx.LIZJ = "music_songlist";
            c1337660knx.LIZLLL = "general_search";
            c1337660knx.LJ = "music_songlist";
            Pair[] pairArr = new Pair[1];
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_enter_from", "general_search");
            if (itemMobParam != null) {
                str = itemMobParam.LJIIL;
            } else {
                str = null;
            }
            jSONObject.put("search_id", str);
            if (itemMobParam != null) {
                str2 = itemMobParam.LJFF;
            } else {
                str2 = null;
            }
            jSONObject.put("search_keyword", str2);
            if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
                strInvoke = function1.invoke(null);
            } else {
                strInvoke = null;
            }
            jSONObject.put("search_result_id", strInvoke);
            jSONObject.put("token_type", "music_songlist");
            pairArr[0] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            c1337660knx.LJI = MapsKt__MapsKt.hashMapOf(pairArr);
            T();
            IMusicListPlayerController.DefaultImpls.attach$default(iMusicListPlayerController2, c1337660knx, null, 2, null);
            iMusicListPlayerController2.LJIL(PlayMode.SINGLE_LOOP, false);
            iMusicListPlayerController2.LJIIJ();
            iMusicListPlayerController2.LJJII(true);
        }
        PlayListsViewModel playListsViewModelT7 = T();
        if (playListsViewModelT7 != null && (nextLiveData = playListsViewModelT7.b) != null && (value = nextLiveData.getValue()) != null && (mediaList = value.getMediaList()) != null && (iMusicListPlayerController = (IMusicListPlayerController) this.b.getValue()) != null) {
            IMusicListPlayerController iMusicListPlayerController3 = (IMusicListPlayerController) this.b.getValue();
            if (iMusicListPlayerController3 != null) {
                current = iMusicListPlayerController3.getCurrent();
            } else {
                current = null;
            }
            IMusicListPlayerController.DefaultImpls.updatePlaylist$default(iMusicListPlayerController, mediaList, null, current, null, null, 24, null);
        }
        if (z && (c2201791Aze = (C2201791Aze) qModel) != null && (a0Var = c2201791Aze.b) != null) {
            a0Var.LJIJI(c2201791Aze.c);
        }
    }
}
