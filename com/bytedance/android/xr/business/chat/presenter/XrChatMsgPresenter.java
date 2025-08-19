package com.bytedance.android.xr.business.chat.presenter;

import X.C1821260xNx;
import X.C1822560xQ3;
import X.InterfaceC1821100xNh;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrChatMsgPresenter {
    public final int LIZ = 1;
    public final Map<String, InterfaceC1821100xNh> LIZIZ = new LinkedHashMap();
    public final CopyOnWriteArrayList<C1821260xNx> LIZJ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<String> LIZLLL = new CopyOnWriteArrayList<>();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(56));

    public final synchronized void LIZIZ(C1821260xNx c1821260xNx) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realStartAddMsgInfo, msgId = ");
        sb.append(c1821260xNx.LIZLLL);
        sb.append(", uuid = ");
        sb.append(c1821260xNx.LIZJ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrChatMsgPresenter", StringBuilderCache.release(sb), 1);
        if (this.LIZJ.size() != 0) {
            if (this.LIZJ.get(0).LJII == 80) {
                c1821260xNx.LJII = 48;
            } else {
                c1821260xNx.LJII = 80;
            }
        }
        this.LIZJ.add(c1821260xNx);
        Iterator it = ((LinkedHashMap) this.LIZIZ).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1821100xNh) it.next()).LJIIJJI(c1821260xNx, new ALambdaS561S0200000_36(c1821260xNx, this, 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:4:0x0003, B:10:0x001e, B:12:0x0024, B:16:0x002e, B:18:0x0038, B:19:0x003d, B:20:0x0042, B:22:0x0082, B:24:0x0086, B:27:0x0095, B:29:0x009b, B:31:0x00a8, B:32:0x00ac, B:34:0x00b0, B:35:0x00b9, B:37:0x00bf, B:39:0x00ce, B:41:0x00d5, B:43:0x00dd, B:44:0x00e9, B:46:0x00f1, B:49:0x00fc, B:51:0x0101, B:53:0x010f, B:55:0x0119, B:57:0x0127, B:58:0x012b, B:60:0x0133, B:62:0x013e, B:63:0x0142, B:66:0x0148, B:67:0x014f, B:69:0x0158, B:72:0x0162, B:73:0x0183, B:75:0x018c, B:77:0x0190, B:79:0x019a, B:80:0x019e, B:82:0x01a6, B:84:0x01b5, B:85:0x01b9, B:88:0x01bf, B:89:0x01c6, B:91:0x01cc, B:93:0x01d5, B:96:0x01df, B:97:0x0200, B:48:0x00f7, B:100:0x020c, B:102:0x0214, B:104:0x0218, B:107:0x024d, B:122:0x02a0, B:109:0x025f, B:110:0x0273, B:112:0x0279, B:114:0x0283, B:115:0x0287, B:119:0x0294, B:121:0x029b), top: B:128:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(X.C1821260xNx r19) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter.LIZ(X.0xNx):void");
    }

    public final void LIZJ(String key, InterfaceC1821100xNh xrChatMsgListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(xrChatMsgListener, "xrChatMsgListener");
        this.LIZIZ.put(key, xrChatMsgListener);
    }
}
