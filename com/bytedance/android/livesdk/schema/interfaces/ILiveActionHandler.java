package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.schema.LiveActionHandlerImpl")
/* loaded from: classes34.dex */
public interface ILiveActionHandler extends IBaseLiveActionHandler {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler
    <R> boolean handle(Context context, Uri uri, IBaseCallbackSchemaHandler.SchemaCallback<R> schemaCallback);

    void postReportReason(long j, long j2, long j3, String str);

    boolean showUserProfile(String str);

    boolean showUserProfile(String str, String str2, Map<String, String> map);
}
