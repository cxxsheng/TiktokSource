package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import O.O;
import X.C00CY;
import X.C09E0;
import X.C1002590c5W;
import X.C1004010c7o;
import X.C1004600c8l;
import X.C1004770c92;
import X.C1005970cAy;
import X.C1006140cBF;
import X.C1006600cBz;
import X.C1013470cN4;
import X.C2401111IsM;
import Y.AConsumerS110S0100000_23;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.groupon.struct.NearbyGeneralBubbleAction;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble.NearbyGuideApi;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponVersionFlagAB;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleShortChainManager {
    public static long LIZ;
    public static volatile boolean LIZIZ;
    public static Disposable LJ;
    public static Disposable LJFF;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(386));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(384));
    public static final int LJI = C00CY.LIZ;

    public static void LIZJ() {
        int i = LJI;
        if (i > 0) {
            LJ = Observable.interval(i, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(177), 39));
        }
    }

    public static void LIZLLL() {
        String strLJIIJJI;
        String name;
        String name2;
        String strLJIIL;
        LIZIZ = true;
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            strLJIIJJI = C1006140cBF.LIZJ();
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
        }
        NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
        if (cityBeanLJIIIZ == null || (name = cityBeanLJIIIZ.getName()) == null) {
            name = "";
        }
        boolean zLIZ = C1002590c5W.LIZIZ(NearbyPageType.TAB_NEARBY).LIZ();
        boolean zLIZ2 = MsgReachGrouponConfig.LIZ();
        NearbyGuideApi.RetrofitApi value = NearbyGuideApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        NearbyGuideApi.RetrofitApi retrofitApi = value;
        String strLIZIZ = C1004010c7o.LIZIZ();
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(nearbyPageType);
        if (cityBeanLJIIJ != null) {
            name2 = cityBeanLJIIJ.getName();
        } else {
            name2 = null;
        }
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(nearbyPageType))) {
            strLJIIL = C1006140cBF.LIZLLL(nearbyPageType);
        } else {
            strLJIIL = C1006140cBF.LJIIL(nearbyPageType);
        }
        boolean zZ7 = C2401111IsM.LIZIZ.z7();
        Integer numValueOf = Integer.valueOf(MsgReachGrouponVersionFlagAB.LIZ());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        LJFF = retrofitApi.fetchNearbyGuide(zIsLocationEnabled ? 1 : 0, strLJIIJJI, name, strLIZIZ, zLIZ ? 1 : 0, name2, strLJIIL, zZ7, zLIZ2, numValueOf).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(178), 39)).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(179), 39), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(180), 39));
        if (zLIZ2) {
            IMsgReachService.l1.LJIIJ(C1006600cBz.LIZJ, new C1013470cN4(CollectionsKt__CollectionsJVMKt.listOf(new C1005970cAy("homepage_groupon")), null, null, null, null, false, null, null, null, null, 1022));
        }
    }

    public static boolean LIZIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        if (MsgReachGrouponConfig.LIZ() && nearbyGeneralBubbleStruct.getPageType() == NearbyPageType.TAB_GROUP_BUY.getServerCode()) {
            Integer bubbleAction = nearbyGeneralBubbleStruct.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
            if (bubbleAction == null || bubbleAction.intValue() != value) {
                Integer bubbleAction2 = nearbyGeneralBubbleStruct.getBubbleAction();
                int value2 = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
                if (bubbleAction2 != null && bubbleAction2.intValue() == value2) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LJ(long j) {
        if (LIZIZ) {
            return;
        }
        Lazy lazy = LIZJ;
        Handler handler = (Handler) lazy.getValue();
        Lazy lazy2 = LIZLLL;
        QmiHandler.removeCallbacks2(handler, (Runnable) lazy2.getValue());
        long j2 = 1000;
        long jCurrentTimeMillis = j - (System.currentTimeMillis() / j2);
        if (jCurrentTimeMillis > 0) {
            ((Handler) lazy.getValue()).postDelayed((Runnable) lazy2.getValue(), jCurrentTimeMillis * j2);
        }
    }

    public static void LIZ(NearbyFenceResponse res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (StringUtilsKt.isNonNullOrEmpty(res.LJJZZIII())) {
            try {
                CrashlyticsWrapper.log(4, "GeneralBubbleShort", "doOnFenceResult receive data");
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(res.LJJZZIII(), NearbyGeneralBubbleStruct.class);
                if (nearbyGeneralBubbleStruct != null) {
                    nearbyGeneralBubbleStruct.setSource("tfe_guide");
                    nearbyGeneralBubbleStruct.setBlockStage(0);
                    C1004770c92.LJ(nearbyGeneralBubbleStruct);
                    if (!LIZIZ(nearbyGeneralBubbleStruct) && C1004600c8l.LIZIZ(nearbyGeneralBubbleStruct)) {
                        C1004600c8l.LJ(nearbyGeneralBubbleStruct, "GeneralBubbleShort", AFLambdaS381S0000000_23.get$arr$(181));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea136", "doofenres", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "GeneralBubbleShort", O.C("doOnFenceResult error. ", th.getMessage()));
            }
        }
        long jLJLI = res.LJLI();
        if (jLJLI > 0 && jLJLI > System.currentTimeMillis() / 1000) {
            LIZ = jLJLI;
            LJ(jLJLI);
        }
    }
}
