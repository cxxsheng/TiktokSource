package com.tt.miniapp.permission.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.AuthDialogUtil;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FacialVerifyAuthView extends BaseNativeAuthView {
    public TextView mPermissionDescView;
    public TextView mPermissionNameView;

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public SpannableString createAgreementSpan() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableStringValueOf = SpannableString.valueOf(UIUtils.getString(this.activity.getApplicationContext(), R.string.__res_0x7f110c7a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, getAgreementGuidanceClickableSpan(), 0, spannableStringValueOf.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf).append(' ');
        AuthDialogUtil authDialogUtil = AuthDialogUtil.INSTANCE;
        Activity activity = this.activity;
        String str = this.property.authTitleText;
        Intrinsics.checkNotNullExpressionValue(str, "property.authTitleText");
        authDialogUtil.appendAgreementSpan(spannableStringBuilder, activity, str, null, new ALambdaS866S0100000_35(this, 426));
        spannableStringBuilder.append((CharSequence) " 及 ");
        String string = UIUtils.getString(this.activity, R.string.__res_0x7f110c4a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(activity, R.st…ial_verify_protocol_text)");
        SpannableString spannableStringValueOf2 = SpannableString.valueOf(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf2, new ClickableSpan() { // from class: com.tt.miniapp.permission.ui.FacialVerifyAuthView.createAgreementSpan.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                BaseNativeAuthView.onAgreementClick$default(FacialVerifyAuthView.this, AuthEvent.EVENT_FACIAL_VERIFY_PROTOCOL_CLICK, null, 2, null);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(FacialVerifyAuthView.this.activity.getResources(), R.color.__res_0x7f060439));
                ds.setUnderlineText(false);
            }
        }, 0, string.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf2);
        return new SpannableString(spannableStringBuilder);
    }

    private final void initView() throws Resources.NotFoundException {
        String string;
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            String string2 = permissionInfoEntity.permissionName;
            if (TextUtils.isEmpty(string2)) {
                string2 = this.activity.getResources().getString(R.string.__res_0x7f110c48);
                Intrinsics.checkNotNullExpressionValue(string2, "activity.resources.getSt…g.bdp_auth_facial_verify)");
            }
            TextView textView = this.mPermissionNameView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionNameView");
                textView = null;
            }
            textView.setText(string2);
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                string = sandboxJsonObject.getString("name");
            } else {
                string = "";
            }
            String string3 = permissionInfoEntity.permissionSuffix;
            if (TextUtils.isEmpty(string3)) {
                string3 = this.activity.getResources().getString(R.string.__res_0x7f110c49);
                Intrinsics.checkNotNullExpressionValue(string3, "activity.resources.getSt…_auth_facial_verify_desc)");
            }
            TextView textView3 = this.mPermissionDescView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPermissionDescView");
            } else {
                textView2 = textView3;
            }
            String str = String.format(string3, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d056c, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.b…_auth_tv_permission_name)");
        this.mPermissionNameView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bso);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.b…_auth_tv_permission_desc)");
        this.mPermissionDescView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
