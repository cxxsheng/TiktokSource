package com.ss.android.ugc.aweme.tools.infini.selectframe.preview;

import X.C1114520f03;
import X.C756850Tfk;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFramePreviewComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<SurfaceView, Unit> {
    public SelectFramePreviewComponent$sceneActions$1$1(Object obj) {
        super(1, obj, SelectFramePreviewComponent.class, "initNLESession", "initNLESession(Landroid/view/SurfaceView;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SurfaceView surfaceView) {
        invoke2(surfaceView);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SurfaceView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        SelectFramePreviewComponent selectFramePreviewComponent = (SelectFramePreviewComponent) this.receiver;
        selectFramePreviewComponent.getClass();
        NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(new NLEMediaConfig(), p0, null);
        String nleData = ((SelectFrameEditData) selectFramePreviewComponent.c.getValue(selectFramePreviewComponent, SelectFramePreviewComponent.e[0])).getNleData();
        if (nleData != null) {
            ((NLEEditor) selectFramePreviewComponent.b.getValue()).LJIILIIL(nleData);
        }
        nLEMediaSessionPublicLIZ.LJIIIZ(((NLEEditor) selectFramePreviewComponent.b.getValue()).LJIIIZ());
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).prepare();
        ((C1114520f03) nLEMediaSessionPublicLIZ.LJI()).LJJZ(NLEPlayerPreviewMode.FILL);
        long millis = TimeUnit.MICROSECONDS.toMillis(((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).getDuration());
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).X0(selectFramePreviewComponent);
        selectFramePreviewComponent.d = nLEMediaSessionPublicLIZ;
        selectFramePreviewComponent.postState(new ALambdaS23S0000100_18(millis, 5));
    }
}
