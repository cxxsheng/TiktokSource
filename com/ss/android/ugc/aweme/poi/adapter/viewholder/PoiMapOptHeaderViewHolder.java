package com.ss.android.ugc.aweme.poi.adapter.viewholder;

import X.AnonymousClass1607;
import X.C0XUD;
import X.C10709040q;
import X.C160A;
import X.C160D;
import X.C160F;
import X.C20746015zz;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class PoiMapOptHeaderViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Fragment b;
    public PoiDetail c;
    public final C160F d;
    public C20746015zz e;
    public RoutePlan f;
    public C10709040q g;
    public C10709040q h;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i2() {
        /*
            r5 = this;
            X.160F r4 = r5.d
            r3 = 0
            if (r4 == 0) goto L3f
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            r2 = 0
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getCityCode()
        Le:
            boolean r0 = X.C160M.LIZJ(r0)
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = X.C160F.Yk1(r0)
            if (r0 == 0) goto L42
            r1 = 1
        L20:
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.poi.model.PoiStruct r2 = r0.poiStruct
        L26:
            com.ss.android.ugc.aweme.location.LocationResult r0 = r4.d
            boolean r0 = X.C160M.LIZLLL(r0, r2)
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = X.C160F.Zk1(r0)
            if (r0 == 0) goto L40
            r0 = 1
        L3a:
            if (r1 != 0) goto L3e
            if (r0 == 0) goto L3f
        L3e:
            r3 = 1
        L3f:
            return r3
        L40:
            r0 = 0
            goto L3a
        L42:
            r1 = 0
            goto L20
        L44:
            r0 = r2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapOptHeaderViewHolder.i2():boolean");
    }

    public static void j2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = measuredHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.poi.model.PoiDetail r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapOptHeaderViewHolder.h2(com.ss.android.ugc.aweme.poi.model.PoiDetail):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMapOptHeaderViewHolder(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = view;
        this.b = fragment;
        this.d = (C160F) C0XUD.LIZ(view.getContext(), C160F.class);
        this.f = RoutePlan.RouteDrive;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 12;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wjy), iRoundToInt, iRoundToInt2);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wj__res_0x7f0a93ba), iRoundToInt, iRoundToInt2);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wj9), iRoundToInt, iRoundToInt2);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wkb), iRoundToInt, iRoundToInt2);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wjv), iRoundToInt3, iRoundToInt4);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wj_), iRoundToInt3, iRoundToInt4);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wj8), iRoundToInt3, iRoundToInt4);
        l2((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wka), iRoundToInt3, iRoundToInt4);
    }

    public final void k2(RoutePlan routePlan, Integer num) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(routePlan, "routePlan");
        if (AnonymousClass1607.LIZ(num)) {
            return;
        }
        if (num != null) {
            strLIZIZ = AnonymousClass1607.LIZIZ(num.intValue());
        } else {
            strLIZIZ = null;
        }
        int i = C160A.LIZ[routePlan.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wka)).setTextColor(ResUtilKt.getColor(R.color.TextReverse2));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wkb)).setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060192));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wkb)).setText(strLIZIZ);
                        return;
                    }
                    return;
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj8)).setTextColor(ResUtilKt.getColor(R.color.TextReverse2));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj9)).setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060192));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj9)).setText(strLIZIZ);
                return;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj_)).setTextColor(ResUtilKt.getColor(R.color.TextReverse2));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj__res_0x7f0a93ba)).setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060192));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj__res_0x7f0a93ba)).setText(strLIZIZ);
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjv)).setTextColor(ResUtilKt.getColor(R.color.TextReverse2));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjy)).setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060192));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjy)).setText(strLIZIZ);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjx);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ResUtilKt.getString(R.string.__res_0x7f116a08));
        sb.append(strLIZIZ);
        textView.setText(StringBuilderCache.release(sb));
    }

    public final void m2(RoutePlan routePlan, boolean z) {
        MutableLiveData<C160D> mutableLiveData;
        C160D value;
        MutableLiveData<C160D> mutableLiveData2;
        C160D value2;
        MutableLiveData<C160D> mutableLiveData3;
        C160D value3;
        MutableLiveData<C160D> mutableLiveData4;
        C160D value4;
        int i = C160A.LIZ[routePlan.ordinal()];
        int i2 = R.color.__res_0x7f060192;
        int i3 = R.color.TextReverse2;
        Integer numValueOf = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        C160F c160f = this.d;
                        if (c160f != null && (mutableLiveData4 = c160f.q) != null && (value4 = mutableLiveData4.getValue()) != null) {
                            numValueOf = Integer.valueOf(value4.LIZ);
                        }
                        if (AnonymousClass1607.LIZ(numValueOf)) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wkc).setSelected(z);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wka);
                        if (z) {
                            i3 = R.color.__res_0x7f060242;
                        }
                        textView.setTextColor(ResUtilKt.getColor(i3));
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wkb);
                        if (z) {
                            i2 = R.color.__res_0x7f060242;
                        }
                        textView2.setTextColor(ResUtilKt.getColor(i2));
                        return;
                    }
                    return;
                }
                C160F c160f2 = this.d;
                if (c160f2 != null && (mutableLiveData3 = c160f2.q) != null && (value3 = mutableLiveData3.getValue()) != null) {
                    numValueOf = Integer.valueOf(value3.LIZIZ);
                }
                if (AnonymousClass1607.LIZ(numValueOf)) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj__res_0x7f0a93b8).setSelected(z);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj8);
                if (z) {
                    i3 = R.color.__res_0x7f060242;
                }
                textView3.setTextColor(ResUtilKt.getColor(i3));
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj9);
                if (z) {
                    i2 = R.color.__res_0x7f060242;
                }
                textView4.setTextColor(ResUtilKt.getColor(i2));
                return;
            }
            C160F c160f3 = this.d;
            if (c160f3 != null && (mutableLiveData2 = c160f3.q) != null && (value2 = mutableLiveData2.getValue()) != null) {
                numValueOf = Integer.valueOf(value2.LIZJ);
            }
            if (AnonymousClass1607.LIZ(numValueOf)) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj__res_0x7f0a93bb).setSelected(z);
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj_);
            if (z) {
                i3 = R.color.__res_0x7f060242;
            }
            textView5.setTextColor(ResUtilKt.getColor(i3));
            TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wj__res_0x7f0a93ba);
            if (z) {
                i2 = R.color.__res_0x7f060242;
            }
            textView6.setTextColor(ResUtilKt.getColor(i2));
            return;
        }
        C160F c160f4 = this.d;
        if (c160f4 != null && (mutableLiveData = c160f4.q) != null && (value = mutableLiveData.getValue()) != null) {
            numValueOf = Integer.valueOf(value.LIZLLL);
        }
        if (AnonymousClass1607.LIZ(numValueOf)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjz).setSelected(z);
        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjv);
        if (z) {
            i3 = R.color.__res_0x7f060242;
        }
        textView7.setTextColor(ResUtilKt.getColor(i3));
        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wjy);
        if (z) {
            i2 = R.color.__res_0x7f060242;
        }
        textView8.setTextColor(ResUtilKt.getColor(i2));
    }

    public static void l2(AppCompatTextView appCompatTextView, int i, int i2) {
        appCompatTextView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, 1, 0);
    }
}
