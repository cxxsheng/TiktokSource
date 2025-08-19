package com.bytedance.ies.android.rifle.container.prerender;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1541470q6g;
import X.C1543260q9Z;
import X.C1544500qBZ;
import X.C1546640qF1;
import X.C853510XTm;
import X.InterfaceC1541330q6S;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class RiflePreRenderContainerActivity extends AbsActivity {
    public static final HashMap<Integer, C1541470q6g> d = new HashMap<>();
    public C1541470q6g a;
    public BDXContainerModel b;
    public View c;

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.con.pre7.RiflePreRenderContainerActivity", "com_bytedance_ies_android_rifle_container_prerender_RiflePreRenderContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.con.pre7.RiflePreRenderContainerActivity", "com_bytedance_ies_android_rifle_container_prerender_RiflePreRenderContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup rootContainerView;
        BDXContainerModel containerModel;
        BDXPageModel uiModel;
        InterfaceC1541330q6S bulletRootContainer;
        boolean zBooleanValue;
        String skinType;
        boolean zAreEqual;
        String skinType2;
        View view;
        UIColorParam uIColorParamLIZIZ;
        Integer value;
        String name = RiflePreRenderContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1541470q6g c1541470q6g = d.get(Integer.valueOf(getIntent().getIntExtra("pre_render_view_hash", 0)));
        this.a = c1541470q6g;
        if (c1541470q6g != null && (rootContainerView = c1541470q6g.getRootContainerView()) != null) {
            ViewParent parent = rootContainerView.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, rootContainerView);
            }
            this.c = rootContainerView;
            rootContainerView.setVisibility(0);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, rootContainerView);
            C1541470q6g c1541470q6g2 = this.a;
            if (c1541470q6g2 != null) {
                containerModel = c1541470q6g2.getContainerModel();
            } else {
                containerModel = null;
            }
            this.b = containerModel;
            C1541470q6g c1541470q6g3 = this.a;
            if (c1541470q6g3 != null && (uiModel = c1541470q6g3.getUiModel()) != null) {
                if (uiModel.getNeedOutAnimation().getValue() == OutAnimation.BOTTOM) {
                    overridePendingTransition(R.anim.__res_0x7f010087, 0);
                } else {
                    overridePendingTransition(R.anim.__res_0x7f010294, R.anim.__res_0x7f010295);
                }
                BDXContainerModel bDXContainerModel = this.b;
                if (bDXContainerModel != null && (uIColorParamLIZIZ = bDXContainerModel.LIZIZ()) != null && (value = uIColorParamLIZIZ.getValue()) != null) {
                    int iIntValue = value.intValue();
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setBackgroundColor(iIntValue);
                    }
                }
                Boolean value2 = uiModel.getHideStatusBar().getValue();
                Boolean bool = Boolean.TRUE;
                if ((!Intrinsics.areEqual(value2, bool)) && (view = this.c) != null) {
                    view.setPadding(0, C853510XTm.LIZ(this), 0, 0);
                }
                if (Intrinsics.areEqual(uiModel.isAdjustPan().getValue(), bool)) {
                    getWindow().setSoftInputMode(32);
                }
                if (Intrinsics.areEqual(uiModel.getTransStatusBar().getValue(), bool)) {
                    uiModel.setHideNavBar(new BooleanParam(bool));
                    uiModel.setShouldFullScreen(new BooleanParam(bool));
                }
                C1541470q6g c1541470q6g4 = this.a;
                if (c1541470q6g4 != null) {
                    bulletRootContainer = c1541470q6g4.getBulletRootContainer();
                } else {
                    bulletRootContainer = null;
                }
                if (!(bulletRootContainer instanceof C1543260q9Z)) {
                    bulletRootContainer = null;
                }
                C1543260q9Z c1543260q9Z = (C1543260q9Z) bulletRootContainer;
                if (c1543260q9Z != null) {
                    c1543260q9Z.y = this;
                    c1543260q9Z.LJIIJ(uiModel);
                }
                int i = Build.VERSION.SDK_INT;
                Window window = getWindow();
                if (window != null && i >= 28) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                }
                Window window2 = getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window2, "window");
                int statusBarColor = window2.getStatusBarColor();
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                Window window3 = getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window3, "window");
                immersionBarWith.statusBarColorInt(window3.getStatusBarColor());
                Boolean value3 = uiModel.getEnableImmersionKeyboardControl().getValue();
                if (value3 != null) {
                    zBooleanValue = value3.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                immersionBarWith.keyboardEnable(zBooleanValue);
                immersionBarWith.init();
                if (Intrinsics.areEqual(uiModel.getShouldFullScreen().getValue(), bool)) {
                    View view3 = this.c;
                    if (view3 != null) {
                        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0q5a
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view4 = this.a.c;
                                if (view4 != null) {
                                    view4.setPadding(0, 0, 0, 0);
                                }
                            }
                        });
                    }
                    uiModel.setHideNavBar(new BooleanParam(bool));
                }
                if (Intrinsics.areEqual(uiModel.getHideNavBar().getValue(), bool)) {
                    C853510XTm.LIZJ(this, 0);
                }
                if (uiModel.getStatusFontMode().isSet()) {
                    if (uiModel.getStatusFontMode().getValue() == StatusFontMode.DARK) {
                        zAreEqual = true;
                    } else {
                        zAreEqual = false;
                    }
                } else {
                    IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                    if (iHostContextDepend != null) {
                        skinType = iHostContextDepend.getSkinType();
                    } else {
                        skinType = null;
                    }
                    zAreEqual = Intrinsics.areEqual(skinType, "white");
                }
                C853510XTm.LIZLLL(this, getWindow(), zAreEqual);
                if (Intrinsics.areEqual(uiModel.getShouldFullScreen().getValue(), bool) || (Intrinsics.areEqual(uiModel.getHideStatusBar().getValue(), bool) && !C1546640qF1.LIZ(this))) {
                    if (Intrinsics.areEqual(uiModel.getHideStatusBar().getValue(), bool)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
                        try {
                            Context applicationContext = getApplicationContext();
                            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "activity.applicationContext");
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(applicationContext.getClassLoader(), "android.os.SystemProperties");
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getInt", String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[]{"ro.miui.notch", 0});
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                                if (((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() == 1 && i < 28) {
                                    try {
                                        Class[] clsArr = new Class[1];
                                        Class cls = Integer.TYPE;
                                        if (cls == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        clsArr[0] = cls;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Window.class.getMethod("addExtraFlags", clsArr), getWindow(), new Object[]{Integer.valueOf(CameraPositionConfigMaxFrameSize.DEFAULT)});
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.sta71", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ut.sta71", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    View view4 = this.c;
                    if (view4 != null) {
                        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0q5b
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view5 = this.a.c;
                                if (view5 != null) {
                                    view5.setPadding(0, 0, 0, 0);
                                }
                            }
                        });
                    }
                    Window window4 = getWindow();
                    Intrinsics.checkExpressionValueIsNotNull(window4, "window");
                    uiModel.setStatusBarColor(new UIColorParam(Integer.valueOf(window4.getStatusBarColor())));
                } else if (!Intrinsics.areEqual(uiModel.getShouldFullScreen().getValue(), bool)) {
                    if (uiModel.getStatusBarColor().getValue() == null) {
                        uiModel.setStatusBarColor(new UIColorParam(Integer.valueOf(statusBarColor)));
                    }
                    Integer value4 = uiModel.getStatusBarColor().getValue();
                    if (value4 != null) {
                        statusBarColor = value4.intValue();
                    }
                    C853510XTm.LIZJ(this, statusBarColor);
                }
                if (uiModel.getStatusBarColor().getValue() == null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06025d);
                    IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                    if (iHostContextDepend2 != null) {
                        skinType2 = iHostContextDepend2.getSkinType();
                    } else {
                        skinType2 = null;
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual(skinType2, "white");
                    Window window5 = getWindow();
                    Intrinsics.checkExpressionValueIsNotNull(window5, "activity.window");
                    window5.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    C853510XTm.LIZLLL(this, getWindow(), zAreEqual2);
                }
                Boolean value5 = uiModel.getShouldFullScreen().getValue();
                Boolean bool2 = Boolean.TRUE;
                if ((!Intrinsics.areEqual(value5, bool2)) && (!Intrinsics.areEqual(uiModel.getHideStatusBar().getValue(), bool2))) {
                    View view5 = this.c;
                    if (view5 != null) {
                        view5.setFitsSystemWindows(true);
                    }
                    View view6 = this.c;
                    if (view6 != null) {
                        view6.setPadding(0, C853510XTm.LIZ(this), 0, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RiflePreRenderContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
