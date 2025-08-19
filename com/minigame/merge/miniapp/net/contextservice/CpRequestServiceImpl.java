package com.minigame.merge.miniapp.net.contextservice;

import X.C1C4L;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore;
import com.minigame.merge.miniapp.net.impl.CpRequestDebugger;
import com.minigame.merge.miniapp.net.impl.CpRequestHelper;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CpRequestServiceImpl extends CpRequestService {
    public final String a;
    public final long b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public final ConcurrentHashMap<Integer, HttpRequestTask> mRequestTaskCache;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        MiniAppCookieJar miniAppCookieJarLIZIZ = C1C4L.LIZIZ(getAppContext());
        if (miniAppCookieJarLIZIZ != null) {
            ((MiniAppCookieStore) miniAppCookieJarLIZIZ.LIZ.getValue()).LIZ.close();
        }
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public Chain<HttpRequestResult> asyncRequest(HttpRequestTask requestTask) {
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        return Chain.Companion.create().map(new ALambdaS622S0200000_47(this, requestTask, 9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpRequestServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.a = "CpRequestService";
        this.b = 209715200L;
        this.mRequestTaskCache = new ConcurrentHashMap<>();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 221));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 220));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(bdpAppContext, 434));
    }

    public final boolean LIZIZ(HttpRequestTask httpRequestTask) {
        AppConfig appConfigCache;
        if (!httpRequestTask.getExtraParam().isDeveloperRequest || (appConfigCache = ((PkgSources) getAppContext().getService(PkgSources.class)).getAppConfigCache()) == null || !appConfigCache.getCookieConfigEnableStore()) {
            return false;
        }
        return true;
    }

    public final void cancel(int i) {
        BdpLogger.i(this.a, "cancel", Integer.valueOf(i));
        HttpRequestTask httpRequestTask = this.mRequestTaskCache.get(Integer.valueOf(i));
        if (httpRequestTask != null) {
            httpRequestTask.cancel();
        }
    }

    public final BdpRequestType buildRequestType(HttpRequestTask httpRequestTask) {
        String appId;
        if (getAppContext().getAppInfo().isInteractGame()) {
            CpRequestDebugger cpRequestDebugger = CpRequestDebugger.LIZ;
            if (DebugUtil.debug()) {
                int i = CpRequestDebugger.LIZIZ().getInt("net_lib", -1);
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            return BdpRequestType.OK;
                        }
                    } else {
                        return BdpRequestType.PURETTNET;
                    }
                } else {
                    return BdpRequestType.HOST;
                }
            }
            if (httpRequestTask.getExtraParam().useTTNetWithHostParams) {
                return BdpRequestType.HOST;
            }
            BdpRequestType tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
            Intrinsics.checkNotNullExpressionValue(tTRequestType, "getInst().getService(com…ntext.appInfo.getAppId())");
            if (tTRequestType == BdpRequestType.OK && (appId = getAppContext().getAppInfo().getAppId()) != null && ((JSONObject) this.e.getValue()).optBoolean(appId, true)) {
                BdpLogger.i(this.a, "buildRequestType", MiniAppSettingsHelper.getRequestType());
                return BdpRequestType.Companion.from(MiniAppSettingsHelper.getRequestType());
            }
            return tTRequestType;
        }
        CpRequestDebugger cpRequestDebugger2 = CpRequestDebugger.LIZ;
        if (CpRequestDebugger.LJI()) {
            return BdpRequestType.HOST;
        }
        if (httpRequestTask.getExtraParam().useTTNetWithHostParams) {
            return BdpRequestType.HOST;
        }
        if (CpRequestHelper.LJI()) {
            if (httpRequestTask.getExtraParam().useDouyinCloud) {
                return BdpRequestType.HOST;
            }
            try {
                String host = Uri.parse(httpRequestTask.url).getHost();
                if (!CpRequestHelper.LJI() || ((!Intrinsics.areEqual("ttbf80c93d20bb4ac2", getAppContext().getAppInfo().getAppId()) || host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "amemv.com", false, 2, (Object) null)) && (!Intrinsics.areEqual("tt6c0d1ab0f335887b", getAppContext().getAppInfo().getAppId()) || host == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "snssdk.com", false, 2, (Object) null)))) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                return BdpRequestType.HOST;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.ne.con8.cpr1", "burety", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        BdpRequestType tTRequestType2 = ((com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService) BdpManager.getInst().getService(com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService.class)).getTTRequestType(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getAppId());
        Intrinsics.checkNotNullExpressionValue(tTRequestType2, "getInst().getService(App…ntext.appInfo.getAppId())");
        return tTRequestType2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0196  */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult execute(com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask r23) {
        /*
            Method dump skipped, instructions count: 1889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl.execute(com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask):com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult");
    }

    public final void logInfo(String appContextId, String msg) {
        Intrinsics.checkNotNullParameter(appContextId, "appContextId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpLogger.i(this.a, appContextId, msg);
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public void operateRequest(int i, String operateType) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        if (Intrinsics.areEqual(operateType, "abort")) {
            cancel(i);
        }
    }

    @Override // com.bytedance.bdp.appbase.request.contextservice.CpRequestService
    public void asyncRequest(HttpRequestTask requestTask, HttpRequestCallback httpRequestCallback) {
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        String shortId = getAppContext().getLog().getShortId();
        Intrinsics.checkNotNullExpressionValue(shortId, "appContext.log.shortId");
        this.mRequestTaskCache.put(Integer.valueOf(requestTask.taskId), requestTask);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS104S1300000_47(requestTask, httpRequestCallback, this, shortId, 5));
    }

    public final boolean LIZ(BdpRequestType bdpRequestType, HttpRequestTask httpRequestTask, String str) {
        if (httpRequestTask.getExtraParam().skipAddHostDomainCookie) {
            return false;
        }
        CpRequestDebugger cpRequestDebugger = CpRequestDebugger.LIZ;
        if (CpRequestDebugger.LJ()) {
            return true;
        }
        if (bdpRequestType != BdpRequestType.HOST || !NetBus.isWhiteUrl(str)) {
            return false;
        }
        return true;
    }

    public final void logError(String appContextId, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(appContextId, "appContextId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            BdpLogger.e(this.a, appContextId, msg);
        } else {
            BdpLogger.e(this.a, appContextId, msg, th);
        }
    }
}
