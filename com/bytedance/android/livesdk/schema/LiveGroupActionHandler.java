package com.bytedance.android.livesdk.schema;

import X.C1449540niP;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveGroupSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public final class LiveGroupActionHandler implements IBaseSchemaHandler<LiveGroupSchemaModel> {
    public static final C1449540niP Companion = new Object() { // from class: X.0niP
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_group");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, LiveGroupSchemaModel liveGroupSchemaModel) {
        String string;
        String group_Id;
        Uri uri;
        if (liveGroupSchemaModel == null || (uri = liveGroupSchemaModel.getUri()) == null || (string = uri.toString()) == null) {
            string = " uri is null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle:");
        sb.append(string);
        ALogger.i("LiveGroupActionHandler", StringBuilderCache.release(sb));
        if (liveGroupSchemaModel != null) {
            group_Id = liveGroupSchemaModel.getGroup_Id();
        } else {
            group_Id = null;
        }
        if (context == null) {
            ALogger.e("LiveGroupActionHandler", "context is null");
            return false;
        }
        Activity currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
        if (group_Id == null) {
            ALogger.e("LiveGroupActionHandler", "groupId is null");
            return false;
        }
        if (currentActivity instanceof FragmentActivity) {
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).openKtvGroupUserList(currentActivity, group_Id);
            return true;
        }
        return true;
    }
}
