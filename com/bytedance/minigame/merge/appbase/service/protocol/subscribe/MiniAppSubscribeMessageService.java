package com.bytedance.minigame.merge.appbase.service.protocol.subscribe;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class MiniAppSubscribeMessageService extends ContextService<BdpAppContext> {
    public abstract void requestSubScribeMessage(JSONArray jSONArray, ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSubscribeMessageService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
