package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher;

import X.C05BW;
import X.C1384540m1Z;
import X.C1FCF;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HashTagExtraStyleFetcher extends BaseStickerExtraStyleFetcher {
    public final Lazy LJIIJ;

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.BaseStickerExtraStyleFetcher
    public final Drawable LIZJ() {
        Bitmap bitmap = this.LIZJ.LJII;
        if (bitmap != null) {
            return new BitmapDrawable(bitmap);
        }
        return this.LIZ.getResources().getDrawable(R.drawable.__res_0x7f082402);
    }

    public final C1384540m1Z LJ() {
        float intrinsicHeight;
        if (this.LIZLLL != null) {
            intrinsicHeight = r1.getIntrinsicHeight() / r1.getIntrinsicWidth();
        } else {
            intrinsicHeight = 1.0f;
        }
        return new C1384540m1Z(intrinsicHeight, this.LIZLLL, LJFF(), (Typeface) this.LJ.getValue(), ((Number) this.LJI.getValue()).intValue(), (int[]) this.LJIIJ.getValue(), (Integer) this.LJII.getValue());
    }

    public final Drawable LJFF() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        float fLIZIZ;
        C1FCF c1fcf = this.LIZJ;
        if (c1fcf.LJ == null && c1fcf.LJFF == null) {
            Drawable drawable = this.LIZ.getResources().getDrawable(R.drawable.__res_0x7f080b99);
            Intrinsics.checkNotNull(drawable);
            return drawable;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        Integer num = this.LIZJ.LJ;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.white);
        }
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        if (this.LIZJ.LJFF != null) {
            fLIZIZ = C05BW.LIZIZ(this.LIZ, r0.intValue());
        } else {
            fLIZIZ = C05BW.LIZIZ(this.LIZ, 8.0f);
        }
        gradientDrawable.setCornerRadius(fLIZIZ);
        return gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagExtraStyleFetcher(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(this, context, 79));
    }
}
