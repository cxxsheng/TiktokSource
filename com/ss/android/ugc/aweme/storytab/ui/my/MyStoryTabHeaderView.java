package com.ss.android.ugc.aweme.storytab.ui.my;

import X.AnonymousClass1164;
import X.C03WC;
import X.C0XNL;
import X.C118W;
import X.C11B6;
import X.C11B7;
import X.C19362310iI;
import X.C1D09;
import X.C2253271D1e;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.storytab.exp.StoryAddFriendsPermissionHeaderTitleSettings;
import com.ss.android.ugc.aweme.storytab.exp.StoryV2PublicVisibilityTabHeader;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class MyStoryTabHeaderView extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public CompositeDisposable d;
    public C11B6 e;

    public final View getTintContainer() {
        return getLlTintContainer();
    }

    private final ImageView getIvHintArrow() {
        return (ImageView) this.a.getValue();
    }

    private final View getLlTintContainer() {
        return (View) this.c.getValue();
    }

    private final TextView getTvTint() {
        return (TextView) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.d = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = new CompositeDisposable();
        C03WC.LIZ(C118W.LIZIZ.LJIIIZ().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 933), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), this.d);
    }

    public final void LIZ() {
        String strLIZIZ;
        if (C1D09.LIZIZ.LIZ().LJI() && C118W.LIZIZ.LJFF() && !AnonymousClass1164.LIZIZ.LJJ()) {
            ImageView ivHintArrow = getIvHintArrow();
            if (ivHintArrow != null) {
                ivHintArrow.setVisibility(0);
            }
            TextView tvTint = getTvTint();
            if (tvTint != null) {
                tvTint.setText((String) StoryV2PublicVisibilityTabHeader.LIZ.getValue());
            }
            View llTintContainer = getLlTintContainer();
            if (llTintContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llTintContainer, new ACListenerS43S0100000_6(this, 591));
            }
            View llTintContainer2 = getLlTintContainer();
            if (llTintContainer2 != null) {
                ViewExtensionsKt.LIZLLL(llTintContainer2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                return;
            }
            return;
        }
        ImageView ivHintArrow2 = getIvHintArrow();
        if (ivHintArrow2 != null) {
            ivHintArrow2.setVisibility(8);
        }
        TextView tvTint2 = getTvTint();
        if (tvTint2 != null) {
            if (PrivacyPermissionService.LIZIZ.LJJ()) {
                strLIZIZ = (String) StoryAddFriendsPermissionHeaderTitleSettings.LIZ.getValue();
            } else {
                strLIZIZ = C2253271D1e.LIZIZ().LIZIZ();
            }
            tvTint2.setText(strLIZIZ);
        }
        View llTintContainer3 = getLlTintContainer();
        if (llTintContainer3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llTintContainer3, null);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto6.ui.my.MyStoryTabHeaderView", "com_ss_android_ugc_aweme_storytab_ui_my_MyStoryTabHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyStoryTabHeaderView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 833));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 835));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 834));
        C2253271D1e.LIZLLL("create MyStoryTabHeaderView");
        View.inflate(context, R.layout.__res_0x7f0d3599, this);
        LIZ();
        AddMateBannerScene addMateBannerScene = AddMateBannerScene.STORY_TAB;
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (!c19362310iI.LJIJ().LIZIZ(addMateBannerScene)) {
            C2253271D1e.LIZLLL("not addMateGuide");
        } else {
            C2253271D1e.LIZLLL("addMateGuide");
            C11B7 c11b7LJIJ = c19362310iI.LJIJ();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C11B6 c11b6LIZ = c11b7LJIJ.LIZ(context2, addMateBannerScene);
            if (c11b6LIZ == null) {
                C2253271D1e.LIZLLL("not addMateGuide, guideWidget = null");
            } else {
                this.e = c11b6LIZ;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pmq);
                if (viewGroup != null) {
                    viewGroup.addView(c11b6LIZ.getView(), 0);
                }
                c11b6LIZ.setOnCloseClick(new ALambdaS869S0100000_38(this, 832));
                c11b6LIZ.onShow();
            }
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iLIZ = iRoundToInt - C2253271D1e.LIZ();
        View llTintContainer = getLlTintContainer();
        if (llTintContainer != null) {
            ViewExKt.LIZ(iLIZ, llTintContainer);
        }
        C11B6 c11b6 = this.e;
        if (c11b6 != null) {
            c11b6.LIZ(0, iRoundToInt, 0);
        }
    }
}
