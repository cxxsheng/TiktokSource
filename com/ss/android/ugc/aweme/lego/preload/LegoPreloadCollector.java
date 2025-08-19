package com.ss.android.ugc.aweme.lego.preload;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.preload.NearbyClassPreloadOptTask;
import com.ss.android.ugc.aweme.crossplatform.prefetch.HybridPrefetchOptTask;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedPreloadOptTask;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedViewInflate;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedLegoInflate;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedPreloadOptTask;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.list.SessionListPreloadOptTask;
import com.ss.android.ugc.aweme.launch.PoiLynxPreloadOptTask;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.legoImp.task.LocalLifeInitOptTask;
import com.ss.android.ugc.aweme.legoImp.task.MiniAppCloudPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.MiniAppPreloadProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.MiniAppScenePreloadProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.MiniGameScenePreloadProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.ShoppingInitOptTask;
import com.ss.android.ugc.aweme.legoImp.task.shop.ShoppingInnerFlowPreloadTask;
import com.ss.android.ugc.aweme.location.locate.ColdBootHighScoreDeviceLocate;
import com.ss.android.ugc.aweme.location.locate.SimplePreLocateTask;
import com.ss.android.ugc.luckybird.pendant.NewPendantInitTask;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public final class LegoPreloadCollector {
    public static Map<String, Class<? extends LegoComponent>> preloadTasks;

    public static Map<String, Class<? extends LegoComponent>> getPreloadTasks() {
        if (preloadTasks == null) {
            synchronized (LegoPreloadCollector.class) {
                if (preloadTasks == null) {
                    preloadTasks = new ConcurrentHashMap();
                    registerPreloadTask();
                }
            }
        }
        return preloadTasks;
    }

    public static void registerPreloadTask() {
        preloadTasks.put("hybrid", HybridPrefetchOptTask.class);
        preloadTasks.put("familiar_fragment_panel", FamiliarFeedPreloadOptTask.class);
        preloadTasks.put("im_init", SessionListPreloadOptTask.class);
        preloadTasks.put("shop_anchor_inner_flow", ShoppingInnerFlowPreloadTask.class);
        preloadTasks.put("ahead_locate", ColdBootHighScoreDeviceLocate.HighScoreDeviceLocateTask.class);
        preloadTasks.put("follow_feed_view_inflate", FollowFeedLegoInflate.class);
        preloadTasks.put("locallife_init", LocalLifeInitOptTask.class);
        preloadTasks.put("nearby_class", NearbyClassPreloadOptTask.class);
        preloadTasks.put("poi_lynx", PoiLynxPreloadOptTask.class);
        preloadTasks.put("miniapp", MiniAppPreloadProcessTask.class);
        preloadTasks.put("simple_locate", SimplePreLocateTask.class);
        preloadTasks.put("MiniAppCloudPreload", MiniAppCloudPreloadTask.class);
        preloadTasks.put("MiniAppScenePreloadProcess", MiniAppScenePreloadProcessTask.class);
        preloadTasks.put("follow_feed", FollowFeedPreloadOptTask.class);
        preloadTasks.put("familiar_view_inflate", FamiliarFeedViewInflate.class);
        preloadTasks.put("minigame_scene_preload_process", MiniGameScenePreloadProcessTask.class);
        preloadTasks.put("new_pendant_init_task", NewPendantInitTask.class);
        preloadTasks.put("shop_init", ShoppingInitOptTask.class);
    }

    public static LegoComponent getPreloadTaskInst(String str) {
        Class<? extends LegoComponent> cls = preloadTasks.get(str);
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.pre1.leg13", "gpretains7", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.pre1.leg13", "gpretains7", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
