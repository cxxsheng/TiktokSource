package com.ss.android.ugc.closefriends.camera.publish;

import X.C1770950w4o;
import android.content.Context;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$saveShootPhotoOrBrushPic$1", f = "MomentPublishViewModel.kt", i = {}, l = {881, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MomentPublishViewModel$saveShootPhotoOrBrushPic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C1770950w4o $fileHandler;
    public final /* synthetic */ Function1<Boolean, Unit> $onSave;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentPublishViewModel$saveShootPhotoOrBrushPic$1(C1770950w4o c1770950w4o, Function1<? super Boolean, Unit> function1, Context context, Continuation<? super MomentPublishViewModel$saveShootPhotoOrBrushPic$1> continuation) {
        super(2, continuation);
        this.$fileHandler = c1770950w4o;
        this.$onSave = function1;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPublishViewModel$saveShootPhotoOrBrushPic$1(this.$fileHandler, this.$onSave, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L26
            if (r1 == r0) goto L34
            if (r1 != r2) goto L54
            kotlin.ResultKt.throwOnFailure(r5)
        L11:
            java.lang.String r5 = (java.lang.String) r5
            r2 = 0
            if (r5 == 0) goto L46
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r5)
            if (r0 == 0) goto L46
            android.content.Context r1 = r4.$context
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r4.$onSave
            com.ss.android.ugc.closefriends.camera.utils.CloseUtils.LJII(r1, r5, r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.label = r0
            r0 = 100
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
            if (r0 != r3) goto L37
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
        L37:
            X.0w4o r0 = r4.$fileHandler
            kotlinx.coroutines.flow.Flow r0 = r0.LIZIZ()
            r4.label = r2
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r0, r4)
            if (r5 != r3) goto L11
            return r3
        L46:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r4.$onSave
            if (r1 == 0) goto L51
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            r1.invoke(r0)
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$saveShootPhotoOrBrushPic$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
