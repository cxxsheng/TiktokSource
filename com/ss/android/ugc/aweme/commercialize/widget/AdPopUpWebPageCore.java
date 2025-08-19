package com.ss.android.ugc.aweme.commercialize.widget;

import X.C1555720qTf;
import X.C1555760qTj;
import X.C1556480qUt;
import X.C1556520qUx;
import X.C1556540qUz;
import X.C19818112Zc;
import X.InterfaceC1555700qTd;
import X.InterfaceC1555870qTu;
import X.InterfaceC1555880qTv;
import X.InterfaceC1556530qUy;
import X.RunnableC1556490qUu;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService;
import com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdPopUpWebPageCore {
    public static final Map<String, WeakReference<Runnable>> LJIIJ = new HashMap();
    public final Fragment LIZ;
    public final Aweme LIZIZ;
    public final InterfaceC1556530qUy LIZJ;
    public C1555720qTf LIZLLL;
    public String LJ;
    public long LJFF;
    public final C1556480qUt LJI = new InterfaceC1555700qTd() { // from class: X.0qUt
        @Override // X.InterfaceC1555700qTd
        public final void LIZIZ() {
            AwemeRawAd awemeRawAdLIZIZ;
            InterfaceC1556530qUy interfaceC1556530qUy;
            Aweme aweme = this.LIZ.LIZIZ;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getMaskAutoShowWebType() == 4 && (interfaceC1556530qUy = this.LIZ.LIZJ) != null) {
                interfaceC1556530qUy.LJJII();
            }
        }

        @Override // X.InterfaceC1555700qTd
        public final void LIZJ() {
            AwemeRawAd awemeRawAdLIZIZ;
            AdPopUpWebPageCore adPopUpWebPageCore;
            InterfaceC1556530qUy interfaceC1556530qUy;
            Integer numValueOf;
            C1555780qTl actionMode;
            Aweme aweme = this.LIZ.LIZIZ;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getMaskAutoShowWebType() == 4 && (interfaceC1556530qUy = (adPopUpWebPageCore = this.LIZ).LIZJ) != null) {
                C1555720qTf c1555720qTf = adPopUpWebPageCore.LIZLLL;
                if (c1555720qTf != null && (actionMode = c1555720qTf.getActionMode()) != null) {
                    numValueOf = Integer.valueOf(actionMode.LJIIIIZZ);
                } else {
                    numValueOf = null;
                }
                interfaceC1556530qUy.LJJIFFI(numValueOf);
            }
        }

        @Override // X.InterfaceC1555700qTd
        public final void onHidden() {
            String str;
            AwemeRawAd awemeRawAdLIZIZ;
            boolean z;
            AwemeRawAd awemeRawAdLIZIZ2;
            AwemeRawAd awemeRawAdLIZIZ3;
            String str2;
            AwemeRawAd awemeRawAdLIZIZ4;
            InterfaceC1556530qUy interfaceC1556530qUy;
            AdPopUpWebPageCore adPopUpWebPageCore = this.LIZ;
            InterfaceC1556530qUy interfaceC1556530qUy2 = adPopUpWebPageCore.LIZJ;
            if (interfaceC1556530qUy2 != null) {
                interfaceC1556530qUy2.onHide();
            }
            if (AdPopUpWebPageCore.Companion.LIZJ(adPopUpWebPageCore.LIZIZ) && (interfaceC1556530qUy = adPopUpWebPageCore.LIZJ) != null) {
                interfaceC1556530qUy.LJJII();
            }
            C1555720qTf c1555720qTf = adPopUpWebPageCore.LIZLLL;
            if (c1555720qTf != null) {
                String str3 = "slide";
                if (C1555890qTw.LIZJ == 1) {
                    str = "slide";
                } else {
                    str = "slide_down";
                }
                C1555780qTl actionMode = c1555720qTf.getActionMode();
                Aweme aweme = adPopUpWebPageCore.LIZIZ;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                actionMode.getClass();
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getWebviewType() == 1 && actionMode.LIZJ == 2) {
                    z = true;
                } else {
                    z = false;
                }
                String str4 = "close";
                if (z) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Aweme aweme2 = adPopUpWebPageCore.LIZIZ;
                    if (aweme2 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ4.getWebviewPannelStyle() == 1) {
                        str2 = "close";
                    } else {
                        str2 = "landing_page";
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("landing_ad", AwemeRawAdExtensions.LIZIZ(adPopUpWebPageCore.LIZIZ), str2, null);
                    String str5 = adPopUpWebPageCore.LJ;
                    if (str5 != null) {
                        str = str5;
                    }
                    c19818112ZcLJ.LIZLLL(str, "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
                C1555780qTl actionMode2 = c1555720qTf.getActionMode();
                Aweme aweme3 = adPopUpWebPageCore.LIZIZ;
                if (aweme3 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                if (actionMode2.LIZIZ(awemeRawAdLIZIZ2)) {
                    IAdLogService iAdLogServiceLJI2 = AdLogService.LJI();
                    Aweme aweme4 = adPopUpWebPageCore.LIZIZ;
                    if (aweme4 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || awemeRawAdLIZIZ3.getWebviewPannelStyle() != 1) {
                        str4 = "landing_page";
                    }
                    C19818112Zc c19818112ZcLJ2 = iAdLogServiceLJI2.LJ("homepage_landing_ad", AwemeRawAdExtensions.LIZIZ(adPopUpWebPageCore.LIZIZ), str4, null);
                    String str6 = adPopUpWebPageCore.LJ;
                    if (str6 != null) {
                        str3 = str6;
                    }
                    c19818112ZcLJ2.LIZLLL(str3, "refer");
                    c19818112ZcLJ2.LJIIIZ();
                }
            }
            adPopUpWebPageCore.LIZJ(System.currentTimeMillis() - adPopUpWebPageCore.LJFF);
            this.LIZ.LJ = null;
        }

        @Override // X.InterfaceC1555700qTd
        public final void onShow() {
            AwemeRawAd awemeRawAdLIZIZ;
            AwemeRawAd awemeRawAdLIZIZ2;
            AwemeRawAd awemeRawAdLIZIZ3;
            InterfaceC1556530qUy interfaceC1556530qUy;
            Integer numValueOf;
            C1555780qTl actionMode;
            AdPopUpWebPageCore adPopUpWebPageCore = this.LIZ;
            InterfaceC1556530qUy interfaceC1556530qUy2 = adPopUpWebPageCore.LIZJ;
            if (interfaceC1556530qUy2 != null) {
                interfaceC1556530qUy2.onShow();
            }
            String renderType = null;
            if (!AdPopUpWebPageCore.Companion.LIZJ(adPopUpWebPageCore.LIZIZ) && (interfaceC1556530qUy = adPopUpWebPageCore.LIZJ) != null) {
                C1555720qTf c1555720qTf = adPopUpWebPageCore.LIZLLL;
                if (c1555720qTf != null && (actionMode = c1555720qTf.getActionMode()) != null) {
                    numValueOf = Integer.valueOf(actionMode.LJIIIIZZ);
                } else {
                    numValueOf = null;
                }
                interfaceC1556530qUy.LJJIFFI(numValueOf);
            }
            adPopUpWebPageCore.LJFF = System.currentTimeMillis();
            C1555720qTf c1555720qTf2 = adPopUpWebPageCore.LIZLLL;
            if (c1555720qTf2 != null) {
                C1555780qTl actionMode2 = c1555720qTf2.getActionMode();
                Aweme aweme = adPopUpWebPageCore.LIZIZ;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                actionMode2.getClass();
                boolean z = false;
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getWebviewType() == 1 && actionMode2.LIZJ == 2) {
                    z = true;
                }
                if (z) {
                    AdLogService.LJI().LJ("landing_ad", AwemeRawAdExtensions.LIZIZ(adPopUpWebPageCore.LIZIZ), "detail_show", null).LJIIIZ();
                }
                C1555780qTl actionMode3 = c1555720qTf2.getActionMode();
                Aweme aweme2 = adPopUpWebPageCore.LIZIZ;
                if (aweme2 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                if (actionMode3.LIZIZ(awemeRawAdLIZIZ2)) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Aweme aweme3 = adPopUpWebPageCore.LIZIZ;
                    if (aweme3 != null) {
                        awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                    } else {
                        awemeRawAdLIZIZ3 = null;
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("homepage_landing_ad", awemeRawAdLIZIZ3, "detail_show", null);
                    C1555720qTf c1555720qTf3 = adPopUpWebPageCore.LIZLLL;
                    if (c1555720qTf3 != null) {
                        renderType = c1555720qTf3.getRenderType();
                    }
                    if (Intrinsics.areEqual(renderType, "lynx")) {
                        c19818112ZcLJ.LIZJ(c1555720qTf2.getRenderType(), "render_type");
                    }
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        }

        @Override // X.InterfaceC1555700qTd
        public final void LIZ(String renderType) {
            Aweme aweme;
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(renderType, "renderType");
            if ((TextUtils.equals(renderType, "lynx") || TextUtils.equals(renderType, "h5")) && (aweme = this.LIZ.LIZIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "open_url_h5", null);
                c19818112ZcLJ.LIZJ(renderType, "render_type");
                c19818112ZcLJ.LJIIIZ();
            }
        }
    };
    public final C1556520qUx LJII = new InterfaceC1555870qTu() { // from class: X.0qUx
        @Override // X.InterfaceC1555870qTu
        public final void LIZ() {
        }

        @Override // X.InterfaceC1555870qTu
        public final void onReport() {
        }

        @Override // X.InterfaceC1555870qTu
        public final void LIZIZ() {
            AdPopUpWebPageCore adPopUpWebPageCore = this.LIZ;
            adPopUpWebPageCore.LJ = "button";
            InterfaceC1556530qUy interfaceC1556530qUy = adPopUpWebPageCore.LIZJ;
            if (interfaceC1556530qUy != null) {
                interfaceC1556530qUy.LJJII();
            }
        }
    };
    public final C1556540qUz LJIIIIZZ = new InterfaceC1555880qTv() { // from class: X.0qUz
        @Override // X.InterfaceC1555880qTv
        public final void onBackPress() {
            this.LIZ.LJ = "back";
        }
    };
    public final RunnableC1556490qUu LJIIIZ = new Runnable() { // from class: X.0qUu
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            FragmentActivity activity;
            Fragment fragment;
            String source;
            String webTitle;
            AwemeRawAd awemeRawAdLIZIZ;
            String webUrl;
            AwemeRawAd awemeRawAdLIZIZ2;
            AwemeRawAd awemeRawAdLIZIZ3;
            Context context;
            AwemeRawAd awemeRawAdLIZIZ4;
            AwemeRawAd awemeRawAdLIZIZ5;
            AwemeRawAd awemeRawAdLIZIZ6;
            AdPopUpWebPageCore adPopUpWebPageCore = this.a;
            Fragment fragment2 = adPopUpWebPageCore.LIZ;
            AwemeRawAd awemeRawAdLIZIZ7 = null;
            if (fragment2 != null && (activity = fragment2.getActivity()) != null && (fragment = adPopUpWebPageCore.LIZ) != null && fragment.getContext() != null) {
                Aweme aweme = adPopUpWebPageCore.LIZIZ;
                if (aweme != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    source = awemeRawAdLIZIZ6.getSource();
                } else {
                    source = null;
                }
                String str = "";
                if (!TextUtils.isEmpty(source)) {
                    Aweme aweme2 = adPopUpWebPageCore.LIZIZ;
                    if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                        webTitle = awemeRawAdLIZIZ5.getSource();
                    } else {
                        webTitle = null;
                    }
                } else {
                    Aweme aweme3 = adPopUpWebPageCore.LIZIZ;
                    if (aweme3 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (webTitle = awemeRawAdLIZIZ.getWebTitle()) == null) {
                        webTitle = "";
                    }
                }
                C1556510qUw c1556510qUw = new C1556510qUw();
                Aweme aweme4 = adPopUpWebPageCore.LIZIZ;
                if (aweme4 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (webUrl = awemeRawAdLIZIZ4.getWebUrl()) == null) {
                    webUrl = "";
                }
                c1556510qUw.LIZ = webUrl;
                c1556510qUw.LJ = activity;
                c1556510qUw.LIZIZ = StatusBarUtil.getStatusBarHeight();
                if (webTitle != null) {
                    str = webTitle;
                }
                c1556510qUw.LIZJ = str;
                Aweme aweme5 = adPopUpWebPageCore.LIZIZ;
                Bundle bundle = new Bundle();
                Fragment fragment3 = adPopUpWebPageCore.LIZ;
                if (fragment3 != null && (context = fragment3.getContext()) != null && aweme5 != null && AwemeRawAdExtensions.LIZIZ(aweme5) != null) {
                    IAdDataUtilsService iAdDataUtilsServiceLJJ = AdDataUtilsServiceImpl.LJJ();
                    iAdDataUtilsServiceLJJ.LJIJJLI(context, bundle, aweme5);
                    iAdDataUtilsServiceLJJ.LJIJJ(context, bundle, aweme5);
                    iAdDataUtilsServiceLJJ.LJIJI(context, bundle, aweme5);
                    iAdDataUtilsServiceLJJ.LJIIJ(context, bundle, aweme5);
                }
                c1556510qUw.LIZLLL = bundle;
                Aweme aweme6 = adPopUpWebPageCore.LIZIZ;
                if (aweme6 != null) {
                    awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme6);
                }
                C1555810qTo c1555810qTo = new C1555810qTo(c1556510qUw.LIZ, c1556510qUw.LJ, c1556510qUw.LIZIZ, c1556510qUw.LIZJ, c1556510qUw.LIZLLL, awemeRawAdLIZIZ7);
                C1556480qUt c1556480qUt = adPopUpWebPageCore.LJI;
                C1556540qUz c1556540qUz = adPopUpWebPageCore.LJIIIIZZ;
                C1555720qTf c1555720qTfLIZ = AdPopUpWebPageCore.Companion.LIZ(activity);
                if (c1555720qTfLIZ == null) {
                    c1555720qTfLIZ = new C1555720qTf(activity);
                    c1555720qTfLIZ.setId(R.id._19_res_0x7f0a04bc);
                    SceneContextHookUtil.setViewInvokePoint(c1555720qTfLIZ, "com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore$Companion.initAdPopUpWebPageView()");
                    c1555720qTfLIZ.setParams(c1555810qTo);
                    c1555720qTfLIZ.setMBehaviorCallback(c1556480qUt);
                    c1555720qTfLIZ.setKeyDownCallBack(c1556540qUz);
                    FrameLayout frameLayoutLIZIZ = AdPopUpWebPageCore.Companion.LIZIZ(activity);
                    if (frameLayoutLIZIZ != null) {
                        frameLayoutLIZIZ.addView(c1555720qTfLIZ);
                    }
                }
                adPopUpWebPageCore.LIZLLL = c1555720qTfLIZ;
                c1555720qTfLIZ.setTitleBarCallback(adPopUpWebPageCore.LJII);
                Aweme aweme7 = adPopUpWebPageCore.LIZIZ;
                if (aweme7 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
                    String microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
                    boolean z = false;
                    if (microAppUrl != null && microAppUrl.length() != 0) {
                        Aweme aweme8 = adPopUpWebPageCore.LIZIZ;
                        if (aweme8 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme8)) != null && awemeRawAdLIZIZ3.getProfileWithWebview() == 1) {
                            z = true;
                        }
                        IMiniAppService service = MiniAppServiceProxy.inst().getService();
                        if (service != null) {
                            service.preloadMiniApp(AdOpenUtilsService.LIZ().LJJIJIIJI(microAppUrl, z));
                        }
                    }
                }
            }
        }
    };

    public final void LIZ() {
        int webviewType;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z2;
        Aweme aweme;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ3 != null) {
                webviewType = awemeRawAdLIZIZ3.getWebviewType();
            } else {
                webviewType = 0;
            }
            if (webviewType == 1) {
                z = true;
            } else {
                z = false;
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if ((awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.getProfileWithWebview() == 1) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getProfileWithWebview() == 2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || z2 || ((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getMaskAutoShowWebType() > 0)) && (aweme = this.LIZIZ) != null && (aid = aweme.getAid()) != null) {
                ((HashMap) LJIIJ).put(aid, new WeakReference(this.LJIIIZ));
            }
        }
    }

    public final void LIZIZ() {
        Fragment fragment;
        FragmentActivity activity;
        SSWebView webView;
        if (this.LIZLLL != null && (fragment = this.LIZ) != null && (activity = fragment.getActivity()) != null) {
            C1555720qTf c1555720qTfLIZ = Companion.LIZ(activity);
            if (c1555720qTfLIZ != null) {
                CommonBizWebView commonBizWebView = (CommonBizWebView) c1555720qTfLIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null && (webView = commonBizWebView.getWebView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "about:blank");
                }
                Iterator<T> it = c1555720qTfLIZ.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LIZLLL();
                }
                FrameLayout frameLayoutLIZIZ = Companion.LIZIZ(activity);
                if (frameLayoutLIZIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLIZIZ, c1555720qTfLIZ);
                }
            }
            this.LIZLLL = null;
        }
    }

    public static final class Companion {
        public static C1555720qTf LIZ(Activity activity) {
            C1555720qTf c1555720qTf;
            FrameLayout frameLayoutLIZIZ = LIZIZ(activity);
            if (frameLayoutLIZIZ != null) {
                c1555720qTf = (C1555720qTf) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLIZIZ, R.id._19_res_0x7f0a04bc);
            } else {
                c1555720qTf = null;
            }
            if (!(c1555720qTf instanceof C1555720qTf)) {
                return null;
            }
            return c1555720qTf;
        }

        @JvmStatic
        public static boolean LIZJ(Aweme aweme) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null) {
                return false;
            }
            int maskAutoShowWebType = awemeRawAdLIZIZ.getMaskAutoShowWebType();
            if (maskAutoShowWebType != 2 && maskAutoShowWebType != 4) {
                return false;
            }
            return true;
        }

        public static FrameLayout LIZIZ(Activity activity) {
            ViewStub viewStub = (ViewStub) activity.findViewById(R.id.zm);
            if (viewStub == null) {
                return (FrameLayout) activity.findViewById(R.id.e);
            }
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            return (FrameLayout) viewInflate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public static boolean LJ(C1555760qTj c1555760qTj) {
            Activity activity;
            Runnable runnable;
            if (c1555760qTj == null) {
                return false;
            }
            Context context = c1555760qTj.LIZ;
            if (!(context instanceof Activity) || (activity = (Activity) context) == 0) {
                return false;
            }
            String str = c1555760qTj.LJII;
            if (str != null) {
                HashMap map = (HashMap) AdPopUpWebPageCore.LJIIJ;
                Reference reference = (Reference) map.get(str);
                if (reference != null && (runnable = (Runnable) reference.get()) != null) {
                    runnable.run();
                }
                map.remove(str);
            }
            C1555720qTf c1555720qTfLIZ = LIZ(activity);
            if (c1555720qTfLIZ == null) {
                return false;
            }
            ((LifecycleOwner) activity).getLifecycle().addObserver(c1555720qTfLIZ);
            if (c1555720qTfLIZ.isShowing()) {
                return false;
            }
            c1555720qTfLIZ.getActionMode().LJIIIIZZ = c1555760qTj.LIZLLL;
            ALambdaS556S0200000_31 aLambdaS556S0200000_31 = new ALambdaS556S0200000_31(c1555720qTfLIZ, c1555760qTj, 62);
            if (c1555720qTfLIZ.LIZ(R.id.syh) == null) {
                c1555720qTfLIZ.k = aLambdaS556S0200000_31;
            } else {
                aLambdaS556S0200000_31.invoke();
            }
            return true;
        }

        @JvmStatic
        public static void LIZLLL(AwemeRawAd awemeRawAd, String label) {
            Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
            Intrinsics.checkNotNullParameter(label, "label");
            int maskAutoShowWebType = awemeRawAd.getMaskAutoShowWebType();
            int i = 1;
            if (maskAutoShowWebType != 1 && maskAutoShowWebType != 2) {
                if (maskAutoShowWebType != 3 && maskAutoShowWebType != 4) {
                    return;
                } else {
                    i = 2;
                }
            }
            C19818112Zc c19818112ZcLIZIZ = AdLogService.LJI().LIZIZ("background_ad", label, awemeRawAd, null, Boolean.TRUE, null);
            c19818112ZcLIZIZ.LIZLLL("landing_page_autoshow", "refer");
            c19818112ZcLIZIZ.LIZJ(Integer.valueOf(i), "landing_page_type");
            c19818112ZcLIZIZ.LJIIIZ();
        }
    }

    public final void LIZJ(long j) {
        if (this.LIZLLL == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore", "com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore", "sendStayTime", "(J)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qUt] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qUx] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qUz] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qUu] */
    public AdPopUpWebPageCore(Fragment fragment, Aweme aweme, InterfaceC1556530qUy interfaceC1556530qUy) {
        this.LIZ = fragment;
        this.LIZIZ = aweme;
        this.LIZJ = interfaceC1556530qUy;
    }
}
