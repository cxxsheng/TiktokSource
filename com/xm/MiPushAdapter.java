package com.xm;

import X.C0HAY;
import X.C0HP0;
import X.C0HTK;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZS;
import X.C444620HOv;
import X.C444630HOw;
import X.C444640HOx;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.MiPushSettings;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.mipush.sdk.Logger;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.service.receivers.MIPushMessageHandler;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class MiPushAdapter implements C0HZS {
    public static int MI_PUSH = -1;

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        return true;
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getMiPush() {
        if (MI_PUSH == -1) {
            MI_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(MiPushAdapter.class.getName());
        }
        return MI_PUSH;
    }

    private void doUpgradeMiPush(Context context) {
        MiPushSettings miPushSettings = (MiPushSettings) C0HTK.LIZ(context, MiPushSettings.class);
        if (!miPushSettings.hasUpgradeTo3616()) {
            miPushSettings.setUpgradeTo3616(true);
            KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0).edit().clear().commit();
            KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit().clear().commit();
            KevaSpAopHook.getSharedPreferences(context, "mipush", 0).edit().clear().commit();
            KevaSpAopHook.getSharedPreferences(context, "XMPushServiceConfig", 0).edit().clear().commit();
        }
    }

    public boolean requestRemoveVoipNotification(Context context, int i) {
        MiPushClient.removeWindow(context);
        return true;
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        if (context != null && i == getMiPush()) {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJI(MIPushMessageHandler.TAG, "unregisterMiPush");
            try {
                MiPushClient.pausePush(context.getApplicationContext(), null);
                MiPushClient.unregisterPush(context.getApplicationContext());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        String str = null;
        if (context != null) {
            if (i != getMiPush()) {
                if (i != getMiPush()) {
                    str = "channel register failed";
                }
            } else {
                C0HZ3.LJIJJLI.LIZ.getClass();
                C0HZA.LJI(MIPushMessageHandler.TAG, "registerMiPush");
                String strLJIIIIZZ = ToolUtils.LJIIIIZZ(context);
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    if (strLJIIIIZZ.endsWith(":smp")) {
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.MIPushMessageHandler", false);
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.WidgetProviderMIPushMessageHandler", false);
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.SmpMIPushMessageHandler", true);
                    } else if (strLJIIIIZZ.endsWith(":widgetProvider")) {
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.MIPushMessageHandler", false);
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.SmpMIPushMessageHandler", false);
                        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.WidgetProviderMIPushMessageHandler", true);
                    }
                }
                try {
                    Pair<String, String> pairLIZIZ = C0HZ3.LJIJJ().LIZIZ(getMiPush());
                    if (pairLIZIZ == null) {
                        C0HZ3.LJIIZILJ().LJIJ(i, 106, "0", "configuration is null");
                        return;
                    }
                    doUpgradeMiPush(context);
                    MiPushClient.registerPush(context, (String) pairLIZIZ.first, (String) pairLIZIZ.second);
                    MiPushClient.resumePush(context.getApplicationContext(), null);
                    Logger.setLogger(context, new LoggerInterface() { // from class: X.0HV9
                        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
                        public final void setTag(String str2) {
                        }

                        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
                        public final void log(String str2) {
                            C0HZ3.LJIJJLI.LIZ.getClass();
                            C0HZA.LJI(MIPushMessageHandler.TAG, str2);
                        }

                        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
                        public final void log(String str2, Throwable th) {
                            C0HZ3.LJIJJLI.LIZ.getClass();
                            C0HZA.LJII(MIPushMessageHandler.TAG, str2, th);
                        }
                    });
                    return;
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
        } else {
            str = "context is null";
        }
        C0HZ3.LJIIZILJ().LJIJ(i, 101, "0", str);
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        boolean z;
        Pair<String, String> pairLIZIZ = C0HZ3.LJIJJ().LIZIZ(getMiPush());
        boolean z2 = true;
        if (pairLIZIZ != null && !TextUtils.isEmpty((CharSequence) pairLIZIZ.first) && !TextUtils.isEmpty((CharSequence) pairLIZIZ.second)) {
            z = true;
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJ(str, "Mipush key configuration error, missing key configuration");
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".permission.MIPUSH_RECEIVE");
        boolean zLIZIZ = z & C444640HOx.LIZIZ(context, str, MIPushMessageHandler.TAG, Arrays.asList("android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.VIBRATE", StringBuilderCache.release(sb)));
        C444620HOv c444620HOv = new C444620HOv("com.xiaomi.push.service.XMPushService");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getPackageName());
        sb2.append(":pushservice");
        String strRelease = StringBuilderCache.release(sb2);
        C444630HOw c444630HOw = c444620HOv.LIZ;
        c444630HOw.LIZJ = strRelease;
        C444620HOv c444620HOv2 = new C444620HOv("com.xiaomi.push.service.XMJobService");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(context.getPackageName());
        sb3.append(":pushservice");
        String strRelease2 = StringBuilderCache.release(sb3);
        C444630HOw c444630HOw2 = c444620HOv2.LIZ;
        c444630HOw2.LIZJ = strRelease2;
        c444630HOw2.LIZLLL = "android.permission.BIND_JOB_SERVICE";
        C444620HOv c444620HOv3 = new C444620HOv("com.xiaomi.mipush.sdk.PushMessageHandler");
        String packageName = context.getPackageName();
        C444630HOw c444630HOw3 = c444620HOv3.LIZ;
        c444630HOw3.LIZJ = packageName;
        C444620HOv c444620HOv4 = new C444620HOv("com.xiaomi.mipush.sdk.MessageHandleService");
        String packageName2 = context.getPackageName();
        C444630HOw c444630HOw4 = c444620HOv4.LIZ;
        c444630HOw4.LIZJ = packageName2;
        boolean zLIZLLL = C444640HOx.LIZLLL(context, str, "MiPush Error", Arrays.asList(c444630HOw, c444630HOw2, c444630HOw3, c444630HOw4));
        C444620HOv c444620HOv5 = new C444620HOv("com.xiaomi.push.service.receivers.PingReceiver");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(context.getPackageName());
        sb4.append(":pushservice");
        c444620HOv5.LIZ.LIZJ = StringBuilderCache.release(sb4);
        c444620HOv5.LIZ(new C0HP0(Arrays.asList("com.xiaomi.push.PING_TIMER")));
        C444620HOv c444620HOv6 = new C444620HOv("com.xiaomi.push.service.receivers.MIPushMessageHandler");
        c444620HOv6.LIZ.LIZJ = context.getPackageName();
        c444620HOv6.LIZ(new C0HP0(Arrays.asList("com.xiaomi.mipush.RECEIVE_MESSAGE")));
        c444620HOv6.LIZ(new C0HP0(Arrays.asList("com.xiaomi.mipush.MESSAGE_ARRIVED")));
        c444620HOv6.LIZ(new C0HP0(Arrays.asList("com.xiaomi.mipush.ERROR")));
        if (!C444640HOx.LIZJ(context, str, "MiPush Error", Arrays.asList(c444620HOv5.LIZ, c444620HOv6.LIZ)) || !zLIZLLL) {
            z2 = false;
        }
        return zLIZIZ & z2;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
        if (context != null && i == getMiPush()) {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJI(MIPushMessageHandler.TAG, "setAlias");
            try {
                List<String> allAlias = MiPushClient.getAllAlias(context);
                if (allAlias != null) {
                    for (String str2 : allAlias) {
                        if (!TextUtils.isEmpty(str2) && !str2.equals(str)) {
                            MiPushClient.unsetAlias(context, str2, null);
                        }
                    }
                }
            } catch (Exception unused) {
            }
            try {
                MiPushClient.setAlias(context, str, null);
            } catch (Exception e) {
                C0HZ3.LJIIZILJ().LJIJ(i, 105, "0", Log.getStackTraceString(e));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
