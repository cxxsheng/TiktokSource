package com.huawei.hms.push.plugin.notification;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.NotificationEnableReq;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class HmsNotificationManagerEx {
    public HuaweiApi<Api.ApiOptions.NoOptions> a;
    public Context b;

    public Task<NotificationStatus> enableNotification() {
        return a();
    }

    private Task<NotificationStatus> a() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return a(ErrorEnum.ERROR_MAIN_THREAD.toApiException());
        }
        if (!a.a()) {
            HMSLog.e("HmsNotificationManagerEx", "operation not supported on device with EMUI lower than 10");
            return a(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException());
        }
        if (((NotificationManager) this.b.getSystemService("notification")).areNotificationsEnabled()) {
            HMSLog.e("HmsNotificationManagerEx", "App already enabled notification");
            return a(ErrorEnum.ERROR_NOTIFICATION_ENABLED.toApiException());
        }
        long j = new PushPreferences(this.b, "hwpush_local_config").getLong("notification_request_time");
        if (j > 0 && System.currentTimeMillis() - j < 172800000) {
            HMSLog.e("HmsNotificationManagerEx", "the frequency is too high");
            return a(ErrorEnum.ERROR_OVER_FLOW_CONTROL_SIZE.toApiException());
        }
        String strReportEntry = PushBiUtil.reportEntry(this.b, "push.enableNotification");
        try {
            NotificationEnableReq notificationEnableReq = new NotificationEnableReq();
            notificationEnableReq.setPkgName(this.b.getPackageName());
            Task taskDoWrite = this.a.doWrite(new b("push.enableNotification", notificationEnableReq, this.b, strReportEntry));
            Tasks.await(taskDoWrite);
            return taskDoWrite;
        } catch (Exception e) {
            if (e.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e.getCause();
                PushBiUtil.reportExit(this.b, "push.enableNotification", strReportEntry, apiException.getStatusCode());
                return a(apiException);
            }
            Context context = this.b;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            PushBiUtil.reportExit(context, "push.enableNotification", strReportEntry, errorEnum);
            return a(errorEnum.toApiException());
        }
    }

    public static HmsNotificationManagerEx getInstance(Activity activity) {
        return new HmsNotificationManagerEx(activity);
    }

    private Task<NotificationStatus> a(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }

    public HmsNotificationManagerEx(Activity activity) {
        Preconditions.checkNotNull(activity);
        this.b = activity;
        HuaweiApi<Api.ApiOptions.NoOptions> huaweiApi = new HuaweiApi<>((Activity) this.b, (Api<Api.ApiOptions>) new Api("HuaweiPush.API"), (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        this.a = huaweiApi;
        huaweiApi.setKitSdkVersion(61000300);
    }
}
