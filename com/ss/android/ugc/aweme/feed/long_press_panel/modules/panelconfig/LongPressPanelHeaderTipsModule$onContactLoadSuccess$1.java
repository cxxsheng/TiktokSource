package com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$onContactLoadSuccess$1", f = "LongPressPanelHeaderTipsModule.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LongPressPanelHeaderTipsModule$onContactLoadSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $contacts;
    public int label;
    public final /* synthetic */ LongPressPanelHeaderTipsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LongPressPanelHeaderTipsModule$onContactLoadSuccess$1(LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule, List<? extends IMContact> list, Continuation<? super LongPressPanelHeaderTipsModule$onContactLoadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = longPressPanelHeaderTipsModule;
        this.$contacts = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPressPanelHeaderTipsModule$onContactLoadSuccess$1(this.this$0, this.$contacts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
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
            LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule = this.this$0;
            List<? extends IMContact> listTake = CollectionsKt___CollectionsKt.take(this.$contacts, 3);
            this.label = 1;
            obj = longPressPanelHeaderTipsModule.LJJIZ(listTake, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && (imageView = this.this$0.j) != null) {
            imageView.setImageBitmap(bitmap);
        }
        return Unit.INSTANCE;
    }
}
