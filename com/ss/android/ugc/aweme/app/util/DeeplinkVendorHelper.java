package com.ss.android.ugc.aweme.app.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class DeeplinkVendorHelper {
    public static final DeeplinkVendorHelper LIZ = new DeeplinkVendorHelper();
    public static final ArrayList<String> LIZIZ = new ArrayList<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((DeeplinkVendorHelper$KEVA$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper$KEVA$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("LAST_ACTIVITY_TASK_ID_REPO_NAME");
        }
    });

    @JvmStatic
    public static final void LIZ(boolean z, Context context, Intent intent, Uri uri) {
        boolean z2;
        String queryParameter;
        String queryParameter2;
        if (intent == null || uri == null || context == null) {
            return;
        }
        String str = "";
        String stringValue = SettingsManager.getInstance().getStringValue("vendor_key_back_url", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        boolean z3 = true;
        if (stringValue.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (((((z2 && (queryParameter = uri.getQueryParameter(stringValue)) != null && queryParameter.length() != 0) || (queryParameter = uri.getQueryParameter("backurl")) != null) && queryParameter.length() != 0) || (queryParameter = uri.getQueryParameter("back_url")) != null) && queryParameter.length() != 0) {
            LIZ.getClass();
            ArrayList<String> arrayList = LIZIZ;
            if (arrayList.isEmpty()) {
                arrayList.add("__BACKURL__");
                arrayList.add("__BACK_URL__");
                arrayList.add("__HWPPSBACKURL__");
            }
            if (!arrayList.contains(queryParameter) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter, "https", false, 2, null)) {
                if (!z) {
                    queryParameter2 = uri.getQueryParameter("btn_name");
                    if (queryParameter2 == null || queryParameter2.length() == 0 || Intrinsics.areEqual(queryParameter2, "__BTN_NAME__")) {
                        if (RomUtils.isVivoRom()) {
                            queryParameter2 = "返回vivo";
                        } else if (RomUtils.isOppoRom()) {
                            queryParameter2 = "";
                        } else {
                            queryParameter2 = "返回";
                        }
                    }
                } else {
                    queryParameter2 = null;
                }
                String queryParameter3 = uri.getQueryParameter("package");
                Uri uri2 = Uri.parse(queryParameter);
                Intent intent2 = new Intent();
                intent2.setData(uri2);
                intent2.setAction("android.intent.action.VIEW");
                intent2.addCategory("android.intent.category.BROWSABLE");
                intent2.addFlags(268435456);
                intent2.setComponent(null);
                intent2.setSelector(null);
                if (queryParameter3 != null && queryParameter3.length() > 0) {
                    intent2.setPackage(queryParameter3);
                }
                if (intent2.resolveActivity(context.getPackageManager()) == null) {
                    return;
                }
                if (z && ((queryParameter2 = uri.getQueryParameter("btn_name")) == null || queryParameter2.length() == 0 || Intrinsics.areEqual(queryParameter2, "__BTN_NAME__"))) {
                    if (RomUtils.isVivoRom()) {
                        str = "返回vivo";
                    } else if (!RomUtils.isOppoRom()) {
                        str = "返回";
                    }
                    queryParameter2 = str;
                }
                intent.putExtra("VENDOR_BACK_INTENT_FOR_INTENT_KEY", intent2);
                intent.putExtra("VENDOR_BACK_URL_FOR_INTENT_KEY", queryParameter);
                intent.putExtra("VENDOR_BTN_NAME_FOR_INTENT_KEY", queryParameter2);
                String queryParameter4 = uri.getQueryParameter("background_color");
                if (queryParameter4 != null) {
                    try {
                        if (queryParameter4.length() > 0 && queryParameter4.charAt(0) == '%') {
                            queryParameter4 = Uri.decode(queryParameter4);
                        }
                        Intrinsics.checkNotNull(queryParameter4);
                        if (queryParameter4.length() > 0 && queryParameter4.charAt(0) != '#') {
                            queryParameter4 = "#".concat(queryParameter4);
                        }
                        Intrinsics.checkNotNull(queryParameter4);
                        if (queryParameter4.length() > 0) {
                            intent.putExtra("VENDOR_BACK_VIEW_BG_COLOR_KEY", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(queryParameter4));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.uti.dee13", "res5venbacuri", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                String queryParameter5 = uri.getQueryParameter("need_back_arrow");
                if (queryParameter5 != null) {
                    if (!Intrinsics.areEqual(queryParameter5, "true") && !Intrinsics.areEqual(queryParameter5, ProfileManager.VERSION)) {
                        z3 = false;
                    }
                    intent.putExtra("VENDOR_BACK_VIEW_NEED_ARROW_KEY", z3);
                }
                String queryParameter6 = uri.getQueryParameter("px_to_bottom");
                if (queryParameter6 != null) {
                    try {
                        intent.putExtra("VENDOR_BACK_VIEW_INTERVAL_TO_BOTTOM_KEY", Integer.parseInt(queryParameter6));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.uti.dee13", "res5venbacuri", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                String queryParameter7 = uri.getQueryParameter("deeplink_back_scene");
                if (queryParameter7 != null) {
                    intent.putExtra("VENDOR_DEEPLINK_BACK_SCENE", queryParameter7);
                }
            }
        }
    }
}
