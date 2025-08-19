package com.tt.miniapp.container;

import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.view.IMiniAppContainerView;
import com.tt.miniapp.view.NewMiniAppContainerView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class MiniAppTranslucentActivity extends MiniAppBaseContainerActivity {
    public NewMiniAppContainerView mMiniAppContainerView;
    public final IMiniAppContainerView.ICallback mMiniAppContainerViewCallback = new IMiniAppContainerView.ICallback() { // from class: com.tt.miniapp.container.MiniAppTranslucentActivity$mMiniAppContainerViewCallback$1
        @Override // com.tt.miniapp.view.IMiniAppContainerView.ICallback
        public final void finish(int i, int i2) throws JSONException {
            this.this$0.moveBackOrFinish(i, i2);
        }
    };

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public int backgroundColorViewId() {
        return R.id.q5q;
    }

    public void com_tt_miniapp_container_MiniAppTranslucentActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public boolean isInHostStack() {
        return false;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_container_MiniAppTranslucentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public int paddingMarginViewId() {
        return R.id.nn__res_0x7f0a5bba;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public void unbindContextAndRest() {
        super.unbindContextAndRest();
        this.mMiniAppContainerView = null;
    }

    private final NewMiniAppContainerView createContainerView() {
        MiniAppContext appContext = getAppContext();
        if (appContext != null) {
            return new NewMiniAppContainerView(appContext);
        }
        return null;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        NewMiniAppContainerView newMiniAppContainerView = this.mMiniAppContainerView;
        if (newMiniAppContainerView != null) {
            newMiniAppContainerView.setCallback(null);
        }
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public void overrideActivityExitAnimation() {
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            super.overrideActivityExitAnimation();
        } else if (((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            ActivityUtil.changeToSilentHideActivityAnimation(this);
        } else {
            super.overrideActivityExitAnimation();
        }
    }

    public static void com_tt_miniapp_container_MiniAppTranslucentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppTranslucentActivity miniAppTranslucentActivity) {
        miniAppTranslucentActivity.com_tt_miniapp_container_MiniAppTranslucentActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppTranslucentActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.con.MiniAppTranslucentActivity", "com_tt_miniapp_container_MiniAppTranslucentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public void doResume(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        super.doResume(appContext);
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).adaptHostWindowResume();
        NewMiniAppContainerView newMiniAppContainerView = this.mMiniAppContainerView;
        if (newMiniAppContainerView != null) {
            newMiniAppContainerView.resetState();
        }
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public ViewGroup onCreateContentView(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        MiniAppView miniAppView = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getMiniAppView();
        miniAppView.setBackgroundColor(0);
        if (this.mMiniAppContainerView == null) {
            this.mMiniAppContainerView = createContainerView();
        }
        NewMiniAppContainerView newMiniAppContainerView = this.mMiniAppContainerView;
        if (newMiniAppContainerView != null) {
            ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).addMiniAppViewToContainer(newMiniAppContainerView, new ViewGroup.LayoutParams(-1, -1));
            return newMiniAppContainerView;
        }
        return miniAppView;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity
    public void moveBackOrFinish(int i) throws JSONException {
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        boolean zIsSilentClose = ActivityExitHelper.INSTANCE.isSilentClose(i);
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        if (!zIsSilentClose && i != 5 && zIsLaunchWithFloatStyle) {
            if (((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).isFloatState()) {
                ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).screenStateChange(4);
            } else {
                ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).screenStateChange(5);
            }
            NewMiniAppContainerView newMiniAppContainerView = this.mMiniAppContainerView;
            if (newMiniAppContainerView != null) {
                newMiniAppContainerView.showExitAnimation(true, i);
                return;
            }
            return;
        }
        moveBackOrFinish(i, i);
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public void overrideActivityInAnimation(boolean z, boolean z2) {
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            super.overrideActivityInAnimation(z, z2);
            return;
        }
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        if (!z && zIsLaunchWithFloatStyle) {
            if (z2) {
                ActivityUtil.changeToSilentHideActivityAnimation(this);
                NewMiniAppContainerView newMiniAppContainerView = this.mMiniAppContainerView;
                if (newMiniAppContainerView != null) {
                    newMiniAppContainerView.showEnterAnimation();
                    return;
                }
                return;
            }
            super.overrideActivityInAnimation(z, z2);
            return;
        }
        super.overrideActivityInAnimation(z, z2);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public void moveBackOrFinish(int i, int i2) throws JSONException {
        String schema;
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        if (((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                schema = "";
            }
            BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
            if (bdpMiniAppService != null) {
                bdpMiniAppService.dismissLiveWindowView(this, schema, true);
            }
        }
        super.moveBackOrFinish(i, i2);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public void doCreate(Bundle bundle, MiniAppContext appContext, SchemaInfo schemaEntity, LaunchData launchData, boolean z) {
        NewMiniAppContainerView newMiniAppContainerView;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.doCreate(bundle, appContext, schemaEntity, launchData, z);
        MiniAppContext appContext2 = getAppContext();
        if (appContext2 != null && (newMiniAppContainerView = this.mMiniAppContainerView) != null) {
            ((MiniAppStatusService) appContext2.getService(MiniAppStatusService.class)).setMiniAppContainerView(newMiniAppContainerView);
            newMiniAppContainerView.setCallback(this.mMiniAppContainerViewCallback);
        }
    }
}
