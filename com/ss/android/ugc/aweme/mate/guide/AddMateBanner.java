package com.ss.android.ugc.aweme.mate.guide;

import X.C0XNL;
import X.C11B6;
import X.C11B8;
import X.C11BC;
import X.C11BD;
import X.C19452010wl;
import X.InterfaceC1383690m0C;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class AddMateBanner extends FrameLayout implements C11B6 {
    public AddMateBannerScene a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.C11B6
    public View getView() {
        return this;
    }

    public final AddMateBannerScene getAddScene() {
        return this.a;
    }

    private final TextView getBtnAdd() {
        return (TextView) this.e.getValue();
    }

    private final View getIcClose() {
        return (View) this.b.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.d.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.c.getValue();
    }

    @Override // X.C11B6
    public final void onShow() {
        AddMateBannerScene addMateBannerScene = this.a;
        if (addMateBannerScene == null) {
            return;
        }
        String strLIZJ = C11BC.LIZJ("show_count", addMateBannerScene);
        int i = C11BC.LIZ().getInt(strLIZJ, 0) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(addMateBannerScene);
        sb.append(", rememberShow, ");
        sb.append(i);
        C11BC.LIZIZ(StringBuilderCache.release(sb));
        C11BC.LIZ().storeInt(strLIZJ, i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", addMateBannerScene.getMobParam().LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_guide_banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.guide.AddMateBanner", "com.ss.android.ugc.aweme.mate.guide.AddMateBanner", "onShow", "()V", "0");
    }

    public final void setAddScene(AddMateBannerScene addMateBannerScene) {
        this.a = addMateBannerScene;
    }

    @Override // X.C11B6
    public void setOnCloseClick(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View icClose = getIcClose();
        if (icClose != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, icClose, new ALambdaS511S0200000_38((Function0) block, (Function0<Unit>) this, (AddMateBanner) 87));
        }
    }

    public final void LIZIZ(String str) {
        String str2;
        C11B8 mobParam;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_icon", str);
        AddMateBannerScene addMateBannerScene = this.a;
        if (addMateBannerScene == null || (mobParam = addMateBannerScene.getMobParam()) == null || (str2 = mobParam.LIZ) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_guide_banner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.guide.AddMateBanner", "com.ss.android.ugc.aweme.mate.guide.AddMateBanner", "mobClickIcon", "(Ljava/lang/String;)V", "0");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.gu.AddMateBanner", "com_ss_android_ugc_aweme_mate_guide_AddMateBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMateBanner(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 425));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 427));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 426));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 424));
        View.inflate(context, R.layout.__res_0x7f0d12d8, this);
        float f = 16;
        LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        View icClose = getIcClose();
        if (icClose != null) {
            ViewExtensionsKt.expandTouchArea(icClose, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView btnAdd = getBtnAdd();
        if (btnAdd != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnAdd, new ALambdaS511S0200000_38(this, context, 86));
        }
        C11BD c11bd = (C11BD) AddMateBannerSettings.LIZ.getValue();
        c11bd = c11bd == null ? (C11BD) AddMateBannerSettings.LIZIZ.getValue() : c11bd;
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            BrandService brandService = BrandService.INSTANCE;
            String strLJ = c11bd.LJ();
            tvTitle.setText(brandService.getString((strLJ == null || strLJ.length() <= 0) ? "{social_brand}仅朋友可见" : strLJ));
        }
        TextView tvSubtitle = getTvSubtitle();
        if (tvSubtitle != null) {
            tvSubtitle.setText(c11bd.LIZLLL());
        }
        TextView btnAdd2 = getBtnAdd();
        if (btnAdd2 != null) {
            btnAdd2.setText(c11bd.LIZ());
        }
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = C19452010wl.LIZIZ.LIZIZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_k_res_0x7f0a58f0);
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 28, 28, largeFontRule);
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
