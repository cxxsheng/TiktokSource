package com.ss.android.ugc.aweme.tools.infini.selectframe.preview;

import android.view.SurfaceView;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFramePreviewComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<SurfaceView, Unit> {
    public SelectFramePreviewComponent$sceneActions$1$2(Object obj) {
        super(1, obj, SelectFramePreviewComponent.class, "updateSurfaceView", "updateSurfaceView(Landroid/view/SurfaceView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SurfaceView surfaceView) {
        invoke2(surfaceView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SurfaceView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NLEMediaSessionPublic nLEMediaSessionPublic = ((SelectFramePreviewComponent) this.receiver).d;
        if (nLEMediaSessionPublic != null) {
            nLEMediaSessionPublic.LJIIIIZZ().LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
            nLEMediaSessionPublic.LJIIIIZZ().LLILII(p0, NLESurfaceFlag.PREVIEW_DEFAULT);
        }
    }
}
