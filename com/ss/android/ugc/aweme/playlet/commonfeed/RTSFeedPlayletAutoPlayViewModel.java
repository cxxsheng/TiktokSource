package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1399640mPv;
import X.C13J7;
import X.C13S7;
import X.C1695010u6K;
import X.C1697370uA8;
import X.C1697690uAe;
import X.C1697890uAy;
import X.C1697900uAz;
import X.C1698720uCJ;
import X.C1700230uEk;
import X.C1700250uEm;
import X.C1700260uEn;
import X.C1700270uEo;
import X.C1700280uEp;
import X.C1701060uG5;
import X.C1701110uGA;
import X.C1701120uGB;
import X.C1701130uGC;
import X.C1701150uGE;
import X.C1701160uGF;
import X.C1701170uGG;
import X.C1701190uGI;
import X.C1701210uGK;
import X.C1701240uGN;
import X.C1701250uGO;
import X.C1701260uGP;
import X.C1701280uGR;
import X.C1701290uGS;
import X.C1701320uGV;
import X.C1701360uGZ;
import X.C1701370uGa;
import X.C1701380uGb;
import X.C1701400uGd;
import X.C1701420uGf;
import X.C1701430uGg;
import X.C1701440uGh;
import X.C1701450uGi;
import X.C1701460uGj;
import X.C948920agx;
import X.C950360ajH;
import X.InterfaceC1399650mPw;
import X.InterfaceC1685090tqK;
import X.InterfaceC1700240uEl;
import X.InterfaceC1700290uEq;
import X.InterfaceC1701070uG6;
import X.InterfaceC1701180uGH;
import X.InterfaceC1701220uGL;
import X.InterfaceC1701270uGQ;
import X.InterfaceC1701300uGT;
import X.InterfaceC1701310uGU;
import X.InterfaceC1701330uGW;
import X.InterfaceC1701340uGX;
import X.InterfaceC1701350uGY;
import X.InterfaceC1701470uGk;
import X.InterfaceC1701560uGt;
import X.InterfaceC1701570uGu;
import X.InterfaceC1701580uGv;
import X.InterfaceC1701590uGw;
import X.InterfaceC1701600uGx;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.exp.PlayletAutoPlayPrepareOpt;
import com.ss.android.ugc.aweme.playlet.exp.PlayletAutoPlayReplaceNextPrepareExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletPreloadSizeExp;
import com.ss.android.ugc.aweme.playlet.exp.RTSAutoPlayPreloadFixExp;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S0210000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RTSFeedPlayletAutoPlayViewModel implements InterfaceC1399650mPw, InterfaceC1701600uGx, InterfaceC1701560uGt, InterfaceC1701570uGu, InterfaceC1700240uEl, InterfaceC1700290uEq, InterfaceC1701070uG6, InterfaceC1701470uGk, InterfaceC1701580uGv, InterfaceC1701590uGw {
    public static final /* synthetic */ int LJIILL = 0;
    public C1701120uGB LIZ;
    public C1701110uGA LIZIZ;
    public C1697900uAz LIZJ;
    public C1701290uGS LIZLLL;
    public C1701420uGf LJ;
    public C1399640mPv LJFF;
    public C1701150uGE LJI;
    public C1701210uGK LJII;
    public C1701130uGC LJIIIIZZ;
    public C1701170uGG LJIIIZ;
    public C1701240uGN LJIIJ;
    public C1701060uG5 LJIIJJI;
    public C1700230uEk LJIIL;
    public C1700250uEm LJIILIIL;
    public C1701160uGF LJIILJJIL;

    @Override // X.InterfaceC1701070uG6
    public final void onLoginSuccess() {
        LJJIII();
    }

    public final C1701120uGB LJIIL() {
        C1701120uGB c1701120uGB = this.LIZ;
        if (c1701120uGB != null) {
            return c1701120uGB;
        }
        Intrinsics.throwUninitializedPropertyAccessException("autoPlayState");
        return null;
    }

    public final C1701110uGA LJIILIIL() {
        C1701110uGA c1701110uGA = this.LIZIZ;
        if (c1701110uGA != null) {
            return c1701110uGA;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final C1697900uAz LJIILJJIL() {
        C1697900uAz c1697900uAz = this.LIZJ;
        if (c1697900uAz != null) {
            return c1697900uAz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataSource");
        return null;
    }

    public final C1701170uGG LJIILL() {
        C1701170uGG c1701170uGG = this.LJIIIZ;
        if (c1701170uGG != null) {
            return c1701170uGG;
        }
        Intrinsics.throwUninitializedPropertyAccessException("downloadProgressListener");
        return null;
    }

    public final C1701420uGf LJIILLIIL() {
        C1701420uGf c1701420uGf = this.LJ;
        if (c1701420uGf != null) {
            return c1701420uGf;
        }
        Intrinsics.throwUninitializedPropertyAccessException("insertAdVM");
        return null;
    }

    public final C1701150uGE LJIIZILJ() {
        C1701150uGE c1701150uGE = this.LJI;
        if (c1701150uGE != null) {
            return c1701150uGE;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBlockListener");
        return null;
    }

    public final C1701290uGS LJIJ() {
        C1701290uGS c1701290uGS = this.LIZLLL;
        if (c1701290uGS != null) {
            return c1701290uGS;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerManager");
        return null;
    }

    public final C1701160uGF LJJ() {
        C1701160uGF c1701160uGF = this.LJIILJJIL;
        if (c1701160uGF != null) {
            return c1701160uGF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestResultListener");
        return null;
    }

    @Override // X.InterfaceC1399650mPw
    public final void LIZ() {
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        C1701110uGA context = LJIILIIL();
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1701330uGW interfaceC1701330uGW = C1701430uGg.LIZ;
        if (interfaceC1701330uGW != null) {
            interfaceC1701330uGW.LIZIZ(awemeLIZIZ, context);
        }
    }

    @Override // X.InterfaceC1701560uGt
    public final void LIZIZ() {
        C1701260uGP.LIZ("onDataFetchChanged start");
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null && LJIILJJIL().LIZIZ(awemeLIZIZ)) {
            String strLIZLLL = LJIILIIL().LIZLLL();
            InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ != null) {
                interfaceC1701270uGQ.LIZJ(awemeLIZIZ, strLIZLLL);
            }
            C1701260uGP.LIZ("onDataFetchChanged handleNextPreAction");
            LJJIFFI();
            C1701130uGC c1701130uGC = this.LJIIIIZZ;
            if (c1701130uGC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataFetchListener");
                c1701130uGC = null;
            }
            c1701130uGC.LIZ(this);
        }
    }

    @Override // X.InterfaceC1701600uGx
    public final void LJIIIIZZ() {
        LJIIL().LJ = true;
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null) {
            awemeLIZIZ.setOutBlock(true);
        }
        C1701280uGR.LIZ(LJIILIIL().LIZLLL(), "ce_is_out_block", ProfileManager.VERSION);
    }

    public final String LJIIJJI() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJIIL().LIZJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(LJIILIIL().LIZ());
        return (String) ((LinkedHashMap) LJIIL().LJIIJ).get(StringBuilderCache.release(sb));
    }

    public final int LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJIIL().LIZJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(LJIILIIL().LIZ());
        Integer num = (Integer) ((LinkedHashMap) LJIIL().LJIIIIZZ).get(StringBuilderCache.release(sb));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final String LJIL() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJIIL().LIZJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(LJIILIIL().LIZ());
        return (String) ((LinkedHashMap) LJIIL().LJIIIZ).get(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1399650mPw
    public final void onRenderFirstFrame() {
        if (LJIIJ(LJIILIIL().LIZLLL()) && !LJJII()) {
            LJIJ().LIZ(LJIILIIL().LIZIZ(), false, false);
        }
    }

    public final long LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJIIL().LIZJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(LJIILIIL().LIZ());
        Long l = (Long) ((LinkedHashMap) LJIIL().LJI).get(StringBuilderCache.release(sb));
        if (l != null) {
            return l.longValue();
        }
        return C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, 0);
    }

    public final long LJIJJ() {
        StringBuilder sb = StringBuilderCache.get();
        String str = LJIIL().LIZJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        sb.append(LJIILIIL().LIZ());
        Long l = (Long) ((LinkedHashMap) LJIIL().LJII).get(StringBuilderCache.release(sb));
        if (l != null) {
            return l.longValue();
        }
        return C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, -1);
    }

    public final boolean LJJII() {
        long jLongValue;
        long jLongValue2;
        SeriesStatsStruct seriesStatsStruct;
        Long lValueOf;
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ == null) {
            return true;
        }
        if (awemeLIZIZ.isSeriesContinueAdAweme() && (awemeLIZIZ = C1697690uAe.LIZIZ(awemeLIZIZ)) == null) {
            return true;
        }
        if (awemeLIZIZ.seriesPlayInfo != null) {
            Long lLIZLLL = C1697890uAy.LIZLLL(awemeLIZIZ);
            if (lLIZLLL == null || lLIZLLL.longValue() <= 0) {
                return true;
            }
            return false;
        }
        Long lLIZIZ = C1697890uAy.LIZIZ(awemeLIZIZ);
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        SeriesStructV2 seriesStructV2 = awemeLIZIZ.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null && (lValueOf = Long.valueOf(seriesStatsStruct.updatedToEpisode)) != null) {
            jLongValue2 = lValueOf.longValue();
        } else {
            jLongValue2 = Long.MIN_VALUE;
        }
        if (jLongValue >= jLongValue2) {
            return true;
        }
        return false;
    }

    public final void LJJIFFI() {
        Aweme awemeLIZ;
        InterfaceC1701180uGH interfaceC1701180uGH;
        Video video;
        if (!LJIIL().LIZIZ) {
            LJIIL().getClass();
            Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
            if (awemeLIZIZ != null) {
                if (!LJIILJJIL().LIZIZ(awemeLIZIZ) && LJIILJJIL().LIZ() == null) {
                    C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "handleNextPreAction currentModel invaild");
                    return;
                }
                awemeLIZ = LJIILJJIL().LIZ();
                if (awemeLIZ == null) {
                    awemeLIZ = LJIILJJIL().LIZJ(awemeLIZIZ);
                }
                String enterFrom = LJIILIIL().LIZLLL();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                interfaceC1701180uGH = C1701370uGa.LIZ;
                if (interfaceC1701180uGH == null && interfaceC1701180uGH.LJI(awemeLIZ, enterFrom)) {
                    if (C1700280uEp.LIZ(awemeLIZ)) {
                        LJJIIZ(awemeLIZ);
                        InterfaceC1701180uGH interfaceC1701180uGH2 = C1701370uGa.LIZ;
                        if (interfaceC1701180uGH2 != null && interfaceC1701180uGH2.LJIIJJI()) {
                            C1701110uGA c1701110uGALJIILIIL = LJIILIIL();
                            Aweme awemeLIZIZ2 = LJIILIIL().LIZIZ();
                            String eventType = LJIILIIL().LIZLLL();
                            c1701110uGALJIILIIL.getClass();
                            Intrinsics.checkNotNullParameter(eventType, "eventType");
                            c1701110uGALJIILIIL.LJFF().LJIIIIZZ(awemeLIZ, awemeLIZIZ2, eventType);
                        }
                        InterfaceC1701220uGL interfaceC1701220uGL = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL == null || !interfaceC1701220uGL.LJI(awemeLIZ)) {
                            return;
                        }
                    }
                    InterfaceC1701220uGL interfaceC1701220uGL2 = C1700270uEo.LIZ;
                    if (interfaceC1701220uGL2 != null && interfaceC1701220uGL2.LIZ(awemeLIZ)) {
                        LJJIIZ(awemeLIZ);
                        InterfaceC1701220uGL interfaceC1701220uGL3 = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL3 != null && interfaceC1701220uGL3.LJIIIIZZ(awemeLIZ)) {
                            return;
                        }
                    }
                    InterfaceC1701220uGL interfaceC1701220uGL4 = C1700270uEo.LIZ;
                    if (interfaceC1701220uGL4 != null && interfaceC1701220uGL4.LJ(awemeLIZ)) {
                        return;
                    }
                    InterfaceC1701220uGL interfaceC1701220uGL5 = C1700270uEo.LIZ;
                    if ((interfaceC1701220uGL5 == null || !interfaceC1701220uGL5.LJII(awemeLIZ)) && (video = awemeLIZ.getVideo()) != null && video.getProperPlayAddr() != null) {
                        String aid = awemeLIZ.getAid();
                        if (awemeLIZ.getVideo() != null) {
                            Video video2 = awemeLIZ.getVideo();
                            Intrinsics.checkNotNull(video2);
                            video2.setSourceId(aid);
                        }
                        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "handleNextPreAction tryPreLoadAndRender");
                        LJJIIJZLJL(awemeLIZ, true);
                        LJIIL().LIZIZ = true;
                        return;
                    }
                    return;
                }
            }
            if (LJIILJJIL().LIZ() == null) {
                return;
            } else {
                awemeLIZ = LJIILJJIL().LIZ();
            }
            if (awemeLIZ == null) {
                C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "handleNextPreAction no nextModel");
                return;
            }
            String enterFrom2 = LJIILIIL().LIZLLL();
            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
            interfaceC1701180uGH = C1701370uGa.LIZ;
            if (interfaceC1701180uGH == null) {
            }
        }
    }

    public final void LJJIII() {
        long jLIZIZ;
        SeriesFlowVM seriesFlowVM;
        QLiveData<Boolean> qLiveData;
        SeriesFlowVM seriesFlowVM2;
        Integer numValueOf;
        Long lValueOf;
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM3;
        SeriesFlowVM seriesFlowVM4;
        SeriesFlowVM seriesFlowVM5;
        SeriesFlowVM seriesFlowVM6;
        SeriesFlowVM seriesFlowVM7;
        SeriesFlowVM seriesFlowVM8;
        SeriesFlowVM seriesFlowVM9;
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ == null || !awemeLIZIZ.isSeriesAweme()) {
            return;
        }
        LJJ().LIZ(this);
        Long lLIZIZ = C1697890uAy.LIZIZ(awemeLIZIZ);
        if (lLIZIZ != null) {
            jLIZIZ = lLIZIZ.longValue();
        } else {
            jLIZIZ = C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, 1);
        }
        LJIIL().LIZJ = C1697890uAy.LJ(awemeLIZIZ);
        C1697900uAz c1697900uAzLJIILJJIL = LJIILJJIL();
        long jLJIJI = LJIJI();
        String strLJIL = LJIL();
        String strLJIIJJI = LJIIJJI();
        c1697900uAzLJIILJJIL.getClass();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(awemeLIZIZ);
        C1695010u6K c1695010u6K2 = c1697900uAzLJIILJJIL.LIZ;
        if (c1695010u6K2 != null) {
            Intrinsics.checkNotNull(c1695010u6K2);
            SeriesFlowVM seriesFlowVM10 = new SeriesFlowVM(listMutableListOf, C1697890uAy.LIZ(awemeLIZIZ), jLIZIZ, jLJIJI, strLJIL, strLJIIJJI);
            SeriesFlowVM seriesFlowVM11 = c1695010u6K2.a;
            if (seriesFlowVM11 != null) {
                seriesFlowVM11.onCleared();
            }
            c1695010u6K2.a = seriesFlowVM10;
        }
        C1697900uAz c1697900uAzLJIILJJIL2 = LJIILJJIL();
        String str = LJIIL().LIZJ;
        C1695010u6K c1695010u6K3 = c1697900uAzLJIILJJIL2.LIZ;
        if (c1695010u6K3 != null && (seriesFlowVM9 = c1695010u6K3.a) != null) {
            seriesFlowVM9.A.setValue(str);
        }
        C1697900uAz c1697900uAzLJIILJJIL3 = LJIILJJIL();
        String eventType = LJIILIIL().LIZLLL();
        c1697900uAzLJIILJJIL3.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1695010u6K c1695010u6K4 = c1697900uAzLJIILJJIL3.LIZ;
        if (c1695010u6K4 != null && (seriesFlowVM8 = c1695010u6K4.a) != null) {
            seriesFlowVM8.B = eventType;
        }
        C1697900uAz c1697900uAzLJIILJJIL4 = LJIILJJIL();
        String strLIZJ = C1697890uAy.LIZJ(awemeLIZIZ);
        C1695010u6K c1695010u6K5 = c1697900uAzLJIILJJIL4.LIZ;
        if (c1695010u6K5 != null && (seriesFlowVM7 = c1695010u6K5.a) != null) {
            seriesFlowVM7.D = strLIZJ;
        }
        C1697900uAz c1697900uAzLJIILJJIL5 = LJIILJJIL();
        long jLJIJJ = LJIJJ();
        C1695010u6K c1695010u6K6 = c1697900uAzLJIILJJIL5.LIZ;
        if (c1695010u6K6 != null && (seriesFlowVM6 = c1695010u6K6.a) != null) {
            seriesFlowVM6.F = jLJIJJ;
        }
        C1697900uAz c1697900uAzLJIILJJIL6 = LJIILJJIL();
        int iLJIJJLI = LJIJJLI();
        C1695010u6K c1695010u6K7 = c1697900uAzLJIILJJIL6.LIZ;
        if (c1695010u6K7 != null && (seriesFlowVM5 = c1695010u6K7.a) != null) {
            seriesFlowVM5.G = iLJIJJLI;
        }
        C1697900uAz c1697900uAzLJIILJJIL7 = LJIILJJIL();
        String previousPage = LJIILIIL().LJ().getFeedParamP().getPreviousPage();
        C1695010u6K c1695010u6K8 = c1697900uAzLJIILJJIL7.LIZ;
        if (c1695010u6K8 != null && (seriesFlowVM4 = c1695010u6K8.a) != null) {
            seriesFlowVM4.C = previousPage;
        }
        Set<String> set = LJIIL().LJIIJJI;
        String str2 = LJIIL().LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullParameter(set, "<this>");
        if (set.contains(str2) && (c1695010u6K = LJIILJJIL().LIZ) != null && (seriesFlowVM3 = c1695010u6K.a) != null) {
            seriesFlowVM3.E = 1;
        }
        LJIIL().LIZ = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("disable_insert_ad", ProfileManager.VERSION);
        SeriesPlayDetailInfo seriesPlayDetailInfo = awemeLIZIZ.seriesPlayInfo;
        if (seriesPlayDetailInfo != null && (lValueOf = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex)) != null) {
            linkedHashMap.put("pre_series_aweme_index", lValueOf);
        }
        SeriesMaterialInfo seriesMaterialInfo = awemeLIZIZ.seriesMaterialInfo;
        if (seriesMaterialInfo != null && (numValueOf = Integer.valueOf(seriesMaterialInfo.materialType)) != null) {
            linkedHashMap.put("pre_series_material_type", numValueOf);
        }
        String strLIZLLL = LJIILIIL().LIZLLL();
        InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
        if (interfaceC1701270uGQ != null) {
            interfaceC1701270uGQ.LJ(awemeLIZIZ, strLIZLLL, "refresh");
        }
        C1697900uAz c1697900uAzLJIILJJIL8 = LJIILJJIL();
        c1697900uAzLJIILJJIL8.getClass();
        HashMap<String, Object> map = new HashMap<>(linkedHashMap);
        C1695010u6K c1695010u6K9 = c1697900uAzLJIILJJIL8.LIZ;
        if (c1695010u6K9 != null && (seriesFlowVM2 = c1695010u6K9.a) != null) {
            seriesFlowVM2.qU(map);
        }
        C1701160uGF c1701160uGFLJJ = LJJ();
        c1701160uGFLJJ.getClass();
        c1701160uGFLJJ.b = this;
        c1701160uGFLJJ.c = true;
        C1695010u6K c1695010u6K10 = c1701160uGFLJJ.a;
        if (c1695010u6K10 != null && (seriesFlowVM = c1695010u6K10.a) != null && (qLiveData = seriesFlowVM.M) != null) {
            qLiveData.observeForever(c1701160uGFLJJ);
        }
        C1701110uGA c1701110uGALJIILIIL = LJIILIIL();
        c1701110uGALJIILIIL.getClass();
        c1701110uGALJIILIIL.LJFF().LJIIIZ(awemeLIZIZ);
    }

    public final void LJJIIJ() {
        InterfaceC1701220uGL interfaceC1701220uGL;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        String str;
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "tryAutoNext start");
        if (LJJII()) {
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "tryAutoNext isLastEpisode");
            return;
        }
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ == null) {
            return;
        }
        String value = null;
        if (LJIILJJIL().LIZ() != null) {
            Aweme awemeLIZ = LJIILJJIL().LIZ();
            Intrinsics.checkNotNull(awemeLIZ);
            LJIIL().LIZIZ = false;
            C1695010u6K c1695010u6K = LJIILJJIL().LIZ;
            if (c1695010u6K != null && c1695010u6K.a != null) {
                Intrinsics.checkNotNull(c1695010u6K);
                SeriesFlowVM seriesFlowVM3 = c1695010u6K.a;
                Intrinsics.checkNotNull(seriesFlowVM3);
                seriesFlowVM3.K = null;
            }
            LJJI(awemeLIZ);
        } else {
            if (LJIILJJIL().LIZIZ(awemeLIZIZ)) {
                LJIIL().LIZ = false;
                Aweme awemeLIZJ = LJIILJJIL().LIZJ(awemeLIZIZ);
                if (awemeLIZJ == null) {
                    str = "unknown";
                } else if (!awemeLIZJ.isSeriesAweme()) {
                    str = "is not series aweme";
                } else {
                    String enterFrom = LJIILIIL().LIZLLL();
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
                    if (interfaceC1701180uGH != null && interfaceC1701180uGH.LJI(awemeLIZJ, enterFrom)) {
                        InterfaceC1701220uGL interfaceC1701220uGL2 = C1700270uEo.LIZ;
                        if (interfaceC1701220uGL2 == null || !interfaceC1701220uGL2.LIZLLL(awemeLIZJ)) {
                            LJIIL().LIZLLL++;
                        }
                        LJJI(awemeLIZJ);
                        LJIIL().LIZIZ = false;
                    } else {
                        str = "freewatch iaa not allow";
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryAutoNext failDetail: ");
                sb.append(str);
                C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb));
                String strLIZLLL = LJIILIIL().LIZLLL();
                InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
                if (interfaceC1701270uGQ != null) {
                    interfaceC1701270uGQ.LJI(awemeLIZIZ, strLIZLLL, "nonext", str);
                }
                LJIJ().LIZ(LJIILIIL().LIZIZ(), true, true);
                return;
            }
            C1695010u6K c1695010u6K2 = LJIILJJIL().LIZ;
            if (c1695010u6K2 != null && (seriesFlowVM = c1695010u6K2.a) != null && seriesFlowVM.L != null) {
                C1695010u6K c1695010u6K3 = LJIILJJIL().LIZ;
                if (c1695010u6K3 != null && (seriesFlowVM2 = c1695010u6K3.a) != null) {
                    value = seriesFlowVM2.L;
                }
                Intrinsics.checkNotNull(value);
            } else if (LJIIL().LIZ) {
                value = RTSAutoPlayFailDetail.REQUESTING.getValue();
            } else if (!LJIIJ(LJIILIIL().LIZLLL())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(RTSAutoPlayFailDetail.NOT_MEET_CONDITION.getValue());
                sb2.append(": ");
                sb2.append(LJIILIIL().LIZLLL());
                value = StringBuilderCache.release(sb2);
            } else if (LJIILIIL().LIZIZ() == null) {
                value = RTSAutoPlayFailDetail.GET_CURRENT_AWEME_FAILED_WHEN_PRELOAD.getValue();
            } else {
                Aweme model = LJIILIIL().LIZIZ();
                Intrinsics.checkNotNull(model);
                Intrinsics.checkNotNullParameter(model, "model");
                if (!model.isSeriesAweme() && !model.isSeriesContinueAdAweme()) {
                    value = RTSAutoPlayFailDetail.CURRENT_AWEME_IS_NOT_SERIES_AWEME_WHEN_PRELOAD.getValue();
                } else {
                    C1695010u6K c1695010u6K4 = LJIILJJIL().LIZ;
                    if (c1695010u6K4 != null && c1695010u6K4.a != null) {
                        if (LJIILIIL().LIZJ() == null) {
                            value = RTSAutoPlayFailDetail.GET_REMAIN_PLAY_TIME_FAILED_WHEN_PRELOAD.getValue();
                        } else if (C1700280uEp.LIZ(model) || ((interfaceC1701220uGL = C1700270uEo.LIZ) != null && interfaceC1701220uGL.LJFF(model))) {
                            value = RTSAutoPlayFailDetail.CURRENT_AWEME_IS_NOT_PAID_WHEN_PRELOAD.getValue();
                        } else {
                            value = "";
                        }
                    } else {
                        value = RTSAutoPlayFailDetail.GET_SERIES_FLOW_VM_FAILED_WHEN_PRELOAD.getValue();
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryAutoNext not hasNextEpisode or ad, failDetail: ");
            sb3.append(value);
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb3));
            String strLIZLLL2 = LJIILIIL().LIZLLL();
            InterfaceC1701270uGQ interfaceC1701270uGQ2 = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ2 != null) {
                interfaceC1701270uGQ2.LJI(awemeLIZIZ, strLIZLLL2, "nonext", value);
            }
            LJIJ().LIZ(LJIILIIL().LIZIZ(), true, true);
        }
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "tryAutoNext end");
    }

    @Override // X.InterfaceC1399650mPw
    public final void onPlayCompleted() {
        boolean zLJIIJ;
        boolean z;
        InterfaceC1701350uGY interfaceC1701350uGY;
        InterfaceC1701350uGY interfaceC1701350uGY2;
        InterfaceC1701350uGY interfaceC1701350uGY3;
        InterfaceC1701350uGY interfaceC1701350uGY4;
        boolean z2;
        InterfaceC1701340uGX interfaceC1701340uGX;
        boolean z3;
        String strLIZIZ;
        InterfaceC1701340uGX interfaceC1701340uGX2;
        InterfaceC1701220uGL interfaceC1701220uGL;
        InterfaceC1701220uGL interfaceC1701220uGL2;
        InterfaceC1701220uGL interfaceC1701220uGL3;
        InterfaceC1701340uGX interfaceC1701340uGX3;
        MutableLiveData<Boolean> mutableLiveData;
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPlayCompleted start");
        if (LJIILIIL().LIZIZ() == null) {
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPlayCompleted model is null");
            return;
        }
        Aweme model = LJIILIIL().LIZIZ();
        Intrinsics.checkNotNull(model);
        if (!LJIIJ(LJIILIIL().LIZLLL())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayCompleted not canCurrentSceneAutoPlay eventType: ");
            sb.append(LJIILIIL().LIZLLL());
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb));
            return;
        }
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.isSeriesAweme() && !model.isSeriesContinueAdAweme()) {
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPlayCompleted not Series or Ad");
            return;
        }
        if (model.isSeriesContinueAdAweme()) {
            C1697370uA8 c1697370uA8 = LJIILLIIL().LIZ;
            if (c1697370uA8 != null) {
                Intrinsics.checkNotNull(c1697370uA8);
                c1697370uA8.e = "finish_naturally";
            }
            C1697370uA8 c1697370uA82 = LJIILLIIL().LIZ;
            if (c1697370uA82 != null && (mutableLiveData = c1697370uA82.d) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
        InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
        if (interfaceC1701180uGH != null) {
            zLJIIJ = interfaceC1701180uGH.LJIIJ();
        } else {
            zLJIIJ = false;
        }
        if (!zLJIIJ && (interfaceC1701340uGX3 = C1701440uGh.LIZ) != null && interfaceC1701340uGX3.isAppBackground()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1701180uGH interfaceC1701180uGH2 = C1701370uGa.LIZ;
        if ((interfaceC1701180uGH2 == null || !interfaceC1701180uGH2.LJIIL()) && (((interfaceC1701350uGY = C1701450uGi.LIZ) != null && interfaceC1701350uGY.LIZLLL()) || (((interfaceC1701350uGY2 = C1701450uGi.LIZ) != null && interfaceC1701350uGY2.LIZ()) || (((interfaceC1701350uGY3 = C1701450uGi.LIZ) != null && interfaceC1701350uGY3.LIZJ()) || ((interfaceC1701350uGY4 = C1701450uGi.LIZ) != null && interfaceC1701350uGY4.LIZIZ()))))) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC1701180uGH interfaceC1701180uGH3 = C1701370uGa.LIZ;
        if ((interfaceC1701180uGH3 == null || !interfaceC1701180uGH3.LJIIIIZZ()) && (interfaceC1701340uGX = C1701440uGh.LIZ) != null && interfaceC1701340uGX.LIZJ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            if (C1700280uEp.LIZ(model) || (((interfaceC1701220uGL = C1700270uEo.LIZ) != null && interfaceC1701220uGL.LJFF(model)) || (((interfaceC1701220uGL2 = C1700270uEo.LIZ) != null && interfaceC1701220uGL2.LIZJ(model)) || ((interfaceC1701220uGL3 = C1700270uEo.LIZ) != null && interfaceC1701220uGL3.LIZ(model))))) {
                InterfaceC1701220uGL interfaceC1701220uGL4 = C1700270uEo.LIZ;
                if (interfaceC1701220uGL4 != null) {
                    interfaceC1701220uGL4.LJIIIZ(model);
                }
                C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPlayCompleted payment block");
                InterfaceC1701180uGH interfaceC1701180uGH4 = C1701370uGa.LIZ;
                if (interfaceC1701180uGH4 != null && interfaceC1701180uGH4.LIZJ()) {
                    LJIJ().LIZ(LJIILIIL().LIZIZ(), false, false);
                    return;
                } else {
                    LJIJ().LIZ(LJIILIIL().LIZIZ(), true, true);
                    return;
                }
            }
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "onPlayCompleted tryAutoNext");
            LJJIIJ();
            return;
        }
        LJIJ().LIZ(LJIILIIL().LIZIZ(), true, true);
        InterfaceC1701340uGX interfaceC1701340uGX4 = C1701440uGh.LIZ;
        if (interfaceC1701340uGX4 != null && interfaceC1701340uGX4.isAppBackground()) {
            strLIZIZ = RTSAutoPlayFailDetail.APP_BACKGROUND.getValue();
        } else {
            InterfaceC1701350uGY interfaceC1701350uGY5 = C1701450uGi.LIZ;
            if (interfaceC1701350uGY5 != null && interfaceC1701350uGY5.LIZLLL()) {
                strLIZIZ = RTSAutoPlayFailDetail.SHARE_PANEL_SHOWING.getValue();
            } else {
                InterfaceC1701350uGY interfaceC1701350uGY6 = C1701450uGi.LIZ;
                if (interfaceC1701350uGY6 != null && interfaceC1701350uGY6.LIZ()) {
                    strLIZIZ = RTSAutoPlayFailDetail.COMMENT_PANEL_SHOWING.getValue();
                } else {
                    InterfaceC1701350uGY interfaceC1701350uGY7 = C1701450uGi.LIZ;
                    if (interfaceC1701350uGY7 != null && interfaceC1701350uGY7.LIZJ()) {
                        strLIZIZ = RTSAutoPlayFailDetail.LONG_PRESS_LAYER_SHOWING.getValue();
                    } else {
                        InterfaceC1701350uGY interfaceC1701350uGY8 = C1701450uGi.LIZ;
                        if (interfaceC1701350uGY8 != null && interfaceC1701350uGY8.LIZIZ()) {
                            strLIZIZ = RTSAutoPlayFailDetail.MOVIE_ANCHOR_DIALOG_SHOWING.getValue();
                        } else {
                            InterfaceC1701340uGX interfaceC1701340uGX5 = C1701440uGh.LIZ;
                            if (interfaceC1701340uGX5 == null || !interfaceC1701340uGX5.LIZJ() || (interfaceC1701340uGX2 = C1701440uGh.LIZ) == null || (strLIZIZ = interfaceC1701340uGX2.LIZIZ()) == null) {
                                strLIZIZ = "";
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPlayCompleted pannel block: ");
        sb2.append(strLIZIZ);
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb2));
        String strLIZLLL = LJIILIIL().LIZLLL();
        InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
        if (interfaceC1701270uGQ != null) {
            interfaceC1701270uGQ.LJI(model, strLIZLLL, "block", strLIZIZ);
        }
    }

    public static boolean LJIIJ(String str) {
        if (C948920agx.LJIIJJI("homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar").indexOf(str) != -1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1700290uEq
    public final void LJII(C1700260uEn result) {
        Map<String, Integer> map;
        Intrinsics.checkNotNullParameter(result, "result");
        C1697900uAz c1697900uAzLJIILJJIL = LJIILJJIL();
        c1697900uAzLJIILJJIL.getClass();
        if (result.LIZ == 1 && (map = result.LIZIZ) != null) {
            C950360ajH.LIZIZ(map, new ALambdaS609S0200000_33(c1697900uAzLJIILJJIL, result, 12));
        }
    }

    @Override // X.InterfaceC1700240uEl
    public final void LJIIIZ(String str) {
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null && Intrinsics.areEqual(C1697890uAy.LJ(awemeLIZIZ), str)) {
            LJJIII();
        }
    }

    public final void LJJIIZI(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        C1701290uGS c1701290uGSLJIJ = LJIJ();
        c1701290uGSLJIJ.getClass();
        InterfaceC1701300uGT interfaceC1701300uGT = c1701290uGSLJIJ.LIZ;
        if (interfaceC1701300uGT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            interfaceC1701300uGT = null;
        }
        interfaceC1701300uGT.LIZLLL(aweme);
    }

    @Override // X.InterfaceC1701580uGv
    public final void LIZLLL(boolean z) {
        Aweme awemeLIZIZ;
        MutableLiveData<Boolean> mutableLiveData;
        if (z) {
            InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
            if ((interfaceC1701180uGH == null || interfaceC1701180uGH.LIZ() == 0) && (awemeLIZIZ = LJIILIIL().LIZIZ()) != null) {
                LJJIIZI(LJIILJJIL().LIZJ(awemeLIZIZ));
            }
            LJJIIJ();
            C1697370uA8 c1697370uA8 = LJIILLIIL().LIZ;
            if (c1697370uA8 != null && (mutableLiveData = c1697370uA8.a) != null) {
                mutableLiveData.setValue(Boolean.FALSE);
            }
        }
    }

    @Override // X.InterfaceC1701470uGk
    public final void LJ(Aweme aweme) {
        String aid;
        if (aweme == null) {
            return;
        }
        String aid2 = aweme.getAid();
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && Intrinsics.areEqual(LJIIL().LIZJ, C1697890uAy.LJ(aweme)) && LJIILJJIL().LIZIZ(aweme)) {
            LJJIII();
        }
    }

    @Override // X.InterfaceC1701590uGw
    public final void LJFF(boolean z) {
        if (!z) {
            LJIIL().LIZ = false;
        }
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null) {
            awemeLIZIZ.setCeOuterVV(LJIIL().LIZLLL);
            awemeLIZIZ.setOutBlock(LJIIL().LJ);
        }
    }

    public final void LJJIIZ(Aweme model) {
        String str;
        if (C1700280uEp.LIZ(model)) {
            str = "buy_panel";
        } else {
            Intrinsics.checkNotNullParameter(model, "model");
            InterfaceC1701220uGL interfaceC1701220uGL = C1700270uEo.LIZ;
            if (interfaceC1701220uGL == null || !interfaceC1701220uGL.LIZ(model)) {
                return;
            } else {
                str = "vip_buy_panel";
            }
        }
        C1701110uGA c1701110uGALJIILIIL = LJIILIIL();
        c1701110uGALJIILIIL.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        c1701110uGALJIILIIL.LJFF().LIZ(model, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    @Override // X.InterfaceC1399650mPw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r9) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayViewModel.LIZJ(int):void");
    }

    public final void LJJI(Aweme model) {
        float fFloatValue;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedVM2;
        MutableLiveData<Boolean> mutableLiveData;
        FeedItemFragmentVM feedVM3;
        QLiveData<Boolean> qLiveData2;
        String aid;
        Aweme nextAweme;
        String strLJ;
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Aweme> mutableLiveData3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        String playletFromGroupId;
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "goToNextEpisode start");
        LJIILIIL().LJ().feedMobContext().LJIJJ(LJIILIIL().LIZIZ());
        C1701120uGB c1701120uGBLJIIL = LJIIL();
        InterfaceC1701300uGT interfaceC1701300uGT = LJIJ().LIZ;
        if (interfaceC1701300uGT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            interfaceC1701300uGT = null;
        }
        Float fLIZJ = interfaceC1701300uGT.LIZJ();
        if (fLIZJ != null) {
            fFloatValue = fLIZJ.floatValue();
        } else {
            Intrinsics.checkNotNullParameter(IntCompanionObject.INSTANCE, "<this>");
            fFloatValue = 1;
        }
        c1701120uGBLJIIL.LJFF = fFloatValue;
        Intrinsics.checkNotNullParameter(model, "model");
        model.setPlaySlideMethod("nature_slide");
        C1701280uGR.LIZ(LJIILIIL().LIZLLL(), "play_video_method", "nature_slide");
        Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
        if (awemeLIZIZ != null && C1701400uGd.LIZ(awemeLIZIZ.getPlayletFromGroupId())) {
            String strLIZLLL = LJIILIIL().LIZLLL();
            InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ != null) {
                interfaceC1701270uGQ.LIZIZ(awemeLIZIZ, strLIZLLL);
            }
        }
        String playletFromGroupId2 = model.getPlayletFromGroupId();
        String str = "";
        if (C1701400uGd.LIZ(playletFromGroupId2)) {
            if (awemeLIZIZ == null || ((playletFromGroupId = awemeLIZIZ.getPlayletFromGroupId()) == null && (awemeLIZIZ == null || (playletFromGroupId = awemeLIZIZ.getAid()) == null))) {
                playletFromGroupId = "";
            }
            model.setPlayletFromGroupId(playletFromGroupId);
            C1701110uGA c1701110uGALJIILIIL = LJIILIIL();
            String enterFrom = LJIILIIL().LIZLLL();
            c1701110uGALJIILIIL.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            c1701110uGALJIILIIL.LJFF().LIZIZ(awemeLIZIZ, model, enterFrom);
        }
        if (awemeLIZIZ != null) {
            if (awemeLIZIZ.isSeriesContinueAdAweme()) {
                FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo = model.getFeedAdForcePlayletExtraInfo();
                if (feedAdForcePlayletExtraInfo != null) {
                    boolValueOf2 = Boolean.valueOf(feedAdForcePlayletExtraInfo.isForceVideo());
                } else {
                    boolValueOf2 = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolValueOf2, bool)) {
                    FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo2 = model.getFeedAdForcePlayletExtraInfo();
                    if (feedAdForcePlayletExtraInfo2 != null) {
                        boolValueOf3 = Boolean.valueOf(feedAdForcePlayletExtraInfo2.isForceVideoNatureSlide());
                    } else {
                        boolValueOf3 = null;
                    }
                    if (!Intrinsics.areEqual(boolValueOf3, bool)) {
                        C1697890uAy.LJFF(model, false);
                        C1697890uAy.LJI(model, false);
                    }
                }
            }
            FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo3 = awemeLIZIZ.getFeedAdForcePlayletExtraInfo();
            if (feedAdForcePlayletExtraInfo3 != null) {
                boolValueOf = Boolean.valueOf(feedAdForcePlayletExtraInfo3.isForceVideo());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                C1697890uAy.LJFF(model, true);
                C1697890uAy.LJI(model, true);
            }
            model.setPlayletSourceExtraMob(C1698720uCJ.LIZIZ(awemeLIZIZ, LJIILIIL().LIZLLL()));
        }
        LJIILIIL().LJFF().LJ(playletFromGroupId2);
        LJIILIIL().LJFF().LJFF();
        C1701110uGA c1701110uGALJIILIIL2 = LJIILIIL();
        c1701110uGALJIILIIL2.getClass();
        c1701110uGALJIILIIL2.LJFF().LJII(model);
        C1701420uGf c1701420uGfLJIILLIIL = LJIILLIIL();
        c1701420uGfLJIILLIIL.getClass();
        C1697370uA8 c1697370uA8 = c1701420uGfLJIILLIIL.LIZ;
        if (c1697370uA8 != null && (mutableLiveData3 = c1697370uA8.b) != null) {
            mutableLiveData3.setValue(model);
        }
        C1701110uGA c1701110uGALJIILIIL3 = LJIILIIL();
        int iLIZ = LJIILIIL().LIZ();
        c1701110uGALJIILIIL3.getClass();
        String strR8 = c1701110uGALJIILIIL3.LJFF().R8(iLIZ, model);
        if (strR8 == null) {
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "goToNextEpisode replaceDetailItem success");
            IFeedViewHolder currentViewHolderP = LJIILIIL().LJ().getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.onViewHolderDataChanged();
            }
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "doAfterReplaceItemsSuccess start");
            InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
            if (interfaceC1701180uGH != null && interfaceC1701180uGH.LJFF()) {
                C1701110uGA c1701110uGALJIILIIL4 = LJIILIIL();
                int iLIZ2 = LJIILIIL().LIZ();
                IFeedViewHolder currentViewHolderP2 = c1701110uGALJIILIIL4.LJ().getCurrentViewHolderP();
                if (currentViewHolderP2 != null) {
                    currentViewHolderP2.onViewHolderSelected(iLIZ2);
                }
            } else {
                InterfaceC1701180uGH interfaceC1701180uGH2 = C1701370uGa.LIZ;
                if (interfaceC1701180uGH2 != null && interfaceC1701180uGH2.LJII()) {
                    IFeedViewHolder currentViewHolderP3 = LJIILIIL().LJ().getCurrentViewHolderP();
                    if (currentViewHolderP3 != null && (feedVM3 = currentViewHolderP3.getFeedVM()) != null && (qLiveData2 = feedVM3.d) != null) {
                        qLiveData2.setValue(Boolean.TRUE);
                    }
                    IFeedViewHolder currentViewHolderP4 = LJIILIIL().LJ().getCurrentViewHolderP();
                    if (currentViewHolderP4 != null && (feedVM2 = currentViewHolderP4.getFeedVM()) != null && (mutableLiveData = feedVM2.e6) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                } else {
                    IFeedViewHolder currentViewHolderP5 = LJIILIIL().LJ().getCurrentViewHolderP();
                    if (currentViewHolderP5 != null && (feedVM = currentViewHolderP5.getFeedVM()) != null && (qLiveData = feedVM.d) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                }
            }
            Aweme awemeLIZIZ2 = LJIILIIL().LIZIZ();
            if (awemeLIZIZ2 != null) {
                awemeLIZIZ2.setCeOuterVV(LJIIL().LIZLLL);
                awemeLIZIZ2.setOutBlock(LJIIL().LJ);
                InterfaceC1701220uGL interfaceC1701220uGL = C1700270uEo.LIZ;
                if (interfaceC1701220uGL != null && interfaceC1701220uGL.LJ(awemeLIZIZ2)) {
                    awemeLIZIZ2.setOutBlock(true);
                    LJIIL().LJ = true;
                    C1701280uGR.LIZ(LJIILIIL().LIZLLL(), "ce_is_out_block", ProfileManager.VERSION);
                }
                LJIIZILJ().b = false;
                C1701150uGE c1701150uGELJIIZILJ = LJIIZILJ();
                C1701110uGA c1701110uGALJIILIIL5 = LJIILIIL();
                c1701110uGALJIILIIL5.getClass();
                InterfaceC1685090tqK interfaceC1685090tqKLIZLLL = c1701110uGALJIILIIL5.LJFF().LIZLLL(awemeLIZIZ2);
                InterfaceC1685090tqK interfaceC1685090tqK = c1701150uGELJIIZILJ.a;
                if (interfaceC1685090tqK != null) {
                    interfaceC1685090tqK.LJJII(c1701150uGELJIIZILJ);
                }
                if (interfaceC1685090tqKLIZLLL != null) {
                    c1701150uGELJIIZILJ.a = interfaceC1685090tqKLIZLLL;
                }
                InterfaceC1685090tqK interfaceC1685090tqK2 = c1701150uGELJIIZILJ.a;
                if (interfaceC1685090tqK2 != null) {
                    interfaceC1685090tqK2.LIZLLL(c1701150uGELJIIZILJ);
                }
                LJIIZILJ().b = true;
            }
            C1697370uA8 c1697370uA82 = LJIILLIIL().LIZ;
            if (c1697370uA82 != null && (mutableLiveData2 = c1697370uA82.c) != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
            InterfaceC1701340uGX interfaceC1701340uGX = C1701440uGh.LIZ;
            if (interfaceC1701340uGX == null || !interfaceC1701340uGX.LIZ()) {
                C1701290uGS c1701290uGSLJIJ = LJIJ();
                if (awemeLIZIZ != null && (aid = awemeLIZIZ.getAid()) != null) {
                    str = aid;
                }
                String eventType = LJIILIIL().LIZLLL();
                float f = LJIIL().LJFF;
                c1701290uGSLJIJ.getClass();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                InterfaceC1701300uGT interfaceC1701300uGT2 = c1701290uGSLJIJ.LIZ;
                if (interfaceC1701300uGT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    interfaceC1701300uGT2 = null;
                }
                interfaceC1701300uGT2.LIZ(str, f, eventType);
            }
            if (Intrinsics.areEqual(C1697890uAy.LIZJ(model), "new_iaa_watch_free_btn") && (strLJ = C1697890uAy.LJ(model)) != null) {
                LJIIL().LJIIJJI.add(strLJ);
                if (Intrinsics.areEqual(strLJ, LJIIL().LIZJ) && (c1695010u6K = LJIILJJIL().LIZ) != null && (seriesFlowVM = c1695010u6K.a) != null) {
                    seriesFlowVM.E = 1;
                }
            }
            if (((Boolean) PlayletAutoPlayReplaceNextPrepareExp.LIZ.getValue()).booleanValue()) {
                C1701110uGA c1701110uGALJIILIIL6 = LJIILIIL();
                c1701110uGALJIILIIL6.getClass();
                BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) c1701110uGALJIILIIL6.LJ();
                if (baseListFragmentPanel != null && (nextAweme = baseListFragmentPanel.getNextAweme(model)) != null) {
                    final ALambdaS558S0200000_33 aLambdaS558S0200000_33 = new ALambdaS558S0200000_33(this, nextAweme, 84);
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "RTSVideoPreloaderUtil$Companion_postDelayed_handler");
                    transmitHandler.postDelayed(new Runnable(aLambdaS558S0200000_33) { // from class: X.0396
                        public CallbackRunnable _d_p;
                        public Function0<Unit> a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function0 = this.a;
                            if (function0 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("task");
                                function0 = null;
                            }
                            function0.invoke();
                        }

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS558S0200000_33, "task");
                            this.a = aLambdaS558S0200000_33;
                        }
                    }, 1000L);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("goToNextEpisode replaceDetailItem failed: ");
            sb.append(strR8);
            C1701260uGP.LIZIZ("RTSPlayletAutoPlay", StringBuilderCache.release(sb));
            String strLIZLLL2 = LJIILIIL().LIZLLL();
            InterfaceC1701270uGQ interfaceC1701270uGQ2 = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ2 != null) {
                interfaceC1701270uGQ2.LJI(awemeLIZIZ, strLIZLLL2, "replace", strR8);
            }
        }
        C1701260uGP.LIZIZ("RTSPlayletAutoPlay", "goToNextEpisode end");
    }

    @Override // X.InterfaceC1701570uGu
    public final void LJI(String str, long j) {
        String strLIZ;
        C1701260uGP.LIZ("onDownloadProgress start");
        Aweme aweme = LJIIL().LJIIL;
        if (aweme == null) {
            return;
        }
        String bitRatedRatioUri = null;
        C1701460uGj c1701460uGj = new C1701460uGj(C13S7.LIZJ(null, aweme));
        SimVideoUrlModel simVideoUrlModel = c1701460uGj.LIZ;
        if (simVideoUrlModel != null && simVideoUrlModel.hasValidDash()) {
            InterfaceC1701310uGU interfaceC1701310uGU = C1701360uGZ.LIZ;
            if (interfaceC1701310uGU != null) {
                strLIZ = interfaceC1701310uGU.LIZ(str);
            } else {
                strLIZ = null;
            }
            SimVideoUrlModel simVideoUrlModel2 = c1701460uGj.LIZ;
            if (simVideoUrlModel2 != null) {
                bitRatedRatioUri = simVideoUrlModel2.getDashVideoId();
            }
            if (Intrinsics.areEqual(strLIZ, bitRatedRatioUri) && j > C1701320uGV.LIZ()) {
                if (!PlayletAutoPlayPrepareOpt.LIZ()) {
                    LJJIIZI(aweme);
                }
                LJIILL().LIZ(this);
                String strLIZLLL = LJIILIIL().LIZLLL();
                Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
                InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
                if (interfaceC1701270uGQ != null) {
                    interfaceC1701270uGQ.LIZLLL(j, awemeLIZIZ, strLIZLLL, false);
                    return;
                }
                return;
            }
            return;
        }
        SimVideoUrlModel simVideoUrlModel3 = c1701460uGj.LIZ;
        if (simVideoUrlModel3 != null) {
            bitRatedRatioUri = simVideoUrlModel3.getBitRatedRatioUri();
        }
        if (!Intrinsics.areEqual(str, bitRatedRatioUri) || j <= C1701320uGV.LIZ()) {
            return;
        }
        if (!PlayletAutoPlayPrepareOpt.LIZ()) {
            LJJIIZI(aweme);
        }
        LJIILL().LIZ(this);
        String strLIZLLL2 = LJIILIIL().LIZLLL();
        Aweme awemeLIZIZ2 = LJIILIIL().LIZIZ();
        InterfaceC1701270uGQ interfaceC1701270uGQ2 = C1701380uGb.LIZ;
        if (interfaceC1701270uGQ2 == null) {
            return;
        }
        interfaceC1701270uGQ2.LIZLLL(j, awemeLIZIZ2, strLIZLLL2, false);
    }

    public final void LJJIIJZLJL(Aweme model, boolean z) {
        boolean zLIZLLL;
        boolean z2;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1701180uGH interfaceC1701180uGH = C1701370uGa.LIZ;
        int iLIZJ = 0;
        if (interfaceC1701180uGH != null) {
            zLIZLLL = interfaceC1701180uGH.LIZLLL(model);
        } else {
            zLIZLLL = false;
        }
        if (zLIZLLL && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (PlayletAutoPlayPrepareOpt.LIZ()) {
            C1701460uGj c1701460uGj = new C1701460uGj(C13S7.LIZJ(null, model));
            LJIIL().LJIIL = model;
            if (((Boolean) RTSAutoPlayPreloadFixExp.LIZ.getValue()).booleanValue()) {
                ALambdaS103S0210000_33 aLambdaS103S0210000_33 = new ALambdaS103S0210000_33(z2, this, model, 0);
                InterfaceC1701310uGU interfaceC1701310uGU = C1701360uGZ.LIZ;
                if (interfaceC1701310uGU != null) {
                    interfaceC1701310uGU.LIZIZ(c1701460uGj.LIZ, aLambdaS103S0210000_33);
                }
            } else {
                if (z2) {
                    LJJIIZI(model);
                    C1701170uGG c1701170uGGLJIILL = LJIILL();
                    c1701170uGGLJIILL.getClass();
                    c1701170uGGLJIILL.a = this;
                    c1701170uGGLJIILL.b = true;
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
                    if (iVideoPreloadManagerLIZ != null) {
                        iVideoPreloadManagerLIZ.LJJIJLIJ(c1701170uGGLJIILL);
                    }
                }
                C1701260uGP.LIZ("tryPreLoadAndRender preload next");
                C1701190uGI.LIZ(c1701460uGj, 921600L);
            }
            String strLIZLLL = LJIILIIL().LIZLLL();
            Aweme awemeLIZIZ = LJIILIIL().LIZIZ();
            InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ != null) {
                interfaceC1701270uGQ.LIZ(awemeLIZIZ, strLIZLLL);
                return;
            }
            return;
        }
        InterfaceC1701310uGU interfaceC1701310uGU2 = C1701360uGZ.LIZ;
        if (interfaceC1701310uGU2 != null) {
            iLIZJ = interfaceC1701310uGU2.LIZJ(model);
        }
        if (iLIZJ > C1701320uGV.LIZ()) {
            if (z2) {
                C1701260uGP.LIZ("tryPreLoadAndRender tryPreRender");
                LJJIIZI(model);
                return;
            }
            return;
        }
        C1701460uGj c1701460uGj2 = new C1701460uGj(C13S7.LIZJ(null, model));
        LJIIL().LJIIL = model;
        if (((Boolean) RTSAutoPlayPreloadFixExp.LIZ.getValue()).booleanValue()) {
            ALambdaS103S0210000_33 aLambdaS103S0210000_332 = new ALambdaS103S0210000_33(z2, this, model, 1);
            InterfaceC1701310uGU interfaceC1701310uGU3 = C1701360uGZ.LIZ;
            if (interfaceC1701310uGU3 != null) {
                interfaceC1701310uGU3.LIZIZ(c1701460uGj2.LIZ, aLambdaS103S0210000_332);
            }
        } else {
            if (z2) {
                C1701170uGG c1701170uGGLJIILL2 = LJIILL();
                c1701170uGGLJIILL2.getClass();
                c1701170uGGLJIILL2.a = this;
                c1701170uGGLJIILL2.b = true;
                IVideoPreloadManager iVideoPreloadManagerLIZ2 = C13J7.LIZ();
                if (iVideoPreloadManagerLIZ2 != null) {
                    iVideoPreloadManagerLIZ2.LJJIJLIJ(c1701170uGGLJIILL2);
                }
            }
            if (((Boolean) PlayletPreloadSizeExp.LIZ.getValue()).booleanValue()) {
                C1701190uGI.LIZ(c1701460uGj2, 921600L);
            } else {
                C1701190uGI.LIZ(c1701460uGj2, null);
            }
        }
        String strLIZLLL2 = LJIILIIL().LIZLLL();
        Aweme awemeLIZIZ2 = LJIILIIL().LIZIZ();
        InterfaceC1701270uGQ interfaceC1701270uGQ2 = C1701380uGb.LIZ;
        if (interfaceC1701270uGQ2 == null) {
            return;
        }
        interfaceC1701270uGQ2.LIZ(awemeLIZIZ2, strLIZLLL2);
    }

    public RTSFeedPlayletAutoPlayViewModel(C1701110uGA context, C1697900uAz dataSource, C1701420uGf insertAdVM, C1701290uGS playerManager, C1399640mPv playProgressListener, C1701150uGE paymentBlockListener, C1701210uGK insertAdListener, C1701130uGC dataFetchListener, C1701170uGG downloadProgressListener, C1701240uGN afterReplaceAwemeListener, C1701060uG5 loginSuccessListener, C1700230uEk paySuccessListener, C1700250uEm refreshDataListener, C1701160uGF requestResultListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(insertAdVM, "insertAdVM");
        Intrinsics.checkNotNullParameter(playerManager, "playerManager");
        Intrinsics.checkNotNullParameter(playProgressListener, "playProgressListener");
        Intrinsics.checkNotNullParameter(paymentBlockListener, "paymentBlockListener");
        Intrinsics.checkNotNullParameter(insertAdListener, "insertAdListener");
        Intrinsics.checkNotNullParameter(dataFetchListener, "dataFetchListener");
        Intrinsics.checkNotNullParameter(downloadProgressListener, "downloadProgressListener");
        Intrinsics.checkNotNullParameter(afterReplaceAwemeListener, "afterReplaceAwemeListener");
        Intrinsics.checkNotNullParameter(loginSuccessListener, "loginSuccessListener");
        Intrinsics.checkNotNullParameter(paySuccessListener, "paySuccessListener");
        Intrinsics.checkNotNullParameter(refreshDataListener, "refreshDataListener");
        Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
        this.LIZ = new C1701120uGB();
        this.LIZIZ = context;
        this.LIZJ = dataSource;
        this.LJ = insertAdVM;
        this.LIZLLL = playerManager;
        this.LJFF = playProgressListener;
        this.LJI = paymentBlockListener;
        this.LJII = insertAdListener;
        this.LJIIIIZZ = dataFetchListener;
        this.LJIIIZ = downloadProgressListener;
        this.LJIIJ = afterReplaceAwemeListener;
        this.LJIIJJI = loginSuccessListener;
        this.LJIIL = paySuccessListener;
        this.LJIILIIL = refreshDataListener;
        this.LJIILJJIL = requestResultListener;
    }
}
