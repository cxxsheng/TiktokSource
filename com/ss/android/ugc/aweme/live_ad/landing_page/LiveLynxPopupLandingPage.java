package com.ss.android.ugc.aweme.live_ad.landing_page;

import X.AbstractC1080320e6t;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1919390zwE;
import X.C19EL;
import X.C19EV;
import X.C19EX;
import X.C19EY;
import X.C19EZ;
import X.C19FW;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.DragRelativeLayout;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.depend.LiveAdDependImpl;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.live_ad.ab.WindmillLandingPageLiveWindowExp;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveLynxPopupLandingPage;
import com.ss.android.ugc.aweme.live_ad.settings.LiveLynxLandingReplaceBulletContainerSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class LiveLynxPopupLandingPage implements C19FW {
    public final Context a;
    public Bundle b;
    public C19EV c;
    public C19EX d;
    public final C19EL e = new C19EL();
    public IRifleContainerPopUpHandler f;
    public ViewGroup g;
    public final ILiveVideoFloatWindowService h;
    public final boolean i;
    public int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f11074m;
    public final Lazy n;

    @Override // X.C19FW
    public final View getView() {
        return this.g;
    }

    @Override // X.C19FW
    public final void setParams(Bundle bundle) {
        this.b = bundle;
    }

    public LiveLynxPopupLandingPage(Context context) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        boolean z;
        this.a = context;
        if (((C1919390zwE) WindmillLandingPageLiveWindowExp.LIZIZ.getValue()).LIZ()) {
            iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        } else {
            iLiveVideoFloatWindowService = null;
        }
        this.h = iLiveVideoFloatWindowService;
        if (iLiveVideoFloatWindowService != null) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = 5;
        this.l = -1;
        this.f11074m = "";
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 411));
    }

    public final void LIZ(String str, Map<String, Object> map) {
        String string;
        String string2;
        String string3;
        Bundle bundle = this.b;
        String str2 = "";
        if (bundle == null || (string = bundle.getString("creative_id")) == null) {
            string = "";
        }
        Bundle bundle2 = this.b;
        if (bundle2 == null || (string2 = bundle2.getString("log_extra")) == null) {
            string2 = "";
        }
        Bundle bundle3 = this.b;
        if (bundle3 != null && (string3 = Long.valueOf(bundle3.getLong("group_id")).toString()) != null) {
            str2 = string3;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("live_ad", str, string, string2, str2, this.f11074m, "page_lynx"));
        c1570200qr1LIZ.LJI = "pop_up";
        c1570200qr1LIZ.LJIILIIL.LIZ(map);
        c1570200qr1LIZ.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [X.19EX, java.lang.Object] */
    @Override // X.C19FW
    public final void show(FragmentManager manager, String str) {
        String string;
        String string2;
        final ViewGroup frameLayout;
        String string3;
        Object objLoad;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.a != null) {
            this.k = false;
            Bundle bundle = this.b;
            String str2 = "";
            if (bundle == null || (string = bundle.getString("room_id")) == null) {
                string = "";
            }
            Bundle bundle2 = this.b;
            if (bundle2 == null || (string2 = bundle2.getString("lynx_url")) == null) {
                string2 = "";
            }
            IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
            if (iFeedAdTraceLogServiceLJ != null && (strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(string)) != null) {
                str2 = strLIZIZ;
            }
            this.f11074m = str2;
            LIZ("adtrace_try_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lynx_schema", string2)));
            Context context = this.a;
            if (((Boolean) LiveLynxLandingReplaceBulletContainerSettings.LIZ.getValue()).booleanValue()) {
                frameLayout = new BulletContainerView(context, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                this.g = frameLayout;
            } else {
                frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                this.g = frameLayout;
            }
            final Context context2 = this.a;
            Bundle bundle3 = this.b;
            IRifleContainerPopUpHandler iRifleContainerPopUpHandler = null;
            if (bundle3 != null && (string3 = bundle3.getString("lynx_url")) != null) {
                ContainerPopUpStrategy containerPopUpStrategy = new ContainerPopUpStrategy() { // from class: X.19ER
                    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return context2;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy
                    public final ViewGroup getContainerView() {
                        return this.g;
                    }
                };
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null) {
                    RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(string3, containerPopUpStrategy);
                    rifleLoaderBuilderWith.params(this.b);
                    rifleLoaderBuilderWith.LJJIIJZLJL = "live_pop_up";
                    rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.19EO
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
                            BulletCardView bulletCardView;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            if (((Boolean) LiveLynxLandingReplaceBulletContainerSettings.LIZ.getValue()).booleanValue()) {
                                ViewGroup viewGroup = this.a.g;
                                if ((viewGroup instanceof BulletContainerView) && (bulletCardView = (BulletCardView) viewGroup) != null) {
                                    bulletCardView.onLoadUriSuccess(uri, iKitViewService);
                                }
                            }
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            this.a.LIZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("err_code", 4001), TuplesKt.to(MiPushCommandMessage.KEY_REASON, e.toString())));
                        }
                    });
                    rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.19EN
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onLoadSuccess(IKitViewService iKitViewService) throws JSONException, NumberFormatException {
                            Fragment fragment;
                            DialogFragment dialogFragment;
                            ContextProviderFactory contextProviderFactory;
                            Window window;
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                            C19EL c19el = this.a.e;
                            c19el.LIZLLL = true;
                            if (c19el.LJ) {
                                c19el.LIZ("load_finish");
                            }
                            IRifleContainerPopUpHandler iRifleContainerPopUpHandler2 = this.a.f;
                            InterfaceC895170YxM contextProviderFactory2 = null;
                            if (iRifleContainerPopUpHandler2 != null) {
                                fragment = iRifleContainerPopUpHandler2.getFragment();
                            } else {
                                fragment = null;
                            }
                            if ((fragment instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragment) != null) {
                                Dialog dialog = dialogFragment.getDialog();
                                if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                                }
                                if (iKitViewService != null) {
                                    contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                                }
                                if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2) != null) {
                                    contextProviderFactory.registerWeakHolder(DialogFragment.class, dialogFragment);
                                }
                            }
                            this.a.LIZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) throws JSONException, NumberFormatException {
                            C19EL c19el = this.a.e;
                            long jOptLong = -1;
                            if (jSONObject != null) {
                                jOptLong = jSONObject.optLong("first_page_layout", -1L);
                            }
                            c19el.LIZ = jOptLong;
                            c19el.LJ = true;
                            if (c19el.LIZLLL) {
                                c19el.LIZ("load_finish");
                            }
                            this.a.k = true;
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onLoadFailed(IKitViewService iKitViewService, String str3) {
                            C19EL c19el = this.a.e;
                            if (str3 != null) {
                                ((ArrayList) c19el.LIZJ).add(str3);
                            } else {
                                c19el.getClass();
                                str3 = "";
                            }
                            this.a.LIZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("err_code", 4002), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str3)));
                        }
                    });
                    rifleLoaderBuilderWith.bridgeMethodProvider(new IBridgeMethodProvider() { // from class: X.0pBR
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                        public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                            Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                            return CollectionsKt___CollectionsKt.plus((Collection) LiveAdDependImpl.LIZLLL().getInjectBridgeForRifle(providerFactory), (Iterable) CollectionsKt__CollectionsKt.emptyList());
                        }
                    });
                    iAdHybridServiceLIZ.LJI(rifleLoaderBuilderWith);
                    objLoad = rifleLoaderBuilderWith.load();
                } else {
                    objLoad = null;
                }
                if (objLoad instanceof IRifleContainerPopUpHandler) {
                    iRifleContainerPopUpHandler = (IRifleContainerPopUpHandler) objLoad;
                }
                ?? r1 = new C19EZ() { // from class: X.19EX
                    @Override // X.C19EZ
                    public final void LIZ(long j, String str3) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(PushMessageHelper.MESSAGE_TYPE, j);
                        jSONObject.put(MiPushMessage.KEY_CONTENT, str3);
                        IRifleContainerPopUpHandler iRifleContainerPopUpHandler2 = this.LIZ.f;
                        if (iRifleContainerPopUpHandler2 != null) {
                            iRifleContainerPopUpHandler2.onEvent("liveAdLandingPageMessage", jSONObject);
                        }
                    }
                };
                ((ArrayList) C19EY.LIZIZ).add(r1);
                this.d = r1;
            }
            this.f = iRifleContainerPopUpHandler;
            if (iRifleContainerPopUpHandler != null) {
                iRifleContainerPopUpHandler.show(new AbstractC1080320e6t() { // from class: X.19ET
                    @Override // X.AbstractC1080320e6t
                    public final BottomSheetBehavior.BottomSheetCallback LIZ() {
                        final LiveLynxPopupLandingPage liveLynxPopupLandingPage = this.a;
                        liveLynxPopupLandingPage.getClass();
                        return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.19EU
                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) throws NumberFormatException {
                                DialogFragment dialogFragment;
                                FrameLayout frameLayout2;
                                String strValueOf;
                                C19EV c19ev;
                                String string4;
                                Uri uri;
                                String queryParameter;
                                int i2;
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            C19EX c19ex = liveLynxPopupLandingPage.d;
                                            if (c19ex != null) {
                                                ArrayList arrayList = (ArrayList) C19EY.LIZIZ;
                                                if (arrayList.contains(c19ex)) {
                                                    arrayList.remove(c19ex);
                                                }
                                            }
                                            C19EV c19ev2 = liveLynxPopupLandingPage.c;
                                            if (c19ev2 != null) {
                                                c19ev2.release();
                                            }
                                            C19EV c19ev3 = liveLynxPopupLandingPage.c;
                                            if (c19ev3 != null) {
                                                c19ev3.LIZLLL();
                                            }
                                            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = liveLynxPopupLandingPage.h;
                                            if (iLiveVideoFloatWindowService != null) {
                                                iLiveVideoFloatWindowService.stopShowFloat();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    LiveLynxPopupLandingPage liveLynxPopupLandingPage2 = liveLynxPopupLandingPage;
                                    if (liveLynxPopupLandingPage2.j == 4) {
                                        return;
                                    }
                                    liveLynxPopupLandingPage2.j = 4;
                                    C19EV c19ev4 = liveLynxPopupLandingPage2.c;
                                    if (c19ev4 != null) {
                                        c19ev4.release();
                                    }
                                    C19EV c19ev5 = liveLynxPopupLandingPage.c;
                                    if (c19ev5 != null) {
                                        c19ev5.LIZLLL();
                                    }
                                    ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = liveLynxPopupLandingPage.h;
                                    if (iLiveVideoFloatWindowService2 == null) {
                                        return;
                                    }
                                    iLiveVideoFloatWindowService2.stopShowFloat();
                                    return;
                                }
                                final LiveLynxPopupLandingPage liveLynxPopupLandingPage3 = liveLynxPopupLandingPage;
                                if (liveLynxPopupLandingPage3.j == 3) {
                                    return;
                                }
                                liveLynxPopupLandingPage3.j = 3;
                                Fragment fragment = null;
                                if (liveLynxPopupLandingPage3.c != null) {
                                    if (liveLynxPopupLandingPage3.l == -1) {
                                        Bundle bundle4 = liveLynxPopupLandingPage3.b;
                                        if (bundle4 != null && (string4 = bundle4.getString("lynx_url")) != null && (uri = Uri.parse(string4)) != null && uri.isHierarchical() && (queryParameter = uri.getQueryParameter("drag_by_gesture")) != null) {
                                            try {
                                                i2 = Integer.parseInt(queryParameter);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.lan5.liv708", "trbilivwi", "java/lang/Exception", ProfileManager.VERSION);
                                                i2 = 0;
                                            }
                                            liveLynxPopupLandingPage3.l = i2;
                                            if (liveLynxPopupLandingPage3.l == 1) {
                                                c19ev.LIZJ(new InterfaceC291870BPi() { // from class: X.19EW
                                                    @Override // X.InterfaceC291870BPi
                                                    public final void onShow() {
                                                    }

                                                    @Override // X.InterfaceC291870BPi
                                                    public final void onClick() {
                                                        IRifleContainerPopUpHandler iRifleContainerPopUpHandler2 = liveLynxPopupLandingPage3.f;
                                                        if (iRifleContainerPopUpHandler2 != null) {
                                                            iRifleContainerPopUpHandler2.dismiss();
                                                        }
                                                    }

                                                    @Override // X.InterfaceC291870BPi
                                                    public final void onClickClose() {
                                                        C19EV c19ev6 = liveLynxPopupLandingPage3.c;
                                                        if (c19ev6 != null) {
                                                            c19ev6.release();
                                                        }
                                                    }

                                                    @Override // X.InterfaceC291870BPi
                                                    public final void LIZ(boolean z) {
                                                        liveLynxPopupLandingPage3.getClass();
                                                    }
                                                });
                                            }
                                        }
                                    } else if (liveLynxPopupLandingPage3.l == 1 && (c19ev = liveLynxPopupLandingPage3.c) != null) {
                                        c19ev.LIZJ(new InterfaceC291870BPi() { // from class: X.19EW
                                            @Override // X.InterfaceC291870BPi
                                            public final void onShow() {
                                            }

                                            @Override // X.InterfaceC291870BPi
                                            public final void onClick() {
                                                IRifleContainerPopUpHandler iRifleContainerPopUpHandler2 = liveLynxPopupLandingPage3.f;
                                                if (iRifleContainerPopUpHandler2 != null) {
                                                    iRifleContainerPopUpHandler2.dismiss();
                                                }
                                            }

                                            @Override // X.InterfaceC291870BPi
                                            public final void onClickClose() {
                                                C19EV c19ev6 = liveLynxPopupLandingPage3.c;
                                                if (c19ev6 != null) {
                                                    c19ev6.release();
                                                }
                                            }

                                            @Override // X.InterfaceC291870BPi
                                            public final void LIZ(boolean z) {
                                                liveLynxPopupLandingPage3.getClass();
                                            }
                                        });
                                    }
                                }
                                C19EV c19ev6 = liveLynxPopupLandingPage.c;
                                if (c19ev6 != null) {
                                    c19ev6.LIZIZ();
                                }
                                IRifleContainerPopUpHandler iRifleContainerPopUpHandler2 = liveLynxPopupLandingPage.f;
                                if (iRifleContainerPopUpHandler2 != null) {
                                    fragment = iRifleContainerPopUpHandler2.getFragment();
                                }
                                if (!(fragment instanceof DialogFragment) || (dialogFragment = (DialogFragment) fragment) == null) {
                                    return;
                                }
                                LiveLynxPopupLandingPage liveLynxPopupLandingPage4 = liveLynxPopupLandingPage;
                                ViewGroup viewGroup = liveLynxPopupLandingPage4.g;
                                if (!(viewGroup instanceof FrameLayout) || (frameLayout2 = (FrameLayout) viewGroup) == null) {
                                    return;
                                }
                                InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                                innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Windmill);
                                innerFloatExtra.setEnableExtParams(true);
                                Pair[] pairArr = new Pair[2];
                                pairArr[0] = TuplesKt.to("position_type", "0");
                                if (((C1919390zwE) WindmillLandingPageLiveWindowExp.LIZIZ.getValue()).LIZIZ()) {
                                    strValueOf = String.valueOf(((Number) liveLynxPopupLandingPage4.n.getValue()).intValue());
                                } else {
                                    strValueOf = "380";
                                }
                                pairArr[1] = TuplesKt.to("margin", strValueOf);
                                innerFloatExtra.setExtParams(MapsKt__MapsKt.hashMapOf(pairArr));
                                ILiveVideoFloatWindowService iLiveVideoFloatWindowService3 = liveLynxPopupLandingPage4.h;
                                if (iLiveVideoFloatWindowService3 == null) {
                                    return;
                                }
                                iLiveVideoFloatWindowService3.startShowFloat(dialogFragment, frameLayout2, innerFloatExtra);
                            }
                        };
                    }

                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) throws JSONException, NumberFormatException {
                        Intrinsics.checkNotNullParameter(component, "component");
                        C19EV c19ev = this.a.c;
                        if (c19ev != null) {
                            c19ev.release();
                        }
                        C19EV c19ev2 = this.a.c;
                        if (c19ev2 != null) {
                            c19ev2.LIZLLL();
                        }
                        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = this.a.h;
                        if (iLiveVideoFloatWindowService != null) {
                            iLiveVideoFloatWindowService.stopShowFloat();
                        }
                        this.a.e.LIZ("stay_page");
                        C21546919Ea.LIZ--;
                        LiveLynxPopupLandingPage liveLynxPopupLandingPage = this.a;
                        if (!liveLynxPopupLandingPage.k) {
                            liveLynxPopupLandingPage.LIZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1)));
                        }
                    }
                });
            }
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.19EP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19EV liveWindowSessionHolder;
                    LiveLynxPopupLandingPage liveLynxPopupLandingPage = this.a;
                    Context context3 = liveLynxPopupLandingPage.a;
                    ViewGroup viewGroup = frameLayout;
                    if (!liveLynxPopupLandingPage.i) {
                        C19FI c19fi = C928880aAd.LIZ.LIZ;
                        DragRelativeLayout dragRelativeLayoutLIZ = null;
                        if (c19fi != null) {
                            liveWindowSessionHolder = c19fi.getLiveWindowSessionHolder();
                        } else {
                            liveWindowSessionHolder = null;
                        }
                        Intrinsics.checkNotNull(liveWindowSessionHolder);
                        liveLynxPopupLandingPage.c = liveWindowSessionHolder;
                        if (liveWindowSessionHolder != null) {
                            dragRelativeLayoutLIZ = liveWindowSessionHolder.LIZ(context3);
                        }
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                        layoutParams.rightToRight = 0;
                        layoutParams.endToEnd = 0;
                        layoutParams.bottomToBottom = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) UIUtils.dip2Px(context3, 53.0f);
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) UIUtils.dip2Px(context3, 6.0f);
                        viewGroup.addView(dragRelativeLayoutLIZ, layoutParams);
                    }
                }
            });
            Context context3 = this.a;
            if ((context3 instanceof FragmentActivity) && context3 != null) {
                ((ComponentActivity) context3).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.19EQ
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException, NumberFormatException {
                        if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        } else if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        C19EL c19el = this.a.e;
                        c19el.getClass();
                        c19el.LIZIZ = System.currentTimeMillis();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() throws JSONException, NumberFormatException {
                        C19EV c19ev;
                        LiveLynxPopupLandingPage liveLynxPopupLandingPage = this.a;
                        if (liveLynxPopupLandingPage.j == 3 && (c19ev = liveLynxPopupLandingPage.c) != null) {
                            c19ev.LIZIZ();
                        }
                        this.a.e.LIZ("stay_page");
                    }
                });
            }
            C19EL c19el = this.e;
            Bundle bundle4 = this.b;
            if (bundle4 == null) {
                bundle4 = new Bundle();
            }
            c19el.getClass();
            c19el.LJFF = bundle4;
            C19EL c19el2 = this.e;
            c19el2.getClass();
            c19el2.LIZIZ = System.currentTimeMillis();
            ((ArrayList) c19el2.LIZJ).clear();
        }
    }
}
