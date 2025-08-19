package com.ss.android.ugc.aweme.playlet.service;

import X.C1129600fON;
import X.C1298800jnH;
import X.C1695920u7n;
import X.C1696230u8I;
import X.C1696830u9G;
import X.C1696890u9M;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.PlayletDetailActivity;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.ALambdaS57S0210000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ActivityStartService implements IPlayletActivityStartService {
    public static volatile ActivityStartService LIZ;

    public static ActivityStartService LIZLLL() {
        if (LIZ == null) {
            synchronized (ActivityStartService.class) {
                if (LIZ == null) {
                    LIZ = new ActivityStartService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService
    public final void LIZJ(Uri uri, Bundle bundle) {
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("playlet_id");
        String str = "";
        if (queryParameter == null && (bundle == null || (queryParameter = bundle.getString("playlet_id")) == null)) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("event_type");
        if (queryParameter2 != null || (bundle != null && (queryParameter2 = bundle.getString("event_type")) != null)) {
            str = queryParameter2;
        }
        C1696230u8I c1696230u8ILIZ = C1298800jnH.LIZ(queryParameter, "series_detail_page");
        c1696230u8ILIZ.LJIIJJI(null, null);
        c1696230u8ILIZ.LJIIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService
    public final void LIZ(Context context, Uri uri, boolean z) {
        if (uri == null) {
            return;
        }
        ColdStartManager.LIZ(uri, new ALambdaS57S0210000_33(this, context, z, 2));
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService
    public final void startVideoPlayActivity(Context context, PlayletVideoParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1696230u8I c1696230u8ILIZ = C1298800jnH.LIZ(param.getSeriesId(), "series_play_page");
        String enterMethod = param.getEnterMethod();
        String previousPage = param.getPreviousPage();
        if (previousPage == null) {
            previousPage = param.getEventType();
        }
        c1696230u8ILIZ.LJIIIIZZ(enterMethod, previousPage);
        String previousPage2 = param.getPreviousPage();
        if (previousPage2 == null) {
            previousPage2 = param.getEventType();
        }
        c1696230u8ILIZ.LJIIJ(previousPage2);
        C1129600fON.LIZIZ(param);
        C1696830u9G.LIZ();
        C1695920u7n.LIZIZ();
        C1696890u9M.LIZ(context, param, str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService
    public final void LIZIZ(Context context, String seriesId, String authorUid, String eventType, String enterMethod, Aweme aweme, String str, Long l, Bundle bundle, String str2) {
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        Bundle bundle2 = bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1696230u8I c1696230u8ILIZ = C1298800jnH.LIZ(seriesId, "series_detail_page");
        c1696230u8ILIZ.LJIIIIZZ(enterMethod, eventType);
        c1696230u8ILIZ.LJIIJ(eventType);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        String string = null;
        if (l == null && aweme != null) {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && (seriesStatsStruct2 = seriesStructV2.stats) != null) {
                l = Long.valueOf(seriesStatsStruct2.currentEpisode);
            } else {
                l = null;
            }
        }
        if (str == null && aweme != null) {
            SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
            if (seriesStructV22 != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
                string = Long.valueOf(seriesStatsStruct.currentEpisode).toString();
            }
        } else {
            string = str;
        }
        Intent intent = new Intent(context, (Class<?>) PlayletDetailActivity.class);
        bundle2.putString("enter_method", enterMethod);
        bundle2.putString("playlet_id", seriesId);
        bundle2.putString("event_type", "playlet_detail");
        bundle2.putString("from_group_id", str2);
        if (!TextUtils.isEmpty(string)) {
            bundle2.putString("mix_from_order", string);
        }
        if (l != null && l.longValue() > 0) {
            bundle2.putLong("playlet_enter_episode_num", l.longValue());
        }
        if (aweme != null) {
            bundle2.putString("feed_aweme_id", aweme.getAid());
        }
        intent.putExtras(bundle2);
        C1298800jnH.LIZIZ(seriesId, "series_detail_page").LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
