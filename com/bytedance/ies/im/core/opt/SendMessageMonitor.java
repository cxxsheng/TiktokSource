package com.bytedance.ies.im.core.opt;

import X.C1354600lFH;
import X.C1754270vdu;
import X.C20437514rK;
import X.C20437814rN;
import X.C20437914rO;
import X.C20440214rl;
import X.InterfaceC20352914dg;
import X.InterfaceC20440314rm;
import X.InterfaceC20452714tm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.ies.im.core.model.CheckExtra;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SendMessageMonitor implements InterfaceC20352914dg, InterfaceC20452714tm, InterfaceC20440314rm {
    public static final SendMessageMonitor a = new SendMessageMonitor();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(235));

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ws state changed: ");
        sb.append(stateInfo);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect event: ");
        sb.append(str);
        LJFF(StringBuilderCache.release(sb));
    }

    public static CheckExtra LIZLLL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (CheckExtra) C20437514rK.LIZ(CheckExtra.class, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.op.sen43", "pachme", "java/lang/Throwable", ProfileManager.VERSION);
            C20437814rN.LIZLLL();
            IMLog.e("iesimcore", th);
            return null;
        }
    }

    public final void LJFF(String str) {
        synchronized (this) {
            a.getClass();
            Lazy lazy = b;
            if (((LinkedList) lazy.getValue()).size() >= 100) {
                ((LinkedList) lazy.getValue()).remove(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(":  ");
            sb.append(str);
            ((LinkedList) lazy.getValue()).add(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
    }

    @Override // X.InterfaceC20440314rm
    public final void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token changed: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        LJFF(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String type, String extra) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedback: ");
        sb.append(type);
        sb.append(", ");
        sb.append(extra);
        c20437914rO.LIZJ("IMErrorMonitor", StringBuilderCache.release(sb));
        C20437814rN.LIZLLL();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.feedbackIm(type, extra);
        }
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account changed: ");
        sb.append(type);
        sb.append(", ");
        if (c20440214rl != null) {
            str = c20440214rl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        LJFF(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0184  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.im.core.model.Message r10, com.bytedance.im.core.model.IMError r11) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.im.core.opt.SendMessageMonitor.LIZJ(com.bytedance.im.core.model.Message, com.bytedance.im.core.model.IMError):void");
    }
}
