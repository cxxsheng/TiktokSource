package com.bytedance.ug.sdk.luckycat.lynx;

import X.C1155410g40;
import X.C1158280g8d;
import X.C1158500g8z;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatLynxImpl implements ILuckyCatLynxApi {
    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public void initLuckyCatLynxServices() {
        C1158280g8d.LIZIZ.LIZ();
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    public void onAppSettingsUpdate(JSONObject jSONObject) {
        C1158500g8z c1158500g8z = C1158500g8z.c;
        c1158500g8z.getClass();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            c1158500g8z.LIZ();
        } else {
            C1158500g8z.b.post(new Runnable() { // from class: X.0g8y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1158500g8z.c.LIZ();
                }
            });
        }
        C1155410g40.b.onSettingsUpdate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: all -> 0x008f, TryCatch #8 {all -> 0x008f, blocks: (B:17:0x0046, B:19:0x004a, B:22:0x0073, B:23:0x0074), top: B:130:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0235 A[Catch: all -> 0x025a, TryCatch #4 {all -> 0x025a, blocks: (B:85:0x0235, B:87:0x023d, B:89:0x0245, B:90:0x0248, B:91:0x0252, B:92:0x0259, B:84:0x0232), top: B:123:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023d A[Catch: all -> 0x025a, TryCatch #4 {all -> 0x025a, blocks: (B:85:0x0235, B:87:0x023d, B:89:0x0245, B:90:0x0248, B:91:0x0252, B:92:0x0259, B:84:0x0232), top: B:123:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0252 A[Catch: all -> 0x025a, TryCatch #4 {all -> 0x025a, blocks: (B:85:0x0235, B:87:0x023d, B:89:0x0245, B:90:0x0248, B:91:0x0252, B:92:0x0259, B:84:0x0232), top: B:123:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026f  */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Float] */
    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<? extends java.lang.String, java.lang.Object> generateLynxGlobalProperties(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.lynx.LuckyCatLynxImpl.generateLynxGlobalProperties(android.content.Context):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.InterfaceC1155450g44 getLynxView(android.app.Activity r13, X.InterfaceC1152050fya r14, X.InterfaceC1525420pgn r15, X.InterfaceC1156830g6I r16, X.C1157710g7i r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.lynx.LuckyCatLynxImpl.getLynxView(android.app.Activity, X.0fya, X.0pgn, X.0g6I, X.0g7i, java.lang.String, boolean):X.0g44");
    }
}
