package com.ss.android.ugc.aweme.commercialize.egg.impl.view;

import X.C08OX;
import X.C10788043r;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1544500qBZ;
import X.C199L;
import X.C199O;
import X.C199R;
import X.C199V;
import X.C199Y;
import X.C199Z;
import X.C215304197r;
import X.InterfaceC1899660zQP;
import X.InterfaceC215305197s;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.egg.impl.service.CommerceEggServiceImpl;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.EasterEggActivityV3;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class EasterEggActivityV3 extends AmeSSActivity implements InterfaceC1899660zQP {
    public static final /* synthetic */ int j = 0;
    public ICommerceEggService a;
    public InterfaceC215305197s b;
    public ImageView c;
    public EasterEggPageParams d;
    public long e;
    public boolean f;
    public boolean g;
    public final C08OX h = new Runnable() { // from class: X.08OX
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isFinishing()) {
                return;
            }
            HashMap<String, String> mapX3 = this.a.X3();
            mapX3.put("disappear_method", "auto_disappear");
            mapX3.put("duration", String.valueOf(System.currentTimeMillis() - this.a.e));
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map("egg_ad_disappear", mapX3);
            }
            this.a.finish();
        }
    };
    public final C199Y i = new Runnable() { // from class: X.199Y
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isFinishing()) {
                return;
            }
            EasterEggActivityV3 easterEggActivityV3 = this.a;
            if (!easterEggActivityV3.f) {
                easterEggActivityV3.Y3("overtime");
                this.a.finish();
            }
        }
    };

    @Override // X.InterfaceC1899660zQP
    public final boolean LLILII() {
        return true;
    }

    @Override // X.InterfaceC1899660zQP
    public final boolean t2() {
        return true;
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLIILII() {
        Y3("load_fail");
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        setResult(1002);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.InterfaceC1899660zQP
    public final void hide() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finish();
        C199V.LIZ.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC215305197s interfaceC215305197s = this.b;
        if (interfaceC215305197s != null) {
            interfaceC215305197s.clear();
        }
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

    @Override // X.InterfaceC1899660zQP
    public final void LJJJIL() {
        if (!this.f && !this.g) {
            this.f = true;
            HashMap<String, String> mapX3 = X3();
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map("show_egg_ad", mapX3);
            }
            ImageView imageView = this.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
                imageView = null;
            }
            TimonTransmit.android_view_View_postDelayed(imageView, this.h, 7000L);
        }
    }

    public final void Z3() {
        EasterEggPageParams easterEggPageParams = this.d;
        if (easterEggPageParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            easterEggPageParams = null;
        }
        C199V.LIZ.LIZ().LIZLLL(this, easterEggPageParams.getEasterEggInfo());
        HashMap<String, String> mapX3 = X3();
        mapX3.put("duration", String.valueOf(System.currentTimeMillis() - this.e));
        mapX3.put("enter_method", "click_carton");
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("click_egg_ad", mapX3);
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.c;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
            imageView = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(imageView, this.h);
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
        } else {
            imageView2 = imageView3;
        }
        TimonTransmit.android_view_View_removeCallbacks(imageView2, this.i);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.eg.im.v.EasterEggActivityV3", "com_ss_android_ugc_aweme_commercialize_egg_impl_view_EasterEggActivityV3_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.eg.im.v.EasterEggActivityV3", "com_ss_android_ugc_aweme_commercialize_egg_impl_view_EasterEggActivityV3_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final HashMap<String, String> X3() {
        String id;
        HashMap<String, String> map = new HashMap<>();
        EasterEggPageParams easterEggPageParams = this.d;
        EasterEggPageParams easterEggPageParams2 = null;
        if (easterEggPageParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            easterEggPageParams = null;
        }
        String enterFrom = easterEggPageParams.getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        EasterEggPageParams easterEggPageParams3 = this.d;
        if (easterEggPageParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            easterEggPageParams3 = null;
        }
        String keyWords = easterEggPageParams3.getKeyWords();
        if (keyWords == null) {
            keyWords = "";
        }
        map.put("search_keyword", keyWords);
        EasterEggPageParams easterEggPageParams4 = this.d;
        if (easterEggPageParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
        } else {
            easterEggPageParams2 = easterEggPageParams4;
        }
        EasterEggInfo easterEggInfo = easterEggPageParams2.getEasterEggInfo();
        if (easterEggInfo != null && (id = easterEggInfo.getId()) != null) {
            str = id;
        }
        map.put("egg_ad_id", str);
        return map;
    }

    public final void Y3(String str) {
        if (!this.g && !this.f) {
            this.g = true;
            HashMap<String, String> mapX3 = X3();
            mapX3.put("fail_type", str);
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map("show_egg_ad_fail", mapX3);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C199O c199oLIZJ;
        String str;
        List<String> urlList;
        String name = EasterEggActivityV3.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d015d);
        Serializable serializableExtra = getIntent().getSerializableExtra("pageParams");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams");
        EasterEggPageParams easterEggPageParams = (EasterEggPageParams) serializableExtra;
        if (easterEggPageParams.getEasterEggInfo() != null) {
            this.d = easterEggPageParams;
        } else {
            finish();
        }
        View viewFindViewById = findViewById(R.id.ef1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewFindViewById;
        ICommerceEggService iCommerceEggServiceLJIIIZ = CommerceEggServiceImpl.LJIIIZ();
        this.a = iCommerceEggServiceLJIIIZ;
        ImageView imageView = null;
        if (iCommerceEggServiceLJIIIZ != null) {
            c199oLIZJ = iCommerceEggServiceLJIIIZ.LIZJ(viewStub);
        } else {
            c199oLIZJ = null;
        }
        this.b = c199oLIZJ;
        View viewFindViewById2 = findViewById(R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.c = imageView2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS42S0100000_4(this, 621));
        ImageView imageView3 = this.c;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
            imageView3 = null;
        }
        C10788043r.LIZ(imageView3);
        EasterEggPageParams easterEggPageParams2 = this.d;
        if (easterEggPageParams2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            easterEggPageParams2 = null;
        }
        ?? easterEggInfo = easterEggPageParams2.getEasterEggInfo();
        if (easterEggInfo != 0) {
            UrlModel sourceUrl = easterEggInfo.getSourceUrl();
            if (sourceUrl != null && (urlList = sourceUrl.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            } else {
                str = null;
                if (easterEggInfo != 0) {
                }
            }
            if (C199Z.LIZ(easterEggInfo) && !TextUtils.isEmpty(str)) {
                ICommerceEggService iCommerceEggService = this.a;
                if (iCommerceEggService != null) {
                    C215304197r c215304197r = new C215304197r();
                    c215304197r.LIZ = easterEggInfo;
                    c215304197r.LIZJ = 0;
                    c215304197r.LIZIZ = false;
                    iCommerceEggService.LIZIZ(new C199L(c215304197r), "search");
                }
                this.e = System.currentTimeMillis();
                InterfaceC215305197s interfaceC215305197s = this.b;
                if (interfaceC215305197s != null) {
                    interfaceC215305197s.LIZ(new C199R("search", null, null, null, this, 14));
                }
                ImageView imageView4 = this.c;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
                    imageView4 = null;
                }
                imageView4.bringToFront();
                ImageView imageView5 = this.c;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCloseBtn");
                } else {
                    imageView = imageView5;
                }
                TimonTransmit.android_view_View_postDelayed(imageView, this.i, 4000L);
                return;
            }
        }
        LLIILII();
    }

    @Override // X.InterfaceC1899660zQP
    public final void O3(View view, View eggLayout) {
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        Z3();
    }

    @Override // X.InterfaceC1899660zQP
    public final void j3(int i, View eggView) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        Z3();
    }

    @Override // X.InterfaceC1899660zQP
    public final void LLZZLLIL(View eggView, View eggLayout) {
        Intrinsics.checkNotNullParameter(eggView, "eggView");
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eggView, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EasterEggActivityV3.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
