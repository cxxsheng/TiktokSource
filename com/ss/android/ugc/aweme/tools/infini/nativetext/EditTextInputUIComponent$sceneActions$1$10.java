package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public EditTextInputUIComponent$sceneActions$1$10(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "changeFontAlignType", "changeFontAlignType(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        TextMobUtilKt.LJIIJJI(editTextInputUIComponent.getCreationData(), "rich_text_editor_page", i, false, false);
        editTextInputUIComponent.p1().E70(null, null, null, null, Integer.valueOf(i));
    }
}
