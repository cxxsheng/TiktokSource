package com.ss.android.ugc.aweme.search.music;

import X.C0Z53;
import X.C0ZG8;
import X.C1183670gna;
import X.C1183910gny;
import X.C1196550h8M;
import X.C1972707hK;
import X.C882420Ycn;
import X.InterfaceC970420bFd;
import Y.AConsumerS108S0100000_21;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicMultiVideoPlayStatus;
import com.ss.android.ugc.aweme.music.network.bean.MusicMultiVideoList;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseSearchMusicEvent;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes15.dex */
public final class SearchChooseMusicModel extends ViewModel {
    public SearchChooseMusicExtraInfo a;
    public Disposable b;
    public Disposable c;
    public C0Z53 d;
    public final C0ZG8 e = new C0ZG8();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(885));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(884));
    public final Lazy h = LazyKt__LazyJVMKt.lazy((SearchChooseMusicModel$adapterData$2) new Function0<MutableLiveData<Pair<? extends Boolean, ? extends ArrayList<Object>>>>() { // from class: com.ss.android.ugc.aweme.search.music.SearchChooseMusicModel$adapterData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Pair<? extends Boolean, ? extends ArrayList<Object>>> invoke() {
            return new MutableLiveData<>();
        }
    });
    public String i = "";

    /* loaded from: classes14.dex */
    public static final class Companion {
    }

    public final MutableLiveData<Pair<Boolean, ArrayList<Object>>> bl1() {
        return (MutableLiveData) this.h.getValue();
    }

    public final MutableLiveData<Integer> cl1() {
        return (MutableLiveData) this.f.getValue();
    }

    public final Observable<SearchMusicList> Yk1(boolean z) {
        boolean z2;
        int i;
        String str;
        String str2;
        String str3;
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = this.a;
        int i2 = 1;
        int i3 = 0;
        if (searchChooseMusicExtraInfo != null && searchChooseMusicExtraInfo.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1183670gna c1183670gna = new C1183670gna(this.e.LIZ);
        if (z) {
            i = 0;
        } else {
            i = this.e.LIZJ;
        }
        c1183670gna.LJJIZ(i);
        String str4 = this.e.LJ;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        c1183670gna.LJJIIZI(str4);
        c1183670gna.LJIILL(20);
        if (z2) {
            str = "aweme_lyric_sticker";
        } else {
            str = this.e.LIZIZ;
        }
        c1183670gna.LJJIJIIJI(str);
        if (z2) {
            str2 = "aweme_lyric";
        } else {
            str2 = "aweme_music_create";
        }
        c1183670gna.LJJIIZ(str2);
        c1183670gna.LJIJ("video_music");
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo2 = this.a;
        if (searchChooseMusicExtraInfo2 == null || !searchChooseMusicExtraInfo2.c || !this.e.LJII) {
            i2 = 0;
        }
        c1183670gna.LJJIL(i2);
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo3 = this.a;
        if (searchChooseMusicExtraInfo3 != null && (str3 = searchChooseMusicExtraInfo3.e) != null) {
            str5 = str3;
        }
        C1183910gny c1183910gny = c1183670gna.LJIIIZ;
        KProperty<?>[] kPropertyArr = C1183670gna.LJIILJJIL;
        c1183910gny.setValue(c1183670gna, kPropertyArr[6], str5);
        if (!z) {
            c1183670gna.LJJIIJZLJL(this.e.LJIIJ);
        }
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo4 = this.a;
        if (searchChooseMusicExtraInfo4 != null) {
            i3 = searchChooseMusicExtraInfo4.f;
        }
        c1183670gna.LJIIJ.setValue(c1183670gna, kPropertyArr[7], Integer.valueOf(i3));
        Observable<SearchMusicList> observableLIZLLL = SearchNiceRequestTools.LIZLLL(SearchToken.LIZJ, c1183670gna);
        if (observableLIZLLL == null) {
            Observable<SearchMusicList> observableJust = Observable.just(new SearchMusicList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        return observableLIZLLL;
    }

    public final ItemMobParam al1(int i, Object item) {
        MusicModel musicModel;
        LogPbBean logPbBean;
        String json;
        MusicModel musicModel2;
        Intrinsics.checkNotNullParameter(item, "item");
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        boolean z = item instanceof MusicModel;
        String str = null;
        if (z) {
            musicModel = (MusicModel) item;
        } else {
            musicModel = null;
        }
        String str2 = "";
        if ((musicModel == null || (logPbBean = musicModel.getLogPb()) == null) && (logPbBean = this.e.LIZLLL) == null) {
            logPbBean = new LogPbBean();
            logPbBean.setImprId("");
        }
        if (!z || (musicModel2 = (MusicModel) item) == null || (json = musicModel2.getLogPbStr()) == null) {
            json = GsonUtil.toJson(logPbBean);
        }
        String str3 = this.e.LJ;
        if (str3 != null) {
            str2 = str3;
        }
        itemMobParam.LJII = "search_music";
        String str4 = this.i;
        if (str4 != null) {
            itemMobParam.LJIJJ = str4;
        }
        itemMobParam.LJ = "video_music";
        itemMobParam.LJIIL = str2;
        itemMobParam.LJIILJJIL = str2;
        itemMobParam.LJIILL = logPbBean;
        Intrinsics.checkNotNull(json);
        itemMobParam.LJIILL(json);
        C0ZG8 c0zg8 = this.e;
        if (c0zg8.LJIIIZ) {
            i--;
        }
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(c0zg8.LIZ);
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = this.a;
        if (searchChooseMusicExtraInfo != null) {
            str = searchChooseMusicExtraInfo.d;
        }
        itemMobParam.LJJJI = str;
        return itemMobParam;
    }

    public final void dl1(SearchMusicList searchMusicList, boolean z) {
        String imprId;
        String str;
        String imprId2;
        String str2;
        ArrayList<Object> arrayList;
        boolean z2 = false;
        this.e.LJFF = false;
        cl1().setValue(0);
        if (searchMusicList != null) {
            this.e.LIZJ = searchMusicList.getCursor();
            this.e.LJI = searchMusicList.hasMore();
            C0ZG8 c0zg8 = this.e;
            LogPbBean logPbBean = searchMusicList.logPb;
            c0zg8.LIZLLL = logPbBean;
            if (z) {
                c0zg8.LJIIJ = searchMusicList.queryCorrectInfo;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                c0zg8.LJ = imprId;
                this.e.LJIIIIZZ = new ArrayList<>();
                List<SearchMusic> listLJJLIIJ = searchMusicList.LJJLIIJ();
                if (listLJJLIIJ != null && !listLJJLIIJ.isEmpty()) {
                    C0ZG8 c0zg82 = this.e;
                    QueryCorrectInfo queryCorrectInfo = searchMusicList.queryCorrectInfo;
                    if (queryCorrectInfo != null) {
                        z2 = true;
                    }
                    c0zg82.LJIIIZ = z2;
                    if (queryCorrectInfo != null && (arrayList = c0zg82.LJIIIIZZ) != null) {
                        arrayList.add(queryCorrectInfo);
                    }
                    final C0Z53 c0z53 = this.d;
                    if (c0z53 != null) {
                        c0z53.lt();
                        final GlobalDoodleConfig globalDoodleConfig = searchMusicList.globalDoodleConfig;
                        if (globalDoodleConfig != null && globalDoodleConfig.showFeedbackEntrance) {
                            final int i = globalDoodleConfig.showFeedBackEntranceType;
                            C1196550h8M c1196550h8M = C1196550h8M.a;
                            LifecycleOwner lifecycleOwner = c0z53.getLifecycleOwner();
                            String strCx = c0z53.cx();
                            InterfaceC970420bFd interfaceC970420bFd = new InterfaceC970420bFd() { // from class: X.0Z6w
                                @Override // X.InterfaceC970420bFd
                                public final void LIZ(boolean z3, String str3, int i2, C970430bFe c970430bFe) {
                                    if (z3 && str3 != null) {
                                        C0Z53 c0z532 = c0z53;
                                        int i3 = i;
                                        String strCx2 = c0z532.cx();
                                        GlobalDoodleConfig globalDoodleConfig2 = globalDoodleConfig;
                                        c0z532.K5(new FeelGoodEntranceParams(i3, str3, strCx2, i2, globalDoodleConfig2.feedbackEntranceTitle, globalDoodleConfig2.feedbackEntranceSubtitle, globalDoodleConfig2.feedbackParams, globalDoodleConfig2.feedbackEntranceShowTipsType, globalDoodleConfig2.feedbackEntranceShowTipsStartDelay, globalDoodleConfig2.feedbackEntranceShowTipsDuration, globalDoodleConfig2.feedbackEntranceIcon, null, null, null, null, null, null, null, 522240));
                                    }
                                }
                            };
                            C0ZG8 c0zg83 = this.e;
                            c1196550h8M.LJIJJ(i, lifecycleOwner, interfaceC970420bFd, null, strCx, c0zg83.LJ, c0zg83.LIZ);
                        }
                    }
                    Zk1(searchMusicList, z, this.e.LIZLLL);
                } else {
                    cl1().setValue(3);
                    this.e.LJIIIZ = false;
                }
                ItemMobParam.LJLIL.getClass();
                ItemMobParam itemMobParam = new ItemMobParam();
                SearchChooseMusicExtraInfo searchChooseMusicExtraInfo = this.a;
                String str3 = "";
                if (searchChooseMusicExtraInfo == null || (str = searchChooseMusicExtraInfo.b) == null) {
                    str = "";
                }
                itemMobParam.LJII = str;
                String enterMethod = this.e.LIZIZ;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                itemMobParam.LJIIIIZZ = enterMethod;
                String str4 = this.e.LJ;
                if (str4 == null) {
                    str4 = "";
                }
                itemMobParam.LJIILJJIL = str4;
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                LogPbBean logPbBean2 = this.e.LIZLLL;
                if (logPbBean2 == null || (imprId2 = logPbBean2.getImprId()) == null) {
                    imprId2 = "";
                }
                String strLJFF = c882420Ycn.LJFF(imprId2);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogPbString(...)");
                itemMobParam.LJIILL(strLJFF);
                itemMobParam.LJIJ(this.e.LIZ);
                SearchChooseMusicExtraInfo searchChooseMusicExtraInfo2 = this.a;
                if (searchChooseMusicExtraInfo2 != null && (str2 = searchChooseMusicExtraInfo2.d) != null) {
                    str3 = str2;
                }
                itemMobParam.LJJJI = str3;
                C0ZG8 c0zg84 = this.e;
                String str5 = c0zg84.LJIIJJI;
                String str6 = c0zg84.LJIIL;
                SearchChooseSearchMusicEvent searchChooseSearchMusicEvent = new SearchChooseSearchMusicEvent(itemMobParam);
                searchChooseSearchMusicEvent.LJJIJIIJI(itemMobParam.LJII);
                searchChooseSearchMusicEvent.LJJJLZIJ(itemMobParam.LJIIIIZZ);
                searchChooseSearchMusicEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
                searchChooseSearchMusicEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
                searchChooseSearchMusicEvent.LJJZ(itemMobParam.LJFF);
                searchChooseSearchMusicEvent.LJJI("creation_id", itemMobParam.LJJJI);
                searchChooseSearchMusicEvent.LJJI("trigger_reason", "cold_launch");
                searchChooseSearchMusicEvent.LJJI("search_type", "music");
                if (searchChooseMusicExtraInfo2 != null) {
                    searchChooseSearchMusicEvent.LJJI("shoot_type", searchChooseMusicExtraInfo2.e);
                    searchChooseSearchMusicEvent.LJJI("group_id", searchChooseMusicExtraInfo2.f12142t);
                    int i2 = searchChooseMusicExtraInfo2.f;
                    if (i2 > 0) {
                        searchChooseSearchMusicEvent.LJJI("shoot_duration", String.valueOf(i2));
                    }
                    if (Intrinsics.areEqual(searchChooseMusicExtraInfo2.e, "section_photo")) {
                        searchChooseSearchMusicEvent.LJJI("time_tab_type", String.valueOf(searchChooseMusicExtraInfo2.g));
                    }
                    if (Intrinsics.areEqual(searchChooseMusicExtraInfo2.e, "snapshot")) {
                        searchChooseSearchMusicEvent.LJJI("snapshot_type", searchChooseMusicExtraInfo2.h);
                    }
                    if (Intrinsics.areEqual(searchChooseMusicExtraInfo2.e, "photograph_album")) {
                        searchChooseSearchMusicEvent.LJJI("photograph_album_type", String.valueOf(searchChooseMusicExtraInfo2.i));
                    }
                }
                searchChooseSearchMusicEvent.LJJI("enter_method_second", str5);
                searchChooseSearchMusicEvent.LJJI("enter_from_second", str6);
                searchChooseSearchMusicEvent.post();
            } else {
                ((LiveData) this.g.getValue()).setValue(0);
                Zk1(searchMusicList, z, this.e.LIZLLL);
            }
            if (!this.e.LJI) {
                ((LiveData) this.g.getValue()).setValue(3);
            }
        }
    }

    public final void Zk1(SearchMusicList searchMusicList, boolean z, LogPbBean logPbBean) {
        List<SearchMusic> listLJJLIIJ;
        String rawData;
        String use;
        String listen;
        ArrayList<Object> arrayList = this.e.LJIIIIZZ;
        if (arrayList != null) {
            if (searchMusicList != null && (listLJJLIIJ = searchMusicList.LJJLIIJ()) != null) {
                for (SearchMusic searchMusic : listLJJLIIJ) {
                    Intrinsics.checkNotNull(searchMusic);
                    MusicModel musicModel = new MusicModel();
                    musicModel.setDynamicPatch(searchMusic.dynamicPatch);
                    MusicMultiVideoList musicMultiVideoList = searchMusic.awemeVideo;
                    Music music = null;
                    if (musicMultiVideoList != null) {
                        musicModel.setAwemeList(musicMultiVideoList.getAwemeList());
                        musicModel.setTitle(musicMultiVideoList.getTitle());
                        musicModel.setAlaSrc(musicMultiVideoList.getAlaSrc());
                        musicModel.setDocId(musicMultiVideoList.getDocId());
                        MusicMultiVideoPlayStatus playStatus = musicMultiVideoList.getPlayStatus();
                        if (playStatus != null) {
                            use = playStatus.getUse();
                        } else {
                            use = null;
                        }
                        musicModel.setUse(use);
                        MusicMultiVideoPlayStatus playStatus2 = musicMultiVideoList.getPlayStatus();
                        if (playStatus2 != null) {
                            listen = playStatus2.getListen();
                        } else {
                            listen = null;
                        }
                        musicModel.setListen(listen);
                    }
                    Music music2 = searchMusic.music;
                    if (music2 == null) {
                        SearchDynamicPatch searchDynamicPatch = searchMusic.dynamicPatch;
                        if (searchDynamicPatch != null && (rawData = searchDynamicPatch.getRawData()) != null) {
                            music = (Music) GsonUtil.fromJson(rawData, Music.class);
                        }
                    } else {
                        music = music2;
                    }
                    musicModel.setMusic(music);
                    musicModel.setMusicList(searchMusic.musicList);
                    musicModel.setCardType(searchMusic.cardType);
                    musicModel.setLogPb(logPbBean);
                    musicModel.setLogPbStr(GsonUtil.toJson(logPbBean));
                    arrayList.add(musicModel);
                }
            }
            bl1().setValue(new Pair<>(Boolean.valueOf(z), arrayList));
        }
    }

    public final void el1(String keyword, String searchType, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        cl1().setValue(0);
        C0ZG8 c0zg8 = this.e;
        c0zg8.LJFF = true;
        c0zg8.LIZ = keyword;
        C0ZG8 c0zg82 = this.e;
        c0zg82.getClass();
        c0zg82.LIZIZ = searchType;
        C0ZG8 c0zg83 = this.e;
        c0zg83.LJIIJJI = str;
        c0zg83.LJIIL = str2;
        c0zg83.LJ = null;
        cl1().setValue(1);
        ((LiveData) this.g.getValue()).setValue(0);
        C0ZG8 c0zg84 = this.e;
        c0zg84.LJI = true;
        c0zg84.LJII = !Intrinsics.areEqual(searchType, "correct");
        C0Z53 c0z53 = this.d;
        if (c0z53 != null) {
            c0z53.lt();
        }
        this.b = Yk1(true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 201), 14), new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 202), 14));
    }
}
