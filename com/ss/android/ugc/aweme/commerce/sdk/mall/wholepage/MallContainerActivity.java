package com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage;

import X.C0NG6;
import X.C0NGE;
import X.C0NGL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C594800NEl;
import X.C612870Nu6;
import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.ECMallDisableBackRefreshModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.BackRefreshRecorder;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallContainerActivity extends AmeActivity {
    public ImmersionBar a;
    public ShoppingMallWholePageFragment c;
    public final ECOrderHomepageMallBackManager b = new ECOrderHomepageMallBackManager(this);
    public final C612870Nu6 d = new OnBackPressedCallback() { // from class: X.0Nu6
        /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0168  */
        @Override // androidx.activity.OnBackPressedCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleOnBackPressed() {
            /*
                Method dump skipped, instructions count: 402
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C612870Nu6.handleOnBackPressed():void");
        }

        {
            super(true);
        }
    };

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        ECOrderHomepageMallBackManager eCOrderHomepageMallBackManager = this.b;
        eCOrderHomepageMallBackManager.getClass();
        ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
        ECMallPitayaSignalCenter.LIZJ(eCOrderHomepageMallBackManager.LJIIJ);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            StatusBarUtil.LIZLLL(getWindow());
            this.a = ImmersionBar.with(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.b.getClass();
        if (BackRefreshRecorder.LIZ()) {
            Single.fromCallable(new Callable() { // from class: X.0Nu5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String json;
                    Keva keva;
                    BackRefreshRecorder.BackRefreshRecordModel backRefreshRecordModel = BackRefreshRecorder.LIZJ;
                    if (backRefreshRecordModel != null) {
                        try {
                            json = new Gson().toJson(backRefreshRecordModel);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.wholepage.ut.BackRefreshRecorder$storageRecord$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (json == null) {
                            json = "";
                        }
                        if (json.length() > 0 && (keva = (Keva) BackRefreshRecorder.LIZ.getValue()) != null) {
                            keva.storeString("mall_back_refresh_record_data", json);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.wholepage.MallContainerActivity", "com_ss_android_ugc_aweme_commerce_sdk_mall_wholepage_MallContainerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ma.wholepage.MallContainerActivity", "com_ss_android_ugc_aweme_commerce_sdk_mall_wholepage_MallContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$runBackRefreshEnableTask$task$2] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        String name = MallContainerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null) {
            bundle.remove("android:fragments");
            bundle.remove("android:support:fragments");
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d078f);
        final ECOrderHomepageMallBackManager eCOrderHomepageMallBackManager = this.b;
        eCOrderHomepageMallBackManager.getClass();
        ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
        ECMallPitayaSignalCenter.LIZ(eCOrderHomepageMallBackManager.LJIIJ);
        if (((ECMallDisableBackRefreshModel) eCOrderHomepageMallBackManager.LJFF.getValue()).getDisableBackRefresh() && ((ECMallDisableBackRefreshModel) eCOrderHomepageMallBackManager.LJFF.getValue()).getUsePitaya()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_name", "check_if_user_dislike_back_refresh");
            PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
            ?? r2 = new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$runBackRefreshEnableTask$task$2
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                    JSONObject params;
                    int iOptInt;
                    if (pTYTaskData2 != null && (params = pTYTaskData2.getParams()) != null && (iOptInt = params.optInt("func_enable", -1)) != -1) {
                        eCOrderHomepageMallBackManager.LJIIIIZZ = iOptInt;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ECOrderHomepageMallBackManager resultCallback outputDataPTY=");
                    sb.append(pTYTaskData2);
                    C594800NEl.LIZJ(StringBuilderCache.release(sb));
                }
            };
            ComponentCallbacks2 componentCallbacks2 = eCOrderHomepageMallBackManager.LIZ;
            if (componentCallbacks2 instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) componentCallbacks2;
            } else {
                lifecycleOwner = null;
            }
            C0NGL c0ngl = new C0NGL(pTYTaskData, r2, lifecycleOwner);
            if (HostSetupWatcher.INSTANCE.isHostSetup()) {
                PitayaCoreFactory.getCore((String) ECMallPitayaSignalCenter.LIZIZ.getValue()).runTask(c0ngl.LIZ, c0ngl.LIZIZ, c0ngl.LIZJ, c0ngl.LIZLLL);
            } else {
                ECMallPitayaSignalCenter.LIZJ.add(c0ngl);
                LifecycleOwner lifecycleOwner2 = c0ngl.LJ;
                if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle.addObserver(new C0NGE(c0ngl));
                }
            }
        }
        if (!C0NG6.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 7);
        }
        String stringExtra = getIntent().getStringExtra("routerParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema:/nativemall/wholepage?");
        sb.append(stringExtra);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        ShoppingMallWholePageFragment shoppingMallWholePageFragment = new ShoppingMallWholePageFragment(Intrinsics.areEqual(uri.getQueryParameter("type"), "fullscreen"), uri.getQueryParameter("type"));
        Bundle bundle3 = new Bundle();
        bundle3.putString("routerParams", stringExtra);
        bundle3.putString("schema", getIntent().getStringExtra("schema"));
        shoppingMallWholePageFragment.setArguments(bundle3);
        this.c = shoppingMallWholePageFragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.hkp, shoppingMallWholePageFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        getOnBackPressedDispatcher().addCallback(this, this.d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MallContainerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
