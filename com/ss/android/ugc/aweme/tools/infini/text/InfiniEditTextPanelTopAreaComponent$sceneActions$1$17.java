package com.ss.android.ugc.aweme.tools.infini.text;

import X.C732290ShE;
import X.C733600SjL;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$17 extends FunctionReferenceImpl implements Function0<String> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$17(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "getReadText", "getReadText()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C733600SjL c733600SjLFP = ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0().fP();
        if (c733600SjLFP != null && (c732290ShE = c733600SjLFP.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            return textTemplateStickerModel.getReadText();
        }
        return null;
    }
}
