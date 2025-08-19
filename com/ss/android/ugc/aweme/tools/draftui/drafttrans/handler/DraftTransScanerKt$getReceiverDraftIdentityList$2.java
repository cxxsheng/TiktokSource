package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C421540GYb;
import X.C426890Gho;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt$getReceiverDraftIdentityList$2", f = "DraftTransScaner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftTransScanerKt$getReceiverDraftIdentityList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C421540GYb>>, Object> {
    public int label;

    public DraftTransScanerKt$getReceiverDraftIdentityList$2(Continuation<? super DraftTransScanerKt$getReceiverDraftIdentityList$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransScanerKt$getReceiverDraftIdentityList$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C421540GYb>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C421540GYb>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C421540GYb>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<AwemeDraft> arrayListLIZJ = C426890Gho.LIZJ(false);
            Intrinsics.checkNotNullExpressionValue(arrayListLIZJ, "getDraftDataV2(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLIZJ, 10));
            Iterator<AwemeDraft> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                AwemeDraft next = it.next();
                String strLJJIII = next.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                arrayList.add(new C421540GYb(strLJJIII, next.LIZLLL()));
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
