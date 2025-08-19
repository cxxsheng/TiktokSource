package com.ss.android.ugc.aweme.userview.remarkeditview;

import X.AbstractC19374210kD;
import X.C19368510jI;
import X.C19372010jr;
import X.C19372310ju;
import X.C19374410kF;
import X.C556800Llr;
import X.InterfaceC19371910jq;
import X.InterfaceC19372210jt;
import X.InterfaceC19372610jx;
import android.animation.Animator;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class UserRemarkEditUI extends AbstractC19374210kD<InterfaceC19372610jx, C19372010jr, InterfaceC19372210jt, C19372310ju, InterfaceC19371910jq> {
    public final Lazy d;
    public Animator e;
    public Boolean f;

    @Override // X.AbstractC19374210kD, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC19374210kD
    public final void onCreate() {
        super.onCreate();
        View viewAsView = this.b.asView();
        viewAsView.requestFocus();
        DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(viewAsView, "修改备注");
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.remarkeditview.UserRemarkEditUI$observeStateChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19372310ju) obj).LIZ;
            }
        }, new ALambdaS922S0100000_38(this, 983));
        Function1<C19374410kF<C19372310ju, InterfaceC19372210jt, C19372010jr>, Unit> function1LIZ = this.c.LIZ();
        if (function1LIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, this.b.asView(), new ALambdaS511S0200000_38((Function1) function1LIZ, (Function1<? super C19374410kF<C19372310ju, InterfaceC19372210jt, C19372010jr>, Unit>) this, (UserRemarkEditUI) 174));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRemarkEditUI(C19368510jI context, InterfaceC19372610jx view, InterfaceC19371910jq logic) {
        super(context, view, logic);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 1032));
    }
}
