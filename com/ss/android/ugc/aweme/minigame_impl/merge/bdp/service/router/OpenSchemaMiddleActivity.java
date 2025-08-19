package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1810630x6o;
import X.RunnableC1810650x6q;
import X.RunnableC1810670x6s;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.LoginModel;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.OpenSchemaMiddleActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenSchemaMiddleActivity extends AppCompatActivity {
    public static final List<String> h = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_goods_detail", "goods", "webcast_gamecp_audience_detail"});
    public static final List<String> i = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_goods_detail", "goods"});
    public C1810630x6o a;
    public boolean b;
    public boolean c;
    public String d;
    public String e;
    public final RunnableC1810670x6s f = new Runnable() { // from class: X.0x6s
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.finish();
        }
    };
    public final RunnableC1810650x6q g = new Runnable() { // from class: X.0x6q
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            OpenSchemaMiddleActivity openSchemaMiddleActivity = this.a;
            String str = openSchemaMiddleActivity.d;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSchema");
                str = null;
            }
            openSchemaMiddleActivity.W3(str);
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BdpPool.cancelRunnable(this.f);
        BdpPool.cancelRunnable(this.g);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (!this.c) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void init() {
        overridePendingTransition(0, 0);
        getWindow().setGravity(8388659);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        getWindow().setAttributes(attributes);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.c && this.b) {
            this.c = false;
            BdpPool.postMain(300L, this.g);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.bd.se.ro.OpenSchemaMiddleActivity", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_service_router_OpenSchemaMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min3.me.bd.se.ro.OpenSchemaMiddleActivity", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_service_router_OpenSchemaMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3(String str) {
        Function2 function2 = (Function2) ((HashMap) RouterHelper.LIZIZ.getValue()).remove(OpenSchemaMiddleActivity.class.getName());
        String str2 = this.e;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppId");
            str2 = null;
        }
        RouterHelper.LIZ(this, str, str2, function2, null);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual("layout_inflater", name)) {
            C1810630x6o c1810630x6o = this.a;
            if (c1810630x6o != null) {
                return c1810630x6o;
            }
            LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(name);
            if (layoutInflater != null) {
                C1810630x6o c1810630x6o2 = new C1810630x6o(this, layoutInflater);
                this.a = c1810630x6o2;
                return c1810630x6o2;
            }
        }
        return super.getSystemService(name);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        LoginModel loginModel;
        String name = OpenSchemaMiddleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        init();
        String stringExtra = getIntent().getStringExtra("schema");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.d = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("appId");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.e = str;
        List<String> list = i;
        String str2 = this.d;
        String str3 = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSchema");
            str2 = null;
        }
        if (CollectionsKt___CollectionsKt.contains(list, Uri.parse(str2).getHost())) {
            IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                String str4 = this.e;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppId");
                    str4 = null;
                }
                loginModel = baseLibDepend.getLoginModel(str4);
            } else {
                loginModel = null;
            }
            if (loginModel != null && loginModel.isLogin) {
                String str5 = this.d;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSchema");
                } else {
                    str3 = str5;
                }
                W3(str3);
                return;
            }
            this.c = true;
            BdpGameAccountService bdpGameAccountService = (BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class);
            BdpLoginCallback bdpLoginCallback = new BdpLoginCallback() { // from class: X.0x6r
                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onSuccess(BdpUserInfo bdpUserInfo) {
                    this.LIZ.b = true;
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onCancel(String str6, String str7) {
                    this.LIZ.finish();
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onFail(String str6, String str7) {
                    this.LIZ.finish();
                }
            };
            String str6 = this.e;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppId");
                str6 = null;
            }
            bdpGameAccountService.login(this, null, bdpLoginCallback, str6);
            return;
        }
        String str7 = this.d;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSchema");
        } else {
            str3 = str7;
        }
        W3(str3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OpenSchemaMiddleActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
