package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.AbstractC1838680xq3;
import X.C1841300xuH;
import X.InterfaceC1841240xuB;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveRecGroupBottomRender extends AbstractC1838680xq3 {
    public final Context LIZIZ;
    public final InterfaceC1841240xuB LIZJ;
    public ViewGroup LIZLLL;
    public ImImageView LJ;
    public TextView LJFF;
    public C1841300xuH LJI;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // X.AbstractC1838680xq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(android.content.Context r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r6)
            r2 = 2131564695(0x7f0d1897, float:1.8754883E38)
            r0 = 0
            r1 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r3, r2, r0, r1)
            boolean r1 = r4 instanceof android.view.ViewGroup
            if (r1 == 0) goto L5b
            if (r4 == 0) goto L5c
            r1 = 2131381332(0x7f0a4c54, float:1.8382978E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L21:
            r5.LIZLLL = r1
            if (r4 == 0) goto L59
            r1 = 2131381333(0x7f0a4c55, float:1.838298E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r1)
            com.ss.android.ugc.exview.ImImageView r1 = (com.ss.android.ugc.exview.ImImageView) r1
        L2e:
            r5.LJ = r1
            if (r4 == 0) goto L3b
            r0 = 2131382080(0x7f0a4f40, float:1.8384495E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
        L3b:
            r5.LJFF = r0
            android.view.ViewGroup r3 = r5.LIZLLL
            if (r3 == 0) goto L4d
            kotlin.jvm.internal.ALambdaS920S0100000_36 r2 = new kotlin.jvm.internal.ALambdaS920S0100000_36
            r0 = 167(0xa7, float:2.34E-43)
            r2.<init>(r5, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.onDebounceClick(r0, r3, r2)
        L4d:
            X.0xuB r0 = r5.LIZJ
            r0.LJ()
            X.0xuH r1 = r5.LJI
            r0 = 1
            r5.LIZIZ(r1, r0)
            return r4
        L59:
            r1 = r0
            goto L2e
        L5b:
            r4 = r0
        L5c:
            r1 = r0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupBottomRender.LIZ(android.content.Context):android.view.View");
    }

    public IncentiveRecGroupBottomRender(Context context, InterfaceC1841240xuB recPickerContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recPickerContext, "recPickerContext");
        this.LIZIZ = context;
        this.LIZJ = recPickerContext;
        this.LJI = new C1841300xuH(0);
    }

    public final void LIZIZ(C1841300xuH c1841300xuH, boolean z) {
        TextView textView;
        ImImageView imImageView;
        if ((!Intrinsics.areEqual(c1841300xuH.LIZ, this.LJI.LIZ) || z) && (textView = this.LJFF) != null) {
            textView.setText(c1841300xuH.LIZ);
        }
        boolean z2 = c1841300xuH.LIZIZ;
        if ((z2 != this.LJI.LIZIZ || z) && (imImageView = this.LJ) != null) {
            ViewExtentionKt.LIZIZ(imImageView, z2);
        }
        boolean z3 = c1841300xuH.LIZJ;
        if (z3 != this.LJI.LIZJ || z) {
            if (z3) {
                ViewGroup viewGroup = this.LIZLLL;
                if (viewGroup != null) {
                    viewGroup.setBackground(ContextCompat.getDrawable(this.LIZIZ, R.drawable.im_incentive_recommend_group_availiable_invite_bg));
                }
                TextView textView2 = this.LJFF;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ, R.color.white));
                }
            } else {
                ViewGroup viewGroup2 = this.LIZLLL;
                if (viewGroup2 != null) {
                    viewGroup2.setBackground(ContextCompat.getDrawable(this.LIZIZ, R.drawable.im_incentive_recommend_group_unavailiable_invite_bg));
                }
                TextView textView3 = this.LJFF;
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ, R.color.__res_0x7f060192));
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshState new: ");
        sb.append(c1841300xuH);
        sb.append(", old: ");
        sb.append(this.LJI);
        sb.append(", force: ");
        sb.append(z);
        IMLog.i("IncentiveRecGroupBottomRender", StringBuilderCache.release(sb));
        this.LJI = c1841300xuH;
    }
}
