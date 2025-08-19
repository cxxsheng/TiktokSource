package com.ss.android.ugc.aweme.feed.utils;

import X.C21618419cJ;
import X.C630990OiE;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.experiments.FeedAvatarShowMobOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.FeedLiveMobLegacy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;

/* loaded from: classes16.dex */
public final class FeedLiveMobLegacy {
    public static ScheduledFuture<?> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e3 A[Catch: all -> 0x020f, TryCatch #8 {all -> 0x020f, blocks: (B:94:0x018b, B:96:0x0196, B:103:0x01a9, B:104:0x01ac, B:106:0x01b2, B:108:0x01ba, B:111:0x01c3, B:113:0x01c7, B:117:0x01d2, B:121:0x01db, B:122:0x01dd, B:124:0x01e3, B:128:0x01ee, B:130:0x01f4, B:131:0x01f9, B:132:0x01fb, B:136:0x0205, B:139:0x020b), top: B:418:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0164 A[Catch: all -> 0x0213, PHI: r2
      0x0164: PHI (r2v36 com.bytedance.android.livesdkapi.depend.model.live.Room) = 
      (r2v27 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r2v37 com.bytedance.android.livesdkapi.depend.model.live.Room)
     binds: [B:78:0x0162, B:75:0x0156] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0213, blocks: (B:79:0x0164, B:81:0x0168, B:77:0x015a), top: B:408:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0171 A[PHI: r2
      0x0171: PHI (r2v28 com.bytedance.android.livesdkapi.depend.model.live.Room) = 
      (r2v27 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r2v36 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r2v36 com.bytedance.android.livesdkapi.depend.model.live.Room)
     binds: [B:78:0x0162, B:80:0x0166, B:82:0x016d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Context r39, com.ss.android.ugc.aweme.feed.param.FeedParam r40, com.ss.android.ugc.aweme.feed.model.Aweme r41, com.ss.android.ugc.aweme.profile.model.User r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.FeedLiveMobLegacy.LJFF(android.content.Context, com.ss.android.ugc.aweme.feed.param.FeedParam, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public static boolean LIZJ(String str) {
        if (str == null || str.length() == 0 || !TextUtils.equals("webcast_room", Uri.parse(str).getHost())) {
            return false;
        }
        return true;
    }

    public static HashMap LIZ(Room room) {
        HashMap map = new HashMap();
        if (room != null && room.withLinkMic && (room.liveTypeAudio || room.getLinkMicLayout() == 16)) {
            map.put("interact_function", "chat_room");
        }
        return map;
    }

    public static HashMap LIZIZ(Room room) {
        if (room == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        if (room.roomLayout == 1) {
            map.put("live_type", "game");
            return map;
        }
        if (room.liveTypeAudio) {
            map.put("live_type", "voice_live");
            return map;
        }
        if (room.isThirdParty) {
            map.put("live_type", "thirdparty");
            return map;
        }
        map.put("live_type", "video_live");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r13, com.ss.android.ugc.aweme.feed.param.FeedParam r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.FeedLiveMobLegacy.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):void");
    }

    public static void LJ(final Aweme aweme, final FeedParam feedParam, final Context context) {
        final User author;
        if (aweme == null || context == null || feedParam == null) {
            return;
        }
        if (!C21618419cJ.LIZ(aweme, feedParam) || (author = C21618419cJ.LJII(aweme, feedParam)) == null) {
            author = aweme.getAuthor();
            if (author == null) {
                return;
            }
        }
        if (!author.isLive() && !CommonAdDataBaseUtils.LJJLL(aweme)) {
            return;
        }
        if (((Boolean) FeedAvatarShowMobOpt.LIZ.getValue()).booleanValue()) {
            Task.call(new Callable() { // from class: X.03DH
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    try {
                        FeedLiveMobLegacy.LJFF(context, feedParam, aweme, author);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.FeedLiveMobLegacy$logFeedLiveShow$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        } else {
            LJFF(context, feedParam, aweme, author);
        }
        LJI(aweme, feedParam, true);
    }

    public static void LJI(final Aweme aweme, final FeedParam feedParam, boolean z) {
        if (((Boolean) LiveHeadPreloadSetting.LIZ.getValue()).booleanValue()) {
            if (!z) {
                ScheduledFuture<?> scheduledFuture = LIZ;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                LIZ = null;
                return;
            }
            Calendar calendar = Calendar.getInstance();
            C630990OiE.LIZ.getClass();
            calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
            Lazy lazy = LiveHeadPreloadDelaySetting.LIZIZ;
            int limitStartTime = ((LiveHeadPreloadConfig) lazy.getValue()).getLimitStartTime();
            int limitEndTime = ((LiveHeadPreloadConfig) lazy.getValue()).getLimitEndTime() + 1;
            int i = (calendar.get(11) * 60) + calendar.get(12);
            if ((limitStartTime <= i && i < limitEndTime) || (!((LiveHeadPreloadConfig) lazy.getValue()).getAdPredictEnable() && aweme.isAd())) {
                ScheduledFuture<?> scheduledFuture2 = LIZ;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                LIZ = null;
                return;
            }
            LIZ = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0Zuz
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:38:0x008d A[PHI: r0
                  0x008d: PHI (r0v62 java.lang.Object) = (r0v17 java.lang.Object), (r0v19 java.lang.Object), (r0v64 java.lang.Object) binds: [B:37:0x008b, B:32:0x0079, B:26:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 414
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC919180Zuz.run():void");
                }
            }, ((LiveHeadPreloadConfig) lazy.getValue()).getDelayTime(), TimeUnit.MILLISECONDS);
        }
    }
}
