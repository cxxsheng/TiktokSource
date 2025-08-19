package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function1<TextStickerEditText.FillMode, Unit> {
    public EditTextInputUIComponent$sceneActions$1$7(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "changeFontMode", "changeFontMode(Lcom/ss/android/ugc/aweme/editSticker/text/view/TextStickerEditText$FillMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TextStickerEditText.FillMode fillMode) {
        invoke2(fillMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TextStickerEditText.FillMode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        TextMobUtilKt.LJIILIIL(editTextInputUIComponent.getCreationData(), "rich_text_editor_page", p0.getFlag(), false, false);
        editTextInputUIComponent.p1().E70(null, null, p0, null, null);
    }
}
