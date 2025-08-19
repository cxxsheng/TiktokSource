package com.bytedance.minigame.merge.appbase.service.protocol.game;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsMinigameContextService extends ContextService<BdpAppContext> {
    public abstract Class<? extends FragmentActivity> getHostStackOpenSchemaActivity();

    public abstract String getLocationFromSchema(SchemaInfo schemaInfo);

    public abstract void sendEvent(String str, JSONObject jSONObject);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMinigameContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
