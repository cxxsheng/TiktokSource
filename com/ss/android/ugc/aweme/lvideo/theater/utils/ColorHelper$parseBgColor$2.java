package com.ss.android.ugc.aweme.lvideo.theater.utils;

import X.C19404910pA;
import X.C2255171D8m;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.bytedance.ies.ugc.aha.util.ColorUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.utils.ColorHelper$parseBgColor$2", f = "ColorHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ColorHelper$parseBgColor$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorHelper$parseBgColor$2(Bitmap bitmap, Continuation<? super ColorHelper$parseBgColor$2> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ColorHelper$parseBgColor$2(this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
            int iLJFF = C2255171D8m.LIZ.LJFF(this.$bitmap);
            float[] fArr = new float[3];
            ColorUtils.RGBtoHSB(Color.red(iLJFF), Color.green(iLJFF), Color.blue(iLJFF), fArr);
            fArr[1] = 0.4f;
            if (C19404910pA.LIZ(AppMonitor.INSTANCE.getCurrentActivity())) {
                f = 0.25f;
            } else {
                f = 0.45f;
            }
            fArr[2] = f;
            return Boxing.boxInt(ColorUtils.HSBtoRGB(fArr[0], fArr[1], f));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
