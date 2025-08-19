package com.ss.android.ugc.aweme.deeplink.route;

import X.C285030Aza;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SGameV2DeeplinkRoute extends BaseDeeplinkRouter {
    public static final C285030Aza Companion = new Object() { // from class: X.0Aza
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("social_game_v2", "com.minigame.social.SGameDeepLinkActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "SGame";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("MGLSocial/social_game/src/main/java/com/minigame/social/route/SGameDeeplinkHandler").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2");
            return (DeeplinkHandlerV2) objNewInstance;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sg", "ghan", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "api", uri.getQueryParameter("api"));
        safelyPutValue(linkedHashMap, "from_con_id", uri.getQueryParameter("from_con_id"));
        safelyPutValue(linkedHashMap, "from_uid", uri.getQueryParameter("from_uid"));
        safelyPutValue(linkedHashMap, "from_sec_uid", uri.getQueryParameter("from_sec_uid"));
        safelyPutValue(linkedHashMap, "room_id", uri.getQueryParameter("room_id"));
        safelyPutValue(linkedHashMap, "game_id", uri.getQueryParameter("game_id"));
        safelyPutValue(linkedHashMap, "sec_uid", uri.getQueryParameter("sec_uid"));
        safelyPutValue(linkedHashMap, "from", uri.getQueryParameter("from"));
        return linkedHashMap;
    }
}
