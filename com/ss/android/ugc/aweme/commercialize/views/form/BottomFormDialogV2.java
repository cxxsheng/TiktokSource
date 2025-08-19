package com.ss.android.ugc.aweme.commercialize.views.form;

import X.AnonymousClass1980;
import X.C1220130hkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1494550ot0;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.views.form.BottomFormDialogV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class BottomFormDialogV2 extends AmeSSActivity {
    public FrameLayout a;
    public IRifleContainerViewHandler b;
    public String c = "";
    public Aweme d;
    public int e;
    public boolean f;
    public boolean g;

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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            try {
                C1220130hkO.LIZJ(this, currentFocus);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.for64.bot40", "fin1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            currentFocus.clearFocus();
        }
        super.finish();
        overridePendingTransition(R.anim.fade_bottom_in, R.anim.fade_bottom_out);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!this.f) {
            int i = this.e;
            if (i == 8) {
                Aweme aweme = this.d;
                AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
                JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(this, aweme);
                anonymousClass1980.getClass();
                AnonymousClass1980.LJJLL(this, aweme, "click_cancel", jSONObjectLJIIL);
            } else if (i == 2 || i == 10) {
                Aweme aweme2 = this.d;
                AnonymousClass1980 anonymousClass19802 = AnonymousClass1980.LIZ;
                JSONObject jSONObjectLJIIL2 = AnonymousClass1980.LJIIL(this, aweme2);
                anonymousClass19802.getClass();
                AnonymousClass1980.LJJLJLI(this, aweme2, "click_cancel", jSONObjectLJIIL2);
            }
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.vie3.for64.bot40", "com_ss_android_ugc_aweme_commercialize_views_form_BottomFormDialogV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.vie3.for64.bot40", "com_ss_android_ugc_aweme_commercialize_views_form_BottomFormDialogV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void dismiss(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        finish();
    }

    @Subscribe
    public final void onEvent(C1494550ot0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DmtToast.makePositiveToast(ApplicationHolder.getApplication(), getString(R.string.__res_0x7f1186c5)).show();
        this.f = true;
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objLoad;
        Aweme awemeById;
        String name = BottomFormDialogV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00de);
        getWindow().setSoftInputMode(19);
        EventBusWrapper.register(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String string = extras.getString("url", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.c = StringsKt__StringsKt.trim((CharSequence) string).toString();
            this.e = extras.getInt("click_from");
            String string2 = extras.getString("aweme_id", "");
            if (AwemeService.LJIJI().LJI(string2) != null) {
                awemeById = AwemeService.LJIJI().LJI(string2);
            } else {
                awemeById = AwemeService.LJIJI().getAwemeById(string2);
            }
            this.d = awemeById;
        }
        this.a = (FrameLayout) findViewById(R.id.v9n);
        View viewFindViewById = findViewById(R.id.v9k);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        IRifleContainerViewHandler iRifleContainerViewHandler = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4563));
        final FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(this.c, new ContainerViewStrategy() { // from class: X.0kak
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return false;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return frameLayout;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return frameLayout.getContext();
                }
            });
            rifleLoaderBuilderWith.LJFF = new BulletWebViewClient() { // from class: X.0kal
                @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    BottomFormDialogV2 bottomFormDialogV2 = this.b;
                    if (bottomFormDialogV2.g) {
                        return;
                    }
                    int i = bottomFormDialogV2.e;
                    if (i == 8) {
                        Aweme aweme = bottomFormDialogV2.d;
                        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
                        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(bottomFormDialogV2, aweme);
                        anonymousClass1980.getClass();
                        AnonymousClass1980.LJJLL(bottomFormDialogV2, aweme, "load_fail", jSONObjectLJIIL);
                        this.b.g = true;
                        return;
                    }
                    if (i != 2 && i != 10) {
                        return;
                    }
                    AnonymousClass1980.LJJIL(bottomFormDialogV2, bottomFormDialogV2.d);
                    this.b.g = true;
                }

                @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    BottomFormDialogV2 bottomFormDialogV2 = this.b;
                    int i = bottomFormDialogV2.e;
                    if (i == 8) {
                        Aweme aweme = bottomFormDialogV2.d;
                        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
                        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(bottomFormDialogV2, aweme);
                        anonymousClass1980.getClass();
                        AnonymousClass1980.LJJLL(bottomFormDialogV2, aweme, "load_fail", jSONObjectLJIIL);
                        return;
                    }
                    if (i != 2 && i != 10) {
                        return;
                    }
                    AnonymousClass1980.LJJIL(bottomFormDialogV2, bottomFormDialogV2.d);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    BottomFormDialogV2 bottomFormDialogV2 = this.b;
                    int i2 = bottomFormDialogV2.e;
                    if (i2 == 8) {
                        Aweme aweme = bottomFormDialogV2.d;
                        AnonymousClass1980 anonymousClass1980 = AnonymousClass1980.LIZ;
                        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(bottomFormDialogV2, aweme);
                        anonymousClass1980.getClass();
                        AnonymousClass1980.LJJLL(bottomFormDialogV2, aweme, "load_fail", jSONObjectLJIIL);
                        return;
                    }
                    if (i2 != 2 && i2 != 10) {
                        return;
                    }
                    AnonymousClass1980.LJJIL(bottomFormDialogV2, bottomFormDialogV2.d);
                }
            };
            rifleLoaderBuilderWith.params(getIntent().getExtras());
            rifleLoaderBuilderWith.uriLoadDelegate(new IBulletLifeCycle.Base() { // from class: X.0XWk
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    View viewRealView;
                    WebView webView;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                        WebSettings settings = webView.getSettings();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(settings.getUserAgentString());
                        sb.append("/RevealType/Dialog");
                        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, StringBuilderCache.release(sb));
                        webView.setLayerType(1, null);
                    }
                }
            });
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                objLoad = rifleLoaderBuilderWith.load();
            } else {
                objLoad = null;
            }
            if (objLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) objLoad;
            }
            this.b = iRifleContainerViewHandler;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), BottomFormDialogV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
