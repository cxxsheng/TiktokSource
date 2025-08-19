package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public EditTextInputUIComponent$sceneActions$1$5(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "onFontSizeSeekBarProgressChange", "onFontSizeSeekBarProgressChange(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        float f2 = (f * 32.0f) + 16.0f;
        TextMobUtilKt.LJIIL(editTextInputUIComponent.getCreationData(), f2);
        editTextInputUIComponent.p1().E70(Float.valueOf(f2), null, null, null, null);
    }
}
