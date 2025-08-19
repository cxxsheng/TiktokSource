package com.tt.miniapp.permission.subpage.microapk;

import O.O;
import X.C0J6I;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Application;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelTextTitleBarHeader;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper;
import com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity;
import com.tt.miniapp.view.AppbrandSwitch;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes4.dex */
public final class MicroApkSettingActivity extends BaseSubPermissionSettingActivity {
    public static final Companion Companion = new Companion();
    public ConfigModal currentConfig;
    public ConfigModal originConfig;
    public String scopeTAG = "microApk";
    public int timesMax = 10;
    public String mainSwitchTag = "microApk_mainSwitch";
    public String timesDurationTag = "microApk_times_duration";

    public static final class Companion {
    }

    public boolean com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity, com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public final class ConfigModal {
        public boolean isOff;
        public int times = 1;
        public int duration = 1;

        public final int getDuration() {
            return this.duration;
        }

        public final int getTimes() {
            return this.times;
        }

        public final boolean isOff() {
            return this.isOff;
        }

        public int hashCode() {
            int i;
            if (this.isOff) {
                i = 1231;
            } else {
                i = 1237;
            }
            return i + this.times + this.duration;
        }

        public final ConfigModal copy() {
            ConfigModal configModal = MicroApkSettingActivity.this.new ConfigModal();
            configModal.isOff = this.isOff;
            configModal.times = this.times;
            configModal.duration = this.duration;
            return configModal;
        }

        public final void setDuration(int i) {
            this.duration = i;
        }

        public final void setOff(boolean z) {
            this.isOff = z;
        }

        public final void setTimes(int i) {
            this.times = i;
        }

        public ConfigModal() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ConfigModal)) {
                return false;
            }
            ConfigModal configModal = (ConfigModal) obj;
            if (this.isOff != configModal.isOff || this.times != configModal.times || this.duration != configModal.duration) {
                return false;
            }
            return true;
        }
    }

    private final boolean needUpdate() {
        ConfigModal configModal = this.originConfig;
        if (configModal == null || configModal.equals(this.currentConfig)) {
            return false;
        }
        return true;
    }

    public void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onStop$___twin___() {
        final ConfigModal configModal;
        super.onStop();
        if (needUpdate() && (configModal = this.currentConfig) != null) {
            MicroApkApiHelper.INSTANCE.requestSetProactiveMsgConfig(this.mAppContext, configModal.isOff(), configModal.getTimes(), configModal.getDuration(), new MicroApkApiHelper.MicroApkApiListener() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$onStop$1$1
                @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
                public void success(C0J6I c0j6i) {
                    MicroApkSettingActivity.ConfigModal configModalCopy;
                    MicroApkSettingActivity microApkSettingActivity = this.this$0;
                    MicroApkSettingActivity.ConfigModal configModal2 = microApkSettingActivity.currentConfig;
                    if (configModal2 != null) {
                        configModalCopy = configModal2.copy();
                    } else {
                        configModalCopy = null;
                    }
                    microApkSettingActivity.originConfig = configModalCopy;
                    MicroApkSettingActivity microApkSettingActivity2 = this.this$0;
                    String str = microApkSettingActivity2.timesDurationTag;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(configModal.getTimes());
                    sb.append('_');
                    sb.append(configModal.getDuration());
                    microApkSettingActivity2.recordPermissionStringResult(str, StringBuilderCache.release(sb));
                    MicroApkSettingActivity microApkSettingActivity3 = this.this$0;
                    microApkSettingActivity3.recordPermissionBooleanResult(microApkSettingActivity3.mainSwitchTag, configModal.isOff());
                }

                @Override // com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.MicroApkApiListener
                public void fail(Integer num, String str) {
                    Application applicationContext;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStop, errCode = ");
                    sb.append(num);
                    sb.append(" , message = ");
                    sb.append(str);
                    BdpLogger.e("MicroApkSettingActivity", StringBuilderCache.release(sb));
                    BdpAppContext bdpAppContext = this.this$0.mAppContext;
                    if (bdpAppContext != null && (applicationContext = bdpAppContext.getApplicationContext()) != null) {
                        BdpPool.runOnMain(new ALambdaS536S0200000_11(applicationContext, this.this$0, 144));
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[ADDED_TO_REGION] */
    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initViewData() {
        /*
            r9 = this;
            com.tt.miniapp.permission.AuthorizeConfig$SubPagePermissionConfig r0 = r9.getSubPageConfig()
            if (r0 == 0) goto L12
            com.tt.miniapp.permission.AuthorizeConfig$SubPermissionConfig r0 = r0.getMainSwitch()
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.getScope()
            if (r0 != 0) goto L14
        L12:
            java.lang.String r0 = "microApk"
        L14:
            r9.scopeTAG = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r9.scopeTAG
            r1.append(r0)
            java.lang.String r0 = "_mainSwitch"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.mainSwitchTag = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r9.scopeTAG
            r1.append(r0)
            java.lang.String r0 = "_times_duration"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.timesDurationTag = r0
            r8 = 0
            java.lang.String r0 = r9.mainSwitchTag     // Catch: java.lang.Exception -> L8c
            java.lang.Boolean r2 = r9.getPermissionBooleanResult(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = r9.timesDurationTag     // Catch: java.lang.Exception -> L8f
            java.lang.String r3 = r9.getPermissionStringResult(r0)     // Catch: java.lang.Exception -> L8f
            if (r3 == 0) goto L79
            java.lang.String r0 = "_"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L8f
            r5 = 0
            r7 = 6
            r6 = r5
            java.util.List r1 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L8f
            java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L8f
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L8f
            r0 = 1
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L94
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L94
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L94
            r8 = r6
            goto L7a
        L79:
            r5 = r8
        L7a:
            com.tt.miniapp.permission.AuthorizeConfig$SubPagePermissionConfig r0 = r9.getSubPageConfig()     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getExtra()     // Catch: java.lang.Exception -> L89
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L89
            r9.timesMax = r0     // Catch: java.lang.Exception -> L89
            goto La8
        L89:
            r4 = move-exception
            r6 = r8
            goto L96
        L8c:
            r4 = move-exception
            r6 = r8
            goto L92
        L8f:
            r4 = move-exception
            r6 = r8
            r8 = r2
        L92:
            r5 = r6
            goto L97
        L94:
            r4 = move-exception
            r5 = r8
        L96:
            r8 = r2
        L97:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.per.sub1.mic13.mic14"
            java.lang.String r0 = "invd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 10
            r9.timesMax = r0
            r2 = r8
            r8 = r6
        La8:
            if (r2 == 0) goto Ld4
            if (r8 == 0) goto Ld4
            if (r5 == 0) goto Ld4
            com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$ConfigModal r1 = new com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$ConfigModal
            r1.<init>()
            boolean r0 = r2.booleanValue()
            r1.setOff(r0)
            int r0 = r8.intValue()
            r1.setTimes(r0)
            int r0 = r5.intValue()
            r1.setDuration(r0)
            r9.originConfig = r1
            com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$ConfigModal r0 = r1.copy()
            r9.currentConfig = r0
            r9.initRealView()
            return
        Ld4:
            com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper r2 = com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.mAppContext
            com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$initViewData$3 r0 = new com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity$initViewData$3
            r0.<init>()
            r2.requestGetProactiveMsgConfig(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity.initViewData():void");
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity
    public void setSwitchToggle(AppbrandSwitch appbrandSwitch) {
        Intrinsics.checkNotNullParameter(appbrandSwitch, "switch");
        appbrandSwitch.setToggleInterceptor(new AppbrandSwitch.ToggleInterceptor() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity.setSwitchToggle.1
            @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
            public final boolean intercept() {
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
                boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(hostApplication);
                if (!zIsNetworkAvailable) {
                    BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
                    MicroApkSettingActivity microApkSettingActivity = MicroApkSettingActivity.this;
                    bdpHostBaseUIService.showToast(microApkSettingActivity, microApkSettingActivity.getString(R.string.__res_0x7f115af1), null);
                }
                return !zIsNetworkAvailable;
            }
        });
    }

    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MicroApkSettingActivity microApkSettingActivity) {
        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(microApkSettingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(microApkSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.sub1.mic13.mic14", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MicroApkSettingActivity microApkSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(microApkSettingActivity);
        microApkSettingActivity.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MicroApkSettingActivity microApkSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(microApkSettingActivity);
        microApkSettingActivity.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MicroApkSettingActivity microApkSettingActivity) {
        microApkSettingActivity.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(microApkSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.per.sub1.mic13.mic14", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity
    public Boolean isSwitchOriginChecked(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, this.mainSwitchTag)) {
            ConfigModal configModal = this.originConfig;
            boolean z = false;
            if (configModal != null && !configModal.isOff()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity
    public void initPermissionList(LinearLayout group) throws Throwable {
        Intrinsics.checkNotNullParameter(group, "group");
        View viewCreatePermissionView = createPermissionView(group, "times");
        if (viewCreatePermissionView != null) {
            getViewHelper().addPermissionView(group, viewCreatePermissionView, -1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreatePermissionView, R.id.no3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "timesView.findViewById(R…oapp_m_permission_switch)");
            setSwitchToggle((AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            setMHasPermission(true);
        }
        View viewCreatePermissionView2 = createPermissionView(group, "duration");
        if (viewCreatePermissionView2 != null) {
            getViewHelper().addPermissionView(group, getViewHelper().createDividerView(), -1);
            getViewHelper().addPermissionView(group, viewCreatePermissionView2, -1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreatePermissionView2, R.id.no3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "durationView.findViewByI…oapp_m_permission_switch)");
            setSwitchToggle((AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            setMHasPermission(true);
        }
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity, android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Object tag;
        Object tag2;
        String string;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckedChanged, button:");
        sb.append(compoundButton);
        sb.append(", tag:");
        if (compoundButton != null) {
            tag = compoundButton.getTag();
        } else {
            tag = null;
        }
        sb.append(tag);
        sb.append(", isCheck:");
        sb.append(z);
        int i = 0;
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("MicroApkSettingActivity", objArr);
        if (compoundButton != null && (tag2 = compoundButton.getTag()) != null && (string = tag2.toString()) != null && Intrinsics.areEqual(string, this.mainSwitchTag)) {
            ScrollView mScrollView = getMScrollView();
            if (!z) {
                i = 8;
            }
            mScrollView.setVisibility(i);
            ConfigModal configModal = this.currentConfig;
            if (configModal != null) {
                configModal.setOff(!z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View createPermissionView(ViewGroup viewGroup, final String str) throws Throwable {
        String strRelease;
        int duration;
        String strValueOf;
        int times;
        Integer numValueOf = null;
        if (this.originConfig == null) {
            MicroApkApiHelper.INSTANCE.reportMicroApkApiError(this.mAppContext, "createPermissionView", false, null, "originConfig == null");
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d24ea, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "layoutInflater.inflate(R…on_item_new, root, false)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.microapp_m_name)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7b)).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.…app_m_subpage_arrow_text)");
        final TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView2.setVisibility(0);
        final ArrayList arrayList = new ArrayList();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.IntRef intRef = new Ref.IntRef();
        if (Intrinsics.areEqual(str, "times")) {
            textView.setText(getString(R.string.__res_0x7f115955));
            ConfigModal configModal = this.originConfig;
            if (configModal != null && configModal.getTimes() == 0) {
                strValueOf = "无限制";
            } else {
                ConfigModal configModal2 = this.originConfig;
                if (configModal2 != null) {
                    numValueOf = Integer.valueOf(configModal2.getTimes());
                }
                strValueOf = String.valueOf(numValueOf);
            }
            textView2.setText(strValueOf);
            int i = this.timesMax + 1;
            for (int i2 = 1; i2 < i; i2++) {
                arrayList.add(String.valueOf(i2));
            }
            ConfigModal configModal3 = this.originConfig;
            if (configModal3 != null) {
                times = configModal3.getTimes();
            } else {
                times = 1;
            }
            intRef.element = times - 1;
        } else if (Intrinsics.areEqual(str, "duration")) {
            objectRef.element = "小时";
            textView.setText(getString(R.string.__res_0x7f115954));
            ConfigModal configModal4 = this.originConfig;
            if (configModal4 != null && configModal4.getDuration() == 0) {
                strRelease = "无限制";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                ConfigModal configModal5 = this.originConfig;
                if (configModal5 != null) {
                    numValueOf = Integer.valueOf(configModal5.getDuration());
                }
                sb.append(numValueOf);
                sb.append((String) objectRef.element);
                strRelease = StringBuilderCache.release(sb);
            }
            textView2.setText(strRelease);
            int i3 = 1;
            do {
                arrayList.add(String.valueOf(i3));
                i3++;
            } while (i3 < 25);
            ConfigModal configModal6 = this.originConfig;
            if (configModal6 != null) {
                duration = configModal6.getDuration();
            } else {
                duration = 1;
            }
            intRef.element = duration - 1;
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unbelivable tag:");
            sb2.append(str);
            BdpLogger.i("MicroApkSettingActivity", StringBuilderCache.release(sb2));
        }
        arrayList.add("无限制");
        if (intRef.element == -1) {
            intRef.element = arrayList.size() - 1;
        }
        intRef.element = RangesKt___RangesKt.coerceAtLeast(intRef.element, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity.createPermissionView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
            public final void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1__onClick$___twin___(View view) {
                final DuxPicker duxPicker = new DuxPicker(MicroApkSettingActivity.this, null, false, 30);
                duxPicker.setEntries(arrayList).get(0).setCurrentIndex(intRef.element);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                BasicPanelTextTitleBarHeader basicPanelTextTitleBarHeader = new BasicPanelTextTitleBarHeader(MicroApkSettingActivity.this);
                basicPanelTextTitleBarHeader.getTitleBar().setStartText("取消");
                basicPanelTextTitleBarHeader.getTitleBar().setEndText("确定");
                basicPanelTextTitleBarHeader.setForceSupportSwipeToClose(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelTextTitleBarHeader.getTitleBar().getStartText(), new View.OnClickListener() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity.createPermissionView.1.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public final void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1__onClick$___twin___(View view2) {
                        DialogFragment dialogFragment = objectRef2.element;
                        if (dialogFragment != null) {
                            dialogFragment.dismiss();
                        }
                    }

                    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC04481 viewOnClickListenerC04481, View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC04481, view2);
                        } else {
                            OperateMonitor.onClick(view2, viewOnClickListenerC04481.getClass().getName());
                            com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC04481, view2);
                        }
                    }

                    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC04481 viewOnClickListenerC04481, View view2) {
                        String simpleName;
                        viewOnClickListenerC04481.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(",2,");
                                sb3.append(viewOnClickListenerC04481.toString());
                                sb3.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb3.append(simpleName);
                                sb3.append(',');
                                sb3.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb3.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.per.sub1.mic13.MicroApkSettingActivity$createPermissionView$1$1", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                TextView endText = basicPanelTextTitleBarHeader.getTitleBar().getEndText();
                final TextView textView3 = textView2;
                final Ref.ObjectRef<String> objectRef3 = objectRef;
                final String str2 = str;
                final MicroApkSettingActivity microApkSettingActivity = MicroApkSettingActivity.this;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endText, new View.OnClickListener() { // from class: com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity.createPermissionView.1.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws NumberFormatException {
                        ViewEventTracker.onViewClick(view2);
                        com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public final void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2__onClick$___twin___(View view2) throws NumberFormatException {
                        int i4;
                        ConfigModal configModal7;
                        String currentItem = ((WheelView) CollectionsKt___CollectionsKt.first((List) duxPicker.getWheelViews())).getCurrentItem();
                        if (currentItem != null) {
                            try {
                                i4 = Integer.parseInt(currentItem);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.per.sub1.mic13.MicroApkSettingActivity$createPermissionView$1$2", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                i4 = 0;
                            }
                        } else {
                            i4 = 1;
                        }
                        TextView textView4 = textView3;
                        if (i4 != 0) {
                            new StringBuilder();
                            currentItem = O.C(currentItem, objectRef3.element);
                        }
                        textView4.setText(currentItem);
                        String str3 = str2;
                        if (Intrinsics.areEqual(str3, "times")) {
                            ConfigModal configModal8 = microApkSettingActivity.currentConfig;
                            if (configModal8 != null) {
                                configModal8.setTimes(i4);
                            }
                        } else if (Intrinsics.areEqual(str3, "duration") && (configModal7 = microApkSettingActivity.currentConfig) != null) {
                            configModal7.setDuration(i4);
                        }
                        DialogFragment dialogFragment = objectRef2.element;
                        if (dialogFragment != null) {
                            dialogFragment.dismiss();
                        }
                    }

                    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view2) throws NumberFormatException {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                        } else {
                            OperateMonitor.onClick(view2, anonymousClass2.getClass().getName());
                            com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view2);
                        }
                    }

                    public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view2) throws NumberFormatException {
                        String simpleName;
                        anonymousClass2.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(",2,");
                                sb3.append(anonymousClass2.toString());
                                sb3.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb3.append(simpleName);
                                sb3.append(',');
                                sb3.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb3.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.per.sub1.mic13.MicroApkSettingActivity$createPermissionView$1$2", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.header(basicPanelTextTitleBarHeader);
                builder.content(duxPicker);
                builder.isExpandable(false);
                builder.adaptNavBarColor(true, null);
                builder.backgroundDimEnable(true);
                builder.allowHeaderFloating(false);
                ?? Build = builder.build();
                objectRef2.element = Build;
                Build.show(MicroApkSettingActivity.this.getSupportFragmentManager(), "MicroApkSettingActivity");
            }

            public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(anonymousClass1.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.sub1.mic13.MicroApkSettingActivity$createPermissionView$1", "com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity$createPermissionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static boolean com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MicroApkSettingActivity microApkSettingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), microApkSettingActivity.getClass().getName(), null);
        }
        return microApkSettingActivity.com_tt_miniapp_permission_subpage_microapk_MicroApkSettingActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
