package com.ss.android.ugc.aweme.mate.guide.story_permission;

import X.C0XNL;
import X.C11B6;
import X.C11B9;
import X.C11BA;
import X.C19392110n6;
import X.C19452010wl;
import X.InterfaceC1383690m0C;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class StoryUnMatePermissionBanner extends FrameLayout implements C11B6 {
    public static final /* synthetic */ int f = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public Function0<Unit> e;

    @Override // X.C11B6
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final TextView getBtnAdd() {
        return (TextView) this.d.getValue();
    }

    private final View getIcClose() {
        return (View) this.a.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.c.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.b.getValue();
    }

    @Override // X.C11B6
    public final void onShow() {
        C11BA.LIZ().storeInt("publish_permission_show_time", C11BA.LIZ().getInt("publish_permission_show_time", 0) + 1);
        TrackerAttributionWrapper.LIZLLL("story_privacy_guide_show", "com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBanner", "com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBanner", "onShow", "()V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C19392110n6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_place", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_privacy_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBanner", "com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBanner", "mobClickIcon", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C11B6
    public void setOnCloseClick(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.e = block;
        View icClose = getIcClose();
        if (icClose != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, icClose, new ALambdaS511S0200000_38((Function0) block, (Function0<Unit>) this, (StoryUnMatePermissionBanner) 88));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.gu.story_permission.StoryUnMatePermissionBanner", "com_ss_android_ugc_aweme_mate_guide_story_permission_StoryUnMatePermissionBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryUnMatePermissionBanner(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 429));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 431));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 430));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 428));
        View.inflate(context, R.layout.__res_0x7f0d12d8, this);
        float f2 = 16;
        LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        View icClose = getIcClose();
        if (icClose != null) {
            ViewExtensionsKt.expandTouchArea(icClose, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView btnAdd = getBtnAdd();
        if (btnAdd != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnAdd, new ALambdaS922S0100000_38(this, 571));
        }
        C11B9 c11b9 = (C11B9) StoryUnMatePermissionBannerConfigSettings.LIZ.getValue();
        c11b9 = c11b9 == null ? (C11B9) StoryUnMatePermissionBannerConfigSettings.LIZIZ.getValue() : c11b9;
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setText(c11b9.LIZLLL());
        }
        TextView tvSubtitle = getTvSubtitle();
        if (tvSubtitle != null) {
            tvSubtitle.setText(c11b9.LIZJ());
        }
        TextView btnAdd2 = getBtnAdd();
        if (btnAdd2 != null) {
            btnAdd2.setText(c11b9.LIZ());
        }
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = C19452010wl.LIZIZ.LIZIZ();
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_k_res_0x7f0a58f0);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082140);
        }
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZLLL(appCompatImageView, 28, 28, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getTvTitle(), 14, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getTvSubtitle(), 12, largeFontRule);
        interfaceC1383690m0CLIZIZ.LIZIZ(getBtnAdd(), 14, largeFontRule);
    }

    @Override // X.C11B6
    public final void LIZ(int i, int i2, int i3) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i1x);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i, i2, i3, 0);
        }
    }
}
