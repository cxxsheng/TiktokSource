package com.ss.android.ugc.aweme.playable.feed.service;

import X.C1569430qpm;
import X.C1569440qpn;
import X.C1702890uJ2;
import X.C19I4;
import X.C19IA;
import X.C21558619In;
import X.C793360UxX;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.LightTask;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playable.feed.FeedPlayablePreloadPhase;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayableModule;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PlayableServiceImpl implements IPlayableService {
    public static volatile PlayableServiceImpl LIZ;

    public static PlayableServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (PlayableServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PlayableServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final FeedPlayableModule LIZLLL() {
        return new FeedPlayableModule();
    }

    public static IPlayableService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayableService.class, false);
        if (serviceFromMap != null) {
            return (IPlayableService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LJFF(String str) {
        LruCache<String, C793360UxX> lruCache = C1702890uJ2.LIZ;
        if (str != null) {
            C1702890uJ2.LIZ.remove(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final C793360UxX LJII(String str) {
        LruCache<String, C793360UxX> lruCache = C1702890uJ2.LIZ;
        if (str == null) {
            return null;
        }
        return C1702890uJ2.LIZ.get(str);
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LIZIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (C19IA.LJIJ) {
            C19I4.LIZ.LIZJ(label);
        } else {
            C19I4.LIZ.LIZIZ(label);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LIZJ(String channelName, C1569430qpm model) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            String str = "";
            JSONObject jSONObjectPut = new JSONObject().put("channel", channelName);
            int i = C1569440qpn.LIZ[model.LJFF.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                jSONObjectPut.put("success", false);
                            }
                        } else {
                            jSONObjectPut.put("success", true);
                        }
                        str = "feed_ad_resource_activate_finish";
                    } else {
                        jSONObjectPut.put("success", false);
                    }
                } else {
                    jSONObjectPut.put("success", true);
                }
                str = "feed_ad_resource_download_finish";
            } else {
                str = "feed_ad_resource_download_start";
            }
            Long l = model.LIZIZ;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            C19I4.LIZLLL("draw_ad", str, string, model.LIZJ, "fs_lynx", jSONObjectPut);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfelokpla3pree", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LJI(String channelName, C1569430qpm model) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(model, "model");
        C19I4 c19i4 = C19I4.LIZ;
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ("playable_resource_preload");
            jSONObjectLIZJ.put("playable_full_url", model.LIZ);
            jSONObjectLIZJ.put("preload_status", model.LJFF.getStatus());
            jSONObjectLIZJ.put("channel_name", channelName);
            FeedPlayablePreloadPhase feedPlayablePreloadPhase = model.LJFF;
            if (feedPlayablePreloadPhase == FeedPlayablePreloadPhase.DOWNLOAD_SUCCESS || feedPlayablePreloadPhase == FeedPlayablePreloadPhase.DOWNLOAD_FAILED) {
                jSONObjectLIZJ.put("download_duration", System.currentTimeMillis() - model.LJ);
                jSONObjectLIZJ.put("download_size", 0L);
                jSONObjectLIZJ.put("package_id", 0L);
            }
            FeedPlayablePreloadPhase feedPlayablePreloadPhase2 = model.LJFF;
            if (feedPlayablePreloadPhase2 == FeedPlayablePreloadPhase.DOWNLOAD_FAILED || feedPlayablePreloadPhase2 == FeedPlayablePreloadPhase.ACTIVATE_FAILED) {
                jSONObjectLIZJ.put("failed_reason", model.LJI);
            }
            Long l = model.LIZIZ;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            String str = model.LIZJ;
            c19i4.getClass();
            C19I4.LIZLLL("embeded_ad", "playable_track", string, str, "playable", jSONObjectLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3pree", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LJ(String aid, Context context, C21558619In model) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        LruCache<String, C793360UxX> lruCache = C1702890uJ2.LIZ;
        LruCache<String, C793360UxX> lruCache2 = C1702890uJ2.LIZ;
        if (lruCache2.get(aid) == null) {
            QUIManager qUIManager = new QUIManager();
            FeedPlayableModule feedPlayableModule = new FeedPlayableModule();
            lruCache2.put(aid, new C793360UxX(qUIManager, feedPlayableModule));
            qUIManager.init((QUIModule) feedPlayableModule, context, true);
            qUIManager.bind(FeedPlayableModule.class, model);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableService
    public final void LIZ(Aweme aweme, String str, String clickArea) {
        AwemeRawAd awemeRawAdLIZIZ;
        FeedPlayableModel feedPlayable;
        LightTask lightTask;
        String taskId;
        String popupUrl;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if ((aweme != null || (str != null && (aweme = AwemeService.LJIJI().getAwemeById(str)) != null)) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isFeedPlayable() && (feedPlayable = awemeRawAdLIZIZ.getFeedPlayable()) != null && (lightTask = feedPlayable.getLightTask()) != null && (taskId = lightTask.getTaskId()) != null && taskId.length() != 0 && (popupUrl = lightTask.getPopupUrl()) != null && popupUrl.length() != 0) {
            C19I4.LJIIJ("draw_ad", "success", "share_page", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ugc_event", "ugc_share"), TuplesKt.to("area_remark", clickArea)));
        }
    }
}
