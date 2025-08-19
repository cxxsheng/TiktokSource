package com.bytedance.android.livesdk.schema;

import X.C1417150msA;
import X.C1417160msB;
import X.C1566205xx;
import X.C442650HHg;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RestartLiveActionHandler implements IBaseSchemaHandler<C1417150msA> {
    public static final C1417160msB Companion = new Object() { // from class: X.0msB
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_restart_live");
        }
        return false;
    }

    private final boolean openLiveRecord(Context context) {
        Uri uri = Uri.parse("sslocal://video_record?record_type=live&record_tab_only=true");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive ");
        sb.append(uri);
        ALogger.d("RestartLiveActionHandler", StringBuilderCache.release(sb));
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C1417150msA c1417150msA) {
        Context contextLIZ;
        String strLIZ;
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (context == null) {
            contextLIZ = C442650HHg.LIZ();
        } else {
            contextLIZ = context;
        }
        if (c1417150msA == null || (strLIZ = c1417150msA.LIZ()) == null) {
            strLIZ = "";
        }
        if (!iBroadcastService.handlerRestartBroadcastActivity(contextLIZ, strLIZ)) {
            if (context == null) {
                context = C442650HHg.LIZ();
            }
            Intrinsics.checkNotNull(context);
            openLiveRecord(context);
            return true;
        }
        return true;
    }
}
