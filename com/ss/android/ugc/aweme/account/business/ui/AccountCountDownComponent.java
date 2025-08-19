package com.ss.android.ugc.aweme.account.business.ui;

import X.C0V6M;
import X.C0V6N;
import X.C1EHZ;
import X.C2277308pM;
import X.InterfaceC799830VJa;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$4$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountCountDownComponent implements InterfaceC799830VJa<C0V6N, C0V6M> {
    public final DuxTextView a;
    public final C1EHZ<C0V6N> b;
    public AccountCountDownComponent$init$4$1 c;

    public AccountCountDownComponent(DuxTextView countDownTextView) {
        Intrinsics.checkNotNullParameter(countDownTextView, "countDownTextView");
        this.a = countDownTextView;
        this.b = new C1EHZ<>(new C0V6N(0));
    }

    public final void LIZ(Fragment fragment, C0V6N uiState, Function1<? super C0V6M, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((C0V6N) obj).LIZ);
            }
        }).observe(fragment, new C2277308pM(new ALambdaS888S0100000_4(this, 117)));
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0V6N) obj).LIZLLL;
            }
        }).observe(fragment, new C2277308pM(new ALambdaS492S0200000_19(this, (AccountCountDownComponent) intentHandler, (Function1<? super C0V6M, Unit>) 60)));
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0V6N) obj).LIZIZ);
            }
        }).observe(fragment, new C2277308pM(new ALambdaS888S0100000_4(this, 118)));
        this.b.LIZLLL(new ALambdaS903S0100000_19(uiState, 320));
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0V6O
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                AccountCountDownComponent$init$4$1 accountCountDownComponent$init$4$1 = this.a.c;
                if (accountCountDownComponent$init$4$1 != null) {
                    accountCountDownComponent$init$4$1.cancel();
                }
                this.a.c = null;
            }
        });
    }
}
