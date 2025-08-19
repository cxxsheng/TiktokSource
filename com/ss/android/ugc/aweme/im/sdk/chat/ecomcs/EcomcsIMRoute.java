package com.ss.android.ugc.aweme.im.sdk.chat.ecomcs;

import X.C14KE;
import X.C524400Kah;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class EcomcsIMRoute implements IRouteAction, ICustomIntentRoute {
    public static final C14KE Companion = new Object() { // from class: X.14KE
    };
    public static final Map<String, String> HOST_MAP = MapsKt__MapsKt.mapOf(TuplesKt.to("://eccsim/message_list", "://ecomcs_im_inner/message_list"), TuplesKt.to("://eccsim/chat", "://ecomcs_im_inner/chat"), TuplesKt.to("://eccsim/chat_daren", "//ecomcs_im_inner/chat_daren"), TuplesKt.to("://eccsim/chat_instantretail", "://ecomcs_im_inner/chat_instantretail"), TuplesKt.to("://eccsim/load_plugin", "://ecomcs_im_inner/load_plugin"), TuplesKt.to("://eccsim/debug_jiqimao", "://ecomcs_im_inner/debug_jiqimao"), TuplesKt.to("://ecomcs_im/message_list", "://ecomcs_im_inner/message_list"), TuplesKt.to("://ecomcs_im/chat", "://ecomcs_im_inner/chat"), TuplesKt.to("://ecomcs_im/chat_daren", "//ecomcs_im_inner/chat_daren"), TuplesKt.to("://ecomcs_im/chat_instantretail", "://ecomcs_im_inner/chat_instantretail"), TuplesKt.to("://ecomcs_im/load_plugin", "://ecomcs_im_inner/load_plugin"), TuplesKt.to("://ecomcs_im/debug_jiqimao", "://ecomcs_im_inner/debug_jiqimao"));

    public final void showToast(Context context, String str) {
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
    }

    @Override // com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomcsIMRoute getIntent,  url: ");
        sb.append(str);
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        open(context, str, bundle);
        return null;
    }

    private final String appendParam(String str, String str2, String str3) {
        boolean z = false;
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (str.charAt(i) == '?') {
                    if (i > 0) {
                        z = true;
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(str2);
                sb.append('=');
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('?');
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.android.ugc.aweme.im.sdk.chat.ecomcs.EcomcsIMRoute$open$openEcomcsPageRunnable$1] */
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, final String str, Bundle bundle) throws JSONException {
        if (context != null && str != null) {
            final String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C524400Kah c524400Kah = C524400Kah.LIZ;
            Hive.INSTANCE.getClass();
            final boolean zLIZJ = Hive.LIZJ("com.ss.android.ugc.aweme.ecomcs.im.plugin");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open url is ");
            sb.append(str);
            C524400Kah.LIZJ(StringBuilderCache.release(sb));
            c524400Kah.getClass();
            C524400Kah.LIZLLL(0, -100, null, string, "EcomcsIMRoute", str, "开始路由跳转", null);
            final ?? r1 = new Runnable(this) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.ecomcs.EcomcsIMRoute$open$openEcomcsPageRunnable$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ EcomcsIMRoute c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C524400Kah c524400Kah2 = C524400Kah.LIZ;
                    final String str2 = str;
                    final String str3 = string;
                    final EcomcsIMRoute ecomcsIMRoute = this.c;
                    final boolean z = zLIZJ;
                    final long j = jCurrentTimeMillis;
                    final Context context2 = context;
                    c524400Kah2.LIZ("EcomcsIMRoute", str2, str3, new ALambdaS974S0100000_37(this.c, 32), new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.ecomcs.EcomcsIMRoute$open$openEcomcsPageRunnable$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            num.intValue();
                            SmartRouter.buildRoute(context2, ecomcsIMRoute.replaceHostAndAppendMonitorParams(str3, z, j, str2)).open();
                            C524400Kah.LIZJ("open url by SmartRouter");
                            PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.ecomcs.im.plugin");
                            return Unit.INSTANCE;
                        }
                    });
                }
            };
            if (!AccountProxyService.get().userService().isLogin()) {
                c524400Kah.getClass();
                C524400Kah.LIZLLL(2, -100, null, string, "EcomcsIMRoute", str, "未登录，跳转登录页", null);
                Activity activity = ViewUtils.getActivity(context);
                ILoginService iLoginServiceLoginService = AccountProxyService.get().loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                loginParamBuilder.setActivity(activity);
                loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.14KD
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) {
                        if (i2 != 1) {
                            return;
                        }
                        r1.run();
                    }
                });
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            } else {
                c524400Kah.getClass();
                C524400Kah.LIZLLL(1, -100, null, string, "EcomcsIMRoute", str, "已登陆，直接打开页面", null);
                r1.run();
            }
            return Boolean.TRUE;
        }
        showToast(AppContextManager.INSTANCE.getApplicationContext(), "url为空，请重试");
        return Boolean.FALSE;
    }

    public final String replaceHostAndAppendMonitorParams(String str, boolean z, long j, String str2) {
        String str3;
        String strAppendParam = str2;
        Iterator<Map.Entry<String, String>> it = HOST_MAP.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) strAppendParam, (CharSequence) next.getKey(), false, 2, (Object) null)) {
                strAppendParam = StringsKt__StringsJVMKt.replace$default(strAppendParam, next.getKey(), next.getValue(), false, 4, (Object) null);
                break;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (!StringsKt__StringsKt.contains$default((CharSequence) strAppendParam, (CharSequence) "eccsparam_route_start_time_clock", false, 2, (Object) null)) {
            strAppendParam = appendParam(strAppendParam, "eccsparam_route_start_time_clock", String.valueOf(j));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) strAppendParam, (CharSequence) "eccsparam_plugin_installed", false, 2, (Object) null)) {
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            strAppendParam = appendParam(strAppendParam, "eccsparam_plugin_installed", str3);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) strAppendParam, (CharSequence) "eccsparam_plugin_install_time", false, 2, (Object) null)) {
            strAppendParam = appendParam(strAppendParam, "eccsparam_plugin_install_time", String.valueOf(jCurrentTimeMillis));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) strAppendParam, (CharSequence) "eccsparam_route_uuid", false, 2, (Object) null)) {
            return appendParam(strAppendParam, "eccsparam_route_uuid", str);
        }
        return strAppendParam;
    }
}
