package com.ss.android.ugc.aweme.tools.infini.core;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class InfiniEditPageScene$buildInfiniRestoreLifecycle$1 extends FunctionReferenceImpl implements Function1<CreationData, Unit> {
    public InfiniEditPageScene$buildInfiniRestoreLifecycle$1(Object obj) {
        super(1, obj, InfiniEditPageScene.class, "onDraftRestoreBegin", "onDraftRestoreBegin(Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CreationData creationData) {
        invoke2(creationData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CreationData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
    }
}
