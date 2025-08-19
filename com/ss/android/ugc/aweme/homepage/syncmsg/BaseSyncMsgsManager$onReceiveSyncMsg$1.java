package com.ss.android.ugc.aweme.homepage.syncmsg;

import X.AbstractC853360XSx;
import X.C1AS5;
import X.C852660XQf;
import X.C853370XSy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.syncmsg.BaseSyncMsgsManager$onReceiveSyncMsg$1", f = "BaseSyncMsgsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class BaseSyncMsgsManager$onReceiveSyncMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C852660XQf> $msgs;
    public final /* synthetic */ long $version;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbstractC853360XSx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSyncMsgsManager$onReceiveSyncMsg$1(AbstractC853360XSx abstractC853360XSx, List<C852660XQf> list, long j, Continuation<? super BaseSyncMsgsManager$onReceiveSyncMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractC853360XSx;
        this.$msgs = list;
        this.$version = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseSyncMsgsManager$onReceiveSyncMsg$1 baseSyncMsgsManager$onReceiveSyncMsg$1 = new BaseSyncMsgsManager$onReceiveSyncMsg$1(this.this$0, this.$msgs, this.$version, continuation);
        baseSyncMsgsManager$onReceiveSyncMsg$1.L$0 = obj;
        return baseSyncMsgsManager$onReceiveSyncMsg$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            AbstractC853360XSx abstractC853360XSx = this.this$0;
            Object obj2 = abstractC853360XSx.LIZLLL;
            List<C852660XQf> list = this.$msgs;
            long j = this.$version;
            synchronized (obj2) {
                for (C852660XQf c852660XQf : list) {
                    c852660XQf.LJFF(j);
                    int iLJIIIZ = AbstractC853360XSx.LJIIIZ(c852660XQf.LIZIZ(), c852660XQf.LIZ(), c852660XQf.LJ(), c852660XQf.LIZLLL());
                    if (iLJIIIZ != 0) {
                        new ALambdaS545S0200000_20(abstractC853360XSx, c852660XQf, 70);
                        C853370XSy.LIZJ(false, iLJIIIZ, c852660XQf, 0L);
                        C1AS5 c1as5 = C1AS5.LIZIZ;
                        String strLJII = abstractC853360XSx.LJII();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("msg data verify failed. version:");
                        sb.append(j);
                        sb.append(", cmd:");
                        sb.append(c852660XQf.LIZIZ());
                        sb.append(", res:");
                        sb.append(c852660XQf.LIZLLL());
                        c1as5.LJIIIIZZ(strLJII, StringBuilderCache.release(sb));
                    } else if (abstractC853360XSx.LJIIJ(c852660XQf)) {
                        new ALambdaS545S0200000_20(abstractC853360XSx, c852660XQf, 71);
                        abstractC853360XSx.LIZIZ.LIZIZ(c852660XQf);
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3(abstractC853360XSx, c852660XQf, null), 2, null);
                    } else {
                        new ALambdaS545S0200000_20(abstractC853360XSx, c852660XQf, 72);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
