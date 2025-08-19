package com.um.mini;

import X.C0HAY;
import X.C0HP0;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZB;
import X.C0HZS;
import X.C441120HBj;
import X.C444570HOq;
import X.C444620HOv;
import X.C444630HOw;
import X.C444640HOx;
import X.C447270HZa;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.push.Triple;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.message.IUmengCallback;
import com.umeng.message.IUmengRegisterCallback;
import com.umeng.message.PushAgent;
import com.umeng.mini.UmengMessageHandler;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class UmPushAdapter implements C0HZS {
    public static int UM_MINI_PUSH = -1;
    public IUmengRegisterCallback mUmengRegisterCallback;

    @Override // X.C0HZS
    public boolean isPushAvailable(Context context, int i) {
        return true;
    }

    public boolean requestRemoveVoipNotification(Context context, int i) {
        return false;
    }

    @Override // X.C0HZS
    public void setAlias(Context context, String str, int i) {
    }

    @Override // X.C0HZS
    public void trackPush(Context context, int i, Object obj) {
    }

    public static int getUmMiniPush() {
        if (UM_MINI_PUSH == -1) {
            UM_MINI_PUSH = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJ(UmPushAdapter.class.getName());
        }
        return UM_MINI_PUSH;
    }

    private void initUmeng(Context context) {
        HashMap map = new HashMap();
        C0HZB.LIZIZ().getClass();
        C441120HBj.LIZIZ().LIZJ(map);
        if (map.containsKey("oaid")) {
            UMConfigure.setOaid((String) map.get("oaid"));
        }
        String strLJI = ToolUtils.LJI(context);
        if (!TextUtils.isEmpty(strLJI)) {
            UMConfigure.setAndroidId(strLJI);
        }
        Triple<String, String, String> tripleLIZJ = C0HZ3.LJIJJ().LIZJ();
        String left = tripleLIZJ.getLeft();
        String middle = tripleLIZJ.getMiddle();
        String right = tripleLIZJ.getRight();
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        UMConfigure.setLogEnabled(C0HZA.LIZ);
        UMConfigure.init(context, left, right, 1, middle);
        c0hz3.LIZ.getClass();
        C0HZA.LJI("UmengPush", "initUmeng is invoked.");
    }

    @Override // X.C0HZS
    public void unregisterPush(Context context, int i) {
        if (context != null && i == getUmMiniPush()) {
            try {
                C0HZ3.LJIJJLI.LIZ.getClass();
                C0HZA.LJI("UmengPush", "unregisterPush");
                initUmeng(context);
                PushAgent.getInstance(context).disable(new IUmengCallback() { // from class: X.0HOk
                    @Override // com.umeng.message.IUmengCallback
                    public final void onSuccess() {
                        C0HZ3.LJIJJLI.LIZ.getClass();
                        C0HZA.LJI("UmengPush", "turnOffPush onSuccess ");
                    }

                    @Override // com.umeng.message.IUmengCallback
                    public final void onFailure(String str, String str2) {
                        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("turnOffPush onFailure ");
                        sb.append(str);
                        sb.append(" ");
                        sb.append(str2);
                        String strRelease = StringBuilderCache.release(sb);
                        c447270HZa.getClass();
                        C0HZA.LJ("UmengPush", strRelease);
                    }
                });
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.C0HZS
    public void registerPush(Context context, int i) {
        String str;
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        c0hz3.LIZ.getClass();
        C0HZA.LJI("UmengPush", "register is to be invoked.");
        if (context != null) {
            if (i != getUmMiniPush()) {
                str = "register channel error";
            } else {
                initUmeng(context);
                PushAgent pushAgent = PushAgent.getInstance(context);
                pushAgent.setChannelEnable(false);
                pushAgent.setPushIntentServiceClass(UmengMessageHandler.class);
                C444570HOq c444570HOq = new C444570HOq(context, pushAgent, i);
                this.mUmengRegisterCallback = c444570HOq;
                pushAgent.register(c444570HOq);
                c0hz3.LIZ.getClass();
                C0HZA.LJI("UmengPush", "register is invoked.");
                return;
            }
        } else {
            str = "context is null";
        }
        C0HZ3.LJIJJ().getClass();
        if (ToolUtils.LJJIFFI(context)) {
            C0HZ3.LJIIZILJ().LJIJ(i, 101, "0", str);
        }
        C447270HZa c447270HZa = c0hz3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register is return in advance for ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJI("UmengPush", strRelease);
    }

    @Override // X.C0HZS
    public boolean checkThirdPushConfig(String str, Context context) {
        boolean z;
        Triple<String, String, String> tripleLIZJ = C0HZ3.LJIJJ().LIZJ();
        boolean z2 = true;
        if (!TextUtils.isEmpty(tripleLIZJ.getLeft()) && !TextUtils.isEmpty(tripleLIZJ.getMiddle())) {
            z = true;
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJ(str, "Umpush error, um key configuration is incorrect");
            z = false;
        }
        boolean zLIZIZ = z & C444640HOx.LIZIZ(context, str, "UmengPush error,", Arrays.asList("android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.ACCESS_WIFI_STATE"));
        C444620HOv c444620HOv = new C444620HOv("com.taobao.accs.ChannelService");
        c444620HOv.LIZ.LIZJ = context.getPackageName();
        c444620HOv.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.START_SERVICE")));
        c444620HOv.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.ELECTION")));
        C444620HOv c444620HOv2 = new C444620HOv("com.taobao.accs.data.MsgDistributeService");
        c444620HOv2.LIZ.LIZJ = context.getPackageName();
        c444620HOv2.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.RECEIVE")));
        C444620HOv c444620HOv3 = new C444620HOv("com.taobao.accs.internal.AccsJobService");
        String packageName = context.getPackageName();
        C444630HOw c444630HOw = c444620HOv3.LIZ;
        c444630HOw.LIZJ = packageName;
        c444630HOw.LIZLLL = "android.permission.BIND_JOB_SERVICE";
        C444620HOv c444620HOv4 = new C444620HOv("com.taobao.accs.ChannelService$KernelService");
        String packageName2 = context.getPackageName();
        C444630HOw c444630HOw2 = c444620HOv4.LIZ;
        c444630HOw2.LIZJ = packageName2;
        C444620HOv c444620HOv5 = new C444620HOv("org.android.agoo.accs.AgooService");
        c444620HOv5.LIZ.LIZJ = context.getPackageName();
        c444620HOv5.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.RECEIVE")));
        C444620HOv c444620HOv6 = new C444620HOv("com.umeng.message.UmengIntentService");
        c444620HOv6.LIZ.LIZJ = context.getPackageName();
        c444620HOv6.LIZ(new C0HP0(Arrays.asList("org.agoo.android.intent.action.RECEIVE")));
        C444620HOv c444620HOv7 = new C444620HOv("com.umeng.message.XiaomiIntentService");
        c444620HOv7.LIZ.LIZJ = context.getPackageName();
        c444620HOv7.LIZ(new C0HP0(Arrays.asList("org.agoo.android.intent.action.RECEIVE")));
        C444620HOv c444620HOv8 = new C444620HOv("com.umeng.message.UmengMessageIntentReceiverService");
        c444620HOv8.LIZ.LIZJ = context.getPackageName();
        c444620HOv8.LIZ(new C0HP0(Arrays.asList("org.android.agoo.client.MessageReceiverService")));
        C444620HOv c444620HOv9 = new C444620HOv("com.umeng.message.UmengMessageCallbackHandlerService");
        c444620HOv9.LIZ.LIZLLL = "android.permission.BIND_JOB_SERVICE";
        c444620HOv9.LIZ.LIZJ = context.getPackageName();
        c444620HOv9.LIZ(new C0HP0(Arrays.asList("com.umeng.message.action")));
        C444620HOv c444620HOv10 = new C444620HOv("com.umeng.mini.UmengMessageHandler");
        String packageName3 = context.getPackageName();
        C444630HOw c444630HOw3 = c444620HOv10.LIZ;
        c444630HOw3.LIZJ = packageName3;
        c444630HOw3.LIZLLL = "android.permission.BIND_JOB_SERVICE";
        boolean zLIZLLL = C444640HOx.LIZLLL(context, str, "UmengPush", Arrays.asList(c444620HOv.LIZ, c444620HOv2.LIZ, c444630HOw, c444630HOw2, c444620HOv5.LIZ, c444620HOv6.LIZ, c444620HOv7.LIZ, c444620HOv8.LIZ, c444620HOv9.LIZ, c444630HOw3));
        C444620HOv c444620HOv11 = new C444620HOv("com.taobao.accs.EventReceiver");
        String packageName4 = context.getPackageName();
        C444630HOw c444630HOw4 = c444620HOv11.LIZ;
        c444630HOw4.LIZJ = packageName4;
        C444620HOv c444620HOv12 = new C444620HOv("com.taobao.accs.ServiceReceiver");
        c444620HOv12.LIZ.LIZJ = context.getPackageName();
        c444620HOv12.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.COMMAND")));
        c444620HOv12.LIZ(new C0HP0(Arrays.asList("com.taobao.accs.intent.action.START_FROM_AGOO")));
        C444620HOv c444620HOv13 = new C444620HOv("com.taobao.agoo.AgooCommondReceiver");
        c444620HOv13.LIZ.LIZJ = context.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".intent.action.COMMAND");
        c444620HOv13.LIZ(new C0HP0(Arrays.asList(StringBuilderCache.release(sb))));
        boolean zLIZJ = C444640HOx.LIZJ(context, str, "UmengPush", Arrays.asList(c444630HOw4, c444620HOv12.LIZ, c444620HOv13.LIZ));
        C444620HOv c444620HOv14 = new C444620HOv("com.umeng.message.provider.MessageProvider");
        c444620HOv14.LIZ.LIZJ = context.getPackageName();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getPackageName());
        sb2.append(".umeng.message");
        String strRelease = StringBuilderCache.release(sb2);
        C444630HOw c444630HOw5 = c444620HOv14.LIZ;
        c444630HOw5.LJ = strRelease;
        boolean zLIZ = C444640HOx.LIZ(context, str, "UmengPush", Arrays.asList(c444630HOw5));
        if (!zLIZLLL || !zLIZ || !zLIZJ) {
            z2 = false;
        }
        return zLIZIZ & z2;
    }
}
