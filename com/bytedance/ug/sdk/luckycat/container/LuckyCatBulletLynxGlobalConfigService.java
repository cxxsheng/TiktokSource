package com.bytedance.ug.sdk.luckycat.container;

import X.C0WN4;
import X.C1156620g5x;
import X.C1157430g7G;
import X.C1157470g7K;
import X.C1160410gC4;
import X.C1237220iBx;
import X.C1509930pHo;
import X.C2388611IVs;
import X.C818870Vxa;
import X.InterfaceC1151290fxM;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.network.XRequestMethod;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatBulletLynxGlobalConfigService implements ILynxGlobalConfigService {
    public final LuckyCatBulletImpl a;

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final String getBid() {
        return "BDUG_BID";
    }

    @Override // com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final List<Class<? extends ISchemaModel>> getExtraModelType() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Class<? extends ISchemaModel> getModelType() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final void onRegister(String str) {
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final void onUnRegister() {
    }

    public LuckyCatBulletLynxGlobalConfigService(LuckyCatBulletImpl luckyCatBulletImpl) {
        this.a = luckyCatBulletImpl;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final ILynxClientDelegate createGlobalClientDelegate(ContextProviderFactory contextProviderFactory) {
        return ILynxGlobalConfigService.DefaultImpls.createGlobalClientDelegate(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<?> createLynxModule(ContextProviderFactory contextProviderFactory) {
        return ILynxGlobalConfigService.DefaultImpls.createLynxModule(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory contextProviderFactory) {
        contextProviderFactory.registerHolder(XRequestMethod.IRequestInterceptor.class, new XRequestMethod.IRequestInterceptor() { // from class: X.0Kaa
            @Override // com.bytedance.sdk.xbridge.cn.network.XRequestMethod.IRequestInterceptor
            public final String addParamsToUrl(String str) {
                return LuckyCatConfigManager.getInstance().addCommonParams(str, true);
            }
        });
        return new IBulletLifeCycleV2.Base() { // from class: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService.createKitViewLifecycleDelegate.1
            public final void LJJIIZI(Uri uri, IKitViewService iKitViewService) throws JSONException {
                String sessionId;
                Scenes scene;
                String string;
                super.onEnterBackground(uri, iKitViewService);
                if (iKitViewService != null && (sessionId = iKitViewService.getSessionId()) != null) {
                    BulletContext context = BulletContextManager.Companion.getInstance().getContext(sessionId);
                    if (context != null) {
                        scene = context.getScene();
                    } else {
                        scene = null;
                    }
                    if (scene == Scenes.AbsActivity) {
                        if (uri == null || (string = uri.toString()) == null) {
                            string = "";
                        }
                        LJJIJIIJIL(iKitViewService, string, false);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void onEnterBackground(Uri uri, IKitViewService iKitViewService) throws JSONException {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    LJJIIZI(uri, iKitViewService);
                    return;
                }
                if (iKitViewService == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_ug_sdk_luckycat_container_LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterBackground", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "bullet_hide", bulletContext);
                LJJIIZI(uri, iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycleV2.Base, com.bytedance.ies.bullet.core.IBulletLifeCycleV2
            public final void onEnterForeground(Uri uri, IKitViewService iKitViewService) throws JSONException {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    LJJIJ(uri, iKitViewService);
                    return;
                }
                if (iKitViewService == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_ug_sdk_luckycat_container_LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onEnterForeground", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "bullet_show", bulletContext);
                LJJIJ(uri, iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                View viewRealView;
                final View viewRealView2;
                ViewTreeObserver viewTreeObserver;
                super.onKitViewCreate(uri, iKitViewService);
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                } else {
                    viewRealView = null;
                }
                luckyCatConfigManager.onLynxViewCreated(viewRealView);
                if (iKitViewService != null && (viewRealView2 = iKitViewService.realView()) != null && (viewTreeObserver = viewRealView2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0g6B
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                            int iLJ = (int) C1156720g67.LJ(viewRealView2.getWidth(), luckyCatConfigManager2.getAppContext());
                            LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                            int iLJ2 = (int) C1156720g67.LJ(viewRealView2.getHeight(), luckyCatConfigManager3.getAppContext());
                            linkedHashMap.put("lynxview_width", Integer.valueOf(iLJ));
                            linkedHashMap.put("lynxview_height", Integer.valueOf(iLJ2));
                            ViewTreeObserver viewTreeObserver2 = viewRealView2.getViewTreeObserver();
                            if (viewTreeObserver2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                            }
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    LJJIJIIJI(uri, iBulletContainer);
                    return;
                }
                if (iBulletContainer == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = iBulletContainer.getBulletContext();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_ug_sdk_luckycat_container_LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onLoadStart", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "will_start_loading", bulletContext);
                LJJIJIIJI(uri, iBulletContainer);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJ(android.net.Uri r9, com.bytedance.ies.bullet.service.base.IKitViewService r10) throws org.json.JSONException {
                /*
                    r8 = this;
                    super.onEnterForeground(r9, r10)
                    if (r10 == 0) goto L6d
                    java.lang.String r1 = r10.getSessionId()
                    if (r1 == 0) goto L6d
                    com.bytedance.ies.bullet.core.BulletContextManager$Companion r0 = com.bytedance.ies.bullet.core.BulletContextManager.Companion
                    com.bytedance.ies.bullet.core.BulletContextManager r0 = r0.getInstance()
                    com.bytedance.ies.bullet.core.BulletContext r7 = r0.getContext(r1)
                    r5 = 0
                    if (r7 == 0) goto L75
                    com.bytedance.ies.bullet.core.common.Scenes r0 = r7.getScene()
                L1c:
                    com.bytedance.ies.bullet.core.common.Scenes r4 = com.bytedance.ies.bullet.core.common.Scenes.AbsActivity
                    r3 = 1
                    if (r0 == r4) goto L2b
                    if (r7 == 0) goto L73
                    com.bytedance.ies.bullet.core.common.Scenes r1 = r7.getScene()
                L27:
                    com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.Card
                    if (r1 != r0) goto L5a
                L2b:
                    if (r9 == 0) goto L71
                    java.lang.String r0 = "surl"
                    java.lang.String r6 = r9.getQueryParameter(r0)
                L33:
                    com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r1 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
                    java.lang.String r0 = "LuckyCatConfigManager.getInstance()"
                    kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                    boolean r0 = r1.isDebug()
                    if (r0 == 0) goto L4e
                    if (r6 == 0) goto L4e
                    r2 = 2
                    java.lang.String r1 = "https://ugflow.gf.bytedance.net/"
                    r0 = 0
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r1, r0, r2, r5)
                    if (r0 == r3) goto L5a
                L4e:
                    com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService r0 = com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService.this
                    com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletImpl r1 = r0.a
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r10)
                    r1.setKitServiceRef(r0)
                L5a:
                    if (r7 == 0) goto L60
                    com.bytedance.ies.bullet.core.common.Scenes r5 = r7.getScene()
                L60:
                    if (r5 != r4) goto L6d
                    if (r9 == 0) goto L6e
                    java.lang.String r0 = r9.toString()
                    if (r0 == 0) goto L6e
                L6a:
                    LJJIJIIJIL(r10, r0, r3)
                L6d:
                    return
                L6e:
                    java.lang.String r0 = ""
                    goto L6a
                L71:
                    r6 = r5
                    goto L33
                L73:
                    r1 = r5
                    goto L27
                L75:
                    r0 = r5
                    goto L1c
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService.AnonymousClass1.LJJIJ(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService):void");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                BulletContext bulletContext;
                if (C0WN4.LIZ()) {
                    super.onLoadUriSuccess(uri, iKitViewService);
                    ILuckyDogContainerLifeCycleService iLuckyDogContainerLifeCycleService = (ILuckyDogContainerLifeCycleService) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
                    if (iLuckyDogContainerLifeCycleService != null) {
                        iLuckyDogContainerLifeCycleService.onLoadUriSuccess(uri, iKitViewService);
                        return;
                    }
                    return;
                }
                if (iKitViewService == null) {
                    bulletContext = null;
                } else {
                    try {
                        bulletContext = (BulletContext) iKitViewService.getContext().getDependency(BulletContext.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1", "com_bytedance_ug_sdk_luckycat_container_LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_onLoadUriSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SecurityServiceImpl.LJIIIIZZ().LIZJ();
                C1237220iBx.LIZ.LIZIZ(uri, "did_finish_load", bulletContext);
                super.onLoadUriSuccess(uri, iKitViewService);
                ILuckyDogContainerLifeCycleService iLuckyDogContainerLifeCycleService2 = (ILuckyDogContainerLifeCycleService) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class);
                if (iLuckyDogContainerLifeCycleService2 == null) {
                    return;
                }
                iLuckyDogContainerLifeCycleService2.onLoadUriSuccess(uri, iKitViewService);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJIIJI(android.net.Uri r7, com.bytedance.ies.bullet.core.container.IBulletContainer r8) {
                /*
                    r6 = this;
                    super.onLoadStart(r7, r8)
                    r5 = 0
                    if (r8 == 0) goto L42
                    com.bytedance.ies.bullet.core.BulletContext r0 = r8.getBulletContext()
                    if (r0 == 0) goto L42
                    com.bytedance.ies.bullet.core.common.Scenes r1 = r0.getScene()
                L10:
                    com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.Card
                    if (r1 != r0) goto L34
                    com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
                    boolean r0 = r0.enableTabPageRelease()
                    if (r0 == 0) goto L2b
                    java.lang.Class<com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService> r0 = com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService.class
                    com.bytedance.ug.sdk.service.IUgService r0 = com.bytedance.ug.sdk.service.UgServiceMgr.get(r0)
                    com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService r0 = (com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService) r0
                    if (r0 == 0) goto L2b
                    r0.onLoadStart(r7, r8)
                L2b:
                    com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger r0 = X.C818870Vxa.LIZ
                    boolean r0 = r0.LIZJ()
                    if (r0 == 0) goto L73
                    goto L44
                L34:
                    java.lang.Class<com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService> r0 = com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService.class
                    com.bytedance.ug.sdk.service.IUgService r0 = com.bytedance.ug.sdk.service.UgServiceMgr.get(r0)
                    com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService r0 = (com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService) r0
                    if (r0 == 0) goto L2b
                    r0.onLoadStart(r7, r8)
                    goto L2b
                L42:
                    r1 = r5
                    goto L10
                L44:
                    java.lang.String r0 = "predefine"
                    java.lang.String r0 = r7.getQueryParameter(r0)     // Catch: java.lang.Exception -> L67
                    boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L67
                    if (r0 != 0) goto L73
                    if (r8 == 0) goto L7f
                    com.bytedance.ies.bullet.core.BulletContext r0 = r8.getBulletContext()     // Catch: java.lang.Exception -> L67
                    if (r0 == 0) goto L75
                    X.0pi5 r0 = r0.getLynxContext()     // Catch: java.lang.Exception -> L67
                    if (r0 == 0) goto L75
                    r0 = 231(0xe7, float:3.24E-43)
                    kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)     // Catch: java.lang.Exception -> L67
                    kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r0     // Catch: java.lang.Exception -> L67
                    goto L75
                L67:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1"
                    java.lang.String r2 = "com_bytedance_ug_sdk_luckycat_container_LuckyCatBulletLynxGlobalConfigService$createKitViewLifecycleDelegate$1__onLoadStart$___twin___"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L73:
                    if (r8 == 0) goto L7f
                L75:
                    com.bytedance.ies.bullet.core.BulletContext r0 = r8.getBulletContext()
                    if (r0 == 0) goto L7f
                    com.bytedance.ies.bullet.core.common.Scenes r5 = r0.getScene()
                L7f:
                    com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.AbsActivity
                    if (r5 != r0) goto L98
                    java.util.List<X.0g3J> r0 = X.C1154970g3I.LIZIZ
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L98
                    java.lang.String r0 = "surl"
                    java.lang.String r0 = r7.getQueryParameter(r0)
                    X.C1154970g3I.LIZIZ(r0)
                L98:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService.AnonymousClass1.LJJIJIIJI(android.net.Uri, com.bytedance.ies.bullet.core.container.IBulletContainer):void");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                String sessionId;
                InterfaceC1151290fxM interfaceC1151290fxM;
                AtomicInteger atomicInteger = C1157430g7G.LIZ;
                C1160410gC4.LIZ("SlardarAscribeManager", "onContainerClose");
                if (C1157430g7G.LIZIZ.get()) {
                    Npth.removeTag("polaris_last_proxy_scene_key");
                    Npth.removeTag("polaris_last_proxy_ug_activity_id");
                }
                if (C1157430g7G.LIZJ.get()) {
                    int i = C1157430g7G.LIZ.get();
                    int i2 = 1;
                    if (1 <= i) {
                        while (true) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("polaris_last_resource_load_");
                            sb.append(i2);
                            Npth.removeTag(StringBuilderCache.release(sb));
                            if (i2 == i) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                super.onKitViewDestroy(uri, iKitViewService, th);
                if (C818870Vxa.LIZ.LJII()) {
                    if (iKitViewService == null || (sessionId = iKitViewService.getSessionId()) == null) {
                        sessionId = "";
                    }
                    if (!TextUtils.isEmpty(sessionId) && (interfaceC1151290fxM = (InterfaceC1151290fxM) C1509930pHo.LIZ(sessionId).provideInstance(InterfaceC1151290fxM.class)) != null) {
                        interfaceC1151290fxM.onDestroy();
                    }
                }
            }

            public static void LJJIJIIJIL(IKitViewService iKitViewService, String str, boolean z) throws JSONException {
                String str2;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "lynx");
                if (z && LuckyCatConfigManager.getInstance().enablePassPageVisibleParams()) {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    Map<String, Object> passPageVisibleParams = luckyCatConfigManager.getPassPageVisibleParams();
                    if (passPageVisibleParams != null) {
                        for (Map.Entry<String, Object> entry : passPageVisibleParams.entrySet()) {
                            if (entry.getKey() != null && entry.getValue() != null) {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    jSONObject2.put("url", str);
                }
                jSONObject.putOpt("data", jSONObject2);
                jSONObject.put("msg", "success");
                ArrayList arrayList = new ArrayList();
                Object objJsonObjectToJavaOnlyMap = C1157470g7K.b.jsonObjectToJavaOnlyMap(jSONObject);
                if (objJsonObjectToJavaOnlyMap != null) {
                    arrayList.add(objJsonObjectToJavaOnlyMap);
                }
                if (iKitViewService != null) {
                    if (z) {
                        str2 = "luckycatOnVisible";
                    } else {
                        str2 = "luckycatOnInvisible";
                    }
                    iKitViewService.sendEvent(str2, arrayList, false);
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<?> createBehaviors(ContextProviderFactory contextProviderFactory) {
        Object objCreateFailure;
        boolean booleanQueryParameter;
        Uri uri;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        try {
            IContextProvider provider = contextProviderFactory.getProvider(Uri.class);
            if (provider != null && (uri = (Uri) provider.provideInstance()) != null) {
                booleanQueryParameter = uri.getBooleanQueryParameter("enable_canvas", false);
            } else {
                booleanQueryParameter = false;
            }
            objCreateFailure = Boolean.valueOf(booleanQueryParameter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletLynxGlobalConfigService", "cbeh1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        if (C818870Vxa.LIZ.LIZ() && zBooleanValue) {
            z = true;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        Context appContext = luckyCatConfigManager.getAppContext();
        Intrinsics.checkExpressionValueIsNotNull(appContext, "LuckyCatConfigManager.getInstance().appContext");
        StringBuilder sb = new StringBuilder();
        List<String> list = C2388611IVs.LIZ;
        C1156620g5x c1156620g5x = new C1156620g5x(appContext, "BDUG_BID", z);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start create ");
                sb2.append(str);
                sb.append(StringBuilderCache.release(sb2));
                sb.append("\n");
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
                if (objNewInstance instanceof ILuckyCatBehaviorCreator) {
                    for (Object obj : ((ILuckyCatBehaviorCreator) objNewInstance).create(c1156620g5x)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("create behavior ");
                        sb3.append(obj);
                        sb.append(StringBuilderCache.release(sb3));
                        sb.append("\n");
                        arrayList2.add(obj);
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("end create ");
                sb4.append(str);
                sb.append(StringBuilderCache.release(sb4));
                sb.append("\n");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.beh.LuckyCatBehaviorManager", "gbeh1", "java/lang/Throwable", ProfileManager.VERSION);
                sb.append(th2.getMessage());
            }
        }
        C1160410gC4.LIZJ("LuckyCatBehaviorManager", sb.toString());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0176  */
    @Override // com.bytedance.ies.bullet.service.base.ICommonConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r19) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletLynxGlobalConfigService.getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):java.util.Map");
    }
}
