package com.ss.android.ugc.aweme.playable;

import X.C1033090csi;
import X.C1531620pqn;
import X.C1544560qBf;
import X.C1552360qOF;
import X.C1552370qOG;
import X.C1552680qOl;
import X.C1552690qOm;
import X.C1552700qOn;
import X.C1561560qd5;
import X.C19HK;
import X.C814080Vpr;
import X.C814090Vps;
import X.InterfaceC1545710qDW;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.openadsdk.playable.ActionProxy;
import com.bytedance.sdk.openadsdk.playable.JsEventProxy;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BasePlayableRifle implements C19HK {
    public static final /* synthetic */ int LJIIJJI = 0;
    public IKitViewService LIZIZ;
    public IBulletContainer LIZJ;
    public final PlayablePlugin LIZLLL;
    public boolean LJ;
    public final WeakReference<Context> LJFF;
    public final Lazy LJI;
    public IRifleContainerHandler LJII;
    public final C1552360qOF LJIIIIZZ;
    public final C1552370qOG LJIIIZ;
    public final C1552680qOl LJIIJ;

    public void LJIIIZ(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public void LJIIJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // X.C19HK
    public final boolean LIZJ() {
        C1544560qBf c1544560qBf;
        IBulletContainer iBulletContainer = this.LIZJ;
        if (iBulletContainer == null || (c1544560qBf = (C1544560qBf) iBulletContainer.extraSchemaModelOfType(C1544560qBf.class)) == null || !c1544560qBf.LJII) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() throws JSONException {
        this.LJ = this.LIZLLL.getIsMute();
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.setViewable(false);
        playablePlugin.setIsMute(true);
    }

    @Override // X.C19HK
    public final void LIZLLL(boolean z) {
        this.LJ = z;
        setMute(z);
    }

    @Override // X.C19HK
    public final void setMute(boolean z) {
        this.LIZLLL.setIsMute(z);
    }

    @Override // X.C19HK
    public final void LJ(int i) {
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.setWebViewMarginTop(i);
        playablePlugin.setWebViewMarginLeft(0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qOm] */
    public final C1552690qOm LJII(Bundle bundle) {
        String string;
        final C1531620pqn c1531620pqnLJFF = null;
        if (bundle != null) {
            string = bundle.getString("preload_channel_name");
        } else {
            string = null;
        }
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
        if (interfaceC1545710qDWLIZIZ != null) {
            c1531620pqnLJFF = interfaceC1545710qDWLIZIZ.LJFF(string);
        }
        return new IRifleUrlInterceptor() { // from class: X.0qOm
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor
            public final WebResourceResponse intercept(String url) {
                WebResourceResponse webResourceResponseIntercept;
                Intrinsics.checkNotNullParameter(url, "url");
                IRifleUrlInterceptor iRifleUrlInterceptor = c1531620pqnLJFF;
                if (iRifleUrlInterceptor != null) {
                    webResourceResponseIntercept = iRifleUrlInterceptor.intercept(url);
                } else {
                    webResourceResponseIntercept = null;
                }
                this.LIZLLL.reportResRequest(url);
                if (webResourceResponseIntercept != null) {
                    this.LIZLLL.reportResRequestHitLocal(url);
                }
                return webResourceResponseIntercept;
            }
        };
    }

    @Subscribe
    public final void onEvent(C814090Vps c814090Vps) throws JSONException {
        if (c814090Vps == null) {
            return;
        }
        JSONObject jSONObjectLIZ = C814080Vpr.LIZ(c814090Vps.LIZIZ, c814090Vps.LIZJ, c814090Vps.LIZ);
        IRifleContainerHandler iRifleContainerHandler = this.LJII;
        if (iRifleContainerHandler != null) {
            iRifleContainerHandler.onEvent("notifyNativeItemChange", jSONObjectLIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0qOF] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0qOG] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0qOl] */
    public BasePlayableRifle(C1552700qOn config) throws JSONException {
        String string;
        Resources resources;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(config, "config");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(348));
        this.LJI = lazy;
        PlayablePlugin playablePluginCreateWithRifle = PlayablePlugin.createWithRifle(config.LIZ, new JsEventProxy() { // from class: X.0qOj
            @Override // com.bytedance.sdk.openadsdk.playable.JsEventProxy
            public final void send(String str, JSONObject jSONObject) {
                if (TextUtils.isEmpty(str)) {
                    Logger.throwException(new IllegalArgumentException("playable sdk send empty event name"));
                    str = "stub_event";
                } else if (str == null) {
                    return;
                }
                IKitViewService iKitViewService = this.LIZ.LIZIZ;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent(str, jSONObject);
                }
            }
        }, (ActionProxy) lazy.getValue());
        playablePluginCreateWithRifle.setPlayableClick(true);
        playablePluginCreateWithRifle.setDeviceId(DeviceRegisterManager.getDeviceId());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        playablePluginCreateWithRifle.setAppName(appContextManager.getAppName());
        playablePluginCreateWithRifle.setInnerAppName(appContextManager.getStringAppName());
        playablePluginCreateWithRifle.setAppVersion(String.valueOf(appContextManager.getVersionCode()));
        playablePluginCreateWithRifle.setScreenWidth(ScreenUtils.getScreenWidth(playablePluginCreateWithRifle.getContext()));
        playablePluginCreateWithRifle.setScreenHeight(ScreenUtils.getScreenHeight(playablePluginCreateWithRifle.getContext()));
        Context context = playablePluginCreateWithRifle.getContext();
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            playablePluginCreateWithRifle.setDensity(displayMetrics.density);
        }
        this.LIZLLL = playablePluginCreateWithRifle;
        JSONObject jSONObject = new JSONObject();
        Long l = config.LIZJ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        jSONObject.put("cid", string);
        jSONObject.put("log_extra", config.LIZLLL);
        playablePluginCreateWithRifle.setAdInfo(jSONObject);
        C1561560qd5 c1561560qd5 = (C1561560qd5) lazy.getValue();
        Long l2 = config.LIZJ;
        c1561560qd5.LIZ = l2 != null ? l2.toString() : null;
        ((C1561560qd5) lazy.getValue()).LIZIZ = config.LIZLLL;
        playablePluginCreateWithRifle.setPlayableStyle(config.LJ);
        Context context2 = config.LIZ;
        if (context2 != null) {
            this.LJFF = new WeakReference<>(context2);
        }
        this.LJIIIIZZ = new BulletWebViewClient() { // from class: X.0qOF
            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                boolean zIsForMainFrame;
                String string2;
                int statusCode;
                if (iWebResourceRequest != null) {
                    zIsForMainFrame = iWebResourceRequest.isForMainFrame();
                } else {
                    zIsForMainFrame = false;
                }
                PlayablePlugin playablePlugin = this.b.LIZLLL;
                IWebKitViewService iWebKitViewService = this.a;
                Intrinsics.checkNotNull(iWebKitViewService);
                Uri currentUri = iWebKitViewService.getCurrentUri();
                if (currentUri == null || (string2 = currentUri.toString()) == null) {
                    string2 = "";
                }
                if (webResourceResponse != null) {
                    statusCode = webResourceResponse.getStatusCode();
                } else {
                    statusCode = -1;
                }
                playablePlugin.onWebReceivedHttpError(zIsForMainFrame, string2, statusCode);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                this.b.LIZLLL.onWebReceivedError(i, str, str2);
            }
        };
        this.LJIIIZ = new BaseUriLoadDelegate() { // from class: X.0qOG
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                View viewRealView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                this.a.LIZIZ = iKitViewService;
                if ((iKitViewService instanceof IWebKitViewService) && iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                    this.a.LIZLLL.setViewForScreenSize(viewRealView);
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJIIIZ(uri, e);
                this.a.LIZLLL.setViewable(false);
                this.a.LIZLLL.onWebReceivedError(-1, "url load error", uri.toString());
                EventBusWrapper.post(new C775810UOq(-1));
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                BasePlayableRifle basePlayableRifle = this.a;
                basePlayableRifle.LIZJ = iBulletContainer;
                basePlayableRifle.LIZLLL.setViewable(false);
                EventBusWrapper.post(new C775810UOq(1));
                this.a.LIZLLL.reportUrlLoadStart(uri.toString());
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                BasePlayableRifle basePlayableRifle = this.a;
                if (iKitViewService != null) {
                    iKitViewService.realView();
                }
                basePlayableRifle.LJIIJ(uri);
                EventBusWrapper.post(new C775810UOq(2));
                this.a.LIZLLL.reportUrlLoadFinish(uri.toString());
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                C1533380ptd c1533380ptd;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
                if ((iSchemaModel instanceof BDXContainerModel) && (c1533380ptd = (C1533380ptd) iSchemaModel) != null && c1533380ptd.LIZIZ().getValue() == null) {
                    c1533380ptd.LIZ = new UIColorParam(-1);
                }
            }
        };
        this.LJIIJ = new BaseLynxClientDelegate() { // from class: X.0qOl
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                this.a.LIZLLL.reportRenderFinish();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                this.a.LIZLLL.reportRenderStart();
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[PHI: r3
              0x0040: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:15:0x0034, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onReceivedError(com.bytedance.ies.bullet.service.base.IKitViewService r6, com.bytedance.ies.bullet.service.base.lynx.LynxError r7) {
                /*
                    r5 = this;
                    if (r7 == 0) goto L6b
                    r1 = 100
                    int r0 = r7.getCode()
                    if (r1 != r0) goto L6b
                    r0 = 1
                Lb:
                    r4 = 0
                    r3 = -1
                    if (r0 != 0) goto L21
                    if (r7 == 0) goto L56
                    r1 = 102(0x66, float:1.43E-43)
                    int r0 = r7.getCode()
                    if (r1 == r0) goto L21
                    r1 = 103(0x67, float:1.44E-43)
                    int r0 = r7.getCode()
                    if (r1 != r0) goto L56
                L21:
                    com.ss.android.ugc.aweme.playable.BasePlayableRifle r0 = r5.a
                    com.bytedance.sdk.openadsdk.playable.PlayablePlugin r2 = r0.LIZLLL
                    int r1 = r7.getCode()
                    java.lang.String r0 = r7.getMsg()
                    r2.reportRenderFatal(r1, r0)
                L30:
                    com.ss.android.ugc.aweme.playable.BasePlayableRifle r0 = r5.a
                    com.bytedance.sdk.openadsdk.playable.PlayablePlugin r2 = r0.LIZLLL
                    if (r7 == 0) goto L40
                    int r3 = r7.getCode()
                    java.lang.String r1 = r7.getMsg()
                    if (r1 != 0) goto L42
                L40:
                    java.lang.String r1 = ""
                L42:
                    com.ss.android.ugc.aweme.playable.BasePlayableRifle r0 = r5.a
                    com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r0.LIZJ
                    if (r0 == 0) goto L52
                    android.net.Uri r0 = r0.getCurrentUri()
                    if (r0 == 0) goto L52
                    java.lang.String r4 = r0.toString()
                L52:
                    r2.onWebReceivedError(r3, r1, r4)
                    return
                L56:
                    com.ss.android.ugc.aweme.playable.BasePlayableRifle r0 = r5.a
                    com.bytedance.sdk.openadsdk.playable.PlayablePlugin r2 = r0.LIZLLL
                    if (r7 == 0) goto L68
                    int r1 = r7.getCode()
                    java.lang.String r0 = r7.getMsg()
                L64:
                    r2.reportRenderError(r1, r0)
                    goto L30
                L68:
                    r1 = -1
                    r0 = r4
                    goto L64
                L6b:
                    r0 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1552680qOl.onReceivedError(com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.base.lynx.LynxError):void");
            }
        };
    }

    @Override // X.C19HK
    public final void LIZ(int i, int i2) {
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.setWebViewWidth(i);
        playablePlugin.setWebViewHeight(i2);
    }

    @Override // X.C19HK
    public final void LJFF(int i, int i2, boolean z) {
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.setVisibleWidth(i);
        playablePlugin.setVisibleHeight(i2);
        if (z) {
            playablePlugin.sendViewPortChange();
        }
    }
}
