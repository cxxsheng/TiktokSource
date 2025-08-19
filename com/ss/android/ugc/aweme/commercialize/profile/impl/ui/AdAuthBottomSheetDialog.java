package com.ss.android.ugc.aweme.commercialize.profile.impl.ui;

import X.InterfaceC2238708j8;
import X.InterfaceC828690WWa;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS626S0100000_20;
import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AdAuthBottomSheetDialog extends BottomSheetDialog implements InterfaceC828690WWa {
    public DmtTextView cancelView;
    public InterfaceC2238708j8<Integer> listener;
    public DmtTextView optionView;
    public DmtTextView titleView;

    private final void initWindow() {
        Window window;
        if (getWindow() != null && (window = getWindow()) != null) {
            window.setGravity(80);
            setCanceledOnTouchOutside(true);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            window.setDimAmount(0.0f);
        }
    }

    /* renamed from: setClickListner, reason: collision with other method in class */
    public AdAuthBottomSheetDialog m817setClickListner(InterfaceC2238708j8<Integer> interfaceC2238708j8) {
        this.listener = interfaceC2238708j8;
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC828690WWa setClickListner(InterfaceC2238708j8 interfaceC2238708j8) {
        m817setClickListner((InterfaceC2238708j8<Integer>) interfaceC2238708j8);
        return this;
    }

    public /* bridge */ /* synthetic */ InterfaceC828690WWa setTextType(int i) {
        m818setTextType(i);
        return this;
    }

    public boolean show(String str) {
        Intrinsics.areEqual((Object) null, str);
        return false;
    }

    private final boolean show(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            return true;
        }
        return false;
    }

    private final void touchAlpha(View view) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS626S0100000_20(this, 5));
    }

    public boolean show(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getCommerceVideoAuthInfo() != null) {
            AwemeCommerceStruct commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo();
            Intrinsics.checkNotNull(commerceVideoAuthInfo);
            if (commerceVideoAuthInfo.getAuthStatus() == 2) {
                AwemeCommerceStruct commerceVideoAuthInfo2 = aweme.getCommerceVideoAuthInfo();
                Intrinsics.checkNotNull(commerceVideoAuthInfo2);
                if (commerceVideoAuthInfo2.getAdAuthTargetType() == 2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: setTextType, reason: collision with other method in class */
    public AdAuthBottomSheetDialog m818setTextType(int i) {
        DmtTextView dmtTextView = null;
        if (i != 1) {
            if (i == 2) {
                DmtTextView dmtTextView2 = this.optionView;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("optionView");
                    dmtTextView2 = null;
                }
                dmtTextView2.setText(R.string.__res_0x7f11023b);
                DmtTextView dmtTextView3 = this.titleView;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                } else {
                    dmtTextView = dmtTextView3;
                }
                dmtTextView.setText(R.string.__res_0x7f11023c);
            }
            return this;
        }
        DmtTextView dmtTextView4 = this.optionView;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionView");
            dmtTextView4 = null;
        }
        dmtTextView4.setText(R.string.__res_0x7f11023d);
        DmtTextView dmtTextView5 = this.titleView;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
        } else {
            dmtTextView = dmtTextView5;
        }
        dmtTextView.setText(R.string.__res_0x7f11023e);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdAuthBottomSheetDialog(Context context) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Drawable drawableMutate;
        Drawable drawableMutate2;
        super(context, R.style.__res_0x7f120718);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d070a, null);
        if (viewInflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ov_res_0x7f0ac0b2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.optionView = dmtTextView;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionView");
                dmtTextView = null;
            }
            touchAlpha(dmtTextView);
            DmtTextView dmtTextView2 = this.optionView;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionView");
                dmtTextView2 = null;
            }
            Drawable background = dmtTextView2.getBackground();
            if (background != null && (drawableMutate2 = background.mutate()) != null) {
                drawableMutate2.setAlpha(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3om_res_0x7f0ac0a9);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.cancelView = dmtTextView3;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelView");
                dmtTextView3 = null;
            }
            touchAlpha(dmtTextView3);
            DmtTextView dmtTextView4 = this.cancelView;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelView");
                dmtTextView4 = null;
            }
            Drawable background2 = dmtTextView4.getBackground();
            if (background2 != null && (drawableMutate = background2.mutate()) != null) {
                drawableMutate.setAlpha(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.txt_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.titleView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            DmtTextView dmtTextView5 = this.optionView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionView");
                dmtTextView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS42S0100000_4(this, 201));
            DmtTextView dmtTextView6 = this.cancelView;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelView");
                dmtTextView6 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS42S0100000_4(this, 202));
        }
        initWindow();
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundResource(android.R.color.transparent);
        }
        Object parent = viewInflate.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            view.setBackgroundResource(android.R.color.transparent);
        }
    }

    public final void doDrawableAlpha(Drawable drawable, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(drawable, 40));
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.start();
    }
}
