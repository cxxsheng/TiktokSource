package com.ss.android.ugc.aweme.setting.ui.csr;

import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20641115j4;
import X.C20641515j8;
import X.C20642015jD;
import X.C20642615jJ;
import X.C20642715jK;
import X.InterfaceC20176913qO;
import X.InterfaceC827440WRf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS552S0100000_28;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.slider.DuxSlider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.csr.EyeProtectionSettingActivity;
import com.ss.android.ugc.aweme.setting.ui.csr.SettingsCsrActionButton;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS153S0110000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class EyeProtectionSettingActivity extends C0XE4 {
    public ISimPlayer i;
    public int j;
    public int k;
    public boolean p;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 552));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 551));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 546));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 550));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 545));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 553));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 549));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 547));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(291));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12318m = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(292));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(293));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 548));
    public int q = -1;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3291;
    }

    public final SettingsCsrActionButton c4() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SettingsCsrActionButton) value;
    }

    public final ColorEffectManager d4() {
        return (ColorEffectManager) this.l.getValue();
    }

    public final DoubleColorBallAnimationView h4() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    public final DuxSlider j4() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxSlider) value;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ISimPlayer iSimPlayer = this.i;
        if (iSimPlayer != null) {
            iSimPlayer.release();
        }
        ImmersionBar.with(this).destroy();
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

    public final void Y3() {
        Bitmap bitmapLIZ;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0840a4);
        if (bitmapDecodeResource != null) {
            bitmapLIZ = C20642715jK.LIZ(bitmapDecodeResource, (C20642615jJ) this.o.getValue(), this.k / 100.0f);
        } else {
            bitmapLIZ = null;
        }
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setBackground(new BitmapDrawable(getResources(), bitmapLIZ));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        d4().getClass();
        if (ColorEffectManager.LIZJ() && this.k == 0) {
            a4(new ALambdaS873S0100000_42(this, 554), new ALambdaS873S0100000_42(this, 555), true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.cs.EyeProtectionSettingActivity", "com_ss_android_ugc_aweme_setting_ui_csr_EyeProtectionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.cs.EyeProtectionSettingActivity", "com_ss_android_ugc_aweme_setting_ui_csr_EyeProtectionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        boolean z;
        Intent intent = new Intent();
        d4().getClass();
        if (ColorEffectManager.LIZJ() && this.k > 0) {
            z = true;
        } else {
            z = false;
        }
        setResult(-1, intent.putExtra("mode_open_state", z));
        ALog.i("CSREyeProtectAct", "eye protection activity finish");
        super.finish();
        d4().getClass();
        if (ColorEffectManager.LIZJ()) {
            ColorEffectManager colorEffectManagerD4 = d4();
            ColorEffectType colorEffectType = ColorEffectType.EFFECT_EYE_PROTECTION;
            int i = this.k;
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 543);
            ALambdaS873S0100000_42 aLambdaS873S0100000_422 = new ALambdaS873S0100000_42(this, 544);
            colorEffectManagerD4.getClass();
            ColorEffectManager.LIZLLL(colorEffectType, i, aLambdaS873S0100000_42, aLambdaS873S0100000_422);
            return;
        }
        k4();
    }

    public final void k4() {
        String strValueOf;
        boolean z = this.p;
        int i = this.q;
        d4().getClass();
        boolean zLIZJ = ColorEffectManager.LIZJ();
        d4().getClass();
        int iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZIZ);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", "eye_care_mode_settings_page");
        pairArr[1] = TuplesKt.to("status", C20641115j4.LIZIZ(z));
        String strValueOf2 = null;
        if (z) {
            strValueOf = String.valueOf(i);
        } else {
            strValueOf = null;
        }
        pairArr[2] = TuplesKt.to("percent", strValueOf);
        pairArr[3] = TuplesKt.to("to_status", C20641115j4.LIZIZ(zLIZJ));
        if (zLIZJ) {
            strValueOf2 = String.valueOf(iLIZJ);
        }
        pairArr[4] = TuplesKt.to("to_percent", strValueOf2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_eye_care_mode_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onLeaveEyeProtectModePage", "(ZIZI)V", ProfileManager.VERSION);
    }

    @Override // X.C0XE4
    public final void init() {
        int i;
        super.init();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(R.string.__res_0x7f117be2);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value4, new ACListenerS40S0100000_2(this, 3829));
        Object value5 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((View) value5).setClipToOutline(true);
        this.i = ISimPlayerService.Companion.get().build();
        Object value6 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        int iLIZJ = 0;
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ((ViewGroup) value6, false);
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.13ri
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
                ISimPlayer iSimPlayer = this.a.i;
                if (iSimPlayer != null) {
                    iSimPlayer.setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                }
                PrepareData prepareData = new PrepareData((String) this.a.f12318m.getValue());
                prepareData.LJJJLL = "eye_protection_setting";
                ISimPlayer iSimPlayer2 = this.a.i;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.prepare(prepareData);
                }
                this.a.Z3(true);
                this.a.Y3();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceAvailable(i2, i3);
            }
        });
        j4().c.setText("");
        j4().setMinValue(0.0f);
        j4().setMaxValue(100.0f);
        j4().setProgress(50.0f);
        ViewExtensionsKt.makeGone(j4().b);
        j4().setOnSeekBarChangeListenerExt(new InterfaceC827440WRf() { // from class: X.15j5
            @Override // X.InterfaceC827440WRf
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // X.InterfaceC827440WRf
            public final void onStartTrackingTouch(SeekBar seekBar) {
                EyeProtectionSettingActivity eyeProtectionSettingActivity = this.LIZ;
                eyeProtectionSettingActivity.j = eyeProtectionSettingActivity.k;
            }

            @Override // X.InterfaceC827440WRf
            public final void LIZ(SeekBar seekBar, float f, boolean z) {
                EyeProtectionSettingActivity eyeProtectionSettingActivity = this.LIZ;
                eyeProtectionSettingActivity.k = (int) f;
                boolean z2 = false;
                eyeProtectionSettingActivity.Z3(false);
                this.LIZ.Y3();
                SettingsCsrActionButton settingsCsrActionButtonC4 = this.LIZ.c4();
                this.LIZ.d4().getClass();
                if (ColorEffectManager.LIZJ() || f > 0.0f) {
                    z2 = true;
                }
                settingsCsrActionButtonC4.setEnabled(z2);
            }
        });
        d4().getClass();
        if (ColorEffectManager.LIZJ()) {
            d4().getClass();
            iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZIZ);
        }
        this.k = iLIZJ;
        this.j = iLIZJ;
        j4().setProgress(this.k);
        d4().getClass();
        boolean zLIZJ = ColorEffectManager.LIZJ();
        c4().setMIsOpened(zLIZJ);
        SettingsCsrActionButton settingsCsrActionButtonC4 = c4();
        if (zLIZJ) {
            i = R.string.__res_0x7f117bd6;
        } else {
            i = R.string.__res_0x7f117be9;
        }
        settingsCsrActionButtonC4.setText(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c4(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.csr.EyeProtectionSettingActivity$initActionBtn$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, EyeProtectionSettingActivity$initActionBtn$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(EyeProtectionSettingActivity$initActionBtn$1 eyeProtectionSettingActivity$initActionBtn$1, View view) {
                String simpleName;
                boolean mIsOpened = eyeProtectionSettingActivity$initActionBtn$1.a.c4().getMIsOpened();
                EyeProtectionSettingActivity eyeProtectionSettingActivity = eyeProtectionSettingActivity$initActionBtn$1.a;
                eyeProtectionSettingActivity.a4(new ALambdaS153S0110000_42(mIsOpened, eyeProtectionSettingActivity, 1), AFLambdaS340S0000000_42.get$arr$(290), mIsOpened);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("eye_care_mode_status_completed", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "eye_care_mode_settings_page"), TuplesKt.to("status", C20641115j4.LIZIZ(mIsOpened)), TuplesKt.to("to_status", C20641115j4.LIZIZ(!mIsOpened))), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onClickOpenEyeProtectMode", "(ZZ)V", ProfileManager.VERSION);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(eyeProtectionSettingActivity$initActionBtn$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.cs.EyeProtectionSettingActivity$initActionBtn$1", "com_ss_android_ugc_aweme_setting_ui_csr_EyeProtectionSettingActivity$initActionBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void Z3(boolean z) {
        int i;
        EffectInfo effectInfo;
        ISimPlayer iSimPlayer = this.i;
        if (iSimPlayer != null) {
            ColorEffectManager colorEffectManagerD4 = d4();
            String effectResAbsPath = (String) this.n.getValue();
            int i2 = this.k;
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            colorEffectManagerD4.getClass();
            Intrinsics.checkNotNullParameter(effectResAbsPath, "effectResAbsPath");
            if (!StringUtils.isEmpty(effectResAbsPath)) {
                effectInfo = new EffectInfo(i, CollectionsKt__CollectionsJVMKt.listOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(effectResAbsPath)), CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(i2 / 100.0f)), true);
            } else {
                effectInfo = null;
            }
            iSimPlayer.setEffectInfo(effectInfo);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String name = EyeProtectionSettingActivity.class.getName();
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
        String enterFrom = String.valueOf(string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eye protection enterFrom = ");
        sb.append(enterFrom);
        ALog.i("CSREyeProtectAct", StringBuilderCache.release(sb));
        d4().getClass();
        this.p = ColorEffectManager.LIZJ();
        d4().getClass();
        int iLIZJ = C20641515j8.LIZJ(C20642015jD.LIZIZ);
        this.q = iLIZJ;
        boolean z = this.p;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("status", C20641115j4.LIZIZ(z));
        if (z) {
            strValueOf = String.valueOf(iLIZJ);
        }
        pairArr[2] = TuplesKt.to("percent", strValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_eye_care_mode_setting", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onEnterEyeProtectMode", "(Ljava/lang/String;ZI)V", ProfileManager.VERSION);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EyeProtectionSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void a4(Function0 function0, Function0 function02, boolean z) {
        int i;
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        if (z) {
            i = R.string.__res_0x7f117bdf;
        } else {
            i = R.string.__res_0x7f117be1;
        }
        builder.setTitle(i);
        builder.setMessage(R.string.__res_0x7f117bd9);
        builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS552S0100000_28(function0, 16));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS552S0100000_28(function02, 17));
        builder.setCancelable(false);
        builder.create().showDmtDialog();
    }
}
