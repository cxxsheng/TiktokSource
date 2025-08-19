package com.tt.miniapp.permission.ui;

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
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UserInfoAuthView extends BaseNativeAuthView {
    public TextView mPermissionDescView;
    public TextView mPermissionNameView;
    public RoundedImageView mUserIconView;
    public TextView mUserNameView;

    private final void initView() {
        String string;
        String string2;
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UIUtils.getString(this.activity, R.string.__res_0x7f110c35));
            sb.append(permissionInfoEntity.permissionName);
            String strRelease = StringBuilderCache.release(sb);
            TextView textView = this.mPermissionNameView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
                textView = null;
            }
            textView.setText(strRelease);
            if (!TextUtils.isEmpty(permissionInfoEntity.permissionSuffix)) {
                TextView textView3 = this.mPermissionDescView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPermissionDescView");
                    textView3 = null;
                }
                textView3.setText(permissionInfoEntity.permissionSuffix);
            }
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                string = sandboxJsonObject.getString("nickName");
                string2 = sandboxJsonObject.getString("avatarUrl");
            } else {
                string = "";
                string2 = "";
            }
            if (!TextUtils.isEmpty(string2)) {
                BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(string2));
                bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.permission.ui.UserInfoAuthView$initView$loaderOptions$1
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
            roundedImageView2.setIsInnerStrokes(true);
            RoundedImageView roundedImageView3 = this.mUserIconView;
            if (roundedImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView3 = null;
            }
            roundedImageView3.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f060442));
            RoundedImageView roundedImageView4 = this.mUserIconView;
            if (roundedImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView4 = null;
            }
            roundedImageView4.setBorderWidth(UIUtils.dip2Px(this.activity, 0.5f));
            AuthViewStyle.CornerRadius cornerRadius = getMStyle().cornerRadius;
            Intrinsics.checkNotNullExpressionValue(cornerRadius, "mStyle.cornerRadius");
            float f = cornerRadius.avatarCornerRadiusRatio;
            RoundedImageView roundedImageView5 = this.mUserIconView;
            if (roundedImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView5 = null;
            }
            int i = (int) (roundedImageView5.getLayoutParams().height * f);
            if (cornerRadius.isRatioOval(f)) {
                RoundedImageView roundedImageView6 = this.mUserIconView;
                if (roundedImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                    roundedImageView6 = null;
                }
                roundedImageView6.setIsOval(true);
            } else {
                RoundedImageView roundedImageView7 = this.mUserIconView;
                if (roundedImageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                    roundedImageView7 = null;
                }
                roundedImageView7.setCornerRadius(i);
            }
            TextView textView4 = this.mUserNameView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserNameView");
            } else {
                textView2 = textView4;
            }
            textView2.setText(string);
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d0571, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bst);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.b…uth_user_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bss);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.b…uth_user_permission_desc)");
        this.mPermissionDescView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById(R.id.bdp_auth_user_head_icon)");
        this.mUserIconView = (RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById(R.id.bdp_auth_user_name)");
        this.mUserNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
