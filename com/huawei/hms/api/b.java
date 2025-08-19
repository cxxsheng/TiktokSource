package com.huawei.hms.api;

import O.O;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.EnableServiceActivity;
import com.huawei.hms.activity.ForegroundIntentBuilder;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.api.Api;
import com.huawei.hms.common.ErrorDialogFragment;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.api.AvailabilityException;
import com.huawei.hms.common.api.HuaweiApiCallable;
import com.huawei.hms.common.internal.ConnectionErrorMessages;
import com.huawei.hms.common.internal.DialogRedirect;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.note.AppSpoofResolution;
import com.huawei.hms.update.note.DoNothingResolution;
import com.huawei.hms.update.note.NotInstalledHmsResolution;
import com.huawei.hms.update.ui.NotInstalledHmsDialogHelper;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;

/* loaded from: classes3.dex */
public final class b extends HuaweiApiAvailability {
    public static final b b = new b();

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean isUserResolvableError(int i, PendingIntent pendingIntent) {
        if (i == 0) {
            return false;
        }
        return pendingIntent != null || i == 1 || i == 2 || i == 6 || i == 9;
    }

    public static b getInstance() {
        return b;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean isUserResolvableError(int i) {
        return isUserResolvableError(i, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public String getErrorString(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getErrorString, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        return ConnectionResult.a(i);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileServicesAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(context, HuaweiApiAvailability.getServicesVersionCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileNoticeAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(new PackageManagerHelper(context).getPackageStates(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService()))) {
            return 1;
        }
        if (HMSPackageManager.getInstance(context).isApkUpdateNecessary(20600000)) {
            return 2;
        }
        return 0;
    }

    private void a(Object obj) throws AvailabilityException {
        ConnectionResult connectionResult;
        AvailabilityException availabilityException = new AvailabilityException();
        if (obj instanceof HuaweiApi) {
            connectionResult = availabilityException.getConnectionResult((HuaweiApi<? extends Api.ApiOptions>) obj);
        } else {
            connectionResult = availabilityException.getConnectionResult((HuaweiApiCallable) obj);
        }
        if (connectionResult.getErrorCode() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The service is unavailable: ");
        sb.append(availabilityException.getMessage());
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        throw availabilityException;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> getHuaweiServicesReady(Activity activity) {
        Preconditions.checkNotNull(activity);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TaskCompletionSource[] taskCompletionSourceArr = {taskCompletionSource};
        Task<Void> task = taskCompletionSource.getTask();
        int iIsHuaweiMobileServicesAvailable = isHuaweiMobileServicesAvailable(activity.getApplicationContext(), 30000000);
        Intent resolveErrorIntent = getResolveErrorIntent(activity, iIsHuaweiMobileServicesAvailable);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, ResolutionDelegate.class.getName());
        if (resolveErrorIntent != null) {
            ForegroundIntentBuilder.registerResponseCallback("CALLBACK_METHOD", new a(this, taskCompletionSourceArr));
            Bundle bundle = new Bundle();
            bundle.putParcelable("resolution", resolveErrorIntent);
            intentStartBridgeActivity.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentStartBridgeActivity);
            return task;
        }
        if (iIsHuaweiMobileServicesAvailable == 3) {
            Intent intent = new Intent();
            intent.setClass(activity, EnableServiceActivity.class);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return task;
        }
        if (iIsHuaweiMobileServicesAvailable == 0) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "The HMS service is available.");
            return task;
        }
        HMSLog.e("HuaweiApiAvailabilityImpl", "Framework can not solve the availability problem.");
        taskCompletionSourceArr[0].setException(new AvailabilityException());
        return task;
    }

    public class a implements BusResponseCallback {
        public final /* synthetic */ TaskCompletionSource[] a;

        public a(b bVar, TaskCompletionSource[] taskCompletionSourceArr) {
            this.a = taskCompletionSourceArr;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public BusResponseResult succeedReturn(Activity activity, int i, Intent intent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Test foreground bus success: resultCode ");
            sb.append(i);
            sb.append(", data");
            sb.append(intent);
            HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
            return null;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public BusResponseResult innerError(Activity activity, int i, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Test foreground bus error: resultCode ");
            sb.append(i);
            sb.append(", errMessage");
            sb.append(str);
            HMSLog.e("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
            this.a[0].setException(new AvailabilityException());
            return null;
        }
    }

    public static Intent a(Context context, String str) {
        return BridgeActivity.getIntentStartBridgeActivity(context, str);
    }

    public static Intent a(Activity activity, String str) {
        return BridgeActivity.getIntentStartBridgeActivity(activity, str);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getErrPendingIntent(Context context, ConnectionResult connectionResult) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(connectionResult);
        return b(context, connectionResult.getErrorCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public int isHuaweiMobileServicesAvailable(Context context, int i) {
        Checker.checkNonNull(context, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(context, i);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void popupErrNotification(Context context, ConnectionResult connectionResult) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(connectionResult);
        showErrorNotification(context, connectionResult.getErrorCode());
    }

    public PendingIntent b(Context context, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getResolveErrorPendingIntent, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        Intent intentA = a(context, i);
        if (intentA != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentA, 67108864);
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> checkApiAccessible(HuaweiApiCallable huaweiApiCallable, HuaweiApiCallable... huaweiApiCallableArr) {
        Task<Void> task = new TaskCompletionSource().getTask();
        if (huaweiApiCallable != null) {
            try {
                a(huaweiApiCallable);
            } catch (AvailabilityException e) {
                HMSLog.i("HuaweiApiAvailabilityImpl", O.C("HuaweiApiCallable checkApi has AvailabilityException ", e.getMessage()));
            }
        }
        if (huaweiApiCallableArr != null) {
            for (HuaweiApiCallable huaweiApiCallable2 : huaweiApiCallableArr) {
                a(huaweiApiCallable2);
            }
        }
        return task;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getResolveErrorPendingIntent(Activity activity, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getResolveErrorPendingIntent, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        Intent resolveErrorIntent = getResolveErrorIntent(activity, i);
        if (resolveErrorIntent != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(activity, 0, resolveErrorIntent, 67108864);
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void showErrorNotification(Context context, int i) {
        Checker.checkNonNull(context, "context must not be null.");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter showErrorNotification, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        if (!(context instanceof Activity)) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "context not instanceof Activity");
            return;
        }
        Dialog errorDialog = getErrorDialog((Activity) context, i, 0);
        if (errorDialog == null) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "showErrorNotification errorDialog can not be null");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(errorDialog);
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Task<Void> checkApiAccessible(HuaweiApi<?> huaweiApi, HuaweiApi<?>... huaweiApiArr) {
        Task<Void> task = new TaskCompletionSource().getTask();
        if (huaweiApi != null) {
            try {
                a(huaweiApi);
            } catch (AvailabilityException e) {
                HMSLog.i("HuaweiApiAvailabilityImpl", O.C("checkApi has AvailabilityException ", e.getMessage()));
            }
        }
        if (huaweiApiArr != null) {
            for (HuaweiApi<?> huaweiApi2 : huaweiApiArr) {
                a(huaweiApi2);
            }
        }
        return task;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Intent getResolveErrorIntent(Activity activity, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getResolveErrorIntent, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        if (i != 1 && i != 2) {
            if (i != 6) {
                if (i == 9 && Util.isAvailableLibExist(activity)) {
                    return a(activity, AppSpoofResolution.class.getName());
                }
                return null;
            }
            return a(activity, BindingFailedResolution.class.getName());
        }
        return a(activity, NotInstalledHmsResolution.class.getName());
    }

    private Intent a(Activity activity, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getErrorResolutionIntent, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        if (i != 1 && i != 2) {
            if (i != 6) {
                if (i == 9 && Util.isAvailableLibExist(activity)) {
                    return BridgeActivity.getIntentStartBridgeActivity(activity, AppSpoofResolution.class.getName());
                }
                return null;
            }
            return BridgeActivity.getIntentStartBridgeActivity(activity, BindingFailedResolution.class.getName());
        }
        return BridgeActivity.getIntentStartBridgeActivity(activity, DoNothingResolution.class.getName());
    }

    public Intent a(Context context, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getResolveErrorIntent, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        if (i != 1 && i != 2) {
            if (i != 6) {
                if (i == 9 && Util.isAvailableLibExist(context)) {
                    return a(context, AppSpoofResolution.class.getName());
                }
                return null;
            }
            return a(context, BindingFailedResolution.class.getName());
        }
        return a(context, NotInstalledHmsResolution.class.getName());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void resolveError(Activity activity, int i, int i2) {
        resolveError(activity, i, i2, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity activity, int i, int i2) {
        return showErrorDialogFragment(activity, i, i2, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Dialog getErrorDialog(Activity activity, int i, int i2) {
        Checker.checkNonNull(activity, "activity must not be null.");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getErrorDialog, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        return getErrorDialog(activity, i, i2, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public PendingIntent getErrPendingIntent(Context context, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getResolveErrorPendingIntent, errorCode: ");
        sb.append(i);
        sb.append(" requestCode: ");
        sb.append(i2);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        Intent intentA = a(context, i);
        if (intentA != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i2, intentA, 67108864);
        }
        return null;
    }

    public static void a(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        Checker.checkNonNull(activity, "activity must not be null.");
        ErrorDialogFragment.newInstance(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog errorDialog = getErrorDialog(activity, i, i2, onCancelListener);
        if (errorDialog == null) {
            return false;
        }
        a(activity, errorDialog, "HuaweiMobileServicesErrorDialog", onCancelListener);
        return true;
    }

    public static Dialog a(Activity activity, int i, DialogRedirect dialogRedirect, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, NotInstalledHmsDialogHelper.getDialogThemeId(activity));
        builder.setMessage(ConnectionErrorMessages.getErrorMessage(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        builder.setPositiveButton(ConnectionErrorMessages.getErrorDialogButtonMessage(activity, i), dialogRedirect);
        String errorTitle = ConnectionErrorMessages.getErrorTitle(activity, i);
        if (errorTitle != null) {
            builder.setTitle(errorTitle);
        }
        return builder.create();
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public Dialog getErrorDialog(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Checker.checkNonNull(activity, "activity must not be null.");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter getErrorDialog, errorCode: ");
        sb.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        return a(activity, i, DialogRedirect.getInstance(activity, a(activity, i), i2), onCancelListener);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public void resolveError(Activity activity, int i, int i2, PendingIntent pendingIntent) throws IntentSender.SendIntentException {
        Checker.checkNonNull(activity, "activity must not be null.");
        if (pendingIntent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Enter resolveError, param pendingIntent is not null. and.errorCode: ");
            sb.append(i);
            HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Enter resolveError, param pendingIntent is  null. get pendingIntent from error code.and.errorCode: ");
            sb2.append(i);
            HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb2));
            pendingIntent = getResolveErrorPendingIntent(activity, i);
            if (pendingIntent == null) {
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("In resolveError, start pendingIntent.errorCode: ");
        sb3.append(i);
        HMSLog.i("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb3));
        try {
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i2, null, 0, 0, 0);
        } catch (IntentSender.SendIntentException unused) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Enter resolveError, start pendingIntent failed.errorCode: ");
            sb4.append(i);
            HMSLog.e("HuaweiApiAvailabilityImpl", StringBuilderCache.release(sb4));
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public boolean showErrorDialogFragment(Activity activity, int i, Fragment fragment, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return showErrorDialogFragment(activity, i, i2, onCancelListener);
    }
}
