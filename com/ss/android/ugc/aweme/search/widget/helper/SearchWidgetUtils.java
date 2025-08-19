package com.ss.android.ugc.aweme.search.widget.helper;

import X.C513801sb;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.ALambdaS42S2200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchWidgetUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Bundle bundle) {
        if (bundle != null && Intrinsics.areEqual(bundle.getString("refresh_type"), "type_task_click")) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Context context) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "未成年人模式下，不支持功能跳转", 0));
            return true;
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "基础模式下，不支持功能跳转", 0));
        return true;
    }

    public static void LIZIZ(Context context, Uri uri, String widgetType, String widgetToolType) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetToolType, "widgetToolType");
        if (uri == null || (string = uri.toString()) == null) {
            string = "";
        }
        C513801sb.LIZ("search_widget", "openUri", string);
        ToolsExtKt.runInUIThread(new ALambdaS42S2200000_25(uri, context, widgetType, widgetToolType, 2));
    }
}
