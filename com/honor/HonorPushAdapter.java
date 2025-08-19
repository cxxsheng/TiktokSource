package com.honor;

import X.C0HAY;
import X.C0HP0;
import X.C0HVD;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZS;
import X.C440770HAa;
import X.C444610HOu;
import X.C444620HOv;
import X.C444640HOx;
import X.RunnableC444550HOo;
import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.honor.HonorPushAdapter;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.a;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HonorPushAdapter extends C0HVD implements C0HZS {
    public static int HONOR_PUSH = -1;
    public boolean hasShowing;

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getHonorPush() {
        if (HONOR_PUSH == -1) {
            HONOR_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(HonorPushAdapter.class.getName());
        }
        return HONOR_PUSH;
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HOm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    HonorPushClient.getInstance().deletePushToken(new HonorPushCallback<Void>() { // from class: X.0HOn
                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public final void onSuccess(Void r3) {
                            C0HZA.LIZIZ("HonorUnRegister", "honor unregister success");
                        }

                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public final void onFailure(int i2, String str) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("honor unregister failed,errorCode:errorCode");
                            sb.append(i2);
                            sb.append(" errorString:");
                            sb.append(str);
                            C0HZA.LJ("HonorUnRegister", StringBuilderCache.release(sb));
                        }
                    });
                    C0HZA.LIZIZ("HonorUnRegister", "honor unregister success");
                } catch (Throwable th) {
                    C0HZA.LIZJ("HonorUnRegister", "honor unregister failed", th);
                }
            }
        });
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        try {
            return HonorPushClient.getInstance().checkSupportHonorPush(context);
        } catch (Throwable th) {
            C0HZA.LJFF("HonorPushAdapter", "[isPushAvailable]exception ", th);
            return false;
        }
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        HonorPushClient.getInstance().init(context, false);
        ThreadPlus.submitRunnable(new RunnableC444550HOo(context));
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        String string;
        C444620HOv c444620HOv = new C444620HOv("com.honor.HonorMessageListenerService");
        c444620HOv.LIZ.LIZJ = context.getPackageName();
        c444620HOv.LIZ(new C0HP0(Collections.singletonList("com.hihonor.push.action.MESSAGING_EVENT")));
        if (C444640HOx.LIZLLL(context, str, "HonorPush", Collections.singletonList(c444620HOv.LIZ))) {
            try {
                string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.get("com.hihonor.push.app_id").toString();
            } catch (Throwable unused) {
                string = null;
            }
            if (TextUtils.isEmpty(string)) {
                C0HZA.LIZIZ(str, "HonorPush. You need to declare metadata \"com.hihonor.push.app_id \" in AndroidManifest.xml");
            } else {
                return true;
            }
        }
        return false;
    }

    private void onUserClickResult(final boolean z, final int i, final RequestResultCallback requestResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUserClickResult]on request hw notification permission result,report click event,hasAgree:");
        sb.append(z);
        C0HZA.LJI("HonorPush", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HOy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onUserClickResultInternal]hasCallbackClickResult:");
                sb2.append(this.d.hasCallbackClickResult);
                C0HZA.LJI("HonorPush", StringBuilderCache.release(sb2));
                HonorPushAdapter honorPushAdapter = this.d;
                if (honorPushAdapter.hasCallbackClickResult) {
                    return;
                }
                honorPushAdapter.hasCallbackClickResult = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("result_code", i);
                    PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogClickResult(this.d.mCurScenes, "honor", HonorPushAdapter.getHonorPush(), 0, z, "", ToolUtils.LIZLLL(C0HAY.LIZ), jSONObject);
                    RequestResultCallback requestResultCallback2 = requestResultCallback;
                    if (requestResultCallback2 != null) {
                        if (z) {
                            requestResultCallback2.onUserAgree(true);
                        } else {
                            requestResultCallback2.onUserReject();
                        }
                    }
                } catch (Throwable th) {
                    C0HZA.LJFF("HonorPush", "onUserClickResult error ", th);
                }
            }
        });
    }

    @Override // X.C0HVD
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        if (i == 61520) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on request honor notification permission result,resultCode is ");
            sb.append(i2);
            C0HZA.LJI("HonorPush", StringBuilderCache.release(sb));
            if (i2 == 10000) {
                z = true;
            } else {
                z = false;
            }
            onUserClickResult(z, i, this.mRequestResultCallback);
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0HOt] */
    @Override // X.C0HVD
    public boolean requestNotificationPermission(final String str, final int i, View view, boolean z, final RequestResultCallback requestResultCallback) {
        C0HZ3.LJIJJLI.LIZ.getClass();
        C0HZA.LIZIZ("HonorPush", "[requestNotificationPermission]");
        if (i != getHonorPush()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid push_type:");
            sb.append(i);
            C0HZA.LJ("HonorPush", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid push_type:");
            sb2.append(i);
            onGuideRequestResult(str, i, "honor", false, StringBuilderCache.release(sb2), requestResultCallback);
            return false;
        }
        if (view != null) {
            C0HZA.LJ("HonorPush", "customDialogView is not null but cur dialog not support");
            onGuideRequestResult(str, i, "honor", false, "customDialogView is not null but cur dialog not support", requestResultCallback);
            return false;
        }
        final Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity == null) {
            C0HZA.LJ("HonorPush", "can't requestNotificationPermission on op device because topActivity is null");
            onGuideRequestResult(str, i, "honor", false, "topActivity is null,app is not in the foreground!", requestResultCallback);
            return false;
        }
        if (this.hasShowing) {
            C0HZA.LJ("HonorPush", "can't requestNotificationPermission because cur has showing");
            return false;
        }
        this.hasShowing = true;
        this.hasCallbackShowResult = false;
        this.hasCallbackClickResult = false;
        ?? r12 = new Object() { // from class: X.0HOt
            public final void LIZ(C444610HOu c444610HOu) {
                PendingIntent pendingIntent;
                this.LJ.hasShowing = false;
                int i2 = c444610HOu.LIZ;
                if (i2 == 10000) {
                    C0HZA.LJI("HonorPush", "[requestNotificationPermission]statusCode is SUCCESS_CODE");
                    this.LJ.onGuideRequestResult(str, i, "honor", false, "notification is open status", requestResultCallback);
                    return;
                }
                if (i2 == 10001) {
                    C0HZA.LJI("HonorPush", "[requestNotificationPermission]statusCode is RESOLUTION_REQUIRED_CODE");
                    try {
                        HonorPushAdapter honorPushAdapter = this.LJ;
                        honorPushAdapter.mRequestResultCallback = requestResultCallback;
                        honorPushAdapter.mCurScenes = str;
                        Activity activity = topActivity;
                        if (c444610HOu.LIZ == 10001 && activity != null && (pendingIntent = c444610HOu.LIZLLL) != null) {
                            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 61520, null, 0, 0, 0);
                        }
                        this.LJ.onGuideRequestResult(str, i, "honor", true, "success", requestResultCallback);
                        return;
                    } catch (Throwable th) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[requestNotificationPermission]exception:");
                        sb3.append(th.getLocalizedMessage());
                        C0HZA.LJ("HonorPush", StringBuilderCache.release(sb3));
                        HonorPushAdapter honorPushAdapter2 = this.LJ;
                        String str2 = str;
                        int i3 = i;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("error when startResolutionForResult:");
                        sb4.append(th.getLocalizedMessage());
                        honorPushAdapter2.onGuideRequestResult(str2, i3, "honor", false, StringBuilderCache.release(sb4), requestResultCallback);
                        return;
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[requestNotificationPermission]invalid statusCode:");
                sb5.append(i2);
                sb5.append(" errCode:");
                sb5.append(c444610HOu.LIZIZ);
                sb5.append(" errMsg:");
                sb5.append(c444610HOu.LIZJ);
                C0HZA.LJ("HonorPush", StringBuilderCache.release(sb5));
                HonorPushAdapter honorPushAdapter3 = this.LJ;
                String str3 = str;
                int i4 = i;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("invalid statusCode:");
                sb6.append(i2);
                sb6.append(" errMsg:");
                sb6.append(c444610HOu.LIZJ);
                honorPushAdapter3.onGuideRequestResult(str3, i4, "honor", false, StringBuilderCache.release(sb6), requestResultCallback);
            }
        };
        NotificationManager notificationManager = (NotificationManager) topActivity.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 24 && !notificationManager.areNotificationsEnabled()) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("pkg_name", topActivity.getPackageName());
                bundle.putString("app_name", topActivity.getPackageManager().getApplicationLabel(topActivity.getApplicationInfo()).toString());
                bundle.putInt("uid", topActivity.getApplicationInfo().uid);
                Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(topActivity.getContentResolver(), Uri.parse("content://com.hihonor.android.pushagent.provider.MessageBoxProvider/"), "request_notification_permission", "", bundle);
                if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                    r12.LIZ(new C444610HOu(bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call));
                    return true;
                }
            } catch (Exception unused) {
            }
            r12.LIZ(new C444610HOu(BuildConfig.VERSION_CODE, 8002012, a.ERROR_VERSION_NOT_SUPPORT.b));
            return true;
        }
        r12.LIZ(new C444610HOu(10000, 0, a.SUCCESS.b));
        return true;
    }
}
