package com.ss.android.ugc.aweme.setting.ui.csr;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20641115j4;
import X.C20641515j8;
import X.C20641715jA;
import X.C20642015jD;
import X.C20642615jJ;
import X.C855780Xav;
import X.InterfaceC827440WRf;
import X.InterfaceC841620WtB;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS79S0100000_42;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.slider.DuxSlider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.ab.CsrColorTestSchemaSetting;
import com.ss.android.ugc.aweme.setting.ui.csr.ColorCorrectionSettingActivity;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ColorCorrectionSettingActivity extends C0XE4 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 540));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 539));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 527));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 529));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 534));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 535));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 532));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 531));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 533));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 526));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 538));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 537));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12316m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 536));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 528));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 530));
    public ColorEffectType p;
    public int q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12317t;
    public final Lazy u;
    public C20642615jJ v;
    public ColorEffectType w;
    public int x;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3290;
    }

    public final SettingsCsrActionButton Y3() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SettingsCsrActionButton) value;
    }

    public final DuxButton Z3() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    public final ColorEffectManager a4() {
        return (ColorEffectManager) this.r.getValue();
    }

    public final DoubleColorBallAnimationView c4() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    public final ViewGroup d4() {
        Object value = this.f12316m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup h4() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup j4() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    public final void X3() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((CsrImageBannerView) value).setSelectedImgBitmap(new ALambdaS926S0100000_42(this, 477));
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.titleBarMarginTop(R.id.zub);
        immersionBarWith.autoDarkModeEnable(true);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.cs.ColorCorrectionSettingActivity", "com_ss_android_ugc_aweme_setting_ui_csr_ColorCorrectionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.cs.ColorCorrectionSettingActivity", "com_ss_android_ugc_aweme_setting_ui_csr_ColorCorrectionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        boolean z;
        Intent intent = new Intent();
        a4().getClass();
        if (ColorEffectManager.LIZIZ() && this.p != ColorEffectType.EFFECT_ORIGIN_COLOR) {
            z = true;
        } else {
            z = false;
        }
        setResult(-1, intent.putExtra("mode_open_state", z));
        super.finish();
        a4().getClass();
        if (ColorEffectManager.LIZIZ()) {
            ColorEffectManager colorEffectManagerA4 = a4();
            ColorEffectType colorEffectType = this.p;
            int i = this.q;
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 524);
            ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(this, 525);
            colorEffectManagerA4.getClass();
            ColorEffectManager.LIZLLL(colorEffectType, i, aLambdaS873S0100000_42, aLambdaS873S0100000_422);
            return;
        }
        l4();
    }

    public final void l4() {
        String strValueOf;
        ColorEffectType modeTypeWhenEnter = this.w;
        int i = this.x;
        a4().getClass();
        ColorEffectType modeTypeWhenLeave = ColorEffectManager.LIZ();
        a4().getClass();
        int iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZJ);
        Intrinsics.checkNotNullParameter(modeTypeWhenEnter, "modeTypeWhenEnter");
        Intrinsics.checkNotNullParameter(modeTypeWhenLeave, "modeTypeWhenLeave");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", "color_blind_mode_settings_page");
        pairArr[1] = TuplesKt.to("status", C20641115j4.LIZ(modeTypeWhenEnter));
        ColorEffectType colorEffectType = ColorEffectType.EFFECT_ORIGIN_COLOR;
        String strValueOf2 = null;
        if (modeTypeWhenEnter != colorEffectType) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = null;
        }
        pairArr[2] = TuplesKt.to("percent", strValueOf);
        pairArr[3] = TuplesKt.to("to_status", C20641115j4.LIZ(modeTypeWhenLeave));
        if (modeTypeWhenLeave != colorEffectType) {
            strValueOf2 = String.valueOf(iLIZJ);
        }
        pairArr[4] = TuplesKt.to("to_percent", strValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_color_blind_mode_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onLeaveColorCorrectModePage", "(Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;ILcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;I)V", ProfileManager.VERSION);
    }

    public ColorCorrectionSettingActivity() {
        ColorEffectType colorEffectType = ColorEffectType.EFFECT_ORIGIN_COLOR;
        this.p = colorEffectType;
        this.q = 50;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(286));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(289));
        this.f12317t = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(288));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(287));
        this.w = colorEffectType;
        this.x = -1;
    }

    @Override // X.C0XE4
    public final void init() {
        int iLIZJ;
        int i;
        super.init();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(R.string.__res_0x7f117bd7);
        Object value2 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ViewGroup.LayoutParams layoutParams = ((View) value2).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        Object value3 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) value3, layoutParams);
        Object value4 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value4, new ACListenerS40S0100000_2(this, 3828));
        Object value5 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((CsrImageBannerView) value5).setOnBannerViewStatusListener(new InterfaceC841620WtB() { // from class: X.15jF
            @Override // X.InterfaceC841620WtB
            public final void LIZ() {
                this.LIZ.X3();
            }

            @Override // X.InterfaceC841620WtB
            public final void LIZIZ() {
                this.LIZ.X3();
            }
        });
        Object value6 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((RadioGroup) value6).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.15j7
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile3;
                if (i2 == R.id.vb9) {
                    ColorCorrectionSettingActivity colorCorrectionSettingActivity = this.LIZ;
                    colorCorrectionSettingActivity.p = ColorEffectType.EFFECT_ORIGIN_COLOR;
                    C855780Xav.LIZLLL(colorCorrectionSettingActivity.j4(), this.LIZ.h4(), this.LIZ.d4());
                    if (!this.LIZ.Y3().getMIsOpened()) {
                        this.LIZ.Y3().setEnabled(false);
                    }
                    C20642615jJ c20642615jJ = this.LIZ.v;
                    if (c20642615jJ != null) {
                        c20642615jJ.LIZ = null;
                    }
                } else if (i2 == R.id.vb_) {
                    ColorCorrectionSettingActivity colorCorrectionSettingActivity2 = this.LIZ;
                    colorCorrectionSettingActivity2.p = ColorEffectType.EFFECT_RED_WEAK;
                    colorCorrectionSettingActivity2.n4(colorCorrectionSettingActivity2.j4());
                    this.LIZ.Y3().setEnabled(true);
                    if (!StringUtils.isEmpty((String) this.LIZ.s.getValue()) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) this.LIZ.s.getValue())) != null) {
                        this.LIZ.v = new C20642615jJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile3);
                    }
                } else if (i2 == R.id.vb3) {
                    ColorCorrectionSettingActivity colorCorrectionSettingActivity3 = this.LIZ;
                    colorCorrectionSettingActivity3.p = ColorEffectType.EFFECT_GREEN_WEAK;
                    colorCorrectionSettingActivity3.n4(colorCorrectionSettingActivity3.h4());
                    this.LIZ.Y3().setEnabled(true);
                    if (!StringUtils.isEmpty((String) this.LIZ.f12317t.getValue()) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) this.LIZ.f12317t.getValue())) != null) {
                        this.LIZ.v = new C20642615jJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2);
                    }
                } else if (i2 == R.id.vbi) {
                    ColorCorrectionSettingActivity colorCorrectionSettingActivity4 = this.LIZ;
                    colorCorrectionSettingActivity4.p = ColorEffectType.EFFECT_BLUE_WEAK;
                    colorCorrectionSettingActivity4.n4(colorCorrectionSettingActivity4.d4());
                    this.LIZ.Y3().setEnabled(true);
                    if (!StringUtils.isEmpty((String) this.LIZ.u.getValue()) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) this.LIZ.u.getValue())) != null) {
                        this.LIZ.v = new C20642615jJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    }
                }
                this.LIZ.X3();
            }
        });
        DuxSlider duxSlider = (DuxSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(j4(), R.id.yka);
        if (duxSlider != null) {
            k4(duxSlider);
        }
        DuxSlider duxSlider2 = (DuxSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(h4(), R.id.yka);
        if (duxSlider2 != null) {
            k4(duxSlider2);
        }
        DuxSlider duxSlider3 = (DuxSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(d4(), R.id.yka);
        if (duxSlider3 != null) {
            k4(duxSlider3);
        }
        Object value7 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        final RadioButton radioButton = (RadioButton) value7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0X1C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    radioButton.setTypeface(Typeface.DEFAULT_BOLD);
                    radioButton.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f08183a, 0);
                } else {
                    radioButton.setTypeface(Typeface.DEFAULT);
                    radioButton.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        });
        Object value8 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        final RadioButton radioButton2 = (RadioButton) value8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0X1C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    radioButton2.setTypeface(Typeface.DEFAULT_BOLD);
                    radioButton2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f08183a, 0);
                } else {
                    radioButton2.setTypeface(Typeface.DEFAULT);
                    radioButton2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        });
        Object value9 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
        final RadioButton radioButton3 = (RadioButton) value9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0X1C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    radioButton3.setTypeface(Typeface.DEFAULT_BOLD);
                    radioButton3.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f08183a, 0);
                } else {
                    radioButton3.setTypeface(Typeface.DEFAULT);
                    radioButton3.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        });
        Object value10 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
        final RadioButton radioButton4 = (RadioButton) value10;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton4, new CompoundButton.OnCheckedChangeListener() { // from class: X.0X1C
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    radioButton4.setTypeface(Typeface.DEFAULT_BOLD);
                    radioButton4.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f08183a, 0);
                } else {
                    radioButton4.setTypeface(Typeface.DEFAULT);
                    radioButton4.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        });
        a4().getClass();
        this.p = ColorEffectManager.LIZ();
        a4().getClass();
        if (ColorEffectManager.LIZIZ()) {
            a4().getClass();
            iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZJ);
        } else {
            iLIZJ = 50;
        }
        this.q = iLIZJ;
        int i2 = C20641715jA.LIZ[this.p.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    Object value11 = this.e.getValue();
                    Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                    ((CompoundButton) value11).setChecked(true);
                } else {
                    Object value12 = this.h.getValue();
                    Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                    ((CompoundButton) value12).setChecked(true);
                    C855780Xav.LIZIZ(this.q, d4());
                }
            } else {
                Object value13 = this.g.getValue();
                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                ((CompoundButton) value13).setChecked(true);
                C855780Xav.LIZIZ(this.q, h4());
            }
        } else {
            Object value14 = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
            ((CompoundButton) value14).setChecked(true);
            C855780Xav.LIZIZ(this.q, j4());
        }
        String str = (String) CsrColorTestSchemaSetting.LIZ.getValue();
        if (str.length() == 0) {
            ViewExtensionsKt.makeGone(Z3());
        } else {
            ViewExtensionsKt.LJIIIIZZ(Z3());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_color_blindtest_mode_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "0")), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onShowColorTestLink", "()V", "0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Z3(), new ACListenerS29S1100000_2(this, str, 41));
        }
        a4().getClass();
        boolean zLIZIZ = ColorEffectManager.LIZIZ();
        Y3().setMIsOpened(zLIZIZ);
        SettingsCsrActionButton settingsCsrActionButtonY3 = Y3();
        if (zLIZIZ) {
            i = R.string.__res_0x7f117bd5;
        } else {
            i = R.string.__res_0x7f117be8;
        }
        settingsCsrActionButtonY3.setText(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new ACListenerS79S0100000_42(this, 63));
    }

    public final void k4(DuxSlider duxSlider) {
        duxSlider.c.setText("");
        duxSlider.setMinValue(30.0f);
        duxSlider.setMaxValue(100.0f);
        duxSlider.setProgress(50.0f);
        ViewExtensionsKt.makeGone(duxSlider.b);
        duxSlider.setOnSeekBarChangeListenerExt(new InterfaceC827440WRf() { // from class: X.15jE
            @Override // X.InterfaceC827440WRf
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // X.InterfaceC827440WRf
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // X.InterfaceC827440WRf
            public final void LIZ(SeekBar seekBar, float f, boolean z) {
                ColorCorrectionSettingActivity colorCorrectionSettingActivity = this.LIZ;
                colorCorrectionSettingActivity.q = (int) f;
                colorCorrectionSettingActivity.X3();
            }
        });
    }

    public final void n4(ViewGroup viewGroup) {
        int i = C20641715jA.LIZ[this.p.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C855780Xav.LIZLLL(j4(), h4());
                }
            } else {
                C855780Xav.LIZLLL(j4(), d4());
            }
        } else {
            C855780Xav.LIZLLL(h4(), d4());
        }
        if (viewGroup != null) {
            C855780Xav.LIZIZ(this.q, viewGroup);
            viewGroup.setVisibility(0);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = ColorCorrectionSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        String strValueOf = null;
        if (extras != null) {
            string = extras.getString("enter_from", "");
        } else {
            string = null;
        }
        String strValueOf2 = String.valueOf(string);
        if (strValueOf2.contentEquals("click_test")) {
            ViewExtensionsKt.makeGone(Z3());
        }
        a4().getClass();
        this.w = ColorEffectManager.LIZ();
        a4().getClass();
        int iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZJ);
        this.x = iLIZJ;
        ColorEffectType modeType = this.w;
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", strValueOf2);
        pairArr[1] = TuplesKt.to("status", C20641115j4.LIZ(modeType));
        if (modeType != ColorEffectType.EFFECT_ORIGIN_COLOR) {
            strValueOf = String.valueOf(iLIZJ);
        }
        pairArr[2] = TuplesKt.to("percent", strValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_color_blind_mode_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onEnterColorCorrectMode", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;I)V", ProfileManager.VERSION);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ColorCorrectionSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
