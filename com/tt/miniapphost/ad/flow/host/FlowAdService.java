package com.tt.miniapphost.ad.flow.host;

import X.C0LU0;
import X.C21463518sQ;
import X.C21465418sj;
import X.InterfaceC21466318ss;
import X.InterfaceC21560819Jj;
import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdResult;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdPreloadResult;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult;
import com.tt.miniapphost.ad.flow.util.FlowAdSettingsHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS1S2310000_44;
import kotlin.jvm.internal.ALambdaS45S1400000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FlowAdService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final Map<String, C0LU0> cacheMap;
    public final BdpAppContext context;
    public final Map<String, C0LU0> forceCacheMap;

    public static final class Companion {
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdType.values().length];
            try {
                iArr[AdType.APP_FLOW_AD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.flo.hos.FlowAdService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AdType.APP_FLOW_AD_FORCE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.flo.hos.FlowAdService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getAdForm() {
        return "applet";
    }

    public final Map<String, C0LU0> getCacheMap() {
        return this.cacheMap;
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final Map<String, C0LU0> getForceCacheMap() {
        return this.forceCacheMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowAdService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.cacheMap = new LinkedHashMap();
        this.forceCacheMap = new LinkedHashMap();
    }

    public final Integer getRitIdentity(boolean z) {
        int i;
        int i2;
        String appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        if (Intrinsics.areEqual(appId, "1128")) {
            if (z) {
                i2 = 40134;
            } else {
                i2 = 40133;
            }
            return Integer.valueOf(i2);
        }
        if (Intrinsics.areEqual(appId, "2329")) {
            if (z) {
                i = 28118;
            } else {
                i = 28117;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    public final Pair<AdType, AdResultModel> checkAdUnitId(String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        AdContextService adContextService = (AdContextService) this.context.getService(AdContextService.class);
        AdType adType = AdType.APP_FLOW_AD;
        AdResultModel adResultModelCheckAdUnitId = adContextService.checkAdUnitId(adUnitId, adType);
        Intrinsics.checkNotNullExpressionValue(adResultModelCheckAdUnitId, "context.getService(AdCon…itId, AdType.APP_FLOW_AD)");
        if (adResultModelCheckAdUnitId.isValid) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adUnitId=");
            sb.append(adUnitId);
            sb.append(" is type=readStream");
            BdpLogger.i("FlowAdService", StringBuilderCache.release(sb));
            return TuplesKt.to(adType, adResultModelCheckAdUnitId);
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1008, 1007}).contains(Integer.valueOf(adResultModelCheckAdUnitId.code))) {
            return TuplesKt.to(null, adResultModelCheckAdUnitId);
        }
        AdContextService adContextService2 = (AdContextService) this.context.getService(AdContextService.class);
        AdType adType2 = AdType.APP_FLOW_AD_FORCE;
        AdResultModel adResultModelCheckAdUnitId2 = adContextService2.checkAdUnitId(adUnitId, adType2);
        Intrinsics.checkNotNullExpressionValue(adResultModelCheckAdUnitId2, "context.getService(AdCon…AdType.APP_FLOW_AD_FORCE)");
        if (adResultModelCheckAdUnitId2.isValid) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("adUnitId=");
            sb2.append(adUnitId);
            sb2.append(" is type=readStreamForce");
            BdpLogger.i("FlowAdService", StringBuilderCache.release(sb2));
            return TuplesKt.to(adType2, adResultModelCheckAdUnitId2);
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1008, 1007}).contains(Integer.valueOf(adResultModelCheckAdUnitId2.code))) {
            return TuplesKt.to(null, adResultModelCheckAdUnitId2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("adUnitId=");
        sb3.append(adUnitId);
        sb3.append(" check err, [readStream]");
        sb3.append(adResultModelCheckAdUnitId.message);
        sb3.append(";[readStreamForce]");
        sb3.append(adResultModelCheckAdUnitId2.message);
        BdpLogger.e("FlowAdService", StringBuilderCache.release(sb3));
        return TuplesKt.to(null, adResultModelCheckAdUnitId);
    }

    private final void requestAd(String str, Map<String, String> map, boolean z, String str2, FlowAdRequestListener flowAdRequestListener) {
        BdpPool.postIOQuickly(new ALambdaS1S2310000_44(this, (FlowAdService) str, (String) z, (boolean) str2, (String) map, (Map<String, String>) flowAdRequestListener, (FlowAdRequestListener) 1));
    }

    public final void preloadAd(final String adUnitId, Map<String, String> mpParams, boolean z, String from, final OnFlowAdPreloadResult listener) {
        int i;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!FlowAdSettingsHelper.INSTANCE.getOpen()) {
            listener.onResult(false, 5, "ad is disabled");
            return;
        }
        Pair<AdType, AdResultModel> pairCheckAdUnitId = checkAdUnitId(adUnitId);
        if (pairCheckAdUnitId.getSecond().isValid) {
            FlowAdRequestListener flowAdRequestListener = new FlowAdRequestListener() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$preloadAd$requestListener$1
                @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                public void onFail(Integer num, String str) {
                    OnFlowAdPreloadResult onFlowAdPreloadResult = listener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload request fail, errorCode=");
                    sb.append(num);
                    sb.append(", errorMsg=");
                    sb.append(str);
                    onFlowAdPreloadResult.onResult(false, 3, StringBuilderCache.release(sb));
                }

                @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                public void onSuccess(C0LU0 model, boolean z2) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    if (z2) {
                        this.this$0.getForceCacheMap().put(adUnitId, model);
                    } else {
                        this.this$0.getCacheMap().put(adUnitId, model);
                    }
                    listener.onResult(true, 0, "success");
                }
            };
            AdType first = pairCheckAdUnitId.getFirst();
            if (first == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[first.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    listener.onResult(false, 7, "adUnitId pass, but has invalid type");
                    return;
                }
                if (!this.forceCacheMap.isEmpty()) {
                    if (z) {
                        if (this.forceCacheMap.containsKey(adUnitId)) {
                            listener.onResult(true, 0, "already cached with same adUnitId");
                            return;
                        }
                        this.forceCacheMap.clear();
                    } else {
                        listener.onResult(false, 1, "already cached");
                        return;
                    }
                }
                requestAd(adUnitId, mpParams, true, from, flowAdRequestListener);
                return;
            }
            if (!this.cacheMap.isEmpty()) {
                if (z) {
                    if (this.cacheMap.containsKey(adUnitId)) {
                        listener.onResult(true, 0, "already cached with same adUnitId");
                        return;
                    }
                    this.cacheMap.clear();
                } else {
                    listener.onResult(false, 1, "already cached");
                    return;
                }
            }
            requestAd(adUnitId, mpParams, false, from, flowAdRequestListener);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adUnitId is invalid, ");
        sb.append(pairCheckAdUnitId.getSecond().message);
        listener.onResult(false, 2, StringBuilderCache.release(sb));
    }

    public final void getAd(final Activity activity, final String adUnitId, Map<String, String> mpParams, String from, final OnFlowAdResult listener) {
        int i;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!FlowAdSettingsHelper.INSTANCE.getOpen()) {
            listener.onFail(AbsFlowAdResult.Source.REQUEST, 5, "ad is disabled");
            return;
        }
        if (activity == null) {
            listener.onFail(AbsFlowAdResult.Source.REQUEST, 6, "activity is null");
            return;
        }
        final C21465418sj c21465418sj = new C21465418sj(listener);
        Pair<AdType, AdResultModel> pairCheckAdUnitId = checkAdUnitId(adUnitId);
        if (pairCheckAdUnitId.getSecond().isValid) {
            AdType first = pairCheckAdUnitId.getFirst();
            if (first == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[first.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    listener.onFail(AbsFlowAdResult.Source.REQUEST, 7, "adUnitId pass, but has invalid type");
                    return;
                }
                if (this.forceCacheMap.containsKey(adUnitId)) {
                    C0LU0 c0lu0Remove = this.forceCacheMap.remove(adUnitId);
                    if (c0lu0Remove != null) {
                        C21463518sQ.LIZ(activity, c0lu0Remove, c21465418sj, new InterfaceC21466318ss() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$getAd$3$1
                            @Override // X.InterfaceC21466318ss
                            public void onSuccess(InterfaceC21560819Jj adView) {
                                Intrinsics.checkNotNullParameter(adView, "adView");
                                listener.onSuccess(new FlowAdResult(adUnitId, AdType.APP_FLOW_AD_FORCE, AbsFlowAdResult.Source.PRELOAD, adView));
                            }

                            @Override // X.InterfaceC21466318ss
                            public void onError(Integer num, String str) {
                                listener.onFail(AbsFlowAdResult.Source.PRELOAD, num, str);
                            }
                        });
                        return;
                    } else {
                        listener.onFail(AbsFlowAdResult.Source.PRELOAD, 99, "hit cache, while value is null");
                        return;
                    }
                }
                requestAd(adUnitId, mpParams, true, from, new FlowAdRequestListener() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService.getAd.4
                    @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                    public void onFail(Integer num, String str) {
                        listener.onFail(AbsFlowAdResult.Source.REQUEST, num, str);
                    }

                    @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                    public void onSuccess(C0LU0 model, boolean z) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        BdpPool.postMain(new ALambdaS45S1400000_44(activity, model, c21465418sj, listener, adUnitId, 3));
                    }
                });
                return;
            }
            if (this.cacheMap.containsKey(adUnitId)) {
                C0LU0 c0lu0Remove2 = this.cacheMap.remove(adUnitId);
                if (c0lu0Remove2 != null) {
                    BdpPool.postMain(new ALambdaS45S1400000_44(activity, c0lu0Remove2, c21465418sj, listener, adUnitId, 1));
                    return;
                } else {
                    listener.onFail(AbsFlowAdResult.Source.PRELOAD, 99, "hit cache, while value is null");
                    return;
                }
            }
            requestAd(adUnitId, mpParams, false, from, new FlowAdRequestListener() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService.getAd.2
                @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                public void onFail(Integer num, String str) {
                    listener.onFail(AbsFlowAdResult.Source.REQUEST, num, str);
                }

                @Override // com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener
                public void onSuccess(C0LU0 model, boolean z) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    BdpPool.postMain(new ALambdaS45S1400000_44(activity, model, c21465418sj, listener, adUnitId, 2));
                }
            });
            return;
        }
        AbsFlowAdResult.Source source = AbsFlowAdResult.Source.REQUEST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adUnitId is invalid, ");
        sb.append(pairCheckAdUnitId.getSecond().message);
        listener.onFail(source, 2, StringBuilderCache.release(sb));
    }
}
