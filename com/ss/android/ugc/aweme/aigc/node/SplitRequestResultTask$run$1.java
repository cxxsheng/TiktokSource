package com.ss.android.ugc.aweme.aigc.node;

import X.C0GHA;
import X.C0R93;
import X.C2268221DjV;
import X.C420110GSo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.node.SplitRequestResultTask$run$1", f = "SplitRequestResultTask.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SplitRequestResultTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessRequest $aigcProcessRequest;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ long $startTime;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ SplitRequestResultTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitRequestResultTask$run$1(AigcProcessRequest aigcProcessRequest, SplitRequestResultTask splitRequestResultTask, long j, C0R93 c0r93, Continuation<? super SplitRequestResultTask$run$1> continuation) {
        super(2, continuation);
        this.$aigcProcessRequest = aigcProcessRequest;
        this.this$0 = splitRequestResultTask;
        this.$startTime = j;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplitRequestResultTask$run$1(this.$aigcProcessRequest, this.this$0, this.$startTime, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        SplitRequestResultTask splitRequestResultTask;
        long j;
        C0R93 c0r93;
        String taskIdImpl;
        boolean z;
        String binaryDataImpl;
        Collection<List<AigcResource>> collectionValues;
        List list;
        AigcResource aigcResource;
        Integer numBoxInt;
        Integer numBoxInt2;
        Integer numBoxInt3;
        String statusMsgImpl;
        Integer numBoxInt4;
        String statusMsgImpl2;
        Integer numBoxInt5;
        String statusMsgImpl3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    j = this.J$0;
                    c0r93 = (C0R93) this.L$1;
                    splitRequestResultTask = (SplitRequestResultTask) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AigcProcessRequest aigcProcessRequest = this.$aigcProcessRequest;
                splitRequestResultTask = this.this$0;
                j = this.$startTime;
                c0r93 = this.$nodeCallback;
                C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
                this.L$0 = splitRequestResultTask;
                this.L$1 = c0r93;
                this.J$0 = j;
                this.label = 1;
                obj = c0ghaLIZIZ.LJ(null, aigcProcessRequest, false, false, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) obj;
            if (aigcProcessResponse != null) {
                taskIdImpl = aigcProcessResponse.getTaskIdImpl();
            } else {
                taskIdImpl = null;
            }
            splitRequestResultTask.c.LIZJ.invoke(Boxing.boxLong(System.currentTimeMillis() - j));
            splitRequestResultTask.c.LIZ.invoke(taskIdImpl);
            splitRequestResultTask.c.LIZIZ.invoke("");
            if (aigcProcessResponse == null || aigcProcessResponse.getStatusCodeImpl() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (aigcProcessResponse == null) {
                    numBoxInt = null;
                } else {
                    numBoxInt = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                }
                if (C420110GSo.LIZ(numBoxInt)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(splitRequestResultTask.d);
                    sb.append(" Failed, 输入图片有误: code=");
                    if (aigcProcessResponse == null) {
                        numBoxInt5 = null;
                    } else {
                        numBoxInt5 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                    }
                    sb.append(numBoxInt5);
                    sb.append(",msg=");
                    if (aigcProcessResponse == null) {
                        statusMsgImpl3 = null;
                    } else {
                        statusMsgImpl3 = aigcProcessResponse.getStatusMsgImpl();
                    }
                    sb.append(statusMsgImpl3);
                    c0r93.LIZJ(-10002, new Throwable(StringBuilderCache.release(sb)));
                } else {
                    if (aigcProcessResponse == null) {
                        numBoxInt2 = null;
                    } else {
                        numBoxInt2 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                    }
                    IntRange intRange = new IntRange(23001, 23011);
                    if (numBoxInt2 == null || !intRange.contains(numBoxInt2.intValue())) {
                        z2 = false;
                    }
                    if (z2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(splitRequestResultTask.d);
                        sb2.append(" Failed, 当前图片不可用，请更换图片: code=");
                        if (aigcProcessResponse == null) {
                            numBoxInt4 = null;
                        } else {
                            numBoxInt4 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                        }
                        sb2.append(numBoxInt4);
                        sb2.append(",msg=");
                        if (aigcProcessResponse == null) {
                            statusMsgImpl2 = null;
                        } else {
                            statusMsgImpl2 = aigcProcessResponse.getStatusMsgImpl();
                        }
                        sb2.append(statusMsgImpl2);
                        c0r93.LIZJ(-10003, new Throwable(StringBuilderCache.release(sb2)));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(splitRequestResultTask.d);
                        sb3.append(" Failed, logId: ");
                        sb3.append("");
                        sb3.append(", taskId: ");
                        sb3.append(taskIdImpl);
                        sb3.append(", statusCode: ");
                        if (aigcProcessResponse == null) {
                            numBoxInt3 = null;
                        } else {
                            numBoxInt3 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                        }
                        sb3.append(numBoxInt3);
                        sb3.append("; statusMsg: ");
                        if (aigcProcessResponse == null) {
                            statusMsgImpl = null;
                        } else {
                            statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
                        }
                        sb3.append(statusMsgImpl);
                        c0r93.LIZJ(-10006, new Throwable(StringBuilderCache.release(sb3)));
                    }
                }
            } else {
                splitRequestResultTask.c.LIZLLL.invoke(aigcProcessResponse.getTimeStatisticsImpl());
                Map<String, List<AigcResource>> resourceMapImpl = aigcProcessResponse.getResourceMapImpl();
                if (resourceMapImpl != null && (collectionValues = resourceMapImpl.values()) != null && (list = (List) CollectionsKt___CollectionsKt.firstOrNull(collectionValues)) != null && (aigcResource = (AigcResource) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                    binaryDataImpl = aigcResource.getBinaryDataImpl();
                } else {
                    binaryDataImpl = null;
                }
                if (binaryDataImpl == null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(splitRequestResultTask.d);
                    sb4.append(" Failed, logId: ");
                    sb4.append("");
                    sb4.append(", taskId: ");
                    sb4.append(taskIdImpl);
                    sb4.append(", outputBinary is null");
                    c0r93.LIZJ(-10006, new Throwable(StringBuilderCache.release(sb4)));
                } else {
                    splitRequestResultTask.c.LJ.invoke(splitRequestResultTask.d, binaryDataImpl, c0r93);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.nod.SplitRequestResultTask$run$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C0R93 c0r932 = this.$nodeCallback;
        SplitRequestResultTask splitRequestResultTask2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(splitRequestResultTask2.d);
            sb5.append(" Failed, Request Exception: ");
            sb5.append(thM1869exceptionOrNullimpl.getMessage());
            c0r932.LIZJ(-10006, new Throwable(StringBuilderCache.release(sb5)));
        }
        return Unit.INSTANCE;
    }
}
