package com.ss.android.ugc.aweme.marketing.impl.xiaomiwidget.action;

import X.AbstractC1113270ey2;
import X.AbstractC464630I3u;
import X.C398180Fcb;
import X.InterfaceC1116160f2h;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.google.gson.Gson;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.xiaomiwidget.action.MallXiaoMiWidgetAction;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS75S0201000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MallXiaoMiWidgetAction extends AbstractC1113270ey2 {
    public static final MallXiaoMiWidgetAction f = new MallXiaoMiWidgetAction();
    public static final Function0<String> g = AFLambdaS297S0000000_1.get$arr$(692);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.MALL_MIUI_WIDGET;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return new C398180Fcb() { // from class: X.0exo
            {
                MallXiaoMiWidgetAction mallXiaoMiWidgetAction = MallXiaoMiWidgetAction.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) {
                List listEmptyList;
                Intrinsics.checkNotNullParameter(context, "context");
                String str = "";
                String string = bundle.getString("click_target", "");
                if (string != null) {
                    Lazy lazy = WidgetProcessSPHelper.LIZ;
                    WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SLOTS_CLICK_TIME;
                    String strLIZIZ = WidgetProcessSPHelper.LIZIZ(state);
                    if (strLIZIZ != null) {
                        str = strLIZIZ;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        if (mutableList.size() != 4) {
                            WidgetProcessSPHelper.LJFF(state, "0,0,0,0");
                            return;
                        }
                        String strLIZIZ2 = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_CLICK_TARGET);
                        if (strLIZIZ2 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        int iIndexOf = listEmptyList.indexOf(string);
                        if (iIndexOf != -1 && iIndexOf < mutableList.size()) {
                            mutableList.set(iIndexOf, String.valueOf(System.currentTimeMillis()));
                            WidgetProcessSPHelper.LJFF(state, CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            return;
                        } else {
                            WidgetProcessSPHelper.LJFF(state, "0,0,0,0");
                            return;
                        }
                    }
                    WidgetProcessSPHelper.LJFF(state, "0,0,0,0");
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_SHOW_FROM.getValue());
                String key = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(key, "key");
                WidgetProcessSPHelper.LIZJ().LIZ().LIZLLL(key);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                WidgetProcessSPHelper.LJ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_ENTER_INSTALL_TIME, System.currentTimeMillis());
            }
        };
    }

    public static void LJJIL(RemoteViews remoteViews) {
        if (AppContextManager.INSTANCE.getAppId() == 2329) {
            remoteViews.setImageViewResource(R.id.dl, R.drawable.__res_0x7f0844d4);
        } else {
            remoteViews.setImageViewResource(R.id.dl, R.drawable.__res_0x7f0800e1);
        }
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJJIIJZLJL(AppWidgetKey.MALL_MIUI_WIDGET, null, new InterfaceC1116160f2h() { // from class: X.0exp
            @Override // X.InterfaceC1116160f2h
            public final void LIZJ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onCancel() {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onClickClose() {
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                String key2 = WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SHOW_FROM.getValue();
                Intrinsics.checkNotNullParameter(key2, "key");
                WidgetProcessSPHelper.LIZJ().LIZ().LIZLLL(key2);
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZ(Bundle bundle2) {
                String strOptString;
                String string;
                JSONObject jSONObjectLIZJ;
                if (bundle2 == null || (string = bundle2.getString("extra_params")) == null || (jSONObjectLIZJ = Extensions.LIZJ(string)) == null || (strOptString = jSONObjectLIZJ.optString("show_from")) == null) {
                    strOptString = "";
                }
                Lazy lazy = WidgetProcessSPHelper.LIZ;
                WidgetProcessSPHelper.LJFF(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SHOW_FROM, strOptString);
                WidgetProcessSPHelper.LJ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SHOW_TIME, System.currentTimeMillis());
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZIZ(Bundle bundle2) {
                String strOptString;
                String string;
                JSONObject jSONObjectLIZJ;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appContextManager.getApplicationContext(), "添加成功，请至桌面查看", 0));
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                Context applicationContext = appContextManager.getApplicationContext();
                MallXiaoMiWidgetAction.f.getClass();
                AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
                installStatusUtilLIZIZ.getClass();
                for (int i : InstallStatusUtil.LJ(applicationContext, appWidgetKey)) {
                    C441110HBi c441110HBiLIZJ = WidgetProcessSPHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("showFrom");
                    if (Intrinsics.areEqual(c441110HBiLIZJ.LJ(StringBuilderCache.release(sb), "default"), "default")) {
                        if (bundle2 == null || (string = bundle2.getString("extra_params")) == null || (jSONObjectLIZJ = Extensions.LIZJ(string)) == null || (strOptString = jSONObjectLIZJ.optString("show_from")) == null) {
                            strOptString = "";
                        }
                        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(i);
                        sb2.append("showFrom");
                        c441100HBhLIZ.LIZIZ.put(StringBuilderCache.release(sb2), strOptString);
                    }
                }
            }
        });
    }

    public final RemoteViews LJJIJL(int i, Context context) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0043);
        LJJIL(remoteViews);
        remoteViews.setViewVisibility(R.id.content_container, 0);
        remoteViews.setViewVisibility(R.id.cw, 0);
        remoteViews.setTextViewText(R.id.lwb, "抖音商城好物热卖");
        remoteViews.setTextViewText(R.id.cv, "直播中");
        remoteViews.setViewVisibility(R.id.jqf, 0);
        remoteViews.setViewVisibility(R.id.ek, 8);
        remoteViews.setViewVisibility(R.id.ah, 8);
        remoteViews.setViewVisibility(R.id.er, 8);
        remoteViews.setViewVisibility(R.id.jn, 8);
        remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f0800de);
        remoteViews.setViewVisibility(R.id.cu, 0);
        String string = Uri.parse("snssdk1128://mall/xtab").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.top_unknow").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        remoteViews.setOnClickPendingIntent(R.id.content_container, LJIILLIIL(i, context, AppWidgetKey.MALL_MIUI_WIDGET, string, "ug_ecom_widget.top_unknow", "widget", g.invoke(), null));
        LJJIJLIJ(i, context, remoteViews);
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.LIZLLL(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_FIRST_UPDATE, false);
        return remoteViews;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJIJ(int r8, android.os.Bundle r9, android.net.Uri r10) {
        /*
            r7 = this;
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            if (r9 == 0) goto La
            r5.putAll(r9)
        La:
            java.lang.String r6 = "show_from"
            if (r9 == 0) goto L22
            java.lang.String r0 = "extra_params"
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Exception -> L39
            if (r0 == 0) goto L22
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.marketing.impl.extension.Extensions.LIZJ(r0)     // Catch: java.lang.Exception -> L39
            if (r0 == 0) goto L22
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Exception -> L39
            if (r0 != 0) goto L47
        L22:
            if (r9 == 0) goto L2b
            java.lang.String r0 = "enter_from"
            java.lang.String r0 = r9.getString(r0)     // Catch: java.lang.Exception -> L39
            goto L2c
        L2b:
            r0 = 0
        L2c:
            if (r0 != 0) goto L47
            kotlin.Lazy r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.LIZ     // Catch: java.lang.Exception -> L39
            com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper$State r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SHOW_FROM     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.LIZIZ(r0)     // Catch: java.lang.Exception -> L39
            if (r0 != 0) goto L47
            goto L45
        L39:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mar.im.xia1.act1.mal25"
            java.lang.String r2 = "gmexp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L45:
            java.lang.String r0 = ""
        L47:
            r5.putString(r6, r0)
            java.lang.String r1 = "EVENT_ORIGIN_FEATURE"
            java.lang.String r0 = "TEMAI"
            r5.putString(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.xiaomiwidget.action.MallXiaoMiWidgetAction.LJIJ(int, android.os.Bundle, android.net.Uri):android.os.Bundle");
    }

    public final void LJJIJLIJ(int i, Context context, RemoteViews remoteViews) {
        String string = Uri.parse("snssdk1128://mall/xtab").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.order_logistics_info").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
        Function0<String> function0 = g;
        remoteViews.setOnClickPendingIntent(R.id.do_res_0x7f0a00bd, LJIILLIIL(i, context, appWidgetKey, string, "order_logistics_info_tab", "widget", function0.invoke(), null));
        String string2 = Uri.parse("snssdk1128://mall/xtab").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.ecom_selected_live_tab").build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        remoteViews.setOnClickPendingIntent(R.id.dn, LJIILLIIL(i, context, appWidgetKey, string2, "ecom_selected_live_tab", "widget", function0.invoke(), null));
        String string3 = Uri.parse("snssdk1128://mall/xtab").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.explosive_subsidy_tab").build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        remoteViews.setOnClickPendingIntent(R.id.dp, LJIILLIIL(i, context, appWidgetKey, string3, "xtab_homepage_tab", "widget", function0.invoke(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, android.widget.RemoteViews] */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) throws InterruptedException {
        final String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        WidgetProcessUtil.INSTANCE.getClass();
        WidgetProcessUtil.LJIIIIZZ("MALL_XIAOMI_LOG", "getNewRefreshView");
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        if (WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.GUEST_MODE)) {
            return LJJIJL(i, context);
        }
        boolean z = false;
        if (WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.TEEN_MODE)) {
            if (bundle != null) {
                z = bundle.getBoolean("isFromLoginSucessPage");
            }
            if (!WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_FIRST_UPDATE) && !z) {
                return null;
            }
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0043);
            LJJIL(remoteViews);
            remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f0844d3);
            remoteViews.setViewVisibility(R.id.content_container, 8);
            remoteViews.setViewVisibility(R.id.cu, 8);
            String string = Uri.parse("snssdk1128://mall/xtab").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.top_unknow").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            remoteViews.setOnClickPendingIntent(R.id.fk, LJIILLIIL(i, context, AppWidgetKey.MALL_MIUI_WIDGET, string, "ug_ecom_widget.top_unknow", "widget", g.invoke(), null));
            LJJIJLIJ(i, context, remoteViews);
            return remoteViews;
        }
        if (!WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.LOGIN_STATE)) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0043);
            remoteViews2.setViewVisibility(R.id.jn, 0);
            String string2 = Uri.parse("snssdk1128://login").buildUpon().appendQueryParameter("enter_from", "ug_ecom_widget.login_button").build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            remoteViews2.setOnClickPendingIntent(R.id.jn, LJIILLIIL(i, context, AppWidgetKey.MALL_MIUI_WIDGET, string2, "login_button", "widget", g.invoke(), null));
            return remoteViews2;
        }
        WidgetProcessUtil.LJIIIIZZ("MALL_XIAOMI_LOG", "getServerDataRemoteViews");
        final String strLIZIZ = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SESSION);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        WidgetProcessSPHelper.State status = WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_ENTER_INSTALL_TIME;
        Intrinsics.checkNotNullParameter(status, "status");
        final long jLIZLLL = WidgetProcessSPHelper.LIZJ().LIZLLL(WidgetProcessSPHelper.LJI(status.getValue()), -1L);
        final String strLIZIZ2 = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SHOW_FROM);
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        if (TextUtils.equals(strLIZIZ2, "")) {
            strLIZIZ2 = "install_self";
        }
        final String lastClickTime = WidgetProcessSPHelper.LIZIZ(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SLOTS_CLICK_TIME);
        if (lastClickTime == null || lastClickTime.length() == 0) {
            lastClickTime = "0,0,0,0";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = LJJIJL(i, context);
        if (AppContextManager.INSTANCE.getAppId() == 2329) {
            str = "d7bd852450f84f4bb7e3c8ef302e23c7";
        } else {
            str = "ad7414fe1dfc40408b761ef05e2da353";
        }
        final ALambdaS75S0201000_25 aLambdaS75S0201000_25 = new ALambdaS75S0201000_25(objectRef, (Ref.ObjectRef<RemoteViews>) context, (Context) i, 3);
        Intrinsics.checkNotNullParameter(lastClickTime, "lastClickTime");
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0ey6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C969700bET c969700bET;
                String str2 = str;
                String str3 = strLIZIZ;
                long j = jLIZLLL;
                String str4 = strLIZIZ2;
                String str5 = lastClickTime;
                HashMap map = new HashMap();
                WidgetProcessUtil.INSTANCE.getClass();
                map.putAll(WidgetProcessUtil.LJFF());
                Map mapLIZLLL = WidgetProcessUtil.LIZLLL();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapLIZLLL);
                linkedHashMap.put("widget_config_key", str2);
                linkedHashMap.put("session", str3);
                linkedHashMap.put("install_time", String.valueOf(j));
                linkedHashMap.put("install_channel", str4);
                linkedHashMap.put("last_click_time", str5);
                try {
                    c969700bET = (C969700bET) new Gson().fromJson(NetworkClient.getDefault().get(ToolUtils.LIZJ("https://growth.ecombdapi.com/marketing/reach/widget", linkedHashMap), map, new NetworkClient.ReqContext()), C969700bET.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.xia1.ut.mal41", "gmalwidres1", "java/lang/Exception", ProfileManager.VERSION);
                    c969700bET = null;
                }
                aLambdaS75S0201000_25.invoke(c969700bET);
            }
        });
        ThreadMethodProxy.start(transmitThread);
        ThreadMethodProxy.join(transmitThread);
        RemoteViews remoteViews3 = (RemoteViews) objectRef.element;
        if (remoteViews3 == null) {
            return LJJIJL(i, context);
        }
        return remoteViews3;
    }
}
