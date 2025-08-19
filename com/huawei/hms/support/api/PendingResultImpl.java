package com.huawei.hms.support.api;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerPendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.gentyref.GenericTypeReflector;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public abstract class PendingResultImpl<R extends Result, T extends IMessageEntity> extends InnerPendingResult<R> {
    public WeakReference<ApiClient> api;
    public CountDownLatch countLatch;
    public DatagramTransport transport = null;
    public R result = null;
    public String url = null;
    public String transId = null;
    public boolean isNeedReport = true;

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void cancel() {
    }

    public boolean checkApiClient(ApiClient apiClient) {
        return true;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public boolean isCanceled() {
        return false;
    }

    public abstract R onComplete(T t2);

    public Class<T> getResponseType() {
        Type type;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass != null && (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[1]) != null) {
            return (Class) type;
        }
        return null;
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final R await() {
        HMSLog.i("PendingResultImpl", "await");
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return awaitOnAnyThread();
        }
        HMSLog.e("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread() throws InterruptedException {
        HMSLog.i("PendingResultImpl", "awaitOnAnyThread");
        WeakReference<ApiClient> weakReference = this.api;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            setResult(907135003, null);
            return this.result;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.e("PendingResultImpl", "client invalid");
            setResult(907135003, null);
            return this.result;
        }
        if (this.isNeedReport) {
            biReportEvent(0, 1);
        }
        this.transport.send(apiClient, new a());
        try {
            this.countLatch.await();
        } catch (InterruptedException unused) {
            HMSLog.e("PendingResultImpl", "await in anythread InterruptedException");
            setResult(907135001, null);
        }
        return this.result;
    }

    public static class d extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_huawei_hms_support_api_PendingResultImpl$d_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public d(Looper looper) {
            super(looper);
        }

        public void com_huawei_hms_support_api_PendingResultImpl$d_fork_by_async_handleMessage(Message message) {
            if (message.what == 1) {
                Pair pair = (Pair) message.obj;
                b((ResultCallback) pair.first, (Result) pair.second);
            }
        }

        public void b(ResultCallback<Result> resultCallback, Result result) {
            resultCallback.onResult(result);
        }

        public void a(ResultCallback<Result> resultCallback, Result result) {
            sendMessage(obtainMessage(1, new Pair(resultCallback, result)));
        }
    }

    public class a implements DatagramTransport.a {
        public a() {
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int i, IMessageEntity iMessageEntity) {
            PendingResultImpl.this.setResult(i, iMessageEntity);
            PendingResultImpl.this.countLatch.countDown();
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback<R> resultCallback) {
        this.isNeedReport = !(resultCallback instanceof BaseAdapter.BaseRequestResultCallback);
        setResultCallback(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), resultCallback);
    }

    public R onError(int i) {
        Type type;
        Class<?> type2;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass != null && (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) != null && (type2 = GenericTypeReflector.getType(type)) != null) {
            try {
                R r = (R) type2.newInstance();
                this.result = r;
                r.setStatus(new Status(i));
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on Error:");
                sb.append(e.getMessage());
                HMSLog.e("PendingResultImpl", StringBuilderCache.release(sb));
                return null;
            }
        }
        return this.result;
    }

    public class b implements DatagramTransport.a {
        public final /* synthetic */ AtomicBoolean a;

        public b(AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int i, IMessageEntity iMessageEntity) {
            if (!this.a.get()) {
                PendingResultImpl.this.setResult(i, iMessageEntity);
            }
            PendingResultImpl.this.countLatch.countDown();
        }
    }

    public class c implements DatagramTransport.a {
        public final /* synthetic */ d a;
        public final /* synthetic */ ResultCallback b;

        @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
        public void a(int i, IMessageEntity iMessageEntity) {
            PendingResultImpl.this.setResult(i, iMessageEntity);
            this.a.a(this.b, PendingResultImpl.this.result);
        }

        public c(d dVar, ResultCallback resultCallback) {
            this.a = dVar;
            this.b = resultCallback;
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public R await(long j, TimeUnit timeUnit) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("await timeout:");
        sb.append(j);
        sb.append(" unit:");
        sb.append(timeUnit.toString());
        HMSLog.i("PendingResultImpl", StringBuilderCache.release(sb));
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return awaitOnAnyThread(j, timeUnit);
        }
        HMSLog.i("PendingResultImpl", "await in main thread");
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public final void setResultCallback(Looper looper, ResultCallback<R> resultCallback) {
        HMSLog.i("PendingResultImpl", "setResultCallback");
        if (looper == null) {
            looper = Looper.myLooper();
        }
        d dVar = new d(looper);
        QmiHandler.setName1(dVar, "PendingResultImpl_setResultCallback");
        WeakReference<ApiClient> weakReference = this.api;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            setResult(907135003, null);
            return;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.e("PendingResultImpl", "client is invalid");
            setResult(907135003, null);
            dVar.a(resultCallback, this.result);
        } else {
            if (this.isNeedReport) {
                biReportEvent(0, 1);
            }
            this.transport.post(apiClient, new c(dVar, resultCallback));
        }
    }

    private void biReportEvent(int i, int i2) {
        SubAppInfo subAppInfo;
        HMSLog.i("PendingResultImpl", "biReportEvent ====== ");
        ApiClient apiClient = this.api.get();
        if (apiClient != null && this.url != null && !HiAnalyticsUtil.getInstance().hasError(apiClient.getContext())) {
            HashMap map = new HashMap();
            map.put("package", apiClient.getPackageName());
            map.put("baseVersion", "6.4.0.302");
            if (i2 == 1) {
                map.put("direction", "req");
            } else {
                map.put("direction", "rsp");
                map.put("result", String.valueOf(i));
                R r = this.result;
                if (r != null && r.getStatus() != null) {
                    map.put("statusCode", String.valueOf(this.result.getStatus().getStatusCode()));
                }
            }
            map.put("version", "0");
            String appId = Util.getAppId(apiClient.getContext());
            if (TextUtils.isEmpty(appId) && (subAppInfo = apiClient.getSubAppInfo()) != null) {
                appId = subAppInfo.getSubAppID();
            }
            map.put("appid", appId);
            if (TextUtils.isEmpty(this.transId)) {
                String id = TransactionIdCreater.getId(appId, this.url);
                this.transId = id;
                map.put("transId", id);
            } else {
                map.put("transId", this.transId);
                this.transId = null;
            }
            String[] strArrSplit = this.url.split("\\.");
            if (strArrSplit.length >= 2) {
                map.put("service", strArrSplit[0]);
                map.put("apiName", strArrSplit[1]);
            }
            map.put("callTime", String.valueOf(System.currentTimeMillis()));
            map.put("phoneType", Util.getSystemProperties("ro.logsystem.usertype", ""));
            HiAnalyticsUtil.getInstance().onEvent(apiClient.getContext(), "HMS_SDK_BASE_CALL_AIDL", map);
        }
    }

    @Override // com.huawei.hms.support.api.client.InnerPendingResult
    public final R awaitOnAnyThread(long j, TimeUnit timeUnit) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awaitOnAnyThread timeout:");
        sb.append(j);
        sb.append(" unit:");
        sb.append(timeUnit.toString());
        HMSLog.i("PendingResultImpl", StringBuilderCache.release(sb));
        WeakReference<ApiClient> weakReference = this.api;
        if (weakReference == null) {
            HMSLog.e("PendingResultImpl", "api is null");
            setResult(907135003, null);
            return this.result;
        }
        ApiClient apiClient = weakReference.get();
        if (!checkApiClient(apiClient)) {
            HMSLog.e("PendingResultImpl", "client invalid");
            setResult(907135003, null);
            return this.result;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        if (this.isNeedReport) {
            biReportEvent(0, 1);
        }
        this.transport.post(apiClient, new b(atomicBoolean));
        try {
            if (!this.countLatch.await(j, timeUnit)) {
                atomicBoolean.set(true);
                setResult(907135004, null);
            }
        } catch (InterruptedException unused) {
            HMSLog.e("PendingResultImpl", "awaitOnAnyThread InterruptedException");
            setResult(907135001, null);
        }
        return this.result;
    }

    public void setResult(int i, IMessageEntity iMessageEntity) {
        Status commonStatus;
        Status status;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setResult:");
        sb.append(i);
        HMSLog.i("PendingResultImpl", StringBuilderCache.release(sb));
        if (iMessageEntity instanceof AbstractMessageEntity) {
            commonStatus = ((AbstractMessageEntity) iMessageEntity).getCommonStatus();
        } else {
            commonStatus = null;
        }
        if (i == 0) {
            this.result = (R) onComplete(iMessageEntity);
        } else {
            this.result = (R) onError(i);
        }
        if (this.isNeedReport) {
            biReportEvent(i, 2);
        }
        R r = this.result;
        if (r != null && (status = r.getStatus()) != null && commonStatus != null) {
            int statusCode = status.getStatusCode();
            String statusMessage = status.getStatusMessage();
            int statusCode2 = commonStatus.getStatusCode();
            String statusMessage2 = commonStatus.getStatusMessage();
            if (statusCode != statusCode2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rstStatus code (");
                sb2.append(statusCode);
                sb2.append(") is not equal commonStatus code (");
                sb2.append(statusCode2);
                sb2.append(")");
                HMSLog.e("PendingResultImpl", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("rstStatus msg (");
                sb3.append(statusMessage);
                sb3.append(") is not equal commonStatus msg (");
                sb3.append(statusMessage2);
                sb3.append(")");
                HMSLog.e("PendingResultImpl", StringBuilderCache.release(sb3));
                return;
            }
            if (!TextUtils.isEmpty(statusMessage) || TextUtils.isEmpty(statusMessage2)) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("rstStatus msg (");
            sb4.append(statusMessage);
            sb4.append(") is not equal commonStatus msg (");
            sb4.append(statusMessage2);
            sb4.append(")");
            HMSLog.i("PendingResultImpl", StringBuilderCache.release(sb4));
            this.result.setStatus(new Status(statusCode, statusMessage2, status.getResolution()));
        }
    }

    @Override // com.huawei.hms.support.api.client.PendingResult
    public void setResultCallback(ResultCallback<R> resultCallback, long j, TimeUnit timeUnit) {
        setResultCallback(resultCallback);
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
        init(apiClient, str, iMessageEntity, getResponseType(), 0);
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity, Class<T> cls) {
        init(apiClient, str, iMessageEntity, cls, 0);
    }

    public PendingResultImpl(ApiClient apiClient, String str, IMessageEntity iMessageEntity, int i) {
        init(apiClient, str, iMessageEntity, getResponseType(), i);
    }

    private void init(ApiClient apiClient, String str, IMessageEntity iMessageEntity, Class<T> cls, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init uri:");
        sb.append(str);
        HMSLog.i("PendingResultImpl", StringBuilderCache.release(sb));
        this.url = str;
        if (apiClient == null) {
            HMSLog.e("PendingResultImpl", "client is null");
            return;
        }
        this.api = new WeakReference<>(apiClient);
        this.countLatch = new CountDownLatch(1);
        try {
            this.transport = (DatagramTransport) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(apiClient.getTransportName()).getConstructor(String.class, IMessageEntity.class, Class.class, Integer.TYPE).newInstance(str, iMessageEntity, cls, Integer.valueOf(i));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("gen transport error:");
            sb2.append(e.getMessage());
            HMSLog.e("PendingResultImpl", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Instancing transport exception, ");
            sb3.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb3), e);
        }
    }
}
