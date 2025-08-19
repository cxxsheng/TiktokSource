package com.vv;

import X.C0HAY;
import X.C0HVD;
import X.C0HVX;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZS;
import X.C440770HAa;
import X.C447270HZa;
import X.C451230Hfy;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.PushConfig;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.VivoPushException;
import com.vv.VvPushAdapter;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class VvPushAdapter extends C0HVD implements C0HZS {
    public static int VV_PUSH = -1;
    public static boolean hasSendValidToken;
    public static boolean sHasRegistered;
    public final long DIALOG_SHOW_TIME_OUT;
    public final String SUCCESS;
    public volatile boolean appStatusHasChanged;
    public boolean hasShown;
    public final Handler mHandler;

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static boolean hasTryRegistered() {
        return sHasRegistered;
    }

    public static int getVvPush() {
        if (VV_PUSH == -1) {
            VV_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(VvPushAdapter.class.getName());
        }
        return VV_PUSH;
    }

    public VvPushAdapter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VvPushAdapter_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.appStatusHasChanged = false;
        this.hasShown = false;
        this.DIALOG_SHOW_TIME_OUT = 2000L;
        this.SUCCESS = "success";
    }

    private String requestNotificationInternal() {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        C0HZA.LIZIZ("VivoPush", "requestNotificationInternal");
        Application application = C0HAY.LIZ;
        try {
            IBinder iBinder = (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class), null, new Object[]{"notification"});
            if (iBinder == null) {
                c0hz3.LIZ.getClass();
                C0HZA.LJ("VivoPush", "get service failed.");
                return "notification service is null";
            }
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            iBinder.transact(1598968902, parcelObtain, parcelObtain2, 0);
            String string = parcelObtain2.readString();
            if (string != null && !string.equals("")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append("$Stub");
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredMethod("asInterface", IBinder.class), null, new Object[]{iBinder});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredMethod("requestNotificationPermission", String.class), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{application.getPackageName()});
                    return "success";
                }
                return "asInterface is null";
            }
            return "readString is null";
        } catch (NoSuchMethodException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not support device:");
            sb2.append(e.getLocalizedMessage());
            return StringBuilderCache.release(sb2);
        } catch (Throwable th) {
            C0HZA.LJFF("VivoPush", "requestNotificationInternal error ", th);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception:");
            sb3.append(th.getLocalizedMessage());
            return StringBuilderCache.release(sb3);
        }
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        try {
            PushClient.getInstance(context).turnOffPush(new IPushActionListener() { // from class: X.0HVR
                @Override // com.vivo.push.IPushActionListener
                public final void onStateChanged(int i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStateChanged() called with: i = [");
                    sb.append(i2);
                    sb.append("]");
                    C0HZA.LIZIZ("VivoPush", StringBuilderCache.release(sb));
                }
            });
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJI("VivoPush", "unregisterPush");
        } catch (Throwable unused) {
        }
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        try {
            PushClient.getInstance(context).checkManifest();
            return true;
        } catch (VivoPushException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VivoPush Errcode = ");
            sb.append(e.getCode());
            sb.append(" ");
            sb.append(e.getMessage());
            C0HZA.LJ(str, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void sendToken(Context context, String str) {
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[sendToken]hasSendValidToken:");
            sb.append(hasSendValidToken);
            C0HZA.LIZIZ("VivoPush", StringBuilderCache.release(sb));
            if (!hasSendValidToken) {
                hasSendValidToken = true;
                C0HZ3.LJIJJ().LJ(getVvPush(), context, str);
                return;
            }
            return;
        }
        C0HZ3.LJIJJ().getClass();
        if (!ToolUtils.LJJIFFI(context)) {
            return;
        }
        C0HZ3.LJIIZILJ().LJIJ(getVvPush(), 102, "0", "token is empty");
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().contains("vivo")) {
            String str2 = Build.MODEL;
            if (TextUtils.isEmpty(str2) || !str2.toLowerCase().contains("vivo")) {
                String str3 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str3) || !str3.toLowerCase().contains("vivo")) {
                    return false;
                }
            }
        }
        if (PushClient.getInstance(context.getApplicationContext()).isSupport()) {
            return true;
        }
        return false;
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        try {
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            c0hz3.LIZ.getClass();
            C0HZA.LJI("VivoPush", "registerVivoPush");
            c0hz3.LIZ.getClass();
            if (C0HZA.LIZ) {
                PushClient.getInstance(context).checkManifest();
            }
            sHasRegistered = true;
            PushClient pushClient = PushClient.getInstance(context.getApplicationContext());
            PushConfig.Builder builder = new PushConfig.Builder();
            builder.agreePrivacyStatement(true);
            pushClient.initialize(builder.build());
            PushClient.getInstance(context).turnOnPush(new C0HVX(this, i, context));
        } catch (Exception e) {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJFF("VivoPush", "error when register vv push ", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0HVD
    public boolean deleteProfileId(Context context, String str) {
        String localizedMessage;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            int iIsSupportSyncProfileInfo = PushClient.getInstance(context).isSupportSyncProfileInfo();
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[deleteProfileId]supportProfile:");
            sb.append(iIsSupportSyncProfileInfo);
            sb.append(" profileId:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LJI("VivoPush", strRelease);
            localizedMessage = null;
            if (iIsSupportSyncProfileInfo == 0) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Boolean[] boolArr = {null};
                final String[] strArr = {""};
                PushClient.getInstance(context).deleteProfileId(str, new IPushRequestCallback<Integer>() { // from class: X.0HVP
                    @Override // com.vivo.push.restructure.request.IPushRequestCallback
                    public final void onError(int i2) {
                        boolArr[0] = Boolean.FALSE;
                        C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[deleteProfileId]failed set profile id:");
                        sb2.append(i2);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c447270HZa2.getClass();
                        C0HZA.LIZIZ("VivoPush", strRelease2);
                        String[] strArr2 = strArr;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("vv error:");
                        sb3.append(i2);
                        strArr2[0] = StringBuilderCache.release(sb3);
                        countDownLatch.countDown();
                    }

                    @Override // com.vivo.push.restructure.request.IPushRequestCallback
                    public final void onSuccess(Integer num) {
                        C447270HZa c447270HZa2 = C0HZ3.LJIJJLI.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[deleteProfileId]success delete profile id:");
                        sb2.append(num);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c447270HZa2.getClass();
                        C0HZA.LIZIZ("VivoPush", strRelease2);
                        boolArr[0] = Boolean.TRUE;
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Boolean bool = boolArr[0];
                if (bool != null) {
                    if (bool.booleanValue()) {
                        i = 1;
                    } else {
                        C0HZA.LIZIZ("VivoPush", "error msg is :" + strArr[0]);
                        localizedMessage = strArr[0];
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
        onDeleteProfileIdResult(getVvPush(), jCurrentTimeMillis, i, localizedMessage);
        if (i != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // X.C0HVD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean setProfileId(android.content.Context r19, java.lang.String r20) {
        /*
            r18 = this;
            java.lang.String r4 = "VivoPush"
            java.lang.String r2 = "error msg is :"
            long r14 = java.lang.System.currentTimeMillis()
            r7 = 0
            r3 = 1
            r9 = r19
            com.vivo.push.PushClient r0 = com.vivo.push.PushClient.getInstance(r9)     // Catch: java.lang.Throwable -> L91
            int r6 = r0.isSupportSyncProfileInfo()     // Catch: java.lang.Throwable -> L91
            X.0HZ3 r0 = X.C0HZ3.LJIJJLI     // Catch: java.lang.Throwable -> L91
            X.0HZa r5 = r0.LIZ     // Catch: java.lang.Throwable -> L91
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = "[setProfileId]supportProfile:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L91
            r1.append(r6)     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = " profileId len:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L91
            r10 = r20
            int r0 = r10.length()     // Catch: java.lang.Throwable -> L91
            r1.append(r0)     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = " profileId："
            r1.append(r0)     // Catch: java.lang.Throwable -> L91
            r1.append(r10)     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L91
            r5.getClass()     // Catch: java.lang.Throwable -> L91
            X.C0HZA.LJI(r4, r0)     // Catch: java.lang.Throwable -> L91
            r0 = 0
            if (r6 != 0) goto L8f
            java.util.concurrent.CountDownLatch r12 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L91
            r12.<init>(r3)     // Catch: java.lang.Throwable -> L91
            java.lang.Boolean[] r11 = new java.lang.Boolean[r3]     // Catch: java.lang.Throwable -> L91
            r11[r7] = r0     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = ""
            java.lang.String[] r13 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L91
            X.0HAa r0 = X.C440770HAa.LIZJ()     // Catch: java.lang.Throwable -> L91
            X.0HVW r8 = new X.0HVW     // Catch: java.lang.Throwable -> L91
            r8.<init>(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L91
            r0.LIZLLL(r8)     // Catch: java.lang.Throwable -> L91
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L6a java.lang.Throwable -> L91
            r0 = 10000(0x2710, double:4.9407E-320)
            r12.await(r0, r5)     // Catch: java.lang.InterruptedException -> L6a java.lang.Throwable -> L91
            goto L6e
        L6a:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L91
        L6e:
            r0 = r11[r7]     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L98
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L7a
            r5 = 1
            goto L99
        L7a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L91
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L91
            r0 = r13[r7]     // Catch: java.lang.Throwable -> L91
            r1.append(r0)     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L91
            X.C0HZA.LIZIZ(r4, r0)     // Catch: java.lang.Throwable -> L91
            r2 = r13[r7]     // Catch: java.lang.Throwable -> L91
            r5 = 6
            goto L9a
        L8f:
            r5 = 3
            goto L99
        L91:
            r0 = move-exception
            java.lang.String r2 = r0.getLocalizedMessage()
            r5 = 5
            goto L9a
        L98:
            r5 = 4
        L99:
            r2 = 0
        L9a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "onSetProfileIdResult,resultStatus:"
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = " extra:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            X.C0HZA.LIZIZ(r4, r0)
            int r13 = getVvPush()
            r12 = r18
            r16 = r5
            r17 = r2
            r12.onSetProfileIdResult(r13, r14, r16, r17)
            if (r5 != r3) goto Lc4
            r7 = 1
        Lc4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vv.VvPushAdapter.setProfileId(android.content.Context, java.lang.String):boolean");
    }

    public void onUserClickResult(final String str, final boolean z, final RequestResultCallback requestResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on request vv notification permission result,report click event,hasAgree:");
        sb.append(z);
        C0HZA.LJI("VivoPush", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HP8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogClickResult(str, "vv", VvPushAdapter.getVvPush(), 0, z, "", ToolUtils.LIZLLL(C0HAY.LIZ), null);
                    RequestResultCallback requestResultCallback2 = requestResultCallback;
                    if (requestResultCallback2 != null) {
                        if (z) {
                            requestResultCallback2.onUserAgree(true);
                        } else {
                            requestResultCallback2.onUserReject();
                        }
                    }
                } catch (Throwable th) {
                    C0HZA.LJFF("VivoPush", "onUserClickResult error ", th);
                }
            }
        });
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
        try {
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAlias alias = ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LJI("VivoPush", strRelease);
            PushClient.getInstance(context).bindAlias(str, new IPushActionListener() { // from class: X.0HVQ
                @Override // com.vivo.push.IPushActionListener
                public final void onStateChanged(int i2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onStateChanged() called with: i = [");
                    sb2.append(i2);
                    sb2.append("]");
                    C0HZA.LIZIZ("VivoPush", StringBuilderCache.release(sb2));
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void setComponentStatus(Context context, Class cls, boolean z) {
        int i;
        ComponentName componentName = new ComponentName(context, (Class<?>) cls);
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set ");
        sb.append(cls.getName());
        sb.append(" to:");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("VivoPush", strRelease);
        PackageManager packageManager = context.getPackageManager();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        try {
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0HVD
    public synchronized boolean requestNotificationPermission(final String str, final int i, View view, boolean z, final RequestResultCallback requestResultCallback) {
        C0HZ3.LJIJJLI.LIZ.getClass();
        C0HZA.LIZIZ("VivoPush", "[requestNotificationPermission]");
        if (i != getVvPush()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid push_type:");
            sb.append(i);
            C0HZA.LJ("VivoPush", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid push_type:");
            sb2.append(i);
            onGuideRequestResult(str, i, "vv", false, StringBuilderCache.release(sb2), requestResultCallback);
            return false;
        }
        final Application application = C0HAY.LIZ;
        if (ToolUtils.LIZLLL(application) == 1) {
            C0HZA.LJ("VivoPush", "cur notification are enabled,needn't request");
            onGuideRequestResult(str, i, "vv", false, "cur notification are enabled,needn't request", requestResultCallback);
            return false;
        }
        if (ActivityLifecycleObserver.getIns().getTopActivity() == null) {
            C0HZA.LJ("VivoPush", "can't requestNotificationPermission on vv device because topActivity is null");
            onGuideRequestResult(str, i, "vv", false, "topActivity is null,app is not in the foreground!", requestResultCallback);
            return false;
        }
        if (this.hasShown) {
            C0HZA.LJ("VivoPush", "can't requestNotificationPermission because cur has showing");
            return false;
        }
        this.hasShown = true;
        this.appStatusHasChanged = false;
        this.hasCallbackShowResult = false;
        C451230Hfy.LIZ().addObserver(new Observer() { // from class: X.0HVO
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("app status changed,isInBackGround:");
                sb3.append(zBooleanValue);
                sb3.append(" appStatusHasChange：");
                sb3.append(this.e.appStatusHasChanged);
                C0HZA.LIZIZ("VivoPush", StringBuilderCache.release(sb3));
                if (zBooleanValue) {
                    this.e.appStatusHasChanged = true;
                    VvPushAdapter vvPushAdapter = this.e;
                    if (vvPushAdapter.hasShown) {
                        vvPushAdapter.onGuideRequestResult(str, i, "vv", true, "success", requestResultCallback);
                        return;
                    }
                    return;
                }
                if (!this.e.appStatusHasChanged) {
                    return;
                }
                if (ToolUtils.LIZLLL(application) == 1) {
                    this.e.onUserClickResult(str, true, requestResultCallback);
                } else {
                    this.e.onUserClickResult(str, false, requestResultCallback);
                }
                C451230Hfy.LIZ().deleteObserver(this);
            }
        });
        String strRequestNotificationInternal = requestNotificationInternal();
        if (!TextUtils.equals(strRequestNotificationInternal, "success")) {
            onGuideRequestResult(str, i, "vv", false, strRequestNotificationInternal, requestResultCallback);
            this.hasShown = false;
        } else {
            C0HZA.LIZIZ("VivoPush", "backup detect dialog show result after 2000");
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("backup detect dialog show result now, hasShown:");
                    sb3.append(this.d.hasShown);
                    sb3.append(" appStatusHasChanged:");
                    sb3.append(this.d.appStatusHasChanged);
                    C0HZA.LIZIZ("VivoPush", StringBuilderCache.release(sb3));
                    VvPushAdapter vvPushAdapter = this.d;
                    if (vvPushAdapter.hasShown) {
                        if (vvPushAdapter.appStatusHasChanged) {
                            this.d.onGuideRequestResult(str, i, "vv", true, "success", requestResultCallback);
                        } else {
                            this.d.onGuideRequestResult(str, i, "vv", false, "time out", requestResultCallback);
                        }
                    }
                    this.d.hasShown = false;
                }
            }, 2000L);
        }
        return TextUtils.equals(strRequestNotificationInternal, "success");
    }
}
