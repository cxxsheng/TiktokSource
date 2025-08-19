package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C515580K3t;
import X.C594202Dh;
import X.InterfaceC732090Sgu;
import Y.AConsumerS99S0100000_12;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS10S0300100_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$detectFaceInfo$2", f = "SubtitleRecognitionComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SubtitleRecognitionComponent$detectFaceInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SubtitleRecognitionComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleRecognitionComponent$detectFaceInfo$2(SubtitleRecognitionComponent subtitleRecognitionComponent, Continuation<? super SubtitleRecognitionComponent$detectFaceInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = subtitleRecognitionComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SubtitleRecognitionComponent$detectFaceInfo$2 subtitleRecognitionComponent$detectFaceInfo$2 = new SubtitleRecognitionComponent$detectFaceInfo$2(this.this$0, continuation);
        subtitleRecognitionComponent$detectFaceInfo$2.L$0 = obj;
        return subtitleRecognitionComponent$detectFaceInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList<UtteranceWithWords> arrayListB61 = this.this$0.B61();
            String first = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) this.this$0.A0().r5().getEditor().LJIIJ().LLJ())).getResourceInfo().getFirst();
            C515580K3t c515580K3t = new C515580K3t();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListB61, 10));
            Iterator<UtteranceWithWords> it = arrayListB61.iterator();
            while (it.hasNext()) {
                UtteranceWithWords next = it.next();
                arrayList.add(Boxing.boxLong((next.getStartTime() + next.getEndTime()) / 2));
            }
            return Boxing.boxBoolean(this.this$0.A.add(c515580K3t.LIZ(first, new C594202Dh(arrayList)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS10S0300100_12(this.this$0, (SubtitleRecognitionComponent) jCurrentTimeMillis, (long) arrayListB61, (ArrayList<UtteranceWithWords>) coroutineScope, (CoroutineScope) 1), 110), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(887), 110))));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
