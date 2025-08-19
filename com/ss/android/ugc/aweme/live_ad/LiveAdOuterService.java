package com.ss.android.ugc.aweme.live_ad;

import X.C11PF;
import X.C1484910odS;
import X.C19FI;
import X.C19FO;
import X.C19FU;
import X.C19FV;
import X.C19FZ;
import X.C21546919Ea;
import X.C21549819Fd;
import X.C21550119Fg;
import X.C21551419Ft;
import X.C928880aAd;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.live_ad.feedback.LiveFeedbackManagerImpl;
import com.ss.android.ugc.aweme.live_ad.game_promote.LiveAdGameDownloader;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAdOuterService implements ILiveAdOuterService {
    public static volatile LiveAdOuterService LIZ;

    public static LiveAdOuterService LJIILIIL() {
        if (LIZ == null) {
            synchronized (LiveAdOuterService.class) {
                if (LIZ == null) {
                    LIZ = new LiveAdOuterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LJIIJJI() {
        C21551419Ft.LIZLLL = true;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final LiveAdGameDownloader LJIIIIZZ() {
        return C11PF.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LIZLLL() {
        C21549819Fd.LIZ = SystemClock.elapsedRealtime();
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final boolean hasLiveAdDialogShowing() {
        if (C21546919Ea.LIZ > 0) {
            return true;
        }
        return false;
    }

    public static ILiveAdOuterService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveAdOuterService.class, false);
        if (serviceFromMap != null) {
            return (ILiveAdOuterService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LJ() {
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
            iLiveRoomServiceRoomService.switchOrientation(1, "live_playable");
        }
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final boolean LJI() {
        if (C21549819Fd.LIZ == -1 || SystemClock.elapsedRealtime() - C21549819Fd.LIZ > C21549819Fd.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final Room LJII() {
        ILiveRoomService iLiveRoomServiceRoomService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (iLiveRoomServiceRoomService = liveService.roomService()) == null) {
            return null;
        }
        return iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext();
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final JSONObject LIZIZ() throws JSONException {
        if (C19FV.LIZ == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        HashMap<String, String> map = C19FV.LIZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("creative_id", C19FV.LIZIZ);
        jSONObject.put("log_extra", C19FV.LIZJ);
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LJFF(long j) {
        C21549819Fd.LIZIZ = j;
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final LiveAdItem LJIIJ(long j) {
        return C19FO.LIZ.LIZIZ(j);
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final LiveFeedbackManagerImpl createFeedbackManager(LiveFeedbackParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new LiveFeedbackManagerImpl(param);
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final C1484910odS getEnterRoomClickTrackUrlList(long j) {
        return C19FZ.LIZ.LIZ.get(j, null);
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LIZJ(long j, Context context) {
        boolean z;
        C19FI c19fi;
        if (context == null) {
            return;
        }
        if (!Intrinsics.areEqual(C21551419Ft.LIZ, C21550119Fg.LIZ) && !C21551419Ft.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!C21551419Ft.LIZ()) {
            boolean z2 = C21551419Ft.LIZLLL;
            C21551419Ft.LIZLLL = false;
            if (z2) {
                z = true;
            }
        }
        LiveAdItem liveAdItemLIZIZ = C19FO.LIZ.LIZIZ(j);
        if (liveAdItemLIZIZ != null && (c19fi = C928880aAd.LIZ.LIZ) != null) {
            c19fi.sendSuccessfulParticipationRequest(context, j, liveAdItemLIZIZ, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService
    public final void LIZ(long j, String logExtra) throws JSONException {
        FragmentActivity fragmentActivity;
        ILiveService liveService;
        ILiveAdService iLiveAdService;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        C19FU c19fu = C19FO.LIZ;
        c19fu.getClass();
        LiveAdItem liveAdItem = c19fu.LIZ.get(j);
        if (liveAdItem != null) {
            String logExtra2 = liveAdItem.getLogExtra();
            if (logExtra2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(logExtra);
                    JSONObject jSONObject2 = new JSONObject(logExtra2);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!jSONObject2.has(next)) {
                            jSONObject2.put(next, jSONObject.get(next));
                        }
                    }
                    logExtra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.liv565", "ulex", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            Intrinsics.checkNotNull(logExtra);
            liveAdItem.setLogExtra(logExtra);
            if (liveAdItem.getActionExtra() != null) {
                JSONObject jSONObject3 = new JSONObject(liveAdItem.getActionExtra());
                jSONObject3.put("log_extra", logExtra);
                liveAdItem.setActionExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (liveService = TTLiveService.getLiveService()) != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
                iLiveAdService.updateCurrentRoomInfo(fragmentActivity, "log_extra", logExtra);
            }
        }
    }
}
