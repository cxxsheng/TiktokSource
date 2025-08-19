package com.huawei.hms.push.plugin.notification;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClient;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.push.NotificationEnableReq;
import com.huawei.hms.support.api.entity.push.NotificationEnableResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* loaded from: classes3.dex */
public class b extends TaskApiCall<PushClient, NotificationStatus> {
    public Context a;
    public NotificationEnableReq b;

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 5;
    }

    private Intent a(ResponseErrorCode responseErrorCode) {
        Parcelable parcelable = responseErrorCode.getParcelable();
        if (parcelable == null) {
            return new Intent();
        }
        if (parcelable instanceof Intent) {
            return (Intent) parcelable;
        }
        return new Intent();
    }

    private void a(ResponseErrorCode responseErrorCode, TaskCompletionSource<NotificationStatus> taskCompletionSource) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(responseErrorCode.getErrorCode());
        if (errorEnumFromCode != ErrorEnum.ERROR_UNKNOWN) {
            taskCompletionSource.setException(errorEnumFromCode.toApiException());
        } else {
            taskCompletionSource.setException(new ApiException(new Status(responseErrorCode.getErrorCode(), responseErrorCode.getErrorReason())));
        }
    }

    public b(String str, NotificationEnableReq notificationEnableReq, Context context, String str2) {
        super(str, JsonUtil.createJsonString(notificationEnableReq), str2);
        this.a = context;
        this.b = notificationEnableReq;
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void doExecute(PushClient pushClient, ResponseErrorCode responseErrorCode, String str, TaskCompletionSource<NotificationStatus> taskCompletionSource) {
        if (responseErrorCode.getErrorCode() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Notification Enable failed, ErrorCode:");
            sb.append(responseErrorCode.getErrorCode());
            HMSLog.e("HmsNotificationManagerEx", StringBuilderCache.release(sb));
            a(responseErrorCode, taskCompletionSource);
            return;
        }
        NotificationEnableResp notificationEnableResp = new NotificationEnableResp();
        JsonUtil.jsonToEntity(str, notificationEnableResp);
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(notificationEnableResp.getRetCode());
        if (errorEnumFromCode != ErrorEnum.SUCCESS) {
            taskCompletionSource.setException(errorEnumFromCode.toApiException());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Notification Enable failed, StatusCode:");
            sb2.append(errorEnumFromCode.getExternalCode());
            HMSLog.e("HmsNotificationManagerEx", StringBuilderCache.release(sb2));
            return;
        }
        NotificationStatus notificationStatus = new NotificationStatus();
        notificationStatus.setRetCode(errorEnumFromCode.getExternalCode());
        notificationStatus.getStatus().setIntent(a(responseErrorCode));
        taskCompletionSource.setResult(notificationStatus);
        new PushPreferences(this.a, "hwpush_local_config").saveLong("notification_request_time", Long.valueOf(System.currentTimeMillis()));
        PushBiUtil.reportExit(pushClient.getContext(), getUri(), responseErrorCode);
    }
}
