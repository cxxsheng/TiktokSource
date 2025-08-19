package com.bytedance.bdp.appbase.service.protocol.setting;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class SettingService extends ContextService<BdpAppContext> {
    public abstract JSONObject getHostSDKRootSetting(String str);

    public abstract JSONObject getSDKRootSetting();

    public abstract JSONObject getSDKRootSetting(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Object getSettingData(JSONObject rootSetting, List<String> list) {
        Intrinsics.checkNotNullParameter(rootSetting, "rootSetting");
        if (list == null) {
            return rootSetting;
        }
        Object objOpt = rootSetting;
        for (String str : list) {
            if (objOpt instanceof JSONObject) {
                objOpt = ((JSONObject) objOpt).opt(str);
            } else {
                return null;
            }
        }
        return objOpt;
    }
}
