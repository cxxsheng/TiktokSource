package com.ss.android.ugc.aweme.shortvideo.infini.launcher;

import X.C545370LKi;
import X.C761920Tnv;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.infini.launcher.InfiniGoNextLauncher$launchInfini$1", f = "InfiniGoNextLauncher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InfiniGoNextLauncher$launchInfini$1 extends SuspendLambda implements Function2<C761920Tnv, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $data;
    public final /* synthetic */ boolean $fromNoteClick;
    public final /* synthetic */ InfiniComposer $infiniComposer;
    public final /* synthetic */ String $prePage;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniGoNextLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniGoNextLauncher$launchInfini$1(InfiniGoNextLauncher infiniGoNextLauncher, InfiniComposer infiniComposer, Intent intent, String str, boolean z, Continuation<? super InfiniGoNextLauncher$launchInfini$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniGoNextLauncher;
        this.$infiniComposer = infiniComposer;
        this.$data = intent;
        this.$prePage = str;
        this.$fromNoteClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniGoNextLauncher$launchInfini$1 infiniGoNextLauncher$launchInfini$1 = new InfiniGoNextLauncher$launchInfini$1(this.this$0, this.$infiniComposer, this.$data, this.$prePage, this.$fromNoteClick, continuation);
        infiniGoNextLauncher$launchInfini$1.L$0 = obj;
        return infiniGoNextLauncher$launchInfini$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C761920Tnv c761920Tnv, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c761920Tnv, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C761920Tnv c761920Tnv = (C761920Tnv) this.L$0;
            CreationData creationDataLIZ = this.this$0.LIZ(this.$infiniComposer, this.$data, this.$prePage, false);
            InfiniGoNextLauncher infiniGoNextLauncher = this.this$0;
            boolean z = this.$fromNoteClick;
            C545370LKi.LIZ(creationDataLIZ, infiniGoNextLauncher.LIZ.U6);
            C545370LKi.LIZIZ(creationDataLIZ, infiniGoNextLauncher.LIZ.U6, Boxing.boxBoolean(z));
            ShortVideoContext shortVideoContext = infiniGoNextLauncher.LIZ;
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            creationDataLIZ.setAlbumLiveStatus(shortVideoContext.l7);
            creationDataLIZ.setFromDraft(false);
            CreationData creationDataLIZ2 = CreationDataDraftExtKt.LIZ(creationDataLIZ);
            c761920Tnv.LIZ(InfiniComposer.class, this.$infiniComposer);
            c761920Tnv.LIZ(CreationData.class, creationDataLIZ2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
