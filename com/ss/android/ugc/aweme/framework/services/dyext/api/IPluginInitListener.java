package com.ss.android.ugc.aweme.framework.services.dyext.api;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
/* loaded from: classes47.dex */
public interface IPluginInitListener {
    void onAfterInit();
}
