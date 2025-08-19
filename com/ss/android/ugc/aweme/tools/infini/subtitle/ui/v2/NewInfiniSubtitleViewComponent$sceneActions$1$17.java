package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C717730Ryq;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$17 extends FunctionReferenceImpl implements Function1<ArrayList<UtteranceWithWords>, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$17(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "restoreSubtitles", "restoreSubtitles(Ljava/util/ArrayList;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ArrayList<UtteranceWithWords> arrayList) {
        invoke2(arrayList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ArrayList<UtteranceWithWords> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.Q0().os(p0);
        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ != null) {
            PackEditor.LIZ(packEditorRuntimeLIZ);
        }
        newInfiniSubtitleViewComponent.I0().u0(newInfiniSubtitleViewComponent.H, newInfiniSubtitleViewComponent.Q0().B61(), newInfiniSubtitleViewComponent.T0());
        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ2 != null) {
            packEditorRuntimeLIZ2.LIZIZ();
        }
        newInfiniSubtitleViewComponent.setState(new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent, 1074));
    }
}
