package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview;

import android.content.res.Resources;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCPhotoPreviewUIStateComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    public AIGCPhotoPreviewUIStateComponent$sceneActions$1$3(Object obj) {
        super(2, obj, AIGCPhotoPreviewUIStateComponent.class, "confirmRetake", "confirmRetake(ILjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) throws Resources.NotFoundException {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String p1) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(p1, "p1");
        AIGCPhotoPreviewUIStateComponent aIGCPhotoPreviewUIStateComponent = (AIGCPhotoPreviewUIStateComponent) this.receiver;
        aIGCPhotoPreviewUIStateComponent.j.LJI(new Pair<>(Integer.valueOf(i), p1));
        AIGCPhotoPreviewUIStateComponent.u0(aIGCPhotoPreviewUIStateComponent, false);
    }
}
