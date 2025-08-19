package com.bytedance.bdp.app.minigame.lynx.view;

import X.C0J50;
import X.C2226371ByC;
import X.C2226381ByD;
import X.C2226451ByK;
import X.C2226461ByL;
import X.C2226471ByM;
import X.C2226751Byo;
import X.C496360JRv;
import X.InterfaceC2226001Bxb;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.minigame.lynx.GameBullet;
import com.bytedance.bdp.app.minigame.lynx.service.BulletContextService;
import com.bytedance.bdp.app.minigame.lynx.view.MiniGameBulletCard;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.VerticalPosition;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class MiniGameBulletCard {
    public final String LIZ = "GameBullet_MiniGameBulletCard";

    public static String LIZ(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        C2226471ByM c2226471ByMLIZ = C2226371ByC.LIZ(containerId);
        if (c2226471ByMLIZ == null) {
            return "something is null";
        }
        if (c2226471ByMLIZ.LJIIIIZZ != null) {
            BdpPool.postMain(new ALambdaS878S0100000_47(c2226471ByMLIZ, 68));
            return null;
        }
        return "bulletContainer is null";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.1ByH] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.1ByL, com.bytedance.ies.bullet.core.IBulletLifeCycle] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1Bxa] */
    public final void LIZJ(C2226451ByK openBulletConfig) {
        boolean z;
        Intrinsics.checkNotNullParameter(openBulletConfig, "openBulletConfig");
        final C2226471ByM c2226471ByM = openBulletConfig.LIZIZ;
        IBulletLifecycleListener iBulletLifecycleListener = openBulletConfig.LIZJ;
        final BdpAppContext bdpAppContext = openBulletConfig.LIZ;
        if (TextUtils.isEmpty(c2226471ByM.LJ)) {
            if (iBulletLifecycleListener != null) {
                iBulletLifecycleListener.onLoadFailed("schema is empty");
                return;
            }
            return;
        }
        Context currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(currentActivity, "getInst()\n            .g…ass.java).hostApplication");
        }
        C0J50 miniAppContainerView = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getMiniAppContainerView();
        if (miniAppContainerView == null) {
            if (c2226471ByM.LJII) {
                c2226471ByM.LJII = false;
                ((LaunchTaskOptService) bdpAppContext.getService(LaunchTaskOptService.class)).delayIOTask("GameBullet", new ALambdaS572S0200000_47(this, openBulletConfig, 13));
                return;
            } else {
                if (iBulletLifecycleListener != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appContainer is null, containerId=");
                    sb.append(c2226471ByM.LIZ);
                    iBulletLifecycleListener.onLoadFailed(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
        }
        c2226471ByM.LJIIIZ = miniAppContainerView;
        final BulletLocation bulletLocationLIZIZ = LIZIZ(currentActivity, bdpAppContext, C2226371ByC.LIZIZ(c2226471ByM.LJ));
        try {
            final C2226751Byo c2226751Byo = new C2226751Byo(currentActivity, c2226471ByM.LIZIZ);
            if (C2226371ByC.LIZIZ(c2226471ByM.LJ).LJI == 1) {
                z = true;
            } else {
                z = false;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(z);
            final Context context = currentActivity;
            final ?? r13 = new InterfaceC2226001Bxb(c2226471ByM, atomicBoolean, context, bdpAppContext, c2226751Byo, bulletLocationLIZIZ) { // from class: X.1ByH
                public final /* synthetic */ C2226471ByM LIZIZ;
                public final /* synthetic */ AtomicBoolean LIZJ;
                public final /* synthetic */ C2226751Byo LIZLLL;
                public final /* synthetic */ BulletLocation LJ;

                @Override // X.InterfaceC2226001Bxb
                public final void LIZIZ() {
                    BdpLogger.i(this.LIZ.LIZ, "onMgPublishToTmg");
                }

                @Override // X.InterfaceC2226001Bxb
                public final void LIZ(XReadableMap xReadableMap) {
                    String string;
                    String string2;
                    String string3;
                    String str = "";
                    if (xReadableMap == null || (string = xReadableMap.getString("eventName")) == null) {
                        string = "";
                    }
                    if (Intrinsics.areEqual(string, "pageReady")) {
                        if (xReadableMap != null && (string3 = xReadableMap.getString("containerId")) != null) {
                            str = string3;
                        }
                        if (Intrinsics.areEqual(str, this.LIZIZ.LIZ) && C2226371ByC.LIZ(str) != null && this.LIZJ.compareAndSet(true, false)) {
                            if (xReadableMap == null || (string2 = xReadableMap.getString("code")) == null) {
                                string2 = "0";
                            }
                            if (Intrinsics.areEqual(ProfileManager.VERSION, string2)) {
                                this.LIZ.LIZLLL(this.LIZIZ, this.LIZLLL, this.LJ);
                            } else {
                                C2226751Byo c2226751Byo2 = this.LIZLLL;
                                c2226751Byo2.getClass();
                                BdpPool.postMain(new ALambdaS878S0100000_47(c2226751Byo2, 67));
                            }
                            String str2 = this.LIZ.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("pageReady code=");
                            sb2.append(string2);
                            BdpLogger.i(str2, StringBuilderCache.release(sb2));
                        }
                    }
                }

                {
                    this.LIZLLL = c2226751Byo;
                    this.LJ = bulletLocationLIZIZ;
                }
            };
            ?? r3 = new IBulletLifeCycle(this, c2226471ByM, iBulletLifecycleListener, new JsEventSubscriber(c2226471ByM, r13) { // from class: X.1Bxa
                public final C2226471ByM a;
                public final InterfaceC2226001Bxb b;
                public final String c;

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                    InterfaceC2226001Bxb interfaceC2226001Bxb;
                    Object objCreateFailure;
                    Object obj;
                    Map<String, Object> map;
                    Object obj2;
                    Map<String, Object> map2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    String eventName = jsEvent.getEventName();
                    Map<String, Object> map3 = null;
                    if (Intrinsics.areEqual(eventName, "mg_lynx_publish_to_tmg_event")) {
                        InterfaceC2226001Bxb interfaceC2226001Bxb2 = this.b;
                        if (interfaceC2226001Bxb2 != null) {
                            jsEvent.getParams();
                            interfaceC2226001Bxb2.LIZIZ();
                        }
                        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(this.a.LIZIZ);
                        if (appContextByAppId != null) {
                            try {
                                XReadableMap params = jsEvent.getParams();
                                if (params != null && (map2 = params.toMap()) != null) {
                                    obj2 = map2.get("data");
                                } else {
                                    obj2 = null;
                                }
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                objCreateFailure = (Map) obj2;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.mi.ly.v.MiniGameBulletEventSubscriber", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = mapEmptyMap;
                            }
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry entry : ((Map) objCreateFailure).entrySet()) {
                                jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
                            }
                            XReadableMap params2 = jsEvent.getParams();
                            if (params2 == null || (map = params2.toMap()) == null || (obj = map.get("eventName")) == null) {
                                obj = "";
                            }
                            C495190JNi.LIZ(appContextByAppId, obj.toString(), jSONObject);
                        }
                    } else if (Intrinsics.areEqual(eventName, "mg_lynx_publish_to_client_event") && (interfaceC2226001Bxb = this.b) != null) {
                        interfaceC2226001Bxb.LIZ(jsEvent.getParams());
                    }
                    String str = this.c;
                    Object[] objArr = new Object[1];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onReceiveJsEvent container_id=");
                    sb2.append(this.a.LIZ);
                    sb2.append(" eventName=");
                    sb2.append(jsEvent.getEventName());
                    sb2.append(" param=");
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null) {
                        map3 = params3.toMap();
                    }
                    sb2.append(map3);
                    objArr[0] = StringBuilderCache.release(sb2);
                    BdpLogger.i(str, objArr);
                }

                {
                    Intrinsics.checkNotNullParameter(c2226471ByM, "bulletContext");
                    this.a = c2226471ByM;
                    this.b = r13;
                    this.c = "GameBullet_EVENT_Subscriber";
                }
            }, atomicBoolean, currentActivity, bdpAppContext, bulletLocationLIZIZ) { // from class: X.1ByL
                public final /* synthetic */ MiniGameBulletCard b;
                public final /* synthetic */ C2226471ByM c;
                public final /* synthetic */ IBulletLifecycleListener d;
                public final /* synthetic */ C2225991Bxa e;
                public final /* synthetic */ AtomicBoolean f;
                public final /* synthetic */ BulletLocation g;

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final ILynxClientDelegate getLynxClient() {
                    final C2226751Byo c2226751Byo2 = this.a;
                    return new ILynxClientDelegate.Base() { // from class: X.1Byi
                        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                        public final void onFirstScreen(IKitViewService iKitViewService) {
                            c2226751Byo2.setCanTouch(true);
                        }
                    };
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewCreate() {
                    BdpLogger.d(this.b.LIZ, "onBulletViewCreate", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewRelease() {
                    BdpLogger.d(this.b.LIZ, "onBulletViewRelease", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onOpen() {
                    BdpLogger.d(this.b.LIZ, "onOpen", this.c.LIZ());
                    C2226751Byo c2226751Byo2 = this.a;
                    final C2226471ByM c2226471ByM2 = this.c;
                    TimonTransmit.android_view_View_post(c2226751Byo2, new Runnable() { // from class: X.1ByQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2226371ByC.LIZJ(c2226471ByM2.LIZIZ, null, "onOpen", 6);
                        }
                    });
                    IBulletLifecycleListener iBulletLifecycleListener2 = this.d;
                    if (iBulletLifecycleListener2 != null) {
                        iBulletLifecycleListener2.onOpen();
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onClose() {
                    C2226471ByM c2226471ByMRemoveMiniGameBulletContext;
                    String str;
                    BulletContextService bulletContextService;
                    BdpLogger.i(this.b.LIZ, "onClose", this.c.LIZ());
                    String containerId = this.c.LIZ;
                    Intrinsics.checkNotNullParameter(containerId, "containerId");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeMiniGameBulletContext containerId=");
                    sb2.append(containerId);
                    sb2.append(" from=");
                    sb2.append("onClose");
                    BdpLogger.d("GameBullet_BulletHelper", StringBuilderCache.release(sb2));
                    String strRemove = C2226371ByC.LIZ.remove(containerId);
                    if (strRemove == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("removeMiniGameBulletContext containerId=");
                        sb3.append(containerId);
                        sb3.append(" not exist");
                        BdpLogger.e("GameBullet_BulletHelper", StringBuilderCache.release(sb3));
                    } else {
                        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(strRemove);
                        if (appContextByAppId != null && (bulletContextService = (BulletContextService) appContextByAppId.getService(BulletContextService.class)) != null) {
                            c2226471ByMRemoveMiniGameBulletContext = bulletContextService.removeMiniGameBulletContext(containerId, "onClose");
                        } else {
                            c2226471ByMRemoveMiniGameBulletContext = null;
                        }
                        Object[] objArr = new Object[1];
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("removeMiniGameBulletContext containerId=");
                        sb4.append(containerId);
                        sb4.append(' ');
                        if (c2226471ByMRemoveMiniGameBulletContext != null) {
                            str = "success";
                        } else {
                            str = "fail";
                        }
                        sb4.append(str);
                        objArr[0] = StringBuilderCache.release(sb4);
                        BdpLogger.i("GameBullet_BulletHelper", objArr);
                        C2226371ByC.LIZJ(strRemove, containerId, "onClose", 4);
                    }
                    IBulletLifecycleListener iBulletLifecycleListener2 = this.d;
                    if (iBulletLifecycleListener2 != null) {
                        iBulletLifecycleListener2.onClose(this.c.LIZ);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    BdpLogger.d(this.b.LIZ, "onKitViewCreate", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    BdpLogger.d(this.b.LIZ, "onLoadUriSuccess", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    BdpLogger.d(this.b.LIZ, "onRuntimeReady", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onFallback(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    BdpLogger.d(this.b.LIZ, "onFallback", this.c.LIZ());
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    BdpLogger.e(this.b.LIZ, "onLoadFail", this.c.LIZ(), e);
                    IBulletLifecycleListener iBulletLifecycleListener2 = this.d;
                    if (iBulletLifecycleListener2 != null) {
                        iBulletLifecycleListener2.onLoadFailed(e);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    BdpLogger.d(this.b.LIZ, "onLoadStart", this.c.LIZ());
                    Lazy lazy = GameBullet.LIZ;
                    C2225991Bxa jsEventSubscriber = this.e;
                    String containerId = this.c.LIZ;
                    Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
                    Intrinsics.checkNotNullParameter(containerId, "containerId");
                    EventCenter.registerJsEventSubscriber("mg_lynx_publish_to_tmg_event", jsEventSubscriber, containerId);
                    EventCenter.registerJsEventSubscriber("mg_lynx_publish_to_client_event", jsEventSubscriber, containerId);
                    if (!this.f.get()) {
                        this.b.LIZLLL(this.c, this.a, this.g);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    BdpLogger.d(this.b.LIZ, "onKitViewDestroy", this.c.LIZ());
                    Lazy lazy = GameBullet.LIZ;
                    C2225991Bxa jsEventSubscriber = this.e;
                    Intrinsics.checkNotNullParameter(jsEventSubscriber, "jsEventSubscriber");
                    EventCenter.unregisterJsEventSubscriber("mg_lynx_publish_to_tmg_event", jsEventSubscriber);
                    EventCenter.unregisterJsEventSubscriber("mg_lynx_publish_to_client_event", jsEventSubscriber);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    BdpLogger.d(this.b.LIZ, "onLoadModelSuccess", this.c.LIZ());
                    IBulletLifecycleListener iBulletLifecycleListener2 = this.d;
                    if (iBulletLifecycleListener2 != null) {
                        iBulletLifecycleListener2.onLoadSuccess(this.c.LIZ);
                    }
                }

                {
                    this.g = bulletLocationLIZIZ;
                }
            };
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            Uri uri = Uri.parse(c2226471ByM.LJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(bulletContext.schema)");
            Bundle bundle = new Bundle();
            bundle.putString("__x_session_id", c2226471ByM.LIZ);
            BulletContext orCreateContext = companion.getOrCreateContext("minigame", uri, bundle, false, null);
            BulletContainerContext containerContext = orCreateContext.getContainerContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (orCreateContext.getContainerContext().getGlobalProps() != null) {
                Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
                Intrinsics.checkNotNull(globalProps);
                linkedHashMap.putAll(globalProps);
            }
            Map<String, ? extends Object> mapEmptyMap = c2226471ByM.LJI;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            containerContext.setGlobalProps(linkedHashMap);
            c2226751Byo.setLifeCycle(r3);
            c2226471ByM.LJIIIIZZ = c2226751Byo;
            BdpPool.runOnMain(new ALambdaS164S0400000_47(c2226751Byo, c2226471ByM, orCreateContext, (C2226461ByL) r3, 9));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.v.MiniGameBulletCard", "lo", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.LIZ, e);
            if (iBulletLifecycleListener != null) {
                iBulletLifecycleListener.onLoadFailed(e);
            }
        }
    }

    public final void LIZLLL(C2226471ByM c2226471ByM, C2226751Byo c2226751Byo, BulletLocation bulletLocation) {
        BdpPool.postMain(new ALambdaS131S0400000_11(bulletLocation, c2226751Byo, this, c2226471ByM, 1));
    }

    public final BulletLocation LIZIZ(Context context, BdpAppContext bdpAppContext, C2226381ByD c2226381ByD) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        double dIntValue;
        double dIntValue2;
        VerticalPosition verticalPosition;
        int screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(context);
        int iLJFF = C496360JRv.LJFF(context);
        if (((FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
            if (bdpAppContext.getAppInfo().isLandScape()) {
                iLJFF = ScreenUtils.INSTANCE.getScreenWidth(context.getApplicationContext());
            } else {
                iLJFF = ScreenUtils.INSTANCE.getScreenHeight(context.getApplicationContext());
            }
            if (bdpAppContext.getAppInfo().isLandScape()) {
                screenAvailableWidth = ScreenUtils.INSTANCE.getScreenHeight(context.getApplicationContext());
            } else {
                screenAvailableWidth = ScreenUtils.INSTANCE.getScreenWidth(context.getApplicationContext());
            }
        }
        int iConvertPxToRx = NativeDimenUtil.convertPxToRx(screenAvailableWidth);
        int iConvertPxToRx2 = NativeDimenUtil.convertPxToRx(iLJFF);
        if (c2226381ByD.LJII != null) {
            numValueOf = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx * 0.01d));
        } else {
            numValueOf = c2226381ByD.LIZ;
        }
        if (c2226381ByD.LJIIIZ != null) {
            numValueOf2 = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx * 0.01d));
        } else {
            numValueOf2 = c2226381ByD.LIZJ;
        }
        if (c2226381ByD.LJIIJ != null) {
            numValueOf3 = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx * 0.01d));
        } else {
            numValueOf3 = c2226381ByD.LIZLLL;
        }
        if (numValueOf2 != null) {
            if (numValueOf3 != null) {
                numValueOf = Integer.valueOf((iConvertPxToRx - numValueOf2.intValue()) - numValueOf3.intValue());
            } else if (numValueOf == null) {
                numValueOf = Integer.valueOf(iConvertPxToRx - numValueOf2.intValue());
            }
        } else if (numValueOf3 == null) {
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(iConvertPxToRx);
            }
            numValueOf2 = Integer.valueOf((iConvertPxToRx - numValueOf.intValue()) / 2);
        } else {
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(iConvertPxToRx - numValueOf3.intValue());
            }
            numValueOf2 = Integer.valueOf((iConvertPxToRx - numValueOf.intValue()) - numValueOf3.intValue());
        }
        if (c2226381ByD.LJIIIIZZ != null) {
            numValueOf4 = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx2 * 0.01d));
        } else {
            numValueOf4 = c2226381ByD.LIZIZ;
        }
        if (c2226381ByD.LJIIJJI != null) {
            numValueOf5 = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx2 * 0.01d));
        } else {
            numValueOf5 = c2226381ByD.LJ;
        }
        if (c2226381ByD.LJIIL != null) {
            numValueOf6 = Integer.valueOf((int) (r0.intValue() * iConvertPxToRx2 * 0.01d));
        } else {
            numValueOf6 = c2226381ByD.LJFF;
        }
        if (numValueOf5 != null) {
            if (numValueOf6 != null) {
                numValueOf4 = Integer.valueOf((iConvertPxToRx2 - numValueOf5.intValue()) - numValueOf6.intValue());
            } else if (numValueOf4 == null) {
                numValueOf4 = Integer.valueOf(iConvertPxToRx2 - numValueOf5.intValue());
            }
        } else if (numValueOf6 == null) {
            if (numValueOf4 == null) {
                numValueOf4 = Integer.valueOf(iConvertPxToRx2);
                numValueOf5 = 0;
                numValueOf6 = 0;
            } else {
                numValueOf5 = Integer.valueOf((iConvertPxToRx2 - numValueOf4.intValue()) / 2);
            }
        } else if (numValueOf4 == null) {
            numValueOf4 = Integer.valueOf(iConvertPxToRx2 - numValueOf6.intValue());
        }
        double dIntValue3 = 0.0d;
        if (numValueOf2 != null) {
            dIntValue = numValueOf2.intValue();
        } else {
            dIntValue = 0.0d;
        }
        Integer numValueOf7 = Integer.valueOf(NativeDimenUtil.convertRxToPx(dIntValue));
        if (numValueOf5 != null) {
            numValueOf5 = Integer.valueOf(NativeDimenUtil.convertRxToPx(numValueOf5.intValue()));
        }
        if (numValueOf6 != null) {
            numValueOf6 = Integer.valueOf(NativeDimenUtil.convertRxToPx(numValueOf6.intValue()));
        }
        if (numValueOf != null) {
            dIntValue2 = numValueOf.intValue();
        } else {
            dIntValue2 = 0.0d;
        }
        Integer numValueOf8 = Integer.valueOf(NativeDimenUtil.convertRxToPx(dIntValue2));
        if (numValueOf4 != null) {
            dIntValue3 = numValueOf4.intValue();
        }
        Integer numValueOf9 = Integer.valueOf(NativeDimenUtil.convertRxToPx(dIntValue3));
        if (numValueOf5 != null) {
            if (numValueOf6 != null) {
                verticalPosition = VerticalPosition.TOP_BOTTOM;
            } else {
                verticalPosition = VerticalPosition.TOP;
            }
        } else {
            verticalPosition = VerticalPosition.BOTTOM;
        }
        BulletLocation bulletLocation = new BulletLocation(numValueOf7.intValue(), numValueOf5, numValueOf8.intValue(), numValueOf9.intValue(), numValueOf6, verticalPosition);
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bulletSchema=");
        sb.append(c2226381ByD);
        sb.append("\nlocation=");
        sb.append(bulletLocation);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        return bulletLocation;
    }
}
