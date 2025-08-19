package com.ss.android.ugc.aweme.main;

import X.C998903oe;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachComponentCreateOptAB;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class MPFGroupPreloadManager extends C998903oe<BaseComponentGroup<? extends ViewModel>> {
    public static final MPFGroupPreloadManager LIZJ;

    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, kotlin.Unit] */
    static {
        MPFGroupPreloadManager mPFGroupPreloadManager = new MPFGroupPreloadManager();
        LIZJ = mPFGroupPreloadManager;
        mPFGroupPreloadManager.LIZJ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(679));
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(680));
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(681));
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(682));
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(683));
        if (((Boolean) MsgReachComponentCreateOptAB.LIZ.getValue()).booleanValue()) {
            mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(684));
        }
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(685));
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(686));
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        DefaultHomePageFlavorService.LJIJJ().LJ();
        mPFGroupPreloadManager.LIZ(AFLambdaS297S0000000_1.get$arr$(678));
    }
}
