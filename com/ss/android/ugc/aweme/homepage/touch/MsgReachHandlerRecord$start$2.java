package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC547520LSp;
import X.C0LXB;
import X.C1021060cZJ;
import X.C1021510ca2;
import X.C547510LSo;
import X.C547530LSq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$start$2", f = "MFMsgReachComponent.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {450, 451, 453, 455}, m = "invokeSuspend", n = {"index", "startMillis", "index", "startMillis", "index", "startMillis", "index", "startMillis"}, s = {"I$0", "J$0", "I$0", "J$0", "I$0", "J$0", "I$0", "J$0"})
/* loaded from: classes6.dex */
public final class MsgReachHandlerRecord$start$2 extends SuspendLambda implements Function2<IndexedValue<? extends AbstractC547520LSp>, Continuation<? super Unit>, Object> {
    public int I$0;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MsgReachHandlerRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandlerRecord$start$2(MsgReachHandlerRecord msgReachHandlerRecord, Continuation<? super MsgReachHandlerRecord$start$2> continuation) {
        super(2, continuation);
        this.this$0 = msgReachHandlerRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MsgReachHandlerRecord$start$2 msgReachHandlerRecord$start$2 = new MsgReachHandlerRecord$start$2(this.this$0, continuation);
        msgReachHandlerRecord$start$2.L$0 = obj;
        return msgReachHandlerRecord$start$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IndexedValue<? extends AbstractC547520LSp> indexedValue, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(indexedValue, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int index;
        long jCurrentTimeMillis;
        List<C1021060cZJ> list;
        String strRelease;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1 || i == 2 || i == 3 || i == 4) {
                    jCurrentTimeMillis = this.J$0;
                    index = this.I$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("====  [");
                        sb.append(index);
                        sb.append("]Handler Job Finished ");
                        sb.append(jCurrentTimeMillis2);
                        sb.append("ms  ====");
                        strRelease = StringBuilderCache.release(sb);
                    } catch (CancellationException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachHandlerRecord$start$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("====  [");
                        sb2.append(index);
                        sb2.append("]Handler Job Cancelled  ====");
                        ALog.e("MsgReachHandlerRecord", StringBuilderCache.release(sb2));
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("====  [");
                        sb3.append(index);
                        sb3.append("]Handler Job Finished ");
                        sb3.append(jCurrentTimeMillis3);
                        sb3.append("ms  ====");
                        strRelease = StringBuilderCache.release(sb3);
                        ALog.e("MsgReachHandlerRecord", strRelease);
                        return Unit.INSTANCE;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IndexedValue indexedValue = (IndexedValue) this.L$0;
                index = indexedValue.getIndex();
                AbstractC547520LSp abstractC547520LSp = (AbstractC547520LSp) indexedValue.getValue();
                jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("====  [");
                sb4.append(index);
                sb4.append("]Handler job Started ====");
                ALog.e("MsgReachHandlerRecord", StringBuilderCache.release(sb4));
                try {
                    if (abstractC547520LSp instanceof C547530LSq) {
                        MsgReachHandler msgReachHandler = this.this$0.LIZJ;
                        this.I$0 = index;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        if (msgReachHandler.LIZLLL(index, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (abstractC547520LSp instanceof C547510LSo) {
                        MsgReachHandler msgReachHandler2 = this.this$0.LIZJ;
                        String str = ((C547510LSo) abstractC547520LSp).LIZIZ;
                        int i2 = ((C547510LSo) abstractC547520LSp).LIZJ;
                        this.I$0 = index;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 2;
                        if (msgReachHandler2.LJIILL(index, i2, str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        C1021060cZJ c1021060cZJ = null;
                        if (abstractC547520LSp instanceof C0LXB) {
                            MsgReachHandler msgReachHandler3 = this.this$0.LIZJ;
                            C1021510ca2 c1021510ca2 = abstractC547520LSp.LIZ;
                            if (c1021510ca2 != null && (list = c1021510ca2.LIZJ) != null) {
                                c1021060cZJ = (C1021060cZJ) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                            }
                            long j = ((C0LXB) abstractC547520LSp).LIZIZ;
                            this.I$0 = index;
                            this.J$0 = jCurrentTimeMillis;
                            this.label = 3;
                            if (msgReachHandler3.LJIILLIIL(c1021060cZJ, index, j, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            C1021510ca2 c1021510ca22 = abstractC547520LSp.LIZ;
                            if (c1021510ca22 != null) {
                                MsgReachHandler msgReachHandler4 = this.this$0.LIZJ;
                                this.I$0 = index;
                                this.J$0 = jCurrentTimeMillis;
                                this.label = 4;
                                msgReachHandler4.getClass();
                                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new MsgReachHandler$process$2(c1021510ca22, msgReachHandler4, index, null), this);
                                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    objCoroutineScope = Unit.INSTANCE;
                                }
                                if (objCoroutineScope == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                    }
                    long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("====  [");
                    sb5.append(index);
                    sb5.append("]Handler Job Finished ");
                    sb5.append(jCurrentTimeMillis22);
                    sb5.append("ms  ====");
                    strRelease = StringBuilderCache.release(sb5);
                } catch (CancellationException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachHandlerRecord$start$2", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("====  [");
                    sb22.append(index);
                    sb22.append("]Handler Job Cancelled  ====");
                    ALog.e("MsgReachHandlerRecord", StringBuilderCache.release(sb22));
                    long jCurrentTimeMillis32 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append("====  [");
                    sb32.append(index);
                    sb32.append("]Handler Job Finished ");
                    sb32.append(jCurrentTimeMillis32);
                    sb32.append("ms  ====");
                    strRelease = StringBuilderCache.release(sb32);
                    ALog.e("MsgReachHandlerRecord", strRelease);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("====  [");
                    sb6.append(index);
                    sb6.append("]Handler Job Finished ");
                    sb6.append(jCurrentTimeMillis4);
                    sb6.append("ms  ====");
                    ALog.e("MsgReachHandlerRecord", StringBuilderCache.release(sb6));
                    throw th;
                }
            }
            ALog.e("MsgReachHandlerRecord", strRelease);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
