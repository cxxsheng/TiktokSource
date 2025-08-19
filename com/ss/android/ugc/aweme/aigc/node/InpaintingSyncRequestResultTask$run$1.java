package com.ss.android.ugc.aweme.aigc.node;

import X.C0GHA;
import X.C0R93;
import X.C2268221DjV;
import X.C420110GSo;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.node.InpaintingSyncRequestResultTask$run$1", f = "InpaintingSyncRequestResultTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InpaintingSyncRequestResultTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ AigcProcessRequest $reqParam;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InpaintingSyncRequestResultTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintingSyncRequestResultTask$run$1(AigcProcessRequest aigcProcessRequest, InpaintingSyncRequestResultTask inpaintingSyncRequestResultTask, C0R93 c0r93, Continuation<? super InpaintingSyncRequestResultTask$run$1> continuation) {
        super(2, continuation);
        this.$reqParam = aigcProcessRequest;
        this.this$0 = inpaintingSyncRequestResultTask;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InpaintingSyncRequestResultTask$run$1(this.$reqParam, this.this$0, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        InpaintingSyncRequestResultTask inpaintingSyncRequestResultTask;
        C0R93 c0r93;
        String taskIdImpl;
        boolean z;
        Integer numBoxInt;
        Integer numBoxInt2;
        Integer numBoxInt3;
        Integer numBoxInt4;
        Integer numBoxInt5;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        try {
            if (i != 0) {
                if (i == 1) {
                    c0r93 = (C0R93) this.L$1;
                    inpaintingSyncRequestResultTask = (InpaintingSyncRequestResultTask) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AigcProcessRequest aigcProcessRequest = this.$reqParam;
                inpaintingSyncRequestResultTask = this.this$0;
                c0r93 = this.$nodeCallback;
                C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
                this.L$0 = inpaintingSyncRequestResultTask;
                this.L$1 = c0r93;
                this.label = 1;
                obj = c0ghaLIZIZ.LJ(null, aigcProcessRequest, false, false, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) obj;
            String statusMsgImpl = null;
            if (aigcProcessResponse != null) {
                taskIdImpl = aigcProcessResponse.getTaskIdImpl();
            } else {
                taskIdImpl = null;
            }
            inpaintingSyncRequestResultTask.c.LIZ.invoke(taskIdImpl);
            inpaintingSyncRequestResultTask.c.LIZIZ.invoke("");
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
                    sb.append(inpaintingSyncRequestResultTask.d);
                    sb.append(" Failed, 输入图片有误: code=");
                    if (aigcProcessResponse == null) {
                        numBoxInt5 = null;
                    } else {
                        numBoxInt5 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                    }
                    sb.append(numBoxInt5);
                    sb.append(",msg=");
                    if (aigcProcessResponse != null) {
                        statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
                    }
                    sb.append(statusMsgImpl);
                    c0r93.LIZJ(-10004, new Throwable(StringBuilderCache.release(sb)));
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
                        sb2.append(inpaintingSyncRequestResultTask.d);
                        sb2.append(" Failed, 当前图片不可用，请更换图片: code=");
                        if (aigcProcessResponse == null) {
                            numBoxInt4 = null;
                        } else {
                            numBoxInt4 = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
                        }
                        sb2.append(numBoxInt4);
                        sb2.append(",msg=");
                        if (aigcProcessResponse != null) {
                            statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
                        }
                        sb2.append(statusMsgImpl);
                        c0r93.LIZJ(-10005, new Throwable(StringBuilderCache.release(sb2)));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(inpaintingSyncRequestResultTask.d);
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
                        if (aigcProcessResponse != null) {
                            statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
                        }
                        sb3.append(statusMsgImpl);
                        c0r93.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb3)));
                    }
                }
            } else {
                inpaintingSyncRequestResultTask.c.LIZJ.invoke(inpaintingSyncRequestResultTask.d, aigcProcessResponse, c0r93);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.nod.InpaintingSyncRequestResultTask$run$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C0R93 c0r932 = this.$nodeCallback;
        InpaintingSyncRequestResultTask inpaintingSyncRequestResultTask2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(inpaintingSyncRequestResultTask2.d);
            sb4.append(" Failed, exception: ");
            sb4.append(thM1869exceptionOrNullimpl.getMessage());
            c0r932.LIZJ(-10007, new Throwable(StringBuilderCache.release(sb4)));
        }
        return Unit.INSTANCE;
    }
}
