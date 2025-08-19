package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C0KHX;
import X.C0KHY;
import X.C1671410tUG;
import X.C2197621Asv;
import X.C2259911DQs;
import X.C2281901EDh;
import X.C781090Udk;
import X.InterfaceC2281931EDk;
import X.InterfaceC2281961EDn;
import X.InterfaceC2281981EDp;
import X.InterfaceC538920Ky7;
import Y.AActionS607S0100000_49;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.ChartAwemeModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.ChartResultModel;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.AsyncSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS463S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS93S0201000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class MusicChartSessionCache implements InterfaceC538920Ky7 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public C2197621Asv LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public Music LJII;
    public final C2281901EDh LJIIIIZZ;

    public final synchronized Music LJ() {
        return this.LJII;
    }

    public final List<Aweme> LIZIZ() {
        return (List) this.LIZLLL.getValue();
    }

    public final synchronized List<Aweme> LIZLLL() {
        return CollectionsKt___CollectionsKt.toList(LIZIZ());
    }

    public final synchronized ChartMusicModel LJFF() {
        ChartMusicModel chartMusicModelLJIIZILJ;
        Music music = this.LJII;
        if (music != null) {
            chartMusicModelLJIIZILJ = LJIIZILJ(music);
        } else {
            chartMusicModelLJIIZILJ = null;
        }
        return chartMusicModelLJIIZILJ;
    }

    public final AsyncSubject<C781090Udk> LJII() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AsyncSubject) value;
    }

    public final synchronized List<ChartAwemeModel> LIZJ() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            arrayList.add(LJIILLIIL((Aweme) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized X.C2281901EDh LJI() {
        /*
            r3 = this;
            monitor-enter(r3)
            X.1EDh r2 = r3.LJIIIIZZ     // Catch: java.lang.Throwable -> L1e
            java.util.List r0 = r3.LIZIZ()     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1e
            if (r0 != 0) goto L19
            X.1EDh r1 = r3.LJIIIIZZ     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = r1.LIZLLL     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L19
            java.lang.String r0 = r1.LJ     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.LIZ = r0     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)
            return r2
        L1e:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache.LJI():X.1EDh");
    }

    public static ChartMusicModel LJIIZILJ(Music music) {
        String strLIZJ;
        String authorName = music.getAuthorName();
        String musicName = music.getMusicName();
        UrlModel coverMedium = music.getCoverMedium();
        String strLIZJ2 = null;
        if (coverMedium != null) {
            strLIZJ = C2259911DQs.LIZJ(coverMedium);
        } else {
            strLIZJ = null;
        }
        Integer numValueOf = Integer.valueOf(music.getUserCount());
        UrlModel playUrl = music.getPlayUrl();
        if (playUrl != null) {
            strLIZJ2 = C2259911DQs.LIZJ(playUrl);
        }
        boolean z = true;
        if (music.getCollectStatus() != 1) {
            z = false;
        }
        return new ChartMusicModel(authorName, musicName, strLIZJ, numValueOf, strLIZJ2, Boolean.valueOf(z), music.getOwnerId(), music.promotedMusicTag);
    }

    public static ChartAwemeModel LJIILLIIL(Aweme aweme) {
        String strLIZJ;
        String strLIZJ2;
        String nickname;
        String strLIZJ3;
        UrlModel avatarThumb;
        VideoUrlModel playAddr;
        UrlModel originCover;
        String strLIZJ4 = C1671410tUG.LIZJ(aweme);
        String aid = aweme.getAid();
        Video video = aweme.getVideo();
        String string = null;
        if (video != null && (originCover = video.getOriginCover()) != null) {
            strLIZJ = C2259911DQs.LIZJ(originCover);
        } else {
            strLIZJ = null;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null && (playAddr = video2.getPlayAddr()) != null) {
            strLIZJ2 = C2259911DQs.LIZJ(playAddr);
        } else {
            strLIZJ2 = null;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        User author2 = aweme.getAuthor();
        if (author2 != null && (avatarThumb = author2.getAvatarThumb()) != null) {
            strLIZJ3 = C2259911DQs.LIZJ(avatarThumb);
        } else {
            strLIZJ3 = null;
        }
        if (strLIZJ4 == null || strLIZJ4.length() == 0) {
            strLIZJ4 = null;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            string = Long.valueOf(statistics.getDiggCount()).toString();
        }
        return new ChartAwemeModel(aid, strLIZJ, strLIZJ2, nickname, strLIZJ3, strLIZJ4, string);
    }

    public final void LJIILJJIL(Aweme aweme) {
        long jLongValue;
        String strLIZJ = C1671410tUG.LIZJ(aweme);
        int i = 0;
        if (strLIZJ != null && strLIZJ.length() != 0) {
            IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZJ);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = -1;
            }
            ((CompositeDisposable) this.LJFF.getValue()).add(RxExtKt.io2main(iFamiliarVideoCutServiceLJIJJ.LJIIJJI(jLongValue)).onErrorReturn(new AFunctionS480S0100000_49(AFLambdaS377S0000000_19.get$arr$(307), 9)).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 155), 82), new AConsumerS136S0100000_49((Function1) AFLambdaS383S0000000_25.get$arr$(301), 82), new AActionS607S0100000_49(this, 4)));
            return;
        }
        LJII().onNext(new C781090Udk(i));
        LJII().onComplete();
    }

    public final void LJIILL(ChartResultModel chartResultModel) throws JSONException {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sessionId", chartResultModel.getSessionId());
        Music music = this.LJII;
        if (music != null) {
            string = Long.valueOf(music.getId()).toString();
        } else {
            string = null;
        }
        jSONObject.put("musicId", string);
        JSONArray jSONArray = new JSONArray();
        List<ChartAwemeModel> cacheList = chartResultModel.getCacheList();
        if (cacheList != null) {
            Iterator<T> it = cacheList.iterator();
            while (it.hasNext()) {
                jSONArray.put(FormatExtensionKtKt.toJSONObject(it.next()));
            }
        }
        jSONObject.put("awemeList", jSONArray);
        jSONObject.put("hasMore", chartResultModel.getHasMore());
        EventCenter.enqueueEvent(new Event("music_chart_load_more", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // X.InterfaceC538920Ky7
    public final void LIZ(String str, boolean z) {
        Music music;
        Music music2 = this.LJII;
        if (music2 != null && Intrinsics.areEqual(Long.valueOf(music2.getId()).toString(), str) && (music = this.LJII) != null) {
            music.setCollectStatus(z ? 1 : 0);
        }
    }

    public MusicChartSessionCache(String sessionId, C2197621Asv cacheRequestModel) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(cacheRequestModel, "cacheRequestModel");
        this.LIZ = sessionId;
        this.LIZIZ = cacheRequestModel;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(92));
        this.LIZJ = lazy;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(285));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(87));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(86));
        this.LJIIIIZZ = new C2281901EDh(0);
        ((ICollectMusicManager) lazy.getValue()).LJIIL(this);
    }

    public final synchronized boolean LJIIIZ(int i, int i2, InterfaceC2281981EDp interfaceC2281981EDp) {
        String str;
        String str2;
        boolean z;
        String str3;
        Long l;
        C2197621Asv c2197621Asv = this.LIZIZ;
        str = c2197621Asv.LIZ;
        str2 = c2197621Asv.LIZIZ;
        if (!LJI().LIZ) {
            z = true;
        } else {
            z = false;
        }
        C2197621Asv c2197621Asv2 = this.LIZIZ;
        str3 = c2197621Asv2.LJ;
        if (this.LJI) {
            l = c2197621Asv2.LJI;
        } else {
            l = null;
        }
        return LJIIIIZZ(new C2197621Asv(str, i2, str2, str3, z, l, 32), i, interfaceC2281981EDp);
    }

    public final synchronized boolean LJIIIIZZ(C2197621Asv request, int i, InterfaceC2281931EDk<?> interfaceC2281931EDk) {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        if (((CompositeDisposable) this.LJFF.getValue()).isDisposed()) {
            return false;
        }
        if (request.LJI == null) {
            if (i == 0) {
                if (!LJI().LIZ) {
                    str = "0";
                } else {
                    str = this.LJIIIIZZ.LJ;
                    if (str == null) {
                        return false;
                    }
                }
                request.LJFF = str;
            } else if (i == 1) {
                String str2 = this.LJIIIIZZ.LIZLLL;
                if (str2 == null) {
                    return false;
                }
                request.LJFF = str2;
            }
        }
        this.LIZIZ = request;
        LJIILIIL(request, i, interfaceC2281931EDk);
        return true;
    }

    public final void LJIILIIL(C2197621Asv c2197621Asv, int i, InterfaceC2281931EDk<?> interfaceC2281931EDk) {
        boolean z = false;
        IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
        if (c2197621Asv.LIZLLL || this.LJII == null) {
            z = true;
        }
        ((CompositeDisposable) this.LJFF.getValue()).add(iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.LJI(c2197621Asv, Boolean.valueOf(z), i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS93S0201000_49(this, (MusicChartSessionCache) i, (int) interfaceC2281931EDk, (InterfaceC2281931EDk<?>) 1), 82), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, (MusicChartSessionCache) interfaceC2281931EDk, (InterfaceC2281931EDk<?>) 23), 82)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e7, code lost:
    
        if (r0.getValue() != null) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult.ResultMsg LJIIJJI(java.lang.String r38, java.lang.String r39, com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig r40, java.util.Map<java.lang.String, ? extends java.lang.Object> r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache.LJIIJJI(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailConfig, java.util.Map):com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult$ResultMsg");
    }

    public final synchronized void LJIIJ(final C2197621Asv request, final String awemeId, final MusicChartDetailConfig configExtra, final Map map, final C0KHX c0khx) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(configExtra, "configExtra");
        if (!LIZIZ().isEmpty()) {
            MusicChartResult.ResultMsg resultMsgLJIIJJI = LJIIJJI(awemeId, request.LIZ, configExtra, map);
            if (c0khx != null) {
                c0khx.LIZ(new MusicChartResult<>(resultMsgLJIIJJI, null));
            }
        } else {
            if (!LJIIIIZZ(request, 0, new InterfaceC2281961EDn(this) { // from class: X.1EDl
                public final /* synthetic */ MusicChartSessionCache b;

                @Override // X.InterfaceC2281931EDk
                public final void onLoadMore(MusicChartResult<ChartResultModel> musicChartResult) throws JSONException {
                    List<ChartAwemeModel> cacheList;
                    ChartAwemeModel chartAwemeModel;
                    MusicChartResult<ChartResultModel> result = musicChartResult;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (!result.LIZ()) {
                        C0KHY c0khy = c0khx;
                        if (c0khy != null) {
                            c0khy.LIZ(new MusicChartResult<>(result.LIZ, null));
                            return;
                        }
                        return;
                    }
                    ChartResultModel chartResultModel = result.LIZIZ;
                    if (chartResultModel != null && (cacheList = chartResultModel.getCacheList()) != null && (chartAwemeModel = (ChartAwemeModel) CollectionsKt___CollectionsKt.firstOrNull((List) cacheList)) != null && chartAwemeModel.getTemplateId() != null) {
                        final MusicChartSessionCache musicChartSessionCache = this.b;
                        final String str = awemeId;
                        final C2197621Asv c2197621Asv = request;
                        final MusicChartDetailConfig musicChartDetailConfig = configExtra;
                        final Map<String, Object> map2 = map;
                        final C0KHY c0khy2 = c0khx;
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache$openDetail$loadMoreListener$1$onLoadMore$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                                MusicChartResult.ResultMsg resultMsgLJIIJJI2 = musicChartSessionCache.LJIIJJI(str, c2197621Asv.LIZ, musicChartDetailConfig, map2);
                                C0KHY c0khy3 = c0khy2;
                                if (c0khy3 != null) {
                                    c0khy3.LIZ(new MusicChartResult<>(resultMsgLJIIJJI2, null));
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        musicChartSessionCache.getClass();
                        MusicChartManager.LIZ.getClass();
                        AsyncSubject<C19816012Yh> asyncSubject = MusicChartManager.LIZLLL;
                        if (asyncSubject == null) {
                            MusicChartManager.LJIILLIIL();
                        }
                        AsyncSubject<C781090Udk> asyncSubjectLJII = musicChartSessionCache.LJII();
                        final AFLambdaS463S0000000_49 aFLambdaS463S0000000_49 = AFLambdaS463S0000000_49.get$arr$(2);
                        Observable.zip(asyncSubject, asyncSubjectLJII, new BiFunction(aFLambdaS463S0000000_49) { // from class: X.1EDm
                            public final /* synthetic */ Function2 LIZ;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS463S0000000_49, "function");
                                this.LIZ = aFLambdaS463S0000000_49;
                            }

                            @Override // io.reactivex.functions.BiFunction
                            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                                return this.LIZ.invoke(obj, obj2);
                            }
                        }).timeout(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS923S0100000_39(function0, (Function0<Unit>) 462), 82), new AConsumerS136S0100000_49((Function1) new ALambdaS912S0100000_28(function0, (Function0<Unit>) 101), 82));
                        return;
                    }
                    MusicChartResult.ResultMsg resultMsgLJIIJJI2 = this.b.LJIIJJI(awemeId, request.LIZ, configExtra, map);
                    C0KHY c0khy3 = c0khx;
                    if (c0khy3 == null) {
                        return;
                    }
                    c0khy3.LIZ(new MusicChartResult<>(resultMsgLJIIJJI2, null));
                }

                {
                    this.b = this;
                }
            }) && c0khx != null) {
                c0khx.LIZ(new MusicChartResult<>(MusicChartResult.ResultMsg.CACHE_IS_REMOVING, null));
            }
        }
    }

    public final synchronized void LJIIL(String awemeId, String chartId, MusicChartDetailConfig configExtra, Map map, C0KHX c0khx) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        Intrinsics.checkNotNullParameter(configExtra, "configExtra");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(awemeId);
        if (awemeById == null) {
            return;
        }
        awemeById.commonBarInfo = null;
        this.LJI = true;
        this.LJII = awemeById.getMusic();
        LIZIZ().add(awemeById);
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String str = this.LIZ;
        String str2 = this.LIZIZ.LJ;
        List<Aweme> listLIZIZ = LIZIZ();
        musicChartManager.getClass();
        MusicChartManager.LJIIZILJ(str, str2, listLIZIZ, this);
        MusicChartResult.ResultMsg resultMsgLJIIJJI = LJIIJJI(awemeId, chartId, configExtra, map);
        if (c0khx != null) {
            c0khx.LIZ(new MusicChartResult<>(resultMsgLJIIJJI, null));
        }
    }
}
