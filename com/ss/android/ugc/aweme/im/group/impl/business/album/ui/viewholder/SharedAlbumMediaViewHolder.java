package com.ss.android.ugc.aweme.im.group.impl.business.album.ui.viewholder;

import X.C0LZH;
import X.C2143108La;
import X.C556930Lm4;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class SharedAlbumMediaViewHolder extends RecyclerView.ViewHolder {
    public final C0LZH a;
    public final Lazy b;
    public final SmartImageView c;
    public final DuxTextView d;
    public final View e;
    public C556930Lm4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumMediaViewHolder(C0LZH context, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c4e, parent, false));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 480));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover);
        this.c = smartImageView;
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4gb_res_0x7f0ac5aa);
        C2143108La.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), smartImageView, true);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bmv);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r1
      0x0021: PHI (r1v3 float) = (r1v2 float), (r1v7 float) binds: [B:6:0x0019, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(X.C556930Lm4 r6, android.view.View r7) {
        /*
            X.0Lok r2 = r6.LJII()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumUIConfig.LIZ
            r1 = 0
            if (r2 == 0) goto L80
            int r0 = r2.LJIIIIZZ()
            int r1 = r2.LIZ()
        L11:
            float r5 = (float) r0
            float r0 = (float) r1
            float r5 = r5 / r0
            r1 = 1068149419(0x3faaaaab, float:1.3333334)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L21
            r1 = 1061158912(0x3f400000, float:0.75)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L22
        L21:
            r5 = r1
        L22:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            int r4 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            kotlin.Lazy r6 = com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumUIConfig.LIZ
            java.lang.Object r0 = r6.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r0 + 2
            r2 = 1
            int r3 = r3 - r2
            r0 = 8
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r3 = r3 * r0
            int r4 = r4 - r3
            java.lang.Object r0 = r6.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r4 = r4 / r0
            float r0 = (float) r4
            float r0 = r0 / r5
            int r0 = (int) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.im.infra.utils.IMExtKt.setHeight(r7, r0)
            return
        L80:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.ui.viewholder.SharedAlbumMediaViewHolder.h2(X.0Lm4, android.view.View):void");
    }
}
