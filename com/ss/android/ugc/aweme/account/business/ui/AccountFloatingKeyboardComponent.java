package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797860VBl;
import X.C0VJV;
import X.C0VJW;
import X.C0VJZ;
import X.C19839812d7;
import X.C1EHZ;
import X.C507310JoE;
import X.C799930VJk;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent$keyboardChangeListener$1;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountFloatingKeyboardComponent extends C0VJZ<C0VJV, AbstractC797860VBl> {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final DIContainer a;
    public final C1EHZ<C0VJV> b;
    public float c;
    public int d;
    public int e;
    public Integer f;
    public final C0VJW g;
    public final AccountFloatingKeyboardComponent$keyboardChangeListener$1 h;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountFloatingKeyboardComponent.class, "rootComponent", "getRootComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountRootComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    public AccountFloatingKeyboardComponent(DIContainer dIContainer) {
        super(dIContainer);
        this.a = dIContainer;
        this.b = new C1EHZ<>(new C0VJV(0));
        this.g = new C0VJW(this);
        this.h = new AccountFloatingKeyboardComponent$keyboardChangeListener$1(this);
    }

    public final void LIZIZ(int i2) {
        Integer num = this.f;
        if (num == null) {
            this.f = Integer.valueOf(i2);
        } else {
            if (num.intValue() == i2) {
                return;
            }
            this.f = Integer.valueOf(i2);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VJY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountFloatingKeyboardComponent$keyboardChangeListener$1 accountFloatingKeyboardComponent$keyboardChangeListener$1 = this.a.h;
                    accountFloatingKeyboardComponent$keyboardChangeListener$1.LIZIZ = true;
                    accountFloatingKeyboardComponent$keyboardChangeListener$1.LIZ(accountFloatingKeyboardComponent$keyboardChangeListener$1.LIZ);
                }
            });
        }
    }

    public final boolean LIZJ(float f) {
        View view;
        C0VJV c0vjv;
        View view2;
        float height;
        int iIntValue;
        Integer num;
        View view3;
        C0VJV c0vjv2 = (C0VJV) this.b.LIZ();
        if (c0vjv2 != null && (view = c0vjv2.LJ) != null && (c0vjv = (C0VJV) this.b.LIZ()) != null && (view2 = c0vjv.LIZLLL) != null) {
            C0VJV c0vjv3 = (C0VJV) this.b.LIZ();
            if (c0vjv3 != null && (view3 = c0vjv3.LIZ) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view3, iArr);
                height = iArr[1] + view3.getHeight();
            } else {
                height = 0.0f;
            }
            float height2 = (height - view.getHeight()) - Math.abs(f);
            C799930VJk.LIZ.getClass();
            int iIntValue2 = ((Number) C799930VJk.LJ(view2).getSecond()).intValue() + view2.getHeight();
            C0VJV c0vjv4 = (C0VJV) this.b.LIZ();
            if (c0vjv4 != null && (num = c0vjv4.LJII) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (height2 < iIntValue2 + iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final void LIZ(final Fragment fragment, C0VJV uiState, Function1<? super AbstractC797860VBl, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.b.LIZLLL(new ALambdaS903S0100000_19(uiState, 326));
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C19839812d7.LIZJ(activity.getWindow(), this.h, fragment.getView());
        }
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent$init$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VJV) obj).LIZJ;
            }
        }).observe(fragment, new C507310JoE(new ALambdaS903S0100000_19(this, 327)));
        this.b.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent$init$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VJV) obj).LJI;
            }
        }).observe(fragment, new C507310JoE(new ALambdaS903S0100000_19(intentHandler, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 328)));
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0VJX
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                fragment.getLifecycle().removeObserver(this);
                C19839812d7.LIZLLL(fragment.getView(), this.h);
            }
        });
    }
}
