package com.bytedance.bdp.app.miniapp.pkg;

import android.app.Application;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginMetaLoader;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.ALambdaS947S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PluginUpdateTest {
    public static final PluginUpdateTest INSTANCE = new PluginUpdateTest();

    public final boolean updatePluginWithUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("pluginID");
        String queryParameter2 = uri.getQueryParameter("url");
        String queryParameter3 = uri.getQueryParameter("md5");
        if (queryParameter3 == null || queryParameter3.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0 || queryParameter == null || queryParameter.length() == 0) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", queryParameter);
        jSONObject.put("version", "88.88.88");
        jSONObject.put("md5", queryParameter3);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new JSONArray().put(queryParameter2));
        PluginMetaInfo pluginMetaInfo = new PluginMetaInfo(jSONObject, TriggerType.normal, null);
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        PluginFileDao pluginFileDao = new PluginFileDao(pluginMetaInfo, context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(pluginFileDao.LIZJ());
        Chain chainLIZIZ = PluginMetaLoader.LIZIZ(pluginMetaInfo, context);
        chainLIZIZ.runOnIO();
        chainLIZIZ.trace("updatePluginWithUri save test pkg");
        Chain chainJoin = chainLIZIZ.join(new ALambdaS51S2200000_11(context, uri, queryParameter, "88.88.88", 1));
        final ALambdaS947S0100000_10 aLambdaS947S0100000_10 = new ALambdaS947S0100000_10(context, 2);
        chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoB
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS947S0100000_10;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start(null);
        return true;
    }
}
