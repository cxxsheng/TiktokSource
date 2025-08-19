package com.ss.android.ugc.aweme.social.modelparser;

import X.C0G9C;
import X.InterfaceC20784116Eq;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$prepareStickersSource$2$1$3$1", f = "EditComposerModelParser.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditComposerModelParser$prepareStickersSource$2$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0G9C $it;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$prepareStickersSource$2$1$3$1(EditComposerModelParser editComposerModelParser, C0G9C c0g9c, Continuation<? super EditComposerModelParser$prepareStickersSource$2$1$3$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
        this.$it = c0g9c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$prepareStickersSource$2$1$3$1(this.this$0, this.$it, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            EditComposerModelParser editComposerModelParser = this.this$0;
            final C0G9C c0g9c = this.$it;
            this.label = 1;
            editComposerModelParser.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            PoiRequestApiServiceImpl.LJIIL().LJIIJ(c0g9c.LIZ.getPoiId(), new InterfaceC20784116Eq() { // from class: X.0G9E
                @Override // X.InterfaceC20784116Eq
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Continuation<Unit> continuation = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation.resumeWith(unit);
                }

                @Override // X.InterfaceC20784116Eq
                public final void LIZIZ(PoiDetail poiDetail) {
                    PoiStruct poiStruct;
                    C0G9C c0g9c2 = c0g9c;
                    if (poiDetail != null) {
                        poiStruct = poiDetail.poiStruct;
                    } else {
                        poiStruct = null;
                    }
                    c0g9c2.LIZIZ = poiStruct;
                    Continuation<Unit> continuation = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation.resumeWith(unit);
                }
            });
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                orThrow = Unit.INSTANCE;
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
