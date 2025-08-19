package com.ss.android.ugc.aweme.feed.bottombar.helper;

import X.C19M4;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.ToutiaoHotspotBarExtra;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.ToutiaoReadingBarExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ReadingBarDataHelperKt {
    public static final ClientParamsConfig LIZ(BottomBarInfo bottomBarInfo) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        try {
            Uri uri = Uri.parse(bottomBarInfo.schema);
            if (!Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel") || (queryParameter = uri.getQueryParameter("client_params")) == null) {
                return null;
            }
            return (ClientParamsConfig) JsonParseUtils.LIZJ(queryParameter, ClientParamsConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.rea12", "gclip", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final ToutiaoReadingBarExtra LIZIZ(Aweme aweme) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct == null || (str = readingBarStruct.extra) == null || str.length() == 0) {
                return null;
            }
            ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
            if (readingBarStruct2 != null) {
                str2 = readingBarStruct2.extra;
            } else {
                str2 = null;
            }
            return (ToutiaoReadingBarExtra) JsonParseUtils.LIZJ(str2, ToutiaoReadingBarExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.rea12", "grea7barex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final ClientParamsConfig getClientParams(Aweme aweme) {
        String str;
        String queryParameter;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
            if (readingBarStruct != null) {
                str = readingBarStruct.openUrl;
            } else {
                str = null;
            }
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getAuthority(), "toutiao_panel") && (queryParameter = uri.getQueryParameter("client_params")) != null) {
                return (ClientParamsConfig) JsonParseUtils.LIZJ(queryParameter, ClientParamsConfig.class);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.rea12", "gclip", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final C19M4 LIZJ(BottomBarInfo bottomBarInfo) {
        String str;
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        try {
            String str2 = bottomBarInfo.extra;
            if (str2 != null && str2.length() != 0 && (str = bottomBarInfo.id) != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1240089175) {
                    if (iHashCode == 1620167457 && str.equals("toutiao_hotspot_bar")) {
                        return (C19M4) JsonParseUtils.LIZJ(bottomBarInfo.extra, ToutiaoHotspotBarExtra.class);
                    }
                } else if (str.equals("related_toutiao")) {
                    return (C19M4) JsonParseUtils.LIZJ(bottomBarInfo.extra, ToutiaoReadingBarExtra.class);
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.rea12", "gtou1barex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
