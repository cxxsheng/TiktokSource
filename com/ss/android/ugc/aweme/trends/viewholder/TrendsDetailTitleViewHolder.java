package com.ss.android.ugc.aweme.trends.viewholder;

import X.C1075010dyK;
import X.C1334970kjc;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TrendsDetailTitleViewHolder extends TrendsDetailBaseViewHolder<C1334970kjc> {
    public final OwnerViewModelLazy i;
    public final OwnerViewModelLazy j;
    public final ViewGroup k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f13660m;
    public final DmtTextView n;
    public final DmtTextView o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x040e  */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailTitleViewHolder.i2():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailTitleViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1015), null);
        this.j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAwemeViewModel.class), new ALambdaS859S0100000_28(this, 1014), null);
        this.k = (ViewGroup) h2(R.id._07j_res_0x7f0ab0bf);
        this.l = (ImageView) h2(R.id._07k_res_0x7f0ab0c0);
        this.f13660m = (DmtTextView) h2(R.id._07h_res_0x7f0ab0bd);
        this.n = (DmtTextView) h2(R.id._07g_res_0x7f0ab0bc);
        this.o = (DmtTextView) h2(R.id._06v_res_0x7f0ab0a3);
    }

    public static void l2(View view, String str, String str2) {
        Object objCreateFailure;
        Object objCreateFailure2;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.vie.tre3", "segraba", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                int iIntValue = num.intValue();
                try {
                    objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tre.vie.tre3", "segraba", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                Integer num2 = (Integer) obj;
                if (num2 != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{iIntValue, num2.intValue()});
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    view.setBackground(gradientDrawable);
                }
            }
        }
    }
}
