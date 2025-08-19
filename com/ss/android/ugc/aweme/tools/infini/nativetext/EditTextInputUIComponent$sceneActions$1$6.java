package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public EditTextInputUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "changeFontType", "changeFontType(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        TextMobUtilKt.LJIIJ(editTextInputUIComponent.getCreationData(), "rich_text_editor_page", p0, false, false);
        editTextInputUIComponent.p1().E70(null, p0, null, null, null);
    }
}
