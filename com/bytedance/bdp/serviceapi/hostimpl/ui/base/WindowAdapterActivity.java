package com.bytedance.bdp.serviceapi.hostimpl.ui.base;

import X.C1254810ieK;
import android.R;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpAvailableWindowSize;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpViewSize;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class WindowAdapterActivity extends AppCompatActivity {
    public static final Companion Companion = new Companion();
    public Observer<BdpWindowSizeUpdate> observer;
    public int previousOrientation;
    public int previousScreenHeightDp;
    public int previousScreenWidthDp;
    public boolean stopAdaptSize;
    public int padding = Integer.MIN_VALUE;
    public final Lazy defaultBGColor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 53));
    public final Lazy enableListenerConfigChange$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 55));
    public int bGColor = -1;
    public final Lazy isResizeable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 286));
    public final Lazy defaultBackgroundColorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 54));

    public static final class Companion {
    }

    public int backgroundColorViewId() {
        return R.id.content;
    }

    public void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity__onStop$___twin___() {
        super.onStop();
    }

    public Object getAppContextOrAppContextUniqueId() {
        return null;
    }

    public boolean immediateCallback() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public int paddingMarginViewId() {
        return R.id.content;
    }

    public final int getBGColor() {
        return this.bGColor;
    }

    public final Observer<BdpWindowSizeUpdate> getObserver() {
        return this.observer;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final boolean getStopAdaptSize() {
        return this.stopAdaptSize;
    }

    private final void initParams() {
        this.padding = Integer.MIN_VALUE;
        this.stopAdaptSize = false;
    }

    public final int getPaddingMin0() {
        return RangesKt___RangesKt.coerceAtLeast(this.padding, 0);
    }

    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegistObserverIfNeed();
    }

    private final Boolean getEnableListenerConfigChange() {
        return (Boolean) this.enableListenerConfigChange$delegate.getValue();
    }

    private final Boolean isResizeable() {
        return (Boolean) this.isResizeable$delegate.getValue();
    }

    public final int getDefaultBGColor() {
        return ((Number) this.defaultBGColor$delegate.getValue()).intValue();
    }

    public final boolean getDefaultBackgroundColorView() {
        return ((Boolean) this.defaultBackgroundColorView$delegate.getValue()).booleanValue();
    }

    public final boolean isAdaptLargeScreen() {
        if (this.padding != Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }

    private final void unRegistObserverIfNeed() {
        if (!isAutoSizeChangeAdapter()) {
            return;
        }
        ((BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class)).removeWindowSizeChangeListener(this.observer);
        this.observer = null;
    }

    public final void doPaddingContentTrigger() {
        boolean zBooleanValue;
        int screenWidth = DevicesUtil.getScreenWidth(this);
        Boolean boolIsResizeable = isResizeable();
        if (boolIsResizeable != null) {
            zBooleanValue = boolIsResizeable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        doPaddingContent(screenWidth, WindowAdapterUtil.getScreenAvailableWidthByResizeable(this, zBooleanValue));
    }

    public final int getScreenAvailableWidthByResizeable() {
        Boolean boolIsResizeable = isResizeable();
        if (boolIsResizeable != null) {
            return WindowAdapterUtil.getScreenAvailableWidthByResizeable(this, boolIsResizeable.booleanValue());
        }
        return DevicesUtil.getScreenWidth(this);
    }

    private final void initBGColorAndPadding() {
        if (!isAutoSizeChangeAdapter()) {
            return;
        }
        initParams();
        getDelegate().onPostCreate(null);
        Boolean boolIsResizeable = isResizeable();
        if (boolIsResizeable != null) {
            boolIsResizeable.booleanValue();
            setAppBackgroundColor(getDefaultBGColor());
            this.bGColor = getDefaultBGColor();
            doPaddingContentTrigger();
        }
    }

    private final void registerObserverIfNeed() {
        if (this.observer != null) {
            return;
        }
        IBdpService service = BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…pdateService::class.java)");
        this.observer = BdpWindowSizeUpdateService.DefaultImpls.addWindowSizeChangeListener$default((BdpWindowSizeUpdateService) service, null, this, 1, false, new OnWindowSizeChangeListener() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity.registerObserverIfNeed.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener
            public void onChange(BdpWindowSizeUpdate windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                WindowAdapterActivity.this.adaptSizeChange(windowSizeUpdate);
            }
        }, 1, null);
    }

    public final void setObserver(Observer<BdpWindowSizeUpdate> observer) {
        this.observer = observer;
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setStopAdaptSize(boolean z) {
        this.stopAdaptSize = z;
    }

    public final void stopAdaptSize(boolean z) {
        this.stopAdaptSize = z;
    }

    public static void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(WindowAdapterActivity windowAdapterActivity) {
        windowAdapterActivity.com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(windowAdapterActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ser2.hos1.ui.ba.WindowAdapterActivity", "com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        if (getDefaultBackgroundColorView()) {
            initBGColorAndPadding();
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        } else {
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
            initBGColorAndPadding();
        }
    }

    public final void adaptSizeChange(BdpWindowSizeUpdate windowSizeUpdate) {
        Boolean boolIsResizeable;
        BdpViewSize adaptSize;
        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
        if (!this.stopAdaptSize && (boolIsResizeable = isResizeable()) != null && (adaptSize = getAdaptSize(windowSizeUpdate, WindowAdapterUtil.getScreenAvailableWidthByResizeable(this, boolIsResizeable.booleanValue()))) != null) {
            doPaddingContent(windowSizeUpdate.getWindowSize().getWidth(), adaptSize.getWidth());
        }
    }

    public final void setAppBackgroundColor(final int i) {
        Boolean boolIsResizeable;
        if (isAutoSizeChangeAdapter() && (boolIsResizeable = isResizeable()) != null) {
            boolIsResizeable.booleanValue();
            final View viewFindViewById = findViewById(backgroundColorViewId());
            if (viewFindViewById != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity$setAppBackgroundColor$1$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        viewFindViewById.setBackgroundColor(i);
                        this.bGColor = i;
                    }
                });
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (getDefaultBackgroundColorView()) {
            initBGColorAndPadding();
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        } else {
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
            initBGColorAndPadding();
        }
    }

    public void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(null);
        if (Intrinsics.areEqual(getEnableListenerConfigChange(), Boolean.FALSE)) {
            registerObserverIfNeed();
        } else {
            if (!Intrinsics.areEqual(getEnableListenerConfigChange(), Boolean.TRUE)) {
                return;
            }
            this.previousOrientation = getResources().getConfiguration().orientation;
            this.previousScreenWidthDp = getResources().getConfiguration().screenWidthDp;
            this.previousScreenHeightDp = getResources().getConfiguration().screenHeightDp;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, newConfig);
        if (Intrinsics.areEqual(getEnableListenerConfigChange(), Boolean.TRUE)) {
            if (newConfig.orientation != this.previousOrientation || newConfig.screenWidthDp != this.previousScreenWidthDp || newConfig.screenHeightDp != this.previousScreenHeightDp) {
                adaptSizeChange(new BdpWindowSizeUpdate(0, new BdpAvailableWindowSize(DevicesUtil.getScreenWidth(this), DevicesUtil.getScreenHeight(this)), null));
                this.previousOrientation = newConfig.orientation;
                this.previousScreenWidthDp = newConfig.screenWidthDp;
                this.previousScreenHeightDp = newConfig.screenHeightDp;
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }

    public BdpViewSize getAdaptSize(BdpWindowSizeUpdate windowSizeUpdate, int i) {
        int i2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            i2 = attributes.height;
        } else {
            i2 = -1;
        }
        return new BdpViewSize(i, i2);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(AppCompatActivity appCompatActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(appCompatActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ui.ba.WindowAdapterActivity", "INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(WindowAdapterActivity windowAdapterActivity, Bundle bundle) {
        String name = windowAdapterActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(windowAdapterActivity.getSupportFragmentManager());
        }
        windowAdapterActivity.com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity__onCreate$___twin___(bundle);
    }

    public final void doPaddingContent(int i, int i2) {
        Boolean boolIsResizeable;
        int iCoerceAtLeast;
        if (isAutoSizeChangeAdapter() && (boolIsResizeable = isResizeable()) != null) {
            boolIsResizeable.booleanValue();
            final View viewFindViewById = findViewById(paddingMarginViewId());
            if (viewFindViewById == null || this.padding == (iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((i - i2) / 2.0d), 0))) {
                return;
            }
            this.padding = iCoerceAtLeast;
            TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity$doPaddingContent$1$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    if (this.this$0.getDefaultBackgroundColorView()) {
                        viewFindViewById.setPadding(this.this$0.getPadding(), 0, this.this$0.getPadding(), 0);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                    if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                        return;
                    }
                    WindowAdapterActivity windowAdapterActivity = this.this$0;
                    View view = viewFindViewById;
                    layoutParams.leftMargin = windowAdapterActivity.getPadding();
                    layoutParams.rightMargin = windowAdapterActivity.getPadding();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getDefaultBackgroundColorView()) {
            initBGColorAndPadding();
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view, layoutParams);
        } else {
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view, layoutParams);
            initBGColorAndPadding();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AppCompatActivity appCompatActivity, View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        C1254810ieK.LIZ(appCompatActivity, appCompatActivity.getWindow().getDecorView());
    }
}
