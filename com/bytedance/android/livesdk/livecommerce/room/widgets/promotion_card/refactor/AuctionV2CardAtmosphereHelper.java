package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor;

import X.C0OQC;
import X.C0OU0;
import X.C1G9Z;
import X.C622230OLy;
import X.C624290OTw;
import android.os.SystemClock;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AuctionV2CardAtmosphereHelper implements TickListener {
    public final String a;
    public final String b;
    public final AuctionHotAtmosphereView c;
    public AbsBaseParams d;
    public ECAuctionAtmosphere e;
    public boolean f;
    public volatile boolean g;
    public Runnable h;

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

    public final void LIZIZ(ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere) {
        ECAuctionAtmosphereData data;
        if (C624290OTw.LIZ(Long.valueOf(eCAuctionDigitalAtmosphere.getFrequencyCount()), this.a, this.b, eCAuctionDigitalAtmosphere.getFrequencyKey(), false) && (data = eCAuctionDigitalAtmosphere.getData()) != null) {
            ECAuctionAtmosphereData.Companion.getClass();
            ECHotAtmosphere eCHotAtmosphereLIZ = C1G9Z.LIZ(data, null);
            eCHotAtmosphereLIZ.auctionType = "digital";
            LIZ(eCHotAtmosphereLIZ, "digital");
            this.g = true;
            this.f = false;
            Runnable runnable = new Runnable() { // from class: X.0OU5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g = false;
                }
            };
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
            transmitHandler.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
            Runnable runnable2 = this.h;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(transmitHandler, runnable2);
            }
            this.h = runnable;
        }
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) {
        ECAuctionCountdownAtmosphere countDown;
        Pair pair;
        long jConvertServerToLocalTimeSinceBoot;
        ECAuctionCountdownAtmosphere countDown2;
        ECAuctionCountdownAtmosphere countDown3;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("AuctionV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auction atmosphere on tick ");
        sb.append(j);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECAuctionAtmosphere eCAuctionAtmosphere = this.e;
        Long lValueOf = null;
        if (eCAuctionAtmosphere != null) {
            countDown = eCAuctionAtmosphere.getCountDown();
        } else {
            countDown = null;
        }
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("AuctionV2");
        StringBuilder sb2 = new StringBuilder("count down startTime convert to local: ");
        if (countDown != null) {
            lValueOf = Long.valueOf(ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(countDown.getStartTime() * 1000));
        }
        sb2.append(lValueOf);
        sb2.append(", systemclock: ");
        sb2.append(SystemClock.elapsedRealtime());
        eCLoggerTag2.d(sb2.toString());
        if (countDown != null && (!this.g)) {
            ECAuctionAtmosphere eCAuctionAtmosphere2 = this.e;
            long jConvertServerToLocalTimeSinceBoot2 = 0;
            if (eCAuctionAtmosphere2 != null && eCAuctionAtmosphere2.getCountDown() != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ECAuctionAtmosphere eCAuctionAtmosphere3 = this.e;
                if (eCAuctionAtmosphere3 != null && (countDown3 = eCAuctionAtmosphere3.getCountDown()) != null) {
                    jConvertServerToLocalTimeSinceBoot = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(countDown3.getStartTime() * 1000);
                } else {
                    jConvertServerToLocalTimeSinceBoot = 0;
                }
                ECAuctionAtmosphere eCAuctionAtmosphere4 = this.e;
                if (eCAuctionAtmosphere4 != null && (countDown2 = eCAuctionAtmosphere4.getCountDown()) != null) {
                    jConvertServerToLocalTimeSinceBoot2 = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(countDown2.getEndTime() * 1000);
                }
                long j2 = (jConvertServerToLocalTimeSinceBoot2 - jElapsedRealtime) / 1000;
                if (jElapsedRealtime < jConvertServerToLocalTimeSinceBoot) {
                    pair = new Pair(CountState.NOT_START, 0L);
                } else if (jElapsedRealtime <= jConvertServerToLocalTimeSinceBoot2) {
                    if (j2 <= 0) {
                        pair = new Pair(CountState.FINISHED, 0L);
                    } else {
                        pair = new Pair(CountState.IN_PROGRESS, Long.valueOf(j2));
                    }
                } else if (jElapsedRealtime > jConvertServerToLocalTimeSinceBoot2) {
                    pair = new Pair(CountState.FINISHED, 0L);
                } else {
                    pair = new Pair(CountState.NOT_START, 0L);
                }
            } else {
                pair = new Pair(CountState.NOT_START, 0L);
            }
            CountState countState = (CountState) pair.getFirst();
            long jLongValue = ((Number) pair.getSecond()).longValue();
            ECLogService.ECLogger eCLoggerTag3 = eCLogService.tag("AuctionV2");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("only countDownAtmosphere, countDownState=");
            sb3.append(countState);
            sb3.append(", remainSecond=");
            sb3.append(jLongValue);
            eCLoggerTag3.i(StringBuilderCache.release(sb3));
            int i = C0OU0.LIZ[countState.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    ECAuctionAtmosphereData data = countDown.getData();
                    if (data != null) {
                        C1G9Z c1g9z = ECAuctionAtmosphereData.Companion;
                        String strValueOf = String.valueOf(jLongValue);
                        c1g9z.getClass();
                        ECHotAtmosphere eCHotAtmosphereLIZ = C1G9Z.LIZ(data, strValueOf);
                        this.f = true;
                        eCHotAtmosphereLIZ.auctionType = "count_down";
                        eCHotAtmosphereLIZ.afterTextIconResId = R.drawable.__res_0x7f08189b;
                        LIZ(eCHotAtmosphereLIZ, "count_down");
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (this.f) {
                this.c.setVisibility(4);
                this.f = false;
                return true;
            }
        }
        return true;
    }

    public final void LIZ(ECHotAtmosphere eCHotAtmosphere, String str) {
        if (this.c.getVisibility() != 0) {
            this.c.setVisibility(0);
            this.c.LJFF(true);
            AuctionHotAtmosphereView auctionHotAtmosphereView = this.c;
            auctionHotAtmosphereView.setAlpha(0.0f);
            auctionHotAtmosphereView.setVisibility(0);
            auctionHotAtmosphereView.animate().cancel();
            ViewPropertyAnimator viewPropertyAnimatorAlpha = auctionHotAtmosphereView.animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(160L);
            viewPropertyAnimatorAlpha.start();
            this.c.i = true;
        }
        this.c.LJIIIZ(eCHotAtmosphere, true, false);
        C622230OLy c622230OLy = new C622230OLy("livesdk_show_auction_hot_sale", this.d);
        c622230OLy.LIZJ("ecom_entrance_form", C0OQC.LIZIZ.getValue());
        c622230OLy.LIZJ("atmosphere_type", str);
        c622230OLy.LJII("c2627.d4434");
    }

    public AuctionV2CardAtmosphereHelper(String str, String str2, AuctionHotAtmosphereView atmosphereView, AbsBaseParams absParam) {
        Intrinsics.checkNotNullParameter(atmosphereView, "atmosphereView");
        Intrinsics.checkNotNullParameter(absParam, "absParam");
        this.a = str;
        this.b = str2;
        this.c = atmosphereView;
        this.d = absParam;
    }
}
