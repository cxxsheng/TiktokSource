package com.tt.miniapp.permission.ui;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomRadiusConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AuthViewHelper {
    public static final AuthViewHelper INSTANCE = new AuthViewHelper();

    private final AuthViewStyle.Layout createLayout(BdpAppContext bdpAppContext) {
        AuthViewStyle.Layout layoutBuild = new AuthViewStyle.Layout.Builder().build(bdpAppContext);
        Intrinsics.checkNotNullExpressionValue(layoutBuild, "Builder().build(appContext)");
        return layoutBuild;
    }

    @JvmStatic
    public static final AuthViewStyle createAuthViewStyle(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AuthViewHelper authViewHelper = INSTANCE;
        return new AuthViewStyle(authViewHelper.createDialogColor(context), authViewHelper.createDialogRadius(context.getApplicationContext()), authViewHelper.createLayout(context));
    }

    @JvmStatic
    public static final AuthViewProperty.Builder createCommonProperty(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        IAppInfo appInfo = appContext.getAppInfo();
        AuthViewProperty.Builder builder = new AuthViewProperty.Builder();
        builder.setAppIconURL(appInfo.getIcon());
        builder.setAuthTitleText(appInfo.getAppName());
        builder.setStyle(createAuthViewStyle(appContext));
        return builder;
    }

    public final AuthViewStyle.CornerRadius createDialogRadius(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpCustomRadiusConfig bdpCustomRadiusConfig = BdpCustomUiConfig.getCustomUiConfig().getBdpCustomRadiusConfig();
        AuthViewStyle.CornerRadius.Builder builder = new AuthViewStyle.CornerRadius.Builder();
        builder.setAppLogoCornerRadius(bdpCustomRadiusConfig.getMicroAppLogoCornerRadius());
        builder.setAvatarCornerRadiusRatio(bdpCustomRadiusConfig.getAvatarAppLogoCornerRadiusRatio());
        builder.setButtonCornerRadius(UIUtils.dip2Px(context, bdpCustomRadiusConfig.getBtnCornerRadius()));
        AuthViewStyle.CornerRadius cornerRadiusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(cornerRadiusBuild, "Builder()\n            .s…   )\n            .build()");
        return cornerRadiusBuild;
    }

    public final AuthViewStyle.Color createDialogColor(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpCustomColorConfig bdpCustomColorConfig = BdpCustomUiConfig.getCustomUiConfig().getBdpCustomColorConfig();
        AuthViewStyle.Color.Builder builder = new AuthViewStyle.Color.Builder();
        builder.setPositiveTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getPositiveItemNegativeTextColor()));
        builder.setPositiveBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getPositiveColor()));
        builder.setNegativeTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getNegativeTextColor()));
        builder.setNegativeBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getNegativeColor()));
        builder.setPositiveColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getPositiveColor()));
        builder.setRequiredCheckBoxColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getRequiredPositiveColor()));
        builder.setNegativeCheckBoxColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getNegativeCheckboxColor()));
        builder.setTransparentColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        builder.setBlackColorArray(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CD000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9A000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#68000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#34000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0c000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A000000")});
        AuthViewStyle.Color colorBuild = builder.build(appContext);
        Intrinsics.checkNotNullExpressionValue(colorBuild, "Builder()\n            .s…      ).build(appContext)");
        return colorBuild;
    }

    public final AuthViewStyle createAuthViewStyle(BdpAppContext context, AuthViewStyle.Layout layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
        return new AuthViewStyle(createDialogColor(context), createDialogRadius(context.getApplicationContext()), layout);
    }
}
