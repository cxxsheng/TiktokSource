package com.bytedance.android.livesdk.monitor.trace;

import X.C1637570sbg;
import X.C19786112Mu;
import X.C2237181CaX;
import X.C2237301Caj;
import X.C2237331Cam;
import X.C2237351Cao;
import X.C460901k4;
import X.C468020IGv;
import X.C945080aal;
import Y.AConsumerS135S0100000_48;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.api.ITraceMonitorApi;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class TraceEventSenderImpl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(3));

    public static void LIZIZ(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        C460901k4.LIZ(jSONObject2, "webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null) {
            C460901k4.LIZ(jSONObject2, "device_id", iHostContext.getServerDeviceId());
            C460901k4.LIZ(jSONObject2, "aid", String.valueOf(iHostContext.appId()));
        }
        C460901k4.LIZ(jSONObject2, "device_platform", "android");
        C460901k4.LIZ(jSONObject2, "device_brand", Build.BRAND);
        C460901k4.LIZ(jSONObject2, "os_version", Build.VERSION.RELEASE);
        C460901k4.LIZ(jSONObject2, "device_score", Float.valueOf(DeviceScoreHelper.getScore(false)));
        JSONObject jSONObject3 = new JSONObject();
        C460901k4.LIZ(jSONObject3, "payload", jSONObject);
        C460901k4.LIZ(jSONObject3, "queryParams", jSONObject2);
        JSONObject jSONObject4 = new JSONObject();
        C460901k4.LIZ(jSONObject4, MiPushMessage.KEY_EXTRA, jSONObject3);
        LiveTracingMonitor.LJII("ttlive_trace_sdk_point", null, null, jSONObject4);
    }

    public final void LIZ(List<C2237181CaX> events) {
        final String strRelease;
        ITraceMonitorApi iTraceMonitorApi;
        Observable<LinkedTreeMap<String, String>> observableSubscribeOn;
        Observable<LinkedTreeMap<String, String>> observableObserveOn;
        Intrinsics.checkNotNullParameter(events, "events");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (C2237181CaX c2237181CaX : events) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(',');
            }
            C2237351Cao c2237351Cao = c2237181CaX.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c2237351Cao.LJ);
            sb2.append('-');
            sb2.append(c2237351Cao.LIZIZ);
            sb2.append('-');
            sb2.append(c2237351Cao.LIZ);
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject obj = C2237331Cam.LIZ(events);
        if (events.size() == 1) {
            C2237351Cao c2237351Cao2 = events.get(0).LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("productId=");
            sb3.append(c2237351Cao2.LJ);
            sb3.append(" businessType=");
            sb3.append(c2237351Cao2.LIZIZ);
            sb3.append(" eventType=");
            sb3.append(c2237351Cao2.LIZ);
            sb3.append(" traceId=");
            sb3.append(c2237351Cao2.LIZJ);
            sb3.append(" step=");
            sb3.append(c2237351Cao2.LJFF);
            sb3.append(" logId=");
            sb3.append(c2237351Cao2.LIZLLL);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("num=");
            sb4.append(events.size());
            strRelease = StringBuilderCache.release(sb4);
        }
        SettingKey<TraceMonitorConfig> settingKey = LiveInfraSettingKeys.LIVE_TRACE_MONITOR_CONFIG;
        if (settingKey.getValue().getUploadRouteStrategy() == 0) {
            Observable<Unit> observableMonitorEvent = ((TraceMonitorService) C19786112Mu.LIZIZ().LIZ(TraceMonitorService.class)).monitorEvent(string, obj);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableMonitorEvent.compose(new C945080aal()).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<Unit, Unit>() { // from class: com.bytedance.android.livesdk.monitor.trace.TraceEventSenderImpl$sendEvents$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("upload success. desc: ");
                    sb5.append(strRelease);
                    ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb5));
                    return Unit.INSTANCE;
                }
            }, 7), new AConsumerS135S0100000_48((Function1) new ALambdaS128S1200000_48(strRelease, this, obj, 0), 7));
            return;
        }
        C2237301Caj c2237301Caj = (C2237301Caj) this.LIZ.getValue();
        int uploadRouteStrategy = settingKey.getValue().getUploadRouteStrategy();
        final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(this, obj, 0);
        c2237301Caj.getClass();
        Intrinsics.checkNotNullParameter(obj, "obj");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(obj);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null || strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() == 0) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mon.tra2.tra56", "com3", "java/io/IOException", ProfileManager.VERSION);
            System.out.println((Object) "gzip compress error");
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray == null) {
            return;
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/octet-stream"), byteArray);
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.monitor.trace.TraceEventHttpSender$sendByHttp$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        if (uploadRouteStrategy == 2) {
            iTraceMonitorApi = (ITraceMonitorApi) C19786112Mu.LIZIZ().LIZ(ITraceMonitorApi.class);
        } else {
            iTraceMonitorApi = (ITraceMonitorApi) LiveClient.get().getService(ITraceMonitorApi.class);
        }
        Intrinsics.checkNotNull(str);
        Observable<LinkedTreeMap<String, String>> observablePostTraceMonitor = iTraceMonitorApi.postTraceMonitor("gzip", requestBodyCreate, str);
        if (observablePostTraceMonitor == null || (observableSubscribeOn = observablePostTraceMonitor.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            return;
        }
        observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c2237301Caj, 33), 8), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.monitor.trace.TraceEventHttpSender$sendByHttp$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                aLambdaS573S0200000_48.invoke();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return Unit.INSTANCE;
            }
        }, 8));
    }
}
