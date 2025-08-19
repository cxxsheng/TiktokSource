package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPreviewComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorCropPreviewComponent$sceneActions$1$6(Object obj) {
        super(0, obj, UnifyEditorCropPreviewComponent.class, "onEndCropAction", "onEndCropAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((UnifyEditorCropPreviewComponent) this.receiver).z0().tq(UnifyEditorApi.UIVisibilityEventScene.CROP_CROPPING, true, 240L);
    }
}
