package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C04GT;
import X.C0Z12;
import X.C0Z2I;
import X.C0ZHL;
import X.C897060Z0z;
import X.InterfaceC891850Ys0;
import X.InterfaceC894620YwT;
import Y.ACListenerS58S0100000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.ui.AiSearchOriginalLoadingDialog;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAiOriginalStatusViewModule extends BaseModule implements InterfaceC894620YwT {
    public static final /* synthetic */ int n = 0;
    public final C897060Z0z d;
    public AiSearchOriginalLoadingDialog e;
    public C04GT f;
    public FrameLayout g;
    public boolean h;
    public boolean i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 830));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 831));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 832));

    /* renamed from: m, reason: collision with root package name */
    public final C0Z2I f12017m = new C0Z2I(new ALambdaS958S0100000_21(this, 43));

    @Override // X.InterfaceC894620YwT
    public final void setInterceptTouchEvent(boolean z) {
    }

    @Override // X.InterfaceC894620YwT
    public final View getStatusView() {
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC894620YwT
    public final void reset() {
        C04GT c04gt;
        if (this.h) {
            AiSearchOriginalLoadingDialog aiSearchOriginalLoadingDialog = this.e;
            if (aiSearchOriginalLoadingDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                aiSearchOriginalLoadingDialog = null;
            }
            aiSearchOriginalLoadingDialog.dismiss();
            this.h = false;
        }
        if (this.i && (c04gt = this.f) != null) {
            c04gt.setVisibility(8);
        }
    }

    @Override // X.InterfaceC894620YwT
    public final void showLoading() {
        C04GT c04gt = this.f;
        if (c04gt != null && this.i) {
            c04gt.setVisibility(8);
        }
        if (!this.h) {
            AiSearchOriginalLoadingDialog aiSearchOriginalLoadingDialog = this.e;
            if (aiSearchOriginalLoadingDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                aiSearchOriginalLoadingDialog = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aiSearchOriginalLoadingDialog);
            this.h = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.04GT, android.view.View] */
    public final void I0() {
        C04GT c04gt;
        if (B0() == null) {
            return;
        }
        FrameLayout frameLayout = null;
        Object[] objArr = 0;
        if (this.h) {
            AiSearchOriginalLoadingDialog aiSearchOriginalLoadingDialog = this.e;
            if (aiSearchOriginalLoadingDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                aiSearchOriginalLoadingDialog = null;
            }
            aiSearchOriginalLoadingDialog.dismiss();
            this.h = false;
        }
        if (this.f == null && !this.i) {
            C0ZHL c0zhlB0 = B0();
            Intrinsics.checkNotNull(c0zhlB0);
            final Context context = c0zhlB0.LIZ;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            ?? r3 = new ConstraintLayout(context, objArr2) { // from class: X.04GT
                public final FrameLayout a;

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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.ui.AiSearchOriginalErrorView", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_content_ui_AiSearchOriginalErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, objArr2);
                    Intrinsics.checkNotNullParameter(context, "context");
                    ViewGroup.inflate(context, R.layout.__res_0x7f0d0221, this);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hwe);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hwg);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hwf);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hwa);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    this.a = frameLayout2;
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(context.getString(R.string.__res_0x7f1104b4));
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(context.getString(R.string.__res_0x7f1104b6));
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setText(context.getString(R.string.__res_0x7f1104b5));
                    frameLayout2.addView(new C04GS(context, new C1210460hUn(0)));
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, R.id.hwf), new ACListenerS58S0100000_21(this, 67));
            this.f = r3;
            FrameLayout frameLayout2 = this.g;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.addView(this.f);
        }
        if (!this.i && (c04gt = this.f) != null) {
            c04gt.setVisibility(0);
            this.i = true;
        }
    }

    public SearchAiOriginalStatusViewModule(C897060Z0z c897060Z0z) {
        this.d = c897060Z0z;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) this.k.getValue();
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.b(true);
        }
        InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) this.k.getValue();
        if (interfaceC891850Ys02 != null) {
            interfaceC891850Ys02.LLZIL();
        }
        C0Z12 c0z12 = (C0Z12) this.j.getValue();
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 323));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        FrameLayout frameLayout = new FrameLayout(moduleContext.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.g = frameLayout;
        this.e = new AiSearchOriginalLoadingDialog(moduleContext.LIZ);
    }
}
