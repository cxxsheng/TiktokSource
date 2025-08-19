package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.C767570Tx2;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPreviewComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public UnifyEditorCropPreviewComponent$sceneActions$1$2(Object obj) {
        super(1, obj, UnifyEditorCropPreviewComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = (UnifyEditorCropPreviewComponent) this.receiver;
        unifyEditorCropPreviewComponent.getClass();
        if (z) {
            unifyEditorCropPreviewComponent.setState(AFLambdaS375S0000000_18.get$arr$(316));
            C767570Tx2 c767570Tx2 = unifyEditorCropPreviewComponent.p;
            if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
                nLEPlayerPublicLIZ.pause();
            }
            UnifyEditorMobHelper.LJIIL(unifyEditorCropPreviewComponent.getCreationData());
            return;
        }
        unifyEditorCropPreviewComponent.setState(AFLambdaS375S0000000_18.get$arr$(317));
    }
}
