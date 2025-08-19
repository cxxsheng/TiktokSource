package com.ss.android.ugc.aweme.tools.infini.core;

import X.C760300TlJ;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class InfiniEditPageScene$buildInfiniRestoreLifecycle$2 extends FunctionReferenceImpl implements Function1<CreationData, Unit> {
    public InfiniEditPageScene$buildInfiniRestoreLifecycle$2(Object obj) {
        super(1, obj, InfiniEditPageScene.class, "onDraftRestoreEnd", "onDraftRestoreEnd(Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CreationData creationData) {
        invoke2(creationData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CreationData p0) {
        Object next;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        if (CreationReviewerExtKt.LJIIIIZZ(p0)) {
            Iterator<T> it = p0.getEditorData().getPackData().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C760300TlJ.LIZIZ((InfiniPackData) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniPackData infiniPackData = (InfiniPackData) next;
            if (infiniPackData != null) {
                p0.getEditorData().setTargetPackUUID(infiniPackData.getUuid());
            }
        }
    }
}
