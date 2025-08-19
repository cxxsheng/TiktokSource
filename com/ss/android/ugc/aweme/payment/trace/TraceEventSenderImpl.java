package com.ss.android.ugc.aweme.payment.trace;

import X.C19889112l4;
import X.C2237141CaT;
import X.C2237321Cal;
import Y.AConsumerS126S0100000_39;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.payment.trace.api.ITraceMonitorApi;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TraceEventSenderImpl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(690));

    public final void LIZ(List<C2237141CaT> events) throws IOException {
        Observable<LinkedTreeMap<String, String>> observableSubscribeOn;
        Observable<LinkedTreeMap<String, String>> observableObserveOn;
        Intrinsics.checkNotNullParameter(events, "events");
        JSONObject obj = C2237321Cal.LIZ(events);
        C19889112l4 c19889112l4 = (C19889112l4) this.LIZ.getValue();
        ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(this, obj, 91);
        c19889112l4.getClass();
        Intrinsics.checkNotNullParameter(obj, "obj");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(obj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.tra2.tra56", "com3", "java/io/IOException", ProfileManager.VERSION);
                System.out.println((Object) "gzip compress error");
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray != null) {
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/octet-stream"), byteArray);
                Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                String requestTag = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.payment.trace.TraceEventHttpSender$sendByHttp$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }).second;
                Lazy lazy = ITraceMonitorApi.LIZ;
                Intrinsics.checkNotNull(requestTag);
                Intrinsics.checkNotNullParameter(requestTag, "requestTag");
                Object value = ITraceMonitorApi.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Observable<LinkedTreeMap<String, String>> observablePostTraceMonitor = ((ITraceMonitorApi.API) value).postTraceMonitor("gzip", requestBodyCreate, requestTag);
                if (observablePostTraceMonitor != null && (observableSubscribeOn = observablePostTraceMonitor.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(c19889112l4, 297), 133), new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(aLambdaS564S0200000_39, (Function0<Unit>) 624), 133));
                }
            }
        }
    }
}
