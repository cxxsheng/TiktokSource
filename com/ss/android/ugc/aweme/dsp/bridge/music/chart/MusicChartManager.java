package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C0KHX;
import X.C19816012Yh;
import X.C2197621Asv;
import X.C2281841EDb;
import X.C2281891EDg;
import X.C2281901EDh;
import X.C2281911EDi;
import X.InterfaceC2281981EDp;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.aimusic.ICollectMusicManager;
import com.ss.android.ugc.aweme.music.model.Music;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.subjects.AsyncSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes46.dex */
public final class MusicChartManager {
    public static final MusicChartManager LIZ = new MusicChartManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(85));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(112));
    public static AsyncSubject<C19816012Yh> LIZLLL;

    public static HashMap LJI() {
        return (HashMap) LIZJ.getValue();
    }

    public static void LJIILLIIL() {
        AsyncSubject<C19816012Yh> asyncSubject = LIZLLL;
        if (asyncSubject != null && asyncSubject.a.get() == AsyncSubject.e && asyncSubject.c != null) {
            return;
        }
        if (LIZLLL == null) {
            LIZLLL = new AsyncSubject<>();
        }
        RxExtKt.io2main(FamiliarVideoCutServiceImpl.LJIJJ().LJIIIZ()).onErrorReturn(new AFunctionS480S0100000_49(AFLambdaS408S0000000_49.get$arr$(33), 8)).subscribe(new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(34), 81), new AConsumerS136S0100000_49((Function1) AFLambdaS383S0000000_25.get$arr$(300), 81), new Action() { // from class: X.1EDj
            @Override // io.reactivex.functions.Action
            public final void run() {
                AsyncSubject<C19816012Yh> asyncSubject2 = MusicChartManager.LIZLLL;
                if (asyncSubject2 != null) {
                    asyncSubject2.onComplete();
                }
            }
        });
    }

    public final synchronized String LJII(String sessionId) {
        String str;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null) {
            str = c2281911EDi.LIZJ;
        } else {
            str = null;
        }
        return str;
    }

    public final synchronized Boolean LJIIIIZZ(String sessionId) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null) {
            boolValueOf = Boolean.valueOf(c2281911EDi.LIZIZ);
        } else {
            boolValueOf = null;
        }
        return boolValueOf;
    }

    public final synchronized MusicChartResult<Object> LJIILL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi == null) {
            return new MusicChartResult<>(MusicChartResult.ResultMsg.NO_SESSION_ID, null);
        }
        if (c2281911EDi.LJ.isEmpty()) {
            Iterator<Map.Entry<String, MusicChartSessionCache>> it = c2281911EDi.LIZLLL.entrySet().iterator();
            while (it.hasNext()) {
                MusicChartSessionCache value = it.next().getValue();
                ((CompositeDisposable) value.LJFF.getValue()).dispose();
                ((ICollectMusicManager) value.LIZJ.getValue()).LJIIJJI(value);
            }
            LJI().remove(sessionId);
            if (LJI().size() <= 0) {
                LIZLLL = null;
            }
        }
        return new MusicChartResult<>(MusicChartResult.ResultMsg.SUCCESS, null);
    }

    public static MusicChartSessionCache LIZIZ(String str, String str2) {
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(str);
        if (c2281911EDi != null) {
            return c2281911EDi.LIZ(str2);
        }
        return null;
    }

    public final synchronized List<ChartAwemeModel> LIZ(String sessionId, String musicId) {
        List<ChartAwemeModel> listLIZJ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        MusicChartSessionCache musicChartSessionCacheLIZIZ = LIZIZ(sessionId, musicId);
        if (musicChartSessionCacheLIZIZ != null) {
            listLIZJ = musicChartSessionCacheLIZIZ.LIZJ();
        } else {
            listLIZJ = null;
        }
        return listLIZJ;
    }

    public final synchronized List<Aweme> LJ(String sessionId, String musicId) {
        List<Aweme> listLIZLLL;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        MusicChartSessionCache musicChartSessionCacheLIZIZ = LIZIZ(sessionId, musicId);
        if (musicChartSessionCacheLIZIZ != null) {
            listLIZLLL = musicChartSessionCacheLIZIZ.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        return listLIZLLL;
    }

    public final synchronized void LJIIL(String sessionId, String fromOwnerId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(fromOwnerId, "fromOwnerId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null) {
            c2281911EDi.LJFF(fromOwnerId);
        }
    }

    public final synchronized Music LJFF(String str, String str2) {
        MusicChartSessionCache musicChartSessionCacheLIZIZ;
        Music musicLJ = null;
        if (str == null || str2 == null) {
            return null;
        }
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(str);
        if (c2281911EDi != null && (musicChartSessionCacheLIZIZ = c2281911EDi.LIZIZ(str2)) != null) {
            musicLJ = musicChartSessionCacheLIZIZ.LJ();
        }
        return musicLJ;
    }

    public final synchronized Unit LJIIJJI(String sessionId, String fromOwnerId) {
        Unit unit;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(fromOwnerId, "fromOwnerId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null) {
            c2281911EDi.LIZLLL(fromOwnerId);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit;
    }

    public final synchronized MusicChartResult<C2281901EDh> LIZLLL(String sessionId, String musicId) {
        MusicChartSessionCache musicChartSessionCacheLIZ;
        MusicChartResult<C2281901EDh> musicChartResult;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null && (musicChartSessionCacheLIZ = c2281911EDi.LIZ(musicId)) != null) {
            if (musicChartSessionCacheLIZ.LJI().LIZ) {
                musicChartResult = new MusicChartResult<>(MusicChartResult.ResultMsg.SUCCESS, musicChartSessionCacheLIZ.LJI());
            } else {
                musicChartResult = new MusicChartResult<>(MusicChartResult.ResultMsg.SUCCESS_NO_CACHE, null);
            }
            return musicChartResult;
        }
        return new MusicChartResult<>(MusicChartResult.ResultMsg.SUCCESS_NO_CACHE, null);
    }

    public static MusicChartSessionCache LIZJ(String str, C2197621Asv c2197621Asv, boolean z) {
        MusicChartSessionCache musicChartSessionCache;
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(str);
        if (c2281911EDi == null) {
            c2281911EDi = new C2281911EDi(str, z, c2197621Asv.LJ);
            LIZ.getClass();
            LJI().put(str, c2281911EDi);
        }
        String musicId = c2197621Asv.LIZIZ;
        synchronized (c2281911EDi) {
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            musicChartSessionCache = c2281911EDi.LIZLLL.get(musicId);
            if (musicChartSessionCache == null) {
                musicChartSessionCache = new MusicChartSessionCache(c2281911EDi.LIZ, c2197621Asv);
                c2281911EDi.LIZLLL.put(musicId, musicChartSessionCache);
            }
        }
        return musicChartSessionCache;
    }

    public static void LJIIZILJ(String sessionId, String str, List list, MusicChartSessionCache cache) {
        HashMap<String, MusicChartSessionCache> map;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(cache, "cache");
        C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
        if (c2281911EDi != null) {
            c2281911EDi.LIZJ = str;
            synchronized (c2281911EDi) {
                if (c2281911EDi.LJFF == null) {
                    c2281911EDi.LJFF = new HashMap<>();
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid != null && (map = c2281911EDi.LJFF) != null) {
                            map.put(aid, cache);
                        }
                    }
                }
            }
        }
    }

    public final synchronized void LJIILJJIL(String sessionId, String musicId, String chartId, boolean z, String str, InterfaceC2281981EDp interfaceC2281981EDp) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        int iLIZ = C2281841EDb.LIZ().LIZ();
        MusicChartSessionCache musicChartSessionCacheLIZJ = LIZJ(sessionId, new C2197621Asv(chartId, iLIZ, musicId, str, true, null, 96), z);
        C2281901EDh c2281901EDhLJI = musicChartSessionCacheLIZJ.LJI();
        if (c2281901EDhLJI.LIZ && Intrinsics.areEqual(c2281901EDhLJI.LIZLLL, "0")) {
            if (interfaceC2281981EDp != null) {
                interfaceC2281981EDp.onLoadMore(new C2281891EDg(musicChartSessionCacheLIZJ.LIZLLL(), musicChartSessionCacheLIZJ.LJI().LIZJ, false, null, 12));
            }
        } else {
            if (c2281901EDhLJI.LIZ) {
                LIZ.getClass();
                C2281911EDi c2281911EDi = (C2281911EDi) LJI().get(sessionId);
                if (c2281911EDi != null) {
                    MusicChartSessionCache musicChartSessionCache = c2281911EDi.LIZLLL.get(musicId);
                    if (musicChartSessionCache != null) {
                        ((CompositeDisposable) musicChartSessionCache.LJFF.getValue()).dispose();
                        ((ICollectMusicManager) musicChartSessionCache.LIZJ.getValue()).LJIIJJI(musicChartSessionCache);
                    }
                    c2281911EDi.LIZLLL.remove(musicId);
                }
            }
            LJIIIZ(sessionId, musicId, chartId, str, 0, z, iLIZ, interfaceC2281981EDp);
        }
    }

    public final synchronized void LJIIIZ(String sessionId, String musicId, String chartId, String str, int i, boolean z, int i2, InterfaceC2281981EDp interfaceC2281981EDp) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        if (!LIZJ(sessionId, new C2197621Asv(chartId, ((Number) LIZIZ.getValue()).intValue(), musicId, str, true, null, 96), z).LJIIIZ(i, i2, interfaceC2281981EDp) && interfaceC2281981EDp != null) {
            interfaceC2281981EDp.onLoadMore(new C2281891EDg(CollectionsKt__CollectionsKt.emptyList(), true, false, "param_error", 4));
        }
    }

    public final synchronized void LJIILIIL(String sessionId, String musicId, String awemeId, String chartId, boolean z, boolean z2, String str, MusicChartDetailConfig configExtra, Map map, C0KHX c0khx) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        Intrinsics.checkNotNullParameter(configExtra, "configExtra");
        LJIILLIIL();
        int iIntValue = ((Number) LIZIZ.getValue()).intValue();
        if (z2) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(awemeId);
        } else {
            longOrNull = null;
        }
        C2197621Asv c2197621Asv = new C2197621Asv(chartId, iIntValue, musicId, str, true, longOrNull, 32);
        MusicChartSessionCache musicChartSessionCacheLIZJ = LIZJ(sessionId, c2197621Asv, z);
        if (z2) {
            musicChartSessionCacheLIZJ.LJIIL(awemeId, chartId, configExtra, map, c0khx);
        } else {
            musicChartSessionCacheLIZJ.LJIIJ(c2197621Asv, awemeId, configExtra, map, c0khx);
        }
    }
}
