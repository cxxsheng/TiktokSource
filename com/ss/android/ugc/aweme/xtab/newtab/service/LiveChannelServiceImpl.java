package com.ss.android.ugc.aweme.xtab.newtab.service;

import X.C925000a4N;
import X.C925010a4O;
import X.C933560aIB;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.live.ILiveChannelService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveChannelServiceImpl implements ILiveChannelService {
    public static volatile LiveChannelServiceImpl LIZ;

    public static LiveChannelServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LiveChannelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveChannelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ILiveChannelService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveChannelService.class, false);
        if (serviceFromMap != null) {
            return (ILiveChannelService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveChannelService
    public final void LIZ(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String str = "";
        if (bundle == null || (string = bundle.getString("guide_scene")) == null) {
            string = "";
        }
        LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
        LiveChannelLogger.LJ = string;
        if (bundle == null || (string2 = bundle.getString("tablive_guide_id")) == null) {
            string2 = "";
        }
        LiveChannelLogger.LJIILIIL(string2);
        if (bundle != null && (string3 = bundle.getString("tablive_guide_anchor_id")) != null) {
            str = string3;
        }
        LiveChannelLogger.LJIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveChannelService
    public final void enterLiveChannel(Context context, Map<String, String> urlParams, String caller, Bundle bundle, boolean z, boolean z2, LiveTabForceRefreshStyle forceRefreshType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlParams, "urlParams");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(forceRefreshType, "forceRefreshType");
        C925000a4N.LIZ = bundle;
        LIZ(bundle);
        if (z) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            String str = urlParams.get("enter_method");
            if (str == null) {
                str = "";
            }
            bundle.putString("live_tab_enter_method", str);
            C933560aIB.LJ(bundle, caller);
        }
        if (forceRefreshType != LiveTabForceRefreshStyle.NO_OP) {
            EventBusWrapper.post(new C925010a4O("live_channel", forceRefreshType));
        }
        if (!z2) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("aweme://land_tab?tabid=homepage_tablive").buildUpon();
        for (Map.Entry<String, String> entry : urlParams.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route schema: ");
        sb.append(string);
        ALogger.d("ILiveChannelService", StringBuilderCache.release(sb));
        SmartRouter.buildRoute(context, string).open();
    }
}
