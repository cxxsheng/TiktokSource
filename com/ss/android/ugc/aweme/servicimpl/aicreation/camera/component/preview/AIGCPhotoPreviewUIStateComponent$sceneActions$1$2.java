package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.CameraState;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCPhotoPreviewUIStateComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public AIGCPhotoPreviewUIStateComponent$sceneActions$1$2(Object obj) {
        super(1, obj, AIGCPhotoPreviewUIStateComponent.class, "clickRetake", "clickRetake(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws Resources.NotFoundException {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) throws Resources.NotFoundException {
        AIGCPhotoPreviewUIStateComponent aIGCPhotoPreviewUIStateComponent = (AIGCPhotoPreviewUIStateComponent) this.receiver;
        aIGCPhotoPreviewUIStateComponent.i.LJI(Integer.valueOf(i));
        CameraState cameraState = CameraState.NORMAL;
        aIGCPhotoPreviewUIStateComponent.t0(false);
        AIGCMobUtils.LJJIFFI(i + 1);
    }
}
