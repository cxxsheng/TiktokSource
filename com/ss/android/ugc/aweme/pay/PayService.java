package com.ss.android.ugc.aweme.pay;

import X.C19858012g3;
import X.C19858312g6;
import X.C19858512g8;
import X.InterfaceC19858112g4;
import X.InterfaceC19858412g7;
import X.InterfaceC19859512gI;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.pay.service.IPayService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PayService implements IPayService {
    public static volatile PayService LIZ;

    public static PayService LIZJ() {
        if (LIZ == null) {
            synchronized (PayService.class) {
                if (LIZ == null) {
                    LIZ = new PayService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final void LIZ(String wxAppId) {
        Intrinsics.checkNotNullParameter(wxAppId, "wxAppId");
        if (C19858312g6.LIZIZ == null) {
            C19858312g6 c19858312g6 = new C19858312g6(wxAppId);
            if (C19858312g6.LIZIZ == null) {
                C19858312g6.LIZIZ = c19858312g6;
                return;
            }
            throw new IllegalStateException("WalletSDKContext has already exists");
        }
    }

    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final InterfaceC19859512gI LIZIZ(WeakReference<Context> weakReference, InterfaceC19858112g4 interfaceC19858112g4) {
        return new C19858012g3(weakReference, interfaceC19858112g4);
    }

    @Override // com.ss.android.ugc.aweme.pay.service.IPayService
    public final void onWxIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        InterfaceC19858412g7 interfaceC19858412g7 = C19858512g8.LIZ;
        if (interfaceC19858412g7 != null) {
            interfaceC19858412g7.LIZ(context, intent);
        }
    }
}
