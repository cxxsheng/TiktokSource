package com.tencent.mm.opensdk.channel;

import O.O;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.mm.opensdk.channel.a.a;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.opensdk.utils.b;

/* loaded from: classes49.dex */
public class MMessageActV2 {

    public static class Args {
        public Bundle bundle;
        public String content;
        public int flags = -1;
        public int launchMode = 2;
        public String targetClassName;
        public String targetPkgName;
        public String token;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetPkgName:");
            sb.append(this.targetPkgName);
            sb.append(", targetClassName:");
            sb.append(this.targetClassName);
            sb.append(", content:");
            sb.append(this.content);
            sb.append(", flags:");
            sb.append(this.flags);
            sb.append(", bundle:");
            sb.append(this.bundle);
            return StringBuilderCache.release(sb);
        }
    }

    public static boolean send(Context context, Args args) {
        String str;
        if (context == null || args == null) {
            str = "send fail, invalid argument";
        } else if (b.b(args.targetPkgName)) {
            str = "send fail, invalid targetPkgName, targetPkgName = " + args.targetPkgName;
        } else {
            if (b.b(args.targetClassName)) {
                args.targetClassName = args.targetPkgName + ".wxapi.WXEntryActivity";
            }
            Log.d("MicroMsg.SDK.MMessageAct", "send, targetPkgName = " + args.targetPkgName + ", targetClassName = " + args.targetClassName + ", launchMode = " + args.launchMode);
            Intent intent = new Intent();
            intent.setClassName(args.targetPkgName, args.targetClassName);
            Bundle bundle = args.bundle;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            String packageName = context.getPackageName();
            intent.putExtra("_mmessage_sdkVersion", Build.SDK_INT);
            intent.putExtra("_mmessage_appPackage", packageName);
            intent.putExtra("_mmessage_content", args.content);
            intent.putExtra("_mmessage_checksum", a.a(args.content, Build.SDK_INT, packageName));
            intent.putExtra("_message_token", args.token);
            int i = args.flags;
            if (i == -1) {
                intent.addFlags(268435456).addFlags(134217728);
            } else {
                intent.setFlags(i);
            }
            try {
                if (Build.VERSION.SDK_INT < 29 || args.launchMode != 2) {
                    AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_tencent_mm_opensdk_channel_MMessageActV2_send_android_content_Context_startActivity"));
                } else {
                    sendUsingPendingIntent(context, intent);
                }
                Log.d("MicroMsg.SDK.MMessageAct", "send mm message, intent=" + intent);
                return true;
            } catch (Exception e) {
                str = "send fail, ex = " + e.getMessage();
            }
        }
        Log.e("MicroMsg.SDK.MMessageAct", str);
        return false;
    }

    public static void sendUsingPendingIntent(Context context, Intent intent) throws PendingIntent.CanceledException {
        try {
            Log.i("MicroMsg.SDK.MMessageAct", "sendUsingPendingIntent");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 3, intent, 134217728).send(context, 4, null, new PendingIntent.OnFinished() { // from class: com.tencent.mm.opensdk.channel.MMessageActV2.1
                @Override // android.app.PendingIntent.OnFinished
                public void onSendFinished(PendingIntent pendingIntent, Intent intent2, int i, String str, Bundle bundle) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendUsingPendingIntent onSendFinished resultCode: ");
                    sb.append(i);
                    sb.append(", resultData: ");
                    sb.append(str);
                    Log.i("MicroMsg.SDK.MMessageAct", StringBuilderCache.release(sb));
                }
            }, null);
        } catch (Exception e) {
            Log.e("MicroMsg.SDK.MMessageAct", O.C("sendUsingPendingIntent fail, ex = ", e.getMessage()));
            AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_tencent_mm_opensdk_channel_MMessageActV2_sendUsingPendingIntent_android_content_Context_startActivity"));
        }
    }
}
