package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.C767570Tx2;
import X.C767630Tx8;
import X.C768970TzI;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPreviewComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public UnifyEditorCropPreviewComponent$sceneActions$1$5(Object obj) {
        super(0, obj, UnifyEditorCropPreviewComponent.class, "onStartCropAction", "onStartCropAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C767570Tx2 c767570Tx2;
        NLEPlayerPublic nLEPlayerPublicLIZ;
        UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = (UnifyEditorCropPreviewComponent) this.receiver;
        unifyEditorCropPreviewComponent.getClass();
        C767630Tx8 c767630Tx8 = (C767630Tx8) unifyEditorCropPreviewComponent.getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent$onStartCropAction$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LIZ;
            }
        }).getValue();
        if (c767630Tx8 != null && c767630Tx8.LIZJ.getType() == InfiniResourceMode.VIDEO && (c767570Tx2 = unifyEditorCropPreviewComponent.p) != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.pause();
        }
        unifyEditorCropPreviewComponent.z0().tq(UnifyEditorApi.UIVisibilityEventScene.CROP_CROPPING, false, 240L);
    }
}
