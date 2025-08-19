package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import android.os.Vibrator;
import android.widget.CheckBox;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$longClick$1$1$2$1", f = "BriefDraftPreviewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BriefDraftPreviewHolder$longClick$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BriefDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BriefDraftPreviewHolder$longClick$1$1$2$1(BriefDraftPreviewHolder briefDraftPreviewHolder, Continuation<? super BriefDraftPreviewHolder$longClick$1$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = briefDraftPreviewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BriefDraftPreviewHolder$longClick$1$1$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Vibrator vibrator;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BriefDraftPreviewHolder briefDraftPreviewHolder = this.this$0;
            briefDraftPreviewHolder.e.Y2(briefDraftPreviewHolder.getAdapterPosition() - 1);
            Object systemService = this.this$0.itemView.getContext().getSystemService("vibrator");
            if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
                vibrator.vibrate(35L);
            }
            this.this$0.getClass();
            CheckBox checkBox = this.this$0.h;
            if (checkBox != null) {
                checkBox.setChecked(true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
