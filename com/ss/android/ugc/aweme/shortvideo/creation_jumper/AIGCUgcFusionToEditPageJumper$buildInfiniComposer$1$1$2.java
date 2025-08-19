package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2 extends AdaptedFunctionReference implements Function1<Function1<? super AICreationComposer, ? extends Unit>, Unit> {
    public AIGCUgcFusionToEditPageJumper$buildInfiniComposer$1$1$2(Object obj) {
        super(1, obj, PackComposer.class, "aiCreationComposer", "aiCreationComposer(Lkotlin/jvm/functions/Function1;)Lcom/ss/android/ugc/aweme/services/composer/editor/AICreationComposer;", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super AICreationComposer, ? extends Unit> function1) {
        invoke2((Function1<? super AICreationComposer, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function1<? super AICreationComposer, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PackComposer) this.receiver).aiCreationComposer(p0);
    }
}
