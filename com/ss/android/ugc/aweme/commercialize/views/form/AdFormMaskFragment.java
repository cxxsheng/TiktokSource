package com.ss.android.ugc.aweme.commercialize.views.form;

import X.C10787043q;
import X.C1494550ot0;
import X.C1567880qnH;
import X.C19CE;
import X.C19CH;
import X.C19CK;
import X.C215169192m;
import X.C21615119bm;
import X.C546000LMt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS68S0100000_31;
import Y.ATListenerS649S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.event.AdCardClose;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.views.form.AdFormMaskFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AdFormMaskFragment extends AbsFragment {
    public static final C215169192m Companion = new Object() { // from class: X.192m
    };
    public boolean commitSuccess;
    public boolean cssInjectionFinish;
    public boolean loadFailed;
    public DmtTextView mAdBtn;
    public C19CK mAdFormBrowserInternalListener;
    public Aweme mAweme;
    public DmtTextView mCountdownBtn;
    public DmtTextView mReplayBtn;
    public ViewGroup mRootView;
    public C19CE maskAutoReplayDelegate;
    public FrameLayout rifleContainerView;
    public IRifleContainerViewHandler rifleHandler;
    public boolean useCssInjection;
    public View.OnTouchListener webOnTouchListener;
    public BulletWebViewClient rifleWebViewClient = new BulletWebViewClient();
    public String url = "";
    public C21615119bm mAdViewController = new C21615119bm();

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commercialize/views/form/AdFormMaskFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AdFormMaskFragment";
    }

    public final C19CK getMAdFormBrowserInternalListener() {
        return this.mAdFormBrowserInternalListener;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Window window;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(18);
        }
    }

    public final void onHide() {
        C19CH c19ch;
        C19CE c19ce = this.maskAutoReplayDelegate;
        if (c19ce != null && (c19ch = c19ce.LIZJ) != null) {
            c19ch.LIZIZ.cancel();
            c19ch.LIZ.onCancel();
        }
    }

    public final void mobForm() {
        if (!this.loadFailed && !this.cssInjectionFinish) {
            FeedRawAdLogServiceImpl.LJLLI().LJJLJ(getContext(), this.mAweme, new LinkedHashMap());
            FeedRawAdLogServiceImpl.LJLLI().LJIILIIL(getContext(), this.mAweme);
            this.cssInjectionFinish = true;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C19CK c19ck = this.mAdFormBrowserInternalListener;
        if (c19ck != null && !this.loadFailed) {
            c19ck.LIZJ(this.commitSuccess);
        }
        Context context = getContext();
        int iHashCode = 0;
        C546000LMt c546000LMt = new C546000LMt(false);
        if ((context instanceof Activity) && context != null) {
            iHashCode = context.hashCode();
        }
        c546000LMt.LIZIZ = iHashCode;
        EventBusWrapper.post(c546000LMt);
    }

    public final void setMAdFormBrowserInternalListener(C19CK c19ck) {
        this.mAdFormBrowserInternalListener = c19ck;
    }

    @Subscribe
    public final void onEvent(AdCardClose adCardClose) {
        Intrinsics.checkNotNullParameter(adCardClose, "adCardClose");
        C19CK c19ck = this.mAdFormBrowserInternalListener;
        if (c19ck != null) {
            c19ck.LJ();
        }
    }

    public final void cssInject(WebView webView) {
        if (webView == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript:(function extra(){var aa =document.createElement(\"link\");aa.type='text/css'; aa.rel='stylesheet'; aa.href='https://s3b.bytecdn.cn/ies/static/style/douyin/form.css?=12344567771';document.getElementsByTagName(\"head\")[0].appendChild(aa);})();");
        TimonTransmit.android_view_View_postDelayed(webView, new Runnable() { // from class: X.19CI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout = this.a.rifleContainerView;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                this.a.mobForm();
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Subscribe
    public final void onEvent(C1494550ot0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getActivity() != null) {
            DmtToast.makePositiveToast(getActivity(), getString(R.string.__res_0x7f1186c5)).show();
        }
        this.commitSuccess = true;
        C19CK c19ck = this.mAdFormBrowserInternalListener;
        if (c19ck != null) {
            c19ck.LJ();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Aweme awemeById;
        Window window;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("url", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.url = StringsKt__StringsKt.trim((CharSequence) string).toString();
            this.useCssInjection = arguments.getBoolean("use_css_injection", false);
            String string2 = arguments.getString("aweme_id", "");
            if (AwemeService.LJIJI().LJI(string2) != null) {
                awemeById = AwemeService.LJIJI().LJI(string2);
            } else {
                awemeById = AwemeService.LJIJI().getAwemeById(string2);
            }
            this.mAweme = awemeById;
            C21615119bm c21615119bm = new C21615119bm();
            this.mAdViewController = c21615119bm;
            c21615119bm.LIZJ(getContext(), this.mAweme);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C1567880qnH adCardStatus) {
        View viewRealView;
        int iHashCode;
        C19CK c19ck;
        Intrinsics.checkNotNullParameter(adCardStatus, "adCardStatus");
        IWebKitViewService iWebKitViewService = this.rifleWebViewClient.a;
        if (iWebKitViewService != null) {
            viewRealView = iWebKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView != null) {
            iHashCode = viewRealView.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == adCardStatus.LJ && (c19ck = this.mAdFormBrowserInternalListener) != null) {
            int i = adCardStatus.LIZ;
            if (i != 0) {
                if (i == 1) {
                    c19ck.LIZLLL();
                    FrameLayout frameLayout = this.rifleContainerView;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    mobForm();
                    return;
                }
                return;
            }
            c19ck.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.19C9, java.lang.Object] */
    private final void initView(View view) {
        final ?? r5 = new Runnable() { // from class: X.19C9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedRawAdLogServiceImpl.LJLLI().LJIL(this.a.getContext(), this.a.mAweme);
                C19CK mAdFormBrowserInternalListener = this.a.getMAdFormBrowserInternalListener();
                if (mAdFormBrowserInternalListener != null) {
                    mAdFormBrowserInternalListener.LJ();
                }
            }
        };
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        this.mRootView = viewGroup;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2((Object) r5, 1695));
        this.rifleContainerView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9n);
        this.rifleWebViewClient = new BulletWebViewClient() { // from class: X.19CD
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                C19CK mAdFormBrowserInternalListener = this.b.getMAdFormBrowserInternalListener();
                if (mAdFormBrowserInternalListener != null) {
                    AdFormMaskFragment adFormMaskFragment = this.b;
                    mAdFormBrowserInternalListener.LIZ();
                    if (adFormMaskFragment.useCssInjection) {
                        adFormMaskFragment.cssInject(webView);
                        mAdFormBrowserInternalListener.LIZLLL();
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                AdFormMaskFragment adFormMaskFragment = this.b;
                adFormMaskFragment.loadFailed = true;
                C19CK mAdFormBrowserInternalListener = adFormMaskFragment.getMAdFormBrowserInternalListener();
                if (mAdFormBrowserInternalListener != null) {
                    mAdFormBrowserInternalListener.LIZIZ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                AdFormMaskFragment adFormMaskFragment = this.b;
                adFormMaskFragment.loadFailed = true;
                C19CK mAdFormBrowserInternalListener = adFormMaskFragment.getMAdFormBrowserInternalListener();
                if (mAdFormBrowserInternalListener != null) {
                    mAdFormBrowserInternalListener.LIZIZ();
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mAdBtn = dmtTextView;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdBtn");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS68S0100000_31(this, 11));
        DmtTextView dmtTextView2 = this.mAdBtn;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdBtn");
            dmtTextView2 = null;
        }
        C10787043q.LIZ(dmtTextView2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mReplayBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mCountdownBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DmtTextView dmtTextView3 = this.mReplayBtn;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReplayBtn");
            dmtTextView3 = null;
        }
        C10787043q.LIZ(dmtTextView3);
        DmtTextView dmtTextView4 = this.mCountdownBtn;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCountdownBtn");
            dmtTextView4 = null;
        }
        C10787043q.LIZ(dmtTextView4);
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            DmtTextView dmtTextView5 = this.mCountdownBtn;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCountdownBtn");
                dmtTextView5 = null;
            }
            C19CE c19ce = new C19CE(aweme, dmtTextView5);
            this.maskAutoReplayDelegate = c19ce;
            this.webOnTouchListener = new ATListenerS649S0100000_44(c19ce, 3);
            ViewGroup viewGroup3 = this.mRootView;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                viewGroup2 = viewGroup3;
            }
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.19CB
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v6, types: [X.19CC] */
                @Override // java.lang.Runnable
                public final void run() {
                    int maskCountdown;
                    final C19CE c19ce2 = this.a.maskAutoReplayDelegate;
                    if (c19ce2 != null) {
                        final Runnable onFinish = r5;
                        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c19ce2.LIZ);
                        if (awemeRawAdLIZIZ != null && (maskCountdown = awemeRawAdLIZIZ.getMaskCountdown() * 1000) > 0) {
                            C19CH c19ch = new C19CH(maskCountdown, new C19CJ() { // from class: X.19CC
                                @Override // X.C19CJ
                                public final void onCancel() {
                                    TextView textView = c19ce2.LIZIZ;
                                    if (textView != null) {
                                        textView.setVisibility(8);
                                    }
                                }

                                @Override // X.C19CJ
                                public final void onStart() {
                                    TextView textView = c19ce2.LIZIZ;
                                    if (textView != null) {
                                        textView.setVisibility(0);
                                    }
                                }

                                @Override // X.C19CJ
                                public final void onFinish() {
                                    onFinish.run();
                                    TextView textView = c19ce2.LIZIZ;
                                    if (textView != null) {
                                        textView.setVisibility(8);
                                    }
                                }

                                @Override // X.C19CJ
                                public final void onTick(long j) {
                                    String string;
                                    int i = (int) ((j + LivePhotoEditExperiments.DEFAULT) / 1000);
                                    TextView textView = c19ce2.LIZIZ;
                                    if (textView != null) {
                                        Context context = textView.getContext();
                                        if (context != null) {
                                            string = context.getString(R.string.__res_0x7f112f4e, Integer.valueOf(i));
                                        } else {
                                            string = null;
                                        }
                                        textView.setText(string);
                                    }
                                }
                            });
                            c19ce2.LIZJ = c19ch;
                            C19CG c19cg = c19ch.LIZIZ;
                            if (c19cg != null) {
                                CallbackContextCarrier.captureAndSet(c19cg);
                            }
                            c19cg.start();
                            c19ch.LIZ.onStart();
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iHashCode;
        IRifleContainerHandler iRifleContainerHandlerLoad;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        final FrameLayout frameLayout = this.rifleContainerView;
        if (frameLayout != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(this.url, new ContainerViewStrategy() { // from class: X.19CL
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
            rifleLoaderBuilderWith.LJFF = this.rifleWebViewClient;
            rifleLoaderBuilderWith.uriLoadDelegate(new IBulletLifeCycle.Base() { // from class: X.0qK2
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    final SSWebView sSWebView;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    View viewRealView = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    }
                    if ((viewRealView instanceof SSWebView) && (sSWebView = (SSWebView) viewRealView) != null) {
                        final AdFormMaskFragment adFormMaskFragment = this.a;
                        if (adFormMaskFragment.useCssInjection) {
                            WebSettings settings = sSWebView.getSettings();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(settings.getUserAgentString());
                            sb.append("/RevealType/Dialog");
                            GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, StringBuilderCache.release(sb));
                        }
                        sSWebView.setWebViewEventDelegate(new SSWebView.WebViewEventDelegate() { // from class: X.0qK1
                            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                            public final boolean hasClickInTimeInterval() {
                                return SSWebView.WebViewEventDelegate.DefaultImpls.hasClickInTimeInterval(this);
                            }

                            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                            public final boolean onTouchEvent(MotionEvent event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                View.OnTouchListener onTouchListener = adFormMaskFragment.webOnTouchListener;
                                if (onTouchListener != null) {
                                    onTouchListener.onTouch(sSWebView, event);
                                }
                                return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
                            }

                            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                            public final boolean canScrollVertically(int i, boolean z) {
                                return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
                            }
                        });
                    }
                }
            });
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            } else {
                iRifleContainerHandlerLoad = null;
            }
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            } else {
                iRifleContainerViewHandler = null;
            }
            this.rifleHandler = iRifleContainerViewHandler;
        }
        Context context = getContext();
        C546000LMt c546000LMt = new C546000LMt(true);
        if ((context instanceof Activity) && context != null) {
            iHashCode = context.hashCode();
        } else {
            iHashCode = 0;
        }
        c546000LMt.LIZIZ = iHashCode;
        EventBusWrapper.post(c546000LMt);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d126c, viewGroup, false);
    }
}
