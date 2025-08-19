package com.bytedance.minigame.merge.appbase.auth.ui;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GeneralInfoAuthView extends BasePermissionView {
    public TextView mContentHintView;
    public TextView mContentView;

    private final void applyProperty() {
        float f;
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        if (!DevicesUtil.isScreenPortrait(this.activity)) {
            f = 4.0f;
        } else {
            f = 8.0f;
        }
        TextView textView = this.mContentHintView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentHintView");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(this.activity, f);
        TextView textView3 = this.mContentView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            textView3 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = (int) UIUtils.dip2Px(this.activity, f);
        TextView textView4 = this.mContentView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            textView4 = null;
        }
        textView4.setText(permissionInfoEntity.permissionName);
        if (!TextUtils.isEmpty(permissionInfoEntity.permissionSuffix)) {
            TextView textView5 = this.mContentHintView;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentHintView");
            } else {
                textView2 = textView5;
            }
            textView2.setText(permissionInfoEntity.permissionSuffix);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View subView = layoutInflater.inflate(R.layout.__res_0x7f0d2550, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(subView, R.id.rbn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "subView.findViewById(R.i…game_auth_normal_content)");
        this.mContentView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(subView, R.id.rbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "subView.findViewById(R.i…igame_auth_extra_content)");
        this.mContentHintView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        applyProperty();
        Intrinsics.checkNotNullExpressionValue(subView, "subView");
        return subView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralInfoAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
