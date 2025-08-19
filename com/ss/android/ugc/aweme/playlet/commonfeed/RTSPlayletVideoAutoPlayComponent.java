package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1399640mPv;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1690660tzJ;
import X.C1691240u0F;
import X.C1693640u47;
import X.C1695010u6K;
import X.C1697370uA8;
import X.C1697890uAy;
import X.C1697900uAz;
import X.C1700230uEk;
import X.C1700250uEm;
import X.C1700270uEo;
import X.C1701060uG5;
import X.C1701110uGA;
import X.C1701120uGB;
import X.C1701130uGC;
import X.C1701150uGE;
import X.C1701160uGF;
import X.C1701170uGG;
import X.C1701210uGK;
import X.C1701240uGN;
import X.C1701250uGO;
import X.C1701260uGP;
import X.C1701280uGR;
import X.C1701290uGS;
import X.C1701360uGZ;
import X.C1701370uGa;
import X.C1701380uGb;
import X.C1701390uGc;
import X.C1701400uGd;
import X.C1701420uGf;
import X.C1701430uGg;
import X.C1701440uGh;
import X.C1701450uGi;
import X.C949110ahG;
import X.C950360ajH;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1701180uGH;
import X.InterfaceC1701220uGL;
import X.InterfaceC1701270uGQ;
import X.InterfaceC1701310uGU;
import X.InterfaceC1701330uGW;
import X.InterfaceC1701340uGX;
import X.InterfaceC1701410uGe;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayIgnorePopView;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayOpt;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletAutoPlayTimeConfig;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAutoPlayAllowOpt;
import com.ss.android.ugc.aweme.playlet.setting.PlayletBlackScreenFixSetting;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes28.dex */
public final class RTSPlayletVideoAutoPlayComponent extends AbsFeedComponent {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11627m;
    public final Lazy n;
    public RTSFeedPlayletAutoPlayViewModel o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11628t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RTSPlayletVideoAutoPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme awemeLIZIZ;
        InterfaceC1701180uGH interfaceC1701180uGH;
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onCurrentPageDataChange start");
        RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel = this.o;
        if (rTSFeedPlayletAutoPlayViewModel != null && (awemeLIZIZ = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ()) != null && awemeLIZIZ.isSeriesContinueAdAweme()) {
            InterfaceC1701180uGH interfaceC1701180uGH2 = C1701370uGa.LIZ;
            boolean z = false;
            if ((interfaceC1701180uGH2 == null || interfaceC1701180uGH2.LJ() == 0) && (interfaceC1701180uGH = C1701370uGa.LIZ) != null && interfaceC1701180uGH.LIZ() == 1) {
                z = true;
            }
            Aweme awemeLIZJ = rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZJ(awemeLIZIZ);
            if (awemeLIZJ != null) {
                rTSFeedPlayletAutoPlayViewModel.LJJIIJZLJL(awemeLIZJ, z);
            }
        }
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onPageSelected end");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onResume start");
        RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel = this.o;
        if (rTSFeedPlayletAutoPlayViewModel != null) {
            String eventType = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
            if (interfaceC1701180uGH == null || !interfaceC1701180uGH.LJIILIIL(eventType)) {
                rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LJI(rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ(), rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL());
            }
        }
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onResume end");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Aweme> mutableLiveData2;
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onDestroyView start");
        RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel = this.o;
        if (rTSFeedPlayletAutoPlayViewModel != null) {
            C1399640mPv c1399640mPv = rTSFeedPlayletAutoPlayViewModel.LJFF;
            if (c1399640mPv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playProgressListener");
                c1399640mPv = null;
            }
            c1399640mPv.getClass();
            c1399640mPv.b = null;
            InterfaceC1659530tB6 interfaceC1659530tB6 = c1399640mPv.a;
            if (interfaceC1659530tB6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                interfaceC1659530tB6 = null;
            }
            interfaceC1659530tB6.feedPlayerContext().removeObserverForever(c1399640mPv);
            C1701130uGC c1701130uGC = rTSFeedPlayletAutoPlayViewModel.LJIIIIZZ;
            if (c1701130uGC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataFetchListener");
                c1701130uGC = null;
            }
            c1701130uGC.LIZ(rTSFeedPlayletAutoPlayViewModel);
            rTSFeedPlayletAutoPlayViewModel.LJIILL().LIZ(rTSFeedPlayletAutoPlayViewModel);
            C1700230uEk c1700230uEk = rTSFeedPlayletAutoPlayViewModel.LJIIL;
            if (c1700230uEk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paySuccessListener");
                c1700230uEk = null;
            }
            c1700230uEk.getClass();
            c1700230uEk.c = null;
            C1691240u0F c1691240u0F = c1700230uEk.a;
            if (c1691240u0F == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                c1691240u0F = null;
            }
            c1691240u0F.b.removeObserver(c1700230uEk);
            C1681250tk8 c1681250tk8 = c1700230uEk.b;
            if (c1681250tk8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                c1681250tk8 = null;
            }
            c1681250tk8.b.removeObserver(c1700230uEk);
            C1700250uEm c1700250uEm = rTSFeedPlayletAutoPlayViewModel.LJIILIIL;
            if (c1700250uEm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshDataListener");
                c1700250uEm = null;
            }
            c1700250uEm.getClass();
            C1681250tk8 c1681250tk82 = c1700250uEm.c;
            if (c1681250tk82 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                c1681250tk82 = null;
            }
            c1681250tk82.c.removeObserver(c1700250uEm);
            C1691240u0F c1691240u0F2 = c1700250uEm.b;
            if (c1691240u0F2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                c1691240u0F2 = null;
            }
            c1691240u0F2.c.removeObserver(c1700250uEm);
            c1700250uEm.a = null;
            C1701060uG5 c1701060uG5 = rTSFeedPlayletAutoPlayViewModel.LJIIJJI;
            if (c1701060uG5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loginSuccessListener");
                c1701060uG5 = null;
            }
            c1701060uG5.getClass();
            c1701060uG5.a = null;
            C1691240u0F c1691240u0F3 = c1701060uG5.b;
            if (c1691240u0F3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                c1691240u0F3 = null;
            }
            c1691240u0F3.f.removeObserver(c1701060uG5);
            C1681250tk8 c1681250tk83 = c1701060uG5.c;
            if (c1681250tk83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                c1681250tk83 = null;
            }
            c1681250tk83.f.removeObserver(c1701060uG5);
            C1701240uGN c1701240uGN = rTSFeedPlayletAutoPlayViewModel.LJIIJ;
            if (c1701240uGN == null) {
                Intrinsics.throwUninitializedPropertyAccessException("afterReplaceAwemeListener");
                c1701240uGN = null;
            }
            c1701240uGN.getClass();
            c1701240uGN.b = null;
            SeriesRefreshVM seriesRefreshVM = c1701240uGN.a;
            if (seriesRefreshVM != null && (mutableLiveData2 = seriesRefreshVM.e) != null) {
                mutableLiveData2.removeObserver(c1701240uGN);
            }
            C1701150uGE c1701150uGELJIIZILJ = rTSFeedPlayletAutoPlayViewModel.LJIIZILJ();
            c1701150uGELJIIZILJ.getClass();
            c1701150uGELJIIZILJ.c = null;
            InterfaceC1685090tqK interfaceC1685090tqK = c1701150uGELJIIZILJ.a;
            if (interfaceC1685090tqK != null) {
                interfaceC1685090tqK.LJJII(c1701150uGELJIIZILJ);
            }
            c1701150uGELJIIZILJ.b = false;
            C1701210uGK c1701210uGK = rTSFeedPlayletAutoPlayViewModel.LJII;
            if (c1701210uGK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("insertAdListener");
                c1701210uGK = null;
            }
            c1701210uGK.getClass();
            C1697370uA8 c1697370uA8 = c1701210uGK.a;
            if (c1697370uA8 != null && (mutableLiveData = c1697370uA8.a) != null) {
                mutableLiveData.removeObserver(c1701210uGK);
            }
            c1701210uGK.c = null;
            rTSFeedPlayletAutoPlayViewModel.LJJ().LIZ(rTSFeedPlayletAutoPlayViewModel);
        }
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onDestroyView end");
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent handleResumeP start");
        RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel = this.o;
        if (rTSFeedPlayletAutoPlayViewModel != null) {
            String eventType = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
            if (interfaceC1701180uGH == null || !interfaceC1701180uGH.LJIILIIL(eventType)) {
                rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LJI(rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ(), rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL());
            }
        }
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent handleResumeP end");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RTSPlayletVideoAutoPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 939));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 930));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 940));
        this.f11627m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 932));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 928));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(feedContext, this, 87));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 936));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 938));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 937));
        this.f11628t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(feedContext, 611));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(713));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(feedContext, this, 86));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(feedContext, this, 85));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(712));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 929));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 931));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 933));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 934));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 935));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LifecycleCoroutineScope lifecycleScope;
        C1681230tk6 c1681230tk6;
        MutableSharedFlow<C1693640u47> mutableSharedFlow;
        Flow flowOnEach;
        int iIntValue;
        boolean zLIZLLL;
        boolean zBooleanValue;
        SeriesFlowVM seriesFlowVM;
        QLiveData<Boolean> qLiveData;
        String seriesId;
        LifecycleOwner viewLifecycleOwner;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Aweme> mutableLiveData2;
        String seriesTabInsertType;
        EntertainmentVideoPaidWay entertainmentVideoPaidWay;
        int iIntValue2;
        Integer numValueOf;
        long jLIZIZ;
        Long lValueOf;
        long jLIZIZ2;
        super.onPageSelected(i);
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onPageSelected start");
        RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel = this.o;
        if (rTSFeedPlayletAutoPlayViewModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageSelected position: ");
            sb.append(i);
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb));
            C1701150uGE c1701150uGELJIIZILJ = rTSFeedPlayletAutoPlayViewModel.LJIIZILJ();
            c1701150uGELJIIZILJ.getClass();
            c1701150uGELJIIZILJ.c = null;
            InterfaceC1685090tqK interfaceC1685090tqK = c1701150uGELJIIZILJ.a;
            if (interfaceC1685090tqK != null) {
                interfaceC1685090tqK.LJJII(c1701150uGELJIIZILJ);
            }
            c1701150uGELJIIZILJ.b = false;
            Aweme awemeLIZIZ = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ();
            if (awemeLIZIZ != null && ((entertainmentVideoPaidWay = awemeLIZIZ.entertainmentVideoPaidWay) == null || !entertainmentVideoPaidWay.enableUseNewEntData ? awemeLIZIZ.isSeriesAweme() : awemeLIZIZ.entertainmentVideoType == 1)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1697890uAy.LJ(awemeLIZIZ));
                sb2.append('_');
                sb2.append(i);
                String strRelease = StringBuilderCache.release(sb2);
                if (!C950360ajH.LIZJ(strRelease, rTSFeedPlayletAutoPlayViewModel.LJIIL().LJI)) {
                    Map<String, Long> map = rTSFeedPlayletAutoPlayViewModel.LJIIL().LJI;
                    Long lLIZIZ = C1697890uAy.LIZIZ(awemeLIZIZ);
                    if (lLIZIZ != null) {
                        jLIZIZ2 = lLIZIZ.longValue();
                    } else {
                        jLIZIZ2 = C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, -1);
                    }
                    C950360ajH.LJ(map, strRelease, Long.valueOf(jLIZIZ2));
                }
                if (!C950360ajH.LIZJ(strRelease, rTSFeedPlayletAutoPlayViewModel.LJIIL().LJII)) {
                    Map<String, Long> map2 = rTSFeedPlayletAutoPlayViewModel.LJIIL().LJII;
                    SeriesPlayDetailInfo seriesPlayDetailInfo = awemeLIZIZ.seriesPlayInfo;
                    if (seriesPlayDetailInfo != null && (lValueOf = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex)) != null) {
                        jLIZIZ = lValueOf.longValue();
                    } else {
                        jLIZIZ = C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, -1);
                    }
                    C950360ajH.LJ(map2, strRelease, Long.valueOf(jLIZIZ));
                }
                if (!C950360ajH.LIZJ(strRelease, rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIIIZZ)) {
                    Map<String, Integer> map3 = rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIIIZZ;
                    SeriesMaterialInfo seriesMaterialInfo = awemeLIZIZ.seriesMaterialInfo;
                    if (seriesMaterialInfo != null && (numValueOf = Integer.valueOf(seriesMaterialInfo.materialType)) != null) {
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    C950360ajH.LJ(map3, strRelease, Integer.valueOf(iIntValue2));
                }
                String str = awemeLIZIZ.entertainmentRecommendInfo;
                if (!C1701400uGd.LIZ(str) && !C950360ajH.LIZJ(strRelease, rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIIZ)) {
                    Map<String, String> map4 = rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIIZ;
                    Intrinsics.checkNotNull(str);
                    C950360ajH.LJ(map4, strRelease, str);
                }
                if (!C950360ajH.LIZJ(strRelease, rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIJ)) {
                    C1701110uGA c1701110uGALJIILIIL = rTSFeedPlayletAutoPlayViewModel.LJIILIIL();
                    c1701110uGALJIILIIL.getClass();
                    String strLJI = c1701110uGALJIILIIL.LJFF().LJI(awemeLIZIZ);
                    if (!C1701400uGd.LIZ(strLJI)) {
                        C950360ajH.LJ(rTSFeedPlayletAutoPlayViewModel.LJIIL().LJIIJ, strRelease, strLJI);
                    }
                }
            }
            String eventType = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
            if (interfaceC1701180uGH != null && interfaceC1701180uGH.LJIILIIL(eventType)) {
                C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPageSelected isUnderPinchDependentActivity");
            } else {
                rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZIZ = false;
                rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZ = false;
                C1399640mPv c1399640mPv = rTSFeedPlayletAutoPlayViewModel.LJFF;
                if (c1399640mPv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playProgressListener");
                    c1399640mPv = null;
                }
                c1399640mPv.getClass();
                c1399640mPv.b = null;
                InterfaceC1659530tB6 interfaceC1659530tB6 = c1399640mPv.a;
                if (interfaceC1659530tB6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                    interfaceC1659530tB6 = null;
                }
                interfaceC1659530tB6.feedPlayerContext().removeObserverForever(c1399640mPv);
                C1701130uGC c1701130uGC = rTSFeedPlayletAutoPlayViewModel.LJIIIIZZ;
                if (c1701130uGC == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataFetchListener");
                    c1701130uGC = null;
                }
                c1701130uGC.LIZ(rTSFeedPlayletAutoPlayViewModel);
                rTSFeedPlayletAutoPlayViewModel.LJIILL().LIZ(rTSFeedPlayletAutoPlayViewModel);
                rTSFeedPlayletAutoPlayViewModel.LJJ().LIZ(rTSFeedPlayletAutoPlayViewModel);
                if (awemeLIZIZ == null) {
                    C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPageSelected model is null");
                    rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LJI(null, rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL());
                } else {
                    if (awemeLIZIZ.isSeriesAweme() || awemeLIZIZ.isSeriesContinueAdAweme()) {
                        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPageSelected start observers");
                        C1701110uGA c1701110uGALJIILIIL2 = rTSFeedPlayletAutoPlayViewModel.LJIILIIL();
                        String enterFrom = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL();
                        c1701110uGALJIILIIL2.getClass();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        if (C1701400uGd.LIZ(awemeLIZIZ.getIsBargeInPlaylet())) {
                            ExtraInfoModel extraInfoModel = awemeLIZIZ.getExtraInfoModel();
                            if (extraInfoModel != null) {
                                seriesTabInsertType = extraInfoModel.getSeriesTabInsertType();
                            } else {
                                seriesTabInsertType = null;
                            }
                            if (!C1701400uGd.LIZ(seriesTabInsertType)) {
                                awemeLIZIZ.setIsBargeInPlaylet(ProfileManager.VERSION);
                                C1701280uGR.LIZ(enterFrom, "is_barge_in_playlet", ProfileManager.VERSION);
                            }
                        }
                        C1399640mPv c1399640mPv2 = rTSFeedPlayletAutoPlayViewModel.LJFF;
                        if (c1399640mPv2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("playProgressListener");
                            c1399640mPv2 = null;
                        }
                        c1399640mPv2.getClass();
                        c1399640mPv2.b = rTSFeedPlayletAutoPlayViewModel;
                        InterfaceC1659530tB6 interfaceC1659530tB62 = c1399640mPv2.a;
                        if (interfaceC1659530tB62 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                            interfaceC1659530tB62 = null;
                        }
                        interfaceC1659530tB62.feedPlayerContext().observerForever(c1399640mPv2);
                        C1700230uEk c1700230uEk = rTSFeedPlayletAutoPlayViewModel.LJIIL;
                        if (c1700230uEk == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paySuccessListener");
                            c1700230uEk = null;
                        }
                        c1700230uEk.getClass();
                        c1700230uEk.c = rTSFeedPlayletAutoPlayViewModel;
                        C1691240u0F c1691240u0F = c1700230uEk.a;
                        if (c1691240u0F == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                            c1691240u0F = null;
                        }
                        c1691240u0F.b.observeForever(c1700230uEk, false);
                        C1681250tk8 c1681250tk8 = c1700230uEk.b;
                        if (c1681250tk8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                            c1681250tk8 = null;
                        }
                        c1681250tk8.b.observeForever(c1700230uEk, false);
                        C1700250uEm c1700250uEm = rTSFeedPlayletAutoPlayViewModel.LJIILIIL;
                        if (c1700250uEm == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("refreshDataListener");
                            c1700250uEm = null;
                        }
                        c1700250uEm.getClass();
                        C1681250tk8 c1681250tk82 = c1700250uEm.c;
                        if (c1681250tk82 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                            c1681250tk82 = null;
                        }
                        c1681250tk82.c.observeForever(c1700250uEm, false);
                        C1691240u0F c1691240u0F2 = c1700250uEm.b;
                        if (c1691240u0F2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                            c1691240u0F2 = null;
                        }
                        c1691240u0F2.c.observeForever(c1700250uEm, false);
                        c1700250uEm.a = rTSFeedPlayletAutoPlayViewModel;
                        C1701060uG5 c1701060uG5 = rTSFeedPlayletAutoPlayViewModel.LJIIJJI;
                        if (c1701060uG5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loginSuccessListener");
                            c1701060uG5 = null;
                        }
                        c1701060uG5.getClass();
                        c1701060uG5.a = rTSFeedPlayletAutoPlayViewModel;
                        C1691240u0F c1691240u0F3 = c1701060uG5.b;
                        if (c1691240u0F3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("payRefreshVM");
                            c1691240u0F3 = null;
                        }
                        c1691240u0F3.f.observeForever(c1701060uG5, false);
                        C1681250tk8 c1681250tk83 = c1701060uG5.c;
                        if (c1681250tk83 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adPaymentRefreshVM");
                            c1681250tk83 = null;
                        }
                        c1681250tk83.f.observeForever(c1701060uG5, false);
                        C1701240uGN c1701240uGN = rTSFeedPlayletAutoPlayViewModel.LJIIJ;
                        if (c1701240uGN == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("afterReplaceAwemeListener");
                            c1701240uGN = null;
                        }
                        c1701240uGN.getClass();
                        c1701240uGN.b = rTSFeedPlayletAutoPlayViewModel;
                        SeriesRefreshVM seriesRefreshVM = c1701240uGN.a;
                        if (seriesRefreshVM != null && (mutableLiveData2 = seriesRefreshVM.e) != null) {
                            mutableLiveData2.observeForever(c1701240uGN);
                        }
                        C1701210uGK c1701210uGK = rTSFeedPlayletAutoPlayViewModel.LJII;
                        if (c1701210uGK == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("insertAdListener");
                            c1701210uGK = null;
                        }
                        c1701210uGK.getClass();
                        c1701210uGK.c = rTSFeedPlayletAutoPlayViewModel;
                        InterfaceC1659530tB6 interfaceC1659530tB63 = c1701210uGK.b;
                        if (interfaceC1659530tB63 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedContext");
                            interfaceC1659530tB63 = null;
                        }
                        Fragment fragmentP = interfaceC1659530tB63.getFragmentP();
                        if (fragmentP != null && (viewLifecycleOwner = fragmentP.getViewLifecycleOwner()) != null) {
                            C1697370uA8 c1697370uA8 = c1701210uGK.a;
                            if (c1697370uA8 != null && (mutableLiveData = c1697370uA8.a) != null) {
                                mutableLiveData.observe(viewLifecycleOwner, c1701210uGK);
                            }
                        } else {
                            InterfaceC1701410uGe interfaceC1701410uGe = C1701390uGc.LIZ;
                            if (interfaceC1701410uGe != null) {
                                interfaceC1701410uGe.LIZ("InsertAdListener");
                            }
                        }
                        if (rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ() != null) {
                            Aweme model = rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZIZ();
                            Intrinsics.checkNotNull(model);
                            ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(rTSFeedPlayletAutoPlayViewModel, 552);
                            Intrinsics.checkNotNullParameter(model, "model");
                            boolean zIsSeriesContinueAdAweme = model.isSeriesContinueAdAweme();
                            String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                            if (zIsSeriesContinueAdAweme) {
                                FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = model.getFeedAdPlayletExtraInfo();
                                if (feedAdPlayletExtraInfo != null) {
                                    seriesId = feedAdPlayletExtraInfo.getSeriesId();
                                } else {
                                    seriesId = null;
                                }
                                String str3 = rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ;
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                if (!Intrinsics.areEqual(seriesId, str2)) {
                                    rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ = seriesId;
                                    rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZLLL(model, rTSFeedPlayletAutoPlayViewModel.LJIJI(), rTSFeedPlayletAutoPlayViewModel.LJIJJ(), rTSFeedPlayletAutoPlayViewModel.LJIJJLI(), rTSFeedPlayletAutoPlayViewModel.LJIL(), rTSFeedPlayletAutoPlayViewModel.LJIIJJI(), aLambdaS917S0100000_33);
                                } else if (!rTSFeedPlayletAutoPlayViewModel.LJJII() && !rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZIZ(model)) {
                                    rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ = seriesId;
                                    rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZLLL(model, rTSFeedPlayletAutoPlayViewModel.LJIJI(), rTSFeedPlayletAutoPlayViewModel.LJIJJ(), rTSFeedPlayletAutoPlayViewModel.LJIJJLI(), rTSFeedPlayletAutoPlayViewModel.LJIL(), rTSFeedPlayletAutoPlayViewModel.LJIIJJI(), aLambdaS917S0100000_33);
                                }
                            } else {
                                String strLJ = C1697890uAy.LJ(model);
                                String str4 = rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ;
                                if (str4 != null) {
                                    str2 = str4;
                                }
                                if (!Intrinsics.areEqual(strLJ, str2)) {
                                    rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ = C1697890uAy.LJ(model);
                                    rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZLLL(model, rTSFeedPlayletAutoPlayViewModel.LJIJI(), rTSFeedPlayletAutoPlayViewModel.LJIJJ(), rTSFeedPlayletAutoPlayViewModel.LJIJJLI(), rTSFeedPlayletAutoPlayViewModel.LJIL(), rTSFeedPlayletAutoPlayViewModel.LJIIJJI(), aLambdaS917S0100000_33);
                                } else if (!rTSFeedPlayletAutoPlayViewModel.LJJII() && !rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZIZ(model)) {
                                    rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZJ = C1697890uAy.LJ(model);
                                    rTSFeedPlayletAutoPlayViewModel.LJIILJJIL().LIZLLL(model, rTSFeedPlayletAutoPlayViewModel.LJIJI(), rTSFeedPlayletAutoPlayViewModel.LJIJJ(), rTSFeedPlayletAutoPlayViewModel.LJIJJLI(), rTSFeedPlayletAutoPlayViewModel.LJIL(), rTSFeedPlayletAutoPlayViewModel.LJIIJJI(), aLambdaS917S0100000_33);
                                }
                            }
                        }
                        C1701160uGF c1701160uGFLJJ = rTSFeedPlayletAutoPlayViewModel.LJJ();
                        c1701160uGFLJJ.getClass();
                        c1701160uGFLJJ.b = rTSFeedPlayletAutoPlayViewModel;
                        c1701160uGFLJJ.c = true;
                        C1695010u6K c1695010u6K = c1701160uGFLJJ.a;
                        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (qLiveData = seriesFlowVM.M) != null) {
                            qLiveData.observeForever(c1701160uGFLJJ);
                        }
                        InterfaceC1701220uGL interfaceC1701220uGL = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL != null && interfaceC1701220uGL.LIZLLL(awemeLIZIZ)) {
                            rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZLLL = 0;
                        } else {
                            rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZLLL = 1;
                        }
                        C1701120uGB c1701120uGBLJIIL = rTSFeedPlayletAutoPlayViewModel.LJIIL();
                        int i2 = C949110ahG.LIZ;
                        Integer numValueOf2 = Integer.valueOf(awemeLIZIZ.getCeOuterVV());
                        if (numValueOf2 != null) {
                            iIntValue = numValueOf2.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        InterfaceC1701220uGL interfaceC1701220uGL2 = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL2 != null) {
                            zLIZLLL = interfaceC1701220uGL2.LIZLLL(awemeLIZIZ);
                        } else {
                            zLIZLLL = 0;
                        }
                        c1701120uGBLJIIL.LIZLLL = Math.max(iIntValue, !zLIZLLL);
                        C1701120uGB c1701120uGBLJIIL2 = rTSFeedPlayletAutoPlayViewModel.LJIIL();
                        Boolean boolValueOf = Boolean.valueOf(awemeLIZIZ.isOutBlock());
                        if (boolValueOf != null) {
                            zBooleanValue = boolValueOf.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        c1701120uGBLJIIL2.LJ = zBooleanValue;
                        Integer numValueOf3 = Integer.valueOf(awemeLIZIZ.getCeOuterVV());
                        if (numValueOf3 == null || numValueOf3.intValue() < 0) {
                            awemeLIZIZ.setCeOuterVV(rTSFeedPlayletAutoPlayViewModel.LJIIL().LIZLLL);
                        }
                        InterfaceC1701220uGL interfaceC1701220uGL3 = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL3 != null && interfaceC1701220uGL3.LJ(awemeLIZIZ)) {
                            rTSFeedPlayletAutoPlayViewModel.LJIIL().LJ = true;
                            awemeLIZIZ.setOutBlock(true);
                            C1701280uGR.LIZ(rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL(), "ce_is_out_block", ProfileManager.VERSION);
                        }
                        C1701150uGE c1701150uGELJIIZILJ2 = rTSFeedPlayletAutoPlayViewModel.LJIIZILJ();
                        C1701110uGA c1701110uGALJIILIIL3 = rTSFeedPlayletAutoPlayViewModel.LJIILIIL();
                        c1701110uGALJIILIIL3.getClass();
                        InterfaceC1685090tqK interfaceC1685090tqKLIZLLL = c1701110uGALJIILIIL3.LJFF().LIZLLL(awemeLIZIZ);
                        InterfaceC1685090tqK interfaceC1685090tqK2 = c1701150uGELJIIZILJ2.a;
                        if (interfaceC1685090tqK2 != null) {
                            interfaceC1685090tqK2.LJJII(c1701150uGELJIIZILJ2);
                        }
                        if (interfaceC1685090tqKLIZLLL != null) {
                            c1701150uGELJIIZILJ2.a = interfaceC1685090tqKLIZLLL;
                        }
                        InterfaceC1685090tqK interfaceC1685090tqK3 = c1701150uGELJIIZILJ2.a;
                        if (interfaceC1685090tqK3 != null) {
                            interfaceC1685090tqK3.LIZLLL(c1701150uGELJIIZILJ2);
                        }
                        C1701150uGE c1701150uGELJIIZILJ3 = rTSFeedPlayletAutoPlayViewModel.LJIIZILJ();
                        c1701150uGELJIIZILJ3.getClass();
                        c1701150uGELJIIZILJ3.c = rTSFeedPlayletAutoPlayViewModel;
                        InterfaceC1685090tqK interfaceC1685090tqK4 = c1701150uGELJIIZILJ3.a;
                        if (interfaceC1685090tqK4 != null) {
                            interfaceC1685090tqK4.LIZLLL(c1701150uGELJIIZILJ3);
                        }
                        c1701150uGELJIIZILJ3.b = true;
                    }
                    rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LJI(awemeLIZIZ, rTSFeedPlayletAutoPlayViewModel.LJIILIIL().LIZLLL());
                    C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPageSelected complete");
                }
            }
        }
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(nullableActivity)) != null && (c1681230tk6 = (C1681230tk6) this.n.getValue()) != null && (mutableSharedFlow = c1681230tk6.a) != null && (flowOnEach = FlowKt.onEach(mutableSharedFlow, new RTSPlayletVideoAutoPlayComponent$onPageSelected$1$1(this, null))) != null) {
            CoroutinesUitlsKt.LIZIZ(flowOnEach, lifecycleScope);
        }
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onPageSelected end");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onViewCreated start");
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent configAllServices start");
        C1701430uGg.LIZ = new InterfaceC1701330uGW() { // from class: X.0uCd
            @Override // X.InterfaceC1701330uGW
            public final void LIZ(int i, Aweme aweme) {
                String aid;
                if (aweme != null && aweme.isSeriesAweme() && (aid = aweme.getAid()) != null) {
                    PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
                    PlayletProgressHistoryManager.LJFF(i, aid);
                }
            }

            @Override // X.InterfaceC1701330uGW
            public final void LIZIZ(Aweme aweme, C1701110uGA context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (aweme != null && aweme.isSeriesAweme() && aweme.getAid() != null) {
                    PlayletProgressHistoryManager.LIZ.LJ(context.LJ().getContextP(), aweme, "PlayletVideoAutoPlayComponent onPausePlay");
                }
            }
        };
        final InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        C1701380uGb.LIZ = new InterfaceC1701270uGQ(interfaceC1659530tB6) { // from class: X.0uA6
            public final InterfaceC1659530tB6 LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "feedContext");
                this.LIZ = interfaceC1659530tB6;
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LIZIZ(Aweme aweme, String str) {
                C1697090u9g.LJIILJJIL(str, "natural_slide_play_once", null, aweme, null);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LIZJ(Aweme aweme, String str) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("current_aweme_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("playlet_id", aweme.getSeriesId());
                C1697090u9g.LJIILJJIL(str, "playlet_auto_play_prerequest_success", eventMapBuilderNewBuilder.builder(), aweme, null);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LIZ(Aweme aweme, String str) {
                String eventType;
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FeedParam paramP = this.LIZ.getParamP();
                String seriesId = null;
                if (paramP != null) {
                    eventType = paramP.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                }
                eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
                eventMapBuilderNewBuilder.appendParam("new_api", "0");
                C1697090u9g.LJIILJJIL(str, "playlet_auto_play_preload_start", eventMapBuilderNewBuilder.builder(), aweme, null);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LJFF(String enterFrom, String key, String value) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                MobTracker.INSTANCE.getClass();
                MobTracker.LIZJ(enterFrom, key, value);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LJ(Aweme aweme, String str, String str2) {
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                String seriesId = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                }
                eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
                eventMapBuilderNewBuilder.appendParam("request_type", str2);
                C1697090u9g.LJIILJJIL(str, "playlet_auto_play_prerequest_start", eventMapBuilderNewBuilder.builder(), aweme, null);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LIZLLL(long j, Aweme aweme, String str, boolean z) {
                String eventType;
                String aid;
                String str2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FeedParam paramP = this.LIZ.getParamP();
                String seriesId = null;
                if (paramP != null) {
                    eventType = paramP.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam("cache_size", String.valueOf(j));
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                }
                eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("new_api", str2);
                C1697090u9g.LJIILJJIL(str, "playlet_auto_play_preload_success", eventMapBuilderNewBuilder.builder(), aweme, null);
            }

            @Override // X.InterfaceC1701270uGQ
            public final void LJI(Aweme aweme, String str, String str2, String str3) {
                String eventType;
                String aid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FeedParam paramP = this.LIZ.getParamP();
                String seriesId = null;
                if (paramP != null) {
                    eventType = paramP.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
                eventMapBuilderNewBuilder.appendParam("detail", str3);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                }
                eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
                C1697090u9g.LJIILJJIL(str, "playlet_auto_play_fail_event", eventMapBuilderNewBuilder.builder(), aweme, null);
            }
        };
        final InterfaceC1659530tB6 interfaceC1659530tB62 = this.a;
        C1701370uGa.LIZ = new InterfaceC1701180uGH(interfaceC1659530tB62) { // from class: X.0uA5
            public final InterfaceC1659530tB6 LIZ;

            @Override // X.InterfaceC1701180uGH
            public final boolean LJIIIIZZ() {
                Lazy lazy = PlayletAutoPlayIgnorePopView.LIZ;
                return PlayletAutoPlayIgnorePopView.LIZIZ;
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJIIJJI() {
                return LynxViewPreloadExperiment.LIZ();
            }

            @Override // X.InterfaceC1701180uGH
            public final int LIZ() {
                return PlayletFeedInsertAdExp.LIZIZ().LJFF();
            }

            @Override // X.InterfaceC1701180uGH
            public final int LIZIZ() {
                return PlayletAutoPlayTimeConfig.LIZ().LIZIZ();
            }

            @Override // X.InterfaceC1701180uGH
            public final int LJ() {
                return PlayletFeedInsertAdExp.LIZIZ().LJ();
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJFF() {
                return PlayletBlackScreenFixSetting.LIZ().LIZ();
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJII() {
                return PlayletBlackScreenFixSetting.LIZ().LIZIZ();
            }

            @Override // X.InterfaceC1701180uGH
            public final int LJIIIZ() {
                return PlayletAutoPlayTimeConfig.LIZ().LIZ();
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LIZJ() {
                VideoItemParams videoItemParams;
                C1694150u4w c1694150u4w = C1694150u4w.LIZIZ;
                IFeedViewHolder currentViewHolderP = this.LIZ.getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    videoItemParams = currentViewHolderP.getVideoItemParams();
                } else {
                    videoItemParams = null;
                }
                return c1694150u4w.LIZIZ(videoItemParams);
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJIIJ() {
                C1697400uAB c1697400uAB = (C1697400uAB) PlayletAutoPlayAllowOpt.LIZIZ.getValue();
                if (c1697400uAB != null && c1697400uAB.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJIIL() {
                C1697400uAB c1697400uAB = (C1697400uAB) PlayletAutoPlayAllowOpt.LIZIZ.getValue();
                if (c1697400uAB != null && c1697400uAB.LIZIZ()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1659530tB62, "feedContext");
                this.LIZ = interfaceC1659530tB62;
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LIZLLL(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return PlayletAutoPlayOpt.LIZ(model);
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJIILIIL(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                return FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.LIZ.getActivityP(), eventType);
            }

            @Override // X.InterfaceC1701180uGH
            public final boolean LJI(Aweme model, String enterFrom) {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(model, "model");
                return C1678740tg5.LIZ(model, enterFrom);
            }
        };
        C1701440uGh.LIZ = new InterfaceC1701340uGX() { // from class: X.0kJC
            @Override // X.InterfaceC1701340uGX
            public final boolean isAppBackground() {
                return AppMonitor.INSTANCE.isAppBackground();
            }

            @Override // X.InterfaceC1701340uGX
            public final boolean LIZ() {
                return FeedPinchService.INSTANCE.getSpeedService().LIZ();
            }

            @Override // X.InterfaceC1701340uGX
            public final boolean LIZJ() {
                return !PopViewManager.LJFF().isEmpty();
            }

            @Override // X.InterfaceC1701340uGX
            public final String LIZIZ() {
                List<String> listLJFF = PopViewManager.LJFF();
                if (!(!listLJFF.isEmpty())) {
                    listLJFF = null;
                }
                String strValueOf = String.valueOf(listLJFF);
                if (strValueOf.length() <= 0) {
                    return null;
                }
                return strValueOf;
            }
        };
        C1701450uGi.LIZ = new RTSDialogUtilImpl(this.a);
        C1700270uEo.LIZ = new InterfaceC1701220uGL() { // from class: X.0u15
            @Override // X.InterfaceC1701220uGL
            public final void LJIIIZ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LIZ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1691500u0f.LIZIZ.LIZ(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LIZIZ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1697760uAl.LIZIZ.LIZIZ(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LIZJ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1692490u2G.LIZIZ.LIZJ(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LIZLLL(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1692520u2J.LIZIZ.LIZLLL(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LJ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1694520u5X.LIZIZ.LJ(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LJFF(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1694520u5X.LIZIZ.LJFF(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LJI(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1697760uAl.LIZIZ.LJI(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LJII(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1692490u2G.LIZIZ.LJII(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final boolean LJIIIIZZ(Aweme model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return C1691500u0f.LIZIZ.LJIIIIZZ(model);
            }

            @Override // X.InterfaceC1701220uGL
            public final void LJIIJ(Aweme model, int i, Object obj, long j, boolean z) {
                Intrinsics.checkNotNullParameter(model, "model");
                C1693430u3m c1693430u3m = C1693430u3m.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.payment.api.SendAwardConfig");
                c1693430u3m.LIZJ(model, i, (C1695530u7A) obj, j, z);
            }
        };
        C1701390uGc.LIZ = new InterfaceC1701410uGe() { // from class: X.0uGM
            @Override // X.InterfaceC1701410uGe
            public final void LIZ(String business) {
                Intrinsics.checkNotNullParameter(business, "business");
                ALog.w(business, "observe failed");
            }

            @Override // X.InterfaceC1701410uGe
            public final void LIZJ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.d("RTSPlayletAutoPlay", message);
            }

            @Override // X.InterfaceC1701410uGe
            public final void info(String business, String message) {
                Intrinsics.checkNotNullParameter(business, "business");
                Intrinsics.checkNotNullParameter(message, "message");
                ALog.i(business, message);
            }
        };
        C1701360uGZ.LIZ = new InterfaceC1701310uGU() { // from class: X.0uGD
            @Override // X.InterfaceC1701310uGU
            public final String LIZ(String str) {
                return C13QI.LIZIZ(str);
            }

            @Override // X.InterfaceC1701310uGU
            public final int LIZJ(Aweme model) {
                VideoUrlModel playAddr;
                Intrinsics.checkNotNullParameter(model, "model");
                Video video = model.getVideo();
                if (video != null) {
                    playAddr = video.getPlayAddr();
                } else {
                    playAddr = null;
                }
                return C13S7.LIZLLL(playAddr);
            }

            @Override // X.InterfaceC1701310uGU
            public final void LIZIZ(SimVideoUrlModel simVideoUrlModel, final Function2 completion) {
                Intrinsics.checkNotNullParameter(completion, "completion");
                C13J7.LIZ().LJJLIIIJILLIZJL(simVideoUrlModel, 921600L, PreloadType.Normal.INSTANCE, new InterfaceC20069313Xs() { // from class: X.02AK
                    @Override // X.InterfaceC20069313Xs
                    public final /* synthetic */ void LIZIZ(int i, String str, String str2, long j, long j2, int i2, int i3) {
                    }

                    @Override // X.InterfaceC20069313Xs
                    public final void LIZ(int i, long j, long j2, String str) {
                        if (i == 2) {
                            completion.invoke(Boolean.TRUE, Long.valueOf(j2));
                        } else {
                            completion.invoke(Boolean.FALSE, 0L);
                        }
                    }
                });
            }
        };
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent configAllServices end");
        this.o = new RTSFeedPlayletAutoPlayViewModel((C1701110uGA) this.p.getValue(), (C1697900uAz) this.q.getValue(), (C1701420uGf) this.s.getValue(), (C1701290uGS) this.r.getValue(), (C1399640mPv) this.f11628t.getValue(), (C1701150uGE) this.u.getValue(), (C1701210uGK) this.v.getValue(), (C1701130uGC) this.w.getValue(), (C1701170uGG) this.x.getValue(), (C1701240uGN) this.y.getValue(), (C1701060uG5) this.z.getValue(), (C1700230uEk) this.A.getValue(), (C1700250uEm) this.B.getValue(), (C1701160uGF) this.C.getValue());
        C1701260uGP.LIZ("RTSPlayletVideoAutoPlayComponent onViewCreated end");
    }
}
