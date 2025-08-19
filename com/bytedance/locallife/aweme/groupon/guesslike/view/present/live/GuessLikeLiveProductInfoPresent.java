package com.bytedance.locallife.aweme.groupon.guesslike.view.present.live;

import X.AbstractC997640bxX;
import X.C997250bwu;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.aweme.groupon.basic.ui.RoundLinearLayout;
import com.bytedance.locallife.aweme.groupon.guesslike.view.base.RichTextTagView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.base.TagsContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class GuessLikeLiveProductInfoPresent extends AbstractC997640bxX {
    public RichTextTagView e;
    public TagsContainer f;
    public View g;
    public DuxTextView h;
    public DuxTextView i;
    public View j;
    public DuxTextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f7965m;
    public final boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GuessLikeLiveProductInfoPresent(X.C991430bnW r3) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>(r3)
            X.0bQY r0 = r3.u
            if (r0 == 0) goto L22
            X.0UPY r0 = r0.LJ
            if (r0 == 0) goto L22
            int r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L22
        L17:
            r2.f7965m = r0
            java.lang.String r0 = r3.f2771m
            boolean r0 = X.C1001080c35.LIZIZ(r0)
            r2.n = r0
            return
        L22:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveProductInfoPresent.<init>(X.0bnW):void");
    }

    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C997250bwu.LIZ(this.d)) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_4_res_0x7f0a4619);
        DuxTextView duxTextView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (C997250bwu.LIZIZ(this.d)) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = (RichTextTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j___res_0x7f0a4621);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_3_res_0x7f0a4618);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j___res_0x7f0a4620);
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_8_res_0x7f0a461d);
        if (duxTextView2 != null) {
            duxTextView2.setTag(R.id.ihz, 100);
        } else {
            duxTextView2 = null;
        }
        this.h = duxTextView2;
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_7_res_0x7f0a461c);
        if (duxTextView3 != null) {
            duxTextView3.setTag(R.id.ihz, 10);
            duxTextView = duxTextView3;
        }
        this.i = duxTextView;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j___res_0x7f0a461f);
        TagsContainer tagsContainer = (TagsContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_9_res_0x7f0a461e);
        tagsContainer.setAsyncLoadImg(this.f7965m);
        tagsContainer.setEnableSetCustomCache(this.n);
        tagsContainer.setUseWrapContentForHeight(true);
        tagsContainer.setTextViewProvider(new ALambdaS496S0200000_23(this, tagsContainer, 22));
        this.f = tagsContainer;
        if (C997250bwu.LIZIZ(this.d)) {
            RoundLinearLayout roundLinearLayout = (RoundLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.j_4_res_0x7f0a4619);
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            roundLinearLayout.updateRadius(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
            ViewGroup.LayoutParams layoutParams = roundLinearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.leftMargin = iRoundToInt2;
            marginLayoutParams.rightMargin = iRoundToInt2;
            marginLayoutParams.bottomMargin = iRoundToInt2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    @Override // X.AbstractC997640bxX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C996410bvY r18) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveProductInfoPresent.T(X.0bvY):void");
    }
}
