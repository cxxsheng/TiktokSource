package com.ss.android.ugc.gamora.editor.image;

import com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$show$2$2$2", f = "ImageEditingRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImageEditingRootScene$show$2$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IntRange $indices;
    public final /* synthetic */ MultiImageSelectionDialog $this_show;
    public int label;
    public final /* synthetic */ ImageEditingRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingRootScene$show$2$2$2(IntRange intRange, ImageEditingRootScene imageEditingRootScene, MultiImageSelectionDialog multiImageSelectionDialog, Continuation<? super ImageEditingRootScene$show$2$2$2> continuation) {
        super(2, continuation);
        this.$indices = intRange;
        this.this$0 = imageEditingRootScene;
        this.$this_show = multiImageSelectionDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditingRootScene$show$2$2$2(this.$indices, this.this$0, this.$this_show, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IntRange intRangeUntil = RangesKt___RangesKt.until(this.$indices.getLast() + 1, this.this$0.LLLIIL().getImageAlbumData().getImageAlbumItems().size());
            if (!intRangeUntil.isEmpty()) {
                this.this$0.LLLLLL(this.$this_show, intRangeUntil);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
