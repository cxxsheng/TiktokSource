package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils;

import X.C0ONW;
import X.C1G9Z;
import X.C624290OTw;
import X.C624310OTy;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView;
import com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphereData;
import com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionDigitalAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.roundcorner.ECPromotionTopTagLinearlayout;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HotAtmosphereHelperV2 implements TickListener {
    public final AuctionHotAtmosphereView a;
    public final View b;
    public final Function2<Integer, String, Unit> c;
    public String d;
    public String e;
    public ECAuctionAtmosphere f;
    public boolean g;
    public AuctionAtmosphereState h;
    public int i;
    public volatile boolean j;
    public Runnable k;
    public Runnable l;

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

    public final void LIZJ(C0ONW model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.b.setAlpha(1.0f);
        model.LJIIJJI.reset();
        this.a.setCallback(null);
        this.a.setTag(null);
        this.a.setVisibility(4);
        this.a.LJIIIIZZ();
    }

    public static Pair LIZIZ(ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere) {
        if (eCAuctionCountdownAtmosphere == null) {
            return new Pair(CountState.NOT_START, 0L);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + ((eCAuctionCountdownAtmosphere.getStartTime() * 1000) - System.currentTimeMillis());
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() + ((eCAuctionCountdownAtmosphere.getEndTime() * 1000) - System.currentTimeMillis());
        long j = (jElapsedRealtime3 - jElapsedRealtime) / 1000;
        if (jElapsedRealtime < jElapsedRealtime2) {
            return new Pair(CountState.NOT_START, 0L);
        }
        if (jElapsedRealtime <= jElapsedRealtime3) {
            if (j <= 0) {
                return new Pair(CountState.FINISHED, 0L);
            }
            return new Pair(CountState.IN_PROGRESS, Long.valueOf(j));
        }
        if (jElapsedRealtime > jElapsedRealtime3) {
            return new Pair(CountState.FINISHED, 0L);
        }
        return new Pair(CountState.NOT_START, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    @Override // com.bytedance.android.shopping.api.common.TickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTick(long r10) {
        /*
            r9 = this;
            com.bytedance.android.ec.model.response.ECAuctionAtmosphere r0 = r9.f
            r3 = 0
            if (r0 == 0) goto Ld5
            com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere r5 = r0.getCountDown()
        L9:
            r2 = 1
            if (r5 == 0) goto L3f
            boolean r0 = r9.j
            r0 = r0 ^ 1
            if (r0 == 0) goto L3f
            com.bytedance.android.ec.model.response.ECAuctionAtmosphere r0 = r9.f
            if (r0 == 0) goto Ld2
            com.bytedance.android.ec.model.response.ECAuctionCountdownAtmosphere r0 = r0.getCountDown()
        L1a:
            kotlin.Pair r0 = LIZIZ(r0)
            java.lang.Object r4 = r0.getFirst()
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils.HotAtmosphereHelperV2$CountState r4 = (com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils.HotAtmosphereHelperV2.CountState) r4
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r7 = r0.longValue()
            int[] r1 = X.C624310OTy.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r4 = 0
            if (r1 == r2) goto La8
            r0 = 2
            if (r1 == r0) goto L40
            r0 = 3
            if (r1 == r0) goto La8
        L3f:
            return r2
        L40:
            com.bytedance.android.ec.model.response.ECAuctionAtmosphereData r5 = r5.getData()
            if (r5 == 0) goto L3f
            X.1G9Z r1 = com.bytedance.android.ec.model.response.ECAuctionAtmosphereData.Companion
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r1.getClass()
            com.bytedance.android.ec.model.response.ECHotAtmosphere r6 = X.C1G9Z.LIZ(r5, r0)
            java.lang.String r5 = "count_down"
            r6.auctionType = r5
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r0 = r9.h
            if (r0 == 0) goto La6
            int r0 = r0.getLastType()
            if (r0 != r2) goto La6
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r0 = r9.h
            if (r0 == 0) goto L69
            java.lang.String r3 = r0.getLastInfo()
        L69:
            java.lang.String r0 = java.lang.String.valueOf(r7)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto La6
            r3 = 0
        L74:
            r9.g = r2
            r0 = 2131237020(0x7f08189c, float:1.8090279E38)
            r6.afterTextIconResId = r0
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r1 = r9.a
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r0 = r9.h
            if (r0 == 0) goto L85
            boolean r4 = r0.isFold()
        L85:
            r1.LJIIIZ(r6, r3, r4)
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r1 = r9.c
            int r0 = r9.i
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0, r5)
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r1 = r9.h
            if (r1 == 0) goto L9e
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r1.setLastInfo(r0)
        L9e:
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r0 = r9.h
            if (r0 == 0) goto L3f
            r0.setLastType(r2)
            return r2
        La6:
            r3 = 1
            goto L74
        La8:
            boolean r0 = r9.g
            if (r0 == 0) goto L3f
            android.view.View r1 = r9.b
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState r0 = r9.h
            if (r0 == 0) goto Lba
            r0.reset()
        Lba:
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r0 = r9.a
            r0.setCallback(r3)
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r0 = r9.a
            r0.setTag(r3)
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r1 = r9.a
            r0 = 4
            r1.setVisibility(r0)
            com.bytedance.android.ec.core.widget.AuctionHotAtmosphereView r0 = r9.a
            r0.LJIIIIZZ()
            r9.g = r4
            return r2
        Ld2:
            r0 = r3
            goto L1a
        Ld5:
            r5 = r3
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils.HotAtmosphereHelperV2.onTick(long):boolean");
    }

    public final void LIZ(final C0ONW model, final boolean z) {
        ECAuctionDigitalAtmosphere digital;
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = model.LJI;
        this.d = model.LJIIIZ;
        this.e = model.LJIIJ;
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ = model.LIZ.LIZ();
        ECAuctionCountdownAtmosphere countDown = null;
        if (eCAuctionAtmosphereLIZ != null) {
            digital = eCAuctionAtmosphereLIZ.getDigital();
        } else {
            digital = null;
        }
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ2 = model.LIZ.LIZ();
        if (eCAuctionAtmosphereLIZ2 != null) {
            countDown = eCAuctionAtmosphereLIZ2.getCountDown();
        }
        if (digital == null) {
            if (countDown != null) {
                Pair pairLIZIZ = LIZIZ(countDown);
                CountState countState = (CountState) pairLIZIZ.getFirst();
                ((Number) pairLIZIZ.getSecond()).longValue();
                int i = C624310OTy.LIZ[countState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            LIZJ(model);
                            long jElapsedRealtime = (SystemClock.elapsedRealtime() + ((countDown.getStartTime() * 1000) - System.currentTimeMillis())) - SystemClock.elapsedRealtime();
                            if (jElapsedRealtime > 0) {
                                Runnable runnable = new Runnable() { // from class: X.0OU2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.LJ(model, z, true);
                                    }
                                };
                                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
                                transmitHandler.postDelayed(runnable, jElapsedRealtime);
                                Runnable runnable2 = this.l;
                                if (runnable2 != null) {
                                    QmiHandler.removeCallbacks2(transmitHandler, runnable2);
                                }
                                this.l = runnable;
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LJ(model, z, false);
                    return;
                }
                return;
            }
            LIZJ(model);
            return;
        }
        if (!C624290OTw.LIZ(Long.valueOf(digital.getFrequencyCount()), this.d, this.e, digital.getFrequencyKey(), true)) {
            return;
        }
        LJ(model, z, false);
    }

    public HotAtmosphereHelperV2(AuctionHotAtmosphereView hotAtmosphereView, ECPromotionTopTagLinearlayout topLeftContainer, Function2 onShowHotAtmosphere) {
        Intrinsics.checkNotNullParameter(hotAtmosphereView, "hotAtmosphereView");
        Intrinsics.checkNotNullParameter(topLeftContainer, "topLeftContainer");
        Intrinsics.checkNotNullParameter(onShowHotAtmosphere, "onShowHotAtmosphere");
        this.a = hotAtmosphereView;
        this.b = topLeftContainer;
        this.c = onShowHotAtmosphere;
    }

    public final void LIZLLL(ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere, C0ONW c0onw, boolean z) {
        String num;
        boolean z2;
        String str;
        ECAuctionAtmosphereData data = eCAuctionDigitalAtmosphere.getData();
        if (data != null) {
            num = data.getNum();
        } else {
            num = null;
        }
        if (Intrinsics.areEqual(num, c0onw.LJIIL.getLastInfo()) && 2 == c0onw.LJIIL.getLastType() && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (Intrinsics.areEqual(this.a.getTag(R.id.g0w), num)) {
            z2 = false;
        } else if (z2) {
            c0onw.LJIIL.setFold(false);
        }
        if (C624290OTw.LIZ(Long.valueOf(eCAuctionDigitalAtmosphere.getFrequencyCount()), this.d, this.e, eCAuctionDigitalAtmosphere.getFrequencyKey(), !z2) || !z2) {
            ECAuctionAtmosphereData data2 = eCAuctionDigitalAtmosphere.getData();
            if (data2 != null) {
                ECAuctionAtmosphereData.Companion.getClass();
                ECHotAtmosphere eCHotAtmosphereLIZ = C1G9Z.LIZ(data2, null);
                eCHotAtmosphereLIZ.auctionType = "digital";
                this.a.LJIIIZ(eCHotAtmosphereLIZ, z2, c0onw.LJIIL.isFold());
                this.c.invoke(Integer.valueOf(c0onw.LJI), "digital");
            }
            AuctionAtmosphereState auctionAtmosphereState = c0onw.LJIIL;
            if (num == null) {
                str = "";
            } else {
                str = num;
            }
            auctionAtmosphereState.setLastInfo(str);
            c0onw.LJIIL.setLastType(2);
            AuctionHotAtmosphereView auctionHotAtmosphereView = this.a;
            if (num == null) {
                num = "";
            }
            auctionHotAtmosphereView.setTag(R.id.g0w, num);
            this.j = true;
            Runnable runnable = new Runnable() { // from class: X.0OU3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.j = false;
                }
            };
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
            transmitHandler.postDelayed(runnable, PageSessionHandleDelay.DEFAULT);
            Runnable runnable2 = this.k;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(transmitHandler, runnable2);
            }
            this.k = runnable;
        }
    }

    public final void LJ(final C0ONW c0onw, boolean z, boolean z2) {
        ECAuctionDigitalAtmosphere digital;
        ECAuctionCountdownAtmosphere countDown;
        C0ONW c0onw2;
        final View view = this.b;
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ = c0onw.LIZ.LIZ();
        this.f = eCAuctionAtmosphereLIZ;
        this.h = c0onw.LJIIL;
        String str = null;
        if (eCAuctionAtmosphereLIZ != null) {
            digital = eCAuctionAtmosphereLIZ.getDigital();
        } else {
            digital = null;
        }
        ECAuctionAtmosphere eCAuctionAtmosphere = this.f;
        if (eCAuctionAtmosphere != null) {
            countDown = eCAuctionAtmosphere.getCountDown();
        } else {
            countDown = null;
        }
        this.j = false;
        Runnable runnable = this.k;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
        }
        this.k = null;
        if (Intrinsics.areEqual(c0onw.LIZ.LJII(), Boolean.TRUE) && this.f != null) {
            String str2 = c0onw.LIZLLL;
            Object tag = this.a.getTag();
            if ((tag instanceof C0ONW) && (c0onw2 = (C0ONW) tag) != null) {
                str = c0onw2.LIZLLL;
            }
            if (!Intrinsics.areEqual(str2, str)) {
                this.a.LJIIIIZZ();
            }
            this.a.setVisibility(0);
            this.a.setMaxWidth(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(116.0f)));
            this.a.LJFF(false);
            if (!c0onw.LJIIJJI.getHasShown()) {
                if (this.a.getTag() == null) {
                    this.a.setTag(c0onw);
                    view.animate().alpha(0.0f).setDuration(120L).start();
                    this.a.setAlpha(0.0f);
                    this.a.animate().alpha(1.0f).setDuration(160L).setStartDelay(80L).setListener(new AnimatorListenerAdapter() { // from class: X.0OU1
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (ViewCompat.isAttachedToWindow(this.a.a)) {
                                c0onw.LJIIJJI.setHasShown(true);
                                AuctionHotAtmosphereView auctionHotAtmosphereView = this.a.a;
                                auctionHotAtmosphereView.i = true;
                                auctionHotAtmosphereView.LJI(false);
                            }
                        }
                    }).start();
                }
            } else {
                this.a.setTag(c0onw);
                this.a.i = true;
                view.animate().cancel();
                view.setAlpha(0.0f);
                this.a.setAlpha(1.0f);
            }
            if (digital != null) {
                if (countDown == null) {
                    if (!z2) {
                        LIZLLL(digital, c0onw, z);
                    }
                } else if (!z2) {
                    LIZLLL(digital, c0onw, z);
                }
            }
            this.a.setCallback(new IHotAtmosphereViewCallback() { // from class: X.0OTx
                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void LIZ(ECHotAtmosphere eCHotAtmosphere) {
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onSwitchType(ECHotAtmosphere eCHotAtmosphere) {
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAtmosphereStartHide() {
                    view.animate().alpha(1.0f).setDuration(120L).start();
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onAttachedToWindow() {
                    if (this.LIZ.a.getTag() == null) {
                        this.LIZ.LJ(c0onw, false, false);
                    }
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onDetachedFromWindow() {
                    this.LIZ.a.setTag(null);
                    view.animate().cancel();
                    this.LIZ.a.LIZ();
                }

                @Override // com.bytedance.android.ec.core.widget.IHotAtmosphereViewCallback
                public final void onFold() {
                    if (ViewCompat.isAttachedToWindow(this.LIZ.a)) {
                        c0onw.LJIIL.setFold(true);
                    }
                }
            });
            return;
        }
        LIZJ(c0onw);
    }
}
