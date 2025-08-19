package com.bytedance.android.livesdk.schema;

import O.O;
import X.C0HJN;
import X.C635070Ooo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.ThirdAppSchemaModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes25.dex */
public class ThirdAppSchemaHandler implements IBaseSchemaHandler<ThirdAppSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        if (!TextUtils.equals("webcast_open_third_app", host) && !TextUtils.equals("webcast_open_mall", host) && !TextUtils.equals("webcast_return_third_app", host)) {
            return false;
        }
        return true;
    }

    private boolean startApp(Context context, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.thi", "stapp", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ThirdAppSchemaHandler", e);
            return false;
        }
    }

    private void startMarketAppWithZlink(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ZlinkApi.INSTANCE.tryOpenMarket(context, str, new OpenMarketCallback() { // from class: X.0HJR
            @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
            public final void openMarketFail(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open market error: ");
                sb.append(str2);
                ALogger.e("ThirdAppSchemaHandler", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
            public final void startActivity(Context context2, Intent intent) {
                try {
                    AppJumpEntry.startActivityUnsafe(context2, intent, TokenCert.with("bpea-live_third_app_schema_handler_open_market"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.ThirdAppSchemaHandler$1", "stac", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ThirdAppSchemaHandler", O.C("start activity error: ", e.getMessage()));
                }
            }
        });
    }

    private boolean handleOpenMarketApp(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("pkg_name_android");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        if (C635070Ooo.LIZ.getValue().booleanValue()) {
            startMarketAppWithZlink(context, queryParameter);
            return false;
        }
        startMarketApp(context, queryParameter);
        return false;
    }

    private boolean handleOpenThirdApp(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("pkg_name_android");
        boolean zEquals = ProfileManager.VERSION.equals(uri.getQueryParameter("open_mall"));
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        if (zEquals && !C0HJN.LIZIZ(context, queryParameter)) {
            if (C635070Ooo.LIZ.getValue().booleanValue()) {
                startMarketAppWithZlink(context, queryParameter);
                return true;
            }
            startMarketApp(context, queryParameter);
            return true;
        }
        return startApp(context, queryParameter);
    }

    public static void startMarketApp(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("market://details?id=");
        sb.append(str);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb)));
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, ThirdAppSchemaModel thirdAppSchemaModel) {
        if (context != null && thirdAppSchemaModel != null && thirdAppSchemaModel.getUri() != null) {
            Uri uri = thirdAppSchemaModel.getUri();
            String host = uri.getHost();
            if (TextUtils.equals("webcast_open_third_app", host)) {
                return handleOpenThirdApp(context, uri);
            }
            if (TextUtils.equals("webcast_open_mall", host)) {
                return handleOpenMarketApp(context, uri);
            }
            if (TextUtils.equals("webcast_return_third_app", host)) {
                return returnThirdApp(context, thirdAppSchemaModel);
            }
        }
        return false;
    }

    private boolean returnThirdApp(Context context, ThirdAppSchemaModel thirdAppSchemaModel) {
        if (context != null && thirdAppSchemaModel != null && !TextUtils.isEmpty(thirdAppSchemaModel.getActName()) && !TextUtils.isEmpty(thirdAppSchemaModel.getPkgName())) {
            try {
                if (thirdAppSchemaModel.getActName() == null || thirdAppSchemaModel.getPkgName() == null) {
                    return false;
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(thirdAppSchemaModel.getPkgName(), thirdAppSchemaModel.getActName()));
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setAction("android.intent.action.MAIN");
                intent.addFlags(268435456);
                intent.addFlags(2097152);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(thirdAppSchemaModel.getPkgName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(thirdAppSchemaModel.getActName());
                ALogger.e("ReturnThirdApp", StringBuilderCache.release(sb));
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.thi", "ret1thiapp", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ReturnThirdApp-error", e.toString());
            }
        }
        return false;
    }
}
