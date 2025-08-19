package com.minigame.merge.miniapp.event;

import X.C482950Iq2;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.CoreEventService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameCoreEventService extends CoreEventService {
    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public BdpAppEvent.EventSender getEventSender() {
        return MiniAppEventSender.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameCoreEventService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public JSONObject getCommonParams(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectLIZIZ = C482950Iq2.LIZIZ(getAppContext(), getAppContext().getAppInfo().getSchemeInfo(), getAppContext().getAppInfo().getMetaInfo(), jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "getCommonParams(\n       …     jsonObject\n        )");
        return jSONObjectLIZIZ;
    }
}
