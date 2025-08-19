package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui;

import X.C01W1;
import X.C1440650nU4;
import X.C1985107jK;
import X.C2249061Cth;
import X.C961710b1a;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.AntiAddictionNoticeSettingHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.TimeManagementSchemaSetting;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.net.URLEncoder;
import java.util.Arrays;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ManageTimePageLauncher {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes22.dex */
    public static final class Companion {
        @JvmStatic
        public static void LIZ(Context context, final String enterFrom) {
            String strLIZIZ;
            final String strLIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            if (Intrinsics.areEqual(enterFrom, "navigation_panel")) {
                C961710b1a c961710b1a = (C961710b1a) TimeManagementSchemaSetting.LIZIZ.getValue();
                if (c961710b1a == null || (strLIZIZ = c961710b1a.LIZ()) == null) {
                    strLIZIZ = "sslocal://webcast_redirect?entry=usage_management&scheme_query=enter_from%3Dnavigation_panel&url_query=enter_from%3Dnavigation_panel";
                }
            } else if (Intrinsics.areEqual(enterFrom, "teen_mode_setting")) {
                C961710b1a c961710b1a2 = (C961710b1a) TimeManagementSchemaSetting.LIZIZ.getValue();
                if (c961710b1a2 == null || (strLIZIZ = c961710b1a2.LIZIZ()) == null) {
                    strLIZIZ = "sslocal://webcast_redirect?entry=usage_management&scheme_query=enter_from%3Dteen_mode_setting&url_query=enter_from%3Dteen_mode_setting";
                }
            } else {
                strLIZIZ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
                C1985107jK.LIZ(context, enterFrom, new ALambdaS178S1100000_1(strLIZIZ, context, 20));
                return;
            }
            C01W1 c01w1 = (C01W1) AntiAddictionNoticeSettingHolder.LIZ.getValue();
            if (c01w1 == null || (strLIZ = c01w1.LIZ()) == null) {
                strLIZ = "https://aweme.snssdk.com/falcon/douyin/time_manage/index.html";
            }
            C1985107jK.LIZ(context, enterFrom, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.ManageTimePageLauncher$Companion$launch$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1440650nU4 c1440650nU4 = new C1440650nU4(strLIZ);
                    c1440650nU4.LIZLLL("enter_from", enterFrom);
                    c1440650nU4.LIZLLL("block_back_press", ProfileManager.VERSION);
                    c1440650nU4.LIZLLL("hide_nav_bar", ProfileManager.VERSION);
                    String str = String.format("%08d", Arrays.copyOf(new Object[]{0}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    c1440650nU4.LIZLLL("status_bar_color", str);
                    String strEncode = URLEncoder.encode(c1440650nU4.LJ());
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://webview/?url=");
                    sb.append(strEncode);
                    String strRelease = StringBuilderCache.release(sb);
                    String str2 = String.format("%08d", Arrays.copyOf(new Object[]{0}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    c2249061Cth.LJFF(strRelease, MapsKt__MapsKt.hashMapOf(TuplesKt.to("block_back_press", ProfileManager.VERSION), TuplesKt.to("use_bdx", ProfileManager.VERSION), TuplesKt.to("hybrid_sdk_version", "bullet"), TuplesKt.to("hide_nav_bar", ProfileManager.VERSION), TuplesKt.to("status_bar_color", str2)));
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
