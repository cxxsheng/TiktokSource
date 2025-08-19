package com.ss.android.ugc.aweme.xtab.newtab.util;

import X.C0APH;
import X.C920910Zxm;
import X.C921650Zyy;
import X.C930450aDA;
import X.InterfaceC912590ZkM;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.enterparam.PreviewEtDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveChannelLogger {
    public static final LiveChannelLogger LIZ = new LiveChannelLogger();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF = "";
    public static String LJI = "";
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1032));

    public static String LIZIZ() {
        return LIZIZ;
    }

    public static String LIZLLL() {
        return LIZJ;
    }

    public static BehaviorSubject LIZJ() {
        Object value = LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BehaviorSubject) value;
    }

    public static void LJIIIIZZ(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        HashMap map = new HashMap();
        map.put("module_name", moduleName);
        LJIIJJI("livesdk_tab_module_show", map);
    }

    public static void LIZ(HashMap map) {
        boolean z;
        map.put("enter_from", LIZLLL);
        map.put("pre_enter_from", LIZJ);
        map.put("pre_enter_from_tag", LIZIZ);
        String str = LJ;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("guide_scene", str);
        }
        if ("".length() > 0) {
            map.put("guide_type", "");
        }
    }

    public static void LJI(GuideType guideType) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        HashMap map = new HashMap();
        map.put("guide_type", guideType.getDesc());
        Integer num = -1;
        if (num.intValue() >= 0) {
            map.put("revisit_type", String.valueOf(num.intValue()));
        }
        LJIIJJI("livesdk_tablive_guide_components_slide", map);
    }

    @JvmStatic
    public static final void LJIIL(String guideAnchorIds) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(guideAnchorIds, "guideAnchorIds");
        LJI = guideAnchorIds;
        Lazy lazy = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("tablive_guide_anchor_id", guideAnchorIds, FeatureType.DYNAMIC);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(String guideId) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        LJFF = guideId;
        Lazy lazy = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("tablive_guide_id", guideId, FeatureType.DYNAMIC);
        }
    }

    public static void LJII(C930450aDA paster) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(paster, "paster");
        HashMap map = new HashMap();
        map.put("module_name", paster.LIZJ());
        if (paster.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_onlive", str);
        map.put("tag_text", String.valueOf(paster.LJ()));
        if (paster.LJI() == 3) {
            if (paster.LIZIZ()) {
                str2 = "my_program";
            } else {
                str2 = "vs_match";
            }
            map.put("to_page", str2);
        }
        LJIIJJI("livesdk_tab_module_show", map);
    }

    public static void LJ(GuideType guideType, int i) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        HashMap map = new HashMap();
        map.put("guide_type", guideType.getDesc());
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            map.put("revisit_type", String.valueOf(numValueOf.intValue()));
        }
        LJIIJJI("livesdk_tablive_guide_components_click", map);
    }

    public static void LJFF(GuideType guideType, int i) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        HashMap map = new HashMap();
        map.put("guide_type", guideType.getDesc());
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            map.put("revisit_type", String.valueOf(numValueOf.intValue()));
        }
        LJIIJJI("livesdk_tablive_guide_components_show", map);
    }

    public static void LJIIJJI(final String event, final Map params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (LiveTabPerformanceOptSetting.LIZ(16)) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0aD8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                    Map<String, String> map = params;
                    String str = event;
                    HashMap map2 = new HashMap();
                    LiveChannelLogger.LIZ(map2);
                    map2.putAll(map);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map2, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger", "realReport", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
                }
            });
            return;
        }
        HashMap map = new HashMap();
        LIZ(map);
        map.putAll(params);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, map, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger", "realReport", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(int i, FeedItem feedItem) {
        LabelInfo relationLabel;
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy c921650Zyy = C921650Zyy.LIZ;
        HashMap map = new HashMap();
        LIZ(map);
        C920910Zxm c920910Zxm = LiveLogParam.LJIIIZ;
        Room room = feedItem.getRoom();
        if (room == null) {
            room = new Room();
        }
        LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(c920910Zxm, room);
        liveLogParamFromRoom.LIZ = "homepage_tablive";
        liveLogParamFromRoom.LIZIZ = "live_cover";
        liveLogParamFromRoom.LJ = "click";
        liveLogParamFromRoom.LJFF = feedItem.requestId();
        liveLogParamFromRoom.LIZJ("order", String.valueOf(i));
        PreviewEtDataManager.LIZIZ(liveLogParamFromRoom.LJII, map);
        Room room2 = feedItem.getRoom();
        if (room2 != null) {
            liveLogParamFromRoom.LIZJ("anchor_id", room2.getOwnerUserIdString());
            LabelInfo labelInfo = room2.dynamicLabel;
            Long lValueOf = null;
            if (labelInfo != null) {
                lValueOf = Long.valueOf(labelInfo.getLabelType());
            }
            liveLogParamFromRoom.LIZIZ(lValueOf, "tag_type");
            RoomFeedData roomFeedData = room2.roomFeedData;
            if (roomFeedData != null && (relationLabel = roomFeedData.getRelationLabel()) != null) {
                Long lValueOf2 = Long.valueOf(relationLabel.getLabelType());
                if (lValueOf2.longValue() > 0) {
                    liveLogParamFromRoom.LIZIZ(Long.valueOf(lValueOf2.longValue()), "sub_tag_type");
                }
            }
        }
        c921650Zyy.LIZJ(liveLogParamFromRoom);
    }

    public static void LJIIIZ(C0APH tab, int i, String moduleName) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        HashMap map = new HashMap();
        map.put("module_name", moduleName);
        map.put("tag_text", tab.LIZJ);
        map.put("tab_order", String.valueOf(i));
        LJIIJJI("livesdk_tab_module_show", map);
    }
}
