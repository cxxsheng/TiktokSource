package com.bytedance.minigame.merge.appbase.service.protocol.log;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class CpLogService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract void saveFeedbackLog(JSONArray jSONArray, Function2<? super Integer, ? super String, Unit> function2);

    public abstract void sendFeedbackLog(long j);

    public abstract void sendRealtimeLog(JSONArray jSONArray, Function2<? super Integer, ? super String, Unit> function2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpLogService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
