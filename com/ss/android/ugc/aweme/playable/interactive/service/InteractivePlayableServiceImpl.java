package com.ss.android.ugc.aweme.playable.interactive.service;

import X.C1569430qpm;
import X.C1654040t2F;
import X.C19818112Zc;
import X.C19I5;
import X.C19IM;
import X.InterfaceC19773912Ic;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playable.feed.FeedPlayablePreloadPhase;
import com.ss.android.ugc.aweme.playable.interactive.module.InteractivePlayableModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class InteractivePlayableServiceImpl implements IInteractivePlayableService {
    public static volatile InteractivePlayableServiceImpl LIZ;

    public static InteractivePlayableServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (InteractivePlayableServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InteractivePlayableServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final QUIModule LJFF() {
        return new InteractivePlayableModule();
    }

    public static IInteractivePlayableService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractivePlayableService.class, false);
        if (serviceFromMap != null) {
            return (IInteractivePlayableService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final DownloadEventConfig LJ(AwemeRawAd awemeRawAd) throws JSONException {
        C19I5 c19i5LIZJ = C19IM.LIZJ(awemeRawAd);
        if (c19i5LIZJ == null) {
            return null;
        }
        c19i5LIZJ.LJIILIIL = "button";
        InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
        JSONObject jSONObjectLIZ = c19i5LIZJ.LIZ(null);
        jSONObjectLIZ.put("item_id", c19i5LIZJ.LJIILL);
        jSONObjectLIZ.put("item_type", c19i5LIZJ.LJIILLIIL);
        jSONObjectLIZ.put("click_type", c19i5LIZJ.LJIILIIL);
        return downloadDepend.LJ("playable", "draw_ad", jSONObjectLIZ, true, true);
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZIZ(Aweme aweme, boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        C19I5 c19i5LIZIZ;
        String str;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isInteractiveVideo() && (c19i5LIZIZ = C19IM.LIZIZ(aweme)) != null) {
            if (z) {
                str = "button_light";
            } else {
                str = "button_show";
            }
            c19i5LIZIZ.LJI(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZJ(Aweme aweme, String label) {
        AwemeRawAd awemeRawAdLIZIZ;
        C19I5 c19i5LIZIZ;
        Intrinsics.checkNotNullParameter(label, "label");
        if ((aweme != null || (aweme = C19IM.LIZ) != null) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isInteractiveVideo() && (c19i5LIZIZ = C19IM.LIZIZ(aweme)) != null) {
            if (C1654040t2F.LIZ(aweme)) {
                c19i5LIZIZ.LJII(label);
            } else {
                c19i5LIZIZ.LJI(label);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    public final void LIZLLL(String channelName, C1569430qpm model) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(model, "model");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playable_event", "playable_interactive_resource_preload");
        jSONObject.put("playable_full_url", model.LIZ);
        jSONObject.put("preload_status", model.LJFF.getStatus());
        jSONObject.put("channel_name", channelName);
        FeedPlayablePreloadPhase feedPlayablePreloadPhase = model.LJFF;
        if (feedPlayablePreloadPhase == FeedPlayablePreloadPhase.DOWNLOAD_SUCCESS || feedPlayablePreloadPhase == FeedPlayablePreloadPhase.DOWNLOAD_FAILED) {
            jSONObject.put("download_duration", System.currentTimeMillis() - model.LJ);
            jSONObject.put("download_size", 0L);
            jSONObject.put("package_id", 0L);
        }
        FeedPlayablePreloadPhase feedPlayablePreloadPhase2 = model.LJFF;
        if (feedPlayablePreloadPhase2 == FeedPlayablePreloadPhase.DOWNLOAD_FAILED || feedPlayablePreloadPhase2 == FeedPlayablePreloadPhase.ACTIVATE_FAILED) {
            jSONObject.put("failed_reason", model.LJI);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", 1);
        jSONObject2.put("refer", "playable");
        jSONObject2.put("log_extra", model.LIZJ);
        jSONObject2.put("ad_extra_data", jSONObject);
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Long l = model.LIZIZ;
        if (l == null || (string = l.toString()) == null) {
            string = "0";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("embeded_ad", "playable_track", string, null, "0", "umeng");
        c19818112ZcLIZ.LJIIJ(jSONObject2);
        c19818112ZcLIZ.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f A[PHI: r3
      0x009f: PHI (r3v2 long) = (r3v1 long), (r3v5 long), (r3v5 long) binds: [B:48:0x009d, B:42:0x008d, B:44:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.playable.interactive.service.IInteractivePlayableService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(org.json.JSONObject r17, com.ss.android.ugc.aweme.feed.model.Aweme r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl.LIZ(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
