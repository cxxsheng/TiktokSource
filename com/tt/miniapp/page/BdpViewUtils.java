package com.tt.miniapp.page;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpViewUtils {
    public static final BdpViewUtils INSTANCE = new BdpViewUtils();

    public final boolean needInitVConsole(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return ((SwitchManager) appContext.getService(SwitchManager.class)).isVConsoleSwitchOn();
    }

    @JvmStatic
    public static final boolean needInitLiveCastJumpView(BdpAppContext appContext) {
        JSONObject bdpLog;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || !TextUtils.equals(schemeInfo.getScene(), "023010") || (bdpLog = schemeInfo.getBdpLog()) == null || bdpLog.optInt("if_mp_live_projection") != 1 || TextUtils.isEmpty(schemeInfo.getCustomField("anchor_mount_page"))) {
            return false;
        }
        return true;
    }
}
