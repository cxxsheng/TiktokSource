package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history;

import X.C1786910wUY;
import X.C1FS1;
import X.C2325121Ft5;
import X.InterfaceC2326161Ful;
import X.InterfaceC2326361Fv5;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMShoppingAIDatabase;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S2101000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class SaveHistoryMiddleware implements InterfaceC2326361Fv5 {
    public final C2325121Ft5 LIZ;
    public final TransmitHandler LIZIZ;
    public final LLMShoppingAIDatabase LIZJ;

    public SaveHistoryMiddleware(C2325121Ft5 sessionIdHolder, InterfaceC2326161Ful dbFactory) {
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(dbFactory, "dbFactory");
        this.LIZ = sessionIdHolder;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SaveHistoryMiddleware_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = dbFactory.LIZ();
    }

    @Override // X.InterfaceC2326361Fv5
    public final void LJFF(int i, String messageId, String data) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        C1FS1.LIZ(new ALambdaS11S2101000_50(this, messageId, i, data, 3));
    }

    public final void LIZIZ(final String str, final int i, final int i2, final int i3, final int i4, final Function2<? super List<C1786910wUY>, ? super Integer, Unit> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.SaveHistoryMiddleware$getSaveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final List<C1786910wUY> listLIZLLL;
                final List listLJIIJJI;
                String str2 = str;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    final int iLJIIIIZZ = this.LIZJ.LIZJ().LJIIIIZZ(i, str);
                    if (i4 == 1) {
                        listLJIIJJI = this.LIZJ.LIZJ().LIZJ(i, i2, i3, str);
                    } else {
                        listLJIIJJI = this.LIZJ.LIZJ().LJIIJJI(i, i2, i3, str);
                    }
                    TransmitHandler transmitHandler = this.LIZIZ;
                    final Function2<List<C1786910wUY>, Integer, Unit> function2 = call;
                    transmitHandler.post(new Runnable() { // from class: X.0IPT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function2.invoke(listLJIIJJI, Integer.valueOf(iLJIIIIZZ));
                        }
                    });
                } else {
                    final int iLJ = this.LIZJ.LIZJ().LJ(i);
                    if (i4 == 1) {
                        listLIZLLL = this.LIZJ.LIZJ().LJIILIIL(i, i2, i3);
                    } else {
                        listLIZLLL = this.LIZJ.LIZJ().LIZLLL(i, i2, i3);
                    }
                    TransmitHandler transmitHandler2 = this.LIZIZ;
                    final Function2<List<C1786910wUY>, Integer, Unit> function22 = call;
                    transmitHandler2.post(new Runnable() { // from class: X.0IPU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function22.invoke(listLIZLLL, Integer.valueOf(iLJ));
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }
}
