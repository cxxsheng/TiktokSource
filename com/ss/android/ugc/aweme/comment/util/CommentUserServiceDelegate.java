package com.ss.android.ugc.aweme.comment.util;

import X.C08CP;
import X.C08CQ;
import X.C1044970dBs;
import X.C1050930dLU;
import X.C556160Lkp;
import X.InterfaceC1050950dLW;
import Y.AObjectS162S0100000_24;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.util.CommentUserServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentUserServiceDelegate {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC1050950dLW LIZ;
    public final Lazy LIZIZ;

    public CommentUserServiceDelegate(LifecycleOwner lifecycleOwner, CommentUserCallbackType[] registers, InterfaceC1050950dLW interfaceC1050950dLW) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(registers, "registers");
        this.LIZ = interfaceC1050950dLW;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 397));
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 105));
        for (CommentUserCallbackType commentUserCallbackType : registers) {
            switch (C1044970dBs.LIZ[commentUserCallbackType.ordinal()]) {
                case 1:
                case 2:
                    AccountProxyService.userService().addUserChangeListener((C1050930dLU) this.LIZIZ.getValue());
                    break;
                case 3:
                    C556160Lkp.LIZ.LJJJ(c08cqLIZ, new AObjectS162S0100000_24(this, 50));
                    break;
                case 4:
                    C556160Lkp.LIZ.LJIIZILJ(c08cqLIZ, new AObjectS162S0100000_24(this, 51));
                    break;
                case 5:
                    C556160Lkp.LIZ.LJIJI(c08cqLIZ, new AObjectS162S0100000_24(this, 52));
                    break;
                case 6:
                    C556160Lkp.LIZ.LJJIIJ(c08cqLIZ, new AObjectS162S0100000_24(this, 53));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dLV
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    CommentUserServiceDelegate commentUserServiceDelegate = this.a;
                    commentUserServiceDelegate.getClass();
                    AccountProxyService.userService().removeUserChangeListener((C1050930dLU) commentUserServiceDelegate.LIZIZ.getValue());
                }
            });
        }
    }
}
