package com.bytedance.android.livesdk.schema;

import X.AbstractC1481890oYa;
import X.C07JE;
import X.C1408090mdY;
import X.C1481740oYL;
import X.C5790027l;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ProxyDialogDismissListener;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes25.dex */
public class WebViewActionHandler extends AbstractC1481890oYa implements IMiddlewareHandlerWithCallback<BaseSchemaModel> {
    public DialogInterface.OnDismissListener mDismissListener;

    @Override // com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback
    public final /* synthetic */ Fragment getLiveLynxFragment(Context context, String str) {
        return IMiddlewareHandlerWithCallback.CC.$default$getLiveLynxFragment(this, context, str);
    }

    public DialogInterface.OnDismissListener getDismissListener() {
        return this.mDismissListener;
    }

    private boolean handleInRoomScreenPopup(Uri uri) {
        RxBus.LIZJ().LIZ(new C07JE(uri, false));
        return true;
    }

    private boolean containWebCastParam(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (isContainsWebCast(uri)) {
            return true;
        }
        return isContainsWebCast(getRealUri(uri));
    }

    private Uri getRealUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        return Uri.parse(queryParameter);
    }

    private boolean isContainsWebCast(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals(UriUtils.optString(uri, "__live_platform__", ""), "webcast");
    }

    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!TextUtils.equals("webcast_webview", uri.getHost()) && !containWebCastParam(uri)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1481890oYa
    public BaseWebDialogFragment createPopupFragment(Uri uri) {
        Map<String, String> mapLIZ = C5790027l.LIZ(uri);
        String urlByMap = getUrlByMap(mapLIZ);
        if (uri == null || StringUtils.isEmpty(urlByMap)) {
            return null;
        }
        HashMap map = (HashMap) mapLIZ;
        String str = (String) map.get("type");
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 106852524) {
            if (iHashCode == 110066619) {
                str.equals("fullscreen");
            }
        } else if (str.equals("popup")) {
            if (TextUtils.equals("bottom", (String) map.get("gravity"))) {
                return createBottomPanel(urlByMap, uri);
            }
            return createPopup(urlByMap, uri);
        }
        return null;
    }

    @Override // X.InterfaceC1449530niO
    public String getUrl(Uri uri) {
        Uri realUri = getRealUri(uri);
        if (realUri != null) {
            String queryParameter = uri.getQueryParameter("status_bar_height");
            if (!StringUtils.isEmpty(queryParameter)) {
                realUri = realUri.buildUpon().appendQueryParameter("status_bar_height", queryParameter).build();
            }
            String queryParameter2 = uri.getQueryParameter("web_bg_color");
            if (StringUtils.isEmpty(realUri.getQueryParameter("web_bg_color")) && !StringUtils.isEmpty(queryParameter2)) {
                realUri = realUri.buildUpon().appendQueryParameter("web_bg_color", queryParameter2).build();
            }
            return realUri.toString();
        }
        return null;
    }

    @Override // X.AbstractC1481890oYa
    public String getUrlByMap(Map<String, String> map) {
        Uri uriBuild;
        if (map == null || map.get("url") == null || (uriBuild = Uri.parse(map.get("url"))) == null) {
            return null;
        }
        String str = map.get("status_bar_height");
        if (!StringUtils.isEmpty(str)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("status_bar_height", str).build();
        }
        String str2 = map.get("web_bg_color");
        if (StringUtils.isEmpty(uriBuild.getQueryParameter("web_bg_color")) && !StringUtils.isEmpty(str2)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("web_bg_color", str2).build();
        }
        return uriBuild.toString();
    }

    public static boolean show(Context context, LiveDialogFragment liveDialogFragment) {
        return C1408090mdY.LIZ(context, liveDialogFragment);
    }

    @Override // X.AbstractC1481890oYa
    public boolean showPopup(Context context, LiveDialogFragment liveDialogFragment) {
        return show(context, liveDialogFragment);
    }

    public BaseWebDialogFragment createPopup(String str, Uri uri) {
        return createWebDialogBuilder(str, uri).build(C1481740oYL.LIZIZ(str, uri, null));
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, BaseSchemaModel baseSchemaModel) {
        return handleAction(context, baseSchemaModel.getUri(), null);
    }

    public BaseWebDialogFragment createBottomPanel(String str, Uri uri) {
        BaseWebDialogFragment baseWebDialogFragmentBuild = createWebDialogBuilder(str, uri).build(C1481740oYL.LJ(str, uri, null));
        baseWebDialogFragmentBuild.setOnDismissListener(new ProxyDialogDismissListener(str, this.mDismissListener));
        return baseWebDialogFragmentBuild;
    }

    private IWebDialogBuilder createWebDialogBuilder(String str, Uri uri) {
        if (AbstractC1481890oYa.optInt(uri, "use_host", 0) == 1 && LiveFlavorUtils.isDouyin) {
            return ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildHostWebDialog(str);
        }
        return ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str);
    }

    private Uri replaceUrl(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (!str2.equals("url")) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str2, it.next());
                }
            }
        }
        builderClearQuery.appendQueryParameter("url", str);
        return builderClearQuery.build();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler
    public boolean handle(Context context, Uri uri, BaseSchemaModel baseSchemaModel) {
        return handleAction(context, uri, null);
    }

    @Override // X.AbstractC1481890oYa
    public boolean handlePopupSchemaDefault(Context context, Uri uri, Context context2) {
        return show(context2, createPopupFragment(uri));
    }

    public LiveDialogFragment createVsBottomPanel(Uri uri, int i, Function<String, String> function) {
        String url = getUrl(uri);
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        try {
            url = function.apply(url);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.web43", "cvsbotpan", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (StringUtils.isEmpty(uri.getQueryParameter("height"))) {
            uri = uri.buildUpon().appendQueryParameter("height", Integer.toString(i)).build();
        }
        return createBottomPanel(url, uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleAction(android.content.Context r11, android.net.Uri r12, android.content.DialogInterface.OnDismissListener r13) {
        /*
            r10 = this;
            java.lang.Boolean r0 = X.C1481610oY8.LIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            X.0niA r4 = new X.0niA
            r4.<init>()
            java.lang.String r0 = "webcast_webview"
            r4.LJIIIIZZ(r0)
        L14:
            java.util.Map r5 = X.C5790027l.LIZ(r12)
            r8 = r5
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.String r3 = "mega_object_id"
            java.lang.Object r2 = r8.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L41
            java.lang.String r0 = "url"
            java.lang.Object r1 = r8.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            com.bytedance.android.livesdkapi.util.url.UrlBuilder r0 = new com.bytedance.android.livesdkapi.util.url.UrlBuilder
            r0.<init>(r1)
            r0.addParam(r3, r2)
            java.lang.String r0 = r0.build()
            android.net.Uri r12 = r10.replaceUrl(r12, r0)
        L41:
            java.lang.String r3 = r10.getUrlByMap(r5)
            java.lang.String r0 = "type"
            java.lang.Object r5 = r8.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "open_time"
            java.lang.Object r1 = r8.get(r6)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r3)
            if (r0 == 0) goto L5f
            r0 = 0
            return r0
        L5d:
            r4 = 0
            goto L14
        L5f:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r1 == 0) goto L6f
            java.lang.Long r0 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L77
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L77
            goto L73
        L6f:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L77
        L73:
            r2.putLong(r6, r0)     // Catch: java.lang.Exception -> L77
            goto L86
        L77:
            r9 = move-exception
            java.lang.String r7 = "c.b.a.li.sc.web43"
            java.lang.String r6 = "hact"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r7, r6, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r9)
        L86:
            if (r5 != 0) goto L8a
            java.lang.String r5 = ""
        L8a:
            java.lang.String r0 = "page_type_opt"
            java.lang.Object r1 = r8.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "popup"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Ldc
            java.lang.String r0 = "in_room_screen"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Ld7
            X.0oYY r5 = new X.0oYY
            r5.<init>(r1)
            boolean r0 = X.C1481840oYV.LIZIZ(r5, r12)
            if (r0 != 0) goto Lc2
            boolean r0 = X.C1481840oYV.LIZ(r5, r12)
            if (r0 != 0) goto Lc2
            boolean r0 = r10.handleFullScreen(r3, r11, r12, r2)
        Lb7:
            if (r0 == 0) goto Lc1
        Lb9:
            if (r4 == 0) goto Lc1
            r4.LJII()
            r4.LJI()
        Lc1:
            return r0
        Lc2:
            java.lang.String r1 = "intent_type"
            r0 = 1
            r2.putInt(r1, r0)
            java.lang.String r1 = r5.LIZ
            java.lang.String r0 = "WebViewActionHandler"
            boolean r0 = X.C1481840oYV.LJ(r1, r11, r12, r2, r0)
            if (r0 != 0) goto Lb9
            boolean r0 = r10.handleFullScreen(r3, r11, r12, r2)
            goto Lb7
        Ld7:
            boolean r0 = r10.handleInRoomScreenPopup(r12)
            goto Lb7
        Ldc:
            r10.mDismissListener = r13
            boolean r0 = r10.handlePopupSchemaWithOrientationChange(r11, r12, r13, r2)
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.WebViewActionHandler.handleAction(android.content.Context, android.net.Uri, android.content.DialogInterface$OnDismissListener):boolean");
    }

    public LiveDialogFragment createVsBottomPanelWithDismissListener(Uri uri, int i, Function<String, String> function, DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        return createVsBottomPanel(uri, i, function);
    }

    public boolean handleFullScreen(String str, Context context, Uri uri, Bundle bundle) {
        boolean zUseAnnie = useAnnie(uri);
        WebHybridParamVo webHybridParamVoLJFF = C1481740oYL.LJFF(uri, null, str);
        if (webHybridParamVoLJFF != null) {
            if (webHybridParamVoLJFF.getCommonHybridParam() != null) {
                webHybridParamVoLJFF.getCommonHybridParam().f6174t = true;
            }
            webHybridParamVoLJFF.setUseAnnie(zUseAnnie);
        }
        bundle.putString("origin_scheme", uri.toString());
        ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(context, str).jump(webHybridParamVoLJFF, bundle);
        return true;
    }
}
