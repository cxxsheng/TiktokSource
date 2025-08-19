package com.coloros;

import X.C0HAY;
import X.C0HP0;
import X.C0HVD;
import X.C0HVN;
import X.C0HVS;
import X.C0HVT;
import X.C0HVU;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZS;
import X.C440770HAa;
import X.C444620HOv;
import X.C444630HOw;
import X.C444640HOx;
import X.C447270HZa;
import X.C451230Hfy;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.user.engagement.sys.suggestion.oppo.card.OppoSuggestionAdapter;
import com.coloros.OpPushAdapter;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.INotificationPermissionCallback;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class OpPushAdapter extends C0HVD implements C0HZS, ICallBackResultService, C0HVT {
    public static int OP_PUSH = -1;
    public final long DIALOG_SHOW_TIME_OUT = 2000;
    public final long RESULT_CODE_USER_DISAGREE = 1000;
    public volatile boolean appStatusHasChange;
    public boolean hasShowing;
    public C0HVU mCallback;
    public Context mContext;
    public String mRegisterId;

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getOpPush() {
        if (OP_PUSH == -1) {
            OP_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(OpPushAdapter.class.getName());
        }
        return OP_PUSH;
    }

    @Override // X.C0HVT
    public void setPushTokenListener(C0HVU c0hvu) {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        C0HZA.LIZIZ("OpPush", "OpPushAdapter.setPushTokenListener");
        this.mCallback = c0hvu;
        if (this.mRegisterId != null) {
            C447270HZa c447270HZa = c0hz3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpPushAdapter.onTokenReceived:");
            sb.append(this.mRegisterId);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LIZIZ("OpPush", strRelease);
            C0HVU c0hvu2 = this.mCallback;
            if (c0hvu2 != null) {
                OppoSuggestionAdapter.m647initDeviceToken$lambda1(((C0HVS) c0hvu2).LIZ, this.mRegisterId);
            }
        }
    }

    @Override // X.C0HVD
    public boolean requestOpNotificationPermission(int i) {
        try {
            C0HZ3.LJIJI().onEventV3("push_guide_request_oppo", null);
        } catch (Throwable unused) {
        }
        if (i != getOpPush()) {
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            String str = "OpPushAdapter.requestNotificationPermission error, push_type is not " + getOpPush();
            c447270HZa.getClass();
            C0HZA.LIZIZ("OpPush", str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result_value", "0");
                jSONObject.put("error_msg", "push_type is not for oppo");
                C0HZ3.LJIJI().onEventV3("push_guide_show_oppo", jSONObject);
            } catch (Throwable unused2) {
            }
            return false;
        }
        if (TextUtils.isEmpty(this.mRegisterId)) {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LIZIZ("OpPush", "OpPushAdapter.requestNotificationPermission op register failed or not registered");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("result_value", "0");
                jSONObject2.put("error_msg", "oppo register failed or not registered");
                C0HZ3.LJIJI().onEventV3("push_guide_show_oppo", jSONObject2);
            } catch (Throwable unused3) {
            }
            return false;
        }
        if (1 != ToolUtils.LIZLLL(this.mContext)) {
            HeytapPushManager.requestNotificationPermission();
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LIZIZ("OpPush", "OpPushAdapter.requestNotificationPermission no permission, request");
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("result_value", ProfileManager.VERSION);
                jSONObject3.put("error_msg", "success");
                C0HZ3.LJIJI().onEventV3("push_guide_show_oppo", jSONObject3);
            } catch (Throwable unused4) {
            }
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        if (1 == ToolUtils.LIZLLL(this.a.mContext)) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        jSONObject4.put("notification_status", str2);
                        C0HZ3.LJIJI().onEventV3("push_guide_status_change_oppo", jSONObject4);
                    } catch (Throwable unused5) {
                    }
                }
            }, TimeUnit.SECONDS.toMillis(15L));
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LIZIZ("OpPush", "OpPushAdapter.requestNotificationPermission already has permission");
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("result_value", "0");
                jSONObject4.put("error_msg", "already has permission");
                C0HZ3.LJIJI().onEventV3("push_guide_show_oppo", jSONObject4);
                return true;
            } catch (Throwable unused5) {
            }
        }
        return true;
    }

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        try {
            return HeytapPushManager.isSupportPush(context);
        } catch (Throwable th) {
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register onSuccess registerId = ");
            sb.append(Log.getStackTraceString(th));
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LJI("OpPush", strRelease);
            return false;
        }
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onGetNotificationStatus(int i, int i2) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetNotificationStatus and i= ");
        sb.append(i);
        sb.append(" i1= ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("OpPush", strRelease);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onGetPushStatus(int i, int i2) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetPushTime and i= ");
        sb.append(i);
        sb.append(" i1= ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("OpPush", strRelease);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onSetPushTime(int i, String str) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetPushTime and i= ");
        sb.append(i);
        sb.append(" s= ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("OpPush", strRelease);
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        C0HZA.LJI("OpPush", "unregisterOpPush start");
        if (context != null && i == getOpPush() && HeytapPushManager.isSupportPush(context)) {
            c0hz3.LIZ.getClass();
            C0HZA.LJI("OpPush", "unregisterOpPush");
            try {
                HeytapPushManager.pausePush();
                HeytapPushManager.unRegister();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        boolean z;
        Pair<String, String> pairLIZIZ = C0HZ3.LJIJJ().LIZIZ(getOpPush());
        if (pairLIZIZ != null && !TextUtils.isEmpty((CharSequence) pairLIZIZ.first) && !TextUtils.isEmpty((CharSequence) pairLIZIZ.second)) {
            z = true;
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJ(str, "OPPO error，oppo key configuration is incorrect");
            z = false;
        }
        boolean z2 = z & true;
        ArrayList arrayList = new ArrayList();
        C444620HOv c444620HOv = new C444620HOv("com.heytap.msp.push.service.DataMessageCallbackService");
        String packageName = context.getPackageName();
        C444630HOw c444630HOw = c444620HOv.LIZ;
        c444630HOw.LIZJ = packageName;
        c444630HOw.LIZLLL = "com.heytap.mcs.permission.SEND_PUSH_MESSAGE";
        c444620HOv.LIZ(new C0HP0(Collections.singletonList("com.heytap.mcs.action.RECEIVE_MCS_MESSAGE")));
        c444620HOv.LIZ(new C0HP0(Collections.singletonList("com.heytap.msp.push.RECEIVE_MCS_MESSAGE")));
        C444630HOw c444630HOw2 = c444620HOv.LIZ;
        C444620HOv c444620HOv2 = new C444620HOv("com.heytap.msp.push.service.CompatibleDataMessageCallbackService");
        String packageName2 = context.getPackageName();
        C444630HOw c444630HOw3 = c444620HOv2.LIZ;
        c444630HOw3.LIZJ = packageName2;
        c444630HOw3.LIZLLL = "com.coloros.mcs.permission.SEND_MCS_MESSAGE";
        c444620HOv2.LIZ(new C0HP0(Collections.singletonList("com.coloros.mcs.action.RECEIVE_MCS_MESSAGE")));
        C444630HOw c444630HOw4 = c444620HOv2.LIZ;
        arrayList.add(c444630HOw2);
        arrayList.add(c444630HOw4);
        return C444640HOx.LIZLLL(context, str, "OPPOPush", arrayList) & z2;
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        String str;
        if (context != null) {
            if (i == getOpPush() && HeytapPushManager.isSupportPush(context)) {
                this.mContext = context.getApplicationContext();
                if (ToolUtils.LJJIIZ(context)) {
                    ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.DataMessageCallbackService", false);
                    ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.SmpDataMessageCallbackService", true);
                    ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.CompatibleDataMessageCallbackService", false);
                    ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.SmpCompatibleDataMessageCallbackService", true);
                }
                C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
                c0hz3.LIZ.getClass();
                C0HZA.LJI("OpPush", "registerOpPush");
                Pair<String, String> pairLIZIZ = C0HZ3.LJIJJ().LIZIZ(getOpPush());
                if (pairLIZIZ == null) {
                    C0HZ3.LJIIZILJ().LJIJ(i, 106, "0", "configuration error");
                    c0hz3.LIZ.getClass();
                    C0HZA.LJI("OpPush", "registerOpPush but config is null");
                    return;
                }
                try {
                    Context applicationContext = context.getApplicationContext();
                    c0hz3.LIZ.getClass();
                    HeytapPushManager.init(applicationContext, C0HZA.LIZ);
                    HeytapPushManager.register(context, (String) pairLIZIZ.first, (String) pairLIZIZ.second, this);
                } catch (Throwable th) {
                    C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("op register push get exception=");
                    sb.append(th.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    c447270HZa.getClass();
                    C0HZA.LIZIZ("mcssdk", strRelease);
                }
                HeytapPushManager.resumePush();
                C0HZ3.LJIJJLI.LIZ.getClass();
                C0HZA.LJI("OpPush", "resumePush");
                return;
            }
            if (i != getOpPush()) {
                str = "register channel error";
            } else {
                str = "the phone does not support OP Push";
            }
        } else {
            str = "context is null";
        }
        C0HZ3.LJIIZILJ().LJIJ(i, 101, "0", str);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onUnRegister(int i, String str, String str2) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnRegister and responseCode= ");
        sb.append(i);
        sb.append(" packageName=");
        sb.append(str);
        sb.append(" miniPackageName=");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("OpPush", strRelease);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onError(int i, String str, String str2, String str3) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError errorCode = ");
        sb.append(i);
        sb.append("  message=");
        sb.append(str);
        sb.append(" packageName=");
        sb.append(str2);
        sb.append(" miniProgramPkg=");
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJ("OpPush", strRelease);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onRegister(int i, String str, String str2, String str3) {
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        C447270HZa c447270HZa = c0hz3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRegister and resultCode= ");
        sb.append(i);
        sb.append(" registerId = ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("OpPush", strRelease);
        if (i == 0) {
            if (!TextUtils.isEmpty(str)) {
                C447270HZa c447270HZa2 = c0hz3.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register onSuccess registerId = ");
                sb2.append(str);
                String strRelease2 = StringBuilderCache.release(sb2);
                c447270HZa2.getClass();
                C0HZA.LJI("OpPush", strRelease2);
                C0HVU c0hvu = this.mCallback;
                if (c0hvu != null) {
                    OppoSuggestionAdapter.m647initDeviceToken$lambda1(((C0HVS) c0hvu).LIZ, str);
                }
                this.mRegisterId = str;
                C0HZ3.LJIJJ().LJ(getOpPush(), this.mContext, str);
                return;
            }
            C0HZ3.LJIIZILJ().LJIJ(getOpPush(), 102, "0", "token is empty");
            return;
        }
        C447270HZa c447270HZa3 = c0hz3.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register onFailure resultCode ");
        sb3.append(i);
        sb3.append(" registerId = ");
        sb3.append(str);
        String strRelease3 = StringBuilderCache.release(sb3);
        c447270HZa3.getClass();
        C0HZA.LJ("OpPush", strRelease3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(i);
        sb4.append(" ");
        sb4.append(str);
        String strRelease4 = StringBuilderCache.release(sb4);
        C0HZ3.LJIJJ().LIZLLL(getOpPush(), String.valueOf(i), strRelease4);
        C0HZ3.LJIIZILJ().LJIJ(getOpPush(), 104, String.valueOf(i), strRelease4);
    }

    public void onUserClickResult(final String str, final boolean z, final int i, String str2, final RequestResultCallback requestResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on request op notification permission result,hasAgree:");
        sb.append(z);
        C0HZA.LJI("OpPush", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HVH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("result_code", i);
                    PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogClickResult(str, "op", OpPushAdapter.getOpPush(), 0, z, "", ToolUtils.LIZLLL(C0HAY.LIZ), jSONObject);
                    RequestResultCallback requestResultCallback2 = requestResultCallback;
                    if (requestResultCallback2 != null) {
                        if (z) {
                            requestResultCallback2.onUserAgree(true);
                        } else {
                            requestResultCallback2.onUserReject();
                        }
                    }
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    @Override // X.C0HVD
    public synchronized boolean requestNotificationPermission(final String str, final int i, View view, boolean z, final RequestResultCallback requestResultCallback) {
        C0HZ3.LJIJJLI.LIZ.getClass();
        C0HZA.LIZIZ("OpPush", "[requestNotificationPermission]");
        if (i != getOpPush()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid push_type:");
            sb.append(i);
            C0HZA.LJ("OpPush", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid push_type:");
            sb2.append(i);
            onGuideRequestResult(str, i, "op", false, StringBuilderCache.release(sb2), requestResultCallback);
            return false;
        }
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity == null) {
            C0HZA.LJ("OpPush", "can't requestNotificationPermission on op device because topActivity is null");
            onGuideRequestResult(str, i, "op", false, "topActivity is null,app is not in the foreground!", requestResultCallback);
            return false;
        }
        if (this.hasShowing) {
            C0HZA.LJ("OpPush", "can't requestNotificationPermission because cur has showing");
            return false;
        }
        this.hasShowing = true;
        this.appStatusHasChange = false;
        this.hasCallbackShowResult = false;
        C451230Hfy.LIZ().addObserver(new C0HVN(this, new long[]{0}, str, i, requestResultCallback));
        HeytapPushManager.requestNotificationAdvance(topActivity, new INotificationPermissionCallback() { // from class: X.0HVJ
            @Override // com.heytap.msp.push.callback.INotificationPermissionCallback
            public final void onSuccess() {
                C0HZA.LIZIZ("OpPush", "requestNotificationAdvance success");
                this.onUserClickResult(str, true, 0, "", requestResultCallback);
            }

            @Override // com.heytap.msp.push.callback.INotificationPermissionCallback
            public final void onFail(int i2, String str2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestNotificationAdvance onFail,errorCode:");
                sb3.append(i2);
                sb3.append(" errorMsg:");
                sb3.append(str2);
                C0HZA.LIZIZ("OpPush", StringBuilderCache.release(sb3));
                if (i2 == 1000) {
                    this.onUserClickResult(str, false, i2, str2, requestResultCallback);
                } else {
                    OpPushAdapter opPushAdapter = this;
                    String str3 = str;
                    int i3 = i;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onFail:{errorCode:");
                    sb4.append(i2);
                    sb4.append(",errorMsg:");
                    sb4.append(str2);
                    sb4.append("}");
                    opPushAdapter.onGuideRequestResult(str3, i3, "op", false, StringBuilderCache.release(sb4), requestResultCallback);
                }
                this.hasShowing = false;
            }
        }, 61520);
        C0HZA.LIZIZ("OpPush", "backup detect dialog show result after 2000");
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("backup detect dialog show result now, hasShown:");
                sb3.append(this.hasShowing);
                sb3.append(" appStatusHasChanged:");
                sb3.append(this.appStatusHasChange);
                C0HZA.LIZIZ("OpPush", StringBuilderCache.release(sb3));
                OpPushAdapter opPushAdapter = this;
                if (opPushAdapter.hasShowing) {
                    if (opPushAdapter.appStatusHasChange) {
                        this.onGuideRequestResult(str, i, "op", true, "success", requestResultCallback);
                    } else {
                        this.onGuideRequestResult(str, i, "op", false, "time out", requestResultCallback);
                    }
                }
                this.hasShowing = false;
            }
        }, 2000L);
        return true;
    }
}
