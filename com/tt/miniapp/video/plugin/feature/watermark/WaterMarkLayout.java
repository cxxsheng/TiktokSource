package com.tt.miniapp.video.plugin.feature.watermark;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class WaterMarkLayout {
    public static final Companion Companion = new Companion();
    public final Context context;
    public final ViewGroup parent;
    public RelativeLayout rootView;
    public TextView signatureWaterMark;
    public UserWaterMarkView userWaterMark;

    public static final class Companion {
    }

    public final Context getContext() {
        return this.context;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final View getRootView() {
        return m1071getRootView();
    }

    /* renamed from: getRootView, reason: collision with other method in class */
    public final RelativeLayout m1071getRootView() {
        RelativeLayout relativeLayout = this.rootView;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final TextView getSignatureWaterMark() {
        TextView textView = this.signatureWaterMark;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("signatureWaterMark");
        return null;
    }

    public final UserWaterMarkView getUserWaterMark() {
        UserWaterMarkView userWaterMarkView = this.userWaterMark;
        if (userWaterMarkView != null) {
            return userWaterMarkView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userWaterMark");
        return null;
    }

    public final void setRootView(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.rootView = relativeLayout;
    }

    public final void setSignatureWaterMark(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.signatureWaterMark = textView;
    }

    public final void setUserWaterMark(UserWaterMarkView userWaterMarkView) {
        Intrinsics.checkNotNullParameter(userWaterMarkView, "<set-?>");
        this.userWaterMark = userWaterMarkView;
    }

    public final void enableSignature(boolean z) {
        int i;
        TextView signatureWaterMark = getSignatureWaterMark();
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        UIUtils.setViewVisibility(signatureWaterMark, i);
    }

    public final void enableUserWaterMark(boolean z) {
        int i;
        UserWaterMarkView userWaterMark = getUserWaterMark();
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        UIUtils.setViewVisibility(userWaterMark, i);
    }

    public final void setSignatureColor(String str) {
        getSignatureWaterMark().setTextColor(UIUtils.parseRGBAColor(str, "#FFFFFFFF"));
        getSignatureWaterMark().invalidate();
    }

    public final void setSignatureText(String str) {
        TextView signatureWaterMark = getSignatureWaterMark();
        if (str == null) {
            str = "";
        }
        signatureWaterMark.setText(str);
        getSignatureWaterMark().invalidate();
    }

    public final void setUserWaterMarkColor(String str) {
        getUserWaterMark().setTextColor(UIUtils.parseRGBAColor(str, "#33FFFFFF"));
        getUserWaterMark().invalidate();
    }

    public final void setUserWaterMarkText(String str) {
        UserWaterMarkView userWaterMark = getUserWaterMark();
        if (str == null) {
            str = "";
        }
        userWaterMark.setText(str);
        getUserWaterMark().invalidate();
    }

    public final void setSignaturePosition(Integer num) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iDip2Px = (int) UIUtils.dip2Px(this.context, 12.0f);
        if (num != null && num.intValue() == 1) {
            layoutParams.addRule(12, -1);
            layoutParams.addRule(11, -1);
            layoutParams.setMargins(0, 0, iDip2Px, iDip2Px);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSignatureWaterMark(), layoutParams);
        } else if (num != null && num.intValue() == 2) {
            layoutParams.addRule(12, -1);
            layoutParams.addRule(9, -1);
            layoutParams.setMargins(iDip2Px, 0, 0, iDip2Px);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSignatureWaterMark(), layoutParams);
        } else if (num != null && num.intValue() == 3) {
            layoutParams.addRule(10, -1);
            layoutParams.addRule(9, -1);
            layoutParams.setMargins(iDip2Px, iDip2Px, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSignatureWaterMark(), layoutParams);
        } else {
            layoutParams.addRule(10, -1);
            layoutParams.addRule(11, -1);
            layoutParams.setMargins(0, iDip2Px, iDip2Px, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSignatureWaterMark(), layoutParams);
        }
        getSignatureWaterMark().invalidate();
    }

    public WaterMarkLayout(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.context = context;
        this.parent = parent;
        initView(context, parent);
    }

    public final void initView(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewTakeVideoLayout = PreloadVideoMgr.INSTANCE.takeVideoLayout(R.layout.__res_0x7f0d250f);
        if (viewTakeVideoLayout == null) {
            viewTakeVideoLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d250f, parent, false);
        }
        Intrinsics.checkNotNull(viewTakeVideoLayout, "null cannot be cast to non-null type android.widget.RelativeLayout");
        setRootView((RelativeLayout) viewTakeVideoLayout);
        parent.addView(m1071getRootView());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(m1071getRootView(), R.id._33f_res_0x7f0ac300);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.user_watermark)");
        setUserWaterMark((UserWaterMarkView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(m1071getRootView(), R.id.ybw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.id.signature_watermark)");
        setSignatureWaterMark((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        UIUtils.setViewVisibility(getUserWaterMark(), 4);
        UIUtils.setViewVisibility(getSignatureWaterMark(), 4);
    }
}
