package com.ss.android.ugc.aweme.compliance.protection.eldermode;

import X.C0KW2;
import X.C967040bAB;
import X.C967050bAC;
import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.eldermode.ElderModeDialogController$preloadBasicDialogImage$1$bitmap4Deferred$1", f = "ElderModeDialogController.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class ElderModeDialogController$preloadBasicDialogImage$1$bitmap4Deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ C967050bAC $config;
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElderModeDialogController$preloadBasicDialogImage$1$bitmap4Deferred$1(Context context, C967050bAC c967050bAC, Continuation<? super ElderModeDialogController$preloadBasicDialogImage$1$bitmap4Deferred$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$config = c967050bAC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ElderModeDialogController$preloadBasicDialogImage$1$bitmap4Deferred$1(this.$context, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        C967040bAB c967040bAB;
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
            Context context = this.$context;
            List<C967040bAB> listLIZLLL = this.$config.LIZLLL();
            if (listLIZLLL != null && (c967040bAB = listLIZLLL.get(3)) != null) {
                strLIZ = c967040bAB.LIZ();
            } else {
                strLIZ = null;
            }
            this.label = 1;
            obj = C0KW2.LIZ(context, strLIZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
