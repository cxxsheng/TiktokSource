package com.ss.android.ugc.aweme.tools.infini.core;

import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class InfiniEditPageScene$buildInfiniRestoreLifecycle$3 extends FunctionReferenceImpl implements Function2<CreationData, InfiniComposer, Unit> {
    public InfiniEditPageScene$buildInfiniRestoreLifecycle$3(Object obj) {
        super(2, obj, InfiniEditPageScene.class, "onComposerRestoreBegin", "onComposerRestoreBegin(Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;Lcom/ss/android/ugc/aweme/services/composer/editor/InfiniComposer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(CreationData creationData, InfiniComposer infiniComposer) {
        invoke2(creationData, infiniComposer);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CreationData p0, InfiniComposer p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
    }
}
