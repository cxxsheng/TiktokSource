package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C102S;
import X.C20300014Ol;
import X.C2188001AdP;
import X.C2189241AfP;
import X.C2191441Aix;
import X.C2193401Am7;
import X.C2194091AnE;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2194861AoT;
import X.C2198141Atl;
import X.InterfaceC2193621AmT;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.miniluna.api.ILunaDailyMixApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaPlayed;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.repo.DailyMixLocalDataStore;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class LunaDailyMixPlaylist extends DspPlaylist {
    public final String LJIIJ;
    public int LJIIJJI;
    public PlayMode LJIIL;
    public final int LJIILIIL;
    public volatile boolean LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final CompositeDisposable LJIIZILJ;
    public final C2193401Am7 LJIJ;
    public final C2189241AfP LJIJI;
    public final LunaRecommendDataLoader LJIJJ;

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final String getId() {
        return this.LJIIJ;
    }

    public final List<MDLunaDataSource> LJIJI() {
        return (List) this.LJIILLIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist, X.InterfaceC2195061Aon
    public final void release() {
        this.LJIIIZ = null;
        this.LJIIZILJ.dispose();
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LJ(this.LJIJ);
        }
    }

    public static void LJJ() {
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Number) MusicKVUtils.LIZLLL("mini_luna_did_first_use_time", -1L)).longValue() == -1) {
            MusicKVUtils.LJI(Long.valueOf(C102S.LIZIZ()), "mini_luna_did_first_use_time");
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1Am7, X.1AmT] */
    public LunaDailyMixPlaylist() {
        PlayMode playMode = PlayMode.LIST_LOOP;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LJIIJ = "";
        this.LJIIJJI = 0;
        this.LJIIL = playMode;
        this.LJIILIIL = UserPublishActiveness.INVALID_VALUE;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 375));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(232));
        this.LJIIZILJ = new CompositeDisposable();
        ?? r1 = new InterfaceC2193621AmT<C20300014Ol>() { // from class: X.1Am7
            @Override // X.InterfaceC2193621AmT
            public final void LIZJ(List<? extends Pair<String, ? extends C20300014Ol>> states) {
                MDLunaDataSource mDLunaDataSource;
                IPlayable lunaOriginData;
                Intrinsics.checkNotNullParameter(states, "states");
                CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayList = this.LIZ.LIZIZ;
                ArrayList arrayList = new ArrayList();
                Iterator<C2194581Ao1> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C2194581Ao1 next = it.next();
                    C2194581Ao1 c2194581Ao1 = next;
                    Intrinsics.checkNotNull(c2194581Ao1);
                    if (LunaDailyMixPlaylist.LJIJJLI(c2194581Ao1)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C2194581Ao1 c2194581Ao12 = (C2194581Ao1) it2.next();
                    if ((c2194581Ao12 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao12) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                        arrayList2.add(lunaOriginData);
                    }
                }
                boolean z = false;
                for (Pair<String, ? extends C20300014Ol> pair : states) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        IPlayable iPlayable = (IPlayable) it3.next();
                        if (Intrinsics.areEqual(iPlayable.getOriginalID(), pair.getFirst())) {
                            if (iPlayable instanceof TrackPlayable) {
                                TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
                                trackPlayable.getTrack().setCollected(pair.getSecond().LIZ);
                                trackPlayable.getTrack().setCountCollected(pair.getSecond().LIZIZ);
                            } else if (iPlayable instanceof VideoPlayable) {
                                VideoPlayable videoPlayable = (VideoPlayable) iPlayable;
                                videoPlayable.getVideo().setCollected(pair.getSecond().LIZ);
                                videoPlayable.getVideo().setCountCollected(pair.getSecond().LIZIZ);
                            }
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.LIZ.LJJI();
                }
            }
        };
        this.LJIJ = r1;
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            mediaCollectServiceLIZ.LIZ(r1);
        }
        setMQueueType("daily_mix");
        this.LJIJI = C2189241AfP.LJIIJ;
        this.LJIJJ = new LunaRecommendDataLoader();
    }

    public final int LJIJ() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayList = this.LIZIZ;
        int i = 0;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<C2194581Ao1> it = copyOnWriteArrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                C2194581Ao1 next = it.next();
                Intrinsics.checkNotNull(next);
                if (LJIJJLI(next) && (!(next instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) next) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || !(lunaOriginData instanceof TrackPlayable) || !((TrackPlayable) lunaOriginData).getTrack().isPreview())) {
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public final void LJJI() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        if (this.LJIILIIL == Integer.MAX_VALUE) {
            return;
        }
        DailyMixLocalDataStore dailyMixLocalDataStore = DailyMixLocalDataStore.LIZ;
        CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayList = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<C2194581Ao1> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C2194581Ao1 next = it.next();
            C2194581Ao1 c2194581Ao1 = next;
            Intrinsics.checkNotNull(c2194581Ao1);
            if (LJIJJLI(c2194581Ao1)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C2194581Ao1 c2194581Ao12 = (C2194581Ao1) it2.next();
            if ((c2194581Ao12 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao12) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                arrayList2.add(lunaOriginData);
            }
        }
        dailyMixLocalDataStore.LIZ(arrayList2);
    }

    public final List<NetMediaPlayed> LJIJJ() {
        int iNextIndex;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        String id;
        List<C2194581Ao1> listLIZIZ = LIZIZ();
        C2194581Ao1 c2194581Ao1 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, this.LJIIJJI);
        ArrayList arrayList = new ArrayList();
        for (C2194581Ao1 c2194581Ao12 : listLIZIZ) {
            if (LJIJJLI(c2194581Ao12)) {
                arrayList.add(c2194581Ao12);
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                String id2 = ((C2194581Ao1) listIterator.previous()).getId();
                if (c2194581Ao1 != null) {
                    id = c2194581Ao1.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id2, id)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        List<C2194581Ao1> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.reversed(arrayList), RangesKt___RangesKt.coerceAtLeast(arrayList.size() - iNextIndex, 30));
        ArrayList arrayList2 = new ArrayList();
        for (C2194581Ao1 c2194581Ao13 : listTake) {
            if ((c2194581Ao13 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao13) != null) {
                lunaOriginData = mDLunaDataSource.getLunaOriginData();
            } else {
                lunaOriginData = null;
            }
            if ((lunaOriginData instanceof TrackPlayable) && lunaOriginData != null) {
                arrayList2.add(lunaOriginData);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            TrackPlayable trackPlayable = (TrackPlayable) it.next();
            arrayList3.add(new NetMediaPlayed(trackPlayable.getTrack().getPlayedMills(), trackPlayable.getPlayId(), C2194531Anw.LJII(trackPlayable).getServerValue(), trackPlayable.getPlayDuration()));
        }
        return arrayList3;
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIIJJI = i;
    }

    public final class LunaRecommendDataLoader extends DspDataLoader {
        public LunaRecommendDataLoader() {
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Observable observableJust;
            Intrinsics.checkNotNullParameter(param, "param");
            LunaDailyMixPlaylist.this.LJIILJJIL = true;
            LunaDailyMixPlaylist.this.getClass();
            LunaDailyMixPlaylist.LJJ();
            if (LunaDailyMixPlaylist.this.LJIILIIL != Integer.MAX_VALUE) {
                DailyMixLocalDataStore dailyMixLocalDataStore = DailyMixLocalDataStore.LIZ;
                Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.0KCV
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z;
                        Object objCreateFailure;
                        ?? arrayList;
                        long jLIZIZ = C102S.LIZIZ() / 86400;
                        DailyMixLocalDataStore dailyMixLocalDataStore2 = DailyMixLocalDataStore.LIZ;
                        String[] stringArray = ((Keva) DailyMixLocalDataStore.LIZJ.getValue()).getStringArray(AccountProxyService.userService().getCurSecUserId(), new String[0]);
                        Intrinsics.checkNotNull(stringArray);
                        if (stringArray.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            try {
                                String str = stringArray[0];
                                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                                objCreateFailure = Long.valueOf(Long.parseLong(str));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.rep3.DailyMixLocalDataStore$getLocalData$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            Long l = (Long) objCreateFailure;
                            if (l != null) {
                                if (l.longValue() != jLIZIZ) {
                                    DailyMixLocalDataStore dailyMixLocalDataStore3 = DailyMixLocalDataStore.LIZ;
                                    ((Keva) DailyMixLocalDataStore.LIZJ.getValue()).erase(AccountProxyService.userService().getCurSecUserId());
                                    arrayList = CollectionsKt__CollectionsKt.emptyList();
                                } else {
                                    arrayList = new ArrayList();
                                    int length = stringArray.length;
                                    for (int i = 1; i < length; i++) {
                                        Lazy lazy = JSONUtil.LIZ;
                                        String str2 = stringArray[i];
                                        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                        Object objLIZ = JSONUtil.LIZ(str2, TrackPlayable.class);
                                        if (objLIZ != null) {
                                            arrayList.add(objLIZ);
                                        } else {
                                            DailyMixLocalDataStore dailyMixLocalDataStore4 = DailyMixLocalDataStore.LIZ;
                                            ((Keva) DailyMixLocalDataStore.LIZJ.getValue()).erase(AccountProxyService.userService().getCurSecUserId());
                                            return CollectionsKt__CollectionsKt.emptyList();
                                        }
                                    }
                                }
                                if (arrayList != 0) {
                                    return arrayList;
                                }
                            }
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
                observableJust = RxJavaExtensionKt.LIZJ(RxJavaExtensionKt.LJ(observableFromCallable)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(LunaDailyMixPlaylist.this, 248), 10));
            } else {
                observableJust = Observable.just(1);
            }
            Intrinsics.checkNotNull(observableJust);
            Observable observableDoFinally = RxJavaExtensionKt.LIZJ(observableJust).flatMap(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(LunaDailyMixPlaylist.this, this, 58), 10)).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 247), 48)).doFinally(new AActionS604S0100000_46(this, 3));
            Intrinsics.checkNotNullExpressionValue(observableDoFinally, "doFinally(...)");
            return RxJavaExtensionKt.LIZJ(observableDoFinally);
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (!LunaDailyMixPlaylist.this.LJIILJJIL) {
                return LIZIZ(param);
            }
            LunaDailyMixPlaylist.this.getClass();
            LunaDailyMixPlaylist.LJJ();
            if (!LunaDailyMixPlaylist.this.LIZ) {
                LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
                Observable<List<C2194581Ao1>> observableJust = Observable.just(new ArrayList());
                Intrinsics.checkNotNull(observableJust);
                return observableJust;
            }
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            Lazy lazy = MusicKVUtils.LIZ;
            boolean zBooleanValue = ((Boolean) MusicKVUtils.LIZLLL("is_did_first_request", Boolean.TRUE)).booleanValue();
            List<NetMediaPlayed> listLJIJJ = LunaDailyMixPlaylist.this.LJIJJ();
            Long l = (Long) MusicKVUtils.LIZLLL("mini_luna_did_first_use_time", Long.valueOf(C102S.LIZIZ()));
            C2191441Aix.LIZ.getClass();
            Observable<List<C2194581Ao1>> map = RxExtKt.io2main(C2198141Atl.LIZ.getFeedResponse(new ILunaDailyMixApi.FeedParams(null, false, zBooleanValue, "track", true, listLJIJJ, l, C2191441Aix.LIZ()))).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 249), 48)).doFinally(new AActionS604S0100000_46(this, 4)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(this, LunaDailyMixPlaylist.this, 59), 10));
            Intrinsics.checkNotNull(map);
            return map;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIL = playMode;
    }

    public static boolean LJIJJLI(C2194581Ao1 c2194581Ao1) {
        if (c2194581Ao1.getReallyPlayable() && Intrinsics.areEqual(c2194581Ao1.getSourceQueue(), C2189241AfP.LJIIJ.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.LIZIZ.size() - LJIILIIL(dataSource) <= 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C2194581Ao1> LJIL(com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse r9) {
        /*
            r8 = this;
            java.lang.Boolean r0 = r9.getHasMore()
            r1 = 0
            if (r0 == 0) goto L77
            boolean r0 = r0.booleanValue()
        Lb:
            r8.setHasMore(r0)
            java.util.List r0 = r9.getItems()
            if (r0 == 0) goto L18
            int r1 = r0.size()
        L18:
            r8.LJ = r1
            java.util.List r0 = r9.getItems()
            if (r0 == 0) goto Lab
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r0.iterator()
        L29:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r7.next()
            com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem r1 = (com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem) r1
            r5 = 0
            if (r1 == 0) goto L29
            com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo r0 = r9.getStatusInfo()
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getLogId()
            if (r0 != 0) goto L46
        L44:
            java.lang.String r0 = ""
        L46:
            com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r4 = X.C2191071AiM.LIZ(r1, r0)
            if (r4 == 0) goto L29
            long r2 = X.C102S.LIZIZ()
            r0 = 86400(0x15180, float:1.21072E-40)
            long r0 = (long) r0
            long r2 = r2 / r0
            r4.setFetchedDate(r2)
            X.1AfP r1 = X.C2189241AfP.LJIIJ
            java.lang.String r0 = r1.LIZ
            r4.setSourceQueue(r0)
            X.1AkT r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.TRACK_RECOMMEND
            java.lang.String r0 = r0.getSceneName()
            r4.setSceneName(r0)
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = X.C2194531Anw.LIZIZ(r4, r1, r5)
            if (r0 == 0) goto L29
            r6.add(r0)
            goto L29
        L77:
            r0 = 0
            goto Lb
        L79:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r6.iterator()
        L87:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.1Ao1 r0 = (X.C2194581Ao1) r0
            java.lang.String r1 = r0.getId()
            boolean r0 = r4.contains(r1)
            if (r0 != 0) goto L87
            r5.add(r2)
            r4.add(r1)
            goto L87
        La5:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r5)
            if (r1 != 0) goto Lb0
        Lab:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        Lb0:
            r0 = 1
            r8.LJIIZILJ(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist.LJIL(com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(List<MDLunaDataSource> list, boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<C2194521Anv> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (C2194521Anv c2194521Anv : list) {
            if (LJIJ() >= this.LJIILIIL) {
                arrayList.add(c2194521Anv);
                List<MDLunaDataSource> listLJIJI = LJIJI();
                if (listLJIJI.size() < 4) {
                    listLJIJI.add(c2194521Anv);
                }
            } else {
                CopyrightStatus copyrightStatus = c2194521Anv.LJIJ;
                if (copyrightStatus != null && copyrightStatus.canPlay()) {
                    String str = c2194521Anv.LJFF;
                    if (str != null) {
                        if (this.LJFF.contains(str)) {
                            arrayList.add(c2194521Anv);
                        } else {
                            this.LJFF.add(str);
                            this.LIZIZ.add(c2194521Anv);
                            copyOnWriteArrayList.add(c2194521Anv);
                        }
                    }
                    LJIILLIIL(c2194521Anv);
                } else {
                    arrayList.add(c2194521Anv);
                }
            }
        }
        LIZLLL(copyOnWriteArrayList);
        list.removeAll(arrayList);
        List<MDLunaDataSource> listLJIJI2 = LJIJI();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listLJIJI2) {
            String id = ((C2194581Ao1) obj).getId();
            if (!arrayList3.contains(id)) {
                arrayList2.add(obj);
                arrayList3.add(id);
            }
        }
        if (LJIJ() >= this.LJIILIIL) {
            setHasMore(false);
            CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayList2 = this.LIZIZ;
            for (Map.Entry entry : ((Map) this.LJIILL.getValue()).entrySet()) {
                if (copyOnWriteArrayList2.contains(entry.getValue())) {
                    int iIndexOf = copyOnWriteArrayList2.indexOf(entry.getValue());
                    if (!Intrinsics.areEqual(entry.getKey(), "FINAL") || (numValueOf2 = Integer.valueOf(CollectionsKt__CollectionsKt.getLastIndex(copyOnWriteArrayList2))) == null || iIndexOf != numValueOf2.intValue()) {
                        copyOnWriteArrayList2.remove(entry.getValue());
                        if (Intrinsics.areEqual(entry.getKey(), "FINAL") && (numValueOf = Integer.valueOf(copyOnWriteArrayList2.size())) != null) {
                            copyOnWriteArrayList2.add(numValueOf.intValue(), entry.getValue());
                        }
                    }
                } else if (Intrinsics.areEqual(entry.getKey(), "FINAL") && (numValueOf3 = Integer.valueOf(copyOnWriteArrayList2.size())) != null) {
                    copyOnWriteArrayList2.add(numValueOf3.intValue(), entry.getValue());
                }
            }
            if (LJIJI().size() < 4) {
                CompositeDisposable compositeDisposable = this.LJIIZILJ;
                C2194861AoT c2194861AoT = LunaRepository.LIZ;
                List<NetMediaPlayed> listLJIJJ = LJIJJ();
                Lazy lazy = MusicKVUtils.LIZ;
                Long l = (Long) MusicKVUtils.LIZLLL("mini_luna_did_first_use_time", Long.valueOf(C102S.LIZIZ()));
                C2191441Aix.LIZ.getClass();
                Observable map = RxExtKt.io2main(C2198141Atl.LIZ.getFeedResponse(new ILunaDailyMixApi.FeedParams(null, false, false, "track", false, listLJIJJ, l, C2191441Aix.LIZ()))).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(this, 250), 10));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                compositeDisposable.add(RxJavaExtensionKt.LJ(map).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(126), 48), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(311), 48)));
            }
        }
        if (z) {
            LJJI();
        }
    }
}
