package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2359861HJd;
import X.InterfaceC290330BJk;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.LoginModel;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenSchemaMiddleActivity extends AppCompatActivity {
    public static final List<String> h = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_goods_detail", "goods", "webcast_gamecp_audience_detail"});
    public static final List<String> i = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_goods_detail", "goods"});
    public b a;
    public boolean b;
    public boolean c;
    public String d;
    public String e;
    public final c f = new c();
    public final d g = new d();

    public static final class a {
    }

    public static final class c implements Runnable {
        public CallbackRunnable _d_p;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OpenSchemaMiddleActivity.this.finish();
        }
    }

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

    public static final class d implements Runnable {
        public CallbackRunnable _d_p;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OpenSchemaMiddleActivity openSchemaMiddleActivity = OpenSchemaMiddleActivity.this;
            String str = openSchemaMiddleActivity.d;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSchema");
                str = null;
            }
            ArrayList<InterfaceC290330BJk> arrayList = C2359861HJd.LIZ;
            String str3 = openSchemaMiddleActivity.e;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppId");
            } else {
                str2 = str3;
            }
            C2359861HJd.LIZIZ(openSchemaMiddleActivity, str, str2);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.ro.OpenSchemaMiddleActivity", "com_ss_android_ugc_aweme_miniapp_impl_bdp_service_router_OpenSchemaMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.bd.se.ro.OpenSchemaMiddleActivity", "com_ss_android_ugc_aweme_miniapp_impl_bdp_service_router_OpenSchemaMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final class e implements BdpLoginCallback {
        public e() {
        }

        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
        public final void onSuccess(BdpUserInfo bdpUserInfo) {
            OpenSchemaMiddleActivity.this.b = true;
        }

        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
        public final void onCancel(String str, String str2) {
            OpenSchemaMiddleActivity.this.finish();
        }

        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
        public final void onFail(String str, String str2) {
            OpenSchemaMiddleActivity.this.finish();
        }
    }

    public final class b extends LayoutInflater {
        public final LayoutInflater LIZ;
        public final /* synthetic */ OpenSchemaMiddleActivity LIZIZ;

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new b(this.LIZIZ, this.LIZ);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OpenSchemaMiddleActivity openSchemaMiddleActivity, LayoutInflater original) {
            super(original, original.getContext());
            Intrinsics.checkNotNullParameter(original, "original");
            this.LIZIZ = openSchemaMiddleActivity;
            this.LIZ = original;
        }

        @Override // android.view.LayoutInflater
        public final View inflate(int i, ViewGroup viewGroup) {
            View viewInflate = this.LIZ.inflate(i, viewGroup);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            viewInflate.addOnAttachStateChangeListener(new com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.b(this.LIZIZ));
            return viewInflate;
        }

        @Override // android.view.LayoutInflater
        public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new com.ss.android.ugc.aweme.miniapp_impl.bdp.service.router.b(this.LIZIZ));
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual("layout_inflater", name)) {
            b bVar = this.a;
            if (bVar != null) {
                return bVar;
            }
            LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(name);
            if (layoutInflater != null) {
                b bVar2 = new b(this, layoutInflater);
                this.a = bVar2;
                return bVar2;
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
                    str5 = null;
                }
                ArrayList<InterfaceC290330BJk> arrayList = C2359861HJd.LIZ;
                String str6 = this.e;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppId");
                } else {
                    str3 = str6;
                }
                C2359861HJd.LIZIZ(this, str5, str3);
                return;
            }
            this.c = true;
            BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
            e eVar = new e();
            String str7 = this.e;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppId");
                str7 = null;
            }
            bdpAccountService.login(this, null, eVar, str7);
            return;
        }
        String str8 = this.d;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSchema");
            str8 = null;
        }
        ArrayList<InterfaceC290330BJk> arrayList2 = C2359861HJd.LIZ;
        String str9 = this.e;
        if (str9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppId");
        } else {
            str3 = str9;
        }
        C2359861HJd.LIZIZ(this, str8, str3);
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
