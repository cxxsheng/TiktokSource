package com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya;

import X.C02UZ;
import X.C0NGL;
import X.C420601dZ;
import X.C501750JfG;
import X.C5643021u;
import X.C584260Mp3;
import X.C594800NEl;
import android.net.Uri;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallPitayaSignalCenter {
    public static final ECMallPitayaSignalCenter LIZ = new ECMallPitayaSignalCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(556));
    public static final CopyOnWriteArrayList<C0NGL> LIZJ;
    public static final Map<String, PTYMessageHandler> LIZLLL;
    public static final ConcurrentHashMap<String, Map<String, Object>> LJ;
    public static final ECMallPitayaSignalCenter$mallActionRecordHandler$1 LJFF;

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$mallActionRecordHandler$1] */
    static {
        HostSetupListener hostSetupListener = new HostSetupListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$pitayaHostSetupListener$1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    Iterator<C0NGL> it = ECMallPitayaSignalCenter.LIZJ.iterator();
                    while (it.hasNext()) {
                        C0NGL next = it.next();
                        ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
                        PitayaCoreFactory.getCore((String) ECMallPitayaSignalCenter.LIZIZ.getValue()).runTask(next.LIZ, next.LIZIZ, next.LIZJ, next.LIZLLL);
                    }
                    ECMallPitayaSignalCenter.LIZJ.clear();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ECMallPitayaSignalCenter onHostSetup, success = ");
                sb.append(z);
                C594800NEl.LIZJ(StringBuilderCache.release(sb));
            }
        };
        LIZJ = new CopyOnWriteArrayList<>();
        LIZLLL = new LinkedHashMap();
        LJ = new ConcurrentHashMap<>();
        LJFF = new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$mallActionRecordHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                boolean z;
                Intrinsics.checkNotNullParameter(message, "message");
                C501750JfG.LIZ(new ALambdaS845S0100000_14(message, 905));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ECMallPitayaSignalCenter onMallActionRecordMessage, is main thread = ");
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", message = ");
                sb.append(message);
                C594800NEl.LIZJ(StringBuilderCache.release(sb));
                return message;
            }
        };
        HostSetupWatcher.INSTANCE.registerHostSetupListener(hostSetupListener);
    }

    public static void LIZ(IMallActionRecordMessageHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Map<String, PTYMessageHandler> map = LIZLLL;
        if (!map.containsKey(handler.getScene().getValue())) {
            map.put(handler.getScene().getValue(), handler);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECMallPitayaSignalCenter addMallActionRecordMessageHandler, scene = ");
            sb.append(handler.getScene().getValue());
            C594800NEl.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(IMallActionRecordMessageHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZLLL.remove(handler.getScene().getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPitayaSignalCenter removeMallActionRecordMessageHandler, scene = ");
        sb.append(handler.getScene().getValue());
        C594800NEl.LIZJ(StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public final void onOrderListRenderFinished(final C420601dZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = ECMallLogUtil.LIZ;
        C584260Mp3 c584260Mp3 = C584260Mp3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPitayaSignalCenter, onOrderListPreloadResultConsumed, eventInfo = ");
        sb.append(event.LIZ);
        ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb));
        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadConsumeResult$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Map map;
                Object obj;
                Map<String, Object> map2 = event.LIZ;
                if (map2 != null && (obj = map2.get("is_new_entry_from_mall")) != null) {
                    map = (Map) TypeIntrinsics.asMutableMap(ECMallPitayaSignalCenter.LJ).remove(obj);
                } else {
                    map = null;
                }
                ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                final C420601dZ c420601dZ = event;
                iOExecutor.submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadConsumeResult$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C420601dZ c420601dZ2 = c420601dZ;
                        final Map<String, Object> map3 = map;
                        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter.reportOrderListPreloadConsumeResult.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                                boolean z;
                                Integer numValueOf;
                                JSONObject jSONObject = new JSONObject();
                                C420601dZ c420601dZ3 = c420601dZ2;
                                Map<String, Object> map4 = map3;
                                int i = 1;
                                if (c420601dZ3.LIZIZ == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                    i = 2;
                                }
                                jSONObject.put("status", i);
                                if (z) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(c420601dZ3.LIZIZ);
                                }
                                jSONObject.put("biz_status", numValueOf);
                                if (map4 != null) {
                                    for (Map.Entry<String, Object> entry : map4.entrySet()) {
                                        jSONObject.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_behavior_enter_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter", "com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadConsumeResult$1$1$1", "invoke", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(String str, Map map, final JSONObject jSONObject) {
        IECOrderListService orderListService;
        String str2;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            orderListService = iEShoppingService.getOrderListService();
        } else {
            orderListService = null;
        }
        if (orderListService == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C584260Mp3.LIZIZ, "ECMallPitayaSignalCenter, doOrderListPreload, orderListService is null");
            LIZLLL(false, null, null, map, "orderListService is null");
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C584260Mp3 c584260Mp3 = C584260Mp3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPitayaSignalCenter, doOrderListPreload start, schemaInfo = ");
        sb.append(jSONObject);
        ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb));
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("enter_from", "mall_homepage");
        if (!Intrinsics.areEqual(str, "order_homepage")) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (map != null) {
            LJ.put(str2, map);
        }
        pairArr[1] = TuplesKt.to("is_new_entry_from_mall", str2);
        orderListService.LIZ(MapsKt__MapsKt.mapOf(pairArr), new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$doOrderListPreload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str3) {
                final String originSchema = str3;
                Intrinsics.checkNotNullParameter(originSchema, "originSchema");
                Lazy lazy3 = ECMallLogUtil.LIZ;
                C584260Mp3 c584260Mp32 = C584260Mp3.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECMallPitayaSignalCenter, doOrderListPreload, process schema start, originSchema = ");
                sb2.append(originSchema);
                ECMallLogUtil.LIZLLL(c584260Mp32, StringBuilderCache.release(sb2));
                final JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    originSchema = (String) C5643021u.LIZ(originSchema, new Function0<String>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$doOrderListPreload$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            Uri uri = Uri.parse(originSchema);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = jSONObject2.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            JSONObject jSONObject3 = jSONObject2;
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object objOpt = jSONObject3.opt(next);
                                if (objOpt != null) {
                                    linkedHashMap.put(next, objOpt.toString());
                                }
                            }
                            Intrinsics.checkNotNull(uri);
                            Intrinsics.checkNotNullParameter(uri, "<this>");
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                            Intrinsics.checkNotNull(queryParameterNames);
                            for (String str4 : queryParameterNames) {
                                if (linkedHashMap.containsKey(str4)) {
                                    builderClearQuery.appendQueryParameter(str4, (String) linkedHashMap.get(str4));
                                    linkedHashMap.remove(str4);
                                } else {
                                    builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str4));
                                }
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                            }
                            Uri uriBuild = builderClearQuery.build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            String string = uriBuild.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return string;
                        }
                    });
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ECMallPitayaSignalCenter, doOrderListPreload, process schema finished, schema = ");
                sb3.append(originSchema);
                ECMallLogUtil.LIZLLL(c584260Mp32, StringBuilderCache.release(sb3));
                return originSchema;
            }
        }, new C02UZ(map));
    }

    public static void LIZLLL(final boolean z, final Integer num, final Integer num2, final Map map, final String str) {
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadStatus$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final boolean z2 = z;
                final Integer num3 = num;
                final Integer num4 = num2;
                final Map<String, Object> map2 = map;
                final String str2 = str;
                C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadStatus$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        int i;
                        JSONObject jSONObject = new JSONObject();
                        boolean z3 = z2;
                        Integer num5 = num3;
                        Integer num6 = num4;
                        Map<String, Object> map3 = map2;
                        String str3 = str2;
                        if (z3) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        jSONObject.put("status", i);
                        jSONObject.put("biz_status", num5);
                        jSONObject.put("pitaya_status", num6);
                        if (map3 != null) {
                            for (Map.Entry<String, Object> entry : map3.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (str3 != null) {
                            jSONObject.put("message", str3);
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_behavior_prefetch_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter", "com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$reportOrderListPreloadStatus$1$1", "invoke", "()V", "0");
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }
}
