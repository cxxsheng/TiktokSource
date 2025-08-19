package com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder;

import X.C0MR9;
import X.C0MRC;
import X.C0ZN5;
import X.C1749060vVV;
import X.C1838550xpq;
import X.C1838590xpu;
import X.C1841180xu5;
import X.C1842120xvb;
import X.C2072607xR;
import X.C460050HuC;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838610xpw;
import X.InterfaceC1838620xpx;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ContentViewHolder extends C0MRC {
    public final ViewGroup g;
    public final ImAvatarImageView h;
    public final FrameLayout i;
    public final ViewGroup j;
    public final TextView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f10644m;
    public final LinearLayout n;
    public final FrameLayout o;
    public final TextView p;
    public final FrameLayout q;
    public final LinearLayout r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10645t;

    public final LinearLayout l2() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.c;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null && !c1838550xpqLIZ.LJIIJJI) {
            return this.r;
        }
        return this.n;
    }

    public final void o2() {
        Integer num;
        C2072607xR c2072607xRLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(50331648);
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                int iIntValue = num.intValue();
                InterfaceC1838610xpw interfaceC1838610xpwLIZIZ = this.b.LJIIIIZZ.LIZIZ.LIZIZ();
                if (interfaceC1838610xpwLIZIZ != null && (c2072607xRLIZ = interfaceC1838610xpwLIZIZ.LIZ()) != null) {
                    c2072607xRLIZ.LIZ(iIntValue, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.i);
    }

    public void i2() {
        C1838550xpq c1838550xpqLIZ;
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        int iLIZIZ5;
        int iLIZIZ6;
        int iLIZIZ7;
        int iLIZIZ8;
        int iLIZIZ9;
        int iLIZIZ10;
        int i;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.c;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null) {
            c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ();
        } else {
            c1838550xpqLIZ = null;
        }
        if (c1838550xpqLIZ != null) {
            if (c1838550xpqLIZ.LJIILJJIL) {
                this.itemView.setPadding(c1838550xpqLIZ.LIZJ, 0, 0, 0);
            } else {
                View view = this.itemView;
                int i2 = c1838550xpqLIZ.LIZJ;
                view.setPadding(i2, 0, i2, 0);
            }
            C0ZN5.LIZ(this.h, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
            C0ZN5.LIZ(this.i, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
            if (c1838550xpqLIZ.LJ == LOCATION.TOP) {
                ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams2);
            }
            IMViewExtKt.LIZJ(this.j, c1838550xpqLIZ.LJFF);
            this.k.setTextSize(0, c1838550xpqLIZ.LJI);
            this.k.setTextColor(c1838550xpqLIZ.LJII);
            TextView textView = this.f10644m;
            if (textView != null) {
                textView.setTextSize(0, c1838550xpqLIZ.LJI);
            }
            TextView textView2 = this.f10644m;
            if (textView2 != null) {
                textView2.setTextColor(c1838550xpqLIZ.LJII);
            }
            this.p.setTextSize(0, c1838550xpqLIZ.LJIIIIZZ);
            this.p.setTextColor(c1838550xpqLIZ.LJIIIZ);
            if (c1838550xpqLIZ.LJIIJ) {
                this.p.setSingleLine(false);
                this.p.setMaxLines(2);
            } else {
                this.p.setMaxLines(1);
                this.p.setSingleLine(true);
            }
            View view2 = this.s;
            if (c1838550xpqLIZ.LJIILJJIL) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
            IMViewExtKt.LIZJ(this.s, c1838550xpqLIZ.LIZLLL + c1838550xpqLIZ.LJFF);
        }
        int iLJIIIIZZ = this.a.LJIIIIZZ();
        if (iLJIIIIZZ != 0) {
            if (iLJIIIIZZ != 1) {
                if (iLJIIIIZZ != 2) {
                    if (iLJIIIIZZ != 3) {
                        if (iLJIIIIZZ != 4) {
                            if (iLJIIIIZZ != 5) {
                                ViewGroup viewGroup = this.g;
                                int iLIZIZ11 = UExKt.LIZIZ(0);
                                if (c1838550xpqLIZ != null) {
                                    iLIZIZ9 = c1838550xpqLIZ.LIZIZ;
                                } else {
                                    iLIZIZ9 = UExKt.LIZIZ(0);
                                }
                                int iLIZIZ12 = UExKt.LIZIZ(0);
                                if (c1838550xpqLIZ != null) {
                                    iLIZIZ10 = c1838550xpqLIZ.LIZIZ;
                                } else {
                                    iLIZIZ10 = UExKt.LIZIZ(0);
                                }
                                viewGroup.setPadding(iLIZIZ11, iLIZIZ9, iLIZIZ12, iLIZIZ10);
                                return;
                            }
                            ViewGroup viewGroup2 = this.g;
                            int iLIZIZ13 = UExKt.LIZIZ(0);
                            if (c1838550xpqLIZ != null) {
                                iLIZIZ7 = c1838550xpqLIZ.LIZIZ;
                            } else {
                                iLIZIZ7 = UExKt.LIZIZ(0);
                            }
                            int iLIZIZ14 = UExKt.LIZIZ(12);
                            if (c1838550xpqLIZ != null) {
                                iLIZIZ8 = c1838550xpqLIZ.LIZIZ;
                            } else {
                                iLIZIZ8 = UExKt.LIZIZ(0);
                            }
                            viewGroup2.setPadding(iLIZIZ13, iLIZIZ7, iLIZIZ14, iLIZIZ8);
                            return;
                        }
                    }
                }
                ViewGroup viewGroup3 = this.g;
                int iLIZIZ15 = UExKt.LIZIZ(0);
                if (c1838550xpqLIZ != null) {
                    iLIZIZ5 = c1838550xpqLIZ.LIZIZ;
                } else {
                    iLIZIZ5 = UExKt.LIZIZ(0);
                }
                int iLIZIZ16 = UExKt.LIZIZ(12);
                if (c1838550xpqLIZ != null) {
                    iLIZIZ6 = c1838550xpqLIZ.LIZIZ;
                } else {
                    iLIZIZ6 = UExKt.LIZIZ(0);
                }
                viewGroup3.setPadding(iLIZIZ15, iLIZIZ5, iLIZIZ16, iLIZIZ6);
                return;
            }
            ViewGroup viewGroup4 = this.g;
            int iLIZIZ17 = UExKt.LIZIZ(12);
            if (c1838550xpqLIZ != null) {
                iLIZIZ3 = c1838550xpqLIZ.LIZIZ;
            } else {
                iLIZIZ3 = UExKt.LIZIZ(0);
            }
            int iLIZIZ18 = UExKt.LIZIZ(0);
            if (c1838550xpqLIZ != null) {
                iLIZIZ4 = c1838550xpqLIZ.LIZIZ;
            } else {
                iLIZIZ4 = UExKt.LIZIZ(0);
            }
            viewGroup4.setPadding(iLIZIZ17, iLIZIZ3, iLIZIZ18, iLIZIZ4);
            return;
        }
        ViewGroup viewGroup5 = this.g;
        int iLIZIZ19 = UExKt.LIZIZ(0);
        if (c1838550xpqLIZ != null) {
            iLIZIZ = c1838550xpqLIZ.LIZIZ;
            iLIZIZ2 = c1838550xpqLIZ.LIZIZ;
        } else {
            iLIZIZ = UExKt.LIZIZ(0);
            iLIZIZ2 = UExKt.LIZIZ(0);
        }
        viewGroup5.setPadding(iLIZIZ19, iLIZIZ, 0, iLIZIZ2);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j2(int r13, X.C1842120xvb r14) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder.j2(int, X.0xvb):void");
    }

    public static void p2(ViewGroup tagContainer, int i, InterfaceC1838620xpx tagRender) {
        Integer num;
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
        Intrinsics.checkNotNullParameter(tagRender, "tagRender");
        int childCount = tagContainer.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagContainer, i2);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(i);
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                int iIntValue = num.intValue();
                C2072607xR c2072607xRLIZ = tagRender.LIZ();
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                c2072607xRLIZ.LIZ(iIntValue, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(tagContainer);
    }

    public final void m2(TextView textView, String str, C1838590xpu c1838590xpu) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        SpannableString cache;
        Pair<String, ? extends SpannableString> pair;
        if (str == null) {
            return;
        }
        if (this.b.LIZJ.LIZ == PickerTheme.LIGHT) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060156);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060180);
        }
        Pair<String, ? extends SpannableString> pair2 = c1838590xpu.LIZJ;
        String first = null;
        if (pair2 != null) {
            first = pair2.getFirst();
        }
        if (!Intrinsics.areEqual(first, str) || (pair = c1838590xpu.LIZJ) == null || (cache = pair.getSecond()) == null) {
            cache = C460050HuC.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, c1838590xpu.LIZIZ, str, c1838590xpu.LIZ);
            Intrinsics.checkNotNull(cache);
            Intrinsics.checkNotNullParameter(cache, "cache");
            c1838590xpu.LIZJ = TuplesKt.to(str, cache);
        }
        textView.setText(cache);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentViewHolder(View itemView, C0MR9 cellRender, C1841180xu5 params, InterfaceC1838040xp1 interfaceC1838040xp1) {
        super(itemView, cellRender, params, interfaceC1838040xp1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        Intrinsics.checkNotNullParameter(params, "params");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (ImAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bc9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0mv_res_0x7f0aad6b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0qt_res_0x7f0aae09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f10644m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0qn_res_0x7f0aae03);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zdv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.n = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zfg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uwp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zcb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.evc);
        this.f10645t = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 316));
    }

    public final void k2(LinearLayout linearLayout, InterfaceC1838620xpx interfaceC1838620xpx, int i, C1842120xvb c1842120xvb) {
        View viewLJ;
        int iIntValue;
        p2(linearLayout, i, interfaceC1838620xpx);
        List<C1749060vVV> listLIZLLL = interfaceC1838620xpx.LIZLLL(c1842120xvb);
        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
            linearLayout.setVisibility(0);
            int i2 = 0;
            for (C1749060vVV c1749060vVV : listLIZLLL) {
                List list = (List) ((LinkedHashMap) interfaceC1838620xpx.LIZ().LIZ).get(Integer.valueOf(c1749060vVV.LIZ));
                if (list == null || (viewLJ = (View) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list)) == null) {
                    Context context = this.i.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    viewLJ = interfaceC1838620xpx.LJ(context, c1749060vVV, c1842120xvb);
                    if (viewLJ != null) {
                        viewLJ.setTag(i, Integer.valueOf(c1749060vVV.LIZ));
                    }
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i2 == 0) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Number) this.f10645t.getValue()).intValue();
                }
                layoutParams.setMarginStart(iIntValue);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ, layoutParams);
                LayoutParamsExtKt.setLayoutGravity(viewLJ, 16);
                interfaceC1838620xpx.LJFF(viewLJ, c1749060vVV, c1842120xvb);
                linearLayout.addView(viewLJ);
                i2++;
            }
            return;
        }
        linearLayout.setVisibility(8);
    }
}
