package com.ss.android.ugc.aweme.live_ad;

import X.C1484910odS;
import X.C19FO;
import X.C19FZ;
import X.C21549519Fa;
import X.C928960aAl;
import X.InterfaceC927250a80;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.Map;

/* loaded from: classes40.dex */
public final class LiveAdInternalServiceImpl implements InterfaceC927250a80 {
    @Override // X.InterfaceC927250a80
    public Map<String, String> getCurrentRoomInfo() {
        ILiveMiniAppService iLiveMiniAppService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveMiniAppService = (ILiveMiniAppService) liveService.liveMiniAppService(ILiveMiniAppService.class)) != null) {
            return iLiveMiniAppService.getCurrentRoomInfo();
        }
        return null;
    }

    public boolean matchLiveScheme(String str) {
        return C928960aAl.LIZ(str);
    }

    @Override // X.InterfaceC927250a80
    public void putFeedRawAdStr(long j, String str) {
        if (str == null) {
            return;
        }
        try {
            LiveAdItem liveAdItem = (LiveAdItem) GsonHelper.get().fromJson(str, new TypeToken<LiveAdItem>() { // from class: X.19FY
            }.getType());
            if (liveAdItem != null) {
                C19FO.LIZ.LIZJ(j, liveAdItem);
                if (liveAdItem.getClickTrackUrlList() != null) {
                    C21549519Fa c21549519Fa = C19FZ.LIZ;
                    C1484910odS clickTrackUrlList = liveAdItem.getClickTrackUrlList();
                    c21549519Fa.getClass();
                    if (clickTrackUrlList != null && !clickTrackUrlList.LIZIZ().isEmpty()) {
                        c21549519Fa.LIZ.put(j, clickTrackUrlList);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.liv417", "puferaadstr2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public Uri replaceQueryParameter(Uri uri, String str, String str2) {
        return C928960aAl.LIZIZ(uri, str, str2);
    }

    public String getLiveAdEnterFromAdType(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            if ((AwemeRawAdExtensions.LIZIZ(aweme) == null || AwemeRawAdExtensions.LIZIZ(aweme).getSystemOrigin() != 1 || (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && AwemeRawAdExtensions.LIZIZ(aweme).getAdType() == 1)) && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                String enterFromAdType = awemeRawAdLIZIZ.getEnterFromAdType();
                if (TextUtils.isEmpty(enterFromAdType)) {
                    return "ad_other";
                }
                return enterFromAdType;
            }
            return str;
        }
        return str;
    }
}
