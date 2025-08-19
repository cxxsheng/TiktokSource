package com.ss.android.ugc.aweme.goldbooster_api;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public interface IRealNameService {
    Map<String, BridgeMethod> getBridges(ContextProviderFactory contextProviderFactory);

    boolean showRealNameDialogWithIcon(JSONObject jSONObject);
}
