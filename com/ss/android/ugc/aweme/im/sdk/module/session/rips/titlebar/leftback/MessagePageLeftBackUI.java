package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.leftback;

import X.C1435805cv;
import X.C1708080uRP;
import X.C1740710vI2;
import X.C1863310yTm;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MessagePageLeftBackUI extends BasicTitleBarUI<MessagePageLeftBackLogic, C1708080uRP> {
    public AutoRTLImageView mIvBack;
    public final EnterMessageListActivityParams params;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        String enterFrom;
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getRipsContext().LJI().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        if (enterMessageListActivityParams != null) {
            enterFrom = enterMessageListActivityParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (C1863310yTm.LJFF(enterFrom)) {
            return R.layout.__res_0x7f0d184f;
        }
        return R.layout.__res_0x7f0d184e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePageLeftBackUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.params = (EnterMessageListActivityParams) getInjectionAware().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        AutoRTLImageView autoRTLImageView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mIvBack = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.iv_back);
        if (IMMessageTabBigFontOpt.LIZ() && (autoRTLImageView = this.mIvBack) != null) {
            autoRTLImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ZoomUtils.LIZ(32.0f, 32.0f, autoRTLImageView);
        }
        AutoRTLImageView autoRTLImageView2 = this.mIvBack;
        if (autoRTLImageView2 != null) {
            ViewExtensionKt.LIZJ(autoRTLImageView2, new ALambdaS920S0100000_36(this, 326));
        }
        C1435805cv.LIZJ(this.mIvBack, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b9e));
    }
}
