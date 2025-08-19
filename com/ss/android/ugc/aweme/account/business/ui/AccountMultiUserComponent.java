package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC798110VCk;
import X.C0VD6;
import X.C0VDF;
import X.C0VDR;
import X.C0XNL;
import X.C1EHZ;
import X.C2036607rd;
import X.C507320JoF;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountMultiUserComponent extends RecyclerView implements InterfaceC799830VJa<C0VD6, AbstractC798110VCk> {
    public C0VDF a;
    public C2036607rd b;
    public final C1EHZ<C0VD6> c;

    public final C0VDF getMultiUserAdapter() {
        return this.a;
    }

    public final C1EHZ<C0VD6> getUiStateDiffer() {
        return this.c;
    }

    public final void setMultiUserAdapter(C0VDF c0vdf) {
        this.a = c0vdf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountMultiUserComponent", "com_ss_android_ugc_aweme_account_business_ui_AccountMultiUserComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountMultiUserComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountMultiUserComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C1EHZ<>(new C0VD6(new C0VDR(0, 0, 0, 0, 0, 0), null, 14));
    }

    public final void LJIJJLI(Fragment fragment, C0VD6 uiState, Function1<? super AbstractC798110VCk, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        C2036607rd c2036607rd = (C2036607rd) new ViewModelProvider(fragment).get(C2036607rd.class);
        this.b = c2036607rd;
        C0VDR c0vdr = uiState.LIZ;
        if (c2036607rd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c2036607rd = null;
        }
        C0VDF c0vdf = new C0VDF(c0vdr, c2036607rd, intentHandler);
        this.a = c0vdf;
        setAdapter(c0vdf);
        this.c.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountMultiUserComponent$init$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VD6) obj).LIZIZ;
            }
        }).observe(fragment, new C507320JoF(new ALambdaS903S0100000_19(this, 330)));
        this.c.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountMultiUserComponent$init$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VD6) obj).LIZJ;
            }
        }).observe(fragment, new C507320JoF(new ALambdaS903S0100000_19(this, 331)));
        this.c.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountMultiUserComponent$init$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VD6) obj).LIZLLL;
            }
        }).observe(fragment, new C507320JoF(new ALambdaS903S0100000_19(this, 332)));
        this.c.LIZLLL(new ALambdaS903S0100000_19(uiState, 333));
    }
}
