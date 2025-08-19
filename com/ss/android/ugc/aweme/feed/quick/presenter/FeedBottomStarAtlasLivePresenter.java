package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1320800kMl;
import X.C928740aAP;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.settings.LogLiveSpanForADSettings;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.StarAtlasLiveInfoForBarStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedBottomStarAtlasLivePresenter extends FeedBottomBasePresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJJJLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final boolean LJJLI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIJJI() {
        LJJLIIIJJIZ(16.0f, 16.0f);
    }

    public final String LJJLIIIJLLLLLLLZ() {
        AwemeStarAtlas starAtlasInfo;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct;
        String str;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (starAtlasInfo = awemeLJJIJLIJ.getStarAtlasInfo()) == null || (starAtlasLiveInfoForBarStruct = starAtlasInfo.liveAttractInfo) == null || (str = starAtlasLiveInfoForBarStruct.userId) == null) {
            return "";
        }
        return str;
    }

    public final Map<String, Object> LJJLIIIJLJLI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(LJJLIL()));
        linkedHashMap.put("anchor_id", LJJLIIIJLLLLLLLZ());
        Map<String, String> mapLIZ = AdAppendLogUtils.LJIIIIZZ().LIZ(LJJIJLIJ());
        if (mapLIZ != null) {
            linkedHashMap.putAll(mapLIZ);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra;
        Long creativeId;
        UrlModel clickTrackUrlList;
        Long creativeId2;
        LJJLJ(false);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.isAd()) {
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            String logExtra2 = null;
            if (awemeLJJIJLIJ2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
            if (awemeRawAdLIZIZ != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            } else {
                logExtra = null;
                creativeId = null;
            }
            iCommerceServiceLJIILLIIL.LJIILIIL("draw_ad", "click", "bar", logExtra, creativeId, LJJLIIIJLJLI(), null);
            if (awemeRawAdLIZIZ != null) {
                clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
                creativeId2 = awemeRawAdLIZIZ.getCreativeId();
                logExtra2 = awemeRawAdLIZIZ.getLogExtra();
            } else {
                clickTrackUrlList = null;
                creativeId2 = null;
            }
            iCommerceServiceLJIILLIIL.LIZ("click", clickTrackUrlList, creativeId2, logExtra2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJL() {
        String logExtra;
        LJJLJ(true);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.isAd()) {
            ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJJIJLIJ());
            Long creativeId = null;
            if (awemeRawAdLIZIZ != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            } else {
                logExtra = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LJJIJLIJ());
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            }
            iCommerceServiceLJIILLIIL.LJIILIIL("draw_ad", "othershow", "bar", logExtra, creativeId, LJJLIIIJLJLI(), null);
        }
    }

    public final long LJJLIL() {
        Object objCreateFailure;
        String str;
        AwemeStarAtlas starAtlasInfo;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct;
        try {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (starAtlasInfo = awemeLJJIJLIJ.getStarAtlasInfo()) == null || (starAtlasLiveInfoForBarStruct = starAtlasInfo.liveAttractInfo) == null || (str = starAtlasLiveInfoForBarStruct.liveData) == null) {
                str = "";
            }
            objCreateFailure = Long.valueOf(JSONObjectProtectorUtils.getLong(new JSONObject(str), "id"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee195", "groid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = -1L;
        }
        return ((Number) objCreateFailure).longValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJLIIIIJ(View view) {
        String eventType;
        boolean zIsAd;
        int awemePosition;
        String aid;
        String requestId;
        String str;
        AwemeStarAtlas starAtlasInfo;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct;
        AwemeStarAtlas starAtlasInfo2;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct2;
        Aweme awemeLJJIJLIJ;
        if (LJJJ()) {
            eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        } else {
            eventType = "";
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            zIsAd = awemeLJJIJLIJ2.isAd();
        } else {
            zIsAd = false;
        }
        String strLJJLIIJ = LJJLIIJ(eventType, zIsAd);
        if (TextUtils.equals(eventType, "homepage_follow") && (awemeLJJIJLIJ = LJJIJLIJ()) != null) {
            awemePosition = awemeLJJIJLIJ.getAwemePosition();
        } else {
            awemePosition = -1;
        }
        Bundle bundle = new Bundle();
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        String str2 = null;
        if (awemeLJJIJLIJ3 != null) {
            aid = awemeLJJIJLIJ3.getAid();
        } else {
            aid = null;
        }
        bundle.putString("live.intent.extra.ENTER_AWEME_ID", aid);
        bundle.putString("enter_method", "video_point");
        bundle.putInt("order", awemePosition);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            requestId = awemeLJJIJLIJ4.getRequestId();
        } else {
            requestId = null;
        }
        bundle.putString("live.intent.extra.REQUEST_ID", requestId);
        User user = new User();
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && (starAtlasInfo2 = awemeLJJIJLIJ5.getStarAtlasInfo()) != null && (starAtlasLiveInfoForBarStruct2 = starAtlasInfo2.liveAttractInfo) != null) {
            str = starAtlasLiveInfoForBarStruct2.userId;
        } else {
            str = null;
        }
        user.setUid(str);
        GifImageSpanUtilsKt.tryCatch(new ALambdaS569S0200000_44(user, this, 46), AFLambdaS353S0000000_1.get$arr$(280));
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (starAtlasInfo = awemeLJJIJLIJ6.getStarAtlasInfo()) != null && (starAtlasLiveInfoForBarStruct = starAtlasInfo.liveAttractInfo) != null) {
            str2 = starAtlasLiveInfoForBarStruct.liveData;
        }
        user.roomData = str2;
        C928740aAP.LJII(getQContext().context(), LJJIJLIJ(), user, strLJJLIIJ, bundle);
    }

    public final void LJJLJ(boolean z) {
        String aid;
        String authorUid;
        String aid2;
        String authorUid2;
        boolean zIsAd = false;
        String str = "";
        if (z) {
            if (LJJJ()) {
                String eventType = LJJIZ().getEventType();
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    zIsAd = awemeLJJIJLIJ.isAd();
                }
                String strLJJLIIJ = LJJLIIJ(eventType, zIsAd);
                String nameValue = BottomBarName.STAR_ATLAS_LIVE.getNameValue();
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 == null || (aid2 = awemeLJJIJLIJ2.getAid()) == null) {
                    aid2 = "";
                }
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (authorUid2 = awemeLJJIJLIJ3.getAuthorUid()) != null) {
                    str = authorUid2;
                }
                C1320800kMl.LJ(strLJJLIIJ, nameValue, aid2, str, "2", "", null, new ALambdaS928S0100000_44(this, 124));
                return;
            }
            return;
        }
        if (!LJJJ()) {
            return;
        }
        String eventType2 = LJJIZ().getEventType();
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            zIsAd = awemeLJJIJLIJ4.isAd();
        }
        String strLJJLIIJ2 = LJJLIIJ(eventType2, zIsAd);
        String nameValue2 = BottomBarName.STAR_ATLAS_LIVE.getNameValue();
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 == null || (aid = awemeLJJIJLIJ5.getAid()) == null) {
            aid = "";
        }
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (authorUid = awemeLJJIJLIJ6.getAuthorUid()) != null) {
            str = authorUid;
        }
        C1320800kMl.LIZJ(strLJJLIIJ2, nameValue2, aid, str, null, new ALambdaS928S0100000_44(this, 125));
    }

    public static String LJJLIIJ(String str, boolean z) {
        String str2;
        if (((Boolean) LogLiveSpanForADSettings.LIZ.getValue()).booleanValue()) {
            if (TextUtils.equals(str, "homepage_hot")) {
                str2 = "homepage_hot_star_video";
            } else {
                str2 = "star_video";
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("_ad");
                return StringBuilderCache.release(sb);
            }
            return str2;
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        AwemeStarAtlas starAtlasInfo;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct;
        String str;
        AwemeStarAtlas starAtlasInfo2;
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct2;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str2 = null;
        if (awemeLJJIJLIJ != null && (starAtlasInfo = awemeLJJIJLIJ.getStarAtlasInfo()) != null && (starAtlasLiveInfoForBarStruct = starAtlasInfo.liveAttractInfo) != null && (str = starAtlasLiveInfoForBarStruct.liveDesc) != null && str.length() != 0) {
            super.LJJJIL(view, qModel);
            getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
            getQuery().LJIIJ(R.id.kj8).LJIILIIL(R.drawable.__res_0x7f081585);
            getQuery().LJIIJ(R.id.kk0).LJJIJLIJ(8);
            getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
            getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(0);
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0q);
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (starAtlasInfo2 = awemeLJJIJLIJ2.getStarAtlasInfo()) != null && (starAtlasLiveInfoForBarStruct2 = starAtlasInfo2.liveAttractInfo) != null) {
                str2 = starAtlasLiveInfoForBarStruct2.liveDesc;
            }
            asyncQueryLJIIJ.LJJIII(str2);
        }
    }
}
