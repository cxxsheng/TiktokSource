package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.AbstractC1898150zNy;
import X.C1373670lk2;
import X.C1897960zNf;
import X.C1898120zNv;
import X.C568660MBx;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS126S0201000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterPointViewHolder extends AbstractC1898150zNy {
    public final View b;
    public final C1898120zNv c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final TextView h;
    public final TextView i;
    public final View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterPointViewHolder(View parentView, C1898120zNv actions) {
        super(parentView);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.b = parentView;
        this.c = actions;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dd3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ddx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ddz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dd4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ddw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wc1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
    }

    @Override // X.AbstractC1898150zNy
    public final void h2(AbstractC1898150zNy vh, int i, C1897960zNf chapterInfo) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(chapterInfo, "chapterInfo");
        this.e.setText(C568660MBx.LIZ(C568660MBx.LJ((int) chapterInfo.LIZ.getTimestamp())));
        this.d.setText(String.valueOf(i + 1));
        TextView textView = this.h;
        String desc = chapterInfo.LIZ.getDesc();
        if (desc == null) {
            desc = "";
        }
        textView.setText(desc);
        String detail = chapterInfo.LIZ.getDetail();
        if (detail != null && detail.length() != 0) {
            this.i.setText(chapterInfo.LIZ.getDetail());
            ViewExtensionsKt.LJIIIIZZ(this.i);
        } else {
            ViewExtensionsKt.makeGone(this.i);
        }
        boolean z = chapterInfo.LIZIZ;
        this.j.setSelected(z);
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.f);
            ViewExtensionsKt.LJIIIIZZ(this.g);
        } else {
            ViewExtensionsKt.makeGone(this.f);
            ViewExtensionsKt.makeGone(this.g);
        }
        C1373670lk2.LIZLLL(this.f, new ALambdaS562S0200000_37(this, chapterInfo, 104));
        C1373670lk2.LIZLLL(this.g, new ALambdaS562S0200000_37(this, chapterInfo, 105));
        C1373670lk2.LIZLLL(this.b, new ALambdaS126S0201000_37(this, i, chapterInfo, 1));
    }
}
