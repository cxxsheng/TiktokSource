package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating;

import X.C0XNL;
import X.C1748680vUt;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.flowlayout.TagAdapter;
import com.bytedance.commerce.uikit.flowlayout.TagFlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating.basic.StarRatingBar;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EnterpriseServiceRatingView extends EnterpriseCustomerServiceCardBaseView {
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9715m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final float q;
    public int r;
    public final List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f9716t;
    public final Map<String, String> u;

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d0fc7;
    }

    private final StarRatingBar getRatingBar() {
        return (StarRatingBar) this.n.getValue();
    }

    private final TextView getTitleTv() {
        return (TextView) this.p.getValue();
    }

    public final Button getButton() {
        return (Button) this.f9715m.getValue();
    }

    public final TextView getRatingTv() {
        return (TextView) this.o.getValue();
    }

    public final TagFlowLayout<String> getTagFlowLayout() {
        return (TagFlowLayout) this.l.getValue();
    }

    public final void P1() {
        ViewGroup.LayoutParams layoutParams;
        TagFlowLayout<String> tagFlowLayout = getTagFlowLayout();
        if (tagFlowLayout != null && (layoutParams = tagFlowLayout.getLayoutParams()) != null) {
            layoutParams.width = (((int) this.q) - ((int) UIUtils.dip2Px(getContext(), 26.0f))) / 2;
        }
    }

    public final void I1() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        StarRatingBar ratingBar = getRatingBar();
        if (ratingBar != null) {
            int childCount = ratingBar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                StarRatingBar ratingBar2 = getRatingBar();
                if (ratingBar2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(ratingBar2, i)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setEnabled(false);
                }
            }
        }
    }

    public final LevelCommentProps getCommentProps() {
        String props;
        Module moduleLIZ;
        try {
            C1748680vUt content = getContent();
            if (content != null && (moduleLIZ = content.LIZ("level_comment")) != null) {
                props = moduleLIZ.getProps();
            } else {
                props = null;
            }
            return (LevelCommentProps) GsonUtil.fromJson(props, LevelCommentProps.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ser8.ent61", "gcom1pro7", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void L1() {
        int count;
        Set<Integer> selectedList;
        List listFilterNotNull;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Set<Integer> selectedList2;
        List listFilterNotNull2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        TagAdapter<String> tagAdapter;
        TagFlowLayout<String> tagFlowLayout = getTagFlowLayout();
        if (tagFlowLayout != null && (tagAdapter = tagFlowLayout.getTagAdapter()) != null) {
            count = tagAdapter.getCount();
        } else {
            count = 0;
        }
        for (int i = 0; i < count; i++) {
            TagFlowLayout<String> tagFlowLayout2 = getTagFlowLayout();
            if (tagFlowLayout2 != null && (selectedList2 = tagFlowLayout2.getSelectedList()) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(selectedList2)) != null && listFilterNotNull2.contains(Integer.valueOf(i))) {
                TagFlowLayout<String> tagFlowLayout3 = getTagFlowLayout();
                if (tagFlowLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagFlowLayout3, i)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setEnabled(false);
                }
            } else {
                TagFlowLayout<String> tagFlowLayout4 = getTagFlowLayout();
                if (tagFlowLayout4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagFlowLayout4, i)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                }
            }
        }
        TagFlowLayout<String> tagFlowLayout5 = getTagFlowLayout();
        if (tagFlowLayout5 != null && (selectedList = tagFlowLayout5.getSelectedList()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(selectedList)) != null && listFilterNotNull.size() == 1) {
            P1();
        }
    }

    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ser8.ent61", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_servicerating_EnterpriseServiceRatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseServiceRatingView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 332));
        this.f9715m = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 329));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 330));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 331));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 333));
        this.q = UIUtils.dip2Px(context, 263.0f);
        this.s = new ArrayList();
        this.f9716t = new ArrayList();
        this.u = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        r0 = r0.getText();
     */
    @Override // com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView, X.AbstractC1707290uQ8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(com.bytedance.im.core.model.Message r9, int r10, X.AbstractC575740MbJ r11, android.os.Bundle r12, X.InterfaceC1028630clW r13) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating.EnterpriseServiceRatingView.E1(com.bytedance.im.core.model.Message, int, X.0MbJ, android.os.Bundle, X.0clW):void");
    }
}
