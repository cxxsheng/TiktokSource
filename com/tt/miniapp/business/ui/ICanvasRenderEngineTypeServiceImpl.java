package com.tt.miniapp.business.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ICanvasRenderEngineTypeServiceImpl implements ICanvasRenderEngineTypeService {
    @Override // com.tt.miniapp.business.ui.ICanvasRenderEngineTypeService
    public CanvasRenderEngineType getCustomEngineType(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (appContext.getAppInfo().isLiveInteractTool()) {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_canvas_config");
            if (settings != null && settings.optBoolean("interaction_plugin_disable_krypton", false)) {
                return CanvasRenderEngineType.SONIC;
            }
            return CanvasRenderEngineType.KRYPTON;
        }
        JSONObject settings2 = MiniAppSettingsHelper.getSettings("bdp_canvas_config");
        if (settings2 != null && settings2.optBoolean("enable_krypton", false)) {
            return CanvasRenderEngineType.KRYPTON;
        }
        return CanvasRenderEngineType.SONIC;
    }
}
