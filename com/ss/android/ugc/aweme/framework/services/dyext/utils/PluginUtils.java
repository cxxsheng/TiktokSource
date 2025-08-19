package com.ss.android.ugc.aweme.framework.services.dyext.utils;

import X.C1281390jLC;
import X.C2214051BeK;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginInternalService;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.PluginInitializerList;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PluginUtils {
    public static final PluginUtils INSTANCE = new PluginUtils();

    public final boolean isReady(String str) {
        PluginInitializerList pluginInitializers;
        if (str == null) {
            SpiExtLogger.INSTANCE.d("PluginUtils", "plugin package name is null, don't need plugin", false);
            return true;
        }
        IPluginInternalService iPluginInternalServiceLJIIL = MiraPluginInternalServiceImpl.LJIIL();
        IPluginService iPluginServiceLJIIIZ = MiraPluginServiceImpl.LJIIIZ();
        if (!Intrinsics.areEqual(str, AppContextManager.INSTANCE.getApplicationContext().getPackageName()) && !C2214051BeK.LIZ(IaC.INSTANCE).LIZJ(str)) {
            if (iPluginInternalServiceLJIIL.LJII() && iPluginServiceLJIIIZ.LIZLLL(str) && ((pluginInitializers = ServiceManagerExt.getPluginInitializers(str)) == null || pluginInitializers.isInit())) {
                return true;
            }
            return false;
        }
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugin '");
        sb.append(str);
        sb.append("' is embedded in host");
        spiExtLogger.d("PluginUtils", StringBuilderCache.release(sb), false);
        return true;
    }

    public final boolean loadAndInitPlugin(String packageName, C1281390jLC c1281390jLC) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String[] strArr = {packageName};
        com.bytedance.ies.ugc.aweme.plugin.service.IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEvent(strArr, c1281390jLC, 30, null);
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.load(packageName)) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.reportPluginsEvent(strArr, c1281390jLC, 31, Boolean.FALSE);
            return false;
        }
        ServiceManagerExt.ensurePluginInit(packageName);
        return true;
    }
}
