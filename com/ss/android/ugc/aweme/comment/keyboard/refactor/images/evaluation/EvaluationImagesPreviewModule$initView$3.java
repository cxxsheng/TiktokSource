package com.ss.android.ugc.aweme.comment.keyboard.refactor.images.evaluation;

import X.AbstractC1049740dJZ;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1063160dfD;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.evaluation.EvaluationImagesPreviewModule$initView$3", f = "EvaluationImagesPreviewModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class EvaluationImagesPreviewModule$initView$3 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EvaluationImagesPreviewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvaluationImagesPreviewModule$initView$3(EvaluationImagesPreviewModule evaluationImagesPreviewModule, Continuation<? super EvaluationImagesPreviewModule$initView$3> continuation) {
        super(2, continuation);
        this.this$0 = evaluationImagesPreviewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EvaluationImagesPreviewModule$initView$3 evaluationImagesPreviewModule$initView$3 = new EvaluationImagesPreviewModule$initView$3(this.this$0, continuation);
        evaluationImagesPreviewModule$initView$3.L$0 = obj;
        return evaluationImagesPreviewModule$initView$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        InputContent inputContentLJI;
        List<ImageModel> list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                EvaluationImagesPreviewModule evaluationImagesPreviewModule = this.this$0;
                InputContent inputContentLJI2 = evaluationImagesPreviewModule.e.LJI();
                if (inputContentLJI2 != null && inputContentLJI2.LIZLLL && (inputContentLJI = evaluationImagesPreviewModule.e.LJI()) != null && (list = inputContentLJI.LJFF) != null) {
                    evaluationImagesPreviewModule.dk(list);
                }
            } else if (Intrinsics.areEqual(obj2, C1049750dJa.LIZ)) {
                EvaluationImagesPreviewModule evaluationImagesPreviewModule2 = this.this$0;
                View view = evaluationImagesPreviewModule2.o;
                if (view != null) {
                    view.setVisibility(8);
                }
                RecyclerView recyclerView = evaluationImagesPreviewModule2.n;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
