package com.ss.android.ugc.gamora.editor.preview;

import X.C1776250wDM;
import X.C1G59;
import X.C717610Rye;
import X.InterfaceC730710Seg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class AwemeEditPreviewComponent$scaleHelper$2$1 extends FunctionReferenceImpl implements Function4<Float, Float, Float, Float, Unit> {
    public AwemeEditPreviewComponent$scaleHelper$2$1(Object obj) {
        super(4, obj, AwemeEditPreviewComponent.class, "scaleAnimLayouts", "scaleAnimLayouts(FFFF)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
        invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2, float f3, float f4) {
        AwemeEditPreviewComponent awemeEditPreviewComponent = (AwemeEditPreviewComponent) this.receiver;
        awemeEditPreviewComponent.getClass();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeEditPreviewComponent->scaleAnimLayouts: ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        ((InterfaceC730710Seg) awemeEditPreviewComponent.C2.getValue()).Aq0(null, f, f2, f3);
        ((EditGestureViewModel) awemeEditPreviewComponent.v2.getValue()).Zk1(f, f2, f3);
        awemeEditPreviewComponent.x4.setValue(new C717610Rye(f, f2, f3, 1 - f4));
    }
}
