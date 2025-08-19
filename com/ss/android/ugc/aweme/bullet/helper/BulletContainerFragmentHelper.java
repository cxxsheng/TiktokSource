package com.ss.android.ugc.aweme.bullet.helper;

import X.AbstractC1549270qJG;
import X.C0LYW;
import X.C1526730piu;
import X.C1541590q6s;
import X.C1547710qGk;
import X.C1547720qGl;
import X.C1549160qJ5;
import X.C1549370qJQ;
import X.C1553050qPM;
import X.InterfaceC1549710qJy;
import X.RunnableC1297180jkf;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.bullet.helper.BulletContainerFragmentHelper;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletContainerFragmentHelper implements InterfaceC1549710qJy {
    public static final Lazy<BulletContainerFragmentHelper> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(263));

    @Override // X.InterfaceC1549710qJy
    public final void LIZIZ(C1547710qGk fragment, RunnableC1297180jkf iBack) {
        AbstractC1549270qJG abstractC1549270qJG;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(iBack, "iBack");
        IBulletRootContainer iBulletRootContainerWV = fragment.wV();
        if ((iBulletRootContainerWV instanceof AdBulletRootContainer) && (abstractC1549270qJG = (AbstractC1549270qJG) iBulletRootContainerWV) != null) {
            abstractC1549270qJG.R = iBack;
        }
    }

    public static void LIZLLL(C1547710qGk fragment, String str, final Function1 function1) {
        AbstractC1549270qJG abstractC1549270qJG;
        AdWebStatBusiness adWebStatBusiness;
        String string;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (str != null && str.length() != 0) {
            Bundle arguments = fragment.getArguments();
            if (arguments != null && (string = arguments.getString("qpon_landing_bg_url")) != null) {
                str = string;
            }
            Bundle arguments2 = fragment.getArguments();
            if (arguments2 == null) {
                arguments2 = new Bundle();
            }
            Context activity = fragment.getActivity();
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
            if (activity == null) {
                activity = AppContextManager.INSTANCE.getApplicationContext();
            }
            fragment.loadUri(BulletUriBuilder.LIZIZ(str, listListOf, arguments2, new C1526730piu(activity)), arguments2, new IBulletLifeCycle.Base() { // from class: X.0XWd
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    WebView webView;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    View viewRealView = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    }
                    if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                        webView.clearHistory();
                    }
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            });
            IBulletRootContainer iBulletRootContainerWV = fragment.wV();
            if ((iBulletRootContainerWV instanceof AdBulletRootContainer) && (abstractC1549270qJG = (AbstractC1549270qJG) iBulletRootContainerWV) != null && (adWebStatBusiness = (AdWebStatBusiness) abstractC1549270qJG.b.get(AdWebStatBusiness.class)) != null) {
                adWebStatBusiness.LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC1549710qJy
    public final C1547710qGk LIZ(Activity activity, String str, Bundle params) {
        AbstractC1549270qJG abstractC1549270qJG;
        String url = str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(url, "url");
        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
        String string = params.getString("qpon_landing_bg_url");
        if (string != null) {
            url = string;
        }
        C1547710qGk c1547710qGk = new C1547710qGk();
        C1547720qGl c1547720qGl = new C1547720qGl(c1547710qGk);
        String bid = iBulletServiceCreateIBulletServicebyMonsterPlugin.getBulletBid();
        Intrinsics.checkNotNullParameter(bid, "bid");
        c1547720qGl.LIZ.bind(bid);
        C1541590q6s c1541590q6s = new C1541590q6s(activity);
        c1547720qGl.LIZIZ = c1541590q6s;
        c1547720qGl.LIZ.c = c1541590q6s;
        c1547720qGl.LIZJ = "ad_commerce";
        c1547720qGl.LIZ.getClass();
        c1547720qGl.LIZ();
        boolean z = true;
        if (url.length() == 0 || !C1549370qJQ.LIZ(Uri.parse(url), params)) {
            z = false;
        }
        AdBulletRootContainer adBulletRootContainer = null;
        if (z) {
            final C0LYW c0lyw = new C0LYW(activity);
            c0lyw.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0lyw.getResources(), R.color.__res_0x7f0616e6));
            IBulletRootContainer iBulletRootContainerWV = c1547710qGk.wV();
            if ((iBulletRootContainerWV instanceof AbstractC1549270qJG) && (abstractC1549270qJG = (AbstractC1549270qJG) iBulletRootContainerWV) != null) {
                abstractC1549270qJG.G = new BulletWebChromeClient() { // from class: X.0qJw
                    @Override // android.webkit.WebChromeClient
                    public final void onProgressChanged(WebView webView, int i) {
                        String url2;
                        if (webView != null && (url2 = webView.getUrl()) != null && url2.length() != 0 && !Intrinsics.areEqual(url2, "about:blank")) {
                            if (i == 100) {
                                c0lyw.setVisibility(8);
                            } else {
                                c0lyw.setVisibility(0);
                                c0lyw.setProgress(i);
                            }
                        }
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0lyw, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(activity, 2.0f)));
            c1547710qGk.d = c0lyw;
        } else {
            IBulletContainer.DefaultImpls.setLoadingView$default(c1547710qGk, BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(activity), 0, 0, 0, 0, 0, 62, null);
        }
        C1553050qPM c1553050qPM = new C1553050qPM();
        IBulletRootContainer iBulletRootContainerWV2 = c1547710qGk.wV();
        if (iBulletRootContainerWV2 instanceof AdBulletRootContainer) {
            adBulletRootContainer = (AdBulletRootContainer) iBulletRootContainerWV2;
        }
        c1553050qPM.LIZ(adBulletRootContainer, activity, params);
        c1547710qGk.setArguments(params);
        c1547710qGk.getSchemaModelUnionBeforeLoad(BulletUriBuilder.LIZIZ(url, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), params, new C1526730piu(activity)), params, C1549160qJ5.class);
        return c1547710qGk;
    }

    @Override // X.InterfaceC1549710qJy
    public final void LIZJ(FragmentManager fm, final C1547710qGk fragment, final String str, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof C1547710qGk) && fragment.isViewValid()) {
            LIZLLL(fragment, str, function1);
        } else {
            fm.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0qJx
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fm2, Fragment f, View v, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(fm2, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    Intrinsics.checkNotNullParameter(v, "v");
                    super.onFragmentViewCreated(fm2, f, v, bundle);
                    BulletContainerFragmentHelper bulletContainerFragmentHelper = this.a;
                    C1547710qGk adBrowserContainerFragment = fragment;
                    bulletContainerFragmentHelper.getClass();
                    Intrinsics.checkNotNullParameter(adBrowserContainerFragment, "adBrowserContainerFragment");
                    if ((adBrowserContainerFragment instanceof C1547710qGk) && adBrowserContainerFragment.isViewValid()) {
                        BulletContainerFragmentHelper bulletContainerFragmentHelper2 = this.a;
                        C1547710qGk c1547710qGk = fragment;
                        String str2 = str;
                        Function1<Boolean, Unit> function12 = function1;
                        bulletContainerFragmentHelper2.getClass();
                        BulletContainerFragmentHelper.LIZLLL(c1547710qGk, str2, function12);
                    }
                    fm2.unregisterFragmentLifecycleCallbacks(this);
                }
            }, false);
        }
    }
}
