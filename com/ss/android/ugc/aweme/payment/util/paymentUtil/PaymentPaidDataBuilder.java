package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695330u6q;
import X.C1695380u6v;
import X.InterfaceC1695490u76;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.ugc.aweme.ContentChargeStruct;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentPaidDataBuilder implements InterfaceC1695490u76 {
    public static final PaymentPaidDataBuilder LIZ = new PaymentPaidDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        if (!types.contains(PaymentType.PLAYLET_IAP) && !types.contains(PaymentType.LVIDEO_IAP)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1695490u76
    public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
        ContentChargeStruct contentChargeStruct;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        boolean z2 = true;
        if (C1693080u3D.LIZLLL(aweme)) {
            C1695380u6v c1695380u6v = new C1695380u6v();
            if (C1693090u3E.LJIIJ(aweme)) {
                z = true;
            } else {
                z = false;
            }
            c1695380u6v.LIZ = z;
            paymentData.LJII = c1695380u6v;
        }
        if (!C1693080u3D.LJFF(aweme) && (contentChargeStruct = aweme.chargeInfo) != null) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.LIZJ = new ALambdaS864S0100000_33(contentChargeStruct, 852);
            previewConfig.LIZLLL = new ALambdaS864S0100000_33(contentChargeStruct, 853);
            com.ss.ugc.aweme.PreviewConfig previewConfig2 = contentChargeStruct.previewConfig;
            if (previewConfig2 == null || !previewConfig2.isPreview) {
                z2 = false;
            }
            previewConfig.LIZ = z2;
            previewConfig.LIZIZ = 0;
            paymentData.LJFF = previewConfig;
        }
        return paymentData;
    }
}
