package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component;

import X.C0OQC;
import X.C19871112iA;
import X.C1G9Z;
import X.C622230OLy;
import X.C624290OTw;
import X.C624320OTz;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class KMPAuctionHeaderV2ViewManager extends BaseSlcContentViewManager<AuctionHotAtmosphereView> {
    public AtmosphereHelper H4;

    public static final class AtmosphereHelper {
        public final String LIZ;
        public final String LIZIZ;
        public final AuctionHotAtmosphereView LIZJ;
        public final AbsBaseParams LIZLLL;
        public boolean LJ;
        public ECAuctionAtmosphere LJFF;
        public volatile boolean LJI;
        public Runnable LJII;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CountState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CountState[] $VALUES;
            public static final CountState FINISHED;
            public static final CountState IN_PROGRESS;
            public static final CountState NOT_START;

            public static EnumEntries<CountState> getEntries() {
                return $ENTRIES;
            }

            public static CountState[] values() {
                return (CountState[]) $VALUES.clone();
            }

            static {
                CountState countState = new CountState("NOT_START", 0);
                NOT_START = countState;
                CountState countState2 = new CountState("IN_PROGRESS", 1);
                IN_PROGRESS = countState2;
                CountState countState3 = new CountState("FINISHED", 2);
                FINISHED = countState3;
                CountState[] countStateArr = {countState, countState2, countState3};
                $VALUES = countStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(countStateArr);
            }

            public static CountState valueOf(String str) {
                return (CountState) Enum.valueOf(CountState.class, str);
            }

            public CountState(String str, int i) {
            }
        }

        public final void LIZJ(ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere) {
            if (C624290OTw.LIZ(Long.valueOf(eCAuctionDigitalAtmosphere.getFrequencyCount()), this.LIZ, this.LIZIZ, eCAuctionDigitalAtmosphere.getFrequencyKey(), false)) {
                ECAuctionAtmosphereData data = eCAuctionDigitalAtmosphere.getData();
                if (data != null) {
                    ECAuctionAtmosphereData.Companion.getClass();
                    ECHotAtmosphere eCHotAtmosphereLIZ = C1G9Z.LIZ(data, null);
                    eCHotAtmosphereLIZ.auctionType = "digital";
                    LIZ(eCHotAtmosphereLIZ, "digital");
                    this.LJI = true;
                    this.LJ = false;
                    Runnable runnable = new Runnable() { // from class: X.0OU4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJI = false;
                        }
                    };
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
                    transmitHandler.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
                    Runnable runnable2 = this.LJII;
                    if (runnable2 != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, runnable2);
                    }
                    this.LJII = runnable;
                    return;
                }
                return;
            }
            if (this.LJ) {
                return;
            }
            this.LIZJ.setVisibility(4);
        }

        public final void LIZIZ(ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere) {
            Pair pair;
            ECLogService eCLogService = ECLogService.INSTANCE;
            ECLogService.ECLogger eCLoggerTag = eCLogService.tag("AuctionV2");
            StringBuilder sb = new StringBuilder("count down startTime convert to local: ");
            long startTime = eCAuctionCountdownAtmosphere.getStartTime();
            ECTimeUtil eCTimeUtil = ECTimeUtil.INSTANCE;
            sb.append(eCTimeUtil.convertServerToLocalTimeSinceBoot(startTime * 1000));
            sb.append(", systemclock: ");
            sb.append(SystemClock.elapsedRealtime());
            eCLoggerTag.d(sb.toString());
            if (!this.LJI) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long jConvertServerToLocalTimeSinceBoot = eCTimeUtil.convertServerToLocalTimeSinceBoot(eCAuctionCountdownAtmosphere.getStartTime() * 1000);
                long jConvertServerToLocalTimeSinceBoot2 = eCTimeUtil.convertServerToLocalTimeSinceBoot(eCAuctionCountdownAtmosphere.getEndTime() * 1000);
                long j = (jConvertServerToLocalTimeSinceBoot2 - jElapsedRealtime) / 1000;
                if (jElapsedRealtime < jConvertServerToLocalTimeSinceBoot) {
                    pair = new Pair(CountState.NOT_START, 0L);
                } else if (jElapsedRealtime <= jConvertServerToLocalTimeSinceBoot2) {
                    if (j <= 0) {
                        pair = new Pair(CountState.FINISHED, 0L);
                    } else {
                        pair = new Pair(CountState.IN_PROGRESS, Long.valueOf(j));
                    }
                } else if (jElapsedRealtime > jConvertServerToLocalTimeSinceBoot2) {
                    pair = new Pair(CountState.FINISHED, 0L);
                } else {
                    pair = new Pair(CountState.NOT_START, 0L);
                }
                CountState countState = (CountState) pair.getFirst();
                long jLongValue = ((Number) pair.getSecond()).longValue();
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("AuctionV2");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("only countDownAtmosphere, countDownState=");
                sb2.append(countState);
                sb2.append(", remainSecond=");
                sb2.append(jLongValue);
                eCLoggerTag2.i(StringBuilderCache.release(sb2));
                int i = C624320OTz.LIZ[countState.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        ECAuctionAtmosphereData data = eCAuctionCountdownAtmosphere.getData();
                        if (data != null) {
                            C1G9Z c1g9z = ECAuctionAtmosphereData.Companion;
                            String strValueOf = String.valueOf(jLongValue);
                            c1g9z.getClass();
                            ECHotAtmosphere eCHotAtmosphereLIZ = C1G9Z.LIZ(data, strValueOf);
                            this.LJ = true;
                            eCHotAtmosphereLIZ.auctionType = "count_down";
                            eCHotAtmosphereLIZ.afterTextIconResId = R.drawable.__res_0x7f08189b;
                            LIZ(eCHotAtmosphereLIZ, "count_down");
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!this.LJ) {
                    return;
                }
                this.LJ = false;
                this.LIZJ.setVisibility(4);
            }
        }

        public final void LIZ(ECHotAtmosphere eCHotAtmosphere, String str) {
            if (this.LIZJ.getVisibility() == 4) {
                AuctionHotAtmosphereView auctionHotAtmosphereView = this.LIZJ;
                auctionHotAtmosphereView.setAlpha(0.0f);
                auctionHotAtmosphereView.setVisibility(0);
                auctionHotAtmosphereView.animate().cancel();
                ViewPropertyAnimator viewPropertyAnimatorAlpha = auctionHotAtmosphereView.animate().alpha(1.0f);
                viewPropertyAnimatorAlpha.setDuration(160L);
                viewPropertyAnimatorAlpha.start();
            }
            this.LIZJ.LJIIIZ(eCHotAtmosphere, true, false);
            C622230OLy c622230OLy = new C622230OLy("livesdk_show_auction_hot_sale", this.LIZLLL);
            c622230OLy.LIZJ("ecom_entrance_form", C0OQC.LIZIZ.getValue());
            c622230OLy.LIZJ("atmosphere_type", str);
            c622230OLy.LJII("c2627.d4434");
        }

        public AtmosphereHelper(String str, String str2, AuctionHotAtmosphereView atmosphereView, AbsBaseParams absParam) {
            Intrinsics.checkNotNullParameter(atmosphereView, "atmosphereView");
            Intrinsics.checkNotNullParameter(absParam, "absParam");
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = atmosphereView;
            this.LIZLLL = absParam;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMPAuctionHeaderV2ViewManager(SlcTemplateContext templateContext) {
        super(templateContext);
        Intrinsics.checkNotNullParameter(templateContext, "templateContext");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
    public final View onCreateContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AuctionHotAtmosphereView auctionHotAtmosphereView = new AuctionHotAtmosphereView(context, null);
        auctionHotAtmosphereView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(auctionHotAtmosphereView, new ViewGroup.LayoutParams(-1, -1));
        auctionHotAtmosphereView.LJFF(true);
        return auctionHotAtmosphereView;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        ECAuctionAtmosphere eCAuctionAtmosphere;
        AtmosphereHelper atmosphereHelper;
        Intrinsics.checkNotNullParameter(props, "props");
        Object obj = props.get("model");
        if (obj != null) {
            try {
                Gson gson = C19871112iA.LIZ;
                eCAuctionAtmosphere = (ECAuctionAtmosphere) gson.fromJson(gson.toJson(obj), ECAuctionAtmosphere.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.KMPAuctionHeaderV2ViewManager", "getAuctionAtmosphere", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            eCAuctionAtmosphere = null;
        }
        if (UtilityKotlinExtentionsKt.LIZLLL(eCAuctionAtmosphere, getContentView(), new ALambdaS951S0100000_14(this, 19)) == null && (atmosphereHelper = this.H4) != null) {
            atmosphereHelper.LIZJ.setVisibility(4);
        }
    }
}
