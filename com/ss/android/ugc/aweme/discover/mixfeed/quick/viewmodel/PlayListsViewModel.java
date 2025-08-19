package com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel;

import X.C0ZIJ;
import X.C2194581Ao1;
import X.C901620ZIn;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195991AqI;
import X.InterfaceC873680Y9b;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchSodaMusicApi;
import com.ss.android.ugc.aweme.discover.model.PlayListSearchInfo;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class PlayListsViewModel extends QViewModel implements InterfaceC2195991AqI, InterfaceC2188361Adz {
    public int g;
    public ItemMobParam j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9432m;
    public int n;
    public long o;
    public Disposable p;
    public boolean q;
    public Function0<? extends InterfaceC873680Y9b> r;
    public final NextLiveData<List<SearchMusicAladdinPlayList>> a = new NextLiveData<>();
    public final NextLiveData<SearchMusicAladdinPlayList> b = new NextLiveData<>();
    public final NextLiveData<MDMediaStruct> c = new NextLiveData<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(205));
    public final NextLiveData<CollectStatus> e = new NextLiveData<>();
    public final NextLiveData<Boolean> f = new NextLiveData<>();
    public final NextLiveData<Integer> h = new NextLiveData<>();
    public final NextLiveData<Long> i = new NextLiveData<>();

    @Override // X.InterfaceC2188361Adz
    public final void loadMore(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // X.InterfaceC2195991AqI
    public final boolean rq0(int i, String str, WeakReference weakReference) {
        return false;
    }

    public final IMusicListPlayerController Zk1() {
        return (IMusicListPlayerController) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Zk1().detach();
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void pauseMusic() {
        if (Zk1().LJIILL() != PlaybackStatus.PAUSE && Zk1().LJIILL() != PlaybackStatus.STOPPED) {
            Zk1().pause();
            this.f.setValue(Boolean.FALSE);
        }
    }

    public final void bl1() {
        Long lValueOf;
        if (Zk1().LJIILL() == PlaybackStatus.PLAYING) {
            return;
        }
        if (Zk1().LJIILL() == PlaybackStatus.PAUSE) {
            Zk1().resume();
            this.f.setValue(Boolean.TRUE);
        } else {
            MDMediaStruct value = this.c.getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playMusic: music:");
                MDMusic music = value.getMusic();
                if (music != null) {
                    lValueOf = Long.valueOf(music.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                StringBuilderCache.release(sb);
                Zk1().LJIILJJIL(value);
                this.f.setValue(Boolean.TRUE);
                this.o = 0L;
            }
        }
        Function0<? extends InterfaceC873680Y9b> function0 = this.r;
        if (function0 != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LIZLLL(function0.invoke());
            searchMediaCenter.LJIIL();
        }
    }

    public final void dl1() {
        SearchMusicAladdinPlayList searchMusicAladdinPlayList;
        Object objFirst;
        List<MDMediaStruct> mediaList;
        List<MDMediaStruct> mediaList2;
        String musicName;
        List<MDMediaStruct> mediaList3;
        List<SearchMusicAladdinPlayList> value = this.a.getValue();
        if (value != null) {
            this.n = (this.n + 1) % value.size();
            NextLiveData<SearchMusicAladdinPlayList> nextLiveData = this.b;
            List<SearchMusicAladdinPlayList> value2 = this.a.getValue();
            if (value2 != null) {
                searchMusicAladdinPlayList = value2.get(this.n);
            } else {
                searchMusicAladdinPlayList = null;
            }
            nextLiveData.setValue(searchMusicAladdinPlayList);
            MutableLiveData mutableLiveData = this.c;
            SearchMusicAladdinPlayList value3 = this.b.getValue();
            if (value3 != null && (mediaList3 = value3.getMediaList()) != null) {
                objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) mediaList3);
            } else {
                objFirst = null;
            }
            mutableLiveData.setValue(objFirst);
            SearchMusicAladdinPlayList value4 = this.b.getValue();
            if (value4 != null && (mediaList2 = value4.getMediaList()) != null) {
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
            SearchMusicAladdinPlayList value5 = this.b.getValue();
            if (value5 != null && (mediaList = value5.getMediaList()) != null) {
                IMusicListPlayerController.DefaultImpls.updatePlaylist$default(Zk1(), mediaList, null, Zk1().getCurrent(), null, null, 24, null);
            }
            MDMediaStruct value6 = this.c.getValue();
            if (value6 != null) {
                cl1(value6);
            }
        }
    }

    @Subscribe
    public final void onCollectStatusChanged(CollectStatusChanged ev) {
        String id;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Object value = ev.LJ.getValue();
        CollectStatus collectStatusLIZIZ = ev.LIZIZ();
        C2194581Ao1 current = Zk1().getCurrent();
        if (current != null) {
            id = current.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, value)) {
            NextLiveData<CollectStatus> nextLiveData = this.e;
            CollectStatus collectStatus = CollectStatus.COLLECTED;
            if (collectStatusLIZIZ != collectStatus) {
                collectStatus = CollectStatus.UNCOLLECTED;
            }
            nextLiveData.setValue(collectStatus);
        }
    }

    public final void cl1(MDMediaStruct mDMediaStruct) {
        Long lValueOf;
        if (mDMediaStruct != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playMusic: music:");
            MDMusic music = mDMediaStruct.getMusic();
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            StringBuilderCache.release(sb);
            Zk1().LJIILJJIL(mDMediaStruct);
            this.f.setValue(Boolean.TRUE);
            this.o = 0L;
        }
        Function0<? extends InterfaceC873680Y9b> function0 = this.r;
        if (function0 != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LIZLLL(function0.invoke());
            searchMediaCenter.LJIIL();
        }
    }

    public final void al1(String str) {
        String str2;
        String str3;
        String str4;
        String strInvoke;
        String str5;
        Integer numValueOf;
        PlayListSearchInfo playListSearchInfo;
        MDMusic music;
        Function1<? super Aweme, String> function1;
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(this.j);
        ItemMobParam itemMobParam = this.j;
        String playListId = null;
        lValueOf = null;
        Long lValueOf = null;
        playListId = null;
        if (itemMobParam != null) {
            str2 = itemMobParam.LJIILLIIL;
        } else {
            str2 = null;
        }
        searchResultShowMobEvent.LJJLIIIJL(str2);
        ItemMobParam itemMobParam2 = this.j;
        if (itemMobParam2 != null) {
            str3 = itemMobParam2.LJIILJJIL;
        } else {
            str3 = null;
        }
        searchResultShowMobEvent.LJJLIIIJ(str3);
        ItemMobParam itemMobParam3 = this.j;
        if (itemMobParam3 != null) {
            str4 = itemMobParam3.LJIIL;
        } else {
            str4 = null;
        }
        searchResultShowMobEvent.LJJLL(str4);
        ItemMobParam itemMobParam4 = this.j;
        if (itemMobParam4 != null && (function1 = itemMobParam4.LJIL) != null) {
            strInvoke = function1.invoke(null);
        } else {
            strInvoke = null;
        }
        searchResultShowMobEvent.LJLI(strInvoke);
        ItemMobParam itemMobParam5 = this.j;
        if (itemMobParam5 != null) {
            str5 = itemMobParam5.LJFF;
        } else {
            str5 = null;
        }
        searchResultShowMobEvent.LJJZ(str5);
        ItemMobParam itemMobParam6 = this.j;
        if (itemMobParam6 != null) {
            numValueOf = Integer.valueOf(itemMobParam6.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchResultShowMobEvent.LJJLIIJ(numValueOf);
        searchResultShowMobEvent.LJJIJIIJI("general_search");
        searchResultShowMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultShowMobEvent.LJZ("music_songlist");
        if (Intrinsics.areEqual(str, "music_player")) {
            MDMediaStruct value = this.c.getValue();
            if (value != null && (music = value.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            }
            searchResultShowMobEvent.LJLLILLLL(String.valueOf(lValueOf));
            searchResultShowMobEvent.LJLLJ(str);
        } else if (Intrinsics.areEqual(str, "list")) {
            SearchMusicAladdinPlayList value2 = this.b.getValue();
            if (value2 != null && (playListSearchInfo = value2.getPlayListSearchInfo()) != null) {
                playListId = playListSearchInfo.getPlayListId();
            }
            searchResultShowMobEvent.LJLLILLLL(playListId);
            searchResultShowMobEvent.LJLLJ(str);
        }
        searchResultShowMobEvent.post();
    }

    public final void fl1(Context context) {
        SearchMusicAladdinPlayList searchMusicAladdinPlayList;
        PlayListSearchInfo playListSearchInfo;
        String playListId;
        SearchBackgroundConfig searchBackgroundConfig;
        List<SearchBackgroundConfig> searchBackgroundConfigs;
        Intrinsics.checkNotNullParameter(context, "context");
        List<SearchMusicAladdinPlayList> value = this.a.getValue();
        if (value != null) {
            if (value.size() == 1) {
                DuxToast.showText(context, R.string.__res_0x7f117933);
                return;
            }
            if (this.f9432m) {
                dl1();
                SearchMusicAladdinPlayList value2 = this.b.getValue();
                if (value2 != null && (searchBackgroundConfigs = value2.getSearchBackgroundConfigs()) != null) {
                    searchBackgroundConfig = (SearchBackgroundConfig) CollectionsKt___CollectionsKt.firstOrNull((List) searchBackgroundConfigs);
                } else {
                    searchBackgroundConfig = null;
                }
                Yk1(context, searchBackgroundConfig);
                al1("music_player");
                al1("list");
                return;
            }
            if (this.q) {
                return;
            }
            this.q = true;
            int i = this.n + 1;
            List<SearchMusicAladdinPlayList> value3 = this.a.getValue();
            if (value3 != null && (searchMusicAladdinPlayList = value3.get(i)) != null && (playListSearchInfo = searchMusicAladdinPlayList.getPlayListSearchInfo()) != null && (playListId = playListSearchInfo.getPlayListId()) != null) {
                SearchSodaMusicApi.LIZ.getClass();
                String str = SearchApi.LIZ;
                try {
                    this.p = Single.fromObservable(((SearchSodaMusicApi) SearchApi.LJI().create(SearchSodaMusicApi.class)).searchMusicAladdinLoadMorePlayList(0, 50, playListId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS91S0201000_46(context, this, i, 1), 33), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 183), 33));
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchMusicAladdinPlayList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw ModelChecker.getCompatibleException(e);
                }
            }
        }
    }

    public static void Yk1(Context context, SearchBackgroundConfig searchBackgroundConfig) {
        FragmentActivity fragmentActivity;
        if (searchBackgroundConfig != null && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            EventBusWrapper.post(new C901620ZIn(searchBackgroundConfig));
            if (SearchAmbientRefactorAB.LIZ()) {
                AmbientBackgroundHelper ambientBackgroundHelper = C0ZIJ.LIZIZ(fragmentActivity).f;
                if (ambientBackgroundHelper != null) {
                    ambientBackgroundHelper.yl1(searchBackgroundConfig);
                    return;
                }
                return;
            }
            ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
            if (scrollHeadBgHelper == null) {
                return;
            }
            scrollHeadBgHelper.Al1(searchBackgroundConfig);
        }
    }

    public final void el1(int i, Context context, boolean z) {
        List<MDMediaStruct> mediaList;
        MDMediaStruct mDMediaStruct;
        List<SearchBackgroundConfig> searchBackgroundConfigs;
        List<MDMediaStruct> mediaList2;
        Intrinsics.checkNotNullParameter(context, "context");
        SearchMusicAladdinPlayList value = this.b.getValue();
        if (value != null && (mediaList = value.getMediaList()) != null) {
            int size = mediaList.size();
            if (i >= 0 && i < size) {
                NextLiveData<MDMediaStruct> nextLiveData = this.c;
                SearchMusicAladdinPlayList value2 = this.b.getValue();
                SearchBackgroundConfig searchBackgroundConfig = null;
                if (value2 != null && (mediaList2 = value2.getMediaList()) != null) {
                    mDMediaStruct = mediaList2.get(i);
                } else {
                    mDMediaStruct = null;
                }
                nextLiveData.setValue(mDMediaStruct);
                SearchMusicAladdinPlayList value3 = this.b.getValue();
                if (value3 != null && (searchBackgroundConfigs = value3.getSearchBackgroundConfigs()) != null) {
                    searchBackgroundConfig = (SearchBackgroundConfig) CollectionsKt___CollectionsKt.getOrNull(searchBackgroundConfigs, i);
                }
                Yk1(context, searchBackgroundConfig);
                if (z) {
                    cl1(this.c.getValue());
                }
            }
        }
    }
}
