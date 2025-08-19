package com.ss.android.ugc.aweme.social.modelparser;

import X.C2276561Dwx;
import X.C761230Tmo;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762410Toi;
import X.C762440Tol;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$parseInfiniImages$2$1$1$2$2", f = "EditComposerModelParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$parseInfiniImages$2$1$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Pair<Integer, Integer>> $canvasSize;
    public final /* synthetic */ PackComposer $packComposer;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditComposerModelParser$parseInfiniImages$2$1$1$2$2(Ref.ObjectRef<Pair<Integer, Integer>> objectRef, PackComposer packComposer, Continuation<? super EditComposerModelParser$parseInfiniImages$2$1$1$2$2> continuation) {
        super(2, continuation);
        this.$canvasSize = objectRef;
        this.$packComposer = packComposer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerModelParser$parseInfiniImages$2$1$1$2$2(this.$canvasSize, this.$packComposer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.Pair] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<Pair<Integer, Integer>> objectRef = this.$canvasSize;
            C762070ToA c762070ToA = C761400Tn5.LIZ;
            PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("EditComposerIntentParser.parseInfiniImages", C761230Tmo.LIZ, new C762170ToK(new Pair(Boxing.boxInt(this.$packComposer.getClips().get(0).getOriginWidth()), Boxing.boxInt(this.$packComposer.getClips().get(0).getOriginHeight())), C2276561Dwx.LIZJ(false), 4), false, 24), new C762440Tol());
            objectRef.element = new Pair(Boxing.boxInt(previewRenderInfoLIZ.getCanvasWidthOnSurface()), Boxing.boxInt(previewRenderInfoLIZ.getCanvasHeightOnSurface()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
