package com.ss.android.ugc.aweme.comment.keyboard.refactor.images;

import X.AbstractC1049740dJZ;
import X.C1036920cyt;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1063160dfD;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$4", f = "MultipleImagesPreviewModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class MultipleImagesPreviewModule$initView$4 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MultipleImagesPreviewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleImagesPreviewModule$initView$4(MultipleImagesPreviewModule multipleImagesPreviewModule, Continuation<? super MultipleImagesPreviewModule$initView$4> continuation) {
        super(2, continuation);
        this.this$0 = multipleImagesPreviewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultipleImagesPreviewModule$initView$4 multipleImagesPreviewModule$initView$4 = new MultipleImagesPreviewModule$initView$4(this.this$0, continuation);
        multipleImagesPreviewModule$initView$4.L$0 = obj;
        return multipleImagesPreviewModule$initView$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C1036920cyt c1036920cyt;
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
                InputContent inputContentLJI2 = this.this$0.e.LJI();
                if (((inputContentLJI2 != null && inputContentLJI2.LIZLLL) || ImagesOpenAlbumUtils.LIZ(this.this$0.e)) && (inputContentLJI = this.this$0.e.LJI()) != null && (list = inputContentLJI.LJFF) != null) {
                    this.this$0.dk(list);
                }
            } else if (Intrinsics.areEqual(obj2, C1049750dJa.LIZ) && (c1036920cyt = this.this$0.n) != null) {
                View view = c1036920cyt.LIZ;
                if (view != null) {
                    view.setVisibility(8);
                }
                RecyclerView recyclerView = c1036920cyt.LIZIZ;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
