package com.bytedance.bdp.app.interactgame.biz.control.dialog;

import X.AbstractC13457058i;
import X.C0BL8;
import X.C0BL9;
import X.C0BLB;
import X.C290740BKz;
import X.ViewOnClickListenerC13456058h;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CertificateGuideDialog {
    public final Activity LIZ;
    public AbstractC13457058i LIZIZ;
    public Dialog LIZJ;

    public final Dialog LIZ(C0BL8 config) {
        AbstractC13457058i viewOnClickListenerC13456058h;
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C0BL9.LIZ[config.LIZLLL.ordinal()];
        if (i != 1) {
            if (i == 2) {
                viewOnClickListenerC13456058h = new C0BLB(this, config.LJ, config.LJFF, new ALambdaS479S0200000_6(config, this, 79), new ALambdaS479S0200000_6(config, this, 80));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            viewOnClickListenerC13456058h = new ViewOnClickListenerC13456058h(this, new ALambdaS479S0200000_6(this, config, 77), new ALambdaS479S0200000_6(config, this, 78));
        }
        this.LIZIZ = viewOnClickListenerC13456058h;
        Activity activity = this.LIZ;
        View viewLIZIZ = viewOnClickListenerC13456058h.LIZIZ();
        AbstractC13457058i abstractC13457058i = this.LIZIZ;
        if (abstractC13457058i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            abstractC13457058i = null;
        }
        int iLIZLLL = abstractC13457058i.LIZLLL();
        AbstractC13457058i abstractC13457058i2 = this.LIZIZ;
        if (abstractC13457058i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            abstractC13457058i2 = null;
        }
        int iLIZJ = abstractC13457058i2.LIZJ();
        AbstractC13457058i abstractC13457058i3 = this.LIZIZ;
        if (abstractC13457058i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogView");
            abstractC13457058i3 = null;
        }
        Dialog dialogLIZ = C290740BKz.LIZ(activity, viewLIZIZ, iLIZLLL, iLIZJ, abstractC13457058i3.LIZ(), 4);
        this.LIZJ = dialogLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLIZ);
        Dialog dialog = this.LIZJ;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            return null;
        }
        return dialog;
    }

    public CertificateGuideDialog(Activity activity, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }
}
