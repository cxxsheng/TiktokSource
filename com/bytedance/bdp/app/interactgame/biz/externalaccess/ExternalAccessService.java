package com.bytedance.bdp.app.interactgame.biz.externalaccess;

import android.os.Bundle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ExternalAccessService extends ContextService<BdpAppContext> {
    public abstract void dispatchCustomEvent(String str, Bundle bundle);

    public abstract void start(SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalAccessService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
