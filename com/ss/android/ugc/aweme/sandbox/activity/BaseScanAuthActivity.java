package com.ss.android.ugc.aweme.sandbox.activity;

import X.AbstractC21421318lc;
import X.C1252804oV;
import X.C13293052a;
import X.C1831060xdl;
import X.C21569519Ms;
import X.C21569919Mw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0200000_44;
import Y.ACListenerS81S0100000_44;
import Y.ACallableS431S0100000_44;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.sandbox.impl.OpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes40.dex */
public abstract class BaseScanAuthActivity extends AmeSSActivity {
    public static final /* synthetic */ int f = 0;
    public View a;
    public DuxTextTitleBar b;
    public ImmersionBar c;
    public Uri d;
    public AbstractC21421318lc e;

    public abstract C1252804oV Y3();

    public void X3() {
        ALog.i("BaseScanAuthActivity", "base activity, init auth info in child class");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.san.act.BaseScanAuthActivity", "com_ss_android_ugc_aweme_sandbox_activity_BaseScanAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, R.color.__res_0x7f06012e);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        this.c = immersionBarWith;
        immersionBarWith.init();
    }

    public final void a4() {
        AbstractC21421318lc abstractC21421318lc = this.e;
        if (abstractC21421318lc != null && abstractC21421318lc.LIZIZ() != 2) {
            C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
            AbstractC21421318lc abstractC21421318lc2 = this.e;
            c21569919MwLJ.getClass();
            ALog.d("DevelopManager", "scanAuthBindSuccess");
            C21569919Mw.LJIIJ(ApplicationHolder.getApplication());
            c21569919MwLJ.LJIIL(ApplicationHolder.getApplication(), false, false, false);
            C21569919Mw.LJIIJJI(ApplicationHolder.getApplication(), abstractC21421318lc2.LIZJ, true, false);
            List<DevelopApp> listLIZJ = c21569919MwLJ.LIZJ();
            if (listLIZJ.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(DevelopApp.fromAuthInfo(abstractC21421318lc2));
                c21569919MwLJ.LIZLLL.put(C21569919Mw.LJI(), new C1831060xdl(C21569919Mw.LJI(), DeviceidManager.INSTANCE.tryGetDeviceId(), arrayList));
                c21569919MwLJ.LJIILIIL("bind success", new C21569519Ms());
            } else {
                Iterator<DevelopApp> it = listLIZJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(it.next().getAppId(), abstractC21421318lc2.LIZJ)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("already bind this app,not need to update. appId : ");
                            sb.append(abstractC21421318lc2.LIZJ);
                            ALog.i("DevelopManager", StringBuilderCache.release(sb));
                            break;
                        }
                    } else {
                        listLIZJ.add(DevelopApp.fromAuthInfo(abstractC21421318lc2));
                        break;
                    }
                }
            }
        }
        if (!OpenPlatformDevelopModeService.LIZ().isDevelopMode() && this.e.LIZIZ() != 2) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.iu1, new C13293052a() { // from class: X.052Z
                @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/sandbox/fragment/SuccessAuthFragment";
                }

                @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "SuccessAuthFragment";
                }

                @Override // androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
                    AbstractC21421318lc abstractC21421318lc3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1274, viewGroup, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p__res_0x7f0ab450);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p__res_0x7f0ab451);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p__res_0x7f0ab44f);
                    BaseScanAuthActivity baseScanAuthActivityUV = uV();
                    if (baseScanAuthActivityUV != null && (abstractC21421318lc3 = baseScanAuthActivityUV.e) != null) {
                        textView.setText(String.format(getString(R.string.__res_0x7f1106f9), abstractC21421318lc3.LIZIZ));
                    }
                    textView2.setText(getString(R.string.__res_0x7f1106f8));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4642));
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            });
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        X3();
    }

    public final void Z3(int i) {
        String string;
        if (i != 10003) {
            if (i != 10004) {
                string = getString(R.string.__res_0x7f1106c0);
            } else {
                string = getString(R.string.__res_0x7f1106c1);
            }
        } else {
            string = getString(R.string.__res_0x7f1106d7);
        }
        C1252804oV c1252804oVVV = C1252804oV.vV(string, "");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.iu1, c1252804oVVV);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment fragmentVV;
        String str;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00da);
        X3();
        if (this.e == null) {
            finish();
            return;
        }
        this.a = findViewById(R.id.a___res_0x7f0a0c96);
        this.b = (DuxTextTitleBar) findViewById(R.id.a_e_res_0x7f0a0c9e);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        if (this.e.LJII) {
            fragmentVV = Y3();
            C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
            c21569919MwLJ.getClass();
            c21569919MwLJ.LJIILIIL("open permission intercept", new C21569519Ms());
        } else if (System.currentTimeMillis() - this.e.LJ < 0) {
            fragmentVV = new C13293052a() { // from class: X.19Mj
                @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/sandbox/fragment/ScanAuthFragment";
                }

                @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "ScanAuthFragment";
                }

                @Override // androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle2) throws Throwable {
                    String str2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d127f, viewGroup, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p3_res_0x7f0ab448);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p2_res_0x7f0ab447);
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p8_res_0x7f0ab44d);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p4_res_0x7f0ab449);
                    final DuxRadiusImageView duxRadiusImageView = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mkm);
                    BaseScanAuthActivity baseScanAuthActivityUV = uV();
                    if (baseScanAuthActivityUV == null) {
                        ALog.e("ScanAuthFragment", "bad case : ScanAuthActivity is null");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                    AbstractC21421318lc abstractC21421318lc = baseScanAuthActivityUV.e;
                    if (abstractC21421318lc != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS56S0200000_44(abstractC21421318lc, this, 11));
                        if (TextUtils.isEmpty(abstractC21421318lc.LIZLLL)) {
                            duxRadiusImageView.setImageResource(R.drawable.__res_0x7f08170a);
                        } else {
                            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(abstractC21421318lc.LIZLLL);
                            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.19Mk
                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onSuccess() {
                                }

                                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                                public final void onFail(Exception exc) {
                                    duxRadiusImageView.setImageResource(R.drawable.__res_0x7f08170a);
                                }
                            });
                            bdpLoadImageOptions.into(duxRadiusImageView);
                            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
                        }
                        if (abstractC21421318lc.LIZIZ() == 2) {
                            textView.setText(getString(R.string.__res_0x7f110312));
                            textView2.setText(getString(R.string.__res_0x7f110311));
                            textView3.setText(R.string.__res_0x7f110313);
                        } else {
                            textView.setText(String.format(getString(R.string.__res_0x7f1122c2), abstractC21421318lc.LIZ));
                            String string = getString(R.string.__res_0x7f1122c1);
                            Object[] objArr = new Object[1];
                            if (abstractC21421318lc.LIZ() != 2 && abstractC21421318lc.LIZ() != 7) {
                                str2 = "小程序";
                            } else {
                                str2 = "小游戏";
                            }
                            objArr[0] = str2;
                            textView2.setText(String.format(string, objArr));
                            textView3.setText(abstractC21421318lc.LIZIZ);
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            };
            Task.callInBackground(new ACallableS431S0100000_44(this, 9));
        } else {
            ALog.i("BaseScanAuthActivity", "qrcode expire,show expire error tip");
            if (this.e.LIZIZ() != 2) {
                Task.callInBackground(new ACallableS431S0100000_44(this, 10));
            }
            fragmentVV = C1252804oV.vV(getString(R.string.__res_0x7f1106d7), "");
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.iu1, fragmentVV);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.a.getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        if (this.e.LIZIZ() == 2) {
            this.b.setTitle(getString(R.string.__res_0x7f110314));
        } else {
            DuxTextTitleBar duxTextTitleBar = this.b;
            String string = getString(R.string.__res_0x7f1122c3);
            Object[] objArr = new Object[1];
            if (this.e.LIZ() != 2 && this.e.LIZ() != 7) {
                str = "小程序";
            } else {
                str = "小游戏";
            }
            objArr[0] = str;
            duxTextTitleBar.setTitle(String.format(string, objArr));
        }
        this.b.getBackBtn().setColorFilter(R.color.__res_0x7f06027f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b.getBackBtn(), new ACListenerS81S0100000_44(this, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06012e));
    }
}
