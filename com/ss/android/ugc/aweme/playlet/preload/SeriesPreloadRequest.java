package com.ss.android.ugc.aweme.playlet.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1298800jnH;
import X.C161200cp;
import X.C1694610u5g;
import X.C1696230u8I;
import X.C1696280u8N;
import X.C1696540u8n;
import X.C784830Ujm;
import X.InterfaceC1882210yyG;
import Y.AConsumerS120S0100000_33;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestCount;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import io.reactivex.Observable;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesPreloadRequest implements InterfaceC1882210yyG<Object, Unit> {
    public static final C1696540u8n Companion = new Object() { // from class: X.0u8n
    };
    public final Lazy repository$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(747));

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    private final C1696280u8N getRepository() {
        return (C1696280u8N) this.repository$delegate.getValue();
    }

    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return C161200cp.LIZ;
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    private final CampaignAdExtra getCampaignAdParam(PlayletVideoParam playletVideoParam) {
        String logExtra = playletVideoParam.getLogExtra();
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(logExtra)) {
            return C1694610u5g.LIZIZ.LJIIJJI(logExtra);
        }
        return null;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    private final Observable<PlayletInfo> getPlayletInfoPreloadObservable(PlayletVideoParam playletVideoParam, String str) {
        String eventType;
        C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(playletVideoParam.getSeriesId(), str);
        c1696230u8ILIZIZ.getClass();
        if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJJIIZ == 0) {
            c1696230u8ILIZIZ.LJJIIZ = System.currentTimeMillis();
        }
        CampaignAdExtra campaignAdParam = getCampaignAdParam(playletVideoParam);
        String previousPage = playletVideoParam.getPreviousPage();
        if (previousPage != null && previousPage.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(playletVideoParam.getEventType());
            sb.append('_');
            sb.append(playletVideoParam.getPreviousPage());
            eventType = StringBuilderCache.release(sb);
        } else {
            eventType = playletVideoParam.getEventType();
        }
        C1696280u8N repository = getRepository();
        String seriesId = playletVideoParam.getSeriesId();
        if (seriesId == null) {
            seriesId = "";
        }
        return repository.LIZIZ(seriesId, eventType, 0, campaignAdParam, playletVideoParam.getAdvertiseParam());
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Serializable serializable;
        PlayletVideoParam playletVideoParam;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(create, "create");
        String str = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("playlet_video_list_params");
        } else {
            serializable = null;
        }
        if ((serializable instanceof PlayletVideoParam) && (playletVideoParam = (PlayletVideoParam) serializable) != null) {
            try {
                if (Intrinsics.areEqual(playletVideoParam.getEventType(), "playlet_detail")) {
                    str = "series_detail_page";
                } else if (Intrinsics.areEqual(playletVideoParam.getEventType(), "playlet")) {
                    str = "series_play_page";
                }
                getPlayletInfoPreloadObservable(playletVideoParam, str).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(236), 79), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(475), 79));
                Lazy lazy = PlayletInnerRequestCount.LIZ;
                int iLIZIZ = PlayletInnerRequestCount.LIZIZ(playletVideoParam.getAid());
                if (iLIZIZ <= 0) {
                    iLIZIZ = 15;
                }
                objCreateFailure = getPlayletListPreloadObservable(playletVideoParam, str, Math.max(playletVideoParam.getInitialIndex() - (iLIZIZ / 2), 1L) - 1, iLIZIZ).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(237), 79), new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(238), 79));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pre1.ser44", "pre", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    private final Observable<PlayletList> getPlayletListPreloadObservable(PlayletVideoParam playletVideoParam, String str, long j, int i) {
        String eventType;
        int i2;
        int i3;
        boolean z;
        Integer numValueOf;
        C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(playletVideoParam.getSeriesId(), str);
        c1696230u8ILIZIZ.getClass();
        if (!Intrinsics.areEqual(c1696230u8ILIZIZ, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJJIIZI == 0) {
            c1696230u8ILIZIZ.LJJIIZI = System.currentTimeMillis();
        }
        String previousPage = playletVideoParam.getPreviousPage();
        if (previousPage != null && previousPage.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(playletVideoParam.getEventType());
            sb.append('_');
            sb.append(playletVideoParam.getPreviousPage());
            eventType = StringBuilderCache.release(sb);
        } else {
            eventType = playletVideoParam.getEventType();
        }
        long preCurrentEpisode = playletVideoParam.getPreCurrentEpisode();
        if (Intrinsics.areEqual(playletVideoParam.getEnterMethod(), "relate_bar")) {
            i2 = 1;
            i3 = 0;
        } else if (Intrinsics.areEqual(playletVideoParam.getEnterMethod(), "feed_watch_free")) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = 0;
            i3 = 0;
        }
        CampaignAdExtra campaignAdParam = getCampaignAdParam(playletVideoParam);
        C1696280u8N repository = getRepository();
        String seriesId = playletVideoParam.getSeriesId();
        if (seriesId == null) {
            seriesId = "";
        }
        String strategyType = playletVideoParam.getStrategyType();
        int needHistory = playletVideoParam.getNeedHistory();
        long enterEpisode = playletVideoParam.getEnterEpisode();
        String aid = playletVideoParam.getAid();
        String recommendInfo = playletVideoParam.getRecommendInfo();
        String advertiseParam = playletVideoParam.getAdvertiseParam();
        List<PlayletSchemaKeyConfig> schemaParams = playletVideoParam.getSchemaParams();
        Intrinsics.checkNotNullExpressionValue(schemaParams, "getSchemaParams(...)");
        String strLIZ = C784830Ujm.LIZ(schemaParams, false);
        Long lValueOf = Long.valueOf(playletVideoParam.getPreCurrentSeriesAwemeIndex());
        if (lValueOf.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            lValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf(playletVideoParam.getPreCurrentSeriesMaterialType());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (PlayletPerfExp.LIZ().LJI()) {
            numValueOf = Integer.valueOf(playletVideoParam.getEnterType());
        } else {
            numValueOf = null;
        }
        return C1696280u8N.LIZJ(repository, seriesId, j, 2, i, null, eventType, 0, preCurrentEpisode, i2, strategyType, needHistory, campaignAdParam, enterEpisode, i3, 0, aid, null, recommendInfo, advertiseParam, strLIZ, lValueOf, numValueOf2, numValueOf, 82000);
    }
}
