package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC751190TRy;
import X.C749650TMa;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishFailBannerView extends AbstractC751190TRy {
    public final Function0<Unit> LJIILL;
    public AwemeDraft LJIILLIIL;

    public final void LIZ() {
        CreativeMonitorExperiment.LJII("publish_retry", new ALambdaS902S0100000_18(this, 204));
        C749650TMa.LIZ.getClass();
        C749650TMa.LJIIJ(null);
        this.LJIILL.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.PublishFailBannerView.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishFailBannerView(Activity activity, Function0<Unit> onDismiss) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.LJIILL = onDismiss;
        this.LJIIIIZZ.setImageResource(R.drawable.__res_0x7f0806ee);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, null);
        this.LJII.setImportantForAccessibility(2);
        this.LJIIL.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILIIL, new ACListenerS40S0100000_2(this, 3951));
        this.LJIILIIL.setVisibility(0);
        this.LJIILJJIL.setVisibility(8);
    }
}
