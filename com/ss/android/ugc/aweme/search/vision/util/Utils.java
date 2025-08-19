package com.ss.android.ugc.aweme.search.vision.util;

import X.C0S5H;
import X.C1189180gwT;
import X.C1198530hBY;
import X.C1198550hBa;
import X.C1198830hC2;
import X.C179800fp;
import X.C179900fq;
import X.C180000fr;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.result.abtest.FindSimilarOptimizeExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchLynxPreloadSingleSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchPreloadSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchSkeletonConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class Utils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1189180gwT c1189180gwT) {
        PhotoSearchUIConfig photoSearchUIConfig;
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null && photoSearchUIConfig.getCanDragPanelFs()) {
            return true;
        }
        return false;
    }

    public static boolean LJI(PhotoEnterModel photoEnterModel) {
        if (photoEnterModel != null && photoEnterModel.getSearchImageUrlList() != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        return Intrinsics.areEqual(searchEntrance, "order_cannot_buy_find_similar");
    }

    public static boolean LJIILIIL(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        return Intrinsics.areEqual(searchEntrance, "shop_photo_search");
    }

    public static boolean LJIILJJIL(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        return Intrinsics.areEqual(searchEntrance, "video_to_mall_find_same_loading");
    }

    public static String LIZIZ(PhotoEnterModel photoEnterModel) {
        String enterFrom;
        StringBuilder sb = StringBuilderCache.get();
        if (photoEnterModel != null) {
            enterFrom = photoEnterModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        sb.append(enterFrom);
        sb.append("_icon");
        return StringBuilderCache.release(sb);
    }

    public static int LIZLLL(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        if (photoEnterModel != null && (searchEntrance = photoEnterModel.getSearchEntrance()) != null && PhotoSearchLynxPreloadSingleSettings.LIZ(searchEntrance)) {
            return 174;
        }
        return 166;
    }

    public static boolean LJII(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        PhotoSearchSkeletonConfig photoSearchSkeletonConfig;
        List<String> list;
        if (photoEnterModel == null || (searchEntrance = photoEnterModel.getSearchEntrance()) == null || (photoSearchSkeletonConfig = C0S5H.LIZ) == null || (list = photoSearchSkeletonConfig.getDouble()) == null || !list.contains(searchEntrance)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        Set set;
        if (photoEnterModel == null || (searchEntrance = photoEnterModel.getSearchEntrance()) == null || (set = (Set) PhotoSearchPreloadSettings.LIZIZ.getValue()) == null || !set.contains(searchEntrance)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILLIIL(C1189180gwT c1189180gwT) {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && photoEnterModel.getForbidFirstEnterAnim() && (photoEnterModel2 = c1189180gwT.a) != null && !photoEnterModel2.getForbidBackgroundAnim()) {
            return true;
        }
        return false;
    }

    public static void LJIIZILJ(Fragment fragment) {
        LifecycleCoroutineScope lifecycleScope;
        if (!C179800fp.LIZ || fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.async$default(lifecycleScope, null, null, new Utils$optFullFilter$1(fragment, null), 3, null);
    }

    public static void LJIJ(Fragment fragment) {
        LifecycleCoroutineScope lifecycleScope;
        if (!C179900fq.LIZ || fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new Utils$optNonFullFilter$1(fragment, null), 2, null);
    }

    public static String LJ(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        String str;
        if (photoEnterModel != null && (searchEntrance = photoEnterModel.getSearchEntrance()) != null && PhotoSearchLynxPreloadSingleSettings.LIZ(searchEntrance)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ecom_");
            Map map = (Map) PhotoSearchLynxPreloadSingleSettings.LIZIZ.getValue();
            if (map == null || (str = (String) map.get(searchEntrance)) == null) {
                str = UGCMonitor.TYPE_PHOTO;
            }
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "ecom_photo";
    }

    public static String LJFF(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        Map map;
        String str;
        if (photoEnterModel == null || (searchEntrance = photoEnterModel.getSearchEntrance()) == null || !PhotoSearchLynxPreloadSingleSettings.LIZ(searchEntrance) || (map = (Map) PhotoSearchLynxPreloadSingleSettings.LIZIZ.getValue()) == null || (str = (String) map.get(searchEntrance)) == null) {
            return UGCMonitor.TYPE_PHOTO;
        }
        return str;
    }

    public static boolean LJIIJJI(PhotoEnterModel photoEnterModel) {
        String clientParams;
        if (photoEnterModel != null && (clientParams = photoEnterModel.getClientParams()) != null) {
            try {
                return new JSONObject(clientParams).optBoolean("product_detail_auto_show");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.Utils", "isProductCannotBuyAuto", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LJIIL(PhotoEnterModel photoEnterModel) {
        String clientParams;
        if (photoEnterModel != null && (clientParams = photoEnterModel.getClientParams()) != null) {
            try {
                if (new JSONObject(clientParams).optInt("rounded_sticky_style") != 1) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.Utils", "isRoundedStickyStyle", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LJIILL(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        PhotoSearchSkeletonConfig photoSearchSkeletonConfig;
        List<String> single;
        if (LJII(photoEnterModel)) {
            return true;
        }
        if (photoEnterModel != null && (searchEntrance = photoEnterModel.getSearchEntrance()) != null && (photoSearchSkeletonConfig = C0S5H.LIZ) != null && (single = photoSearchSkeletonConfig.getSingle()) != null && single.contains(searchEntrance)) {
            return true;
        }
        return false;
    }

    public static void LJIJI(C1189180gwT c1189180gwT) {
        PhotoEnterModel photoEnterModel;
        ECSearchPageActionEvent eCSearchPageActionEventLIZ;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && (eCSearchPageActionEventLIZ = C1198830hC2.LIZ(photoEnterModel.hashCode())) != null) {
            eCSearchPageActionEventLIZ.LJJI("search_scene", "photo_search");
            eCSearchPageActionEventLIZ.LJJI("search_channel", photoEnterModel.getSearchChannel());
            eCSearchPageActionEventLIZ.LJJIJIIJI(photoEnterModel.getEnterFrom());
            String searchEntrance = photoEnterModel.getSearchEntrance();
            if (searchEntrance == null && (searchEntrance = photoEnterModel.getEnterFromSecond()) == null) {
                searchEntrance = photoEnterModel.getEnterMethod();
            }
            eCSearchPageActionEventLIZ.LJJJLL(searchEntrance);
        }
    }

    public static boolean LJIJJ(PhotoEnterModel photoEnterModel) {
        String searchImageUrl;
        if (C180000fr.LIZ) {
            String searchEntrance = null;
            if (photoEnterModel != null) {
                searchImageUrl = photoEnterModel.getSearchImageUrl();
            } else {
                searchImageUrl = null;
            }
            if (!TextUtils.isEmpty(searchImageUrl)) {
                List<String> imageOptForbidEntrance = C1198530hBY.LIZ.getImageOptForbidEntrance();
                if (imageOptForbidEntrance == null) {
                    imageOptForbidEntrance = CollectionsKt__CollectionsKt.emptyList();
                }
                if (photoEnterModel != null) {
                    searchEntrance = photoEnterModel.getSearchEntrance();
                }
                if (!CollectionsKt___CollectionsKt.contains(imageOptForbidEntrance, searchEntrance)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(PhotoEnterModel photoEnterModel) {
        String searchEntrance;
        String searchEntrance2;
        String searchEntrance3;
        String searchEntrance4;
        if (((Number) FindSimilarOptimizeExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        String searchEntrance5 = null;
        if (photoEnterModel != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (Intrinsics.areEqual(searchEntrance, "find_similar_big_promotion")) {
            return false;
        }
        if (photoEnterModel != null) {
            searchEntrance2 = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance2 = null;
        }
        if (Intrinsics.areEqual(searchEntrance2, "video_to_mall_find_same_bubble")) {
            return false;
        }
        if (photoEnterModel != null) {
            searchEntrance3 = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance3 = null;
        }
        if (Intrinsics.areEqual(searchEntrance3, "video_to_mall_find_same_single")) {
            return false;
        }
        if (photoEnterModel != null) {
            searchEntrance4 = photoEnterModel.getSearchEntrance();
        } else {
            searchEntrance4 = null;
        }
        if (Intrinsics.areEqual(searchEntrance4, "video_to_mall_find_same_multi")) {
            return false;
        }
        if (photoEnterModel != null) {
            searchEntrance5 = photoEnterModel.getSearchEntrance();
        }
        if (Intrinsics.areEqual(searchEntrance5, "video_to_mall_find_same_loading")) {
            return false;
        }
        return true;
    }

    public static Map LIZJ(C1189180gwT c1189180gwT) {
        String enterFrom;
        String searchChannel;
        String enterMethod;
        String str;
        String localFilePath;
        int i;
        String str2;
        PhotoEnterModel photoEnterModel;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoEnterModel photoEnterModel2;
        String searchEntrance;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_label_name", "ecom_photo_search");
        String str3 = "";
        if (c1189180gwT == null || (photoEnterModel6 = c1189180gwT.a) == null || (enterFrom = photoEnterModel6.getEnterFrom()) == null) {
            enterFrom = "";
        }
        linkedHashMap.put("search_enter_from", enterFrom);
        if (c1189180gwT == null || (photoEnterModel5 = c1189180gwT.a) == null || (searchChannel = photoEnterModel5.getSearchChannel()) == null) {
            searchChannel = "";
        }
        linkedHashMap.put("channel", searchChannel);
        if (c1189180gwT == null || (photoEnterModel4 = c1189180gwT.a) == null || (enterMethod = photoEnterModel4.getEnterMethod()) == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        if (TiktokSkinHelper.isNightMode()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_night_mode", str);
        ResultPanelStatus resultPanelPattern = null;
        if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
            localFilePath = photoEnterModel3.getLocalFilePath();
        } else {
            localFilePath = null;
        }
        linkedHashMap.put("has_local_path", Integer.valueOf(!TextUtils.isEmpty(localFilePath) ? 1 : 0));
        if (c1189180gwT != null && (photoEnterModel2 = c1189180gwT.a) != null && (searchEntrance = photoEnterModel2.getSearchEntrance()) != null) {
            str3 = searchEntrance;
        }
        linkedHashMap.put("photo_search_entrance", str3);
        if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
            resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
        }
        if (resultPanelPattern == ResultPanelStatus.HALFSCREEN) {
            i = 7;
        } else {
            i = 10;
        }
        linkedHashMap.put("screen_type", Integer.valueOf(i));
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && photoEnterModel.getForbidFirstEnterAnim()) {
            str2 = "forbid_first_enter_anim";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("srp_display_type", str2);
        return linkedHashMap;
    }

    public static boolean LJIJJLI(String str, String str2, boolean z) {
        if ((!z || C1198550hBa.LIZ(str2, str)) && !CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_to_mall_find_same_bubble", "video_to_mall_find_same_single", "video_to_mall_find_same_multi", "video_to_mall_find_same_loading"}), str)) {
            return false;
        }
        return true;
    }
}
