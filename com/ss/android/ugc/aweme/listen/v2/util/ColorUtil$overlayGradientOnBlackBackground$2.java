package com.ss.android.ugc.aweme.listen.v2.util;

import android.graphics.Bitmap;
import android.graphics.drawable.LayerDrawable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$2", f = "ColorUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ColorUtil$overlayGradientOnBlackBackground$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LayerDrawable>, Object> {
    public final /* synthetic */ Bitmap $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorUtil$overlayGradientOnBlackBackground$2(Bitmap bitmap, Continuation<? super ColorUtil$overlayGradientOnBlackBackground$2> continuation) {
        super(2, continuation);
        this.$source = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorUtil$overlayGradientOnBlackBackground$2(this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LayerDrawable> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
