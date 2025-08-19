package com.xiaomi.push.service.receivers;

import X.C0HTU;
import X.C0HZ3;
import X.C0HZA;
import X.C447270HZa;
import X.C447780HaP;
import X.C449440Hd5;
import X.InterfaceC440940HAr;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.PushMsgHandler;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import com.xm.MiPushAdapter;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MIPushMessageHandler extends PushMessageReceiver {
    public static final String TAG = "MiPush";
    public AsyncContext _async_context;

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
        super.onNotificationMessageArrived(context, miPushMessage);
        C0HZ3.LJIJJLI.LIZ.getClass();
        C0HZA.LJI(TAG, "onNotificationMessageArrived");
        if (C449440Hd5.LIZ == null) {
            synchronized (C449440Hd5.class) {
                if (C449440Hd5.LIZ == null) {
                    C449440Hd5.LIZ = new C449440Hd5();
                }
            }
        }
        C449440Hd5.LIZ.getClass();
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageClicked(Context context, MiPushMessage miPushMessage) {
        String strValueOf;
        super.onNotificationMessageClicked(context, miPushMessage);
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get MiPush Message ");
        if (miPushMessage != null) {
            strValueOf = miPushMessage.toString();
        } else {
            strValueOf = String.valueOf((char[]) null);
        }
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LIZIZ(TAG, strRelease);
        if (context != null && miPushMessage != null) {
            try {
                String content = miPushMessage.getContent();
                if (!TextUtils.isEmpty(content)) {
                    String strLIZ = C0HZ3.LJIJJ().LIZ(MiPushAdapter.getMiPush(), content.getBytes(), true);
                    if (TextUtils.isEmpty(strLIZ)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(strLIZ);
                    jSONObject.put("pass_through", miPushMessage.getPassThrough());
                    C447780HaP c447780HaPLJIJJ = C0HZ3.LJIJJ();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    int miPush = MiPushAdapter.getMiPush();
                    ((PushMsgHandler) c447780HaPLJIJJ.LIZIZ).LJII(context, miPush, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0HTU.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
        String strValueOf;
        super.onReceivePassThroughMessage(context, miPushMessage);
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get MiPush Message ");
        if (miPushMessage != null) {
            strValueOf = miPushMessage.toString();
        } else {
            strValueOf = String.valueOf((char[]) null);
        }
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LIZIZ(TAG, strRelease);
        if (context != null && miPushMessage != null) {
            try {
                String content = miPushMessage.getContent();
                if (!TextUtils.isEmpty(content)) {
                    JSONObject jSONObject = new JSONObject(C0HZ3.LJIJJ().LIZ(MiPushAdapter.getMiPush(), content.getBytes(), true));
                    jSONObject.put("pass_through", miPushMessage.getPassThrough());
                    InterfaceC440940HAr interfaceC440940HArLJIJ = C0HZ3.LJIJ();
                    PushMsgHandler pushMsgHandler = (PushMsgHandler) interfaceC440940HArLJIJ;
                    pushMsgHandler.LIZLLL(MiPushAdapter.getMiPush(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
                }
            } catch (Throwable th) {
                C0HZA.LIZLLL(Log.getStackTraceString(th));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[Catch: all -> 0x022c, TryCatch #0 {all -> 0x022c, blocks: (B:5:0x0006, B:7:0x0011, B:9:0x0017, B:10:0x001e, B:12:0x0025, B:13:0x002b, B:15:0x0052, B:17:0x005a, B:19:0x0078, B:20:0x0083, B:22:0x008b, B:25:0x0099, B:27:0x00a1, B:28:0x00b4, B:29:0x00d1, B:32:0x00e0, B:35:0x00ef, B:38:0x00fd, B:39:0x0111, B:40:0x0141, B:42:0x014a, B:44:0x0152, B:45:0x016d, B:47:0x0176, B:49:0x017e, B:50:0x0199, B:52:0x01a2, B:54:0x01aa, B:55:0x01c5, B:57:0x01ce, B:59:0x01d6, B:60:0x01f1, B:62:0x01f9, B:64:0x0201), top: B:73:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b A[Catch: all -> 0x022c, TryCatch #0 {all -> 0x022c, blocks: (B:5:0x0006, B:7:0x0011, B:9:0x0017, B:10:0x001e, B:12:0x0025, B:13:0x002b, B:15:0x0052, B:17:0x005a, B:19:0x0078, B:20:0x0083, B:22:0x008b, B:25:0x0099, B:27:0x00a1, B:28:0x00b4, B:29:0x00d1, B:32:0x00e0, B:35:0x00ef, B:38:0x00fd, B:39:0x0111, B:40:0x0141, B:42:0x014a, B:44:0x0152, B:45:0x016d, B:47:0x0176, B:49:0x017e, B:50:0x0199, B:52:0x01a2, B:54:0x01aa, B:55:0x01c5, B:57:0x01ce, B:59:0x01d6, B:60:0x01f1, B:62:0x01f9, B:64:0x0201), top: B:73:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0141 A[Catch: all -> 0x022c, TryCatch #0 {all -> 0x022c, blocks: (B:5:0x0006, B:7:0x0011, B:9:0x0017, B:10:0x001e, B:12:0x0025, B:13:0x002b, B:15:0x0052, B:17:0x005a, B:19:0x0078, B:20:0x0083, B:22:0x008b, B:25:0x0099, B:27:0x00a1, B:28:0x00b4, B:29:0x00d1, B:32:0x00e0, B:35:0x00ef, B:38:0x00fd, B:39:0x0111, B:40:0x0141, B:42:0x014a, B:44:0x0152, B:45:0x016d, B:47:0x0176, B:49:0x017e, B:50:0x0199, B:52:0x01a2, B:54:0x01aa, B:55:0x01c5, B:57:0x01ce, B:59:0x01d6, B:60:0x01f1, B:62:0x01f9, B:64:0x0201), top: B:73:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCommandResult(android.content.Context r13, com.xiaomi.mipush.sdk.MiPushCommandMessage r14) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.receivers.MIPushMessageHandler.onCommandResult(android.content.Context, com.xiaomi.mipush.sdk.MiPushCommandMessage):void");
    }
}
