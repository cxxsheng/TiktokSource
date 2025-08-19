package com.tt.miniapp.lineup;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LineUpService extends ContextService<BdpAppContext> {
    public final Lazy allowOldLineUp$delegate;
    public volatile boolean hasLineUp;
    public boolean isLaunchLiningUp;
    public volatile LineUpConfigModel mConfigModel;
    public final Lazy mPageLineUpMap$delegate;

    private final ConcurrentHashMap<String, LineUpWaiter> getMPageLineUpMap() {
        return (ConcurrentHashMap) this.mPageLineUpMap$delegate.getValue();
    }

    public final boolean getAllowOldLineUp() {
        return ((Boolean) this.allowOldLineUp$delegate.getValue()).booleanValue();
    }

    public final boolean isLaunchLiningUp() {
        if (!getAllowOldLineUp()) {
            return false;
        }
        return this.isLaunchLiningUp;
    }

    private final LineUpConfigModel getConfigModel() {
        LineUpConfigModel lineUpConfigModel = this.mConfigModel;
        if (lineUpConfigModel == null) {
            synchronized (this) {
                LineUpConfigModel lineUpConfigModel2 = this.mConfigModel;
                if (lineUpConfigModel2 != null) {
                    return lineUpConfigModel2;
                }
                String appId = getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "unknown";
                }
                lineUpConfigModel = new LineUpConfigModel(appId, LineUpRepository.fetch(appId));
                this.mConfigModel = lineUpConfigModel;
            }
        }
        return lineUpConfigModel;
    }

    public final void reportLineUpStart() {
        if (getConfigModel().shouldReport() && getAllowOldLineUp()) {
            BdpLogger.i("LineUpConfigService", "report");
            String roomId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getRealtimeRoomId();
            BdpAppContext appContext = getAppContext();
            Intrinsics.checkNotNullExpressionValue(roomId, "roomId");
            LineUpRepository.report(appContext, roomId, "open");
        }
    }

    public final void updateConfigModel() {
        if (!getAllowOldLineUp()) {
            return;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "unknown";
        }
        this.mConfigModel = new LineUpConfigModel(appId, LineUpRepository.fetch(appId));
    }

    public final boolean isAppNeedLineUp() {
        if (!getAllowOldLineUp()) {
            return false;
        }
        if (this.hasLineUp) {
            BdpLogger.i("LineUpConfigService", "Already lined up, skip");
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        boolean zIsAppNeedLineUp = getConfigModel().isAppNeedLineUp();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("App need line up? ");
        sb.append(zIsAppNeedLineUp);
        sb.append(", appId: ");
        sb.append(appId);
        BdpLogger.i("LineUpConfigService", StringBuilderCache.release(sb));
        return zIsAppNeedLineUp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineUpService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.allowOldLineUp$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(554));
        this.mPageLineUpMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(555));
    }

    private final LineUpWaiter getPageWaiter(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            LineUpWaiter lineUpWaiterComputeIfAbsent = getMPageLineUpMap().computeIfAbsent(str, new Function() { // from class: com.tt.miniapp.lineup.LineUpService.getPageWaiter.1
                @Override // java.util.function.Function
                public final LineUpWaiter apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new LineUpWaiter();
                }
            });
            Intrinsics.checkNotNullExpressionValue(lineUpWaiterComputeIfAbsent, "{\n            mPageLineU…ineUpWaiter() }\n        }");
            return lineUpWaiterComputeIfAbsent;
        }
        LineUpWaiter lineUpWaiter = getMPageLineUpMap().get(str);
        if (lineUpWaiter != null) {
            return lineUpWaiter;
        }
        LineUpWaiter lineUpWaiter2 = new LineUpWaiter();
        LineUpWaiter lineUpWaiterPutIfAbsent = getMPageLineUpMap().putIfAbsent(str, lineUpWaiter2);
        if (lineUpWaiterPutIfAbsent == null) {
            return lineUpWaiter2;
        }
        return lineUpWaiterPutIfAbsent;
    }

    public final boolean isPageLineUpSuc(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getAllowOldLineUp()) {
            return true;
        }
        LineUpWaiter lineUpWaiter = getMPageLineUpMap().get(AppConfigParser.getPagePath(pageUrl));
        if (lineUpWaiter == null) {
            return false;
        }
        return Intrinsics.areEqual(lineUpWaiter.inWait, Boolean.FALSE);
    }

    public final String makeWebViewParam(boolean z) {
        String icon = getAppContext().getAppInfo().getIcon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("config", getConfigModel().getConfigDetailJson());
        jSONObject.put("appIcon", icon);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("tabbarVisible", z ? 1 : 0));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().run {\n     …e 0)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void notifyCancelOfLine(String pageUrl) {
        PuppetValue<Boolean> puppetValue;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getAllowOldLineUp()) {
            return;
        }
        BdpLogger.i("LineUpConfigService", "notifyCancelOfLine path:", pageUrl);
        LineUpWaiter lineUpWaiter = getMPageLineUpMap().get(AppConfigParser.getPagePath(pageUrl));
        if (lineUpWaiter == null) {
            return;
        }
        synchronized (lineUpWaiter) {
            puppetValue = null;
            if (Intrinsics.areEqual(lineUpWaiter.inWait, Boolean.TRUE)) {
                lineUpWaiter.inWait = null;
                PuppetValue<Boolean> puppetValue2 = lineUpWaiter.suspend;
                lineUpWaiter.suspend = null;
                puppetValue = puppetValue2;
            }
        }
        if (puppetValue != null) {
            puppetValue.resume(Boolean.FALSE);
        }
    }

    public final void notifyEndOfLine(String pageUrl) {
        PuppetValue<Boolean> puppetValue;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getAllowOldLineUp()) {
            return;
        }
        BdpLogger.i("LineUpConfigService", "notifyEndOfLine path:", pageUrl);
        String pagePath = AppConfigParser.getPagePath(pageUrl);
        this.hasLineUp = true;
        LineUpWaiter lineUpWaiter = getMPageLineUpMap().get(pagePath);
        if (lineUpWaiter == null) {
            return;
        }
        synchronized (lineUpWaiter) {
            lineUpWaiter.inWait = Boolean.FALSE;
            puppetValue = lineUpWaiter.suspend;
            lineUpWaiter.suspend = null;
        }
        if (puppetValue != null) {
            puppetValue.resume(Boolean.TRUE);
        }
    }

    public final boolean isPageNeedLineUp(String pageUrl, boolean z) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getAllowOldLineUp()) {
            return false;
        }
        if (this.hasLineUp) {
            BdpLogger.i("LineUpConfigService", "Already line up, skip");
            return false;
        }
        String appId = getAppContext().getAppInfo().getAppId();
        boolean zIsPageNeedLineUp = getConfigModel().isPageNeedLineUp(pageUrl, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page need line up? ");
        sb.append(zIsPageNeedLineUp);
        sb.append(", appId: ");
        sb.append(appId);
        sb.append("; pageUrl: ");
        sb.append(pageUrl);
        BdpLogger.i("LineUpConfigService", StringBuilderCache.release(sb));
        return zIsPageNeedLineUp;
    }

    public final Chain<Boolean> waitIfPageNeedLineUp(String pageUrl, boolean z) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        if (!getAllowOldLineUp()) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        if (!isPageNeedLineUp(pageUrl, z)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        LineUpWaiter pageWaiter = getPageWaiter(AppConfigParser.getPagePath(pageUrl));
        if (Intrinsics.areEqual(pageWaiter.inWait, Boolean.FALSE)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(pageWaiter.lock);
        Chain map = chainCreate.map(new ALambdaS230S1100000_11(pageWaiter, pageUrl, 106));
        map.unlock(pageWaiter.lock);
        return map;
    }

    public final String makeJsRuntimeParam(String url, int i, String openType) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(openType, "openType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, PageUtil.getCleanPath(url));
        jSONObject.put("query", PageUtil.getQuery(url));
        jSONObject.put("webviewId", i);
        jSONObject.put("pageId", i);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("openType", openType));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().run {\n     …ype)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
