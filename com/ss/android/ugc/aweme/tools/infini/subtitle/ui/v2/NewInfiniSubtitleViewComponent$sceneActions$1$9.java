package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C717730Ryq;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$9(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "cancelSubtitlesTemplate", "cancelSubtitlesTemplate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitlesTemplateData subtitlesTemplate = newInfiniSubtitleViewComponent.O0().r5().getData().getSubtitlesTemplate();
        if (subtitlesTemplate != null) {
            subtitlesTemplate.setTemplateInfo(null);
        }
        newInfiniSubtitleViewComponent.H = null;
        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ != null) {
            PackEditor.LIZ(packEditorRuntimeLIZ);
        }
        newInfiniSubtitleViewComponent.I0().F0();
        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ2 != null) {
            packEditorRuntimeLIZ2.LIZIZ();
        }
        newInfiniSubtitleViewComponent.s0(null, null, null);
    }
}
