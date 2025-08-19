package com.bytedance.applog.priority;

import X.InterfaceC21679819mD;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.applog.priority.NativePriorityCallbackImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class NativePriorityCallbackImpl implements PriorityCallback {
    public final ExecutorService httpThreadPool;
    public final InterfaceC21679819mD logger;
    public final ValueCallback<Pair<Long, PriorityHttpResponse>> onHttpCallback;
    public final PriorityCallback priorityCallback;

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void printLog(int i, String str) {
    }

    public final ExecutorService getHttpThreadPool() {
        return this.httpThreadPool;
    }

    public final InterfaceC21679819mD getLogger() {
        return this.logger;
    }

    public final ValueCallback<Pair<Long, PriorityHttpResponse>> getOnHttpCallback() {
        return this.onHttpCallback;
    }

    public final PriorityCallback getPriorityCallback() {
        return this.priorityCallback;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public String getHeaderJson() {
        return this.priorityCallback.getHeaderJson();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isMonitorEnabled() {
        return this.priorityCallback.isMonitorEnabled();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isNetworkAvailable() {
        return this.priorityCallback.isNetworkAvailable();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public boolean isStageEnabled() {
        return this.priorityCallback.isStageEnabled();
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorError(String str, String str2) {
        this.priorityCallback.monitorError(str, str2);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorIncreaseStats(String str, int i) {
        this.priorityCallback.monitorIncreaseStats(str, i);
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public PriorityHttpResponse doHttpPost(String str, byte[] bArr) {
        this.logger.LIZIZ("[NativePriorityCallbackImpl] native doHttpPost submitted with url: {}!", str);
        return null;
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorLatency(int i, int i2, int i3) {
        this.priorityCallback.monitorLatency(i, i2, i3);
    }

    public final PriorityHttpResponse doHttpPost(final String str, final long j, final byte[] bArr) {
        this.httpThreadPool.submit(new Runnable() { // from class: X.19mj
            @Override // java.lang.Runnable
            public final void run() {
                NativePriorityCallbackImpl.m342doHttpPost$lambda0(this.a, j, str, bArr);
            }
        });
        return new PriorityHttpResponse(CameraPositionSearchWaitTime.DEFAULT, "", "");
    }

    public NativePriorityCallbackImpl(PriorityCallback priorityCallback, InterfaceC21679819mD logger, ValueCallback<Pair<Long, PriorityHttpResponse>> onHttpCallback) {
        Intrinsics.checkNotNullParameter(priorityCallback, "priorityCallback");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(onHttpCallback, "onHttpCallback");
        this.priorityCallback = priorityCallback;
        this.logger = logger;
        this.onHttpCallback = onHttpCallback;
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3);
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "newFixedThreadPool(3)");
        this.httpThreadPool = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
    }

    /* renamed from: doHttpPost$lambda-0, reason: not valid java name */
    public static final void m342doHttpPost$lambda0(NativePriorityCallbackImpl this$0, long j, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.logger.LIZIZ("[NativePriorityCallbackImpl] native doHttpPost[reqId] submitted with req_id: {}!", Long.valueOf(j));
        this$0.onHttpCallback.onReceiveValue(new Pair<>(Long.valueOf(j), this$0.priorityCallback.doHttpPost(str, bArr)));
    }

    @Override // com.bytedance.applog.priority.PriorityCallback
    public void monitorStage(String str, String str2, int i, int i2, String str3, String str4, long j) {
        this.priorityCallback.monitorStage(str, str2, i, i2, str3, str4, j);
    }
}
