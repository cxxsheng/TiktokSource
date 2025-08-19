package com.ss.android.ugc.aweme.tools.external.router.interceptor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.DefaultToolsExternalFlavorServiceImpl;
import com.ss.android.ugc.aweme.tools.external.router.interceptor.ComposerInterceptor;
import java.net.URLDecoder;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ComposerInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "ComposerInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!Intrinsics.areEqual(host, "composer")) {
            DefaultToolsExternalFlavorServiceImpl.LJ().LIZIZ();
            return false;
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerSchemaInterceptor  [onInterceptRoute] routeIntent?.uri = ");
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
        if (context != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.execute(new ALambdaS251S0300000_28(this, routeIntent, context, 27)).onSuccess(AFLambdaS386S0000000_28.get$arr$(201));
            return true;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null) {
            return false;
        }
        LIZ(routeIntent, context, orNull);
        return true;
    }

    public final boolean LIZ(final RouteIntent routeIntent, final Context context, IExternalService iExternalService) {
        Uri uri;
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        if (uri != null && context != null) {
            String queryParameter = routeIntent.getUri().getQueryParameter("target_sec_uid");
            if (!TextUtils.isEmpty(queryParameter) && AccountProxyService.get().userService().isLogin() && !TextUtils.equals(queryParameter, AccountProxyService.get().userService().getCurSecUserId())) {
                String string = context.getString(MainServiceImpl.createIMainServicebyMonsterPlugin(false).R_string_target_user_error_tip());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!TextUtils.isEmpty(string)) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), string, 1).show();
                }
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(context, routeIntent, 368));
            return true;
        }
        final Class<? extends Activity> videoRecordPermissionActivityClass = iExternalService.classnameService().getVideoRecordPermissionActivityClass();
        iExternalService.asyncService("RecordPermissionInterceptor", new IExternalService.ServiceLoadCallback() { // from class: X.0l1m
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                String url;
                Uri uri2;
                Set<String> queryParameterNames;
                Intrinsics.checkNotNullParameter(service, "service");
                Context applicationContext = context;
                if (applicationContext instanceof Activity) {
                    Intent intent = new Intent(context, videoRecordPermissionActivityClass);
                    intent.putExtra("shoot_way", "openSchemaJsBridge");
                    ComposerInterceptor composerInterceptor = this;
                    RouteIntent routeIntent2 = routeIntent;
                    if (routeIntent2 != null) {
                        url = routeIntent2.getUrl();
                    } else {
                        url = null;
                    }
                    composerInterceptor.getClass();
                    if (url != null && (queryParameterNames = (uri2 = Uri.parse(url)).getQueryParameterNames()) != null && !queryParameterNames.isEmpty()) {
                        for (String str : queryParameterNames) {
                            if (str != null) {
                                switch (str.hashCode()) {
                                    case -2113579313:
                                        if (str.equals("shoot_way")) {
                                            intent.putExtra("shoot_way", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -1448674386:
                                        if (str.equals("activity_video_type")) {
                                            intent.putExtra("activity_video_type", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -1195408547:
                                        if (str.equals("sticker_id")) {
                                            intent.putExtra("sticker_id", uri2.getQueryParameter(str));
                                            intent.putExtra("use_preset_sticker_at_first", true);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -818786127:
                                        if (str.equals("enter_from")) {
                                            intent.putExtra("enter_from", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1046359873:
                                        if (str.equals("commerce_data_in_tools_line")) {
                                            C702680RaZ.LJII(intent, AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getCommerceService().getCommerceModelFromSchema(URLDecoder.decode(uri2.getQueryParameter(str))));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                    return;
                }
                if (applicationContext == null) {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                Intent intent2 = new Intent(context, videoRecordPermissionActivityClass);
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent2);
            }
        });
        return false;
    }
}
