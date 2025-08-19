package com.bytedance.ies.bullet.service.preload;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebPreloadBridge extends BridgeMethod implements StatefulMethod {
    public final ContextProviderFactory a;
    public final long b;
    public final List<MessageQueue.IdleHandler> c;
    public final String d;
    public final Lazy e;
    public final ConcurrentLinkedQueue<String> f;
    public final Lazy g;
    public IBridgeMethod.Access h;
    public final String i;

    public enum Strategy {
        OnlyPreCreate,
        PreConnect,
        LoadUriOnIdle,
        LoadUriRightNow
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.h;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.i;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        if (!((ArrayList) this.c).isEmpty()) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (it.hasNext()) {
                MessageQueue.IdleHandler idleHandler = (MessageQueue.IdleHandler) it.next();
                BulletLogger.INSTANCE.printLog("===remove pendingPrerenderTask====", LogLevel.I, "XPreload");
                Looper.myQueue().removeIdleHandler(idleHandler);
            }
            ((ArrayList) this.c).clear();
        }
        if ((!this.f.isEmpty()) && ((Boolean) this.g.getValue()).booleanValue()) {
            BulletLogger.INSTANCE.printLog("===remove cacheKeys and cache====", LogLevel.I, "XPreload");
            IPreRenderService iPreRenderService = (IPreRenderService) this.e.getValue();
            if (iPreRenderService != null) {
                iPreRenderService.clearCaches(CollectionsKt___CollectionsKt.toHashSet(this.f));
            }
            this.f.clear();
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.h = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebPreloadBridge(ContextProviderFactory providerFactory) {
        BulletContext bulletContext;
        String bid;
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = 10L;
        this.c = new ArrayList();
        IBulletContainer iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
        this.d = (iBulletContainer == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (bid = bulletContext.getBid()) == null) ? "default_bid" : bid;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 203));
        this.f = new ConcurrentLinkedQueue<>();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(22));
        this.h = IBridgeMethod.Access.PRIVATE;
        this.i = "bullet.preload";
    }

    public final void LIZIZ(Context context, IBridgeMethod.ICallback iCallback) {
        IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(this.d, IWebPreCreateService.class);
        if (iWebPreCreateService == null) {
            BulletLogger.INSTANCE.printLog("Preload fail, PreCreate service = null", LogLevel.I, "XPreload");
            iCallback.onError(-1, "Preload Fail, PreCreate service = null");
        } else {
            BulletLogger.INSTANCE.printLog("Start PreCreate", LogLevel.I, "XPreload");
            iWebPreCreateService.submitPreCreateWebView(context);
            iCallback.onComplete(LIZLLL(1, "Preload Success", true));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r16, final com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback r17) throws java.lang.NumberFormatException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.preload.WebPreloadBridge.handle(org.json.JSONObject, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod$ICallback):void");
    }

    public final JSONObject LIZLLL(int i, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("message", str);
        jSONObject2.put("result", z);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public final void LIZJ(Context context, Uri uri, long j, final IBridgeMethod.ICallback iCallback) {
        String queryParameterSafely;
        if (((Boolean) this.g.getValue()).booleanValue() && (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "view_cache_key")) != null) {
            this.f.add(queryParameterSafely);
        }
        IPreRenderService iPreRenderService = (IPreRenderService) this.e.getValue();
        if (iPreRenderService != null) {
            iPreRenderService.preRender(uri, context, j * 1000, new IPreRenderCallback() { // from class: X.0psn
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) throws JSONException {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    BulletLogger.INSTANCE.printLog("PreRender Success", LogLevel.I, "XPreload");
                    JSONObject jSONObjectLIZLLL = this.LIZ.LIZLLL(1, "Preload Success", true);
                    IBridgeMethod.ICallback iCallback2 = iCallback;
                    if (iCallback2 != null) {
                        iCallback2.onComplete(jSONObjectLIZLLL);
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str) {
                    String str2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i = C1532880psp.LIZ[result.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str2 = "NULL";
                                } else {
                                    str2 = "FAIL_EXCEPTION";
                                }
                            } else {
                                str2 = "FAIL_INVALID";
                            }
                        } else {
                            str2 = "FAIL_LOAD_ERROR";
                        }
                    } else {
                        str2 = "FAIL_EXISTS";
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreRender Failed ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
                    IBridgeMethod.ICallback iCallback2 = iCallback;
                    if (iCallback2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PoolResult:");
                        sb2.append(str2);
                        sb2.append(',');
                        if (str == null) {
                            str = "Preload Fail";
                        }
                        sb2.append(str);
                        iCallback2.onError(-1, StringBuilderCache.release(sb2));
                    }
                }
            });
        }
        if (this.e.getValue() == null && iCallback != null) {
            iCallback.onError(-1, "poolservice = null");
        }
    }
}
