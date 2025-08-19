package com.ss.android.ugc.aweme.rifle;

import X.C0A9I;
import X.C1033090csi;
import X.C1512440pLr;
import X.C1544590qBi;
import X.C1548480qHz;
import X.C1549510qJe;
import X.C1891780zDh;
import X.InterfaceC1549190qJ8;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBizWebViewClientDelegate;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.setting.SourceHybridContainerTagSettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleAdSelfWebViewClientDelegate extends C1544590qBi {
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11975m;
    public final Lazy n;

    public static String LJIILLIIL(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(612880225);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RifleAdSelfWebViewClientDelegate(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.e = "mp_block_h5_local_schema";
        this.f = "url";
        this.g = "domain";
        this.h = "schema";
        this.i = "https://welfare.amemv.com/falcon/welfare_land_page/notFound.html";
        this.j = "ad_id";
        this.k = "bdal_landing_page_block";
        this.l = "cid";
        this.f11975m = 16;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(providerFactory, 418));
    }

    public static String LJIJI(String str, C1548480qHz c1548480qHz) {
        C1512440pLr c1512440pLrLJ;
        Long value;
        if (!TextUtils.isEmpty(str) && SourceHybridContainerTagSettings.get() && c1548480qHz != null && (c1512440pLrLJ = c1548480qHz.LJ()) != null && (value = c1512440pLrLJ.getValue()) != null) {
            long jLongValue = value.longValue();
            if (jLongValue > 0) {
                Uri uri = Uri.parse(str);
                if (uri.isOpaque() || !Intrinsics.areEqual("webview", uri.getHost())) {
                    return str;
                }
                String queryParameter = uri.getQueryParameter("url");
                if (TextUtils.isEmpty(queryParameter)) {
                    return str;
                }
                String string = Uri.parse(queryParameter).buildUpon().appendQueryParameter("source_container_id", String.valueOf(jLongValue)).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Uri uriLIZJ = BulletUriBuilder.LIZJ(uri, string);
                if (uriLIZJ != null) {
                    return uriLIZJ.toString();
                }
                return null;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0190 A[Catch: Exception -> 0x04ff, TryCatch #0 {Exception -> 0x04ff, blocks: (B:35:0x0094, B:37:0x009e, B:38:0x00b0, B:43:0x00ba, B:51:0x00cb, B:54:0x00df, B:56:0x00ee, B:58:0x00f4, B:62:0x00fe, B:64:0x0106, B:65:0x010a, B:67:0x0110, B:73:0x012b, B:75:0x0131, B:78:0x0139, B:80:0x013d, B:81:0x0141, B:83:0x0145, B:91:0x0158, B:92:0x015b, B:94:0x016a, B:96:0x0170, B:99:0x017a, B:90:0x0154, B:77:0x0137, B:101:0x0190, B:103:0x0198, B:104:0x019c, B:106:0x01a0, B:111:0x01ad, B:117:0x01bc, B:119:0x01c0, B:127:0x01d7, B:129:0x01df, B:120:0x01c5, B:122:0x01c9, B:124:0x01cd, B:126:0x01d1, B:133:0x01eb, B:135:0x01f3, B:140:0x01ff, B:141:0x0207, B:113:0x01b3, B:53:0x00db, B:86:0x014b, B:109:0x01a6), top: B:371:0x0094, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04ef A[Catch: Exception -> 0x0501, TRY_LEAVE, TryCatch #8 {Exception -> 0x0501, blocks: (B:354:0x04dd, B:358:0x04e5, B:360:0x04ef, B:343:0x04c1, B:345:0x04c7, B:347:0x04cb, B:351:0x04d4), top: B:384:0x025e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee A[Catch: Exception -> 0x04ff, TryCatch #0 {Exception -> 0x04ff, blocks: (B:35:0x0094, B:37:0x009e, B:38:0x00b0, B:43:0x00ba, B:51:0x00cb, B:54:0x00df, B:56:0x00ee, B:58:0x00f4, B:62:0x00fe, B:64:0x0106, B:65:0x010a, B:67:0x0110, B:73:0x012b, B:75:0x0131, B:78:0x0139, B:80:0x013d, B:81:0x0141, B:83:0x0145, B:91:0x0158, B:92:0x015b, B:94:0x016a, B:96:0x0170, B:99:0x017a, B:90:0x0154, B:77:0x0137, B:101:0x0190, B:103:0x0198, B:104:0x019c, B:106:0x01a0, B:111:0x01ad, B:117:0x01bc, B:119:0x01c0, B:127:0x01d7, B:129:0x01df, B:120:0x01c5, B:122:0x01c9, B:124:0x01cd, B:126:0x01d1, B:133:0x01eb, B:135:0x01f3, B:140:0x01ff, B:141:0x0207, B:113:0x01b3, B:53:0x00db, B:86:0x014b, B:109:0x01a6), top: B:371:0x0094, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b A[Catch: Exception -> 0x04ff, TRY_ENTER, TryCatch #0 {Exception -> 0x04ff, blocks: (B:35:0x0094, B:37:0x009e, B:38:0x00b0, B:43:0x00ba, B:51:0x00cb, B:54:0x00df, B:56:0x00ee, B:58:0x00f4, B:62:0x00fe, B:64:0x0106, B:65:0x010a, B:67:0x0110, B:73:0x012b, B:75:0x0131, B:78:0x0139, B:80:0x013d, B:81:0x0141, B:83:0x0145, B:91:0x0158, B:92:0x015b, B:94:0x016a, B:96:0x0170, B:99:0x017a, B:90:0x0154, B:77:0x0137, B:101:0x0190, B:103:0x0198, B:104:0x019c, B:106:0x01a0, B:111:0x01ad, B:117:0x01bc, B:119:0x01c0, B:127:0x01d7, B:129:0x01df, B:120:0x01c5, B:122:0x01c9, B:124:0x01cd, B:126:0x01d1, B:133:0x01eb, B:135:0x01f3, B:140:0x01ff, B:141:0x0207, B:113:0x01b3, B:53:0x00db, B:86:0x014b, B:109:0x01a6), top: B:371:0x0094, inners: #6, #7 }] */
    @Override // X.C1544590qBi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.bytedance.ies.bullet.core.container.IBulletContainer r34, java.lang.String r35) throws java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rifle.RifleAdSelfWebViewClientDelegate.LJI(com.bytedance.ies.bullet.core.container.IBulletContainer, java.lang.String):boolean");
    }

    public final boolean LJIJJ(String str, String str2, C1548480qHz c1548480qHz) {
        boolean z;
        boolean z2;
        StringParam stringParamLJII;
        String value;
        List<String> arrayList;
        C1512440pLr c1512440pLrLJ;
        Long value2;
        C1549510qJe c1549510qJe = C1033090csi.LIZ;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = c1549510qJe.LIZ();
        if (interfaceC1549190qJ8LIZ != null && interfaceC1549190qJ8LIZ.LJJJLIIL()) {
            z = true;
        } else {
            z = false;
        }
        if (c1548480qHz != null && (c1512440pLrLJ = c1548480qHz.LJ()) != null && (value2 = c1512440pLrLJ.getValue()) != null && value2.longValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zIsAppBrandSchema = BdpApiUtils.isAppBrandSchema(str2);
        if (!z || !z2 || !zIsAppBrandSchema) {
            return true;
        }
        Long lValueOf = null;
        if (!TextUtils.isEmpty(str)) {
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = c1549510qJe.LIZ();
            if (interfaceC1549190qJ8LIZ2 == null || (arrayList = interfaceC1549190qJ8LIZ2.LJJJJZ()) == null) {
                arrayList = new ArrayList<>();
            }
            Iterator<T> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str3 = (String) next;
                if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null)) {
                    if (next != null) {
                        return true;
                    }
                }
            }
        }
        DmtToast.makeNeutralToast(C1891780zDh.LIZ(), R.string.__res_0x7f11195c).show();
        String strGroup = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-z]+://[^/]+/").matcher(str);
                if (matcher.find()) {
                    strGroup = matcher.group();
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.rif1", "shoju", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
        if (c1548480qHz != null && (stringParamLJII = c1548480qHz.LJII()) != null && (value = stringParamLJII.getValue()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(value));
        }
        String str4 = this.e;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(this.f, str);
        eventMapBuilderNewBuilder.appendParam(this.g, strGroup);
        eventMapBuilderNewBuilder.appendParam(this.h, str2);
        eventMapBuilderNewBuilder.appendParam(this.j, lValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.rifle.RifleAdSelfWebViewClientDelegate", "com.ss.android.ugc.aweme.rifle.RifleAdSelfWebViewClientDelegate", "shouldJump", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/android/rifle/paramsbundle/bundle/ad/RifleAdExtraParamsBundle;)Z", "0");
        return false;
    }

    public final void LJIJ(String str, String str2, C0A9I c0a9i) throws JSONException, URISyntaxException {
        String shortClassName;
        String strLJIILLIIL;
        String strLJIILLIIL2;
        String className;
        String className2;
        String string;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("scheme", str2);
            jSONObject.put("from", AdBizWebViewClientDelegate.class.getSimpleName());
            if (c0a9i != null) {
                jSONObject.put("pattern", c0a9i.LIZ());
                jSONObject.put("config_type", c0a9i.LIZIZ());
            }
            if (Intrinsics.areEqual("intent", str2)) {
                try {
                    Intent uri = Intent.parseUri(str, 1);
                    if (uri != null) {
                        String str3 = uri.getPackage();
                        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                            jSONObject.put("package", uri.getPackage());
                        }
                        String shortClassName2 = null;
                        if (uri.getExtras() != null) {
                            Bundle extras = uri.getExtras();
                            if (extras != null) {
                                string = extras.toString();
                            } else {
                                string = null;
                            }
                            jSONObject.put(MiPushMessage.KEY_EXTRA, string);
                        }
                        ComponentName component = uri.getComponent();
                        if (component != null && (className = component.getClassName()) != null && (!StringsKt__StringsKt.isBlank(className))) {
                            ComponentName component2 = uri.getComponent();
                            if (component2 != null) {
                                className2 = component2.getClassName();
                            } else {
                                className2 = null;
                            }
                            jSONObject.put("className", className2);
                        }
                        ComponentName component3 = uri.getComponent();
                        if (component3 != null && (strLJIILLIIL = LJIILLIIL(component3)) != null && (!StringsKt__StringsKt.isBlank(strLJIILLIIL))) {
                            ComponentName component4 = uri.getComponent();
                            if (component4 != null) {
                                strLJIILLIIL2 = LJIILLIIL(component4);
                            } else {
                                strLJIILLIIL2 = null;
                            }
                            jSONObject.put("packageName", strLJIILLIIL2);
                        }
                        ComponentName component5 = uri.getComponent();
                        if (component5 != null && (shortClassName = component5.getShortClassName()) != null && (!StringsKt__StringsKt.isBlank(shortClassName))) {
                            ComponentName component6 = uri.getComponent();
                            if (component6 != null) {
                                shortClassName2 = component6.getShortClassName();
                            }
                            jSONObject.put("shortClassName", shortClassName2);
                        }
                        String action = uri.getAction();
                        if (action != null && !StringsKt__StringsKt.isBlank(action)) {
                            jSONObject.put("action", uri.getAction());
                        }
                        Set<String> categories = uri.getCategories();
                        if (categories != null && !categories.isEmpty()) {
                            jSONObject.put("categories", uri.getCategories().toString());
                        }
                        String dataString = uri.getDataString();
                        if (dataString != null && !StringsKt__StringsKt.isBlank(dataString)) {
                            jSONObject.put("data", uri.getDataString());
                        }
                        String type = uri.getType();
                        if (type != null && !StringsKt__StringsKt.isBlank(type)) {
                            jSONObject.put("type", uri.getType());
                        }
                        jSONObject.put("flag", uri.getFlags());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.rif1", "rint2schmo", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject.put("exception_name", e.getClass().getSimpleName());
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    jSONObject.put("exception_message", message);
                }
            }
            MonitorUtils.monitorCommonLog("webview_intent_scheme_log", jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20, android.net.Uri r21, java.lang.String r22, boolean r23, java.lang.String r24, com.bytedance.ies.bullet.kit.web.SSWebView r25, com.bytedance.ies.bullet.core.container.IBulletContainer r26) throws org.json.JSONException, java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rifle.RifleAdSelfWebViewClientDelegate.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, android.net.Uri, java.lang.String, boolean, java.lang.String, com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.ies.bullet.core.container.IBulletContainer):boolean");
    }
}
