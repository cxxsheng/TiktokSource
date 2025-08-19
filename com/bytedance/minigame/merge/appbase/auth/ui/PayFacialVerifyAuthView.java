package com.bytedance.minigame.merge.appbase.auth.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PayFacialVerifyAuthView extends BasePermissionView {
    public TextView mTvPermissionName;
    public TextView mTvPermissionSubTitle;
    public TextView mTvProtocol;

    private final void initView() throws Resources.NotFoundException {
        String string;
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            TextView textView = this.mTvPermissionName;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionName");
                textView = null;
            }
            textView.setText(this.activity.getResources().getString(R.string.__res_0x7f115c3d));
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                string = sandboxJsonObject.getString("name");
                if (string.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(' ');
                    sb.append(string);
                    sb.append(' ');
                    string = StringBuilderCache.release(sb);
                }
            } else {
                string = "";
            }
            String string2 = this.activity.getResources().getString(R.string.__res_0x7f115c3a);
            Intrinsics.checkNotNullExpressionValue(string2, "activity.resources.getSt…th_facial_verify_desc_v2)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SpannableString spannableStringValueOf = SpannableString.valueOf(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), (str.length() - 4) - string.length(), str.length() - 4, 17);
            TextView textView3 = this.mTvPermissionSubTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionSubTitle");
                textView3 = null;
            }
            textView3.setText(spannableStringValueOf);
            String string3 = UIUtils.getString(this.activity, R.string.__res_0x7f115c3c);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(activity, R.st…_verify_protocol_text_v2)");
            SpannableString spannableStringValueOf2 = SpannableString.valueOf(string3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf2, new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.PayFacialVerifyAuthView.initView.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    BaseView.AuthViewEventListener mEventListener = PayFacialVerifyAuthView.this.getMEventListener();
                    if (mEventListener != null) {
                        mEventListener.onAuthEvent(AuthEvent.EVENT_FACIAL_VERIFY_PROTOCOL_CLICK, null);
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                    ds.setUnderlineText(false);
                }
            }, 6, 14, 17);
            TextView textView4 = this.mTvProtocol;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
                textView4 = null;
            }
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
            TextView textView5 = this.mTvProtocol;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
                textView5 = null;
            }
            textView5.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613cf));
            TextView textView6 = this.mTvProtocol;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
            } else {
                textView2 = textView6;
            }
            textView2.setText(spannableStringValueOf2);
            getMTitle().setTextColor(ResUtils.getColor(R.color.__res_0x7f0612e3));
            getMTitle().setTypeface(Typeface.defaultFromStyle(1));
            getMSubTitle().setTextColor(ResUtils.getColor(R.color.__res_0x7f0612e3));
            LinearLayout mTitleContainer = getMTitleContainer();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart((int) UIUtils.dip2Px(this.activity, 16.0f));
            layoutParams.setMarginEnd((int) UIUtils.dip2Px(this.activity, 16.0f));
            layoutParams.topMargin = (int) UIUtils.dip2Px(this.activity, 20.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mTitleContainer, layoutParams);
            getMContentContainer().setPadding(0, (int) UIUtils.dip2Px(this.activity, 12.0f), 0, 0);
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d254b, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi…_auth_tv_permission_name)");
        this.mTvPermissionName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById<TextVi…h_tv_permission_subtitle)");
        this.mTvPermissionSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById<TextVi…v_facial_verify_protocol)");
        this.mTvProtocol = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayFacialVerifyAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
