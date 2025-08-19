package com.tt.miniapp.permission.ui;

import android.app.Activity;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.AuthDialogUtil;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import com.tt.miniapphost.util.AppbrandUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class UserTotalInfoAuthView extends BaseNativeAuthView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "UserTotalInfoAuthView";
    public TextView mPermissionDescView;
    public TextView mPermissionNameView;
    public CheckItemView mPhoneNumberTitleView;
    public TextView mPhoneNumberView;
    public RoundedImageView mUserIconView;
    public TextView mUserNameView;
    public CheckItemView mUserPublicInfoView;
    public final PermissionInfoEntity permissionInfoEntity;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public void onAllowButtonClick() {
        ((JointAuthorizeService) this.appContext.getService(JointAuthorizeService.class)).authorizeJointAuth(true);
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            List<AppAuthResultListener.PermissionEntity> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(this.permissionInfoEntity.permissionKey, true));
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            CheckItemView checkItemView = this.mPhoneNumberTitleView;
            if (checkItemView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberTitleView");
                checkItemView = null;
            }
            sandboxJsonObject.put("withPhoneNumber", Boolean.valueOf(checkItemView.isChecked()));
            mResultListener.onGranted(listListOf, sandboxJsonObject);
        }
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public SpannableString createAgreementSpan() {
        JSONArray jSONArray;
        String strOptString;
        Object obj;
        try {
            SandboxJsonObject sandboxJsonObject = this.property.permissionInfo.get(0).extraData;
            if (sandboxJsonObject != null) {
                obj = sandboxJsonObject.get("agreement");
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
            jSONArray = (JSONArray) obj;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.use81", "cagrspa", "java/lang/ClassCastException", ProfileManager.VERSION);
            BdpLogger.e(TAG, e);
            jSONArray = new JSONArray();
        }
        if (jSONArray.length() == 0) {
            return super.createAgreementSpan();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableStringValueOf = SpannableString.valueOf(UIUtils.getString(this.activity.getApplicationContext(), R.string.__res_0x7f110c7a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, getAgreementGuidanceClickableSpan(), 0, spannableStringValueOf.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf).append(' ');
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                spannableStringBuilder.append((char) 65292);
            }
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            AuthDialogUtil authDialogUtil = AuthDialogUtil.INSTANCE;
            Activity activity = this.activity;
            String str = this.property.authTitleText;
            Intrinsics.checkNotNullExpressionValue(str, "property.authTitleText");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            } else {
                strOptString = null;
            }
            authDialogUtil.appendAgreementSpan(spannableStringBuilder, activity, str, strOptString, new ALambdaS560S0200000_35(this, jSONObjectOptJSONObject, 80));
        }
        return new SpannableString(spannableStringBuilder);
    }

    private final void initView() {
        String string;
        String string2;
        String string3;
        String string4;
        String str = this.permissionInfoEntity.permissionName;
        TextView textView = this.mPermissionNameView;
        CheckItemView checkItemView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
            textView = null;
        }
        textView.setText(str);
        SandboxJsonObject sandboxJsonObject = this.permissionInfoEntity.extraData;
        if (sandboxJsonObject == null || (string = sandboxJsonObject.getString("permission_desc")) == null || !(!StringsKt__StringsKt.isBlank(string))) {
            string = this.permissionInfoEntity.permissionSuffix;
        }
        TextView textView2 = this.mPermissionDescView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPermissionDescView");
            textView2 = null;
        }
        textView2.setText(string);
        SandboxJsonObject sandboxJsonObject2 = this.permissionInfoEntity.extraData;
        if (sandboxJsonObject2 != null) {
            string2 = sandboxJsonObject2.getString("nickName");
            string3 = sandboxJsonObject2.getString("avatarUrl");
        } else {
            string2 = "";
            string3 = "";
        }
        if (!TextUtils.isEmpty(string3)) {
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(string3));
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.permission.ui.UserTotalInfoAuthView$initView$loaderOptions$1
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
        AuthViewStyle.CornerRadius cornerRadius = getMStyle().cornerRadius;
        Intrinsics.checkNotNullExpressionValue(cornerRadius, "mStyle.cornerRadius");
        float f = cornerRadius.avatarCornerRadiusRatio;
        RoundedImageView roundedImageView2 = this.mUserIconView;
        if (roundedImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
            roundedImageView2 = null;
        }
        int i = (int) (roundedImageView2.getLayoutParams().height * f);
        if (cornerRadius.isRatioOval(f)) {
            RoundedImageView roundedImageView3 = this.mUserIconView;
            if (roundedImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView3 = null;
            }
            roundedImageView3.setIsOval(true);
        } else {
            RoundedImageView roundedImageView4 = this.mUserIconView;
            if (roundedImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserIconView");
                roundedImageView4 = null;
            }
            roundedImageView4.setCornerRadius(i);
        }
        TextView textView3 = this.mUserNameView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserNameView");
            textView3 = null;
        }
        textView3.setText(string2);
        CheckItemView checkItemView2 = this.mPhoneNumberTitleView;
        if (checkItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberTitleView");
            checkItemView2 = null;
        }
        checkItemView2.setItemName(this.activity.getString(R.string.__res_0x7f110c61, AppbrandUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())));
        CheckItemView checkItemView3 = this.mPhoneNumberTitleView;
        if (checkItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberTitleView");
            checkItemView3 = null;
        }
        checkItemView3.setChecked(true);
        TextView textView4 = this.mPhoneNumberView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberView");
            textView4 = null;
        }
        SandboxJsonObject sandboxJsonObject3 = this.permissionInfoEntity.extraData;
        if (sandboxJsonObject3 != null) {
            string4 = sandboxJsonObject3.getString("phoneNumber");
        } else {
            string4 = null;
        }
        textView4.setText(string4);
        CheckItemView checkItemView4 = this.mUserPublicInfoView;
        if (checkItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserPublicInfoView");
            checkItemView4 = null;
        }
        checkItemView4.setItemName(this.activity.getString(R.string.__res_0x7f110c6e, AppbrandUtil.getApplicationName(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())));
        CheckItemView checkItemView5 = this.mPhoneNumberTitleView;
        if (checkItemView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhoneNumberTitleView");
        } else {
            checkItemView = checkItemView5;
        }
        checkItemView.setChecked(true);
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d0572, (ViewGroup) null);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "view.findViewById(R.id.bdp_auth_phone_num_content)");
        this.mPhoneNumberView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "view.findViewById(R.id.bdp_auth_user_public_info)");
        this.mUserPublicInfoView = (CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bse);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "view.findViewById(R.id.bdp_auth_phone_num_title)");
        this.mPhoneNumberTitleView = (CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTotalInfoAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.permissionInfoEntity = property.permissionInfo.get(0);
    }
}
