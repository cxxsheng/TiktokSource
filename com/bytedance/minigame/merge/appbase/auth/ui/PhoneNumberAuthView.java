package com.bytedance.minigame.merge.appbase.auth.ui;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PhoneNumberAuthView extends BasePermissionView {
    public TextView mPermissionNameDoc;
    public TextView mPermissionNameView;
    public RoundedImageView mPhoneIcon;
    public TextView mPhoneNumberView;

    private final void initView() {
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            TextView textView = this.mPermissionNameView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
                textView = null;
            }
            textView.setText(permissionInfoEntity.permissionName);
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                TextView textView3 = this.mPhoneNumberView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberView");
                    textView3 = null;
                }
                String string = sandboxJsonObject.getString("phoneNumber");
                String str = "";
                if (string == null) {
                    string = "";
                }
                textView3.setText(string);
                TextView textView4 = this.mPermissionNameDoc;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameDoc");
                } else {
                    textView2 = textView4;
                }
                String string2 = sandboxJsonObject.getString("phoneNumberDoc");
                if (string2 != null) {
                    str = string2;
                }
                textView2.setText(str);
                return;
            }
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d254c, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi….minigame_auth_phone_num)");
        this.mPhoneNumberView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById<TextVi…th_phone_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById<TextVi…uth_phone_permission_doc)");
        this.mPermissionNameDoc = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById<com.by…minigame_auth_phone_icon)");
        this.mPhoneIcon = (RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
