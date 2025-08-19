package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.C1G59;
import X.C767570Tx2;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPreviewComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public UnifyEditorCropPreviewComponent$sceneActions$1$3(Object obj) {
        super(1, obj, UnifyEditorCropPreviewComponent.class, "updateProgress", "updateProgress(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent = (UnifyEditorCropPreviewComponent) this.receiver;
        unifyEditorCropPreviewComponent.getClass();
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tlogi UnifyEditorCropPreviewComponent-updateProgress: progress ");
        sb.append(i);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
        C767570Tx2 c767570Tx2 = unifyEditorCropPreviewComponent.p;
        if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
            nLEPlayerPublicLIZ.seekTime(i * 1000);
        }
        unifyEditorCropPreviewComponent.setState(new ALambdaS33S0001000_18(i, 13));
    }
}
