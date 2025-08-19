package com.ss.android.ugc.aweme.common.circle;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes35.dex */
public final class CircleManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(167));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(168));

    public static void LIZ() {
    }

    public static boolean LIZIZ(Map map) {
        if (map != null && map.containsKey("default") && !map.containsKey("value")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0487 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0304 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a1 A[LOOP:1: B:72:0x019b->B:74:0x01a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025a A[EDGE_INSN: B:266:0x025a->B:99:0x025a BREAK  A[LOOP:8: B:82:0x01ee->B:98:0x0257]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.util.Map r20, X.C19382510lY r21) {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.circle.CircleManager.LIZJ(java.util.Map, X.10lY):boolean");
    }

    public static void LIZLLL(final int i, final long j, final Object obj, final String str, final String str2, final String str3, final boolean z) {
        final long jNanoTime = System.nanoTime() / 1000;
        Task.callInBackground(new Callable() { // from class: X.0jiE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strRelease;
                int iIntValue;
                if (i == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("original: ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getStringValue(C02F2.INSTANCE, str, "defVal"));
                    sb.append("; err configJson: ");
                    sb.append(str2);
                    sb.append("; errMsg: ");
                    sb.append(str3);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = str3;
                }
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("exp_value", FormatExtensionKtKt.toJSONString(obj));
                String str4 = str;
                if (str4 == null) {
                    str4 = "";
                }
                eventJsonBuilderNewBuilder.addValuePair("key", str4);
                C12NW c12nw = C12NX.LIZ;
                if (c12nw != null) {
                    iIntValue = c12nw.LIZIZ.invoke().intValue();
                } else {
                    iIntValue = 0;
                }
                eventJsonBuilderNewBuilder.addValuePair("friend_count", Integer.valueOf(iIntValue));
                eventJsonBuilderNewBuilder.addValuePair("cost", Long.valueOf(jNanoTime - j));
                eventJsonBuilderNewBuilder.addValuePair("err_msg", strRelease);
                if (z) {
                    C1285320jRX c1285320jRX = new C1285320jRX();
                    c1285320jRX.LIZ = "user_label_exp_parse_result";
                    c1285320jRX.LIZJ = eventJsonBuilderNewBuilder.build();
                    c1285320jRX.LIZIZ = i;
                    ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
                }
                eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
                ALog.i("CircleManager", FormatExtensionKtKt.toJSONString(eventJsonBuilderNewBuilder));
                return Unit.INSTANCE;
            }
        });
    }
}
