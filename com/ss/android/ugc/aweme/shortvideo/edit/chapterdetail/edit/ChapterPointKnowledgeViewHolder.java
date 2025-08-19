package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.AbstractC1898150zNy;
import X.C1373670lk2;
import X.C1897960zNf;
import X.C1898120zNv;
import X.C568660MBx;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS126S0201000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChapterPointKnowledgeViewHolder extends AbstractC1898150zNy {
    public final View b;
    public final C1898120zNv c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final TextView h;
    public final LinearLayout i;
    public final View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterPointKnowledgeViewHolder(View parentView, C1898120zNv actions) {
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wc1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
    }

    public static void i2(View view, ChapterPoint chapterPoint) {
        int i;
        if (view == null || chapterPoint == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dd2);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dd1);
        int i2 = 8;
        if (textView != null) {
            String desc = chapterPoint.getDesc();
            if (desc != null && desc.length() != 0) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        if (textView2 != null) {
            String detail = chapterPoint.getDetail();
            if (detail != null && detail.length() != 0) {
                i2 = 0;
            }
            textView2.setVisibility(i2);
        }
        if (textView != null) {
            textView.setText(chapterPoint.getDesc());
        }
        if (textView2 != null) {
            textView2.setText(chapterPoint.getDetail());
        }
    }

    @Override // X.AbstractC1898150zNy
    public final void h2(AbstractC1898150zNy vh, int i, C1897960zNf chapterInfo) {
        boolean z;
        ChapterPoint chapterPoint;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(chapterInfo, "chapterInfo");
        this.d.setText(String.valueOf(i + 1));
        this.e.setText(C568660MBx.LIZ(C568660MBx.LJ((int) chapterInfo.LIZ.getTimestamp())));
        TextView textView = this.h;
        String desc = chapterInfo.LIZ.getDesc();
        if (desc == null) {
            desc = "";
        }
        textView.setText(desc);
        List<ChapterPoint> points = chapterInfo.LIZ.getPoints();
        if (points != null && this.i.getChildCount() == points.size()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.i);
            List<ChapterPoint> points2 = chapterInfo.LIZ.getPoints();
            if (points2 != null) {
                for (ChapterPoint chapterPoint2 : points2) {
                    View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.__res_0x7f0d1fd9, (ViewGroup) null);
                    i2(viewInflate, chapterPoint2);
                    this.i.addView(viewInflate);
                }
            }
        } else {
            int childCount = this.i.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i2);
                List<ChapterPoint> points3 = chapterInfo.LIZ.getPoints();
                if (points3 != null) {
                    chapterPoint = (ChapterPoint) CollectionsKt___CollectionsKt.getOrNull(points3, i2);
                } else {
                    chapterPoint = null;
                }
                i2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, chapterPoint);
            }
        }
        boolean z2 = chapterInfo.LIZIZ;
        this.j.setSelected(z2);
        if (z2) {
            ViewExtensionsKt.LJIIIIZZ(this.f);
            ViewExtensionsKt.LJIIIIZZ(this.g);
        } else {
            ViewExtensionsKt.makeGone(this.f);
            ViewExtensionsKt.makeGone(this.g);
        }
        C1373670lk2.LIZLLL(this.f, new ALambdaS562S0200000_37(this, chapterInfo, 102));
        C1373670lk2.LIZLLL(this.g, new ALambdaS562S0200000_37(this, chapterInfo, 103));
        C1373670lk2.LIZLLL(this.b, new ALambdaS126S0201000_37(this, i, chapterInfo, 0));
    }
}
