package com.bytedance.android.livesdk.schema;

import X.C1462610o3U;
import X.C1465660o8P;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenDanmuGameSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public final class OpenDanmuGameActionHandler implements IBaseSchemaHandler<OpenDanmuGameSchemaModel> {
    public static final C1462610o3U Companion = new Object() { // from class: X.0o3U
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_danmu_game");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenDanmuGameSchemaModel openDanmuGameSchemaModel) {
        String actionType;
        String appId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle: ");
        sb.append(openDanmuGameSchemaModel);
        ALogger.i("OpenDanmuGameActionHandler", StringBuilderCache.release(sb));
        if (context == null) {
            return false;
        }
        if (openDanmuGameSchemaModel != null) {
            actionType = openDanmuGameSchemaModel.getActionType();
        } else {
            actionType = null;
        }
        if (TextUtils.equals(actionType, "open_game")) {
            if (openDanmuGameSchemaModel != null && (appId = openDanmuGameSchemaModel.getAppId()) != null) {
                C1465660o8P.LIZIZ.LJIIJ(context, appId);
                return true;
            }
        } else if (TextUtils.equals(actionType, "open_entrance")) {
            RxBus.LIZJ().LIZ(new Object() { // from class: X.0o35
            });
            return true;
        }
        return false;
    }
}
