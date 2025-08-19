package com.minigame.merge.miniapp.business.ad;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class InspireVideoAdBackupService extends ContextService<BdpAppContext> {
    public abstract void initInspireVideoAdBackupInfo(JSONObject jSONObject, String str, Function1<? super Integer, Unit> function1);

    public abstract void onLynxPageClose(String str, int i);

    public abstract void onVideoBecomeInspired(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireVideoAdBackupService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
