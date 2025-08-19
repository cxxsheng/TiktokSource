package com.bytedance.push.third;

import X.C0HAY;
import X.C0HVD;
import X.C0HW1;
import X.C0HZ5;
import X.C0HZA;
import X.C0HZB;
import X.C0HZS;
import X.C452220HhZ;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;

/* loaded from: classes3.dex */
public final class PushChannelHelper extends C0HZ5 {
    public static volatile PushChannelHelper LIZLLL;
    public C0HVD LIZJ;

    public PushChannelHelper(Context context) {
        C0HAY.LIZ((Application) context.getApplicationContext());
    }

    public static PushChannelHelper LJIIJJI(Context context) {
        if (LIZLLL == null) {
            synchronized (PushChannelHelper.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PushChannelHelper(context);
                }
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean LJIIL(final String str, final View view, final boolean z, final RequestResultCallback requestResultCallback) {
        C0HZS c0hzsLIZIZ;
        C0HZA.LIZIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]");
        final Application application = C0HAY.LIZ;
        if (ToolUtils.LIZLLL(application) == 1) {
            C0HZA.LJIIIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]return false because notification is enabled status");
            return false;
        }
        C0HZS c0hzsLIZIZ2 = LJIIJJI(application).LIZIZ(10);
        if (c0hzsLIZIZ2 != 0 && c0hzsLIZIZ2.isPushAvailable(application, 10) && (c0hzsLIZIZ2 instanceof C0HVD)) {
            try {
                C0HZA.LIZIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]use opPushAdapter");
                C0HVD c0hvd = (C0HVD) c0hzsLIZIZ2;
                this.LIZJ = c0hvd;
                return c0hvd.requestNotificationPermission(str, 10, view, z, requestResultCallback);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushChannelHelper", "requestNotificationPermissionBySysAlert", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestNotificationPermission error");
                sb.append(Log.getStackTraceString(th));
                C0HZA.LJ("PushChannelHelper", StringBuilderCache.release(sb));
            }
        } else {
            String str2 = Build.MANUFACTURER;
            if (str2.equalsIgnoreCase("honor")) {
                C0HZB.LIZIZ().getClass();
                boolean zLJJJJ = C0HZB.LIZLLL().LJJJJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[requestNotificationPermissionBySysAlert]enableHonorBusinessNotificationDialog:");
                sb2.append(zLJJJJ);
                C0HZA.LIZIZ("PushChannelHelper", StringBuilderCache.release(sb2));
                C0HZS c0hzsLIZIZ3 = LJIIJJI(application).LIZIZ(22);
                if (zLJJJJ && c0hzsLIZIZ3 != 0 && c0hzsLIZIZ3.isPushAvailable(application, 22) && (c0hzsLIZIZ3 instanceof C0HVD)) {
                    try {
                        C0HZA.LIZIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]use honorPushAdapter");
                        C0HVD c0hvd2 = (C0HVD) c0hzsLIZIZ3;
                        this.LIZJ = c0hvd2;
                        if (c0hvd2.requestNotificationPermission(str, 22, view, z, new RequestResultCallback() { // from class: X.0HVp
                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onUserReject() {
                                C0HZA.LIZIZ("PushChannelHelper", "[HonorPushAdapter-onUserReject]");
                                RequestResultCallback requestResultCallback2 = requestResultCallback;
                                if (requestResultCallback2 != null) {
                                    requestResultCallback2.onUserReject();
                                }
                            }

                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onUserAgree(boolean z2) {
                                C0HZA.LIZIZ("PushChannelHelper", "[HonorPushAdapter-onUserAgree]");
                                RequestResultCallback requestResultCallback2 = requestResultCallback;
                                if (requestResultCallback2 != null) {
                                    requestResultCallback2.onUserAgree(z2);
                                }
                            }

                            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                            public final void onRequestResult(boolean z2, String str3) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[HonorPushAdapter-onRequestResult]result:");
                                sb3.append(z2);
                                sb3.append(" msg:");
                                sb3.append(str3);
                                C0HZA.LIZIZ("PushChannelHelper", StringBuilderCache.release(sb3));
                                if (!z2) {
                                    this.LJFF.LJIIJ(str, application, requestResultCallback, z, view);
                                    return;
                                }
                                RequestResultCallback requestResultCallback2 = requestResultCallback;
                                if (requestResultCallback2 == null) {
                                    return;
                                }
                                requestResultCallback2.onRequestResult(true, str3);
                            }
                        })) {
                            return true;
                        }
                        C0HZA.LIZIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]honor dialog request failed,backUpTryHwDialog");
                        return LJIIJ(str, application, requestResultCallback, z, view);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.pus.thi2.PushChannelHelper", "requestNotificationPermissionBySysAlert", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("requestNotificationPermission error");
                        sb3.append(Log.getStackTraceString(th2));
                        C0HZA.LJ("PushChannelHelper", StringBuilderCache.release(sb3));
                    }
                }
                return LJIIJ(str, application, requestResultCallback, z, view);
            }
            if (str2.equalsIgnoreCase("huawei") && (c0hzsLIZIZ = LJIIJJI(application).LIZIZ(7)) != 0 && c0hzsLIZIZ.isPushAvailable(application, 7) && (c0hzsLIZIZ instanceof C0HVD)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[requestNotificationPermissionBySysAlert]hwPushAdapter available,deviceManufacturer:");
                sb4.append(str2);
                C0HZA.LJI("PushChannelHelper", StringBuilderCache.release(sb4));
                C0HVD c0hvd3 = (C0HVD) c0hzsLIZIZ;
                this.LIZJ = c0hvd3;
                return c0hvd3.requestNotificationPermission(str, 7, view, z, requestResultCallback);
            }
            C0HZS c0hzsLIZIZ4 = LJIIJJI(application).LIZIZ(11);
            if (c0hzsLIZIZ4 != 0 && c0hzsLIZIZ4.isPushAvailable(application, 11) && (c0hzsLIZIZ4 instanceof C0HVD)) {
                C0HZA.LIZIZ("PushChannelHelper", "[requestNotificationPermissionBySysAlert]use vvPushAdapter");
                C0HVD c0hvd4 = (C0HVD) c0hzsLIZIZ4;
                this.LIZJ = c0hvd4;
                return c0hvd4.requestNotificationPermission(str, 11, view, z, requestResultCallback);
            }
            C0HZA.LJIIIZ("PushChannelHelper", "requestNotificationPermission is not support on cur device");
            if (requestResultCallback != null) {
                requestResultCallback.onRequestResult(false, "requestNotificationPermission is not support on cur device");
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ(String str, Context context, RequestResultCallback requestResultCallback, boolean z, View view) {
        C0HZB.LIZIZ().getClass();
        C452220HhZ c452220HhZLJLJJLL = C0HZB.LIZLLL().LJLJJLL();
        C0HZB.LIZIZ().getClass();
        LocalSettings localSettingsLIZJ = C0HZB.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[backUpTryHwDialog]customSysDialogConfig:");
        sb.append(C0HW1.LIZIZ(c452220HhZLJLJJLL));
        C0HZA.LJI("PushChannelHelper", StringBuilderCache.release(sb));
        if (c452220HhZLJLJJLL.LIZ) {
            String strIsRiskDevice = PushServiceManager.get().getIAllianceService().isRiskDevice(context, c452220HhZLJLJJLL.LJIIZILJ);
            if (!TextUtils.equals(strIsRiskDevice, "0")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[backUpTryHwDialog]not show hms dialog because rs:");
                sb2.append(strIsRiskDevice);
                C0HZA.LJIIIZ("PushChannelHelper", StringBuilderCache.release(sb2));
                if (requestResultCallback != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("not show hms dialog because rs:");
                    sb3.append(strIsRiskDevice);
                    requestResultCallback.onRequestResult(false, StringBuilderCache.release(sb3));
                }
                return false;
            }
            if (c452220HhZLJLJJLL.LIZIZ > 0) {
                long jLLLI = localSettingsLIZJ.LLLI();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - jLLLI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[backUpTryHwDialog]lastHmsNotificationDialogTime:");
                sb4.append(jLLLI);
                sb4.append(" actualInterval:");
                sb4.append(j);
                C0HZA.LJI("PushChannelHelper", StringBuilderCache.release(sb4));
                if (j < c452220HhZLJLJJLL.LIZIZ * 1000) {
                    C0HZA.LJIIIZ("PushChannelHelper", "[backUpTryHwDialog]not show hms dialog because frequency");
                    if (requestResultCallback != null) {
                        requestResultCallback.onRequestResult(false, "not show hms dialog because frequency");
                    }
                    return false;
                }
                localSettingsLIZJ.LJJIII(jCurrentTimeMillis);
            }
            C0HZS c0hzsLIZIZ = LJIIJJI(context).LIZIZ(7);
            if (c0hzsLIZIZ != 0 && c0hzsLIZIZ.isPushAvailable(context, 7) && (c0hzsLIZIZ instanceof C0HVD)) {
                C0HVD c0hvd = (C0HVD) c0hzsLIZIZ;
                this.LIZJ = c0hvd;
                return c0hvd.requestNotificationPermission(str, 7, view, z, requestResultCallback);
            }
            C0HZA.LJIIIZ("PushChannelHelper", "[backUpTryHwDialog]can't show hms dialog because cur device not support");
        }
        if (requestResultCallback != null) {
            requestResultCallback.onRequestResult(false, "requestNotificationPermission is not support on cur device");
        }
        return false;
    }
}
