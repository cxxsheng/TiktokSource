package com.ss.android.ugc.aweme.goldbooster_api.dummy;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.goldbooster_api.IRealNameService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class RealNameDummyServiceImpl implements IRealNameService {
    public static volatile RealNameDummyServiceImpl LIZ;

    public static RealNameDummyServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (RealNameDummyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RealNameDummyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRealNameService
    public final Map<String, BridgeMethod> getBridges(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IRealNameService
    public final boolean showRealNameDialogWithIcon(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }
}
