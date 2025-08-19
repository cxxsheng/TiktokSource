package com.minigame.merge.miniapp.permission;

import X.C0JDE;
import X.C0JDG;
import X.C0JDJ;
import X.C0JDO;
import X.C0JDQ;
import X.C0JDV;
import X.C0JEW;
import X.C0JHA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C473260IaP;
import X.C482310Ip0;
import X.C492520JDb;
import X.C492540JDd;
import X.C496360JRv;
import Y.ACListenerS48S0100000_11;
import Y.AObjectS302S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.mime.FormUrlEncodedRequestBody;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.AppbrandSwitch;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PermissionSettingActivity extends C0JHA implements CompoundButton.OnCheckedChangeListener {
    public static final /* synthetic */ int n = 0;
    public BdpAppContext f;
    public TextView i;
    public View j;
    public BdpTitleBarV2 l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8310m;
    public final Map<Integer, Boolean> g = new HashMap();
    public final Map<String, Boolean> h = new HashMap();
    public boolean k = false;

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final View X3() {
        LinearLayout linearLayout = new LinearLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, 1));
        linearLayout.setBackgroundResource(R.color.__res_0x7f061372);
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.leftMargin = (int) C496360JRv.LIZIZ(15.0f);
        view.setBackgroundResource(R.color.__res_0x7f061343);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        linearLayout.addView(view);
        return linearLayout;
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, android.app.Activity
    public final void finish() {
        if (!((HashMap) this.g).isEmpty() || !((HashMap) this.h).isEmpty()) {
            Intent intent = new Intent();
            intent.putExtra("extra_change_permission_map", (Serializable) this.g);
            intent.putExtra("extra_server_permission_map", (Serializable) this.h);
            setResult(51, intent);
        }
        super.finish();
        overridePendingTransition(R.anim.mgl_i_slide_none, C496360JRv.LJIIJ());
    }

    @Override // X.AbstractActivityC494880JMd, com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
    public final void onLanguageChange() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) findViewById(R.id.phw), this.l.getRootView());
        this.l = C0JEW.LIZIZ(this, getString(R.string.__res_0x7f115ab9), new AObjectS302S0100000_11(this, 6));
        ((ViewGroup) findViewById(R.id.phw)).addView(this.l.getRootView(), 0);
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.per.PermissionSettingActivity", "com_minigame_merge_miniapp_permission_PermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.per.PermissionSettingActivity", "com_minigame_merge_miniapp_permission_PermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("key.app.context.unique.id");
        if (stringExtra == null) {
            return;
        }
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(stringExtra);
        this.f = appContextByUniqueId;
        if (appContextByUniqueId == null) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2575);
        Window window = getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        this.j = findViewById(R.id.no2);
        this.i = (TextView) findViewById(R.id.nod);
        TextView textView = (TextView) findViewById(R.id.no4);
        this.l = C0JEW.LIZIZ(this, getString(R.string.__res_0x7f115ab9), new AObjectS302S0100000_11(this, 7));
        ((ViewGroup) findViewById(R.id.phw)).addView(this.l.getRootView(), 0);
        List list = (List) getIntent().getSerializableExtra("extra_permission_list");
        PermissionData permissionData = (PermissionData) getIntent().getSerializableExtra("extra_screen_record");
        PermissionData permissionData2 = (PermissionData) getIntent().getSerializableExtra("extra_subscribe_message");
        textView.setText(getString(R.string.__res_0x7f11595a, getIntent().getStringExtra("extra_brand_name")));
        if ((list == null || list.isEmpty()) && permissionData == null && permissionData2 == null) {
            this.k = true;
            C496360JRv.LJIJJ(this.i, 0);
            C496360JRv.LJIJJ(this.j, 8);
            this.i.setText(getString(R.string.__res_0x7f115957, intent.getStringExtra("extra_brand_name")));
        } else {
            this.k = false;
            C496360JRv.LJIJJ(this.i, 8);
            C496360JRv.LJIJJ(this.j, 0);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.nmt);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            if (permissionData2 != null) {
                W3(layoutInflaterFrom, linearLayout, permissionData2, new C0JDE() { // from class: X.0JDB
                    @Override // X.C0JDE
                    public final View LIZ(LayoutInflater layoutInflater, LinearLayout linearLayout2, PermissionSettingActivity.PermissionData permissionData3) throws Throwable {
                        PermissionSettingActivity permissionSettingActivity = this.LIZ;
                        permissionSettingActivity.getClass();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d25a9, linearLayout2, false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS48S0100000_11(permissionSettingActivity, 38));
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                });
            }
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    PermissionData permissionData3 = (PermissionData) list.get(i);
                    if (permissionData3.permission == MiniGamePermissions.GOLD_COIN_PAY.getPermissionId()) {
                        permissionData3.isLongTip = true;
                        permissionData3.tip = ResUtils.getString(R.string.__res_0x7f11586d);
                        permissionData3.isSinglePermissionGroup = true;
                    }
                    W3(layoutInflaterFrom, linearLayout, permissionData3, new C0JDJ(this));
                }
            }
            if (permissionData != null) {
                permissionData.isLongTip = true;
                permissionData.tip = ResUtils.getString(R.string.__res_0x7f115aab);
                permissionData.isSinglePermissionGroup = true;
                W3(layoutInflaterFrom, linearLayout, permissionData, new C0JDJ(this));
            }
        }
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(true);
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        if (bdpAwemeService != null && bdpAwemeService.isSupportAwemeAuthAbility() && ((UserInfoManager) this.f.getService(UserInfoManager.class)).isLogin()) {
            this.l.setTitleBarLoading(true);
            BdpThreadUtil.runOnWorkIO(new C0JDG(this, new C0JDV(this)));
        }
        ((SubscribeFeedService) this.f.getService(SubscribeFeedService.class)).getSubscribeFeedInfo(new AObjectS302S0100000_11(this, 8));
        ((com.byted.mgl.merge.service.api.aweme.BdpAwemeService) BdpManager.getInst().getService(com.byted.mgl.merge.service.api.aweme.BdpAwemeService.class)).requestServerPermissions(null, this.f.getAppInfo().getAppId(), "setting", new AObjectS302S0100000_11(this, 9));
        BdpAppContext bdpAppContext = this.f;
        int i2 = C482310Ip0.LIZIZ;
        new C473260IaP("mp_privacy_setting_page_show", bdpAppContext, null, null).LIZ();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int iIntValue = ((Integer) compoundButton.getTag()).intValue();
        ((HashMap) this.g).put(Integer.valueOf(iIntValue), Boolean.valueOf(z));
    }

    public static LinearLayout Y3(Context context, ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iLIZIZ = (int) C496360JRv.LIZIZ(16.5f);
        layoutParams.leftMargin = iLIZIZ;
        layoutParams.rightMargin = iLIZIZ;
        layoutParams.bottomMargin = (int) C496360JRv.LIZIZ(20.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setBackground(ResUtils.getDrawable(R.drawable.__res_0x7f0845fe));
        viewGroup.addView(linearLayout);
        return linearLayout;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static Intent genIntent(BdpAppContext bdpAppContext, Context context) {
        Intent intent = new Intent(context, (Class<?>) PermissionSettingActivity.class);
        intent.putExtra("key.app.context.unique.id", bdpAppContext.getUniqueId());
        ArrayList arrayList = new ArrayList();
        AuthorizeManager authorizeManager = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
        for (BdpPermission bdpPermission : authorizeManager.getUserDefinablePermissionList()) {
            if (authorizeManager.hasRequestedBefore(bdpPermission)) {
                arrayList.add(new PermissionData(bdpPermission.getPermissionId(), bdpPermission.getPermissionName(context), authorizeManager.isGranted(bdpPermission), null));
            }
        }
        if (bdpAppContext.getAppInfo().isGame() && !bdpAppContext.getAppInfo().isCloudNormalGame()) {
            BdpPermission bdpPermission2 = MiniGamePermissions.SCREEN_RECORD;
            intent.putExtra("extra_screen_record", new PermissionData(bdpPermission2.getPermissionId(), bdpPermission2.getPermissionName(context), authorizeManager.isGranted(bdpPermission2, true), null));
        }
        SubscribeMsgService subscribeMsgService = (SubscribeMsgService) bdpAppContext.getService(SubscribeMsgService.class);
        if (subscribeMsgService != null && subscribeMsgService.checkMainSwitchSimple()) {
            BdpPermission bdpPermission3 = MiniGamePermissions.SUBSCRIBE_MESSAGE;
            intent.putExtra("extra_subscribe_message", new PermissionData(bdpPermission3.getPermissionId(), bdpPermission3.getPermissionName(context), true, null));
        }
        intent.putExtra("extra_brand_name", bdpAppContext.getAppInfo().getAppName());
        intent.putExtra("extra_permission_list", arrayList);
        intent.putExtra("ma_callerProcessIdentify", ProcessUtils.getProcessIdentify());
        return intent;
    }

    public final void Z3(final C0JDO c0jdo, final boolean z, AppbrandSwitch appbrandSwitch) {
        String strLJIIJJI;
        if (z) {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115a63);
        } else {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115a5b);
        }
        final Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(this, strLJIIJJI);
        loadingDialog.setCancelable(false);
        loadingDialog.setCanceledOnTouchOutside(false);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
            }
        });
        final C0JDQ c0jdq = new C0JDQ(this, c0jdo, z, appbrandSwitch, loadingDialog);
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0JDP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                StringBuilder sb = StringBuilderCache.get();
                C483410Iqm.LIZ().getClass();
                sb.append("https://security.snssdk.com/safe_info/user/manage/authorization/");
                sb.append("?client_key=");
                sb.append(this.d.f.getAppInfo().getAppId());
                sb.append("&action_type=");
                sb.append(i);
                sb.append("&scope=");
                sb.append(c0jdo.LIZIZ);
                BdpNetRequest.Builder builder = new BdpNetRequest.Builder(this.d.f, StringBuilderCache.release(sb), BdpFromSource.merge);
                builder.addHostCommonParams(true);
                builder.post(new FormUrlEncodedRequestBody());
                String strStringBody = BdpNetworkManager.with(this.d.getApplicationContext()).newCall(builder.build()).execute().stringBody();
                try {
                    if (new JSONObject(strStringBody).optInt("error_code", -1) != 0) {
                        BdpLogger.e("PermissionSettingActivity", "request fail response error. response:", strStringBody);
                        ((C0JDQ) c0jdq).LIZ();
                        return;
                    }
                    final C0JDQ c0jdq2 = (C0JDQ) c0jdq;
                    C0JDO c0jdo2 = c0jdq2.LIZ;
                    boolean z2 = c0jdq2.LIZIZ;
                    c0jdo2.LIZ = z2;
                    c0jdq2.LIZJ.setChecked(z2);
                    BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c0jdq2.LIZLLL.dismiss();
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.per.PermissionSettingActivity$7", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("PermissionSettingActivity", "parse request data fail e:", e);
                    ((C0JDQ) c0jdq).LIZ();
                }
            }
        });
    }

    public static final class PermissionData implements Serializable {
        public boolean isGranted;
        public boolean isLongTip;
        public boolean isSinglePermissionGroup;
        public String name;
        public int permission;
        public String tip;

        public PermissionData(int i, String str, boolean z, AObjectS302S0100000_11 aObjectS302S0100000_11) {
            this(i, z, false, false, str, "");
        }

        public PermissionData(int i, boolean z, boolean z2, boolean z3, String str, String str2) {
            this.permission = i;
            this.name = str;
            this.isGranted = z;
            this.tip = str2;
            this.isLongTip = z2;
            this.isSinglePermissionGroup = z3;
        }

        public /* synthetic */ PermissionData(int i, String str, boolean z, String str2, boolean z2, boolean z3, AObjectS302S0100000_11 aObjectS302S0100000_11) {
            this(i, z, z2, z3, str, str2);
        }
    }

    public final View W3(LayoutInflater layoutInflater, LinearLayout linearLayout, PermissionData permissionData, C0JDE c0jde) {
        if (!TextUtils.isEmpty(permissionData.tip) && permissionData.isSinglePermissionGroup) {
            LinearLayout linearLayoutY3 = Y3(this, linearLayout);
            View viewLIZ = c0jde.LIZ(layoutInflater, linearLayoutY3, permissionData);
            linearLayoutY3.addView(viewLIZ);
            return viewLIZ;
        }
        if (this.f8310m == null) {
            this.f8310m = Y3(this, linearLayout);
        }
        View viewLIZ2 = c0jde.LIZ(layoutInflater, this.f8310m, permissionData);
        if (this.f8310m.getChildCount() > 0) {
            this.f8310m.addView(X3());
        }
        this.f8310m.addView(viewLIZ2);
        return viewLIZ2;
    }
}
