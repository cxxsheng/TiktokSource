package kotlin.jvm.internal;

import X.C0LTT;
import X.C0LU0;
import X.C19BT;
import X.C21465218sh;
import X.C2226501ByP;
import com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.feed.FeedAdNGModelFactory$requestAd$1;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdRequestListener;
import com.tt.miniapphost.ad.flow.host.FlowAdService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS1S2310000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2310000_44 aLambdaS1S2310000_44) throws JSONException {
        String appId;
        BulletContextService bulletContextService;
        ConcurrentHashMap<String, C2226501ByP> allBulletContext;
        String str;
        IAppInfo appInfo;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS1S2310000_44.l2;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS1S2310000_44.l2;
        if (bdpAppContext2 != null && (bulletContextService = (BulletContextService) bdpAppContext2.getService(BulletContextService.class)) != null && (allBulletContext = bulletContextService.getAllBulletContext()) != null) {
            String str2 = aLambdaS1S2310000_44.s0;
            BdpBulletServiceImpl bdpBulletServiceImpl = (BdpBulletServiceImpl) aLambdaS1S2310000_44.l4;
            boolean z = aLambdaS1S2310000_44.z5;
            String str3 = aLambdaS1S2310000_44.s1;
            Lazy lazy = (Lazy) aLambdaS1S2310000_44.l3;
            for (Map.Entry<String, C2226501ByP> entry : allBulletContext.entrySet()) {
                if (appId == null || Intrinsics.areEqual(appId, entry.getValue().LIZIZ)) {
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = entry.getValue().LJIILL;
                    if (copyOnWriteArraySet != null && copyOnWriteArraySet.contains(str2)) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("eventName", str2);
                            jSONObject.put("containerId", entry.getKey());
                            if (z) {
                                str = "jsc";
                            } else {
                                str = "page";
                            }
                            jSONObject.put("destination", str);
                            if (!z) {
                                jSONObject.put("pagePath", str3);
                            }
                            jSONObject.put("data", lazy.getValue());
                            Event event = new Event("ma_transmit_native_to_tma_event", System.currentTimeMillis(), new ReadableMapImpl(jSONObject));
                            event.setTargetContainerID(entry.getKey());
                            EventCenter.enqueueEvent(event);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("event_name=");
                            sb.append(event.getEventName());
                            sb.append(" param=");
                            sb.append(jSONObject);
                            BdpLogger.i("OneBullet_EVENT", StringBuilderCache.release(sb));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ly.bdp26.imp30.BdpBulletServiceImpl$transmitNative2TmaEvent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e(bdpBulletServiceImpl.a, e);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.tt.miniapphost.ad.flow.host.FlowAdService$requestAd$1$1] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2310000_44 aLambdaS1S2310000_44) {
        final AdEventService adEventService = (AdEventService) BdpManager.getInst().getService(AdEventService.class);
        adEventService.flowAdRequest(((FlowAdService) aLambdaS1S2310000_44.l4).getAppContext(), aLambdaS1S2310000_44.s0, aLambdaS1S2310000_44.z5, aLambdaS1S2310000_44.s1);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String appId = ((FlowAdService) aLambdaS1S2310000_44.l4).getAppContext().getAppInfo().getAppId();
        String groupId = ((AdContextService) ((FlowAdService) aLambdaS1S2310000_44.l4).getContext().getService(AdContextService.class)).getGroupId();
        String ttId = ((FlowAdService) aLambdaS1S2310000_44.l4).getAppContext().getAppInfo().getTtId();
        Map<String, Object> mpParamsDataMap = ((AdContextService) ((FlowAdService) aLambdaS1S2310000_44.l4).getContext().getService(AdContextService.class)).getMpParamsDataMap(aLambdaS1S2310000_44.s0);
        Map<? extends String, ? extends Object> map = (Map) aLambdaS1S2310000_44.l3;
        mpParamsDataMap.put(Constants.APP_ID, appId);
        mpParamsDataMap.putAll(map);
        Integer ritIdentity = ((FlowAdService) aLambdaS1S2310000_44.l4).getRitIdentity(aLambdaS1S2310000_44.z5);
        if (ritIdentity != null) {
            int iIntValue = ritIdentity.intValue();
            String adForm = ((FlowAdService) aLambdaS1S2310000_44.l4).getAdForm();
            C19BT c19bt = new C19BT();
            c19bt.LIZ.setGroupId(groupId);
            c19bt.LIZ.setCreatorId(ttId);
            c19bt.LIZ.setMpParamsDataMap(mpParamsDataMap);
            c19bt.LIZ.setAdFrom(adForm);
            c19bt.LIZ.setRitIdentity(iIntValue);
            ExcitingAdParamsModel adModel = c19bt.LIZ.build();
            Intrinsics.checkNotNullExpressionValue(adModel, "adModel");
            final FlowAdService flowAdService = (FlowAdService) aLambdaS1S2310000_44.l4;
            final String str = aLambdaS1S2310000_44.s0;
            final String str2 = aLambdaS1S2310000_44.s1;
            final FlowAdRequestListener flowAdRequestListener = (FlowAdRequestListener) aLambdaS1S2310000_44.l2;
            final boolean z = aLambdaS1S2310000_44.z5;
            ?? r6 = new C0LTT() { // from class: com.tt.miniapphost.ad.flow.host.FlowAdService$requestAd$1$1
                @Override // X.C0LTT
                public void onSuccess(List<C0LU0> adList) {
                    Intrinsics.checkNotNullParameter(adList, "adList");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (!adList.isEmpty()) {
                        AdEventService adEventService2 = adEventService;
                        BdpAppContext appContext = flowAdService.getAppContext();
                        String str3 = str;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("success, return adList size=");
                        sb.append(adList.size());
                        adEventService2.flowAdRequestResult(appContext, str3, true, 0, StringBuilderCache.release(sb), jCurrentTimeMillis2 - jCurrentTimeMillis, str2);
                        flowAdRequestListener.onSuccess((C0LU0) CollectionsKt___CollectionsKt.first((List) adList), z);
                        return;
                    }
                    adEventService.flowAdRequestResult(flowAdService.getAppContext(), str, false, 3, "request success but return empty", jCurrentTimeMillis2 - jCurrentTimeMillis, str2);
                    flowAdRequestListener.onFail(3, "request success but return empty");
                }

                @Override // X.C0LTT
                public void onError(Integer num, String str3) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    AdEventService adEventService2 = adEventService;
                    BdpAppContext appContext = flowAdService.getAppContext();
                    String str4 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flowAd server fail: code=");
                    sb.append(num);
                    sb.append(", ");
                    sb.append(str3);
                    adEventService2.flowAdRequestResult(appContext, str4, false, 3, StringBuilderCache.release(sb), jCurrentTimeMillis2 - jCurrentTimeMillis, str2);
                    flowAdRequestListener.onFail(num, str3);
                }
            };
            C21465218sh c21465218sh = new C21465218sh(new BaseRequestModel(adModel));
            c21465218sh.setAdRequestListener(new FeedAdNGModelFactory$requestAd$1(r6, c21465218sh, adModel));
            c21465218sh.execute();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2310000_44(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, String str, BdpBulletServiceImpl bdpBulletServiceImpl, boolean z, String str2, Lazy<String> lazy) {
        super(0);
        this.$t = lazy;
        this.l2 = bdpAppContext;
        this.s0 = bdpAppContext2;
        this.l4 = str;
        this.z5 = bdpBulletServiceImpl;
        this.s1 = z;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S2310000_44(FlowAdService flowAdService, FlowAdService flowAdService2, String str, boolean z, String str2, Map<String, String> map, FlowAdRequestListener flowAdRequestListener) {
        super(0);
        this.$t = flowAdRequestListener;
        this.l4 = flowAdService;
        this.s0 = flowAdService2;
        this.z5 = str;
        this.s1 = z;
        this.l3 = str2;
        this.l2 = map;
    }
}
