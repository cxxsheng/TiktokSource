package com.bytedance.kite_device.constants;

/* loaded from: classes3.dex */
public enum WorkerStatusEnum {
    DEFAULT,
    SUCCESS,
    NO_RETRY,
    ERROR_NET_NOT_READY,
    SUCCESS_NOT_BEEN_REACHED_POLLING_TIME,
    ERROR_RETRY_COUNT_UPPER_LIMIT,
    ERROR_RETRY,
    ERROR_WORKER_EXECUTE_EXCEPTION,
    ERROR_MONITOR_NETWORK_STATUS
}
