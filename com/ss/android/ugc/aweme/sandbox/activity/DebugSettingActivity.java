package com.ss.android.ugc.aweme.sandbox.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C21569919Mw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.DebugSettingHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DebugSettingActivity extends AmeSSActivity {
    public DevelopApp a;
    public String b;
    public boolean c;
    public View d;
    public DuxTextTitleBar e;
    public DuxSwitch f;
    public DuxSwitch g;
    public LinearLayout h;
    public RadioButton i;
    public DuxTextView j;
    public RadioGroup k;
    public RadioButton l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f11976m;
    public DuxButton n;
    public Dialog o;

    public final DevelopApp X3() {
        DevelopApp developApp = this.a;
        if (developApp != null) {
            return developApp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("app");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.san.act.DebugSettingActivity", "com_ss_android_ugc_aweme_sandbox_activity_DebugSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.san.act.DebugSettingActivity", "com_ss_android_ugc_aweme_sandbox_activity_DebugSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initData() {
        String str;
        Uri data = getIntent().getData();
        if (data == null) {
            ALog.e("DebugSettingActivity", "bad case ,no uri data,finish it");
            return;
        }
        DevelopApp developAppFromUriData = DevelopApp.fromUriData(data);
        Intrinsics.checkNotNullExpressionValue(developAppFromUriData, "fromUriData(...)");
        this.a = developAppFromUriData;
        if (X3().getAppType() != 2 && X3().getAppType() != 7) {
            str = "小程序";
        } else {
            str = "小游戏";
        }
        this.b = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData, origin: ");
        sb.append(data);
        sb.append(", app:  ");
        sb.append(X3());
        ALog.i("DebugSettingActivity", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.c) {
            RadioButton radioButton = null;
            if (X3().getAppId() != null) {
                C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
                Context applicationContext = getApplicationContext();
                String appId = X3().getAppId();
                DuxSwitch duxSwitch = this.f;
                if (duxSwitch == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchConsole");
                    duxSwitch = null;
                }
                boolean zIsChecked = duxSwitch.isChecked();
                c21569919MwLJ.getClass();
                C21569919Mw.LJIIJJI(applicationContext, appId, zIsChecked, true);
            }
            RadioButton radioButton2 = this.i;
            if (radioButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
                radioButton2 = null;
            }
            if (!radioButton2.isChecked()) {
                RadioButton radioButton3 = this.l;
                if (radioButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                } else {
                    radioButton = radioButton3;
                }
                if (!radioButton.isChecked()) {
                    Y3();
                }
            }
        }
    }

    public final void Y3() {
        DuxSwitch duxSwitch = this.g;
        RadioGroup radioGroup = null;
        if (duxSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
            duxSwitch = null;
        }
        duxSwitch.setChecked(false);
        RadioButton radioButton = this.i;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
            radioButton = null;
        }
        radioButton.setChecked(false);
        DuxTextView duxTextView = this.j;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatestVersionError");
            duxTextView = null;
        }
        duxTextView.setVisibility(8);
        RadioButton radioButton2 = this.l;
        if (radioButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
            radioButton2 = null;
        }
        radioButton2.setChecked(false);
        DuxTextView duxTextView2 = this.f11976m;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
            duxTextView2 = null;
        }
        duxTextView2.setVisibility(8);
        DuxButton duxButton = this.n;
        if (duxButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnChangeScanVersion");
            duxButton = null;
        }
        duxButton.setVisibility(8);
        RadioGroup radioGroup2 = this.k;
        if (radioGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
        } else {
            radioGroup = radioGroup2;
        }
        radioGroup.setVisibility(8);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        DebugSettingHelper.getSpecificVersionSp(applicationContext).edit().remove(X3().getAppId()).apply();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initData();
    }

    public final void Z3(boolean z) {
        DuxTextView duxTextView = this.j;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatestVersionError");
            duxTextView = null;
        }
        duxTextView.setVisibility(8);
        DuxTextView duxTextView3 = this.f11976m;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
        } else {
            duxTextView2 = duxTextView3;
        }
        duxTextView2.setVisibility(8);
        if (z) {
            DebugSettingHelper.scanChangeVersion(this, X3().getAppId(), null, null);
        } else {
            DebugSettingHelper.scanChangeVersion(this, X3().getAppId(), new Runnable() { // from class: X.19N4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RadioButton radioButton = this.a.i;
                    RadioButton radioButton2 = null;
                    if (radioButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
                        radioButton = null;
                    }
                    radioButton.setChecked(false);
                    RadioGroup radioGroup = this.a.k;
                    if (radioGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                        radioGroup = null;
                    }
                    radioGroup.setVisibility(8);
                    RadioButton radioButton3 = this.a.l;
                    if (radioButton3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                    } else {
                        radioButton2 = radioButton3;
                    }
                    radioButton2.setChecked(true);
                }
            }, new Runnable() { // from class: X.05jr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RadioButton radioButton = this.a.l;
                    DuxTextView duxTextView4 = null;
                    if (radioButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                        radioButton = null;
                    }
                    radioButton.setChecked(false);
                    DuxTextView duxTextView5 = this.a.f11976m;
                    if (duxTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
                        duxTextView5 = null;
                    }
                    String string = this.a.getString(R.string.__res_0x7f115ae6);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[1];
                    String str = this.a.b;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appType");
                        str = null;
                    }
                    objArr[0] = str;
                    String str2 = String.format(string, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    duxTextView5.setText(str2);
                    DuxTextView duxTextView6 = this.a.f11976m;
                    if (duxTextView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
                    } else {
                        duxTextView4 = duxTextView6;
                    }
                    duxTextView4.setVisibility(0);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        JSONObject jSONObjectSafeToJsonObj;
        String name = DebugSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0120);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        initData();
        if (X3().getAppId() == null) {
            finish();
            return;
        }
        View viewFindViewById = findViewById(R.id.rak);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = viewFindViewById;
        viewFindViewById.getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        View viewFindViewById2 = findViewById(R.id.ral);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) viewFindViewById2;
        this.e = duxTextTitleBar;
        if (duxTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar = null;
        }
        duxTextTitleBar.setTitle(X3().getAppName());
        DuxTextTitleBar duxTextTitleBar2 = this.e;
        if (duxTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxTextTitleBar2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextTitleBar2.getBackBtn(), new ACListenerS40S0100000_2(this, 3647));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        View viewFindViewById3 = findViewById(R.id.wt_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        DuxSwitch duxSwitch = (DuxSwitch) viewFindViewById3;
        this.f = duxSwitch;
        if (duxSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchConsole");
            duxSwitch = null;
        }
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        duxSwitch.setChecked(DebugSettingHelper.geDebugConsoleSp(applicationContext).getBoolean(X3().getAppId(), true));
        DuxSwitch duxSwitch2 = this.f;
        if (duxSwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchConsole");
            duxSwitch2 = null;
        }
        duxSwitch2.setClickable(true);
        Dialog loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(this, getString(R.string.__res_0x7f115acd));
        Intrinsics.checkNotNullExpressionValue(loadingDialog, "getLoadingDialog(...)");
        this.o = loadingDialog;
        View viewFindViewById4 = findViewById(R.id.vbw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (RadioButton) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id._13r_res_0x7f0ab66e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.j = (DuxTextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._13q_res_0x7f0ab66d);
        View viewFindViewById7 = findViewById(R.id.v87);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.k = (RadioGroup) viewFindViewById7;
        RadioButton radioButton = this.i;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
            radioButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.04se
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RadioButton radioButton2 = this.a.i;
                if (radioButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
                    radioButton2 = null;
                }
                radioButton2.setClickable(!z);
            }
        });
        RadioButton radioButton2 = this.i;
        if (radioButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
            radioButton2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(radioButton2, new ACListenerS40S0100000_2(this, 3642));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS40S0100000_2(this, 3643));
        RadioGroup radioGroup = this.k;
        if (radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
            radioGroup = null;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity$initLatestVersionView$4
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                RadioGroup radioGroup3 = this.LIZ.k;
                if (radioGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                    radioGroup3 = null;
                }
                BdpPool.postIOQuickly(new ALambdaS569S0200000_44((RadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup3, i), this.LIZ, 65));
            }
        });
        View viewFindViewById8 = findViewById(R.id.vbx);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.l = (RadioButton) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id._13t_res_0x7f0ab670);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewFindViewById9;
        this.f11976m = duxTextView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
            duxTextView = null;
        }
        String string = getString(R.string.__res_0x7f115ae6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        String str = this.b;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appType");
            str = null;
        }
        objArr[0] = str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        duxTextView.setText(str2);
        View viewFindViewById10 = findViewById(R.id._13s_res_0x7f0ab66f);
        View viewFindViewById11 = findViewById(R.id.cnm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.n = (DuxButton) viewFindViewById11;
        RadioButton radioButton3 = this.l;
        if (radioButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
            radioButton3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(radioButton3, new CompoundButton.OnCheckedChangeListener() { // from class: X.19N5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i;
                RadioButton radioButton4 = this.a.l;
                DuxButton duxButton = null;
                if (radioButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                    radioButton4 = null;
                }
                radioButton4.setClickable(!z);
                DuxButton duxButton2 = this.a.n;
                if (duxButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnChangeScanVersion");
                } else {
                    duxButton = duxButton2;
                }
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                duxButton.setVisibility(i);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById10, new ACListenerS40S0100000_2(this, 3644));
        RadioButton radioButton4 = this.l;
        if (radioButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
            radioButton4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(radioButton4, new ACListenerS40S0100000_2(this, 3645));
        DuxButton duxButton = this.n;
        if (duxButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnChangeScanVersion");
            duxButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3646));
        View viewFindViewById12 = findViewById(R.id._13u_res_0x7f0ab671);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById12;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSpecificVersion");
            textView = null;
        }
        String string2 = getString(R.string.__res_0x7f115aeb);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Object[] objArr2 = new Object[1];
        String str3 = this.b;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appType");
            str3 = null;
        }
        objArr2[0] = str3;
        String str4 = String.format(string2, Arrays.copyOf(objArr2, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView.setText(str4);
        View viewFindViewById13 = findViewById(R.id.zoi);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.g = (DuxSwitch) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.pgc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById14;
        DuxSwitch duxSwitch3 = this.g;
        if (duxSwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
            duxSwitch3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch3, new CompoundButton.OnCheckedChangeListener() { // from class: X.19N6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i;
                LinearLayout linearLayout = this.a.h;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llSpecificVersion");
                    linearLayout = null;
                }
                if (z) {
                    i = 0;
                } else {
                    this.a.Y3();
                    i = 8;
                }
                linearLayout.setVisibility(i);
            }
        });
        DuxSwitch duxSwitch4 = this.g;
        if (duxSwitch4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
            duxSwitch4 = null;
        }
        duxSwitch4.setClickable(true);
        DuxSwitch duxSwitch5 = this.g;
        if (duxSwitch5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
            duxSwitch5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch5, new ACListenerS73S0100000_36(this, 71));
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        String string3 = DebugSettingHelper.getSpecificVersionSp(applicationContext2).getString(X3().getAppId(), "");
        if (string3 != null && (!StringsKt__StringsKt.isBlank(string3)) && (jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(string3)) != null) {
            DuxSwitch duxSwitch6 = this.g;
            if (duxSwitch6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
                duxSwitch6 = null;
            }
            duxSwitch6.setChecked(true);
            int iOptInt = jSONObjectSafeToJsonObj.optInt("mode", -1);
            if (iOptInt != 0) {
                if (iOptInt != 1) {
                    Y3();
                } else if (jSONObjectSafeToJsonObj.optLong("expired") > System.currentTimeMillis()) {
                    RadioButton radioButton5 = this.l;
                    if (radioButton5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                        radioButton5 = null;
                    }
                    radioButton5.setChecked(true);
                    DuxButton duxButton2 = this.n;
                    if (duxButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnChangeScanVersion");
                        duxButton2 = null;
                    }
                    duxButton2.setVisibility(0);
                } else {
                    DuxTextView duxTextView2 = this.f11976m;
                    if (duxTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
                        duxTextView2 = null;
                    }
                    duxTextView2.setText(getString(R.string.__res_0x7f115ae7));
                    DuxTextView duxTextView3 = this.f11976m;
                    if (duxTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
                        duxTextView3 = null;
                    }
                    duxTextView3.setVisibility(0);
                }
            } else {
                a4(this, false, new DebugSettingHelper.MultiLatestVersionData(jSONObjectSafeToJsonObj.optString("version", null), jSONObjectSafeToJsonObj.optString("tag", null)), 1);
            }
        } else {
            Y3();
        }
        View viewFindViewById15 = findViewById(R.id.cp9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById15, new ACListenerS40S0100000_2(this, 3648));
        this.c = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DebugSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void a4(final DebugSettingActivity debugSettingActivity, boolean z, final DebugSettingHelper.MultiLatestVersionData multiLatestVersionData, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        Dialog dialog = null;
        if ((i & 2) != 0) {
            multiLatestVersionData = null;
        }
        DuxTextView duxTextView = debugSettingActivity.j;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLatestVersionError");
            duxTextView = null;
        }
        duxTextView.setVisibility(8);
        DuxTextView duxTextView2 = debugSettingActivity.f11976m;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvScanVersionError");
            duxTextView2 = null;
        }
        duxTextView2.setVisibility(8);
        Dialog dialog2 = debugSettingActivity.o;
        if (dialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
        } else {
            dialog = dialog2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        DebugSettingHelper.requestMultiLatestVersions(debugSettingActivity, debugSettingActivity.X3().getAppId(), debugSettingActivity.X3().getAppType(), new DebugSettingHelper.RequestMultiLatestVersionCallback() { // from class: X.19N3
            @Override // com.tt.miniapp.debug.DebugSettingHelper.RequestMultiLatestVersionCallback
            public final void onFailed() {
                Dialog dialog3 = this.LIZ.o;
                RadioButton radioButton = null;
                if (dialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
                    dialog3 = null;
                }
                dialog3.dismiss();
                DuxTextView duxTextView3 = this.LIZ.j;
                if (duxTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLatestVersionError");
                    duxTextView3 = null;
                }
                duxTextView3.setVisibility(0);
                RadioButton radioButton2 = this.LIZ.i;
                if (radioButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
                } else {
                    radioButton = radioButton2;
                }
                radioButton.setChecked(false);
            }

            @Override // com.tt.miniapp.debug.DebugSettingHelper.RequestMultiLatestVersionCallback
            public final void onSuccess(List<C479980IlF> multiLatestVersionDataList) throws Resources.NotFoundException {
                String strRelease;
                Intrinsics.checkNotNullParameter(multiLatestVersionDataList, "multiLatestVersionDataList");
                Dialog dialog3 = this.LIZ.o;
                RadioGroup radioGroup = null;
                if (dialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
                    dialog3 = null;
                }
                dialog3.dismiss();
                RadioButton radioButton = this.LIZ.l;
                if (radioButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioScanVersion");
                    radioButton = null;
                }
                radioButton.setChecked(false);
                RadioButton radioButton2 = this.LIZ.i;
                if (radioButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioLatestVersion");
                    radioButton2 = null;
                }
                radioButton2.setChecked(true);
                RadioGroup radioGroup2 = this.LIZ.k;
                if (radioGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                    radioGroup2 = null;
                }
                radioGroup2.setVisibility(0);
                DebugSettingActivity debugSettingActivity2 = this.LIZ;
                DebugSettingHelper.MultiLatestVersionData multiLatestVersionData2 = multiLatestVersionData;
                RadioGroup radioGroup3 = debugSettingActivity2.k;
                if (radioGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                    radioGroup3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(radioGroup3);
                boolean z2 = false;
                for (C479980IlF c479980IlF : multiLatestVersionDataList) {
                    RadioButton radioButton3 = new RadioButton(debugSettingActivity2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radioButton3, new LinearLayout.LayoutParams(-2, debugSettingActivity2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070369)));
                    radioButton3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(debugSettingActivity2, R.color.TextPrimary));
                    radioButton3.setTextSize(debugSettingActivity2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070367));
                    radioButton3.setButtonDrawable(R.drawable.__res_0x7f08185e);
                    int dimensionPixelSize = debugSettingActivity2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070368);
                    radioButton3.setCompoundDrawablePadding(dimensionPixelSize);
                    radioButton3.setPadding(dimensionPixelSize, 0, 0, 0);
                    radioButton3.setTag(new DebugSettingHelper.MultiLatestVersionData(c479980IlF.LIZ, c479980IlF.LIZIZ));
                    String str = c479980IlF.LIZIZ;
                    if (str != null && str.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c479980IlF.LIZ);
                        sb.append((char) 8212);
                        sb.append(debugSettingActivity2.getString(R.string.__res_0x7f115ad2));
                        sb.append(c479980IlF.LIZIZ);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = c479980IlF.LIZ;
                    }
                    radioButton3.setText(strRelease);
                    RadioGroup radioGroup4 = debugSettingActivity2.k;
                    if (radioGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                        radioGroup4 = null;
                    }
                    radioGroup4.addView(radioButton3);
                    if (multiLatestVersionData2 != null && Intrinsics.areEqual(multiLatestVersionData2.getAppVersion(), c479980IlF.LIZ) && Intrinsics.areEqual(multiLatestVersionData2.getAppTag(), c479980IlF.LIZIZ)) {
                        radioButton3.setChecked(true);
                        z2 = true;
                    }
                }
                if (!z2) {
                    RadioGroup radioGroup5 = debugSettingActivity2.k;
                    if (radioGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rgMultiLatestVersion");
                    } else {
                        radioGroup = radioGroup5;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(radioGroup, 0);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.RadioButton");
                    ((CompoundButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setChecked(true);
                }
            }
        }, z);
    }
}
