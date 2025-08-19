package com.bytedance.minigame.merge.appbase.auth.ui;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UserInfoAuthView extends BasePermissionView {
    public TextView mAccountOriginView;
    public TextView mPermissionNameView;
    public RoundedImageView mUserIconView;
    public TextView mUserNameView;

    private final void initView() {
        String string;
        String string2;
        String string3;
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
                string = sandboxJsonObject.getString("nickName");
                string3 = sandboxJsonObject.getString("avatarUrl");
                string2 = sandboxJsonObject.getString("accountOrigin");
            } else {
                string = "";
                string2 = "";
                string3 = "";
            }
            if (!TextUtils.isEmpty(string3)) {
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(string3));
                bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.UserInfoAuthView$initView$loaderOptions$1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public void onFail(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                    public void onSuccess() {
                    }
                });
                RoundedImageView roundedImageView = this.mUserIconView;
                if (roundedImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                    roundedImageView = null;
                }
                bdpLoadImageOptions.into(roundedImageView);
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.activity, bdpLoadImageOptions);
            }
            RoundedImageView roundedImageView2 = this.mUserIconView;
            if (roundedImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView2 = null;
            }
            roundedImageView2.setBorderColor(-1);
            RoundedImageView roundedImageView3 = this.mUserIconView;
            if (roundedImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView3 = null;
            }
            roundedImageView3.setBorderWidth(UIUtils.dip2Px(this.activity, 1.0f));
            AuthViewStyle.CornerRadius cornerRadius = getMStyle().cornerRadius;
            Intrinsics.checkNotNullExpressionValue(cornerRadius, "mStyle.cornerRadius");
            float f = cornerRadius.avatarCornerRadiusRatio;
            RoundedImageView roundedImageView4 = this.mUserIconView;
            if (roundedImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView4 = null;
            }
            int i = (int) (roundedImageView4.getLayoutParams().height * f);
            if (cornerRadius.isRatioOval(f)) {
                RoundedImageView roundedImageView5 = this.mUserIconView;
                if (roundedImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                    roundedImageView5 = null;
                }
                roundedImageView5.setIsOval(true);
            } else {
                RoundedImageView roundedImageView6 = this.mUserIconView;
                if (roundedImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                    roundedImageView6 = null;
                }
                roundedImageView6.setCornerRadius(i);
            }
            TextView textView3 = this.mUserNameView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserNameView");
                textView3 = null;
            }
            textView3.setText(string);
            TextView textView4 = this.mAccountOriginView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAccountOriginView");
            } else {
                textView2 = textView4;
            }
            textView2.setText(string2);
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d254e, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi…uth_user_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById<com.by…game_auth_user_head_icon)");
        this.mUserIconView = (RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById<TextVi….minigame_auth_user_name)");
        this.mUserNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById<TextVi…auth_user_account_origin)");
        this.mAccountOriginView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
