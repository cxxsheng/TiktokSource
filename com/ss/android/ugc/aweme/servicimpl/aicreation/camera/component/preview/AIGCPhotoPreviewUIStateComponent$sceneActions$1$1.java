package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview;

import X.C1AI5;
import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCPhotoPreviewUIStateComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCPhotoPreviewUIStateComponent$sceneActions$1$1(Object obj) {
        super(0, obj, AIGCPhotoPreviewUIStateComponent.class, "closePreview", "closePreview()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws Resources.NotFoundException {
        AIGCPhotoPreviewUIStateComponent aIGCPhotoPreviewUIStateComponent = (AIGCPhotoPreviewUIStateComponent) this.receiver;
        aIGCPhotoPreviewUIStateComponent.k.LJI(aIGCPhotoPreviewUIStateComponent.s0().getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewUIStateComponent$closePreview$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1AI5) obj).LJ);
            }
        }).getValue());
        AIGCPhotoPreviewUIStateComponent.u0(aIGCPhotoPreviewUIStateComponent, false);
    }
}
