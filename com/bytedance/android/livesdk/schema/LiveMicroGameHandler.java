package com.bytedance.android.livesdk.schema;

import X.C07LO;
import X.C5790027l;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveMicroGameHandler implements IBaseSchemaHandler<C07LO> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_live_mg", uri.getHost());
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C07LO c07lo) {
        IOpenPlatformMgAudienceService iOpenPlatformMgAudienceService;
        String str;
        if (context == null || c07lo == null || (iOpenPlatformMgAudienceService = (IOpenPlatformMgAudienceService) ServiceManager.getService(IOpenPlatformMgAudienceService.class)) == null || !Intrinsics.areEqual(iOpenPlatformMgAudienceService.getMicroGameInfo(), c07lo.getAppId()) || (str = (String) ((HashMap) C5790027l.LIZ(c07lo.getUri())).get("url")) == null) {
            return false;
        }
        iOpenPlatformMgAudienceService.openMountedMiniGame(MountedMiniGameSource.LiveRoomBussiness, str);
        return true;
    }
}
