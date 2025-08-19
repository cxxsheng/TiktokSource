package com.ss.android.ugc.aweme;

import X.AbstractC1542190q7q;
import X.AbstractC1544910qCE;
import X.AbstractC535490Ksa;
import X.C0KXG;
import X.C1512970pMi;
import X.C1513140pMz;
import X.C1513180pN3;
import X.C1532150pre;
import X.C1542410q8C;
import X.C1542440q8F;
import X.C1543440q9r;
import X.C1543660qAD;
import X.C1543860qAX;
import X.C1545310qCs;
import X.C1555350qT4;
import X.C19567211aF;
import X.C2024607ph;
import X.C2050507ts;
import X.C2405641Izf;
import X.C537230KvO;
import X.C962310b2Y;
import X.InterfaceC1500900p3F;
import X.InterfaceC1512570pM4;
import X.InterfaceC1512600pM7;
import X.InterfaceC1514710pPW;
import X.InterfaceC1521160pZv;
import X.InterfaceC1530150poQ;
import X.InterfaceC1542430q8E;
import X.InterfaceC1544050qAq;
import X.InterfaceC1544360qBL;
import X.InterfaceC1544370qBM;
import X.InterfaceC1544750qBy;
import X.InterfaceC1550700qLZ;
import X.InterfaceC1552550qOY;
import X.InterfaceC1553110qPS;
import X.InterfaceC996903oK;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy;
import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.SearchSifProfileConfigAb;
import com.ss.android.ugc.aweme.ab.SifPageRemainedConfigAb;
import com.ss.android.ugc.aweme.ab.SifProfileConfigAb;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil;
import com.ss.android.ugc.aweme.ad.container.resource.WebFileChooseDependImpl;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.bullet.bridge.ad.LocalPhoneNoMethod;
import com.ss.android.ugc.aweme.bullet.impl.OpenPlatformOfgJsbService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.xbridgeadapter.xbridges.JSBridgeMethodProviderImpl;
import com.ss.android.ugc.aweme.commercialize.service.IJSBridgeMethodProvider;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifAdSdkServiceImpl implements ISifAdSdkService {
    public static volatile SifAdSdkServiceImpl LIZ;

    public static SifAdSdkServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (SifAdSdkServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SifAdSdkServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final boolean LIZ() {
        return ((C962310b2Y) SearchSifProfileConfigAb.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final boolean LIZIZ() {
        return ((C962310b2Y) SearchSifProfileConfigAb.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final boolean LIZJ() {
        return ((C962310b2Y) SifProfileConfigAb.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final boolean LJFF() {
        C2050507ts c2050507ts = SifPageRemainedConfigAb.LIZ;
        return ((C2050507ts) SifPageRemainedConfigAb.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final boolean LJI() {
        return ((C962310b2Y) SifProfileConfigAb.LIZIZ.getValue()).LIZIZ();
    }

    public static ISifAdSdkService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISifAdSdkService.class, false);
        if (serviceFromMap != null) {
            return (ISifAdSdkService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final void LIZLLL(Context context) {
        Boolean boolValueOf;
        C2024607ph c2024607phLJJIFFI;
        Intrinsics.checkNotNullParameter(context, "context");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        if (c1542440q8F != null && (c2024607phLJJIFFI = c1542440q8F.LJJIFFI()) != null) {
            boolValueOf = Boolean.valueOf(c2024607phLJJIFFI.LIZ());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            return;
        }
        LJIILIIL(context);
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final InterfaceC1553110qPS LJIIIZ(final C1543440q9r model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        LJIILIIL(model.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifAdSdkServiceImpl loadCompatRifle url = ");
        sb.append(model.LIZIZ);
        SifLogger.d("Sif-", StringBuilderCache.release(sb));
        String str3 = model.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        SifLoaderBuilder sifLoaderBuilder = new SifLoaderBuilder(str2, new AbstractC1544910qCE() { // from class: X.0qCD
            @Override // X.InterfaceC1541730q76
            public final Context getContext() {
                return model.LIZ;
            }

            @Override // X.AbstractC1544910qCE
            public final BaseBulletActivityDelegate LIZ() {
                final C1543440q9r c1543440q9r = model;
                return new C1549770qK4(CollectionsKt__CollectionsKt.mutableListOf(c1543440q9r.LJIIIIZZ, new BaseBulletActivityDelegate() { // from class: X.0qCF
                    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                    public final void onDestroy(Activity activity) {
                        C1545590qDK c1545590qDK;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        ContextProviderFactory contextProviderFactory = c1543440q9r.LJ;
                        if (contextProviderFactory != null && (c1545590qDK = (C1545590qDK) contextProviderFactory.provideInstance(C1545590qDK.class)) != null) {
                            c1545590qDK.LIZ("on_hide");
                        }
                    }
                }));
            }
        });
        Map<String, ? extends Object> map = model.LJIJI;
        Intrinsics.checkNotNullParameter(map, "map");
        sifLoaderBuilder.LJIIZILJ = map;
        Lazy<Sif> lazy = Sif.LIZIZ;
        SifLoaderBuilder sifLoaderBuilderLJIIJ = LJIIJ(sifLoaderBuilder, model);
        if (sifLoaderBuilderLJIIJ == null) {
            return null;
        }
        return C1542410q8C.LIZIZ(sifLoaderBuilderLJIIJ);
    }

    public final void LJIILIIL(Context context) {
        final InterfaceC1514710pPW interfaceC1514710pPWLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        final WebFileChooseDependImpl webFileChooseDependImplLIZIZ = null;
        SifLogger.d("Sif-", "SifAdSdkServiceImpl ensure init");
        C2405641Izf.LIZ(context);
        final C537230KvO c537230KvO = new C537230KvO();
        ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
        if (iCommerceServiceLJIILLIIL != null) {
            interfaceC1514710pPWLJIILJJIL = iCommerceServiceLJIILLIIL.LJIILJJIL();
        } else {
            interfaceC1514710pPWLJIILJJIL = null;
        }
        IAdCommonUtil iAdCommonUtil = (IAdCommonUtil) AdContainerServiceProvider.LIZIZ.getValue();
        if (iAdCommonUtil != null) {
            webFileChooseDependImplLIZIZ = iAdCommonUtil.LIZIZ();
        }
        Lazy<Sif> lazy = Sif.LIZIZ;
        SifBuilder sifBuilder = new SifBuilder();
        sifBuilder.LJFF = new InterfaceC1512600pM7() { // from class: X.0qBc
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1512600pM7
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                IJSBridgeMethodProvider iJSBridgeMethodProviderLIZIZ;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                this.LIZ.getClass();
                IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
                Object objProvideInstance = providerFactory.provideInstance(Context.class);
                IBridgeMethod[] iBridgeMethodArr = new IBridgeMethod[10];
                iBridgeMethodArr[0] = new LocalPhoneNoMethod(providerFactory);
                iBridgeMethodArr[1] = new C806400VdT(providerFactory);
                iBridgeMethodArr[2] = new C814000Vpj(providerFactory);
                iBridgeMethodArr[3] = new C814060Vpp(providerFactory);
                iBridgeMethodArr[4] = new C116J(providerFactory);
                iBridgeMethodArr[5] = new C1514020pOP(providerFactory);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IJSBridgeMethodProvider.class, false);
                if (serviceFromMap != null) {
                    iJSBridgeMethodProviderLIZIZ = (IJSBridgeMethodProvider) serviceFromMap;
                } else {
                    iJSBridgeMethodProviderLIZIZ = JSBridgeMethodProviderImpl.LIZIZ();
                }
                iBridgeMethodArr[6] = iJSBridgeMethodProviderLIZIZ.LIZ(providerFactory);
                Object objCreateFetchMethod = MainServiceImpl.createIMainServicebyMonsterPlugin(false).createFetchMethod(providerFactory);
                Intrinsics.checkNotNull(objCreateFetchMethod, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.bridge.BaseBridgeMethod");
                iBridgeMethodArr[7] = objCreateFetchMethod;
                Object objCreateOpenSchemaMethod = MainServiceImpl.createIMainServicebyMonsterPlugin(false).createOpenSchemaMethod(providerFactory);
                Intrinsics.checkNotNull(objCreateOpenSchemaMethod, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bullet.bridge.BaseBridgeMethod");
                iBridgeMethodArr[8] = objCreateOpenSchemaMethod;
                iBridgeMethodArr[9] = C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PROTECT, new C815800Vsd(new WeakReference(objProvideInstance), iESJsBridge), "openAweme");
                return CollectionsKt__CollectionsKt.listOf((Object[]) iBridgeMethodArr);
            }
        };
        C1512970pMi.a.registerService(InterfaceC1544360qBL.class, new InterfaceC1544360qBL() { // from class: X.0qAE
            @Override // X.InterfaceC1544360qBL
            public final void startActivity(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                AppJumpEntry.startActivity(context2, intent, TokenCert.Companion.with("bpea-sif_open_appjump"));
            }
        });
        sifBuilder.LIZLLL = new AbstractC535490Ksa() { // from class: X.0KsZ
            @Override // X.AbstractC535490Ksa
            public final void LIZ(View view, String imageUri) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                c537230KvO.LIZ(view, imageUri);
            }
        };
        sifBuilder.LIZIZ = new InterfaceC1542430q8E() { // from class: X.0q8R
            @Override // X.InterfaceC1542430q8E
            public final void LIZ(Activity activity, String str, ContextProviderFactory contextProviderFactory) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                new C1555190qSo().LIZ(activity, str, contextProviderFactory);
            }
        };
        sifBuilder.LIZJ = new InterfaceC1500900p3F() { // from class: X.0pPV
            @Override // X.InterfaceC1500900p3F
            public final void LIZIZ(Context context2, C1500910p3G c1500910p3G) {
                Intrinsics.checkNotNullParameter(context2, "context");
                InterfaceC1514710pPW interfaceC1514710pPW = interfaceC1514710pPWLJIILJJIL;
                if (interfaceC1514710pPW != null) {
                    interfaceC1514710pPW.LIZIZ(context2, new C1514730pPY(c1500910p3G.LIZ, c1500910p3G.LIZIZ));
                }
            }

            @Override // X.InterfaceC1500900p3F
            public final void LIZ(Activity activity, C1500910p3G c1500910p3G, SSWebView sSWebView, ContextProviderFactory contextProviderFactory) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                InterfaceC1514710pPW interfaceC1514710pPW = interfaceC1514710pPWLJIILJJIL;
                if (interfaceC1514710pPW != null) {
                    interfaceC1514710pPW.LIZ(activity, new C1514730pPY(c1500910p3G.LIZ, c1500910p3G.LIZIZ), contextProviderFactory);
                }
            }
        };
        sifBuilder.LJI = new InterfaceC996903oK() { // from class: X.03oJ
            @Override // X.InterfaceC996903oK
            public final View getView(Context context2, int i, ViewGroup viewGroup, boolean z) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C996703oI().getView(context2, i, viewGroup, z);
            }
        };
        sifBuilder.LJIIIZ = new InterfaceC1512570pM4() { // from class: X.0pOV
            /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
            @Override // X.InterfaceC1512570pM4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.json.JSONObject r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "rawData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "cid"
                    java.lang.String r2 = r6.optString(r0)
                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                    r3 = 0
                    if (r0 == 0) goto L17
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIJJI(r2)
                    goto L18
                L17:
                    r0 = r3
                L18:
                    java.lang.String r1 = "preload_channel_name"
                    if (r0 == 0) goto L2a
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto L2a
                    java.lang.String r0 = r0.getChannelName()     // Catch: java.lang.Throwable -> L53
                L26:
                    r6.put(r1, r0)     // Catch: java.lang.Throwable -> L53
                    goto L2c
                L2a:
                    r0 = r3
                    goto L26
                L2c:
                    if (r2 == 0) goto L2f
                    goto L32
                L2f:
                    r1 = 0
                    goto L36
                L32:
                    long r1 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> L53
                L36:
                    java.lang.String r0 = "is_scroll_back"
                    java.lang.Object r1 = X.C2018507oi.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L53
                    boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L53
                    if (r0 == 0) goto L43
                    r3 = r1
                    java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L53
                L43:
                    java.lang.String r1 = "is_reverse_fresh_ad"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L53
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Throwable -> L53
                    org.json.JSONObject r0 = r6.put(r1, r0)     // Catch: java.lang.Throwable -> L53
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L53
                    return
                L53:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.SifAdSdkServiceImpl$init$7"
                    java.lang.String r2 = "packetAdInfo"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1514080pOV.LIZ(org.json.JSONObject):void");
            }
        };
        sifBuilder.LJIIJ = new InterfaceC1544370qBM() { // from class: X.0qAe
            @Override // X.InterfaceC1544370qBM
            public final boolean LIZ(SSWebView sSWebView) {
                if (sSWebView != null && sSWebView.getLastClickTime() > 0) {
                    return true;
                }
                return false;
            }
        };
        sifBuilder.LJ = new InterfaceC1521160pZv() { // from class: X.0pZt
            @Override // X.InterfaceC1521160pZv
            public final Map<Authenticator, AuthPriority> LIZ(ContextProviderFactory contextProvider) {
                Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
                return MapsKt__MapsKt.mutableMapOf(new Pair(OpenPlatformOfgJsbService.createIOpenPlatformOfgJsbServicebyMonsterPlugin(false).provideXbridgeAuthenticator(contextProvider), AuthPriority.HIGH));
            }
        };
        sifBuilder.LJIIIIZZ = new InterfaceC1544750qBy() { // from class: X.0qBx
            @Override // X.InterfaceC1544750qBy
            public final boolean LIZIZ(AppCompatActivity context2, ValueCallback<Uri[]> valueCallback, String[] strArr) {
                Intrinsics.checkNotNullParameter(context2, "context");
                InterfaceC1544760qBz interfaceC1544760qBz = webFileChooseDependImplLIZIZ;
                if (interfaceC1544760qBz != null) {
                    return interfaceC1544760qBz.LIZIZ(context2, valueCallback, strArr);
                }
                return false;
            }

            @Override // X.InterfaceC1544750qBy
            public final void LIZ(Context context2, ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
                Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
                Intrinsics.checkNotNullParameter(acceptType, "acceptType");
                Intrinsics.checkNotNullParameter(capture, "capture");
                InterfaceC1544760qBz interfaceC1544760qBz = webFileChooseDependImplLIZIZ;
                if (interfaceC1544760qBz != null) {
                    interfaceC1544760qBz.LIZ(context2, uploadMsg, acceptType, capture);
                }
            }
        };
        sifBuilder.LJII = new AbstractC1542190q7q() { // from class: X.0q7y
            @Override // X.InterfaceC1542170q7o
            public final GeckoXResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }
        };
        C1542410q8C.LIZ(sifBuilder);
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final void LJIIIIZZ(EventType eventTypt, C1513180pN3 eventMsg) {
        Intrinsics.checkNotNullParameter(eventTypt, "eventTypt");
        Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
        Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
        C1513140pMz.LIZ().LIZ(eventTypt, eventMsg);
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final InterfaceC1550700qLZ LJII(C1543440q9r model, C1543660qAD viewStrategy) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(viewStrategy, "viewStrategy");
        Lazy<Sif> lazy = Sif.LIZIZ;
        String str = model.LIZIZ;
        if (str == null) {
            str = "";
        }
        SifLoaderBuilder sifLoaderBuilderLJIIJ = LJIIJ(new SifLoaderBuilder(str, viewStrategy), model);
        if (sifLoaderBuilderLJIIJ == null) {
            return null;
        }
        InterfaceC1553110qPS interfaceC1553110qPSLIZIZ = C1542410q8C.LIZIZ(sifLoaderBuilderLJIIJ);
        if (!(interfaceC1553110qPSLIZIZ instanceof InterfaceC1550700qLZ)) {
            return null;
        }
        return (InterfaceC1550700qLZ) interfaceC1553110qPSLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ISifAdSdkService
    public final InterfaceC1552550qOY LJ(C1543440q9r model, C1545310qCs viewStrategy) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(viewStrategy, "viewStrategy");
        String str = model.LIZIZ;
        if (str == null) {
            str = "";
        }
        SifLoaderBuilder sifLoaderBuilderLJIIJ = LJIIJ(new SifLoaderBuilder(str, viewStrategy), model);
        if (sifLoaderBuilderLJIIJ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifAdSdkServiceImpl loadContainerView url = ");
        sb.append(model.LIZIZ);
        SifLogger.d("Sif-", StringBuilderCache.release(sb));
        Lazy<Sif> lazy = Sif.LIZIZ;
        InterfaceC1553110qPS interfaceC1553110qPSLIZIZ = C1542410q8C.LIZIZ(sifLoaderBuilderLJIIJ);
        if (!(interfaceC1553110qPSLIZIZ instanceof InterfaceC1552550qOY)) {
            return null;
        }
        return (InterfaceC1552550qOY) interfaceC1553110qPSLIZIZ;
    }

    public final SifLoaderBuilder LJIIJ(SifLoaderBuilder sifLoaderBuilder, C1543440q9r c1543440q9r) {
        boolean z;
        String string;
        C1543860qAX c1543860qAXLIZLLL;
        Object obj;
        Bundle bundle;
        String str = c1543440q9r.LIZIZ;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1530150poQ interfaceC1530150poQ = null;
        if (z) {
            return null;
        }
        LJIILIIL(c1543440q9r.LIZ);
        try {
            Bundle bundle2 = c1543440q9r.LIZJ;
            if (bundle2 == null) {
                obj = null;
            } else {
                obj = bundle2.get("creative_id");
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.length() > 0 && (bundle = c1543440q9r.LIZJ) != null) {
                bundle.putLong("creative_id", Long.parseLong(strValueOf));
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sif4", "conbui", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid parse err, ");
            sb.append(e.getMessage());
            SifLogger.e("Sif-", StringBuilderCache.release(sb), null);
        }
        Bundle bundle3 = c1543440q9r.LIZJ;
        sifLoaderBuilder.LIZJ = bundle3;
        sifLoaderBuilder.LJIILL = c1543440q9r.LIZLLL;
        ContextProviderFactory contextProviderFactory = c1543440q9r.LJ;
        if (contextProviderFactory != null) {
            sifLoaderBuilder.LJFF = contextProviderFactory;
        }
        sifLoaderBuilder.LJIIJ = c1543440q9r.LJFF;
        sifLoaderBuilder.LJ = c1543440q9r.LJIIJ;
        sifLoaderBuilder.LJIILLIIL = c1543440q9r.LJIILJJIL;
        sifLoaderBuilder.LJIIL = c1543440q9r.LJIILL;
        sifLoaderBuilder.LJIIIIZZ = c1543440q9r.LJIIL;
        sifLoaderBuilder.LJI = c1543440q9r.LJIIJJI;
        sifLoaderBuilder.LJII = c1543440q9r.LJII;
        sifLoaderBuilder.LJIIJJI = c1543440q9r.LJIIIZ;
        sifLoaderBuilder.LJIILJJIL = c1543440q9r.LJIJ;
        sifLoaderBuilder.LJIL = c1543440q9r.LJIIZILJ;
        sifLoaderBuilder.LJIJJ = c1543440q9r.LJIILLIIL;
        if (bundle3 != null) {
            string = bundle3.getString("preload_channel_name");
        } else {
            string = null;
        }
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            String strLJIIIIZZ = iAdLandPagePreloadServiceLJIILL.LJIIIIZZ(string);
            String strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(strLJIIIIZZ);
            String strLJ = C1532150pre.LJ.LJ(strLJIILJJIL);
            Intrinsics.checkNotNull(strLJ);
            final C1555350qT4 c1555350qT4 = new C1555350qT4(strLJ, string, strLJIIIIZZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Sif url intercept, scene = ");
            sb2.append(strLJIIIIZZ);
            sb2.append(", accessKey = ");
            sb2.append(strLJIILJJIL);
            sb2.append(", geckoDir = ");
            sb2.append(strLJ);
            sb2.append(", landPageInterceptor = ");
            sb2.append(c1555350qT4);
            sb2.append("，preloadChannelName = ");
            sb2.append(string);
            SifLogger.d("WebOfflineResourceLoader", StringBuilderCache.release(sb2));
            interfaceC1530150poQ = new InterfaceC1530150poQ() { // from class: X.0pqj
                @Override // X.InterfaceC1530150poQ
                public final WebResourceResponse intercept(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    return c1555350qT4.intercept(url);
                }
            };
        }
        sifLoaderBuilder.LJIJI = interfaceC1530150poQ;
        InterfaceC1544050qAq interfaceC1544050qAq = c1543440q9r.LJIILIIL;
        if (interfaceC1544050qAq != null) {
            sifLoaderBuilder.LJIJJLI = interfaceC1544050qAq;
        }
        final String str2 = c1543440q9r.LJI;
        if (str2 != null) {
            sifLoaderBuilder.LJIIIZ = new AbstractC1542190q7q() { // from class: X.0q7w
                @Override // X.AbstractC1542190q7q, X.InterfaceC1542170q7o
                public final String getGeckoAccessKey() {
                    return str2;
                }

                @Override // X.InterfaceC1542170q7o
                public final GeckoXResourceLoadStrategy getResourceLoadStrategy() {
                    return new GeckoXResourceLoadStrategy();
                }
            };
        }
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null && (c1543860qAXLIZLLL = iAdHybridServiceLIZ.LIZLLL()) != null) {
            sifLoaderBuilder.LJJ = c1543860qAXLIZLLL;
        }
        return sifLoaderBuilder;
    }
}
