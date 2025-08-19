package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$29 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$29(Object obj) {
        super(0, obj, InfiniSubtitleViewComponentV2.class, "recoverSubTitle", "recoverSubTitle()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2 = (InfiniSubtitleViewComponentV2) this.receiver;
        if (StringExtKt.isNotNullOrEmpty(infiniSubtitleViewComponentV2.D)) {
            NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(infiniSubtitleViewComponentV2.u0().x0().getEditor().LIZ.LJIIIZ().getStage());
            infiniSubtitleViewComponentV2.u0().x0().getEditor().LIZ.LJIIJ(infiniSubtitleViewComponentV2.D);
            NLEModel nLEModelLJJJJ2 = NLEModel.LJJJJ(infiniSubtitleViewComponentV2.u0().x0().getEditor().LIZ.LJIIIZ().getStage());
            UndoRedoApi undoRedoApi = (UndoRedoApi) infiniSubtitleViewComponentV2.p.getValue(infiniSubtitleViewComponentV2, InfiniSubtitleViewComponentV2.L[11]);
            if (undoRedoApi != null) {
                Intrinsics.checkNotNull(nLEModelLJJJJ);
                Intrinsics.checkNotNull(nLEModelLJJJJ2);
                undoRedoApi.Ew(nLEModelLJJJJ, nLEModelLJJJJ2);
            }
        }
    }
}
