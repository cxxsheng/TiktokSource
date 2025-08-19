package com.ss.android.ugc.aweme.ad.runtime.depend;

import android.content.Context;
import com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginType;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDASdkAdMiniAppDepend implements IAdMiniAppDepend {
    @Override // com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend
    public final boolean isEnable() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(MiniAppPluginSelector.LIZIZ(bizType, pluginType).LIZJ());
    }

    @Override // com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend
    public final void open(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        MiniAppServiceProxy.inst().getService().openMiniApp(context, schema, new ExtraParams());
    }
}
