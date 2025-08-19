package com.ss.android.ugc.aweme.aigc;

import X.C0GFB;
import X.C0GFD;
import X.C416680GFj;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<? extends LocalAigcResource>>>, Object> {
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ boolean $enableFileNamePrefix;
    public final /* synthetic */ AigcProcessResponse $serverResponse;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1(AigcTaskServiceImpl aigcTaskServiceImpl, C0GFD c0gfd, String str, boolean z, AigcProcessResponse aigcProcessResponse, Continuation<? super AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1> continuation) {
        super(2, continuation);
        this.this$0 = aigcTaskServiceImpl;
        this.$commonConfig = c0gfd;
        this.$downloadDir = str;
        this.$enableFileNamePrefix = z;
        this.$serverResponse = aigcProcessResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1 aigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1 = new AigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1(this.this$0, this.$commonConfig, this.$downloadDir, this.$enableFileNamePrefix, this.$serverResponse, continuation);
        aigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1.L$0 = obj;
        return aigcTaskServiceImpl$aigcGenerate$1$1$downloadTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<? extends LocalAigcResource>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<AigcResource> list;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "download", null, null);
            AigcTaskServiceImpl aigcTaskServiceImpl = this.this$0;
            C0GFD c0gfd = this.$commonConfig;
            C0GFB c0gfb = new C0GFB(this.$downloadDir, this.$enableFileNamePrefix, this.$serverResponse.getTaskIdImpl());
            Map<String, List<AigcResource>> resourceMapImpl = this.$serverResponse.getResourceMapImpl();
            if (resourceMapImpl == null) {
                resourceMapImpl = MapsKt__MapsKt.emptyMap();
            }
            this.label = 1;
            obj = aigcTaskServiceImpl.LJII(coroutineScope, c0gfd, c0gfb, resourceMapImpl, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Map mutableMap = (Map) obj;
        Map<String, List<AigcResource>> resourceMapImpl2 = this.$serverResponse.getResourceMapImpl();
        Intrinsics.checkNotNullParameter(mutableMap, "<this>");
        if (resourceMapImpl2 != null && (list = resourceMapImpl2.get(AIGCResourceMapKey.TEXTS.getValue())) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C416680GFj.LIZ((AigcResource) it.next(), "", null));
            }
            mutableMap = MapsKt__MapsKt.toMutableMap(mutableMap);
            mutableMap.put(AIGCResourceMapKey.TEXTS, arrayList);
        }
        boolean zIsEmpty = mutableMap.isEmpty();
        AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "download", null, new ALambdaS80S0110000_9(zIsEmpty, (boolean) mutableMap, (Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>>) 0));
        return mutableMap;
    }
}
