package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C05GL;
import X.C1383005Mr;
import X.C1383105Ms;
import X.ViewTreeObserverOnGlobalLayoutListenerC1383305Mu;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateRule;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateRuleSection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PublicGroupCreateRulesDialog extends BottomSheetDialogFragment {
    public static final C05GL Companion = new C05GL();
    public View contentView;

    private final void setupExpandState() {
        View view = this.contentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
    }

    private final void setupWindow() {
        WindowManager.LayoutParams attributes;
        Window window;
        Window window2;
        Window window3;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window3, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
        } else {
            attributes = null;
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setAttributes(attributes);
        }
    }

    private final void setupRules() throws Throwable {
        List<PublicGroupCreateRuleSection> listLIZ;
        boolean z;
        boolean z2;
        int i;
        PublicGroupCreateInfo publicGroupCreateInfo = C1383105Ms.LIZ;
        if (publicGroupCreateInfo != null && (listLIZ = publicGroupCreateInfo.LIZ()) != null) {
            View view = this.contentView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                view = null;
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wlr);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            boolean z3 = false;
            int i2 = 0;
            for (Object obj : listLIZ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PublicGroupCreateRuleSection publicGroupCreateRuleSection = (PublicGroupCreateRuleSection) obj;
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                LinearLayout linearLayoutBuildSectionView = buildSectionView(z);
                List<PublicGroupCreateRule> listLIZIZ = publicGroupCreateRuleSection.LIZIZ();
                if (listLIZIZ != null) {
                    int i4 = 0;
                    int i5 = 0;
                    for (Object obj2 : listLIZIZ) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PublicGroupCreateRule publicGroupCreateRule = (PublicGroupCreateRule) obj2;
                        if (publicGroupCreateRuleSection.LIZ() == i5) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1a04, linearLayoutBuildSectionView, z3);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
                        String strLIZIZ = publicGroupCreateRule.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        textView.setText(strLIZIZ);
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
                        String strLIZ = publicGroupCreateRule.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        textView2.setText(strLIZ);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u_o);
                        if (z2) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
                        if (z2) {
                            View view2 = this.contentView;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                view2 = null;
                            }
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getContext().getResources(), R.color.__res_0x7f060156));
                        }
                        linearLayoutBuildSectionView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        i4++;
                        i5 = i6;
                        z3 = false;
                    }
                    if (i4 > 0 && viewGroup != null) {
                        viewGroup.addView(linearLayoutBuildSectionView);
                    }
                }
                i2 = i3;
            }
        }
    }

    public final void setupContentViewHeight() {
        View view = this.contentView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        int i = (int) (view.getContext().getResources().getDisplayMetrics().heightPixels * 0.9d);
        View view3 = this.contentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vx1);
        View view4 = this.contentView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view4 = null;
        }
        float height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.wlr).getHeight();
        View view5 = this.contentView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view5 = null;
        }
        if (height + UIUtils.dip2Px(view5.getContext(), 16.0f) <= i) {
            return;
        }
        View view6 = this.contentView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view2 = view6;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sr_);
        int measuredHeight = i - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        layoutParams.height = measuredHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
    }

    private final LinearLayout buildSectionView(boolean z) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        if (z) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(linearLayout.getContext(), 12.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(linearLayout.getContext(), 8.0f);
        linearLayout.setPadding(0, iDip2Px, 0, iDip2Px);
        linearLayout.setBackgroundResource(R.drawable.im_bg_public_group_create_rule_section);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.contentView = view;
        setupExpandState();
        setupWindow();
        setupRules();
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        C1383005Mr c1383005Mr = ViewTreeObserverOnGlobalLayoutListenerC1383305Mu.d;
        ALambdaS527S0200000_2 aLambdaS527S0200000_2 = new ALambdaS527S0200000_2(view2, this, 42);
        c1383005Mr.getClass();
        ViewTreeObserverOnGlobalLayoutListenerC1383305Mu viewTreeObserverOnGlobalLayoutListenerC1383305Mu = new ViewTreeObserverOnGlobalLayoutListenerC1383305Mu(view2, aLambdaS527S0200000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view2.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1383305Mu);
        view2.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC1383305Mu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17a2, viewGroup, false);
    }
}
