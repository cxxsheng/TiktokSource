package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.aweme.inspire.ab.RecordInspirePreloadDetail;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireCategoryResponse;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireLogicComponent$preloadCategoryAndFirstList$1", f = "InspireLogicComponent.kt", i = {}, l = {559, 563}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireLogicComponent$preloadCategoryAndFirstList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InspireLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireLogicComponent$preloadCategoryAndFirstList$1(InspireLogicComponent inspireLogicComponent, Continuation<? super InspireLogicComponent$preloadCategoryAndFirstList$1> continuation) {
        super(2, continuation);
        this.this$0 = inspireLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireLogicComponent$preloadCategoryAndFirstList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InspireCategoryResponse inspireCategoryResponse;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    inspireCategoryResponse = (InspireCategoryResponse) obj;
                    if (inspireCategoryResponse == null && inspireCategoryResponse.getStatusCode() == 0) {
                        List<InspireCategory> categoryList = inspireCategoryResponse.getCategoryList();
                        if (categoryList != null) {
                            InspireLogicComponent inspireLogicComponent = this.this$0;
                            inspireLogicComponent.k.clear();
                            inspireLogicComponent.k.addAll(categoryList);
                            int[] iArr = (int[]) RecordInspirePreloadDetail.LIZIZ.getValue();
                            if (iArr != null) {
                                if (iArr.length != 0) {
                                    for (int i2 : iArr) {
                                        Iterator<InspireCategory> it = categoryList.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                InspireCategory next = it.next();
                                                if (next.getId() == i2) {
                                                    InspireRVFetcher inspireRVFetcher = (InspireRVFetcher) inspireLogicComponent.p.getValue();
                                                    inspireRVFetcher.getClass();
                                                    BuildersKt__Builders_commonKt.launch$default(inspireRVFetcher.LIZIZ(), null, null, new InspireRVFetcher.C2434131(next, inspireRVFetcher, null), 3, null);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.h) {
            return Unit.INSTANCE;
        }
        InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
        this.label = 2;
        obj = companion.LIZJ(true, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        inspireCategoryResponse = (InspireCategoryResponse) obj;
        if (inspireCategoryResponse == null) {
        }
        return Unit.INSTANCE;
    }
}
