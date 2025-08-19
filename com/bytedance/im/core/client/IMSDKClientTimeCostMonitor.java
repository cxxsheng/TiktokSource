package com.bytedance.im.core.client;

import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSDKClientTimeCostMonitor extends MultiInstanceBaseObject {
    public static final Companion Companion = new Companion();
    public long callbackConvDataTime;
    public long clientInitFinishTime;
    public long clientInitStartTime;
    public long clientInstanceTime;
    public long clientLoginFinishTime;
    public long clientLoginStartTime;
    public long finishQueryDBTime;
    public long finishRequestTime;
    public long queryTaskExecuteTime;
    public long queryTaskStartTime;
    public long startQueryDBTime;
    public long startRequestTime;

    public static final class Companion {
    }

    public final long getCallbackConvDataTime() {
        return this.callbackConvDataTime;
    }

    public final long getClientInitFinishTime() {
        return this.clientInitFinishTime;
    }

    public final long getClientInitStartTime() {
        return this.clientInitStartTime;
    }

    public final long getClientInstanceTime() {
        return this.clientInstanceTime;
    }

    public final long getClientLoginFinishTime() {
        return this.clientLoginFinishTime;
    }

    public final long getClientLoginStartTime() {
        return this.clientLoginStartTime;
    }

    public final long getFinishQueryDBTime() {
        return this.finishQueryDBTime;
    }

    public final long getFinishRequestTime() {
        return this.finishRequestTime;
    }

    public final long getQueryTaskExecuteTime() {
        return this.queryTaskExecuteTime;
    }

    public final long getQueryTaskStartTime() {
        return this.queryTaskStartTime;
    }

    public final long getStartQueryDBTime() {
        return this.startQueryDBTime;
    }

    public final long getStartRequestTime() {
        return this.startRequestTime;
    }

    public final void monitorSDKStageCost() {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_init_stage_cost";
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.clientInstanceTime - getOptions().appStartTime), "appstart_2_instance");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.clientInitStartTime - this.clientInstanceTime), "instance_2_init");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.clientInitFinishTime - this.clientInitStartTime), "init_2_initfinish");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.clientLoginStartTime - this.clientInitFinishTime), "initfinish_2_login");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.clientLoginFinishTime - this.clientLoginStartTime), "login_2_loginfinish");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.startRequestTime - this.clientLoginFinishTime), "loginfinish_2_request");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.startRequestTime - this.clientInstanceTime), "instance_2_request");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.finishRequestTime - this.startRequestTime), "requet_2_requestfinish");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.startQueryDBTime - this.clientInstanceTime), "instance_2_querydb");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.startQueryDBTime - this.clientLoginFinishTime), "loginfinish_2_querydb");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.finishQueryDBTime - this.startQueryDBTime), "querydb_2_querydb_finish");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.callbackConvDataTime - this.finishQueryDBTime), "querydbfinish_2_callback");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.callbackConvDataTime - this.clientInstanceTime), "instance_2_callback");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.callbackConvDataTime - this.clientLoginFinishTime), "loginfinish_2_callback");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.queryTaskStartTime - this.queryTaskExecuteTime), "querydb_pending");
        teaEventMonitorBuilder.LJFF();
    }

    public final void setCallbackConvDataTime(long j) {
        if (this.callbackConvDataTime == -1) {
            this.callbackConvDataTime = j;
        }
    }

    public final void setClientInitFinishTime(long j) {
        if (this.clientInitFinishTime == -1) {
            this.clientInitFinishTime = j;
        }
    }

    public final void setClientInitStartTime(long j) {
        if (this.clientInitStartTime == -1) {
            this.clientInitStartTime = j;
        }
    }

    public final void setClientInstanceTime(long j) {
        if (this.clientInstanceTime == -1) {
            this.clientInstanceTime = j;
        }
    }

    public final void setClientLoginFinishTime(long j) {
        if (this.clientLoginFinishTime == -1) {
            this.clientLoginFinishTime = j;
        }
    }

    public final void setClientLoginStartTime(long j) {
        if (this.clientLoginStartTime == -1) {
            this.clientLoginStartTime = j;
        }
    }

    public final void setFinishQueryDBTime(long j) {
        if (this.finishQueryDBTime == -1) {
            this.finishQueryDBTime = j;
        }
    }

    public final void setFinishRequestTime(long j) {
        if (this.finishRequestTime == -1) {
            this.finishRequestTime = j;
        }
    }

    public final void setQueryTaskExecuteTime(long j) {
        if (this.queryTaskExecuteTime == -1) {
            this.queryTaskExecuteTime = j;
        }
    }

    public final void setQueryTaskStartTime(long j) {
        if (this.queryTaskStartTime == -1) {
            this.queryTaskStartTime = j;
        }
    }

    public final void setStartQueryDBTime(long j) {
        if (this.startQueryDBTime == -1) {
            this.startQueryDBTime = j;
        }
    }

    public final void setStartRequestTime(long j) {
        if (this.startRequestTime == -1) {
            this.startRequestTime = j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSDKClientTimeCostMonitor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clientInstanceTime = -1L;
        this.clientInitStartTime = -1L;
        this.clientInitFinishTime = -1L;
        this.clientLoginStartTime = -1L;
        this.clientLoginFinishTime = -1L;
        this.startRequestTime = -1L;
        this.finishRequestTime = -1L;
        this.startQueryDBTime = -1L;
        this.finishQueryDBTime = -1L;
        this.callbackConvDataTime = -1L;
        this.queryTaskExecuteTime = -1L;
        this.queryTaskStartTime = -1L;
    }
}
