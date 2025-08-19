package com.ss.android.ugc.aweme.player.sdk.api;

import X.C0UJV;
import X.C20065113Wc;
import X.C783460UhZ;
import X.InterfaceC791210Uu4;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class PlayerCallback<T extends C20065113Wc> {
    public final CallbackType LIZ;
    public final CopyOnWriteArraySet<InterfaceC791210Uu4<T>> LIZIZ;

    public final void LIZIZ(InterfaceC791210Uu4<T> interfaceC791210Uu4) {
        if (interfaceC791210Uu4 != null) {
            this.LIZIZ.add(interfaceC791210Uu4);
        }
    }

    public PlayerCallback(CallbackType callbackType) {
        Intrinsics.checkNotNullParameter(callbackType, "callbackType");
        this.LIZ = callbackType;
        this.LIZIZ = new CopyOnWriteArraySet<>();
    }

    public void onEvent$playerkit_simapicommon_release(T t2) {
        if (t2 != null && (!TextUtils.isEmpty(t2.LIZ()))) {
            CallbackType callbackType = this.LIZ;
            final ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(this, (PlayerCallback<int>) t2, 84);
            TransmitHandler transmitHandler = C783460UhZ.LIZ;
            int i = C0UJV.LIZ[callbackType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C783460UhZ.LIZIZ.post(new Runnable(aLambdaS544S0200000_19) { // from class: X.0UVt
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ Function0 a;

                            {
                                Intrinsics.checkNotNullParameter(aLambdaS544S0200000_19, "function");
                                this.a = aLambdaS544S0200000_19;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.a.invoke();
                            }
                        });
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                aLambdaS544S0200000_19.invoke();
                return;
            }
            C783460UhZ.LIZ.post(new Runnable(aLambdaS544S0200000_19) { // from class: X.0UVt
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS544S0200000_19, "function");
                    this.a = aLambdaS544S0200000_19;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public void LIZ(String sourceId, T t2) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Iterator<InterfaceC791210Uu4<T>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().accept(t2);
        }
    }
}
