package com.bytedance.ug.sdk.luckydog.api.network;

import X.C1161810gEK;
import X.C154K;
import X.C154L;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkFreqCheckInterceptor;
import com.bytedance.ug.sdk.luckydog.api.settings.HostAppConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class NetworkFreqCheckInterceptor implements Interceptor {
    public static final Handler b;
    public static final Map<String, Long> a = new HashMap();
    public static long c = 0;
    public static boolean d = false;
    public static long e = 0;
    public static final MutableLiveData<Long> debugStatusReportCountLv = new MutableLiveData<>();
    public static final MutableLiveData<Long> debugStatusCoolDownTimeOutMsgMillisLv = new MutableLiveData<>();
    public static final MutableLiveData<Map<String, Long>> debugStatusPathReqMillisLv = new MutableLiveData<>();
    public static final ArrayList<String> f = new ArrayList<>();
    public static final MutableLiveData<ArrayList<String>> debugStatusLogMsgLv = new MutableLiveData<>();

    public static void enableDebugStatus() {
        d = true;
        LIZ();
    }

    public static void resetCoolDown() {
        Handler handler = b;
        HandlerMethodProxy.removeMessages(handler, 102);
        handler.sendEmptyMessage(102);
    }

    static {
        FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("luckydog-network");
        ThreadMethodProxy.start(fakeHandlerThread);
        final Looper looper = fakeHandlerThread.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.154J
            public final Random r = new Random(System.currentTimeMillis());

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) throws JSONException {
                int i = message.what;
                if (i == 101) {
                    StringBuilder sb = new StringBuilder();
                    C154L c154l = (C154L) message.obj;
                    Long l = (Long) ((HashMap) NetworkFreqCheckInterceptor.a).get(c154l.LIZ);
                    if (l != null) {
                        long jLongValue = c154l.LIZIZ - l.longValue();
                        C154K c154k = c154l.LIZJ;
                        if (jLongValue < c154k.LIZIZ) {
                            sb.append(" tooFreq(");
                            sb.append(jLongValue);
                            sb.append("<");
                            sb.append(c154k.LIZIZ);
                            sb.append(")");
                            long j = NetworkFreqCheckInterceptor.c;
                            if (j >= c154k.LIZJ) {
                                sb.append(" tooMuchReport(");
                                sb.append(NetworkFreqCheckInterceptor.c);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb.append(c154k.LIZJ);
                                sb.append(") hasMessages=");
                                Handler handler = NetworkFreqCheckInterceptor.b;
                                boolean zHasMessages = HandlerMethodProxy.hasMessages(handler, 102);
                                sb.append(zHasMessages);
                                if (!zHasMessages) {
                                    int iNextInt = this.r.nextInt(Math.max(10, c154k.LJ - c154k.LIZLLL)) + Math.max(c154k.LIZLLL, 10);
                                    long millis = TimeUnit.SECONDS.toMillis(iNextInt);
                                    handler.sendEmptyMessageDelayed(102, millis);
                                    sb.append(" setTimeoutMsgDelay=");
                                    sb.append(iNextInt);
                                    NetworkFreqCheckInterceptor.e = millis;
                                }
                            } else {
                                NetworkFreqCheckInterceptor.c = j + 1;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("duration", jLongValue);
                                    jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c154l.LIZ);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.n.NetworkFreqCheckInterceptor$1", "com_bytedance_ug_sdk_luckydog_api_network_NetworkFreqCheckInterceptor$1_fork_by_async_handleMessage", "org/json/JSONException", ProfileManager.VERSION);
                                }
                                LuckyDogAppLog.onAppLogEvent("ug_sdk_luckydog_network_freq_warning", jSONObject);
                                sb.append(" onAppLogEvent reportCount=");
                                sb.append(NetworkFreqCheckInterceptor.c);
                            }
                        }
                    }
                    ((HashMap) NetworkFreqCheckInterceptor.a).put(c154l.LIZ, Long.valueOf(c154l.LIZIZ));
                    sb.append(" lastReqMillis=");
                    sb.append(l);
                    sb.append(", path=");
                    sb.append(c154l.LIZ);
                    String string = sb.toString();
                    LuckyDogLogger.d("NetworkFreqCheckInterceptor", string);
                    if (NetworkFreqCheckInterceptor.d) {
                        ArrayList<String> arrayList = NetworkFreqCheckInterceptor.f;
                        arrayList.add(string);
                        NetworkFreqCheckInterceptor.debugStatusLogMsgLv.postValue(arrayList);
                    }
                } else if (i == 102) {
                    String str = "reset reportCount=" + NetworkFreqCheckInterceptor.c;
                    LuckyDogLogger.d("NetworkFreqCheckInterceptor", str);
                    if (NetworkFreqCheckInterceptor.d) {
                        ArrayList<String> arrayList2 = NetworkFreqCheckInterceptor.f;
                        arrayList2.add(str);
                        NetworkFreqCheckInterceptor.debugStatusLogMsgLv.postValue(arrayList2);
                    }
                    NetworkFreqCheckInterceptor.c = 0L;
                    NetworkFreqCheckInterceptor.e = 0L;
                }
                NetworkFreqCheckInterceptor.LIZ();
            }
        };
        QmiHandler.setName2(transmitHandler, "NetworkFreqCheckInterceptor_<clinit>");
        b = HandlerHub.createHandler(transmitHandler);
    }

    public static void LIZ() {
        if (d) {
            Long lValueOf = 0L;
            if (HandlerMethodProxy.hasMessages(b, 102)) {
                lValueOf = Long.valueOf(e);
            }
            MutableLiveData<Long> mutableLiveData = debugStatusCoolDownTimeOutMsgMillisLv;
            if (!lValueOf.equals(mutableLiveData.getValue())) {
                mutableLiveData.postValue(lValueOf);
            }
            MutableLiveData<Map<String, Long>> mutableLiveData2 = debugStatusPathReqMillisLv;
            Map<String, Long> value = mutableLiveData2.getValue();
            Map<String, Long> map = a;
            if (!map.equals(value)) {
                mutableLiveData2.postValue(new HashMap(map));
            }
            MutableLiveData<Long> mutableLiveData3 = debugStatusReportCountLv;
            Long value2 = mutableLiveData3.getValue();
            if (value2 == null || c != value2.longValue()) {
                mutableLiveData3.postValue(Long.valueOf(c));
            }
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(null);
        }
        C154K c154k = HostAppConfig.LIZJ;
        if (c154k != null && c154k.LIZ) {
            String path = request.getPath();
            if (C1161810gEK.LIZ(path)) {
                C154L c154l = new C154L(path, SystemClock.elapsedRealtime(), c154k);
                Handler handler = b;
                Message messageObtainMessage = handler.obtainMessage(101);
                messageObtainMessage.obj = c154l;
                handler.sendMessage(messageObtainMessage);
            }
            return chain.proceed(request);
        }
        return chain.proceed(request);
    }
}
