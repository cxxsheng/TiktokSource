package com.ss.android.ugc.aweme.im.sdk.core.task2;

import X.AbstractC20457614uZ;
import X.C1723450uqC;
import X.C20433614qh;
import X.InterfaceC20413214nP;
import X.InterfaceC20457214uV;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS473S0100000_41;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.registry.IMTemplateManager;
import com.ss.android.ugc.aweme.im.sdk.core.task2.PreloadTaskHelp;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS38S0000100_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PreloadTaskHelp {
    public static volatile boolean LIZIZ;
    public static final Object LIZ = new Object();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(404));

    @JvmStatic
    public static final void LIZJ() {
        if (!LIZIZ) {
            synchronized (LIZ) {
                if (!LIZIZ) {
                    if (IMTaskLog.LIZ) {
                        IMTaskLog.LIZ("markPreloadDone()");
                    }
                    LIZIZ = true;
                    InterfaceC20457214uV handler = (InterfaceC20457214uV) LIZJ.getValue();
                    int i = IMTaskTrigger.LIZ;
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    IMTaskTrigger.LIZIZ.remove(handler);
                    PlatformAbility.LIZIZ.getPerfOpt().LJJJJLI();
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZ(long j) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executePreloadWorkV1(): delay=");
            sb.append(j);
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        Observable.just(1).delay(j, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).map(new AFunctionS473S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(38), 2)).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(39), 27), new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(40), 27));
    }

    @JvmStatic
    public static final void LIZLLL(long j) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadOtherWorkAsync(): delay=");
            sb.append(j);
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        Observable.just(1).delay(j, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).map(new AFunctionS473S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(41), 2)).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(42), 27), new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(43), 27));
    }

    @JvmStatic
    public static final void LIZIZ(long j, final long j2, final long j3) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executePreloadWorkV2(): delay=");
            sb.append(j);
            sb.append(", short=");
            sb.append(j2);
            sb.append(", long=");
            sb.append(j3);
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        Observable.just(1).delay(j, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).map(new AFunctionS473S0100000_41((Function1) new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.task2.PreloadTaskHelp$executePreloadWorkV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!PreloadTaskHelp.LIZIZ) {
                    final long j4 = j2;
                    final long j5 = j3;
                    if (IMTaskLog.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("observeUnreadCount(): shortDelay=");
                        sb2.append(j4);
                        sb2.append(", longDelay=");
                        sb2.append(j5);
                        IMTaskLog.LIZ(StringBuilderCache.release(sb2));
                    }
                    InterfaceC20413214nP interfaceC20413214nP = new InterfaceC20413214nP() { // from class: X.14uT
                        @Override // X.InterfaceC20413214nP
                        public final void LIZ(UnreadLoadMetrics metrics) {
                            long j6;
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            if (PreloadTaskHelp.LIZIZ) {
                                C1723450uqC.LIZ().LJJIFFI(this, false);
                                return;
                            }
                            if (!C1723450uqC.LIZ().LJIJJ()) {
                                return;
                            }
                            C1723450uqC.LIZ().LJJIFFI(this, false);
                            long jLJIJI = C1723450uqC.LIZ().LJIJI(null);
                            if (IMTaskLog.LIZ) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("observeUnreadCount(): count=");
                                sb3.append(jLJIJI);
                                IMTaskLog.LIZ(StringBuilderCache.release(sb3));
                            }
                            if (jLJIJI > 0) {
                                j6 = j4;
                            } else {
                                j6 = j5;
                            }
                            PreloadTaskHelp.LIZLLL(j6);
                        }
                    };
                    C1723450uqC.LIZ().getClass();
                    C20433614qh.LJ().LLZZZZ(interfaceC20413214nP);
                    ((AbstractC20457614uZ) IMTemplateManager.LIZ.getValue()).run();
                }
                return Unit.INSTANCE;
            }
        }, 2)).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS38S0000100_41(j3, 0), 27), new AConsumerS128S0100000_41((Function1) new ALambdaS38S0000100_41(j2, 1), 27));
    }
}
