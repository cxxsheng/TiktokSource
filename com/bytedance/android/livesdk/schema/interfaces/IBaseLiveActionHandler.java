package com.bytedance.android.livesdk.schema.interfaces;

import X.C1IE6;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IBaseLiveActionHandler extends IService {
    boolean canHandle(Uri uri);

    IBaseSchemaHandler<?> getHandler(Uri uri);

    boolean handle(Context context, Uri uri);

    <R> boolean handle(Context context, Uri uri, IBaseCallbackSchemaHandler.SchemaCallback<R> schemaCallback);

    boolean handle(Context context, String str);

    boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);

    boolean handleWithoutHost(Context context, String str);

    boolean openRoom(Context context, C1IE6 c1ie6);

    void openUserProfile(Context context, String str, IRoom iRoom, String str2, Long l, Map<String, String> map, Map<String, String> map2);

    boolean predicateCanHandle(Uri uri);

    boolean showUserProfileExt(Context context, String str, String str2, Map<String, String> map);
}
