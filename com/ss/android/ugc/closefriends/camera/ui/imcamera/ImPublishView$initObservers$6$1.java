package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes30.dex */
public final /* synthetic */ class ImPublishView$initObservers$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ImPublishView$initObservers$6$1(Object obj) {
        super(0, obj, IMomentCameraImCallback.class, "onMomentInPublish", "onMomentInPublish()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((IMomentCameraImCallback) this.receiver).onMomentInPublish();
    }
}
