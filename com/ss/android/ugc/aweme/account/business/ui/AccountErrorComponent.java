package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VJZ;
import X.C1EHZ;
import X.C507300JoD;
import X.C797630VAo;
import X.C797670VAs;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class AccountErrorComponent extends C0VJZ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final DIContainer a;
    public final C797670VAs b;
    public final C1EHZ<C797630VAo> c;

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    public final DuxTextView LIZ() {
        return (DuxTextView) this.b.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountErrorComponent.class, "errorTextView", "getErrorTextView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public AccountErrorComponent(DIContainer dIContainer) {
        super(dIContainer);
        this.a = dIContainer;
        this.b = new C797670VAs(this);
        this.c = new C1EHZ<>(new C797630VAo(0));
    }

    public final void LIZIZ(Fragment fragment, C797630VAo uiState, Function1<?, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.c.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountErrorComponent$init$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C797630VAo) obj).LIZ;
            }
        }).observe(fragment, new C507300JoD(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountErrorComponent$init$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String str2 = str;
                DuxTextView duxTextViewLIZ = this.this$0.LIZ();
                if (duxTextViewLIZ != null) {
                    duxTextViewLIZ.setText(str2);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    DuxTextView duxTextViewLIZ2 = this.this$0.LIZ();
                    if (duxTextViewLIZ2 != null) {
                        duxTextViewLIZ2.setAccessibilityPaneTitle(str2);
                    }
                } else {
                    DuxTextView duxTextViewLIZ3 = this.this$0.LIZ();
                    if (duxTextViewLIZ3 != null) {
                        duxTextViewLIZ3.announceForAccessibility(str2);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        this.c.LIZJ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountErrorComponent$init$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C797630VAo) obj).LIZIZ);
            }
        }).observe(fragment, new C507300JoD(new ALambdaS903S0100000_19(this, 325)));
    }
}
