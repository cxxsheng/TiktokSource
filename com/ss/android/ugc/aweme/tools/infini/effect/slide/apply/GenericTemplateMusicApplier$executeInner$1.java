package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C1895730zK4;
import X.InterfaceC432190GqM;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier$executeInner$1", f = "GenericTemplateMusicApplier.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class GenericTemplateMusicApplier$executeInner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CKGenericTemplateModel $model;
    public final /* synthetic */ NPPreset $np;
    public final /* synthetic */ InterfaceC432190GqM $strategy;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateMusicApplier$executeInner$1(CKGenericTemplateModel cKGenericTemplateModel, InterfaceC432190GqM interfaceC432190GqM, NPPreset nPPreset, Continuation<? super GenericTemplateMusicApplier$executeInner$1> continuation) {
        super(2, continuation);
        this.$model = cKGenericTemplateModel;
        this.$strategy = interfaceC432190GqM;
        this.$np = nPPreset;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericTemplateMusicApplier$executeInner$1(this.$model, this.$strategy, this.$np, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AVMusic aVMusicLIZIZ;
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
            GenericTemplateMusicFetcher genericTemplateMusicFetcher = GenericTemplateMusicFetcher.LIZ;
            CKGenericTemplateModel cKGenericTemplateModel = this.$model;
            this.label = 1;
            if (genericTemplateMusicFetcher.LIZJ(cKGenericTemplateModel, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC432190GqM interfaceC432190GqM = this.$strategy;
        CKGenericTemplateModel cKGenericTemplateModel2 = this.$model;
        if (cKGenericTemplateModel2 != null) {
            aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel2);
        } else {
            aVMusicLIZIZ = null;
        }
        interfaceC432190GqM.LIZ(aVMusicLIZIZ, this.$np);
        return Unit.INSTANCE;
    }
}
