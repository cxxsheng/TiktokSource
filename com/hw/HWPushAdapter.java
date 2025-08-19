package com.hw;

import X.C0HAY;
import X.C0HP0;
import X.C0HTK;
import X.C0HVD;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZS;
import X.C440770HAa;
import X.C444620HOv;
import X.C444640HOx;
import X.C447270HZa;
import X.C447750HaM;
import X.C447830HaU;
import X.C452220HhZ;
import X.RunnableC454530HlI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialog;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.third.PushChannelHelper;
import com.huawei.GetTokenAndUploadRunnable;
import com.huawei.HMSUtils;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsProfile;
import com.huawei.hms.utils.Util;
import com.hw.HWPushAdapter;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class HWPushAdapter extends C0HVD implements C0HZS {
    public static int HW_PUSH = -1;
    public volatile boolean appStatusHasChanged;
    public int dialogRequestPushType = -1;
    public boolean hasShown;

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getHwPush() {
        if (HW_PUSH == -1) {
            HW_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(HWPushAdapter.class.getName());
        }
        return HW_PUSH;
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(final Context context, int i) {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HVC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(context, LocalSettings.class);
                if (localSettings.LLLFZ() == 0) {
                    C0HZA.LJI("HWPush", "update LastHwDialogShowTime to cur time because app first launch");
                    localSettings.LLLLIILLL(System.currentTimeMillis());
                }
            }
        });
        return HMSUtils.isHMSAvailable(context);
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        boolean z;
        if (TextUtils.isEmpty(Util.getAppId(context))) {
            C0HZA.LIZIZ(str, "HWPush. You need to declare metadata \"com.huawei.hms.client.appid \" in AndroidManifest.xml");
            z = false;
        } else {
            z = true;
        }
        C444620HOv c444620HOv = new C444620HOv("com.huawei.MessageService");
        c444620HOv.LIZ.LIZJ = context.getPackageName();
        c444620HOv.LIZ(new C0HP0(Collections.singletonList("com.huawei.push.action.MESSAGING_EVENT")));
        return C444640HOx.LIZLLL(context, str, "HWPush", Collections.singletonList(c444620HOv.LIZ)) & z;
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        String str;
        if (context != null) {
            if (i != getHwPush()) {
                str = "register channel error";
            } else {
                C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
                c0hz3.LIZ.getClass();
                if (C0HZA.LIZ) {
                    c0hz3.LIZ.getClass();
                    C0HZA.LIZIZ("HWPush", "registerHWPush");
                }
                ThreadPlus.submitRunnable(new GetTokenAndUploadRunnable(context));
                return;
            }
        } else {
            str = "context is null";
        }
        C0HZ3.LJIIZILJ().LJIJ(i, 101, "0", str);
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        String str;
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        if (C0HZA.LIZ) {
            c0hz3.LIZ.getClass();
            C0HZA.LIZIZ("HWPush", "unregisterPush");
        }
        if (!DeviceUtils.isEmui()) {
            return;
        }
        try {
            C0HZ3.LJIJJ().getClass();
            C447830HaU c447830HaULIZIZ = C447750HaM.LIZIZ(i, context);
            if (c447830HaULIZIZ == null) {
                str = null;
            } else {
                str = c447830HaULIZIZ.LIZLLL;
            }
            if (!TextUtils.isEmpty(str)) {
                HmsInstanceId.getInstance(context).deleteToken(Util.getAppId(context), "HCM");
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // X.C0HVD
    public boolean deleteProfileId(Context context, String str) {
        String localizedMessage;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            boolean zIsSupportProfile = HmsProfile.getInstance(context).isSupportProfile();
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[deleteProfileId]supportProfile:");
            sb.append(zIsSupportProfile);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LIZIZ("HWPush", strRelease);
            localizedMessage = null;
            if (zIsSupportProfile) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cur device support profile id,delete profile id,profileId is ");
                sb2.append(str);
                C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Task[] taskArr = {null};
                HmsProfile.getInstance(context).deleteProfile(str).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: X.0HVB
                    @Override // com.huawei.hmf.tasks.OnCompleteListener
                    public final void onComplete(Task<Void> task) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onComplete delete profile id,task is :");
                        sb3.append(task.isSuccessful());
                        C0HZA.LJI("HWPush", StringBuilderCache.release(sb3));
                        taskArr[0] = task;
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Task task = taskArr[0];
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("finished delete profile id,task is :");
                sb3.append(task);
                C0HZA.LJI("HWPush", StringBuilderCache.release(sb3));
                if (task != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("finished delete profile id,success:");
                    sb4.append(task.isSuccessful());
                    C0HZA.LJI("HWPush", StringBuilderCache.release(sb4));
                    if (task.isSuccessful()) {
                        i = 1;
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("delete profile id error msg is :");
                        sb5.append(task.getException().getLocalizedMessage());
                        C0HZA.LJI("HWPush", StringBuilderCache.release(sb5));
                        localizedMessage = task.getException().getLocalizedMessage();
                        i = 6;
                    }
                } else {
                    i = 4;
                }
            } else {
                i = 3;
            }
        } catch (Throwable th) {
            localizedMessage = th.getLocalizedMessage();
            i = 5;
        }
        onDeleteProfileIdResult(getHwPush(), jCurrentTimeMillis, i, localizedMessage);
        if (i != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0HVD
    public boolean setProfileId(Context context, String str) {
        String localizedMessage;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            i = 2;
            localizedMessage = null;
            if (!TextUtils.isEmpty(str)) {
                if (HmsProfile.getInstance(context).isSupportProfile()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cur device support profile id,set profile id,profileId is ");
                    sb.append(str);
                    C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final Task[] taskArr = {null};
                    HmsProfile.getInstance(context).addProfile(2, str).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: X.0HVA
                        @Override // com.huawei.hmf.tasks.OnCompleteListener
                        public final void onComplete(Task<Void> task) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onComplete add profile id,task is :");
                            sb2.append(task.isSuccessful());
                            C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                            taskArr[0] = task;
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    Task task = taskArr[0];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("finished add profile id,task is :");
                    sb2.append(task);
                    C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                    if (task != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("finished add profile id,success:");
                        sb3.append(task.isSuccessful());
                        C0HZA.LJI("HWPush", StringBuilderCache.release(sb3));
                        if (task.isSuccessful()) {
                            i = 1;
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("error msg is :");
                            sb4.append(task.getException().getLocalizedMessage());
                            C0HZA.LJI("HWPush", StringBuilderCache.release(sb4));
                            localizedMessage = task.getException().getLocalizedMessage();
                            i = 6;
                        }
                    } else {
                        i = 4;
                    }
                } else {
                    C0HZA.LJI("HWPush", "cur device not support profile id set,can't set profile id");
                    i = 3;
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("error when trySetProfileId:");
            sb5.append(th.getLocalizedMessage());
            C0HZA.LJ("HWPush", StringBuilderCache.release(sb5));
            localizedMessage = th.getLocalizedMessage();
            i = 5;
        }
        onSetProfileIdResult(getHwPush(), jCurrentTimeMillis, i, localizedMessage);
        if (i != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
        if (context != null && i == getHwPush()) {
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            c0hz3.LIZ.getClass();
            if (C0HZA.LIZ) {
                c0hz3.LIZ.getClass();
                C0HZA.LIZIZ("HWPush", "setAlias");
            }
        }
    }

    @Override // X.C0HVD
    public void onActivityResult(int i, int i2, Intent intent) {
        int i3;
        if (i == 61520 || i == 61521) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on request hw notification permission result,resultCode is ");
            sb.append(i2);
            C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
            boolean z = true;
            if (i == 61521) {
                if ((PushServiceManager.get().getIPermissionBootExternalService().getCustomSysDialogConfig(C0HAY.LIZ).LJIILIIL & 2) != 2) {
                    return;
                }
                PushServiceManager.get().getIPermissionBootExternalService().dismissCustomDialog();
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (i2 != -1) {
                z = false;
            }
            onUserClickResult(z, i3, i, this.mRequestResultCallback);
        }
    }

    public void onUserClickResult(final boolean z, final int i, int i2, final RequestResultCallback requestResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUserClickResult]on request hw notification permission result,report click event,hasAgree:");
        sb.append(z);
        sb.append(" sysAlertStyle:");
        sb.append(i);
        C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HOz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onUserClickResultInternal]hasCallbackClickResult:");
                sb2.append(this.d.hasCallbackClickResult);
                C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                HWPushAdapter hWPushAdapter = this.d;
                if (hWPushAdapter.hasCallbackClickResult) {
                    return;
                }
                hWPushAdapter.hasCallbackClickResult = true;
                try {
                    PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogClickResult(this.d.mCurScenes, "hw", HWPushAdapter.getHwPush(), i, z, "", ToolUtils.LIZLLL(C0HAY.LIZ), null);
                    RequestResultCallback requestResultCallback2 = requestResultCallback;
                    if (requestResultCallback2 != null) {
                        if (z) {
                            requestResultCallback2.onUserAgree(true);
                        } else {
                            requestResultCallback2.onUserReject();
                        }
                    }
                } catch (Throwable th) {
                    C0HZA.LJFF("HWPush", "onUserClickResult error ", th);
                }
            }
        });
    }

    @Override // X.C0HVD
    public boolean requestNotificationPermission(final String str, final int i, View view, boolean z, final RequestResultCallback requestResultCallback) {
        final Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity == null) {
            C0HZA.LJ("HWPush", "can't requestNotificationPermission on hw device because topActivity is null");
            onGuideRequestResult(str, i, "hw", false, "topActivity is null,app is not in the foreground!", requestResultCallback);
            return false;
        }
        if (this.hasShown) {
            C0HZA.LJ("HWPush", "can't requestNotificationPermission because cur has showing");
            onGuideRequestResult(str, i, "hw", false, "cur has showing", requestResultCallback);
            return false;
        }
        this.hasShown = true;
        this.hasCallbackShowResult = false;
        this.hasCallbackClickResult = false;
        this.dialogRequestPushType = i;
        if (view != null) {
            Context applicationContext = topActivity.getApplicationContext();
            String strAllowHwCustomSysAlertDialog = PushServiceManager.get().getIPermissionBootExternalService().allowHwCustomSysAlertDialog(applicationContext);
            if (TextUtils.equals(strAllowHwCustomSysAlertDialog, ProfileManager.VERSION)) {
                LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(applicationContext, LocalSettings.class);
                if (localSettings.LLLFZ() == 0) {
                    C0HZA.LJIIIZ("HWPush", "can't requestNotificationPermission because LastHwDialogShowTime is 0");
                    localSettings.LLLLIILLL(System.currentTimeMillis());
                    this.hasShown = false;
                    onGuideRequestResult(str, i, "hw", false, "lastHwDialogShowTime is null", 1, requestResultCallback);
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - localSettings.LLLFZ();
                C452220HhZ customSysDialogConfig = PushServiceManager.get().getIPermissionBootExternalService().getCustomSysDialogConfig(applicationContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minHmsDialogIntervalInSecond:");
                sb.append(customSysDialogConfig.LIZJ);
                sb.append(" actualInterval:");
                sb.append(jCurrentTimeMillis);
                C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
                if (jCurrentTimeMillis < customSysDialogConfig.LIZJ * 1000) {
                    C0HZA.LJIIIZ("HWPush", "can't requestNotificationPermission because frequency control");
                    this.hasShown = false;
                    onGuideRequestResult(str, i, "hw", false, "custom dialog frequency control", 1, requestResultCallback);
                    return false;
                }
                boolean zShowCustomSysDialog = PushServiceManager.get().getIPermissionBootExternalService().showCustomSysDialog(topActivity, view, z, new IOriginSysDialog() { // from class: com.hw.HWPushAdapter.2
                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public void onUserReject() {
                        C0HZA.LJI("HWPush", "[onUserReject]");
                        HWPushAdapter hWPushAdapter = HWPushAdapter.this;
                        hWPushAdapter.onUserClickResult(false, 1, 0, hWPushAdapter.mRequestResultCallback);
                    }

                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public void onUserAgree(boolean z2) {
                        C0HZA.LJI("HWPush", "[onUserAgree]");
                        HWPushAdapter hWPushAdapter = HWPushAdapter.this;
                        hWPushAdapter.onUserClickResult(true, 1, 0, hWPushAdapter.mRequestResultCallback);
                    }

                    @Override // com.bytedance.android.service.manager.permission.boot.IOriginSysDialog
                    public void showOriginSysDialog(Activity activity, IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback) {
                        C0HZA.LJI("HWPush", "showOriginSysDialog");
                        HWPushAdapter.this.requestNotificationPermissionInternal(str, i, topActivity, requestResultCallback, 1, iOriginSysDialogShowResultCallback);
                    }

                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public void onRequestResult(boolean z2, String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onRequestResult]result:");
                        sb2.append(z2);
                        sb2.append(" msg:");
                        sb2.append(str2);
                        C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                        if (!z2) {
                            HWPushAdapter hWPushAdapter = HWPushAdapter.this;
                            String str3 = str;
                            int i2 = i;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("customViewDialog show failed:");
                            sb3.append(str2);
                            hWPushAdapter.onGuideRequestResult(str3, i2, "hw", false, StringBuilderCache.release(sb3), 1, requestResultCallback);
                            HWPushAdapter.this.hasShown = false;
                        }
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showCustomSysDialogResult:");
                sb2.append(zShowCustomSysDialog);
                C0HZA.LJI("HWPush", StringBuilderCache.release(sb2));
                if (zShowCustomSysDialog) {
                    return true;
                }
                this.hasShown = false;
                onGuideRequestResult(str, i, "hw", false, "custom dialog service return false", 1, requestResultCallback);
                return false;
            }
            this.hasShown = false;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enable custom dialog is false-");
            sb3.append(strAllowHwCustomSysAlertDialog);
            onGuideRequestResult(str, i, "hw", false, StringBuilderCache.release(sb3), 1, requestResultCallback);
            return false;
        }
        requestNotificationPermissionInternal(str, i, topActivity, requestResultCallback, 0, null);
        return true;
    }

    public void requestNotificationPermissionInternal(String str, int i, Activity activity, RequestResultCallback requestResultCallback, int i2, IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback) {
        C440770HAa.LIZJ().LIZLLL(new RunnableC454530HlI(this, activity, requestResultCallback, str, iOriginSysDialogShowResultCallback, i2, i));
    }
}
