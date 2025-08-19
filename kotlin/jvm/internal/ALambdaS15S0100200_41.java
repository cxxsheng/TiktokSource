package kotlin.jvm.internal;

import X.AbstractC20457614uZ;
import X.C1723450uqC;
import X.C20433614qh;
import X.InterfaceC20413214nP;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ALambdaS15S0100200_41 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0100200_41 aLambdaS15S0100200_41) {
        ((DBServiceImplV4) aLambdaS15S0100200_41.l0).LJLJLLL().LJI(aLambdaS15S0100200_41.j2, aLambdaS15S0100200_41.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0100200_41 aLambdaS15S0100200_41) {
        ExecutorService executorServiceLIZLLL = IMTaskHelper.LIZLLL();
        final long j = aLambdaS15S0100200_41.j2;
        final long j2 = aLambdaS15S0100200_41.j1;
        final AbstractC20457614uZ abstractC20457614uZ = (AbstractC20457614uZ) aLambdaS15S0100200_41.l0;
        executorServiceLIZLLL.submit(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.core.task2.DefaultTriggerHandler$executePreloadTaskWithUnreadCheckFirst$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final long j3 = j;
                final long j4 = j2;
                if (IMTaskLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeUnreadCount(): shortDelay=");
                    sb.append(j3);
                    sb.append(", longDelay=");
                    sb.append(j4);
                    IMTaskLog.LIZ(StringBuilderCache.release(sb));
                }
                InterfaceC20413214nP interfaceC20413214nP = new InterfaceC20413214nP() { // from class: X.14uW
                    @Override // X.InterfaceC20413214nP
                    public final void LIZ(UnreadLoadMetrics metrics) {
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        if (!C1723450uqC.LIZ().LJIJJ()) {
                            return;
                        }
                        C1723450uqC.LIZ().LJJIFFI(this, false);
                        ExecutorService executorServiceLIZLLL2 = IMTaskHelper.LIZLLL();
                        final long j5 = j3;
                        final long j6 = j4;
                        executorServiceLIZLLL2.submit(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.core.task2.DefaultTriggerHandler$observeUnreadCount$1$onUpdate$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                long j7;
                                long jLJIJI = C1723450uqC.LIZ().LJIJI(null);
                                if (IMTaskLog.LIZ) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("observeUnreadCount(): count=");
                                    sb2.append(jLJIJI);
                                    IMTaskLog.LIZ(StringBuilderCache.release(sb2));
                                }
                                if (jLJIJI > 0) {
                                    j7 = j5;
                                } else {
                                    j7 = j6;
                                }
                                IMTaskHelper.LIZ(j7, AFLambdaS339S0000000_41.get$arr$(401));
                            }
                        });
                    }
                };
                C1723450uqC.LIZ().getClass();
                C20433614qh.LJ().LLZZZZ(interfaceC20413214nP);
                abstractC20457614uZ.run();
                IMTaskHelper.LIZ(j2, AFLambdaS339S0000000_41.get$arr$(400));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0100200_41(long j, long j2, AbstractC20457614uZ abstractC20457614uZ, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.j1 = j2;
        this.l0 = abstractC20457614uZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0100200_41(DBServiceImplV4 dBServiceImplV4, long j, long j2, int i) {
        super(0);
        this.$t = i;
        this.l0 = dBServiceImplV4;
        this.j2 = j;
        this.j1 = j2;
    }
}
