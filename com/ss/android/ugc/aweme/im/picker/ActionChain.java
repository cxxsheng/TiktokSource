package com.ss.android.ugc.aweme.im.picker;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ActionChain {
    public final Function3<Integer, ChainAction, Boolean, Unit> LIZ;
    public final Lazy LIZIZ;
    public final List<ChainAction> LIZJ;

    public final void LIZ(ChainAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ((ArrayList) this.LIZJ).add(action);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionChain(Function3<? super Integer, ? super ChainAction, ? super Boolean, Unit> actionChainFinished) {
        Intrinsics.checkNotNullParameter(actionChainFinished, "actionChainFinished");
        this.LIZ = actionChainFinished;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((ActionChain$uiHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.picker.ActionChain$uiHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ActionChain$uiHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZJ = new ArrayList();
    }

    public final void LIZIZ(String str) {
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("cid", str);
        LIZJ(0, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LIZLLL(int i, ChainAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.invoke(Integer.valueOf(i), action, Boolean.FALSE);
    }

    public final void LIZJ(final int i, final Map<String, String> params) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(params, "params");
        if (i >= ((ArrayList) this.LIZJ).size()) {
            this.LIZ.invoke(Integer.valueOf(i), null, Boolean.TRUE);
            return;
        }
        Long l = ((ChainAction) ((ArrayList) this.LIZJ).get(i)).LIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        ((Handler) this.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0xq1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ChainAction) ((ArrayList) this.a.LIZJ).get(i)).LIZ(i, params);
            }
        }, jLongValue);
    }
}
