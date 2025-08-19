package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.InterfaceC532020Kmz;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.OfficialIconCell$buildCache$1", f = "OfficialIconCell.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class OfficialIconCell$buildCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ OfficialIconCell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfficialIconCell$buildCache$1(OfficialIconCell officialIconCell, Continuation<? super OfficialIconCell$buildCache$1> continuation) {
        super(2, continuation);
        this.this$0 = officialIconCell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OfficialIconCell$buildCache$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OfficialIconCell officialIconCell;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                officialIconCell = (OfficialIconCell) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            officialIconCell = this.this$0;
            InterfaceC532020Kmz interfaceC532020Kmz = officialIconCell.LJIIL;
            if (interfaceC532020Kmz != null) {
                this.L$0 = officialIconCell;
                this.label = 1;
                obj = interfaceC532020Kmz.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            bitmap = null;
            officialIconCell.LJII = bitmap;
            return Unit.INSTANCE;
        }
        bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.this$0.LJIIIZ.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else {
            bitmap = null;
        }
        officialIconCell.LJII = bitmap;
        return Unit.INSTANCE;
    }
}
