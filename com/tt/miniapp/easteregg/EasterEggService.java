package com.tt.miniapp.easteregg;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class EasterEggService extends ContextService<BdpAppContext> {
    public abstract void openEasterPage(Context context, BdpAppContext bdpAppContext);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasterEggService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
