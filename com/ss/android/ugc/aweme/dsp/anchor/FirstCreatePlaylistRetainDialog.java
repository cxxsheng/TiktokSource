package com.ss.android.ugc.aweme.dsp.anchor;

import X.C0WFW;
import X.C1254720ieB;
import X.C2192941AlN;
import X.C2199701AwH;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS439S0200000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FirstCreatePlaylistRetainDialog extends AbstractDialog {
    public static final C2199701AwH Companion = new Object() { // from class: X.1AwH
    };
    public LottieComposition lottieComposition;
    public LottieAnimationView lottieView;

    @Override // com.bytedance.dux.dialog.base.AbstractDialog
    public int getLayout() {
        return R.layout.__res_0x7f0d23e1;
    }

    public final LottieComposition getLottieComposition() {
        return this.lottieComposition;
    }

    public final void setLottieComposition(LottieComposition lottieComposition) {
        this.lottieComposition = lottieComposition;
    }

    @Override // com.bytedance.dux.dialog.base.AbstractDialog, android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_FirstCreatePlaylistRetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS439S0200000_46(this, onDismissListener, 1));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id._5u_res_0x7f0a054d);
        this.lottieView = lottieAnimationView;
        LottieComposition lottieComposition = this.lottieComposition;
        if (lottieComposition != null) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            try {
                LottieAnimationView lottieAnimationView2 = this.lottieView;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(lottieComposition);
                }
                LottieAnimationView lottieAnimationView3 = this.lottieView;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.playAnimation();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.fir7", "oc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        View viewFindViewById = findViewById(R.id.c_b);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1910));
        }
        C2192941AlN c2192941AlNLJIIIZ = DspMusicSettings.LJIIJ().LJIIIZ();
        TextView textView = (TextView) findViewById(R.id.xok);
        if (textView != null) {
            textView.setText(c2192941AlNLJIIIZ.LIZJ());
        }
        TextView textView2 = (TextView) findViewById(R.id.yb6);
        if (textView2 != null) {
            textView2.setText(c2192941AlNLJIIIZ.LIZLLL());
        }
        AbstractDialog.setCloseIconEnabled$default(this, true, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstCreatePlaylistRetainDialog(Context context, LottieComposition lottieComposition) {
        super(context, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lottieComposition = lottieComposition;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_FirstCreatePlaylistRetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(AbstractDialog abstractDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_FirstCreatePlaylistRetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(abstractDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_FirstCreatePlaylistRetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(AbstractDialog abstractDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.fir7", "INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_anchor_FirstCreatePlaylistRetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }
}
