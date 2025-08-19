package com.ss.android.ugc.aweme.commerce.sdk.hybrid;

import X.C07F3;
import X.C591570N2a;
import X.InterfaceC1030760cox;
import com.bytedance.android.ec.hybrid.service.IECAnnieService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAnnieService implements IECAnnieService {
    public static volatile ECAnnieService LIZ;

    public static ECAnnieService LIZIZ() {
        if (LIZ == null) {
            synchronized (ECAnnieService.class) {
                if (LIZ == null) {
                    LIZ = new ECAnnieService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IECAnnieService
    public final void LIZ(String urlPath, final C591570N2a listener) {
        Intrinsics.checkNotNullParameter(urlPath, "urlPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07F3.LIZLLL().LJII(urlPath, new InterfaceC1030760cox() { // from class: X.0N2g
            @Override // X.InterfaceC1030760cox
            public final void onScroll(int i) {
            }

            @Override // X.InterfaceC1030760cox
            public final void onDismiss(Map<String, Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                listener.onDismiss();
            }

            @Override // X.InterfaceC1030760cox
            public final void onShow(String dialogKey) {
                Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
                listener.onShow();
            }
        });
    }
}
