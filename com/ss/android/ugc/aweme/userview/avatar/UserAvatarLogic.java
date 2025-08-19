package com.ss.android.ugc.aweme.userview.avatar;

import X.AbstractC19374310kE;
import X.C1856900yJR;
import X.C19368510jI;
import X.C19373010k1;
import X.C19373210k3;
import X.C19373310k4;
import X.C19374410kF;
import X.InterfaceC1406270mac;
import X.InterfaceC19370910jg;
import X.InterfaceC19373110k2;
import X.InterfaceC19373510k6;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserAvatarLogic extends AbstractC19374310kE<C19373210k3, InterfaceC19373110k2, C19373010k1> implements InterfaceC19370910jg {
    public final Function1<C19374410kF<C19373210k3, InterfaceC19373110k2, C19373010k1>, Unit> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC19374610kH
    public final void onCreate() {
    }

    @Override // X.InterfaceC19370910jg
    public final Function1<C19374410kF<C19373210k3, InterfaceC19373110k2, C19373010k1>, Unit> LIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC19374310kE, X.InterfaceC19374610kH
    public final void onDestroy() {
        InterfaceC19373510k6 interfaceC19373510k6 = (InterfaceC19373510k6) this.LJII.getValue();
        if (interfaceC19373510k6 != null) {
            interfaceC19373510k6.LJFF();
        }
    }

    public final C1856900yJR LJIIIZ() {
        Object next;
        Iterator<T> it = getConfig().LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1856900yJR) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1856900yJR)) {
            return null;
        }
        return (C1856900yJR) next;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19373310k4 LJIIJ(X.InterfaceC19373110k2 r5) {
        /*
            r4 = this;
            kotlin.Lazy r0 = r4.LJII
            java.lang.Object r3 = r0.getValue()
            X.10k6 r3 = (X.InterfaceC19373510k6) r3
            if (r3 == 0) goto L35
            r2 = 0
            if (r5 == 0) goto L13
            java.lang.String r1 = r5.getSecUid()
            if (r1 != 0) goto L15
        L13:
            java.lang.String r1 = ""
        L15:
            X.0yJR r0 = r4.LJIIIZ()
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene r2 = X.C1856890yJQ.LIZ(r0)
        L1f:
            kotlin.Pair r0 = r3.LIZ(r1, r2)
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
        L2f:
            X.10k4 r0 = new X.10k4
            r0.<init>(r1)
            return r0
        L35:
            r1 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.userview.avatar.UserAvatarLogic.LJIIJ(X.10k2):X.10k4");
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZIZ(InterfaceC1406270mac interfaceC1406270mac) {
        InterfaceC19373110k2 interfaceC19373110k2 = (InterfaceC19373110k2) interfaceC1406270mac;
        C19373310k4 c19373310k4LJIIJ = LJIIJ(interfaceC19373110k2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: nickname=");
        sb.append(interfaceC19373110k2.getNickname());
        sb.append(", isActive=");
        sb.append(c19373310k4LJIIJ.LIZ);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("UserAvatarLogic", msg);
        InterfaceC19373510k6 interfaceC19373510k6 = (InterfaceC19373510k6) this.LJII.getValue();
        if (interfaceC19373510k6 != null) {
            LifecycleOwner lifecycleOwner = this.LIZ.LIZIZ;
            String secUid = interfaceC19373110k2.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            interfaceC19373510k6.LIZIZ(lifecycleOwner, secUid, (UserAvatarLogic$activeCallBack$2$1) this.LJI.getValue());
        }
        LJIIIIZZ(new ALambdaS511S0200000_38(interfaceC19373110k2, c19373310k4LJIIJ, 163));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserAvatarLogic(C19368510jI context, C19373010k1 initConfig, Function1<? super C19374410kF<C19373210k3, InterfaceC19373110k2, C19373010k1>, Unit> function1) {
        super(context, new C19373210k3(null, null), initConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LJFF = function1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 1026));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS561S0200000_36(context, this, 173));
    }
}
