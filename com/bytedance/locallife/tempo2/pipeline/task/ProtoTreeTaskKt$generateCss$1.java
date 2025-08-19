package com.bytedance.locallife.tempo2.pipeline.task;

import X.InterfaceC1869760yeB;
import X.InterfaceC838550WoE;
import android.graphics.Typeface;
import com.bytedance.locallife.tempo2.view.css.FontManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt$generateCss$1", f = "ProtoTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ProtoTreeTaskKt$generateCss$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $fontFaceUrlList;
    public final /* synthetic */ InterfaceC1869760yeB $tempoRuntime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoTreeTaskKt$generateCss$1(List<String> list, InterfaceC1869760yeB interfaceC1869760yeB, Continuation<? super ProtoTreeTaskKt$generateCss$1> continuation) {
        super(2, continuation);
        this.$fontFaceUrlList = list;
        this.$tempoRuntime = interfaceC1869760yeB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProtoTreeTaskKt$generateCss$1(this.$fontFaceUrlList, this.$tempoRuntime, continuation);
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
            InterfaceC838550WoE interfaceC838550WoE = new InterfaceC838550WoE() { // from class: X.0WoF
                @Override // X.InterfaceC838550WoE
                public final void fail() {
                }

                @Override // X.InterfaceC838550WoE
                public final void LIZ(Typeface typeface) {
                    Intrinsics.checkNotNullParameter(typeface, "typeface");
                }
            };
            List<String> list = this.$fontFaceUrlList;
            InterfaceC1869760yeB interfaceC1869760yeB = this.$tempoRuntime;
            for (String str : list) {
                FontManager fontManager = FontManager.LIZ;
                FontManager.LIZ(interfaceC1869760yeB.getContext(), str, interfaceC1869760yeB.LJFF(), interfaceC838550WoE);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
