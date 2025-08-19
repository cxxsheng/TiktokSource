package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl;

import X.C0GNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2", f = "TemplateQueryTaskListUtil.kt", i = {0}, l = {139}, m = "invokeSuspend", n = {"tasks"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Pair<AICreationTaskInfo, AigcProcessTaskInfoResponse>> $dataList;
    public final /* synthetic */ C0GNG $procedure;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2(List<Pair<AICreationTaskInfo, AigcProcessTaskInfoResponse>> list, C0GNG c0gng, Continuation<? super TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2> continuation) {
        super(2, continuation);
        this.$dataList = list;
        this.$procedure = c0gng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2 templateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2 = new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2(this.$dataList, this.$procedure, continuation);
        templateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2.L$0 = obj;
        return templateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ?? r2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = r2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList2 = new ArrayList();
            List<Pair<AICreationTaskInfo, AigcProcessTaskInfoResponse>> list = this.$dataList;
            C0GNG c0gng = this.$procedure;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) pair.getFirst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[process_query_list] dealAigcResultAndUpdateStatus tas:");
                sb.append(aICreationTaskInfo);
                ToolsUtilKt.LJI(StringBuilderCache.release(sb));
                int taskStatus = aICreationTaskInfo.getTaskStatus();
                if (taskStatus != -1) {
                    if (taskStatus == 3) {
                        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) pair.getSecond();
                        Map<String, List<AigcResource>> resourceMapImpl = aigcProcessTaskInfoResponse.getResourceMapImpl();
                        if (resourceMapImpl != null && !resourceMapImpl.isEmpty()) {
                            if (aICreationTaskInfo.getAigcType() == 7) {
                                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2(aICreationTaskInfo, aigcProcessTaskInfoResponse, c0gng, null), 3, null));
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[process_query_list] downloadAigcResultAndUpdateStatus resourceMap is null taskInfo:");
                            sb2.append(aICreationTaskInfo);
                            ToolsUtilKt.LJI(StringBuilderCache.release(sb2));
                        }
                    }
                } else if (aICreationTaskInfo.getAigcType() == 7) {
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1(aICreationTaskInfo, null), 3, null));
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[process_query_list] dealAigcResultAndUpdateStatus await before ");
            sb3.append(arrayList2.size());
            ToolsUtilKt.LJI(StringBuilderCache.release(sb3));
            this.L$0 = arrayList2;
            this.label = 1;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
            arrayList = arrayList2;
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[process_query_list] dealAigcResultAndUpdateStatus await end ");
        sb4.append(arrayList.size());
        ToolsUtilKt.LJI(StringBuilderCache.release(sb4));
        return Unit.INSTANCE;
    }
}
