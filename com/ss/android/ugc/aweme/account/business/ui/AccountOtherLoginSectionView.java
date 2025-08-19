package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797110V8o;
import X.C0XNL;
import X.C1EHZ;
import X.C507340JoH;
import X.C803420VWv;
import X.C803430VWw;
import X.InterfaceC799830VJa;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.experiment.AccountLoginOtherViewOptExperiment;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountOtherLoginSectionView extends ConstraintLayout implements InterfaceC799830VJa<C803430VWw, AbstractC797110V8o> {
    public final boolean a;
    public final Lazy b;
    public final Lazy c;
    public final C1EHZ<C803430VWw> d;
    public AccountOtherLoginSectionItemView e;
    public AccountOtherLoginSectionItemView f;
    public View g;
    public AccountOtherLoginSectionItemView h;
    public AccountOtherLoginSectionItemView i;
    public AccountOtherLoginSectionItemView j;
    public View k;

    public final C1EHZ<C803430VWw> getUiDiffer() {
        return this.d;
    }

    private final View getOtherWayLoginItem() {
        return (View) this.b.getValue();
    }

    private final View getRetrieveAccountItem() {
        return (View) this.c.getValue();
    }

    private final AccountOtherLoginSectionItemStyle getTextStyle() {
        C803430VWw c803430VWw;
        if (!AccountLoginOtherViewOptExperiment.LIZ() || ((c803430VWw = (C803430VWw) this.d.LIZ()) != null && c803430VWw.LIZJ == 1)) {
            return AccountOtherLoginSectionItemStyle.VERTICAL_STYLE;
        }
        return AccountOtherLoginSectionItemStyle.HORIZONTAL_STYLE;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionView", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountOtherLoginSectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountOtherLoginSectionView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 363));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 364));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040edf});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.a = z;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (z) {
            if (AccountLoginOtherViewOptExperiment.LIZ()) {
                i2 = R.layout.__res_0x7f0d03ce;
            } else {
                i2 = R.layout.__res_0x7f0d03cd;
            }
        } else if (AccountLoginOtherViewOptExperiment.LIZ()) {
            i2 = R.layout.__res_0x7f0d03cc;
        } else {
            i2 = R.layout.__res_0x7f0d03cb;
        }
        layoutInflaterFrom.inflate(i2, this);
        typedArrayObtainStyledAttributes.recycle();
        this.d = new C1EHZ<>(new C803430VWw(false, 0, false, false, false, false, false, false, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(Fragment fragment, C803430VWw uiState, Function1<? super AbstractC797110V8o, Unit> intentHandler) {
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView;
        boolean z;
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.d.LIZLLL(new ALambdaS903S0100000_19(uiState, 335));
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView3 = (AccountOtherLoginSectionItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7i);
        int i = 63;
        boolean z2 = false;
        View view = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (accountOtherLoginSectionItemView3 != null) {
            accountOtherLoginSectionItemView3.LIZ(fragment, new C803420VWv(objArr2 == true ? 1 : 0, z2, i), AFLambdaS377S0000000_19.get$arr$(233));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(accountOtherLoginSectionItemView3, new ACListenerS32S0200000_19(this, intentHandler, 11));
        } else {
            accountOtherLoginSectionItemView3 = null;
        }
        this.e = accountOtherLoginSectionItemView3;
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView4 = (AccountOtherLoginSectionItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.km1);
        int i2 = 62;
        if (accountOtherLoginSectionItemView4 != null) {
            accountOtherLoginSectionItemView4.LIZ(fragment, new C803420VWv(getTextStyle(), z2, i2), AFLambdaS377S0000000_19.get$arr$(234));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(accountOtherLoginSectionItemView4, new ACListenerS32S0200000_19(this, intentHandler, 12));
        } else {
            accountOtherLoginSectionItemView4 = null;
        }
        this.f = accountOtherLoginSectionItemView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ssa);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof AccountOtherLoginSectionItemView) && (accountOtherLoginSectionItemView2 = (AccountOtherLoginSectionItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                accountOtherLoginSectionItemView2.LIZ(fragment, new C803420VWv(getTextStyle(), z2, i2), AFLambdaS377S0000000_19.get$arr$(235));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS32S0200000_19(this, intentHandler, 13));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView5 = (AccountOtherLoginSectionItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hlb);
        if (accountOtherLoginSectionItemView5 != null) {
            accountOtherLoginSectionItemView5.LIZ(fragment, new C803420VWv(objArr == true ? 1 : 0, z2, i), AFLambdaS377S0000000_19.get$arr$(236));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(accountOtherLoginSectionItemView5, new ACListenerS32S0200000_19(this, intentHandler, 14));
        } else {
            accountOtherLoginSectionItemView5 = null;
        }
        this.h = accountOtherLoginSectionItemView5;
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView6 = (AccountOtherLoginSectionItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wu__res_0x7f0a9575);
        int i3 = 60;
        boolean z3 = true;
        if (accountOtherLoginSectionItemView6 != null) {
            AccountOtherLoginSectionItemStyle textStyle = getTextStyle();
            if (getTextStyle() == AccountOtherLoginSectionItemStyle.HORIZONTAL_STYLE) {
                z = true;
            } else {
                z = false;
            }
            accountOtherLoginSectionItemView6.LIZ(fragment, new C803420VWv(textStyle, z, i3), AFLambdaS377S0000000_19.get$arr$(237));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(accountOtherLoginSectionItemView6, new ACListenerS32S0200000_19(this, intentHandler, 15));
        } else {
            accountOtherLoginSectionItemView6 = null;
        }
        this.i = accountOtherLoginSectionItemView6;
        AccountOtherLoginSectionItemView accountOtherLoginSectionItemView7 = (AccountOtherLoginSectionItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_m_res_0x7f0a7f0f);
        if (accountOtherLoginSectionItemView7 != null) {
            AccountOtherLoginSectionItemStyle textStyle2 = getTextStyle();
            if (getTextStyle() != AccountOtherLoginSectionItemStyle.HORIZONTAL_STYLE) {
                z3 = false;
            }
            accountOtherLoginSectionItemView7.LIZ(fragment, new C803420VWv(textStyle2, z3, i3), AFLambdaS377S0000000_19.get$arr$(238));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(accountOtherLoginSectionItemView7, new ACListenerS32S0200000_19(this, intentHandler, 16));
        } else {
            accountOtherLoginSectionItemView7 = null;
        }
        this.j = accountOtherLoginSectionItemView7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v6g);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof AccountOtherLoginSectionItemView) && (accountOtherLoginSectionItemView = (AccountOtherLoginSectionItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                accountOtherLoginSectionItemView.LIZ(fragment, new C803420VWv(getTextStyle(), z2, i2), AFLambdaS377S0000000_19.get$arr$(239));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS32S0200000_19(this, intentHandler, 17));
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        this.k = view;
        if (!this.a) {
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C803430VWw) obj).LIZJ);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 339)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LIZLLL);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 340)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LJI);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 341)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LJ);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 342)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LIZIZ);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 336)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LJII);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 337)));
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$initNonTextStyle$13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LJIIIIZZ);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS903S0100000_19(this, 338)));
        }
        View view2 = this.g;
        if (view2 != null) {
            this.d.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView$init$9$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C803430VWw) obj).LJFF);
                }
            }).observe(fragment, new C507340JoH(new ALambdaS492S0200000_19(this, view2, 63)));
        }
    }
}
