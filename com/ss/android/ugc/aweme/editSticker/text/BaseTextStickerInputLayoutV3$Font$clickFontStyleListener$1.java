package com.ss.android.ugc.aweme.editSticker.text;

import X.C0T36;
import X.C1371370lgK;
import X.C1371380lgL;
import X.InterfaceC1371310lgE;
import X.InterfaceC709600Rlj;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BaseTextStickerInputLayoutV3$Font$clickFontStyleListener$1 implements InterfaceC1371310lgE {
    public final /* synthetic */ BaseTextStickerInputLayoutV3 LIZ;
    public final /* synthetic */ BaseTextStickerInputLayoutV3.Font LIZIZ;

    public BaseTextStickerInputLayoutV3$Font$clickFontStyleListener$1(BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3, BaseTextStickerInputLayoutV3.Font font) {
        this.LIZ = baseTextStickerInputLayoutV3;
        this.LIZIZ = font;
    }

    @Override // X.InterfaceC1371310lgE
    public final void LIZ(C1371380lgL c1371380lgL) {
        int editFontSize;
        boolean z;
        if (c1371380lgL == null) {
            return;
        }
        C1371370lgK.LIZLLL(new ALambdaS860S0100000_29(c1371380lgL, 253));
        int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(this.LIZ.getScene());
        TextStickerEditText mEditText = this.LIZ.getMEditText();
        boolean z2 = false;
        if (mEditText != null) {
            editFontSize = mEditText.getEditFontSize();
        } else {
            editFontSize = 0;
        }
        if (editFontSize > 0 && editFontSize != iLIZIZ && editFontSize != this.LIZ.getGeneralFontSize()) {
            z = true;
        } else {
            z = false;
        }
        int scene = this.LIZ.getScene();
        if ((scene == 0 || scene == 3) && !z) {
            z2 = true;
        }
        BaseTextStickerInputLayoutV3.Font font = this.LIZIZ;
        String fileName = c1371380lgL.LJ;
        Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
        font.getClass();
        C0T36.LJIIIIZZ().LJIJ(BaseTextStickerInputLayoutV3.this.getScene(), fileName);
        this.LIZIZ.LIZLLL(z2);
        InterfaceC709600Rlj mTextStickerInputMobListener = this.LIZ.getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LIZIZ(c1371380lgL);
        }
        this.LIZIZ.LIZIZ = true;
    }
}
