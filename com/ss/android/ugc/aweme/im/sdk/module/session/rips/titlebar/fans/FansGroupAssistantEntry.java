package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FansGroupAssistantEntry extends BasicTitleBarUI<FansGroupAssistantLogic, C1708080uRP> {
    public AppCompatImageView mFansGroupAssistantEntry;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1858;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupAssistantEntry(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        AppCompatImageView appCompatImageView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.my__res_0x7f0a5726);
        this.mFansGroupAssistantEntry = appCompatImageView2;
        if (appCompatImageView2 != null) {
            ViewExtensionKt.LIZJ(appCompatImageView2, new ALambdaS920S0100000_36(this, 321));
        }
        if (IMMessageTabBigFontOpt.LIZ() && (appCompatImageView = this.mFansGroupAssistantEntry) != null) {
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ZoomUtils.LIZ(32.0f, 32.0f, appCompatImageView);
        }
    }
}
