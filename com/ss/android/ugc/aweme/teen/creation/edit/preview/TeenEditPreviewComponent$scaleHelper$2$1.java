package com.ss.android.ugc.aweme.teen.creation.edit.preview;

import com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureViewModel;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class TeenEditPreviewComponent$scaleHelper$2$1 extends FunctionReferenceImpl implements Function3<Float, Float, Float, Unit> {
    public TeenEditPreviewComponent$scaleHelper$2$1(Object obj) {
        super(3, obj, TeenEditPreviewComponent.class, "scaleAnimLayouts", "scaleAnimLayouts(FFF)V", 0);
    }

    public final void invoke(float f, float f2, float f3) {
        TeenEditPreviewComponent teenEditPreviewComponent = (TeenEditPreviewComponent) this.receiver;
        ((EditGestureViewModel) teenEditPreviewComponent.u2.getValue()).Yk1(f, f2, f3);
        ((EditInfoStickerViewModel) teenEditPreviewComponent.p2.getValue()).Zk1(f, f2, f3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
        invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
        return Unit.INSTANCE;
    }
}
