package com.ss.android.ugc.aweme.qrcode.ecom;

import X.C019Y;
import X.C1224450hrM;
import X.C1224470hrO;
import X.C1224490hrQ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1565250qj2;
import X.C1HLE;
import X.C2329561G0p;
import X.C2360451HLk;
import X.C405970FpA;
import X.C969480bE7;
import Y.AComparatorS807S0100000_26;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.ecom.view.PermissionGuideView;
import com.ss.android.ugc.aweme.qrcode.fragment.AbstractScanFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScanCommodityNewActivity extends AmeSSActivity {
    public static final /* synthetic */ int d = 0;
    public View a;
    public final C1HLE b = new C1HLE();
    public Bundle c;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2360451HLk.LIZIZ.LIZIZ();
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String fragmentTag;
        if (this.b.isAdded()) {
            C1HLE c1hle = this.b;
            PermissionGuideView permissionGuideView = c1hle.y;
            if (permissionGuideView != null && ViewExtensionsKt.isVisibile(permissionGuideView) && permissionGuideView.d == 1) {
                permissionGuideView.setState(0);
                return;
            }
            AbstractScanFragment abstractScanFragment = c1hle.f4978m;
            if (abstractScanFragment != null) {
                fragmentTag = abstractScanFragment.getFragmentTag();
            } else {
                fragmentTag = null;
            }
            if (Intrinsics.areEqual(fragmentTag, c1hle.d)) {
                c1hle.switchToFragment(c1hle.d, c1hle.c);
            } else {
                super.onBackPressed();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.eco.ScanCommodityNewActivity", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.eco.ScanCommodityNewActivity", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Bundle extras;
        Serializable serializableExtra;
        ScanFragment scanFragment;
        ArrayList arrayList;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        ViewGroup.LayoutParams layoutParams;
        String name = ScanCommodityNewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Intent intent = getIntent();
        Boolean boolValueOf = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("source_btm_token");
        } else {
            stringExtra = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1128.b6638", stringExtra);
        if (bundle != null) {
            finish();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0157);
        this.a = findViewById(R.id.wux);
        ViewUtils.LJIIL(this);
        View view = this.a;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intent2.getStringExtra("enter_from");
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            extras = intent3.getExtras();
        } else {
            extras = null;
        }
        this.c = extras;
        Intent intent4 = getIntent();
        if (intent4 != null) {
            serializableExtra = intent4.getSerializableExtra("extra_params");
        } else {
            serializableExtra = null;
        }
        boolean z = serializableExtra instanceof QRCodeParams;
        ArrayList arrayList2 = (ArrayList) C1224450hrM.LJFF;
        int size = arrayList2.size();
        List<String> list = C1224450hrM.LIZIZ;
        if (size == list.size()) {
            C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan_config, reflectBuildFragmentClassList skip, all fragment build, size=");
            sb.append(arrayList2.size());
            c2360451HLk.LIZ(StringBuilderCache.release(sb));
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (String str : list) {
                try {
                    scanFragment = (ScanFragment) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getAnnotation(ScanFragment.class);
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.eco.bus5", "ref1bufrclali", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    C2360451HLk c2360451HLk2 = C2360451HLk.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("scan_config, ");
                    sb2.append(str);
                    sb2.append(" class not found, please check have you already install plugin");
                    c2360451HLk2.LIZ(StringBuilderCache.release(sb2));
                }
                if (scanFragment != null) {
                    C405970FpA c405970FpA = new C405970FpA(scanFragment.owner(), scanFragment.desc(), scanFragment.priority());
                    C2360451HLk c2360451HLk3 = C2360451HLk.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("scan_config, reflectBuildFragmentClassList, add {");
                    sb3.append(str);
                    sb3.append('}');
                    c2360451HLk3.LIZ(StringBuilderCache.release(sb3));
                    arrayList3.add(new C1224470hrO(str, c405970FpA));
                } else {
                    throw new IllegalArgumentException("Please sure your fragment has @ScanFragment Annotation.");
                }
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS807S0100000_26(AFLambdaS439S0000000_26.get$arr$(7), 1));
            C2360451HLk c2360451HLk4 = C2360451HLk.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("scan_config, reflectBuildFragmentClassList finish, before_size=");
            ArrayList arrayList4 = (ArrayList) C1224450hrM.LJFF;
            sb4.append(arrayList4.size());
            sb4.append(",new_size=");
            sb4.append(arrayList3.size());
            sb4.append(", targetSize=");
            sb4.append(C1224450hrM.LIZIZ.size());
            c2360451HLk4.LIZ(StringBuilderCache.release(sb4));
            arrayList4.clear();
            arrayList4.addAll(arrayList3);
        }
        if (C1224450hrM.LIZLLL) {
            C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit skip");
        } else {
            C1224450hrM.LIZLLL = true;
            C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit start");
            for (String str2 : C1224450hrM.LIZ) {
                try {
                    ScanHandler scanHandler = (ScanHandler) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2).getAnnotation(ScanHandler.class);
                    if (scanHandler != null && !scanHandler.isDebug()) {
                        if (TextUtils.equals(str2, "com.ss.android.ugc.aweme.qrcode.handler.SmartRouterHandler")) {
                            String[] strArrLIZ = C1565250qj2.LIZ();
                            arrayList = new ArrayList(strArrLIZ.length);
                            for (String str3 : strArrLIZ) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(".*://");
                                sb5.append(str3);
                                sb5.append(".*");
                                arrayList.add(StringBuilderCache.release(sb5));
                            }
                        } else {
                            arrayList = null;
                        }
                        ArrayList arrayListListOf = arrayList;
                        if (TextUtils.equals(str2, "com.bytedance.livesdk.impl.scanhandler.VSShowCenterParseHandler")) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(".*://.*");
                            sb6.append(C019Y.LIZ().LIZ());
                            sb6.append(".*");
                            arrayListListOf = CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb6));
                        }
                        String strOwner = scanHandler.owner();
                        ArrayList list2 = arrayListListOf;
                        if (arrayListListOf == null) {
                            list2 = ArraysKt___ArraysKt.toList(scanHandler.uri());
                        }
                        ((ArrayList) C1224450hrM.LJ).add(new C1224490hrQ(str2, new C969480bE7(scanHandler.priority(), strOwner, scanHandler.desc(), scanHandler.isDebug(), scanHandler.regexFlag(), list2)));
                    }
                } catch (ClassNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.eco.bus5", "exthani", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Handler解析类扫不到，扫码可能无法跳转！");
                    sb7.append(e2.getMessage());
                    StringBuilderCache.release(sb7);
                }
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(C1224450hrM.LJ, new AComparatorS807S0100000_26(AFLambdaS439S0000000_26.get$arr$(6), 1));
            C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit end");
        }
        Bundle bundle2 = this.c;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this);
        asyncServiceAsyncSpi.execute(new ALambdaS499S0200000_26(this, bundle2, 43)).onFailure(AFLambdaS384S0000000_26.get$arr$(69));
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LLIILZL();
            boolValueOf = Boolean.valueOf(C2329561G0p.LIZ.hasPluginLoaded());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowNow();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ScanCommodityNewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ScanCommodityNewActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (this.b.isAdded()) {
            this.b.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
