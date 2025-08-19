package com.tt.miniapp.permission;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC457030HpK;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.route.contextservice.RouterService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DateUtils;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.cpapi.impl.handler.account.helper.GetUserInfoHelper;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.base.ui.FilterDuplicateClickListener;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.permission.AuthorizeConfig;
import com.tt.miniapp.permission.contextservice.manager.PhoneNumberOptimizeAB;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity;
import com.tt.miniapp.permission.subpage.LifeServicePermissionSettingActivity;
import com.tt.miniapp.permission.subpage.microapk.MicroApkSettingActivity;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.AppbrandSwitch;
import com.tt.miniapp.view.SubPageTitleBarKt;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS60S0301000_11;
import kotlin.jvm.internal.ALambdaS78S0301000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PermissionSettingActivity extends TriggerMiniAppOnStopBaseActivity implements CompoundButton.OnCheckedChangeListener {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public AuthorizeConfig authorizeConfig;
    public boolean mHasBindAccountPermission;
    public boolean mHasCacheLifeServicePermission;
    public boolean mHasHostPermission;
    public boolean mHasMicroApkConfig;
    public boolean mHasSystemPermission;
    public TextView mNoPermissionText;
    public ScrollView mScrollView;
    public LinearLayout permissionRoot;
    public ViewGroup rootView;
    public BdpTitleBar titleBar;
    public boolean withSubscription;
    public final Map<Integer, Boolean> mChangeMap = new LinkedHashMap();
    public final Lazy viewHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 635));
    public final Lazy sp$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 634));
    public final Lazy permissionRequester$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 633));
    public final Lazy authorizeManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 632));
    public final boolean isSaas = ((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas();
    public final Lazy openBulletListener$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(583));
    public final Lazy openSchemaListener$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(584));

    public static final class Companion {

        public static final class PermissionData implements Serializable {
            public boolean isGranted;
            public final String permissionName;
            public final String permissionScope;

            public final String getPermissionName() {
                return this.permissionName;
            }

            public final String getPermissionScope() {
                return this.permissionScope;
            }

            public final boolean isGranted() {
                return this.isGranted;
            }

            public final void setGranted(boolean z) {
                this.isGranted = z;
            }

            public PermissionData(String permissionScope, String str, boolean z) {
                Intrinsics.checkNotNullParameter(permissionScope, "permissionScope");
                this.permissionScope = permissionScope;
                this.permissionName = str;
                this.isGranted = z;
            }
        }

        @JvmStatic
        public final Intent genIntent(BdpAppContext appContext, Context context) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PermissionSettingActivity.class);
            intent.putExtra("key_unique_id", appContext.getUniqueId());
            AuthorizeManager authorizeManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager();
            AuthorizeConfig authorizeConfig = new AuthorizeConfig(appContext);
            ArrayList arrayList = new ArrayList();
            for (AuthorizeConfig.PermissionConfig permissionConfig : authorizeConfig.getHostSetting()) {
                String scope = permissionConfig.getScope();
                if (!Intrinsics.areEqual(scope, "lifeService") && !Intrinsics.areEqual(scope, "showDouyinOpenAuth") && !Intrinsics.areEqual(scope, MiniAppPermissions.SUBSCRIBE_MESSAGE.getNameId())) {
                    BdpPermission permissionByScope = authorizeManager.getPermissionByScope(permissionConfig.getScope());
                    if (permissionByScope != null) {
                        if (!Intrinsics.areEqual(permissionConfig.getScope(), MiniAppPermissions.USER_INFO.getPermissionScope()) || !GetUserInfoHelper.INSTANCE.isGetUserInfoNewLogic(appContext)) {
                            if (authorizeManager.hasRequestedBefore(permissionByScope)) {
                                String permissionScope = permissionByScope.getPermissionScope();
                                if (permissionScope == null) {
                                    permissionScope = permissionByScope.getNameId();
                                }
                                arrayList.add(new PermissionData(permissionScope, null, authorizeManager.isGranted(permissionByScope)));
                            }
                        }
                    } else {
                        arrayList.add(new PermissionData(permissionConfig.getScope(), null, true));
                    }
                } else if (((HostInfoService) appContext.getService(HostInfoService.class)).getCacheHostAppUserInfo().isLogin()) {
                    arrayList.add(new PermissionData(permissionConfig.getScope(), null, true));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (AuthorizeConfig.PermissionConfig permissionConfig2 : authorizeConfig.getSystemSetting()) {
                BdpPermission permissionByScope2 = authorizeManager.getPermissionByScope(permissionConfig2.getScope());
                if (permissionByScope2 != null) {
                    if (authorizeManager.hasRequestedBefore(permissionByScope2)) {
                        String permissionScope2 = permissionByScope2.getPermissionScope();
                        if (permissionScope2 == null) {
                            permissionScope2 = permissionByScope2.getNameId();
                        }
                        arrayList2.add(new PermissionData(permissionScope2, null, authorizeManager.isGranted(permissionByScope2)));
                    }
                } else {
                    arrayList2.add(new PermissionData(permissionConfig2.getScope(), null, true));
                }
            }
            ArrayList arrayList3 = new ArrayList();
            List<AuthorizeConfig.PermissionConfig> bindAccountSetting = authorizeConfig.getBindAccountSetting();
            if (bindAccountSetting != null) {
                for (AuthorizeConfig.PermissionConfig permissionConfig3 : bindAccountSetting) {
                    if (Intrinsics.areEqual(permissionConfig3.getScope(), "imAuthMessage")) {
                        if (((HostInfoService) appContext.getService(HostInfoService.class)).getCacheHostAppUserInfo().isLogin()) {
                            arrayList3.add(new PermissionData(permissionConfig3.getScope(), null, true));
                        }
                    } else {
                        arrayList3.add(new PermissionData(permissionConfig3.getScope(), null, true));
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            List<AuthorizeConfig.PermissionConfig> microApkSetting = authorizeConfig.getMicroApkSetting();
            if (microApkSetting != null) {
                Iterator<T> it = microApkSetting.iterator();
                while (it.hasNext()) {
                    arrayList4.add(new PermissionData(((AuthorizeConfig.PermissionConfig) it.next()).getScope(), null, true));
                }
            }
            intent.putExtra("extra_brand_name", appContext.getAppInfo().getAppName());
            intent.putExtra("extra_host_permission_list", arrayList);
            intent.putExtra("extra_system_permission_list", arrayList2);
            intent.putExtra("extra_bind_account_list", arrayList3);
            intent.putExtra("extra_micro_apk_list", arrayList4);
            intent.putExtra("ma_callerProcessIdentify", ProcessUtils.getProcessIdentify());
            return intent;
        }
    }

    @JvmStatic
    public static final Intent genIntent(BdpAppContext bdpAppContext, Context context) {
        return Companion.genIntent(bdpAppContext, context);
    }

    public boolean com_tt_miniapp_permission_PermissionSettingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_permission_PermissionSettingActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_permission_PermissionSettingActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_permission_PermissionSettingActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_permission_PermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    private final AuthorizeManager getAuthorizeManager() {
        return (AuthorizeManager) this.authorizeManager$delegate.getValue();
    }

    private final PermissionRequester getPermissionRequester() {
        return (PermissionRequester) this.permissionRequester$delegate.getValue();
    }

    public final PermissionSettingActivity$openBulletListener$2$1 getOpenBulletListener() {
        return (PermissionSettingActivity$openBulletListener$2$1) this.openBulletListener$delegate.getValue();
    }

    public final PermissionSettingActivity$openSchemaListener$2$1 getOpenSchemaListener() {
        return (PermissionSettingActivity$openSchemaListener$2$1) this.openSchemaListener$delegate.getValue();
    }

    public final SharedPreferences getSp() {
        return (SharedPreferences) this.sp$delegate.getValue();
    }

    public final PermissionViewHelper getViewHelper() {
        return (PermissionViewHelper) this.viewHelper$delegate.getValue();
    }

    private final void initTitleBar() {
        String string = getString(R.string.__res_0x7f115ab9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_settings)");
        this.titleBar = SubPageTitleBarKt.initSubPageTitleBar(this, string, new ALambdaS895S0100000_11(this, 139));
        ViewGroup viewGroup = this.rootView;
        BdpTitleBar bdpTitleBar = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        BdpTitleBar bdpTitleBar2 = this.titleBar;
        if (bdpTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            bdpTitleBar = bdpTitleBar2;
        }
        viewGroup.addView(bdpTitleBar.getRootView(), 0);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public void finish() {
        if (!this.mChangeMap.isEmpty()) {
            Intent intent = getIntent();
            Map<Integer, Boolean> map = this.mChangeMap;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("extra_change_permission_map", (Serializable) map);
            setResult(51, getIntent());
        }
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
        ViewGroup viewGroup = this.rootView;
        BdpTitleBar bdpTitleBar = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        BdpTitleBar bdpTitleBar2 = this.titleBar;
        if (bdpTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            bdpTitleBar2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bdpTitleBar2.getRootView());
        String string = getString(R.string.__res_0x7f115ab9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_settings)");
        this.titleBar = SubPageTitleBarKt.initSubPageTitleBar(this, string, new ALambdaS895S0100000_11(this, 140));
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        BdpTitleBar bdpTitleBar3 = this.titleBar;
        if (bdpTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            bdpTitleBar = bdpTitleBar3;
        }
        viewGroup2.addView(bdpTitleBar.getRootView(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.widget.ScrollView] */
    public final void updatePermissionView() {
        TextView textView = null;
        if (!this.mHasHostPermission && !this.mHasSystemPermission && !this.mHasBindAccountPermission && !this.mHasMicroApkConfig) {
            BdpLogger.i("PermissionSettingActivity", "no permission");
            TextView textView2 = this.mNoPermissionText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
                textView2 = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView2, 0);
            ScrollView scrollView = this.mScrollView;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
                scrollView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(scrollView, 8);
            TextView textView3 = this.mNoPermissionText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
            } else {
                textView = textView3;
            }
            textView.setText(getString(R.string.__res_0x7f115957, getIntent().getStringExtra("extra_brand_name")));
            return;
        }
        BdpLogger.i("PermissionSettingActivity", "has permission");
        TextView textView4 = this.mNoPermissionText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
            textView4 = null;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView4, 8);
        ?? r0 = this.mScrollView;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
        } else {
            textView = r0;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView, 0);
    }

    private final void showPermissionAccessRecordButton() {
        if (!((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).supportBullet()) {
            return;
        }
        BdpLogger.d("PermissionSettingActivity", "show permission access record");
        ScrollView scrollView = this.mScrollView;
        LinearLayout linearLayout = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
            scrollView = null;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(scrollView, 0);
        TextView textView = this.mNoPermissionText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
            textView = null;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView, 8);
        PermissionViewHelper viewHelper = getViewHelper();
        LinearLayout linearLayout2 = this.permissionRoot;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            linearLayout2 = null;
        }
        LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout2, null);
        View viewCreatePermissionView = getViewHelper().createPermissionView(linearLayoutCreateGroupView, R.layout.__res_0x7f0d251f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreatePermissionView, R.id.s_s)).setText(R.string.__res_0x7f115a57);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreatePermissionView, new FilterDuplicateClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.showPermissionAccessRecordButton.1
            @Override // com.tt.miniapp.base.ui.FilterDuplicateClickListener
            public void handleClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                BdpAppContext bdpAppContext = PermissionSettingActivity.this.appContext;
                BdpAppContext bdpAppContext2 = null;
                if (bdpAppContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    bdpAppContext = null;
                }
                bdpBulletService.openMiniAppDynamicContainer(bdpAppContext, new StartUpParam("show_permission_access_record", ContainerType.LYNX_PAGE.getValue(), null, PermissionSettingActivity.this.appendQueriesToAccessRecordSchema(AuthorizeConfig.Companion.getAccessRecordSchema()), null, null, false), PermissionSettingActivity.this.getOpenBulletListener());
                BdpAppContext bdpAppContext3 = PermissionSettingActivity.this.appContext;
                if (bdpAppContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                } else {
                    bdpAppContext2 = bdpAppContext3;
                }
                EventHelper.mpPermissionAccessRecordClick(bdpAppContext2);
            }
        });
        LinearLayout linearLayout3 = this.permissionRoot;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.addView(linearLayoutCreateGroupView);
        ViewGroup.LayoutParams layoutParams = linearLayoutCreateGroupView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void showPhoneNumberManageButton() {
        if (this.isSaas) {
            return;
        }
        BdpLogger.d("PermissionSettingActivity", "show phone number manage");
        ScrollView scrollView = this.mScrollView;
        LinearLayout linearLayout = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
            scrollView = null;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(scrollView, 0);
        TextView textView = this.mNoPermissionText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
            textView = null;
        }
        com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView, 8);
        PermissionViewHelper viewHelper = getViewHelper();
        LinearLayout linearLayout2 = this.permissionRoot;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            linearLayout2 = null;
        }
        LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout2, null);
        View viewCreatePermissionView = getViewHelper().createPermissionView(linearLayoutCreateGroupView, R.layout.__res_0x7f0d251f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCreatePermissionView, R.id.s_s)).setText(R.string.__res_0x7f115a6d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreatePermissionView, new FilterDuplicateClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.showPhoneNumberManageButton.1
            @Override // com.tt.miniapp.base.ui.FilterDuplicateClickListener
            public void handleClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                BdpAppContext bdpAppContext = PermissionSettingActivity.this.appContext;
                BdpAppContext bdpAppContext2 = null;
                if (bdpAppContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    bdpAppContext = null;
                }
                String value = ContainerType.LYNX_PAGE.getValue();
                PhoneNumberAuthHelper phoneNumberAuthHelper = PhoneNumberAuthHelper.INSTANCE;
                BdpAppContext bdpAppContext3 = PermissionSettingActivity.this.appContext;
                if (bdpAppContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    bdpAppContext3 = null;
                }
                bdpBulletService.openMiniAppDynamicContainer(bdpAppContext, new StartUpParam("show_phone_number_manage", value, null, phoneNumberAuthHelper.buildManagePhonePageSchema(bdpAppContext3, null), null, null, false), PermissionSettingActivity.this.getOpenBulletListener());
                BdpAppContext bdpAppContext4 = PermissionSettingActivity.this.appContext;
                if (bdpAppContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                } else {
                    bdpAppContext2 = bdpAppContext4;
                }
                EventHelper.mpPermissionAccessRecordClick(bdpAppContext2);
            }
        });
        LinearLayout linearLayout3 = this.permissionRoot;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.addView(linearLayoutCreateGroupView);
        ViewGroup.LayoutParams layoutParams = linearLayoutCreateGroupView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    private final void initView() {
        List<Companion.PermissionData> listEmptyList;
        List<Companion.PermissionData> listEmptyList2;
        List<Companion.PermissionData> listEmptyList3;
        List<Companion.PermissionData> listEmptyList4;
        this.withSubscription = getIntent().getBooleanExtra("extra_with_subscription", false);
        ViewGroup viewGroup = this.rootView;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.no2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.…oapp_m_permission_scroll)");
        this.mScrollView = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.nod);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.…oapp_m_no_permission_tip)");
        this.mNoPermissionText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup4 = this.rootView;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup2 = viewGroup4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.q34);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "rootView.findViewById(R.…m_layout_permission_root)");
        this.permissionRoot = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        try {
            listEmptyList = (List) getIntent().getSerializableExtra("extra_host_permission_list");
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity", "inv", "java/lang/ClassCastException", ProfileManager.VERSION);
            BdpLogger.d("PermissionSettingActivity", "cast host permission list fail");
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            listEmptyList2 = (List) getIntent().getSerializableExtra("extra_system_permission_list");
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (ClassCastException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.per.PermissionSettingActivity", "inv", "java/lang/ClassCastException", ProfileManager.VERSION);
            BdpLogger.d("PermissionSettingActivity", "cast system permission list fail");
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            listEmptyList3 = (List) getIntent().getSerializableExtra("extra_bind_account_list");
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (ClassCastException e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.per.PermissionSettingActivity", "inv", "java/lang/ClassCastException", ProfileManager.VERSION);
            BdpLogger.d("PermissionSettingActivity", "cast bindAccountList list fail");
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            listEmptyList4 = (List) getIntent().getSerializableExtra("extra_micro_apk_list");
            if (listEmptyList4 == null) {
                listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (ClassCastException e4) {
            CatcherTrace.reportThrowable(e4, "c.tt.m.per.PermissionSettingActivity", "inv", "java/lang/ClassCastException", ProfileManager.VERSION);
            BdpLogger.d("PermissionSettingActivity", "cast bindAccountList list fail");
            listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
        }
        showHostPermissionGroup(listEmptyList);
        showSystemPermissionGroup(listEmptyList2);
        showBindAccountGroup(listEmptyList3);
        showMicroApkGroup(listEmptyList4);
        showPermissionAccessRecordButton();
        if (PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnIO();
            Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(this, 598));
            map.runOnMain();
            map.map(new ALambdaS948S0100000_11(this, 599)).start();
        }
        updatePermissionView();
    }

    public static void com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PermissionSettingActivity permissionSettingActivity) {
        com_tt_miniapp_permission_PermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(permissionSettingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(permissionSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.PermissionSettingActivity", "com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PermissionSettingActivity permissionSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(permissionSettingActivity);
        permissionSettingActivity.com_tt_miniapp_permission_PermissionSettingActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PermissionSettingActivity permissionSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(permissionSettingActivity);
        permissionSettingActivity.com_tt_miniapp_permission_PermissionSettingActivity__onStart$___twin___();
    }

    private final Class<?> parseSubPageActivity(String str) {
        if (Intrinsics.areEqual(str, "lifeService")) {
            return LifeServicePermissionSettingActivity.class;
        }
        if (Intrinsics.areEqual(str, "microApk")) {
            return MicroApkSettingActivity.class;
        }
        return BaseSubPermissionSettingActivity.class;
    }

    public static void com_tt_miniapp_permission_PermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PermissionSettingActivity permissionSettingActivity) {
        permissionSettingActivity.com_tt_miniapp_permission_PermissionSettingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(permissionSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.per.PermissionSettingActivity", "com_tt_miniapp_permission_PermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private final void convertPermissionIdToScopeName(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Object objRemove = jSONObject.remove("permissionId");
            Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type kotlin.Int");
            jSONObject.put("scopeName", getPermissionNameById(((Integer) objRemove).intValue()));
        }
    }

    private final String getPermissionNameById(int i) {
        BdpPermission permissionById = getAuthorizeManager().getPermissionById(i);
        if (permissionById == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permissionId[");
            sb.append(i);
            sb.append("] match no permission");
            BdpLogger.e("PermissionSettingActivity", StringBuilderCache.release(sb));
            return "";
        }
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        return permissionById.getPermissionName(bdpAppContext.getApplicationContext());
    }

    private final void showMicroApkGroup(final List<Companion.PermissionData> list) {
        if (this.isSaas) {
            return;
        }
        if (list.isEmpty()) {
            BdpLogger.d("PermissionSettingActivity", "showMicroApkGroup microApkList.isEmpty()");
            return;
        }
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        ApkRequest.LIZ(bdpAppContext, new InterfaceC457030HpK() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.showMicroApkGroup.1
            @Override // X.InterfaceC457030HpK
            public void onResult(String packageName) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(PermissionSettingActivity.this.getPackageManager(), packageName, 0) != null) {
                        BdpPool.runOnMain(new ALambdaS536S0200000_11((List) list, (List<Companion.PermissionData>) PermissionSettingActivity.this, (PermissionSettingActivity) 141));
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$showMicroApkGroup$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                }
                BdpLogger.d("PermissionSettingActivity", "showMicroApkGroup pInfo == null");
            }
        });
    }

    public final String appendQueriesToAccessRecordSchema(String str) throws JSONException {
        JSONArray appPermissionAccessRecords$default = AuthorizeManager.getAppPermissionAccessRecords$default(getAuthorizeManager(), null, false, 3, null);
        convertPermissionIdToScopeName(appPermissionAccessRecords$default);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("access records: ");
        sb.append(appPermissionAccessRecords$default);
        BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("permissionRecord", appPermissionAccessRecords$default);
        jSONObject.put("maxDuration", AuthorizeConfig.Companion.getAccessRecordMaxDuration());
        jSONObject.put("hasAMPM", DateUtils.isAmPm(this) ? 1 : 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&ironman_bullet_extra=");
        sb2.append(jSONObject);
        return StringBuilderCache.release(sb2);
    }

    public void com_tt_miniapp_permission_PermissionSettingActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            finish();
            return;
        }
        this.appContext = bdpAppContext;
        this.authorizeConfig = new AuthorizeConfig(bdpAppContext);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b9);
        View viewFindViewById = findViewById(R.id.phw);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        this.rootView = (ViewGroup) viewFindViewById;
        getViewHelper().initWindow();
        initTitleBar();
        initView();
    }

    private final void showBindAccountGroup(List<Companion.PermissionData> list) {
        View viewCreatePermissionView;
        if (this.isSaas || list.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBindAccountGroup bindAccountList=");
        sb.append(list);
        BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
        PermissionViewHelper viewHelper = getViewHelper();
        LinearLayout linearLayout = this.permissionRoot;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            linearLayout = null;
        }
        LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout, getString(R.string.__res_0x7f115953, getIntent().getStringExtra("extra_brand_name")));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Companion.PermissionData permissionData = (Companion.PermissionData) obj;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindAccountList scope=");
            sb2.append(permissionData.getPermissionScope());
            sb2.append(" index=");
            sb2.append(i);
            BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb2));
            if (Intrinsics.areEqual(permissionData.getPermissionScope(), "imAuthMessage")) {
                viewCreatePermissionView = createImAuthMessageView(linearLayoutCreateGroupView, permissionData);
            } else {
                viewCreatePermissionView = createPermissionView(linearLayoutCreateGroupView, permissionData);
            }
            if (viewCreatePermissionView != null) {
                this.mHasBindAccountPermission = true;
                addPermissionViewWithPriority(linearLayoutCreateGroupView, viewCreatePermissionView, i);
            }
            i = i2;
        }
        if (this.mHasBindAccountPermission) {
            LinearLayout linearLayout3 = this.permissionRoot;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.addView(linearLayoutCreateGroupView);
        }
        updatePermissionView();
    }

    private final void showSystemPermissionGroup(List<Companion.PermissionData> list) {
        if (!list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show system permission, size = ");
            sb.append(list.size());
            BdpLogger.i("PermissionSettingActivity", StringBuilderCache.release(sb));
            ScrollView scrollView = this.mScrollView;
            LinearLayout linearLayout = null;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
                scrollView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(scrollView, 0);
            TextView textView = this.mNoPermissionText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
                textView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView, 8);
            PermissionViewHelper viewHelper = getViewHelper();
            LinearLayout linearLayout2 = this.permissionRoot;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                linearLayout2 = null;
            }
            LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout2, getString(R.string.__res_0x7f115afb, getIntent().getStringExtra("extra_brand_name")));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Companion.PermissionData permissionData = (Companion.PermissionData) obj;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("systemPermissionList scope=");
                sb2.append(permissionData.getPermissionScope());
                sb2.append(" index=");
                sb2.append(i);
                BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb2));
                View viewCreatePermissionView = createPermissionView(linearLayoutCreateGroupView, permissionData);
                if (viewCreatePermissionView != null) {
                    this.mHasSystemPermission = true;
                    addPermissionViewWithPriority(linearLayoutCreateGroupView, viewCreatePermissionView, i);
                }
                i = i2;
            }
            if (this.mHasSystemPermission) {
                LinearLayout linearLayout3 = this.permissionRoot;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                } else {
                    linearLayout = linearLayout3;
                }
                linearLayout.addView(linearLayoutCreateGroupView);
            }
        }
    }

    private final void showHostPermissionGroup(List<Companion.PermissionData> list) {
        View viewCreatePermissionView;
        if (!this.isSaas && (!list.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show host permission, size:");
            sb.append(list.size());
            BdpLogger.i("PermissionSettingActivity", StringBuilderCache.release(sb));
            ScrollView scrollView = this.mScrollView;
            LinearLayout linearLayout = null;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
                scrollView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(scrollView, 0);
            TextView textView = this.mNoPermissionText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoPermissionText");
                textView = null;
            }
            com.bytedance.bdp.bdpbase.util.UIUtils.setViewVisibility(textView, 8);
            String applicationName = PackageUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
            PermissionViewHelper viewHelper = getViewHelper();
            LinearLayout linearLayout2 = this.permissionRoot;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                linearLayout2 = null;
            }
            LinearLayout linearLayoutCreateGroupView = viewHelper.createGroupView(linearLayout2, getString(R.string.__res_0x7f11594f, getIntent().getStringExtra("extra_brand_name"), applicationName));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Companion.PermissionData permissionData = (Companion.PermissionData) obj;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hostPermissionList scope=");
                sb2.append(permissionData.getPermissionScope());
                sb2.append(" index=");
                sb2.append(i);
                BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb2));
                String permissionScope = permissionData.getPermissionScope();
                if (Intrinsics.areEqual(permissionScope, MiniAppPermissions.SUBSCRIBE_MESSAGE.getNameId())) {
                    viewCreatePermissionView = createSubscribeMsgView(linearLayoutCreateGroupView, permissionData, i);
                } else if (Intrinsics.areEqual(permissionScope, "lifeService")) {
                    viewCreatePermissionView = createLifeServicePermissionView(linearLayoutCreateGroupView, permissionData, i);
                } else if (Intrinsics.areEqual(permissionScope, "showDouyinOpenAuth")) {
                    viewCreatePermissionView = createShowDouyinOpenAuthView(linearLayoutCreateGroupView, permissionData, i);
                } else {
                    viewCreatePermissionView = createPermissionView(linearLayoutCreateGroupView, permissionData);
                }
                if (viewCreatePermissionView != null) {
                    this.mHasHostPermission = true;
                    addPermissionViewWithPriority(linearLayoutCreateGroupView, viewCreatePermissionView, i);
                }
                i = i2;
            }
            if (this.mHasHostPermission) {
                LinearLayout linearLayout3 = this.permissionRoot;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionRoot");
                } else {
                    linearLayout = linearLayout3;
                }
                linearLayout.addView(linearLayoutCreateGroupView);
            }
        }
    }

    private final View createImAuthMessageView(LinearLayout linearLayout, final Companion.PermissionData permissionData) {
        View viewCreatePermissionView = createPermissionView(linearLayout, permissionData);
        if (viewCreatePermissionView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreatePermissionView, new View.OnClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.createImAuthMessageView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1__onClick$___twin___(View view) {
                    String schema;
                    AuthorizeConfig.SubPagePermissionConfig subPage;
                    try {
                        AuthorizeConfig authorizeConfig = PermissionSettingActivity.this.authorizeConfig;
                        BdpAppContext bdpAppContext = null;
                        if (authorizeConfig == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("authorizeConfig");
                            authorizeConfig = null;
                        }
                        AuthorizeConfig.PermissionConfig permissionConfig = authorizeConfig.getPermissionConfig(permissionData.getPermissionScope());
                        if (permissionConfig != null && (subPage = permissionConfig.getSubPage()) != null) {
                            schema = subPage.getSchema();
                        } else {
                            schema = null;
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                        BdpAppContext bdpAppContext2 = PermissionSettingActivity.this.appContext;
                        if (bdpAppContext2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                            bdpAppContext2 = null;
                        }
                        Uri uri = builderBuildUpon.appendQueryParameter("client_key", bdpAppContext2.getAppInfo().getAppId()).build();
                        Intrinsics.checkNotNullExpressionValue(uri, "uri");
                        RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri, true, false);
                        BdpAppContext bdpAppContext3 = PermissionSettingActivity.this.appContext;
                        if (bdpAppContext3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        } else {
                            bdpAppContext = bdpAppContext3;
                        }
                        ((RouterService) bdpAppContext.getService(RouterService.class)).openSchema(openSchemaEntity, PermissionSettingActivity.this.getOpenSchemaListener());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createImAuthMessageView$1", "com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("PermissionSettingActivity", e);
                    }
                }

                public static void com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createImAuthMessageView$1", "com_tt_miniapp_permission_PermissionSettingActivity$createImAuthMessageView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return viewCreatePermissionView;
    }

    public static void com_tt_miniapp_permission_PermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(PermissionSettingActivity permissionSettingActivity, Bundle bundle) {
        String name = permissionSettingActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(permissionSettingActivity.getSupportFragmentManager());
        }
        permissionSettingActivity.com_tt_miniapp_permission_PermissionSettingActivity__onCreate$___twin___(bundle);
    }

    private final int findPermissionViewIndex(LinearLayout linearLayout, int i) {
        int iIntValue;
        Integer num;
        int i2 = 0;
        if (linearLayout.getChildCount() == 0) {
            return 0;
        }
        int childCount = linearLayout.getChildCount();
        if (childCount >= 0) {
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2);
                Object tag = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                }
                if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                if (iIntValue > i) {
                    return i2;
                }
                if (i2 == childCount) {
                    break;
                }
                i2++;
            }
        }
        return linearLayout.getChildCount();
    }

    private final void updateJointAuthState(int i, boolean z) {
        if (i != 10 && i != 11 && i != 16 && i != 26) {
            return;
        }
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        ((JointAuthorizeService) bdpAppContext.getService(JointAuthorizeService.class)).authorizeJointAuth(z);
    }

    private final void reportInteractGamePermissionResult(int i, boolean z) {
        String str;
        BdpAppContext bdpAppContext = this.appContext;
        BdpAppContext bdpAppContext2 = null;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        AuthorizeEventManager authorizeEventManager = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeEventManager();
        BdpAppContext bdpAppContext3 = this.appContext;
        if (bdpAppContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            bdpAppContext2 = bdpAppContext3;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_little_game_authority_setting", bdpAppContext2.getAppInfo());
        builder.kv("certification_mode", "user_info");
        builder.kv("button_clicked", authorizeEventManager.getEventAuthTypeByPermissionId(i));
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        builder.kv("status", str);
        builder.build().flush();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Object tag;
        String string;
        BdpPermission permissionByScope;
        if (compoundButton != null && (tag = compoundButton.getTag()) != null && (string = tag.toString()) != null && (permissionByScope = getAuthorizeManager().getPermissionByScope(string)) != null) {
            int permissionId = permissionByScope.getPermissionId();
            this.mChangeMap.put(Integer.valueOf(permissionId), Boolean.valueOf(z));
            reportInteractGamePermissionResult(permissionId, z);
            updateJointAuthState(permissionId, z);
            if (z) {
                return;
            }
            BdpAppContext bdpAppContext = null;
            if (permissionId == MiniAppPermissions.CAMERA.getPermissionId()) {
                BdpAppContext bdpAppContext2 = this.appContext;
                if (bdpAppContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    bdpAppContext2 = null;
                }
                ((MiniAppRtcService) bdpAppContext2.getService(MiniAppRtcService.class)).onPermissionClose(true, false);
            }
            if (permissionId == MiniAppPermissions.RECORD_AUDIO.getPermissionId()) {
                BdpAppContext bdpAppContext3 = this.appContext;
                if (bdpAppContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                } else {
                    bdpAppContext = bdpAppContext3;
                }
                ((MiniAppRtcService) bdpAppContext.getService(MiniAppRtcService.class)).onPermissionClose(false, true);
            }
        }
    }

    public final View createPermissionView(LinearLayout linearLayout, final Companion.PermissionData permissionData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create permission view, scope:");
        sb.append(permissionData.getPermissionScope());
        BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb));
        AuthorizeConfig authorizeConfig = this.authorizeConfig;
        if (authorizeConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorizeConfig");
            authorizeConfig = null;
        }
        AuthorizeConfig.PermissionConfig permissionConfig = authorizeConfig.getPermissionConfig(permissionData.getPermissionScope());
        if (permissionConfig != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create permission:");
            sb2.append(permissionData.getPermissionScope());
            sb2.append(", permission config:");
            sb2.append(permissionConfig);
            BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb2));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d24ea, linearLayout, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "layoutInflater.inflate(R…on_item_new, root, false)");
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nn__res_0x7f0a5bbb)).setText(permissionConfig.getName());
            String description = permissionConfig.getDescription();
            if ((!StringsKt__StringsKt.isBlank(description)) && description != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q2n);
                textView.setText(description);
                textView.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.microapp_m_subpage_arrow)");
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.no3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.m…oapp_m_permission_switch)");
            AppbrandSwitch appbrandSwitch = (AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            final AuthorizeConfig.SubPagePermissionConfig subPage = permissionConfig.getSubPage();
            if (subPage != null) {
                appbrandSwitch.setVisibility(8);
                imageView.setVisibility(0);
                if (true ^ StringsKt__StringsKt.isBlank(subPage.getSchema())) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.createPermissionView.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public final void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3__onClick$___twin___(View view) {
                            boolean zContains$default;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("open schema:");
                            sb3.append(subPage.getSchema());
                            BdpLogger.d("PermissionSettingActivity", StringBuilderCache.release(sb3));
                            Uri uri = Uri.parse(subPage.getSchema());
                            String host = uri.getHost();
                            BdpAppContext bdpAppContext = null;
                            if (host != null) {
                                zContains$default = StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "lynxview", false, 2, (Object) null);
                            } else {
                                zContains$default = false;
                            }
                            if (zContains$default) {
                                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                                BdpAppContext bdpAppContext2 = this.appContext;
                                if (bdpAppContext2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                                } else {
                                    bdpAppContext = bdpAppContext2;
                                }
                                bdpBulletService.openMiniAppDynamicContainer(bdpAppContext, new StartUpParam("permission_setting_activity", ContainerType.LYNX_PAGE.getValue(), null, subPage.getSchema(), null, null, false), this.getOpenBulletListener());
                                return;
                            }
                            RouterService.OpenSchemaEntity openSchemaEntity = new RouterService.OpenSchemaEntity(uri, true, false);
                            BdpAppContext bdpAppContext3 = this.appContext;
                            if (bdpAppContext3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                            } else {
                                bdpAppContext = bdpAppContext3;
                            }
                            ((RouterService) bdpAppContext.getService(RouterService.class)).openSchema(openSchemaEntity, this.getOpenSchemaListener());
                        }

                        public static void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                            } else {
                                OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                                com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                            }
                        }

                        public static void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                            String simpleName;
                            anonymousClass3.com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3__onClick$___twin___(view);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(",2,");
                                    sb3.append(anonymousClass3.toString());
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
                                CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createPermissionView$3", "com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
                final Class<?> subPageActivity = parseSubPageActivity(permissionData.getPermissionScope());
                if (subPageActivity == null) {
                    return null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.permission.PermissionSettingActivity.createPermissionView.4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4__onClick$___twin___(View view) {
                        Intent intent = new Intent(PermissionSettingActivity.this, subPageActivity);
                        BdpAppContext bdpAppContext = PermissionSettingActivity.this.appContext;
                        if (bdpAppContext == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appContext");
                            bdpAppContext = null;
                        }
                        intent.putExtra("key_unique_id", bdpAppContext.getUniqueId());
                        intent.putExtra("scope", permissionData.getPermissionScope());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(PermissionSettingActivity.this, intent);
                        PermissionSettingActivity.this.overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
                    }

                    public static void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                        } else {
                            OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                            com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                        }
                    }

                    public static void com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                        String simpleName;
                        anonymousClass4.com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(",2,");
                                sb3.append(anonymousClass4.toString());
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
                            CatcherTrace.reportThrowable(e, "c.tt.m.per.PermissionSettingActivity$createPermissionView$4", "com_tt_miniapp_permission_PermissionSettingActivity$createPermissionView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            appbrandSwitch.setTag(permissionData.getPermissionScope());
            appbrandSwitch.setChecked(permissionData.isGranted());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, this);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        String permissionName = permissionData.getPermissionName();
        if (permissionName == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d24ea, linearLayout, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "layoutInflater.inflate(R…on_item_new, root, false)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.nn__res_0x7f0a5bbb)).setText(permissionName);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.no3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById(R.id.m…oapp_m_permission_switch)");
        AppbrandSwitch appbrandSwitch2 = (AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        appbrandSwitch2.setTag(permissionData.getPermissionScope());
        appbrandSwitch2.setChecked(permissionData.isGranted());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch2, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    private final View createShowDouyinOpenAuthView(LinearLayout linearLayout, Companion.PermissionData permissionData, int i) {
        BdpPool.runOnAsyncIfMain(new ALambdaS60S0301000_11(this, linearLayout, permissionData, i, 3));
        return null;
    }

    public static boolean com_tt_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PermissionSettingActivity permissionSettingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), permissionSettingActivity.getClass().getName(), null);
        }
        return permissionSettingActivity.com_tt_miniapp_permission_PermissionSettingActivity__onKeyDown$___twin___(i, keyEvent);
    }

    private final View createSubscribeMsgView(final LinearLayout linearLayout, final Companion.PermissionData permissionData, final int i) {
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            bdpAppContext = null;
        }
        final MiniAppSubscribeMessageService miniAppSubscribeMessageService = (MiniAppSubscribeMessageService) bdpAppContext.getService(MiniAppSubscribeMessageService.class);
        if (miniAppSubscribeMessageService.hasInitSubscribeMessageCache()) {
            if (!miniAppSubscribeMessageService.hasSubscribeMessageCache()) {
                return null;
            }
            return createPermissionView(linearLayout, permissionData);
        }
        BdpPool.runOnAsyncIfMain(new Function0<Unit>() { // from class: com.tt.miniapp.permission.PermissionSettingActivity$createSubscribeMsgView$view$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                miniAppSubscribeMessageService.initSubscribeMessageCache();
                if (miniAppSubscribeMessageService.hasSubscribeMessageCache()) {
                    BdpPool.postMain(new ALambdaS60S0301000_11(this, linearLayout, permissionData, i, 4));
                }
                return Unit.INSTANCE;
            }
        });
        return null;
    }

    private final void updateLifeServicePermissionViewAsync(LinearLayout linearLayout, Companion.PermissionData permissionData, int i) {
        BdpLogger.d("PermissionSettingActivity", "update life service permission view");
        getPermissionRequester().requestQueryLiveAddressAuth().map(new ALambdaS78S0301000_11(this, linearLayout, permissionData, i, 3)).start();
    }

    private final View createLifeServicePermissionView(LinearLayout linearLayout, Companion.PermissionData permissionData, int i) {
        List<AuthorizeConfig.SubPermissionConfig> subPermission;
        updateLifeServicePermissionViewAsync(linearLayout, permissionData, i);
        AuthorizeConfig authorizeConfig = this.authorizeConfig;
        if (authorizeConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authorizeConfig");
            authorizeConfig = null;
        }
        AuthorizeConfig.SubPagePermissionConfig subPagePermissionConfig = authorizeConfig.getSubPagePermissionConfig(permissionData.getPermissionScope());
        if (subPagePermissionConfig != null && (subPermission = subPagePermissionConfig.getSubPermission()) != null && (!(subPermission instanceof Collection) || !subPermission.isEmpty())) {
            for (AuthorizeConfig.SubPermissionConfig subPermissionConfig : subPermission) {
                SharedPreferences sp = getSp();
                if (sp != null && sp.contains(subPermissionConfig.getScope())) {
                    this.mHasCacheLifeServicePermission = true;
                    return createPermissionView(linearLayout, permissionData);
                }
            }
        }
        return null;
    }

    public final void addPermissionViewWithPriority(LinearLayout linearLayout, View view, int i) {
        Object tag;
        LinearLayout permissions = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.q59);
        Intrinsics.checkNotNullExpressionValue(permissions, "permissions");
        int iFindPermissionViewIndex = findPermissionViewIndex(permissions, i);
        view.setTag(Integer.valueOf(i));
        int childCount = permissions.getChildCount();
        if (iFindPermissionViewIndex == 0 && childCount > 0) {
            View viewCreateDividerView = getViewHelper().createDividerView();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(permissions, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
            } else {
                tag = null;
            }
            viewCreateDividerView.setTag(tag);
            permissions.addView(viewCreateDividerView, iFindPermissionViewIndex);
        }
        permissions.addView(view, iFindPermissionViewIndex);
        if (iFindPermissionViewIndex != 0) {
            View viewCreateDividerView2 = getViewHelper().createDividerView();
            viewCreateDividerView2.setTag(Integer.valueOf(i));
            permissions.addView(viewCreateDividerView2, iFindPermissionViewIndex);
        }
    }
}
