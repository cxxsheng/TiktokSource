package com.tt.miniapp.about;

import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OfficialDyAccountPageHelper {
    public static final OfficialDyAccountPageHelper INSTANCE = new OfficialDyAccountPageHelper();

    public final String getSchema() {
        String strOptString;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_bc_account_config");
        if (settings == null || (strOptString = settings.optString("schema")) == null) {
            return "aweme://lynxview_popup?height_percent=100&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fopen%2Fability%2Fmicro%2Fbind_account_page_douyin%2Fdouyin%2Fpages%2Findex%2Ftemplate.js&popup_enter_type=right&show_on_success=1&container_bg_color=ffffff";
        }
        return strOptString;
    }

    public final String getTitle() {
        String strOptString;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_bc_account_config");
        if (settings == null || (strOptString = settings.optString(MiPushMessage.KEY_TITLE)) == null) {
            String string = ResUtils.getString(R.string.__res_0x7f115a40);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_official_dy_account)");
            return string;
        }
        return strOptString;
    }
}
