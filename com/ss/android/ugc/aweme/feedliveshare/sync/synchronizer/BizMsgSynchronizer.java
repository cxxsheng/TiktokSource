package com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer;

import X.AnonymousClass1477;
import X.AnonymousClass1485;
import X.AnonymousClass1489;
import X.C147B;
import X.C147C;
import X.C147M;
import X.C147P;
import X.C147Q;
import X.C147Y;
import X.C148A;
import X.C148S;
import X.C202558147l;
import X.C202561147o;
import X.InterfaceC202552147f;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class BizMsgSynchronizer {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC202552147f LIZ;
    public C147B LIZIZ;
    public final Lazy LIZJ;
    public final C202561147o LIZLLL;

    public abstract boolean LIZ(Msg msg);

    public abstract boolean LIZJ(C202558147l c202558147l);

    public void LJII(boolean z) {
    }

    public abstract void LJIIIIZZ(Msg msg);

    public void LJIILIIL(PageDataParam pageDataParam) {
    }

    public void LIZIZ() {
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LIZJ(1, this.LIZLLL);
            c147c.LIZJ(2, this.LIZLLL);
        }
    }

    public void LJIIJJI() {
        C147B c147b = this.LIZIZ;
        if (c147b != null) {
            c147b.LIZIZ();
            c147b.LIZJ = null;
            c147b.LIZ = null;
            c147b.LIZIZ = null;
        }
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LJ(this.LIZLLL);
        }
    }

    public final boolean LJI() {
        C147B c147b = this.LIZIZ;
        if (c147b instanceof AnonymousClass1485) {
            return false;
        }
        if ((c147b instanceof OperatorSyncNotifier) && c147b != null) {
            c147b.LIZIZ();
            c147b.LIZJ = null;
            c147b.LIZ = null;
            c147b.LIZIZ = null;
        }
        LJII(false);
        C147P.LIZLLL("become no operate");
        final InterfaceC202552147f interfaceC202552147f = this.LIZ;
        final C147C c147c = AnonymousClass1477.f;
        this.LIZIZ = new C147B(this, interfaceC202552147f, c147c) { // from class: X.1485
        };
        return true;
    }

    public final void LJIILJJIL(C202558147l c202558147l) {
        String aid;
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null) {
            Aweme currentAweme = interfaceC202552147f.getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC202552147f.LJ(aid);
        }
        C147B c147b = this.LIZIZ;
        if (c147b != null) {
            c147b.LJI(c202558147l);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.147o] */
    public BizMsgSynchronizer(InterfaceC202552147f provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer$playProgressGapMax$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(SettingsManager.getInstance().getLongValue("co_play_watch_progress_gap_max", 1000L));
            }
        });
        this.LIZLLL = new C148S() { // from class: X.147o
            @Override // X.C148S
            public final void LJII(Msg msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (C148D.LIZ()) {
                    IMLog.i("MsgLogger", "");
                }
                this.LIZ.LJIIIZ(msg);
            }
        };
        this.LIZ = provider;
    }

    public final boolean LJIIL(Msg msg) {
        Integer numLIZJ;
        Aweme awemeLIZ;
        String first;
        Pair<String, String> curAweIdFromAnchor;
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null && (numLIZJ = interfaceC202552147f.LIZJ()) != null) {
            int iIntValue = numLIZJ.intValue();
            InterfaceC202552147f interfaceC202552147f2 = this.LIZ;
            String aid = null;
            if (interfaceC202552147f2 != null) {
                awemeLIZ = interfaceC202552147f2.LIZ(Integer.valueOf(iIntValue));
            } else {
                awemeLIZ = null;
            }
            if (msg != null && (curAweIdFromAnchor = msg.getCurAweIdFromAnchor()) != null) {
                first = curAweIdFromAnchor.getFirst();
            } else {
                first = null;
            }
            if (awemeLIZ != null) {
                aid = awemeLIZ.getAid();
            }
            return TextUtils.equals(first, aid);
        }
        return false;
    }

    public final void LJIIJ(C202558147l c202558147l) {
        String aid;
        if (c202558147l.LIZ != null || c202558147l.LIZJ != null || Intrinsics.areEqual(c202558147l.LIZIZ, Boolean.TRUE)) {
            C147Q.LIZIZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local action = ");
            sb.append(c202558147l);
            sb.append(" prepare send time = ");
            sb.append(C147Q.LIZIZ());
            C147P.LIZLLL(StringBuilderCache.release(sb));
            if (LIZJ(c202558147l)) {
                if (LJ(Boolean.FALSE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mark is operate because local operate = ");
                    sb2.append(c202558147l);
                    C147P.LIZLLL(StringBuilderCache.release(sb2));
                }
                InterfaceC202552147f interfaceC202552147f = this.LIZ;
                if (interfaceC202552147f != null) {
                    Aweme currentAweme = interfaceC202552147f.getCurrentAweme();
                    if (currentAweme != null) {
                        aid = currentAweme.getAid();
                    } else {
                        aid = null;
                    }
                    interfaceC202552147f.LJ(aid);
                }
                C147B c147b = this.LIZIZ;
                if (c147b != null) {
                    c147b.LJI(c202558147l);
                }
            }
        }
    }

    public static boolean LIZLLL(Msg msg) {
        if (msg != null) {
            Integer cmd = msg.getCmd();
            if (cmd != null) {
                if (cmd.intValue() == 1) {
                    return new C148A().LIZ(msg);
                }
                if (cmd.intValue() == 2) {
                    return new AnonymousClass1489().LIZ(msg);
                }
                if (cmd.intValue() == 3) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
                if (cmd.intValue() == 4) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
                if (cmd.intValue() == 5) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
                if (cmd.intValue() == 6) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
                if (cmd.intValue() == 7) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
                if (cmd.intValue() == 8) {
                    return C147Q.LIZJ(msg, Boolean.TRUE);
                }
            }
            return new C148A().LIZ(msg);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJ(Boolean bool) {
        C147B c147b = this.LIZIZ;
        if (c147b instanceof OperatorSyncNotifier) {
            return false;
        }
        if ((c147b instanceof AnonymousClass1485) && c147b != null) {
            c147b.LIZIZ();
            c147b.LIZJ = null;
            c147b.LIZ = null;
            c147b.LIZIZ = null;
        }
        LJII(true);
        C147P.LIZLLL("become operate");
        OperatorSyncNotifier operatorSyncNotifier = new OperatorSyncNotifier(this, this.LIZ, AnonymousClass1477.f);
        C147P.LIZLLL("startIntervalSyncMsg");
        C147C c147c = operatorSyncNotifier.LIZJ;
        if (c147c != null) {
            Integer num = 100;
            Object value = operatorSyncNotifier.LJ.getValue();
            Long lValueOf = Long.valueOf(((Number) operatorSyncNotifier.LJFF.getValue()).longValue());
            if (!c147c.a) {
                C147P.LIZ("MsgCenter", "interval() hasBind is FALSE");
            } else {
                C147M c147m = c147c.e;
                if (c147m != null && !c147m.d.containsKey(num) && num != null && value != null && lValueOf != null) {
                    c147m.LIZ();
                    c147m.d.put(num, value);
                    c147m.e.put(num, lValueOf);
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        C147Y c147y = c147m.c;
                        if (c147y != null) {
                            c147y.sendEmptyMessage(num.intValue());
                        }
                    } else {
                        C147Y c147y2 = c147m.c;
                        if (c147y2 != null) {
                            c147y2.sendEmptyMessageDelayed(num.intValue(), lValueOf.longValue());
                        }
                    }
                    if (c147m.c == null) {
                        C147P.LIZ("MsgExecutor", "interval() handler is null");
                    }
                }
            }
        }
        this.LIZIZ = operatorSyncNotifier;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x036b A[LOOP:0: B:173:0x0337->B:189:0x036b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIIZ(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r12) {
        /*
            Method dump skipped, instructions count: 951
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer.LJIIIZ(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg):void");
    }
}
