package com.ss.android.ugc.aweme.feed.wormhole;

import X.C0ZV0;
import X.C0ZVQ;
import X.C13J7;
import X.C1EWD;
import X.C2037007rh;
import X.C630990OiE;
import X.C908520Zdn;
import X.C908550Zdq;
import X.C915890Zpg;
import X.InterfaceC904790ZUs;
import X.InterfaceC912590ZkM;
import X.InterfaceC912780Zkf;
import X.RunnableC908510Zdm;
import X.RunnableC908530Zdo;
import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PreviewWormholeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoTaskParams;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.VideoTagStruct;
import java.lang.ref.WeakReference;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class WormholePreview implements InterfaceC904790ZUs {
    public static final /* synthetic */ int LJJIL = 0;
    public AbsPlayerWidget LIZ;
    public int LIZIZ;
    public final TransmitHandler LIZJ;
    public C2037007rh LIZLLL;
    public C0ZV0 LJ;
    public PreviewWormholeConfig LJFF;
    public C908550Zdq LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public WeakReference<Aweme> LJIIJ;
    public final SimpleDateFormat LJIIJJI;
    public C908520Zdn LJIIL;
    public Long LJIILIIL;
    public Long LJIILJJIL;
    public Long LJIILL;
    public Long LJIILLIIL;
    public long LJIIZILJ;
    public WeakReference<AbsPlayerWidget> LJIJ;
    public WeakReference<Room> LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public Long LJIL;
    public int LJJ;
    public volatile Long LJJI;
    public volatile boolean LJJIFFI;
    public boolean LJJII;
    public Boolean LJJIII;
    public boolean LJJIIJ;
    public String LJJIIJZLJL;
    public int LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public final C0ZVQ LJJIJIIJI;
    public final RunnableC908530Zdo LJJIJIIJIL;
    public final RunnableC908510Zdm LJJIJIL;
    public final AObjectS160S0100000_22 LJJIJL;
    public final AObjectS160S0100000_22 LJJIJLIJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LiveIoDemandEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveIoDemandEvent[] $VALUES;
        public static final LiveIoDemandEvent ENTER_LIVE_FEED_TIGHT_EVENT;
        public static final LiveIoDemandEvent LIVE_ENTER_HEAD_INNER_TIGHT_EVENT;
        public static final LiveIoDemandEvent LIVE_ENTER_PREVIEW_INNER_TIGHT_EVENT;
        public static final LiveIoDemandEvent LIVE_FIRST_FRAME_ABUNDANT_EVENT;
        public static final LiveIoDemandEvent LIVE_LEAVE_TO_PREVIEW_ABUNDANT_EVENT;
        public static final LiveIoDemandEvent LIVE_LEAVE_TO_VIDEO_ABUNDANT_EVENT;
        public static final LiveIoDemandEvent LIVE_STUTTER_TIGHT_EVENT;
        public final int value;

        public static EnumEntries<LiveIoDemandEvent> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LiveIoDemandEvent[] values() {
            return (LiveIoDemandEvent[]) $VALUES.clone();
        }

        static {
            LiveIoDemandEvent liveIoDemandEvent = new LiveIoDemandEvent("ENTER_LIVE_FEED_TIGHT_EVENT", 0, 1);
            ENTER_LIVE_FEED_TIGHT_EVENT = liveIoDemandEvent;
            LiveIoDemandEvent liveIoDemandEvent2 = new LiveIoDemandEvent("LIVE_FIRST_FRAME_ABUNDANT_EVENT", 1, 2);
            LIVE_FIRST_FRAME_ABUNDANT_EVENT = liveIoDemandEvent2;
            LiveIoDemandEvent liveIoDemandEvent3 = new LiveIoDemandEvent("LIVE_STUTTER_TIGHT_EVENT", 2, 3);
            LIVE_STUTTER_TIGHT_EVENT = liveIoDemandEvent3;
            LiveIoDemandEvent liveIoDemandEvent4 = new LiveIoDemandEvent("LIVE_ENTER_HEAD_INNER_TIGHT_EVENT", 3, 4);
            LIVE_ENTER_HEAD_INNER_TIGHT_EVENT = liveIoDemandEvent4;
            LiveIoDemandEvent liveIoDemandEvent5 = new LiveIoDemandEvent("LIVE_ENTER_PREVIEW_INNER_TIGHT_EVENT", 4, 5);
            LIVE_ENTER_PREVIEW_INNER_TIGHT_EVENT = liveIoDemandEvent5;
            LiveIoDemandEvent liveIoDemandEvent6 = new LiveIoDemandEvent("LIVE_LEAVE_TO_PREVIEW_ABUNDANT_EVENT", 5, 6);
            LIVE_LEAVE_TO_PREVIEW_ABUNDANT_EVENT = liveIoDemandEvent6;
            LiveIoDemandEvent liveIoDemandEvent7 = new LiveIoDemandEvent("LIVE_LEAVE_TO_VIDEO_ABUNDANT_EVENT", 6, 7);
            LIVE_LEAVE_TO_VIDEO_ABUNDANT_EVENT = liveIoDemandEvent7;
            LiveIoDemandEvent[] liveIoDemandEventArr = {liveIoDemandEvent, liveIoDemandEvent2, liveIoDemandEvent3, liveIoDemandEvent4, liveIoDemandEvent5, liveIoDemandEvent6, liveIoDemandEvent7};
            $VALUES = liveIoDemandEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveIoDemandEventArr);
        }

        public static LiveIoDemandEvent valueOf(String str) {
            return (LiveIoDemandEvent) Enum.valueOf(LiveIoDemandEvent.class, str);
        }

        public LiveIoDemandEvent(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static long LJIIL() {
        C630990OiE.LIZ.getClass();
        return C630990OiE.LIZIZ + System.currentTimeMillis();
    }

    @Override // X.InterfaceC904790ZUs
    public final boolean isInWormhole() {
        if (this.LIZIZ == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (LJIILL().aiEnable && LJI().LJIILL()) {
            return true;
        }
        return false;
    }

    public final C908550Zdq LJI() {
        if (this.LJI == null) {
            this.LJI = (C908550Zdq) LJII(new C908550Zdq(), "live_ai_preview_wormhole_config");
        }
        C908550Zdq c908550Zdq = this.LJI;
        Intrinsics.checkNotNull(c908550Zdq);
        return c908550Zdq;
    }

    public final boolean LJIIJJI() {
        long jLongValue;
        long jLJIIL = LJIIL();
        Long l = this.LJJI;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLJIIL - jLongValue >= LJI().LJIIJ()) {
            return true;
        }
        return false;
    }

    public final PreviewWormholeConfig LJIILL() {
        if (this.LJFF == null) {
            this.LJFF = (PreviewWormholeConfig) LJII(new PreviewWormholeConfig(), "live_preview_wormhole_config");
        }
        PreviewWormholeConfig previewWormholeConfig = this.LJFF;
        Intrinsics.checkNotNull(previewWormholeConfig);
        return previewWormholeConfig;
    }

    public final void LJIL() {
        C2037007rh c2037007rh = this.LIZLLL;
        if (c2037007rh != null) {
            QArchLiveData<VideoTaskParams> qArchLiveData = c2037007rh.a;
            AbsPlayerWidget absPlayerWidget = this.LIZ;
            Intrinsics.checkNotNull(absPlayerWidget, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            qArchLiveData.observe(absPlayerWidget, this.LJJIJL);
        }
    }

    public static int LJIIIZ() {
        Calendar calendar = Calendar.getInstance();
        C630990OiE.LIZ.getClass();
        calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    @Override // X.InterfaceC904790ZUs
    public final void LIZ() {
        if (!LJIILL().mEnable) {
            return;
        }
        log("onEnterCurrentRoom");
        LJIJI();
        this.LIZIZ = 3;
        LJ();
        LJJ(LJIILL().enableRemoveFeatureListeneronEnterCurrentRoom);
        C2037007rh c2037007rh = this.LIZLLL;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJJIJLIJ);
        }
        LJJIFFI(true, null, null);
    }

    public final void LJ() {
        QmiHandler.removeCallbacks2(this.LIZJ, this.LJJIJIL);
        QmiHandler.removeCallbacks2(this.LIZJ, this.LJJIJIIJI);
        QmiHandler.removeCallbacks2(this.LIZJ, this.LJJIJIIJIL);
        C2037007rh c2037007rh = this.LIZLLL;
        if (c2037007rh != null) {
            c2037007rh.a.removeObserver(this.LJJIJL);
        }
    }

    public final boolean LJIILLIIL() {
        WeakReference<Aweme> weakReference;
        Aweme aweme;
        WeakReference<Aweme> weakReference2;
        Aweme aweme2;
        if (!LJIILL().mDisableAdStreamLimit || (weakReference = this.LJIIJ) == null || (aweme = weakReference.get()) == null || !aweme.isAd() || (weakReference2 = this.LJIIJ) == null || (aweme2 = weakReference2.get()) == null || AwemeRawAdExtensions.LIZIZ(aweme2) == null) {
            return false;
        }
        return true;
    }

    public final void LJJI() {
        Long l = this.LJIILL;
        if (l != null) {
            long jLongValue = l.longValue();
            this.LJIILLIIL = Long.valueOf(LJIIL());
            this.LJIIZILJ += Math.min(LJIIL() - jLongValue, LJIILIIL());
            this.LJIILIIL = 0L;
            this.LJIILL = null;
        }
    }

    public WormholePreview() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WormholePreview_<init>_mHandler");
        this.LIZJ = transmitHandler;
        this.LJII = 0L;
        this.LJIIIZ = -1;
        this.LJIIJJI = new SimpleDateFormat("HH:mm", Locale.CHINA);
        this.LJJIJIIJI = new C0ZVQ(this);
        this.LJJIJIIJIL = new RunnableC908530Zdo(this);
        this.LJJIJIL = new RunnableC908510Zdm(this);
        this.LJJIJL = new AObjectS160S0100000_22(this, 233);
        this.LJJIJLIJ = new AObjectS160S0100000_22(this, 234);
    }

    @Override // X.InterfaceC904790ZUs
    public final void LIZIZ() {
        if (!LJIILL().mEnable) {
            return;
        }
        log("onExitWormhole");
        LJ();
        LJJ(LJIILL().enableRemoveFeatureListenerOnExitWormhole);
        C2037007rh c2037007rh = this.LIZLLL;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJJIJLIJ);
        }
        if (this.LIZIZ == 2) {
            AbsPlayerWidget absPlayerWidget = this.LIZ;
            if (absPlayerWidget != null) {
                absPlayerWidget.Hi(false);
            }
            LJJI();
        }
        this.LIZIZ = 0;
        this.LIZ = null;
        this.LJ = null;
        this.LIZLLL = null;
        this.LJJIIZ = 0;
    }

    public final long LJIILIIL() {
        long jLongValue;
        Long l;
        LiveData factor$default;
        Long l2;
        PreviewWormholeConfig previewWormholeConfigLJIILL = LJIILL();
        if (LJIIZILJ()) {
            jLongValue = previewWormholeConfigLJIILL.mSurviveTimeInLimitTime;
            if (jLongValue < 0) {
                jLongValue = 5000;
            }
        } else {
            jLongValue = previewWormholeConfigLJIILL.mSurviveTime;
            if (jLongValue <= 0) {
                jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
        }
        Lazy lazy = ServiceCache.LIZ;
        IStrategyService iStrategyService = (IStrategyService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "preview_wormhole_duration", Long.valueOf(jLongValue), false, false, 12, null)) != null && (l2 = (Long) factor$default.getValue()) != null) {
            jLongValue = l2.longValue();
        }
        if (LIZLLL() && LJIIJ() && (l = this.LJIILIIL) != null) {
            return l.longValue();
        }
        return jLongValue;
    }

    public final int LJIILJJIL() {
        int iLIZIZ;
        LiveData factor$default;
        Integer num;
        if (!LIZLLL() || LJIIJ()) {
            iLIZIZ = LJIILL().mType;
        } else if (!LJIJ(null)) {
            iLIZIZ = LJI().LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        Lazy lazy = ServiceCache.LIZ;
        IStrategyService iStrategyService = (IStrategyService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "preview_wormhole_delay_type", Integer.valueOf(iLIZIZ), false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            return num.intValue();
        }
        return iLIZIZ;
    }

    public final boolean LJIIZILJ() {
        Integer num;
        LiveData factor$default;
        Lazy lazy = ServiceCache.LIZ;
        IStrategyService iStrategyService = (IStrategyService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "is_peak_time", -1, false, false, 12, null)) != null) {
            num = (Integer) factor$default.getValue();
        } else {
            num = null;
        }
        if (num != null) {
            if (num.intValue() == 1) {
                log("is in limit stream time by factor...");
                return true;
            }
            if (num.intValue() == 0) {
                log("is not in limit stream time by factor...");
                return false;
            }
        }
        if (LJIILL().mStreamLimitStartTime > 0 && LJIILL().mStreamLimitEndTime > 0) {
            int i = LJIILL().mStreamLimitStartTime;
            int i2 = LJIILL().mStreamLimitEndTime + 1;
            int iLJIIIZ = LJIIIZ();
            if (i <= iLJIIIZ && iLJIIIZ < i2) {
                log("is in limit stream time...");
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC904790ZUs
    public final void onDestroy() {
        log("onDestroy");
        LJ();
        LJJ(true);
        C2037007rh c2037007rh = this.LIZLLL;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJJIJLIJ);
        }
        if (this.LIZIZ == 2) {
            AbsPlayerWidget absPlayerWidget = this.LIZ;
            if (absPlayerWidget != null) {
                absPlayerWidget.Hi(false);
            }
            LJJI();
        }
        LJIJI();
        LJJIFFI(true, null, null);
        this.LIZIZ = 0;
        this.LJIIIZ = null;
        this.LJIIIIZZ = null;
        this.LJII = null;
        this.LJIIJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJJIIJZLJL = null;
        this.LIZ = null;
        this.LJ = null;
        this.LIZLLL = null;
        this.LJJIIZ = 0;
    }

    @Override // X.InterfaceC904790ZUs
    public final void LIZJ() {
        String str;
        String string;
        Integer numValueOf;
        Aweme aweme;
        Aweme aweme2;
        VHPreviewContext vHPreviewContextEh;
        LJJI();
        this.LJJIIZI = true;
        Pair[] pairArr = new Pair[9];
        AbsPlayerWidget absPlayerWidget = this.LIZ;
        if (absPlayerWidget == null || (vHPreviewContextEh = absPlayerWidget.Eh()) == null || (str = vHPreviewContextEh.f7905Y) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
        Long l = this.LJII;
        String str2 = "0";
        if (l == null || (string = l.toString()) == null) {
            string = "0";
        }
        pairArr[2] = TuplesKt.to("room_id", string);
        if (LIZLLL() && LJIIJ()) {
            str2 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_ai_predict", str2);
        pairArr[4] = TuplesKt.to("cur_minute_in_day", String.valueOf(LJIIIZ()));
        pairArr[5] = TuplesKt.to("wormhole_total_duration", String.valueOf(this.LJIIZILJ));
        pairArr[6] = TuplesKt.to("ad_live_preview_limit", String.valueOf(LJIILLIIL()));
        WeakReference<Aweme> weakReference = this.LJIIJ;
        Integer numValueOf2 = null;
        if (weakReference != null && (aweme2 = weakReference.get()) != null) {
            numValueOf = Integer.valueOf(aweme2.awemePosition);
        } else {
            numValueOf = null;
        }
        pairArr[7] = TuplesKt.to("position", String.valueOf(numValueOf));
        WeakReference<Aweme> weakReference2 = this.LJIIJ;
        if (weakReference2 != null && (aweme = weakReference2.get()) != null) {
            numValueOf2 = Integer.valueOf(aweme.getFeedFetchCount());
        }
        pairArr[8] = TuplesKt.to("feed_fetch_count", String.valueOf(numValueOf2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_wormhole_preview_reuse", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "logHitWormhole", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ() {
        /*
            r5 = this;
            java.lang.Boolean r1 = r5.LJJIII
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = 0
            if (r0 != 0) goto L78
            boolean r0 = r5.LJJIIJ
            r4 = 1
            if (r0 != 0) goto L1c
            X.0Zdq r0 = r5.LJI()
            java.lang.String r0 = r0.LJIIIIZZ()
            if (r0 != 0) goto L83
            r5.LJJIIJ = r4
        L1c:
            X.0Zdq r0 = r5.LJI()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L44
            X.0Zdq r0 = r5.LJI()
            java.util.List r1 = r0.LJIILJJIL()
            com.bytedance.livesdk.preview.widgets.AbsPlayerWidget r0 = r5.LIZ
            if (r0 == 0) goto L3c
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.f7905Y
            if (r0 != 0) goto L3e
        L3c:
            java.lang.String r0 = ""
        L3e:
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L81
        L44:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.proxy.service.ILiveSDKService> r0 = com.ss.android.ugc.aweme.proxy.service.ILiveSDKService.class
            X.0a5P r1 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZJ(r0, r3)
            com.ss.android.ugc.aweme.proxy.service.ILiveSDKService r1 = (com.ss.android.ugc.aweme.proxy.service.ILiveSDKService) r1
            java.lang.Class<com.bytedance.android.live.feature.api.IFeatureService> r0 = com.bytedance.android.live.feature.api.IFeatureService.class
            com.bytedance.android.live.base.IService r0 = r1.getService(r0)
            com.bytedance.android.live.feature.api.IFeatureService r0 = (com.bytedance.android.live.feature.api.IFeatureService) r0
            if (r0 == 0) goto L81
            X.0ZkM r2 = r0.getFeatureManager()
            if (r2 == 0) goto L81
            java.lang.String r1 = "ai_engine_ready"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.getFeature(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto L81
            boolean r0 = r5.LJJIIJ
            if (r0 == 0) goto L81
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r5.LJJIII = r0
        L78:
            java.lang.Boolean r0 = r5.LJJIII
            if (r0 == 0) goto L80
            boolean r3 = r0.booleanValue()
        L80:
            return r3
        L81:
            r4 = 0
            goto L72
        L83:
            java.lang.String r0 = "1128"
            com.bytedance.pitaya.api.IPitayaCore r2 = com.bytedance.pitaya.api.PitayaCoreFactory.getCore(r0)
            com.ss.android.ugc.aweme.feed.wormhole.WormholePreview$getPredictEnable$1 r1 = new com.ss.android.ugc.aweme.feed.wormhole.WormholePreview$getPredictEnable$1
            r1.<init>()
            java.lang.String r0 = "aweme_live_preview_wormhole_preload_predict"
            r2.queryPackage(r0, r1)
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJIIJ():boolean");
    }

    public final void LJIJI() {
        String str;
        AbsPlayerWidget absPlayerWidget;
        VHPreviewContext vHPreviewContextEh;
        long id;
        Object obj;
        Integer numValueOf;
        Aweme aweme;
        Aweme aweme2;
        Room room;
        VHPreviewContext vHPreviewContextEh2;
        if (!this.LJJIFFI) {
            return;
        }
        Pair[] pairArr = new Pair[11];
        AbsPlayerWidget absPlayerWidget2 = this.LIZ;
        if (absPlayerWidget2 == null || (vHPreviewContextEh2 = absPlayerWidget2.Eh()) == null || (str = vHPreviewContextEh2.f7905Y) == null) {
            WeakReference<AbsPlayerWidget> weakReference = this.LJIJ;
            if (weakReference != null && (absPlayerWidget = weakReference.get()) != null && (vHPreviewContextEh = absPlayerWidget.Eh()) != null) {
                str = vHPreviewContextEh.f7905Y;
            } else {
                str = "";
            }
        }
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
        WeakReference<Room> weakReference2 = this.LJIJI;
        if (weakReference2 != null && (room = weakReference2.get()) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(id));
        boolean zLIZLLL = LIZLLL();
        String str2 = ProfileManager.VERSION;
        if (!zLIZLLL || !LJIIJ()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_ai_predict", obj);
        pairArr[4] = TuplesKt.to("cur_minute_in_day", String.valueOf(LJIIIZ()));
        pairArr[5] = TuplesKt.to("video_id", String.valueOf(this.LJJIIJZLJL));
        pairArr[6] = TuplesKt.to("wormhole_total_duration", String.valueOf(this.LJIIZILJ));
        pairArr[7] = TuplesKt.to("ad_live_preview_limit", String.valueOf(LJIILLIIL()));
        boolean z = this.LJJIIZI;
        TransmitHandler transmitHandler = C915890Zpg.LIZ;
        if (!z) {
            str2 = "0";
        }
        pairArr[8] = TuplesKt.to("reuse", str2);
        WeakReference<Aweme> weakReference3 = this.LJIIJ;
        Integer numValueOf2 = null;
        if (weakReference3 != null && (aweme2 = weakReference3.get()) != null) {
            numValueOf = Integer.valueOf(aweme2.awemePosition);
        } else {
            numValueOf = null;
        }
        pairArr[9] = TuplesKt.to("position", String.valueOf(numValueOf));
        WeakReference<Aweme> weakReference4 = this.LJIIJ;
        if (weakReference4 != null && (aweme = weakReference4.get()) != null) {
            numValueOf2 = Integer.valueOf(aweme.getFeedFetchCount());
        }
        pairArr[10] = TuplesKt.to("feed_fetch_count", String.valueOf(numValueOf2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_wormhole_preview_stream_duration", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "logStreamWormholeDuration", "()V", "0");
        this.LJJIFFI = false;
        this.LJIIZILJ = 0L;
        this.LJJIIZI = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0134  */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJFF():void");
    }

    public final int LJIIIIZZ(String str) throws ParseException {
        try {
            Date date = this.LJIIJJI.parse(str);
            if (date != null) {
                return (date.getHours() * 60) + date.getMinutes();
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.wor10.wor11", "gmin4ofday", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public final void LJJ(boolean z) {
        InterfaceC912590ZkM featureManager;
        if (!z) {
            return;
        }
        Lazy lazy = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIIJ(this.LJIIL);
            featureManager.removeFeature("live_enter_preview_pre_room");
            this.LJIIL = null;
        }
    }

    @Override // X.InterfaceC904790ZUs
    public final void log(String msg) {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", stat: ");
        sb.append(this.LIZIZ);
        sb.append(", enterPreRoom: ");
        if (this.LJIL != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", enter_from: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", aweme_position: ");
        sb.append(this.LJIIIZ);
        sb.append(", room_id: ");
        sb.append(this.LJII);
        C1EWD.LIZJ(4, "LAI-WormholePreview", StringBuilderCache.release(sb));
    }

    public final void LJIJJ(boolean z) {
        String str;
        String string;
        VHPreviewContext vHPreviewContextEh;
        Pair[] pairArr = new Pair[6];
        AbsPlayerWidget absPlayerWidget = this.LIZ;
        if (absPlayerWidget == null || (vHPreviewContextEh = absPlayerWidget.Eh()) == null || (str = vHPreviewContextEh.f7905Y) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
        Long l = this.LJII;
        if (l == null || (string = l.toString()) == null) {
            string = "0";
        }
        pairArr[2] = TuplesKt.to("room_id", string);
        pairArr[3] = TuplesKt.to("demand_level", String.valueOf(C13J7.LIZ().LJJLIIIJLJLI(IVideoPreloadManager.IODemandType.Default)));
        pairArr[4] = TuplesKt.to("check_count", String.valueOf(this.LJJIIZ));
        pairArr[5] = TuplesKt.to("is_hit_limit", String.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vod_io_demand_level", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "com.ss.android.ugc.aweme.feed.wormhole.WormholePreview", "logVodIoDemandLevel", "(Z)V", "0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0115, code lost:
    
        if (r1.contains(r11) == false) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(com.bytedance.livesdk.preview.widgets.AbsPlayerWidget r13) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJIJ(com.bytedance.livesdk.preview.widgets.AbsPlayerWidget):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[PHI: r0
      0x0016: PHI (r0v3 java.lang.Object) = (r0v2 java.lang.Object), (r0v8 java.lang.Object) binds: [B:12:0x0021, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJII(java.lang.Object r1, java.lang.String r2) {
        /*
            boolean r0 = X.C903890ZRg.LIZ
            if (r0 == 0) goto L17
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r0 = (X.InterfaceC925600a5L) r0
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 == 0) goto L24
        L16:
            return r0
        L17:
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r1)
            if (r0 != 0) goto L16
            return r1
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJII(java.lang.Object, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(final java.lang.Object r7, final boolean r8) {
        /*
            r6 = this;
            r3 = 0
            boolean r0 = r6.LJIJ(r3)
            if (r0 == 0) goto L8
            return
        L8:
            java.lang.ref.WeakReference<com.bytedance.livesdk.preview.widgets.AbsPlayerWidget> r0 = r6.LJIJ
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r0.get()
            com.bytedance.livesdk.preview.base.VHWidget r0 = (com.bytedance.livesdk.preview.base.VHWidget) r0
            if (r0 == 0) goto Lbf
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.f7905Y
        L1c:
            java.lang.String r5 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            r2 = 0
            if (r0 != 0) goto Lbd
            java.lang.ref.WeakReference<com.bytedance.livesdk.preview.widgets.AbsPlayerWidget> r0 = r6.LJIJ
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r0.get()
            com.bytedance.livesdk.preview.base.VHWidget r0 = (com.bytedance.livesdk.preview.base.VHWidget) r0
            if (r0 == 0) goto Lba
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            if (r0 == 0) goto Lba
            java.lang.String r1 = r0.f7905Y
        L39:
            java.lang.String r0 = "ad_link"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lbd
            java.lang.ref.WeakReference<com.bytedance.livesdk.preview.widgets.AbsPlayerWidget> r0 = r6.LJIJ
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r0.get()
            com.bytedance.livesdk.preview.base.VHWidget r0 = (com.bytedance.livesdk.preview.base.VHWidget) r0
            if (r0 == 0) goto Lb8
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            if (r0 == 0) goto Lb8
            java.lang.String r1 = r0.f7905Y
        L55:
            java.lang.String r0 = "ad_feedslive"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lbd
            r4 = 0
        L5e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.proxy.service.ILiveSDKService> r0 = com.ss.android.ugc.aweme.proxy.service.ILiveSDKService.class
            X.0a5P r1 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZJ(r0, r2)
            com.ss.android.ugc.aweme.proxy.service.ILiveSDKService r1 = (com.ss.android.ugc.aweme.proxy.service.ILiveSDKService) r1
            java.lang.Class<com.bytedance.android.live.feature.api.IFeatureService> r0 = com.bytedance.android.live.feature.api.IFeatureService.class
            com.bytedance.android.live.base.IService r0 = r1.getService(r0)
            com.bytedance.android.live.feature.api.IFeatureService r0 = (com.bytedance.android.live.feature.api.IFeatureService) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L85
            X.0ZkM r1 = r0.getFeatureManager()
            if (r1 == 0) goto L85
            java.lang.String r0 = "cur_enter_from_merge"
            java.lang.Object r0 = r1.getFeature(r0, r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L85
            r2 = r0
        L85:
            boolean r1 = android.text.TextUtils.equals(r2, r5)
            java.lang.ref.WeakReference<com.bytedance.livesdk.preview.widgets.AbsPlayerWidget> r0 = r6.LJIJ
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r0.get()
            com.bytedance.livesdk.preview.base.VHWidget r0 = (com.bytedance.livesdk.preview.base.VHWidget) r0
            if (r0 == 0) goto L9d
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r0.Eh()
            if (r0 == 0) goto L9d
            java.lang.String r3 = r0.f7905Y
        L9d:
            boolean r0 = android.text.TextUtils.equals(r2, r3)
            if (r1 == 0) goto La5
            if (r4 != 0) goto La7
        La5:
            if (r0 == 0) goto Lb7
        La7:
            boolean r0 = r6.LJIIJJI()
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r6.LIZJ
            X.0ZdH r0 = new X.0ZdH
            r0.<init>()
            r1.post(r0)
        Lb7:
            return
        Lb8:
            r1 = r3
            goto L55
        Lba:
            r1 = r3
            goto L39
        Lbd:
            r4 = 1
            goto L5e
        Lbf:
            r0 = r3
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJJIII(java.lang.Object, boolean):void");
    }

    public final void LJJII(Object obj, boolean z) throws JSONException {
        String str;
        long jLongValue;
        String aid;
        List<VideoTagStruct> list;
        Integer numValueOf;
        Long l;
        Integer numValueOf2;
        String str2;
        QArchLiveData<VideoTaskParams> qArchLiveData;
        VideoTaskParams value;
        Aweme awemeLIZ;
        QArchLiveData<VideoTaskParams> qArchLiveData2;
        VideoTaskParams value2;
        Aweme awemeLIZ2;
        QArchLiveData<VideoTaskParams> qArchLiveData3;
        VideoTaskParams value3;
        Aweme awemeLIZ3;
        Video video;
        QArchLiveData<VideoTaskParams> qArchLiveData4;
        VideoTaskParams value4;
        Aweme awemeLIZ4;
        QArchLiveData<VideoTaskParams> qArchLiveData5;
        VideoTaskParams value5;
        Aweme awemeLIZ5;
        QArchLiveData<VideoTaskParams> qArchLiveData6;
        VideoTaskParams value6;
        Aweme awemeLIZ6;
        QArchLiveData<VideoTaskParams> qArchLiveData7;
        VideoTaskParams value7;
        Aweme awemeLIZ7;
        VHPreviewContext vHPreviewContextEh;
        if (LIZLLL() && LJIIJ() && LJIIJJI() && this.LIZ != null) {
            this.LJJI = Long.valueOf(LJIIL());
            Lazy lazy = ServiceCache.LIZ;
            IAiService iAiService = (IAiService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAiService.class);
            if (iAiService != null) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectPutOpt = jSONObject.putOpt("business_name", "aweme_live_preview_wormhole_preload_predict").putOpt("cur_time", Long.valueOf(LJIIL()));
                AbsPlayerWidget absPlayerWidget = this.LIZ;
                if (absPlayerWidget == null || (vHPreviewContextEh = absPlayerWidget.Eh()) == null || (str = vHPreviewContextEh.f7905Y) == null) {
                    str = "";
                }
                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("enter_from_merge", str).putOpt("is_fragment_visiable", Boolean.valueOf(this.LJIJJLI)).putOpt("predict_count", Integer.valueOf(this.LJJ)).putOpt("enter_pre_room_time", this.LJIL).putOpt("back_from_exit_wormhole", Boolean.valueOf(this.LJIJJ));
                Long l2 = this.LJII;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("room_id", Long.valueOf(jLongValue));
                C2037007rh c2037007rh = this.LIZLLL;
                Map<Integer, Float> scoreInfos = null;
                if (c2037007rh != null && (qArchLiveData7 = c2037007rh.a) != null && (value7 = qArchLiveData7.getValue()) != null && (awemeLIZ7 = value7.LIZ()) != null) {
                    aid = awemeLIZ7.getAid();
                } else {
                    aid = null;
                }
                JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("cur_aweme_id", aid);
                C2037007rh c2037007rh2 = this.LIZLLL;
                if (c2037007rh2 != null && (qArchLiveData6 = c2037007rh2.a) != null && (value6 = qArchLiveData6.getValue()) != null && (awemeLIZ6 = value6.LIZ()) != null) {
                    list = awemeLIZ6.videoTag;
                } else {
                    list = null;
                }
                JSONObject jSONObjectPutOpt5 = jSONObjectPutOpt4.putOpt("cur_aweme_video_tag", list);
                C2037007rh c2037007rh3 = this.LIZLLL;
                if (c2037007rh3 != null && (qArchLiveData5 = c2037007rh3.a) != null && (value5 = qArchLiveData5.getValue()) != null && (awemeLIZ5 = value5.LIZ()) != null) {
                    numValueOf = Integer.valueOf(awemeLIZ5.getAwemeType());
                } else {
                    numValueOf = null;
                }
                JSONObject jSONObjectPutOpt6 = jSONObjectPutOpt5.putOpt("cur_aweme_item_type", numValueOf);
                C2037007rh c2037007rh4 = this.LIZLLL;
                if (c2037007rh4 != null && (qArchLiveData4 = c2037007rh4.a) != null && (value4 = qArchLiveData4.getValue()) != null && (awemeLIZ4 = value4.LIZ()) != null) {
                    l = awemeLIZ4.authorUserId;
                } else {
                    l = null;
                }
                JSONObject jSONObjectPutOpt7 = jSONObjectPutOpt6.putOpt("cur_aweme_item_author_id", l);
                C2037007rh c2037007rh5 = this.LIZLLL;
                if (c2037007rh5 != null && (qArchLiveData3 = c2037007rh5.a) != null && (value3 = qArchLiveData3.getValue()) != null && (awemeLIZ3 = value3.LIZ()) != null && (video = awemeLIZ3.getVideo()) != null) {
                    numValueOf2 = Integer.valueOf(video.getDuration());
                } else {
                    numValueOf2 = null;
                }
                JSONObject jSONObjectPutOpt8 = jSONObjectPutOpt7.putOpt("cur_aweme_item_video_duration", numValueOf2);
                C2037007rh c2037007rh6 = this.LIZLLL;
                if (c2037007rh6 != null && (qArchLiveData2 = c2037007rh6.a) != null && (value2 = qArchLiveData2.getValue()) != null && (awemeLIZ2 = value2.LIZ()) != null) {
                    str2 = awemeLIZ2.itemPitayaParam;
                } else {
                    str2 = null;
                }
                JSONObject jSONObjectPutOpt9 = jSONObjectPutOpt8.putOpt("cur_aweme_item_pitaya_param", str2);
                C2037007rh c2037007rh7 = this.LIZLLL;
                if (c2037007rh7 != null && (qArchLiveData = c2037007rh7.a) != null && (value = qArchLiveData.getValue()) != null && (awemeLIZ = value.LIZ()) != null) {
                    scoreInfos = awemeLIZ.getScoreInfos();
                }
                jSONObjectPutOpt9.putOpt("cur_aweme_item_score_info", scoreInfos).putOpt("wormhole_state", Integer.valueOf(this.LIZIZ)).putOpt("wormhole_total_duration", Long.valueOf(this.LJIIZILJ)).putOpt("recent_start_wormhole_time", this.LJIILL).putOpt("recent_end_wormhole_time", this.LJIILLIIL).putOpt("run_by_event", Boolean.valueOf(z)).putOpt("run_event_params", obj).putOpt("ad_live_preview_limit", Boolean.valueOf(LJIILLIIL())).putOpt("weak_room", this.LJIJI);
                iAiService.triggerPreviewWormholePreloadPredict(jSONObject);
            }
            long jLJII = LJI().LJII();
            if (this.LJJ == 0 && jLJII > 0 && !LJIIZILJ()) {
                this.LJJII = true;
                this.LIZJ.postDelayed(this.LJJIJIL, jLJII);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.0Zdn, X.0Zkf] */
    public final boolean LJJIFFI(boolean z, AbsPlayerWidget absPlayerWidget, Room room) {
        QArchLiveData<VideoTaskParams> qArchLiveData;
        VideoTaskParams value;
        Aweme awemeLIZ;
        InterfaceC912590ZkM featureManager;
        QArchLiveData<VideoTaskParams> qArchLiveData2;
        VideoTaskParams value2;
        Aweme awemeLIZ2;
        String aid = null;
        if (LIZLLL() && LJIIJ()) {
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null) {
                featureManager = iFeatureService.getFeatureManager();
            } else {
                featureManager = 0;
            }
            if (!z) {
                if (this.LJIIL == null) {
                    this.LJIIZILJ = 0L;
                    this.LJIJJLI = true;
                    this.LJIL = Long.valueOf(LJIIL());
                    this.LJIJ = new WeakReference<>(absPlayerWidget);
                    this.LJIJI = new WeakReference<>(room);
                    C2037007rh c2037007rh = this.LIZLLL;
                    if (c2037007rh != null && (qArchLiveData2 = c2037007rh.a) != null && (value2 = qArchLiveData2.getValue()) != null && (awemeLIZ2 = value2.LIZ()) != null) {
                        aid = awemeLIZ2.getAid();
                    }
                    this.LJJIIJZLJL = aid;
                    this.LJJ = 0;
                    ?? r5 = new InterfaceC912780Zkf() { // from class: X.0Zdn
                        @Override // X.InterfaceC912780Zkf
                        public final void LIZJ(Object obj, String name) {
                            JSONObject jSONObject;
                            VHPreviewContext vHPreviewContextEh;
                            Intrinsics.checkNotNullParameter(name, "name");
                            int iHashCode = name.hashCode();
                            if (iHashCode != -2137258960) {
                                String str = null;
                                if (iHashCode != -1824946340) {
                                    if (iHashCode == -789637586 && name.equals("preview_wormhole_preload_predict_result")) {
                                        if (obj instanceof JSONObject) {
                                            jSONObject = (JSONObject) obj;
                                            if (jSONObject != null && jSONObject.optBoolean("predict_value")) {
                                                Long l = this.a.LJII;
                                                long jOptLong = jSONObject.optLong("room_id");
                                                if (l != null && l.longValue() == jOptLong) {
                                                    AbsPlayerWidget absPlayerWidget2 = this.a.LIZ;
                                                    if (absPlayerWidget2 != null && (vHPreviewContextEh = absPlayerWidget2.Eh()) != null) {
                                                        str = vHPreviewContextEh.f7905Y;
                                                    }
                                                    if (TextUtils.equals(str, jSONObject.optString("enter_from_merge"))) {
                                                        WormholePreview wormholePreview = this.a;
                                                        QmiHandler.removeCallbacks2(wormholePreview.LIZJ, wormholePreview.LJJIJIL);
                                                        WormholePreview wormholePreview2 = this.a;
                                                        wormholePreview2.LJJII = true;
                                                        wormholePreview2.LJIILIIL = Long.valueOf(jSONObject.optLong("duration"));
                                                        this.a.LJIILJJIL = Long.valueOf(jSONObject.optLong("duration"));
                                                        long jOptLong2 = jSONObject.optLong("start_time");
                                                        WormholePreview wormholePreview3 = this.a;
                                                        wormholePreview3.LIZJ.postDelayed(wormholePreview3.LJJIJIL, jOptLong2);
                                                        long jOptLong3 = jSONObject.optLong("next_predict_time");
                                                        if (jOptLong3 > jOptLong2) {
                                                            WormholePreview wormholePreview4 = this.a;
                                                            wormholePreview4.LIZJ.postDelayed(wormholePreview4.LJJIJIL, jOptLong3);
                                                        }
                                                    }
                                                }
                                            }
                                            WormholePreview wormholePreview5 = this.a;
                                            wormholePreview5.LJJ++;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("predict_result: ");
                                            sb.append(jSONObject);
                                            sb.append(", mPredictValue: ");
                                            sb.append(this.a.LJJII);
                                            wormholePreview5.log(StringBuilderCache.release(sb));
                                            return;
                                        }
                                        jSONObject = null;
                                        WormholePreview wormholePreview6 = this.a;
                                        wormholePreview6.LJJII = false;
                                        QmiHandler.removeCallbacks2(wormholePreview6.LIZJ, wormholePreview6.LJJIJIL);
                                        WormholePreview wormholePreview52 = this.a;
                                        wormholePreview52.LJJ++;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("predict_result: ");
                                        sb2.append(jSONObject);
                                        sb2.append(", mPredictValue: ");
                                        sb2.append(this.a.LJJII);
                                        wormholePreview52.log(StringBuilderCache.release(sb2));
                                        return;
                                    }
                                    return;
                                }
                                if (!name.equals("next_wormhole_predict_start")) {
                                    return;
                                }
                                this.a.LJJIII(null, false);
                                return;
                            }
                            if (!name.equals("event_trigger_preview_wormhole_predict")) {
                                return;
                            }
                            this.a.LJJIII(obj, true);
                        }
                    };
                    this.LJIIL = r5;
                    if (featureManager != 0) {
                        featureManager.LJIILLIIL(r5, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"preview_wormhole_preload_predict_result", "event_trigger_preview_wormhole_predict", "next_wormhole_predict_start"}));
                        featureManager.LJIILL("live_enter_preview_pre_room", Boolean.TRUE, FeatureType.DYNAMIC);
                    }
                }
                return true;
            }
            this.LJJII = false;
            this.LJIILJJIL = null;
            this.LJIJJLI = false;
            this.LJIL = null;
            this.LJIJJ = false;
            this.LJJI = null;
            this.LJIIZILJ = 0L;
            this.LJJ = 0;
            return true;
        }
        if (!z) {
            this.LJIIZILJ = 0L;
            this.LJIJ = new WeakReference<>(absPlayerWidget);
            this.LJIJI = new WeakReference<>(room);
            C2037007rh c2037007rh2 = this.LIZLLL;
            if (c2037007rh2 != null && (qArchLiveData = c2037007rh2.a) != null && (value = qArchLiveData.getValue()) != null && (awemeLIZ = value.LIZ()) != null) {
                aid = awemeLIZ.getAid();
            }
            this.LJJIIJZLJL = aid;
            this.LJIL = Long.valueOf(LJIIL());
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x02fe, code lost:
    
        if (X.C407430FrW.LIZ(r7) == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x032d, code lost:
    
        if (X.C407430FrW.LIZ(r7) != null) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(com.bytedance.android.livesdkapi.depend.model.live.Room r23, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget r24, com.ss.android.ugc.aweme.feed.model.Aweme r25) {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.wormhole.WormholePreview.LJIJJLI(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
