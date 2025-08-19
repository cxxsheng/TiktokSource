package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1", f = "FlashMobStickerCommonLogicApi.kt", i = {}, l = {281, 285}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<DuxTextView> $renderTipsView;
    public final /* synthetic */ View $stickerView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1(Ref.ObjectRef<DuxTextView> objectRef, View view, Continuation<? super FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1> continuation) {
        super(2, continuation);
        this.$renderTipsView = objectRef;
        this.$stickerView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlashMobStickerCommonLogicComponent$showRenderTipsView$job$1(this.$renderTipsView, this.$stickerView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.$renderTipsView.element.setVisibility(4);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
        DuxTextView duxTextView = this.$renderTipsView.element;
        View view = this.$stickerView;
        flashMobUtils.getClass();
        FlashMobUtils.LJIILJJIL(view, duxTextView);
        this.$renderTipsView.element.setVisibility(0);
        this.label = 2;
        if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.$renderTipsView.element.setVisibility(4);
        return Unit.INSTANCE;
    }
}
