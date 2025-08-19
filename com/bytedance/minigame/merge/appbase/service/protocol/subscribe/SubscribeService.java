package com.bytedance.minigame.merge.appbase.service.protocol.subscribe;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public abstract class SubscribeService extends ContextService<BdpAppContext> {

    public interface SubScribeMessageCallback {
        void onFail(int i, String str, ArrayMap<String, String> arrayMap);

        void onSuccess(ArrayMap<String, String> arrayMap);
    }

    public abstract void requestSubScribeMessage(JSONArray jSONArray, SubScribeMessageCallback subScribeMessageCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
