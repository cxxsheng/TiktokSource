package com.ss.android.ugc.aweme.main.guidemanager;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C549160LYx;
import X.C856600XcF;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TopRightLuckyBagGuideTask extends AbstractC1022380cbR {
    public final WeakReference<Fragment> a;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public TopRightLuckyBagGuideTask(WeakReference<Fragment> fragmentReference) {
        Intrinsics.checkNotNullParameter(fragmentReference, "fragmentReference");
        this.a = fragmentReference;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("TopRightLuckyBagGuideTask", "canShowByAppEnvironment is called.");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("TopRightLuckyBagGuideTask", "runAsyncTask is called.");
        C549160LYx.LIZ(this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync is called, shouldShow = ");
        sb.append(zBooleanValue);
        ALog.i("TopRightLuckyBagGuideTask", StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        ALog.i("TopRightLuckyBagGuideTask", "showPopView is called.");
        if (this.a.get() == null) {
            ALog.i("TopRightLuckyBagGuideTask", "curFragment is null.");
            wrapper.LIZIZ();
            return;
        }
        HomePageDLiteTabServiceDummy.LIZ().showPopViewCallBack(new ALambdaS856S0100000_25(wrapper, 232), new ALambdaS856S0100000_25(wrapper, 233));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            wrapper.LIZIZ();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
