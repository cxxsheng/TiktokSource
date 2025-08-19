package com.ss.android.ugc.aweme.commercialize.views.cards;

import X.AnonymousClass1938;
import X.AnonymousClass1961;
import X.AnonymousClass1962;
import X.AnonymousClass1964;
import X.AnonymousClass1965;
import X.C1069280dp5;
import X.C10788043r;
import X.C1556830qVS;
import X.C1557070qVq;
import X.C1757310vio;
import X.C195K;
import X.C19779812Kj;
import X.InterfaceC1333190kgk;
import X.InterfaceC1556880qVX;
import Y.ACListenerS41S0100000_3;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.commercialize.views.cards.AdHalfWebPageFragment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdHalfWebPageFragment extends AbsFragment implements C195K {
    public static final AnonymousClass1965 Companion = new Object() { // from class: X.1965
    };
    public ContextProviderFactory contextProvider;
    public boolean isShowed;
    public C1557070qVq loadListener;
    public InterfaceC1333190kgk mCallback;
    public AnonymousClass1962 mWebView;
    public boolean pendingForceLoad;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mWebViewContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 268));
    public final Lazy mWebViewCover$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 269));
    public final Lazy mCloseBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 267));
    public final C1757310vio mLoadDelegate = new C1757310vio();
    public int closeBtnRes = R.drawable.__res_0x7f083230;
    public String url = "";
    public final AnonymousClass1964 loadLynxListener = new AnonymousClass1964();
    public final AnonymousClass1961 urlLoadListener = new IBulletLifeCycle.Base() { // from class: X.1961
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
            InterfaceC1333190kgk interfaceC1333190kgk = this.a.mCallback;
            if (interfaceC1333190kgk != null) {
                interfaceC1333190kgk.LIZIZ(-1, e.getMessage());
            }
            AdHalfWebPageFragment adHalfWebPageFragment = this.a;
            adHalfWebPageFragment.loadLynxListener.a = true;
            C1557070qVq c1557070qVq = adHalfWebPageFragment.loadListener;
            if (c1557070qVq != null) {
                c1557070qVq.LIZLLL = true;
            }
        }
    };

    @Override // X.C195K
    public LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commercialize/views/cards/AdHalfWebPageFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AdHalfWebPageFragment";
    }

    @Override // X.C195K
    public void onAdCardActionReady() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.C195K
    public boolean loadLynxError() {
        return this.loadLynxListener.a;
    }

    @Override // X.C195K
    public boolean loadLynxSuccess() {
        return this.loadLynxListener.b;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final ImageView getMCloseBtn() {
        return (ImageView) this.mCloseBtn$delegate.getValue();
    }

    private final ViewGroup getMWebViewContainer() {
        return (ViewGroup) this.mWebViewContainer$delegate.getValue();
    }

    private final View getMWebViewCover() {
        return (View) this.mWebViewCover$delegate.getValue();
    }

    @Override // X.C195K
    public JSONArray errorCache() {
        C1557070qVq c1557070qVq = this.loadListener;
        if (c1557070qVq != null) {
            return c1557070qVq.LIZIZ;
        }
        return null;
    }

    @Override // X.C195K
    public View getWebView() {
        AnonymousClass1962 anonymousClass1962 = this.mWebView;
        if (anonymousClass1962 != null) {
            return anonymousClass1962.LIZJ();
        }
        return null;
    }

    @Override // X.C195K
    public boolean loadError() {
        C1557070qVq c1557070qVq = this.loadListener;
        if (c1557070qVq != null) {
            return c1557070qVq.LIZLLL;
        }
        return false;
    }

    @Override // X.C195K
    public void loadNow() {
        if (this.mWebView == null) {
            this.pendingForceLoad = true;
        } else {
            load(true);
        }
    }

    @Override // X.C195K
    public boolean loadSuccess() {
        C1557070qVq c1557070qVq = this.loadListener;
        if (c1557070qVq != null) {
            return c1557070qVq.LIZJ;
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C1757310vio c1757310vio = this.mLoadDelegate;
        AdCardLoadDelegate$load$loadRunnable$1 adCardLoadDelegate$load$loadRunnable$1 = c1757310vio.LIZIZ;
        if (adCardLoadDelegate$load$loadRunnable$1 != null) {
            QmiHandler.removeCallbacks2(c1757310vio.LIZ, adCardLoadDelegate$load$loadRunnable$1);
        }
        c1757310vio.LIZIZ = null;
        AnonymousClass1962 anonymousClass1962 = this.mWebView;
        if (anonymousClass1962 != null) {
            anonymousClass1962.destroy();
        }
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // X.C195K
    public void initCloseBtnRes(int i) {
        setCloseBtnRes(i);
    }

    @Override // X.C195K
    public void setContextProvider(ContextProviderFactory contextProviderFactory) {
        this.contextProvider = contextProviderFactory;
    }

    private final void initLoadListener(final String str) {
        this.loadListener = new C1557070qVq(str) { // from class: X.1963
            @Override // X.C1557070qVq
            public final void LJII() {
                InterfaceC1333190kgk interfaceC1333190kgk;
                SSWebView sSWebViewLIZJ;
                WebSettings settings;
                AnonymousClass1962 anonymousClass1962 = this.mWebView;
                if (anonymousClass1962 != null && (sSWebViewLIZJ = anonymousClass1962.LIZJ()) != null && (settings = sSWebViewLIZJ.getSettings()) != null) {
                    settings.setTextZoom(100);
                }
                AnonymousClass1962 anonymousClass19622 = this.mWebView;
                if (anonymousClass19622 != null) {
                    anonymousClass19622.hideLoadingView();
                }
                AdHalfWebPageFragment adHalfWebPageFragment = this;
                if (adHalfWebPageFragment.isShowed && (interfaceC1333190kgk = adHalfWebPageFragment.mCallback) != null) {
                    interfaceC1333190kgk.LIZJ();
                }
            }
        };
    }

    @Override // X.C195K
    public void initCallback(InterfaceC1333190kgk callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
    }

    public final void setCloseBtnRes(int i) {
        if (i == 0) {
            return;
        }
        this.closeBtnRes = i;
    }

    @Override // X.C195K
    public void setCloseBtnVisibility(int i) {
        getMCloseBtn().setVisibility(i);
    }

    @Override // X.C195K
    public void enableScrollWebViewInside(boolean z) {
        AnonymousClass1962 anonymousClass1962;
        if (isViewValid() && (anonymousClass1962 = this.mWebView) != null) {
            anonymousClass1962.setCanScrollVertically(z);
        }
    }

    @Override // X.C195K
    public void hide(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.C195K
    public void loadUrl(String str) {
        AnonymousClass1962 anonymousClass1962;
        if (!TextUtils.isEmpty(str) && (anonymousClass1962 = this.mWebView) != null) {
            anonymousClass1962.loadUrl(str);
        }
    }

    @JvmStatic
    public static final AdHalfWebPageFragment newInstance(Bundle bundle) {
        Companion.getClass();
        if (bundle == null) {
            return null;
        }
        AdHalfWebPageFragment adHalfWebPageFragment = new AdHalfWebPageFragment();
        adHalfWebPageFragment.setArguments(bundle);
        return adHalfWebPageFragment;
    }

    private final void sendFollowStatusChange(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("follow_status", i);
            sendJsEvent("videoFollowStatusUpdate", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.car4.adh10", "senfolstacha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C195K
    public void enableTouchWebViewInside(boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (z) {
            getMWebViewCover().setVisibility(8);
        } else {
            getMWebViewCover().setVisibility(0);
        }
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        sendFollowStatusChange(status.getFollowStatus());
    }

    @Override // X.C195K
    public void setCloseButtonOffsetTop(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getMCloseBtn().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin += i;
            getMCloseBtn().requestLayout();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C195K
    public void show(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        this.isShowed = true;
        sendJsEvent("webViewDidShow", new JSONObject());
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.show(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C1557070qVq c1557070qVq = this.loadListener;
        if (c1557070qVq != null && c1557070qVq.LIZJ) {
            InterfaceC1333190kgk interfaceC1333190kgk = this.mCallback;
            if (interfaceC1333190kgk != null) {
                interfaceC1333190kgk.LIZJ();
                return;
            }
            return;
        }
        AnonymousClass1962 anonymousClass1962 = this.mWebView;
        if (anonymousClass1962 == null) {
            return;
        }
        anonymousClass1962.showLoadingView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void load(final boolean r13) {
        /*
            r12 = this;
            android.os.Bundle r1 = r12.getArguments()
            r2 = 0
            if (r1 == 0) goto L8e
            java.lang.String r0 = "aweme_id"
            java.lang.String r1 = r1.getString(r0)
            if (r1 == 0) goto L8e
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAwemeById(r1)
        L17:
            android.os.Bundle r1 = r12.getArguments()
            r7 = 0
            if (r1 == 0) goto L8c
            java.lang.String r0 = "is_live"
            boolean r1 = r1.getBoolean(r0, r7)
            r0 = 1
            if (r1 != r0) goto L8c
        L27:
            java.lang.String r6 = "卡片开始加载"
            java.lang.String r5 = "卡片"
            java.lang.String r4 = ", url = "
            if (r0 == 0) goto L90
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "enable_ad_live_card_show_un_delayed"
            boolean r0 = r1.getBooleanValue(r0, r7)
            if (r0 == 0) goto L90
            X.0vio r8 = r12.mLoadDelegate
            X.1962 r9 = r12.mWebView
            java.lang.String r7 = r12.url
            r8.getClass()
            X.C21426618mT.LIZ(r5, r6)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LIZ
            com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum r1 = com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_V1_CARD
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.START_LOAD
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LJII(r3, r1, r0, r2)
            long r5 = java.lang.System.currentTimeMillis()
            if (r9 == 0) goto L59
            r9.loadUrl(r7)
        L59:
            boolean r0 = com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp.LIZ()
            if (r0 != 0) goto L8b
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r5
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "webview.loadUrl cost "
            r3.append(r0)
            r3.append(r1)
            r3.append(r4)
            r3.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r8.LIZ(r0)
            com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger r0 = com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger.LIZ
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.getClass()
            java.lang.String r0 = "card_load_url_duration"
            com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger.LIZ(r1, r0)
        L8b:
            return
        L8c:
            r0 = 0
            goto L27
        L8e:
            r3 = r2
            goto L17
        L90:
            X.0vio r7 = r12.mLoadDelegate
            X.1962 r11 = r12.mWebView
            java.lang.String r8 = r12.url
            X.0kgk r10 = r12.mCallback
            r7.getClass()
            X.C21426618mT.LIZ(r5, r6)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LIZ
            com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum r1 = com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_V1_CARD
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper$CommonProcess r0 = com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.CommonProcess.START_LOAD
            com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper.LJII(r3, r1, r0, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "delayLoadDuration = "
            r1.append(r0)
            r3 = 300(0x12c, float:4.2E-43)
            r1.append(r3)
            r1.append(r4)
            r1.append(r8)
            java.lang.String r0 = ", force = "
            r1.append(r0)
            r9 = r13
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.LIZ(r0)
            com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1 r6 = new com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1
            r6.<init>()
            if (r9 != 0) goto Le4
            com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1 r1 = r7.LIZIZ
            if (r1 == 0) goto Ldb
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r7.LIZ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)
        Ldb:
            r7.LIZIZ = r6
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r7.LIZ
            long r0 = (long) r3
            r2.postDelayed(r6, r0)
            return
        Le4:
            com.ss.android.ugc.aweme.commercialize.utils.AdCardLoadDelegate$load$loadRunnable$1 r1 = r7.LIZIZ
            if (r1 == 0) goto Lef
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r7.LIZ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)
            r7.LIZIZ = r2
        Lef:
            r6.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.cards.AdHalfWebPageFragment.load(boolean):void");
    }

    private final void initViews(View view) {
        C1556830qVS c1556830qVSLIZ;
        Drawable drawable;
        C19779812Kj c19779812Kj = C19779812Kj.LIZ;
        c19779812Kj.getClass();
        InterfaceC1556880qVX value = C19779812Kj.LIZLLL.getValue(c19779812Kj, C19779812Kj.LIZIZ[1]);
        BulletContainerView view2 = null;
        if (value != null) {
            c1556830qVSLIZ = value.LIZ(getActivity(), getArguments(), this, this.loadListener, this.loadLynxListener, this.urlLoadListener);
        } else {
            c1556830qVSLIZ = null;
        }
        this.mWebView = c1556830qVSLIZ;
        ViewGroup mWebViewContainer = getMWebViewContainer();
        AnonymousClass1962 anonymousClass1962 = this.mWebView;
        if (anonymousClass1962 != null) {
            view2 = anonymousClass1962.getView();
        }
        mWebViewContainer.addView(view2);
        AnonymousClass1962 anonymousClass19622 = this.mWebView;
        if (anonymousClass19622 != null) {
            anonymousClass19622.setEnableScrollControl(true);
        }
        AnonymousClass1962 anonymousClass19623 = this.mWebView;
        if (anonymousClass19623 != null) {
            anonymousClass19623.setCanScrollVertically(false);
        }
        AnonymousClass1962 anonymousClass19624 = this.mWebView;
        if (anonymousClass19624 != null) {
            anonymousClass19624.LIZIZ();
        }
        AnonymousClass1962 anonymousClass19625 = this.mWebView;
        if (anonymousClass19625 != null) {
            anonymousClass19625.setContextProvider(this.contextProvider);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("FE_HANDLE_CARD_CLICK")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMWebViewCover(), new ACListenerS41S0100000_3(this, 299));
        }
        getMCloseBtn().setImageResource(this.closeBtnRes);
        int i = this.closeBtnRes;
        if (i == R.drawable.__res_0x7f083235) {
            getMCloseBtn().setPadding(UnitUtils.dp2px(12.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(7.0d));
        } else if (i == R.drawable.__res_0x7f083231) {
            ViewGroup.LayoutParams layoutParams = getMCloseBtn().getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(44.0d);
            layoutParams.height = UnitUtils.dp2px(44.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMCloseBtn(), layoutParams);
            getMCloseBtn().setPadding(UnitUtils.dp2px(22.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(10.0d), UnitUtils.dp2px(24.0d));
        } else if (i == R.drawable.__res_0x7f083233) {
            Resources resources = getResources();
            int i2 = this.closeBtnRes;
            AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
            if (resources != null && (drawable = resources.getDrawable(i2)) != null) {
                drawable.setAutoMirrored(true);
                if (C1069280dp5.LIZ(getContext())) {
                    getMCloseBtn().setImageDrawable(drawable);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = getMCloseBtn().getLayoutParams();
            int iDp2px = UnitUtils.dp2px(40.0d);
            layoutParams2.width = iDp2px;
            layoutParams2.height = iDp2px;
            getMCloseBtn().setPadding(0, 0, 0, 0);
        } else if (i == R.drawable.__res_0x7f083232) {
            ImageView mCloseBtn = getMCloseBtn();
            mCloseBtn.getLayoutParams().width = UnitUtils.dp2px(36.0d);
            mCloseBtn.getLayoutParams().height = UnitUtils.dp2px(36.0d);
            int iDp2px2 = UnitUtils.dp2px(12.0d);
            mCloseBtn.setPadding(iDp2px2, iDp2px2, iDp2px2, iDp2px2);
        } else if (i == R.drawable.__res_0x7f08323b) {
            ImageView mCloseBtn2 = getMCloseBtn();
            int iDp2px3 = UnitUtils.dp2px(44.0d);
            int iDp2px4 = UnitUtils.dp2px(44.0d);
            int iDp2px5 = UnitUtils.dp2px(17.7d);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iDp2px3, iDp2px4);
            layoutParams3.gravity = 8388693;
            layoutParams3.bottomMargin = (int) UIUtils.dip2Px(mCloseBtn2.getContext(), 8.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mCloseBtn2, layoutParams3);
            mCloseBtn2.setPadding(iDp2px5, iDp2px5, iDp2px5, iDp2px5);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCloseBtn(), new ACListenerS41S0100000_3(this, 300));
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("should_hide_close_btn", false)) {
            getMCloseBtn().setVisibility(8);
        }
        C10788043r.LIZ(getMCloseBtn());
    }

    @Override // X.C195K
    public void detach(ViewGroup viewGroup, FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.C195K
    public void sendJsEvent(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnonymousClass1962 anonymousClass1962 = this.mWebView;
        if (anonymousClass1962 != null) {
            anonymousClass1962.sendJsEvent(event, jSONObject);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("url", "")) != null && (string2 = StringsKt__StringsKt.trim((CharSequence) string).toString()) != null) {
            str = string2;
        }
        this.url = str;
        initLoadListener(str);
        initViews(view);
        load(this.pendingForceLoad);
        this.pendingForceLoad = false;
        InterfaceC1333190kgk interfaceC1333190kgk = this.mCallback;
        if (interfaceC1333190kgk != null) {
            interfaceC1333190kgk.onLoadStart();
        }
        EventBusWrapper.register(this);
    }

    @Override // X.C195K
    public void attach(ViewGroup viewGroup, FragmentManager fragmentManager, String str) {
        if (viewGroup == null || fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(viewGroup.getId(), this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View viewLIZLLL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity == null || (viewLIZLLL = AdViewPreloadServiceImpl.LJ().LIZLLL(activity, R.layout.__res_0x7f0d126d, "FeedAd_AdHalfPage", viewGroup, false, 0)) == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d126d, viewGroup, false);
        }
        return viewLIZLLL;
    }
}
