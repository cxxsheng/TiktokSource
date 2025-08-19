package com.ss.android.ugc.aweme.homepage.syncmsg;

import X.AbstractC853360XSx;
import X.C0XT1;
import X.C1AS5;
import X.C852660XQf;
import X.C853370XSy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.syncmsg.BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3", f = "BaseSyncMsgsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C852660XQf $newMsg;
    public int label;
    public final /* synthetic */ AbstractC853360XSx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3(AbstractC853360XSx abstractC853360XSx, C852660XQf c852660XQf, Continuation<? super BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3> continuation) {
        super(2, continuation);
        this.this$0 = abstractC853360XSx;
        this.$newMsg = c852660XQf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3(this.this$0, this.$newMsg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC853360XSx abstractC853360XSx = this.this$0;
            HashSet<C0XT1> hashSet = abstractC853360XSx.LIZ;
            C852660XQf c852660XQf = this.$newMsg;
            Iterator<C0XT1> it = hashSet.iterator();
            while (it.hasNext()) {
                C0XT1 next = it.next();
                if (next.LIZ() == c852660XQf.LIZIZ()) {
                    try {
                        next.LIZIZ(c852660XQf);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.syn1.BaseSyncMsgsManager$onReceiveSyncMsg$1$1$1$3", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1AS5 c1as5 = C1AS5.LIZIZ;
                        String strLJII = abstractC853360XSx.LJII();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handler onReceiveMsg, cmd:");
                        sb.append(c852660XQf.LIZIZ());
                        sb.append(", res:");
                        sb.append(c852660XQf.LIZLLL());
                        c1as5.LIZIZ(strLJII, StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
                    }
                }
            }
            C853370XSy.LIZJ(true, 0, this.$newMsg, 0L);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
