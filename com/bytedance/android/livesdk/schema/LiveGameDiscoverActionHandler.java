package com.bytedance.android.livesdk.schema;

import X.C1449180nhp;
import X.C1566205xx;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveGameDiscoverSchemaModel;

/* loaded from: classes25.dex */
public final class LiveGameDiscoverActionHandler implements IBaseSchemaHandler<LiveGameDiscoverSchemaModel> {
    public static final C1449180nhp Companion = new Object() { // from class: X.0nhp
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_gamelive_discovery");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, LiveGameDiscoverSchemaModel liveGameDiscoverSchemaModel) {
        String string;
        Uri uri;
        if (liveGameDiscoverSchemaModel == null || (uri = liveGameDiscoverSchemaModel.getUri()) == null || (string = uri.toString()) == null) {
            string = "null";
        }
        ALogger.i("LiveGameDiscoverActionHandler", string);
        if (liveGameDiscoverSchemaModel == null || liveGameDiscoverSchemaModel.getUri() == null) {
            return false;
        }
        ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).showLiveGameDiscoveryDialog(ActivityUtil.LIZJ(context, false), new Bundle());
        return true;
    }
}
