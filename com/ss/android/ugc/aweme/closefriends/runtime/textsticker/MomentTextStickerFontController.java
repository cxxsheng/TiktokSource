package com.ss.android.ugc.aweme.closefriends.runtime.textsticker;

import X.C0T36;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1371600lgh;
import X.C1372450li4;
import X.InterfaceC1371590lgg;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentTextStickerFontController {
    public final TextStickerEditText LIZ;
    public final C1371600lgh LIZIZ;
    public C1371290lgC LIZJ;
    public InterfaceC1371590lgg LIZLLL;
    public final int LJ;
    public final Lazy LJFF;
    public C1372450li4 LJI;
    public boolean LJII;

    public final void LIZ(boolean z) {
        C1371380lgL c1371380lgLLIZJ;
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(4);
        if (strLIZLLL != null) {
            C1371600lgh c1371600lgh = this.LIZIZ;
            if (c1371600lgh != null) {
                c1371600lgh.Yk1(new ALambdaS68S1000000_17(strLIZLLL, 0));
            }
            this.LIZ.setFontType(strLIZLLL);
        }
        if (z) {
            int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(4);
            if (iLIZIZ <= 0) {
                iLIZIZ = this.LJ;
            }
            C1371600lgh c1371600lgh2 = this.LIZIZ;
            if (c1371600lgh2 != null) {
                c1371600lgh2.Yk1(new ALambdaS43S0001000_29(iLIZIZ, 5));
            }
            this.LIZ.setFontSize(iLIZIZ);
        }
        C1372450li4 c1372450li4 = this.LJI;
        if (c1372450li4 != null && (c1371380lgLLIZJ = C0T36.LJIIIIZZ().LIZJ(4)) != null) {
            if (!c1371380lgLLIZJ.LIZ()) {
                ImageView imageView = c1372450li4.LIZJ;
                Intrinsics.checkNotNull(imageView);
                imageView.setAlpha(0.34f);
                ImageView imageView2 = c1372450li4.LIZJ;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setClickable(false);
                ImageView imageView3 = c1372450li4.LIZJ;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setTag(Boolean.FALSE);
                return;
            }
            ImageView imageView4 = c1372450li4.LIZJ;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setAlpha(1.0f);
            ImageView imageView5 = c1372450li4.LIZJ;
            Intrinsics.checkNotNull(imageView5);
            imageView5.setClickable(true);
            ImageView imageView6 = c1372450li4.LIZJ;
            Intrinsics.checkNotNull(imageView6);
            imageView6.setTag(Boolean.TRUE);
        }
    }

    public MomentTextStickerFontController(MomentTextStickerEditText mEditText, C1371600lgh c1371600lgh) {
        Intrinsics.checkNotNullParameter(mEditText, "mEditText");
        this.LIZ = mEditText;
        this.LIZIZ = c1371600lgh;
        this.LJ = 24;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(217));
    }
}
