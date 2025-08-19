package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption;

import X.AbstractC1067940dmv;
import X.C08MM;
import X.C1066980dlN;
import X.C811920VmN;
import X.C866803Kd;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.slides.minidetail.utils.AdTextDescribeUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class DescTextPresenter extends AbstractC1067940dmv implements C08MM {
    public View j;
    public LinearLayout k;
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 54), null);

    /* renamed from: m, reason: collision with root package name */
    public String f7746m = "";

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
    }

    @Override // X.C08MM
    public final MentionTextView LJIJJLI() {
        return LJJJJIZL();
    }

    @Override // X.C08MM
    public final LinearLayout LJIL() {
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llAdTag");
            return null;
        }
        return linearLayout;
    }

    @Override // X.AbstractC1067940dmv, X.AbstractC1077990e38
    public final void LJJIIZ() {
        int i;
        MentionTextView mentionTextView = (MentionTextView) LJJII(R.id.tv_desc);
        Intrinsics.checkNotNullParameter(mentionTextView, "<set-?>");
        this.i = mentionTextView;
        MentionTextView mentionTextViewLJJJJIZL = LJJJJIZL();
        Context context = getContext();
        if (!TiktokSkinHelper.isNightMode()) {
            i = R.color.__res_0x7f0601f4;
        } else {
            i = R.color.__res_0x7f0611ad;
        }
        mentionTextViewLJJJJIZL.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        super.LJJIIZ();
        LJJII(R.id.z0u);
        this.j = LJJII(R.id.z0j);
        LJJII(R.id._3an_res_0x7f0abe73);
        this.k = (LinearLayout) LJJII(R.id.ta8);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    @Override // X.AbstractC1067940dmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.model.TextExtraStruct> LJJJJI() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r13.LJJJI()
            java.util.List r4 = r0.getTextExtra()
            r9 = 0
            if (r4 == 0) goto Lf2
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lf2
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r13.LJJJI()
            r12 = 0
            if (r2 == 0) goto Lee
            java.lang.String r0 = r2.getDesc()
        L1c:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Leb
            com.ss.android.ugc.aweme.model.TextExtraStruct r1 = X.C811920VmN.LIZJ(r2)
            com.ss.android.ugc.aweme.model.TextExtraStruct r3 = X.C811920VmN.LIZIZ(r2)
            if (r1 == 0) goto Leb
            int r2 = r1.getEnd()
            int r0 = r1.getStart()
            int r2 = r2 - r0
            if (r3 == 0) goto Le8
            int r1 = r1.getEnd()
            int r0 = r3.getStart()
            if (r1 != r0) goto Le8
            int r1 = r3.getEnd()
            int r0 = r3.getStart()
            int r1 = r1 - r0
        L4a:
            int r1 = r1 + r2
        L4b:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r4.size()
            r3.<init>(r0)
            java.util.Iterator r6 = r4.iterator()
        L58:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lf1
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.model.TextExtraStruct r4 = (com.ss.android.ugc.aweme.model.TextExtraStruct) r4
            int r0 = r4.getType()
            r2 = 5
            if (r0 != r2) goto L95
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            android.view.View r0 = r13.LJJII(r0)
            com.ss.android.ugc.aweme.views.MentionTextView r0 = (com.ss.android.ugc.aweme.views.MentionTextView) r0
            java.lang.CharSequence r7 = r0.getText()
            if (r7 == 0) goto L95
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L95
            java.lang.String r8 = r4.getSearchText()
            if (r8 == 0) goto L95
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 != 0) goto L95
            r11 = 6
            r10 = r9
            int r0 = kotlin.text.StringsKt.indexOf$default(r7, r8, r9, r10, r11, r12)
            if (r0 < 0) goto L95
            goto L58
        L95:
            int r5 = r4.getType()
            r0 = 7
            if (r5 == r0) goto Ld1
            int r5 = r4.getType()
            r0 = 8
            if (r5 == r0) goto Ld1
            com.ss.android.ugc.aweme.model.TextExtraStruct r5 = r4.m943clone()
            java.lang.String r0 = "clone(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            int r0 = r5.getStart()
            int r0 = r0 - r1
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r9)
            r5.setStart(r0)
            int r0 = r5.getEnd()
            int r0 = r0 - r1
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r9)
            r5.setEnd(r0)
            int r0 = r4.getType()
            if (r0 != r2) goto Lce
            r5.setCustomSpan(r12)
        Lce:
            r3.add(r5)
        Ld1:
            int r2 = r4.getType()
            r0 = 12
            if (r2 != r0) goto L58
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r13.LJJJI()
            com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams r0 = r13.LJJIJL()
            r0.getEventType()
            goto L58
        Le8:
            r1 = 0
            goto L4a
        Leb:
            r1 = 0
            goto L4b
        Lee:
            r0 = r12
            goto L1c
        Lf1:
            return r3
        Lf2:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.caption.DescTextPresenter.LJJJJI():java.util.List");
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        int i;
        View viewLJJIII;
        String strLIZ = C811920VmN.LIZ(LJJJI());
        this.f7746m = strLIZ;
        if (StringsKt__StringsKt.isBlank(strLIZ) && (viewLJJIII = LJJIII(R.id.tv_title)) != null) {
            ViewExKt.LIZ(0, viewLJJIII);
        }
        AdTextDescribeUtil adTextDescribeUtil = new AdTextDescribeUtil(this.f7746m, this);
        if (!TextUtils.isEmpty(adTextDescribeUtil.LIZ)) {
            String str = adTextDescribeUtil.LIZ;
            if (!adTextDescribeUtil.LIZJ()) {
                adTextDescribeUtil.LIZLLL = 0;
                adTextDescribeUtil.LJ = 0;
            } else {
                int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(adTextDescribeUtil.LIZIZ.getContext()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (adTextDescribeUtil.LIZIZ(adTextDescribeUtil.LIZ) + ((Number) adTextDescribeUtil.LJFF.getValue()).intValue() + (adTextDescribeUtil.LIZ() * 2) < fixedScreenWidth) {
                    ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f070a40);
                    adTextDescribeUtil.LIZ();
                }
                int iLIZIZ = adTextDescribeUtil.LIZIZ(str);
                if (((Number) adTextDescribeUtil.LJFF.getValue()).intValue() + iLIZIZ + (adTextDescribeUtil.LIZ() * 2) >= fixedScreenWidth) {
                    adTextDescribeUtil.LIZLLL = 0;
                    adTextDescribeUtil.LJ = 0;
                } else {
                    adTextDescribeUtil.LIZLLL = ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f070a40);
                    adTextDescribeUtil.LJ = iLIZIZ + adTextDescribeUtil.LIZ();
                }
            }
            if (adTextDescribeUtil.LIZJ()) {
                ViewGroup.LayoutParams layoutParams = adTextDescribeUtil.LIZJ.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = adTextDescribeUtil.LJ;
                marginLayoutParams.topMargin = adTextDescribeUtil.LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(adTextDescribeUtil.LIZJ, marginLayoutParams);
            }
        }
        LJJJJJL(this.f7746m);
        if (C1066980dlN.LIZJ(LJJJI())) {
            Regex regex = new Regex(C1066980dlN.LIZ(LJJJI()));
            CharSequence text = LJJJJIZL().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            MatchResult matchResultFind$default = Regex.find$default(regex, text, 0, 2, null);
            if (TiktokSkinHelper.isNightMode()) {
                i = R.color.Secondary;
            } else {
                i = R.color.__res_0x7f0601f4;
            }
            if (matchResultFind$default != null) {
                MentionTextView mentionTextViewLJJJJIZL = LJJJJIZL();
                CharSequence charSequenceLIZIZ = C1066980dlN.LIZIZ(LJJJI(), new SpannableStringBuilder(LJJJJIZL().getText()), getContext(), i, matchResultFind$default.getValue(), LJJIJL().getEventType());
                if (charSequenceLIZIZ == null) {
                    charSequenceLIZIZ = LJJJJIZL().getText();
                }
                mentionTextViewLJJJJIZL.setText(charSequenceLIZIZ);
            }
        }
        ((LargeScreenPageVM) this.l.getValue()).e.LIZLLL(getOwner(), new C866803Kd(new ALambdaS908S0100000_24(this, 32)));
    }
}
