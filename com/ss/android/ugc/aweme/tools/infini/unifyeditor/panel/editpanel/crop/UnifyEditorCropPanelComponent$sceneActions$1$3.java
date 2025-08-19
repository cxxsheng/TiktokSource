package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorCropPanelComponent$sceneActions$1$3(Object obj) {
        super(0, obj, UnifyEditorCropPanelComponent.class, "onClickPlayControl", "onClickPlayControl()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = (UnifyEditorCropPanelComponent) this.receiver;
        if (unifyEditorCropPanelComponent.getState().LIZIZ && !unifyEditorCropPanelComponent.A0().IY()) {
            if (unifyEditorCropPanelComponent.A0().isPlaying()) {
                UnifyEditorMobHelper.LJIIJ(unifyEditorCropPanelComponent.getCreationData(), unifyEditorCropPanelComponent.A0().getResourceType(), unifyEditorCropPanelComponent.A0().E(), false, "crop_page", "button");
                unifyEditorCropPanelComponent.A0().pause();
                return;
            }
            UnifyEditorMobHelper.LJIIJ(unifyEditorCropPanelComponent.getCreationData(), unifyEditorCropPanelComponent.A0().getResourceType(), unifyEditorCropPanelComponent.A0().E(), true, "crop_page", "button");
            unifyEditorCropPanelComponent.A0().resume();
        }
    }
}
