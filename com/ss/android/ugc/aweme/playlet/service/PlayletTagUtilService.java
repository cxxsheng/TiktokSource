package com.ss.android.ugc.aweme.playlet.service;

import X.C1692760u2h;
import X.C1698990uCk;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.MixChargeStruct;

/* loaded from: classes14.dex */
public final class PlayletTagUtilService implements IPlayletTagUtilService {
    public static volatile PlayletTagUtilService LIZ;

    public static PlayletTagUtilService LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayletTagUtilService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletTagUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTagUtilService
    public final void LIZ(DuxTextView duxTextView, MixChargeStruct mixChargeStruct, ChargeStrategyStruct chargeStrategyStruct, String str, boolean z) {
        Boolean boolValueOf;
        if (duxTextView == null) {
            return;
        }
        C1698990uCk.LIZIZ().LJ(duxTextView, mixChargeStruct, str, true);
        if (duxTextView.getVisibility() != 0 && (boolValueOf = Boolean.valueOf(z)) != null) {
            boolValueOf.booleanValue();
            if (boolValueOf.booleanValue()) {
                duxTextView.setBackground(ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f084bf5));
                duxTextView.setText("独播");
                synchronized (C1692760u2h.LIZ()) {
                }
                duxTextView.setTypeface(null);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.white));
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                return;
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }
}
