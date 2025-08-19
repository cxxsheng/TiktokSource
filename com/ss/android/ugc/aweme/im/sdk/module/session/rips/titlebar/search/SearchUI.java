package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search;

import X.C1435805cv;
import X.C1708080uRP;
import X.C1740710vI2;
import X.C196400iV;
import X.InterfaceC1728110uxi;
import X.RunnableC1008710cFO;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class SearchUI extends BasicTitleBarUI<SearchLogic, C1708080uRP> {
    public AppCompatImageView mIvSearch;
    public final int marginHorizontal;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d185c;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AppCompatImageView getMIvSearch() {
        return this.mIvSearch;
    }

    public final int getMarginHorizontal() {
        return this.marginHorizontal;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public final void setMIvSearch(AppCompatImageView appCompatImageView) {
        this.mIvSearch = appCompatImageView;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ka__res_0x7f0a4648);
        if (appCompatImageView != null) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                ZoomUtils.LIZ(32.0f, 32.0f, appCompatImageView);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            List<Integer> list = ZoomUtils.LIZ;
            if (!C196400iV.LIZ) {
                zLIZ = false;
            } else {
                zLIZ = PlatformAbility.LIZIZ.getFont().LJI().LIZ();
            }
            if (zLIZ) {
                float f = 44;
                myView.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                TimonTransmit.android_view_View_post(myView, new RunnableC1008710cFO(appCompatImageView, myView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
            }
            callScope.getCallResult();
            int i = this.marginHorizontal;
            if (i > 0) {
                ViewExtensionFunctionsKt.setMarginCompat(appCompatImageView, i, -1, i, -1);
            }
        } else {
            appCompatImageView = null;
        }
        this.mIvSearch = appCompatImageView;
        if (appCompatImageView != null) {
            ViewExtensionKt.LIZJ(appCompatImageView, new ALambdaS920S0100000_36(this, 327));
        }
        C1435805cv.LIZJ(this.mIvSearch, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ba0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchUI(InterfaceC1728110uxi ripsContext, int i) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.marginHorizontal = i;
    }
}
