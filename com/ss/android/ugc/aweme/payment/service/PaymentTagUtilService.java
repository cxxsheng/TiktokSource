package com.ss.android.ugc.aweme.payment.service;

import X.C1692740u2f;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentTagUtilService implements IPaymentTagUtilService {
    public static volatile PaymentTagUtilService LIZ;

    public static PaymentTagUtilService LJI() {
        if (LIZ == null) {
            synchronized (PaymentTagUtilService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentTagUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZ(DuxTextView duxTextView) {
        return C1692740u2f.LJFF(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZJ(DuxTextView duxTextView) {
        return C1692740u2f.LJI(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final int LJ(Aweme aweme) {
        return C1692740u2f.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZIZ(DuxTextView duxTextView, EntertainmentItemLabel labelInfo, boolean z) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return C1692740u2f.LJ(duxTextView, labelInfo, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LIZLLL(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
        return C1692740u2f.LIZLLL(duxTextView, aweme, z, function1);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentTagUtilService
    public final TextView LJFF(DuxTextView duxTextView, Aweme aweme, boolean z, Function1 function1) {
        EntertainmentItemLabel entertainmentItemLabel;
        EntertainmentUIConfig entertainmentUIConfig;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null) {
            entertainmentItemLabel = entertainmentUIConfig.universalCoverLabel;
        } else {
            entertainmentItemLabel = null;
        }
        return C1692740u2f.LIZ(duxTextView, entertainmentItemLabel);
    }
}
