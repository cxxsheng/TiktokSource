package com.ss.android.ugc.aweme.feed.play;

import X.AbstractC20793016Ib;
import X.AnonymousClass1463;
import X.C1IUN;
import X.C20846816b9;
import X.InterfaceC878110YQc;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class EventTrackingUtils {
    public static String getBtmMobParam(String str, View view) {
        if (str != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
            btmItemBuilder.withView(view);
            return btmSDK.obtainEventBtmParams(btmItemBuilder.build());
        }
        return null;
    }

    public static JSONObject getSearchParamsFromPipeline(Aweme aweme, Activity activity) {
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = ISearchService.Companion.LIZ(companion).LLZZJLIL();
        if (interfaceC878110YQcLLZZJLIL != null) {
            return interfaceC878110YQcLLZZJLIL.LIZLLL(activity, aweme);
        }
        return null;
    }

    public static void willJumpToNextPage(String str, View view) {
        if (str != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
            btmItemBuilder.withView(view);
            btmSDK.willJumpToNextPage(btmItemBuilder.build());
        }
    }

    public static String mergeSearchParamsFromDcm(String str, DcmInfo dcmInfo) {
        if (dcmInfo != null && dcmInfo.getDcmExtra() != null) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            return ISearchService.Companion.LIZ(companion).LLZZJLIL().LJ(str, dcmInfo);
        }
        return str;
    }

    public static void LIZ(CommonMetricsEvent commonMetricsEvent, String str, FeedParam feedParam) {
        if ("chat".equals(str) && feedParam != null && feedParam.getUnreadCount() > 0) {
            if (commonMetricsEvent instanceof VideoPlayTimeEvent) {
                commonMetricsEvent.LIZJ = "im_video_shortcut";
            } else {
                if (!(commonMetricsEvent instanceof VideoPlayEvent)) {
                    return;
                }
                commonMetricsEvent.LIZJ = "im_video_shortcut";
            }
        }
    }

    public static void LIZLLL(String str, FeedParam feedParam, Aweme aweme) {
        IStarListApi iStarListApi = StarListHelper.LIZ;
        StarListHelper.LIZ(feedParam, aweme, new C20846816b9(5, feedParam.getChallengeId(), "", aweme.getAid(), aweme.getAuthorUid(), String.valueOf(str)));
    }

    public static <V> void mergeSearchParamsFromDcm(Map<String, V> map, DcmInfo dcmInfo, Boolean bool) {
        if (map != null && dcmInfo != null) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            ISearchService.Companion.LIZ(companion).LLZZJLIL().LIZJ(map, dcmInfo, bool);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <V> void mergeBtmReportParams(Map<String, V> map, String str, View view) {
        if (str != null && !str.isEmpty() && view != null) {
            for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str, PageFinder.via(view)).entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void mergeSearchParamsFromDcm(AbstractC20793016Ib abstractC20793016Ib, DcmInfo dcmInfo, Boolean bool) {
        if (abstractC20793016Ib != null && dcmInfo != null) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            ISearchService.Companion.LIZ(companion).LLZZJLIL().LIZIZ(abstractC20793016Ib, dcmInfo, bool);
        }
    }

    public static JSONObject LIZJ(Activity activity, Aweme aweme, String str) {
        JSONObject searchParamsFromPipeline = getSearchParamsFromPipeline(aweme, activity);
        if (searchParamsFromPipeline != null) {
            return searchParamsFromPipeline;
        }
        if (activity instanceof AnonymousClass1463) {
            ParamsBundle paramsBundle = new ParamsBundle();
            paramsBundle.put((Class<Class>) Aweme.class, (Class) aweme);
            Map<String, String> mapLIZIZ = C1IUN.LIZJ.F().LIZIZ(activity, str, paramsBundle);
            if (mapLIZIZ != null && !TextUtils.isEmpty(mapLIZIZ.get("search_params"))) {
                try {
                    return new JSONObject(mapLIZIZ.get("search_params"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla10.eve4", "gseap", "java/lang/Exception", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        }
        return new JSONObject();
    }

    public static void mergeBtmReportParams(AbstractC20793016Ib abstractC20793016Ib, String str, View view) {
        if (str != null && view != null) {
            for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str, PageFinder.via(view)).entrySet()) {
                abstractC20793016Ib.LIZLLL(entry.getKey(), entry.getValue().toString());
            }
        }
    }

    public static void LIZIZ(String str, Aweme aweme, CommonMetricsEvent commonMetricsEvent, Activity activity) {
        JSONObject searchParamsFromPipeline = getSearchParamsFromPipeline(aweme, activity);
        if (searchParamsFromPipeline != null) {
            HashMap map = new HashMap();
            map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline));
            commonMetricsEvent.appendExtraParams(map);
        } else if (activity instanceof AnonymousClass1463) {
            ParamsBundle paramsBundle = new ParamsBundle();
            paramsBundle.put((Class<Class>) Aweme.class, (Class) aweme);
            Map<String, String> mapLIZIZ = C1IUN.LIZJ.F().LIZIZ(activity, str, paramsBundle);
            if (mapLIZIZ != null) {
                commonMetricsEvent.appendExtraParams(mapLIZIZ);
            }
        }
    }
}
