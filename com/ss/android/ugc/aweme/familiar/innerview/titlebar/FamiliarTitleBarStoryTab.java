package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import X.C0ZMO;
import X.C1BTL;
import X.C20612315eQ;
import X.C298820Bgj;
import X.C951410aky;
import X.ViewOnTouchListenerC1362880lSd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeSearchDegradeAB;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.addfriend.FamiliarAddFriendsIcon;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class FamiliarTitleBarStoryTab extends BaseFamiliarTitleBarForm {
    public DuxTextView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FamiliarAddFriendsIcon f9747m;

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final int LJFF() {
        return R.id.h7b;
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final Function0<View> H0() {
        return new ALambdaS873S0100000_42(this, 184);
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void J0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.c;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = 0;
            ViewGroup viewGroup2 = this.c;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            }
        }
        DuxTextView duxTextView = this.k;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FamiliarAddFriendsIcon familiarAddFriendsIcon = this.f9747m;
        if (familiarAddFriendsIcon != null) {
            familiarAddFriendsIcon.setVisibility(8);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void LLJL() {
        Animation animation;
        final ViewGroup viewGroup = this.c;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            Animation animation2 = viewGroup.getAnimation();
            if (animation2 != null && animation2.hasStarted() && (animation = viewGroup.getAnimation()) != null && !animation.hasEnded()) {
                return;
            }
            viewGroup.animate().translationY(0.0f).alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: X.0UZC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(0);
                }
            }).start();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void w0() {
        Animation animation;
        final ViewGroup viewGroup = this.c;
        if (viewGroup != null && viewGroup.getVisibility() != 8) {
            Animation animation2 = viewGroup.getAnimation();
            if (animation2 != null && animation2.hasStarted() && (animation = viewGroup.getAnimation()) != null && !animation.hasEnded()) {
                return;
            }
            viewGroup.animate().translationY(-viewGroup.getMeasuredHeight()).alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0UZB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(8);
                }
            }).start();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm
    public final void LJIIIIZZ() throws Resources.NotFoundException {
        FontMode fontMode;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            C0ZMO.LIZ(viewGroup2);
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h_0_res_0x7f0a3916);
            duxTextView.setVisibility(0);
            ViewExtKt.setMarginStart(duxTextView, LJ());
            float f = 10;
            float f2 = 7;
            duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            String string = C298820Bgj.LIZ;
            if (string.length() == 0) {
                string = BrandService.INSTANCE.getString("发{social_brand}");
            }
            duxTextView.setText(string);
            Drawable drawable = duxTextView.getResources().getDrawable(R.drawable.__res_0x7f081dc5);
            float f3 = 16;
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxTextView.setCompoundDrawables(drawable, null, null, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxTextView, new ViewOnTouchListenerC1362880lSd());
            Intrinsics.checkNotNull(duxTextView);
            ViewExtensionFunctionsKt.onDebounceClick(1000L, duxTextView, new ALambdaS926S0100000_42((BaseFamiliarTitleBarForm) this, 206));
            this.k = duxTextView;
            if (!AwemeSearchDegradeAB.LIZ("friend_page_search_icon")) {
                FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jw__res_0x7f0a4375);
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1998));
                } else {
                    frameLayout = null;
                }
                this.l = frameLayout;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jxa);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081e11);
                    imageView.setBackgroundResource(R.drawable.__res_0x7f081e6b);
                    float f4 = 6;
                    imageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    imageView = null;
                }
                Pair pair = new Pair(this.l, imageView);
                View viewLJIILIIL = C1BTL.LIZIZ.LJIILIIL((View) pair.getSecond(), (ViewGroup) pair.getFirst());
                if (viewLJIILIIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILIIL, new ACListenerS50S0100000_13(this, 88));
                }
            } else {
                FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jw__res_0x7f0a4375);
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                } else {
                    frameLayout2 = null;
                }
                this.l = frameLayout2;
            }
            FamiliarAddFriendsIcon familiarAddFriendsIcon = (FamiliarAddFriendsIcon) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h7g);
            if (familiarAddFriendsIcon != null) {
                familiarAddFriendsIcon.setVisibility(0);
                LayoutParamsExtKt.setLayoutGravity(familiarAddFriendsIcon, 8388629);
                ViewGroup.LayoutParams layoutParams2 = familiarAddFriendsIcon.getLayoutParams();
                float f5 = 32;
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(familiarAddFriendsIcon, layoutParams2);
                DuxImageView icon = familiarAddFriendsIcon.getIcon();
                if (icon != null) {
                    layoutParams = icon.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    layoutParams = null;
                }
                DuxImageView icon2 = familiarAddFriendsIcon.getIcon();
                if (icon2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(icon2, layoutParams);
                }
                DuxImageView icon3 = familiarAddFriendsIcon.getIcon();
                if (icon3 != null) {
                    icon3.setImageResource(R.drawable.__res_0x7f081dc4);
                }
                familiarAddFriendsIcon.setBackgroundResource(R.drawable.__res_0x7f081e6b);
                ViewGroup.LayoutParams layoutParams3 = familiarAddFriendsIcon.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(familiarAddFriendsIcon, marginLayoutParams);
            } else {
                familiarAddFriendsIcon = null;
            }
            this.f9747m = familiarAddFriendsIcon;
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            int i = C951410aky.LIZ[fontMode.ordinal()];
            if (i != 1) {
                if (i == 2 && (viewGroup = this.c) != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 50.599999999999994d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams4);
                    return;
                }
                return;
            }
            ViewGroup viewGroup4 = this.c;
            if (viewGroup4 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams5 = viewGroup4.getLayoutParams();
            layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 57.2d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarTitleBarStoryTab(C20612315eQ param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm, X.InterfaceC20637815iX
    public final void setUserVisibleHint(boolean z) {
        FamiliarAddFriendsIcon familiarAddFriendsIcon;
        super.setUserVisibleHint(z);
        if (z) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_shoot_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarStoryTab", "com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarStoryTab", "mobNewStoryIconShow", "()V", "0");
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null && FamiliarTabService.INSTANCE.baseService().LLIIL(validTopActivity) && (familiarAddFriendsIcon = this.f9747m) != null) {
                familiarAddFriendsIcon.LIZ();
            }
        }
    }
}
