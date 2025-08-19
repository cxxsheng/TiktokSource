package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBO;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggBinding$bind$2", f = "DiggBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DiggBinding$bind$2 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends String>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DiggBinding this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggBinding$bind$2(DiggBinding diggBinding, Continuation<? super DiggBinding$bind$2> continuation) {
        super(2, continuation);
        this.this$0 = diggBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiggBinding$bind$2 diggBinding$bind$2 = new DiggBinding$bind$2(this.this$0, continuation);
        diggBinding$bind$2.L$0 = obj;
        return diggBinding$bind$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Boolean, ? extends String> pair, Continuation<? super Unit> continuation) {
        return invoke2((Pair<Boolean, String>) pair, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Pair<Boolean, String> pair, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            String value = (String) pair.getSecond();
            DiggBinding diggBinding = this.this$0;
            DiggCell diggCell = diggBinding.LIZJ;
            int i2 = 1;
            if (diggCell != null) {
                diggCell.LJIIIZ = 2;
                if (zBooleanValue) {
                    i = 6;
                } else {
                    i = 1;
                }
                diggCell.LJIIJ = i;
                diggCell.LJIILIIL = !zBooleanValue;
                if (!zBooleanValue && !diggBinding.LIZIZ) {
                    z = false;
                } else {
                    z = true;
                }
                diggCell.LJIILJJIL = z;
            }
            DiggCountTextCell diggCountTextCell = diggBinding.LIZLLL;
            if (diggCountTextCell != null) {
                if (diggCountTextCell.LJIIL != zBooleanValue) {
                    diggCountTextCell.LJIIL = zBooleanValue;
                    if (zBooleanValue) {
                        i2 = 6;
                    }
                    diggCountTextCell.LJII = i2;
                }
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.areEqual(diggCountTextCell.LJIIJJI, value)) {
                    diggCountTextCell.LJIIJJI = value;
                    C0XBO c0xbo = TextLine.Companion;
                    Paint paintLJIIJ = diggCountTextCell.LJIIJ();
                    c0xbo.getClass();
                    diggCountTextCell.LJIIIZ = C0XBO.LIZ(value, paintLJIIJ, null);
                    diggCountTextCell.LJIIJ = diggCountTextCell.LJIIJ().getTextSize();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
