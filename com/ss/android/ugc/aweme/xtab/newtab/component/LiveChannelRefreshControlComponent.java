package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1690660tzJ;
import X.C374230Ef4;
import X.C920290Zwm;
import X.C925010a4O;
import X.C932210aG0;
import X.C932460aGP;
import X.C932530aGW;
import X.C932780aGv;
import X.C933160aHX;
import X.C933440aHz;
import X.C945080aal;
import X.InterfaceC931920aFX;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabForceRefreshOnResumeConfig;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPenetrationImproveExp;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.NewLiveChannelRefreshSetting;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveChannelRefreshControlComponent extends AbstractC933230aHe {
    public final String c;
    public long d;
    public long e;
    public Disposable f;
    public final long g;
    public final long h;
    public boolean i;
    public boolean j;
    public LiveTabForceRefreshStyle k;
    public boolean l;

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final void LJIJI() {
        Disposable disposable = this.f;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        C932530aGW.LJ(this.c, "stop PartialRefreshTask on onStop()");
        LJIJI();
    }

    public final void LJIJ() {
        Disposable disposable = this.f;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable<Long> observableLIZLLL = C1631590sS2.LIZLLL(this.g, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f = observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 705), 250), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 706), 250));
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        if (this.i) {
            this.i = false;
            return;
        }
        if (((Boolean) LiveTabForceRefreshOnResumeConfig.LIZ.getValue()).booleanValue()) {
            LJIJJ();
            C932530aGW.LIZIZ(this.c, "force refresh on onResume()");
        }
        long j = this.d;
        ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 809);
        if (SystemClock.elapsedRealtime() - j >= this.g) {
            LJIJI();
            C933440aHz c933440aHzLIZJ = LIZJ();
            if (c933440aHzLIZJ != null) {
                c933440aHzLIZJ.el1(RefreshMethod.TIMER);
            }
            C932530aGW.LJ(this.c, "partial refresh trigged");
            aLambdaS853S0100000_22.invoke();
        }
        this.d = SystemClock.elapsedRealtime();
        LJIJ();
        C932530aGW.LIZIZ(this.c, "start PartialRefreshTask on onResume()");
    }

    public final void LJIJJ() {
        C933440aHz c933440aHzLIZJ;
        C933440aHz c933440aHzLIZJ2;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force refresh: ");
        sb.append(this.j);
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        if (!this.j && !C932460aGP.LIZ()) {
            return;
        }
        LJIJI();
        if (this.j) {
            LiveTabForceRefreshStyle liveTabForceRefreshStyle = this.k;
            String str2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryForceRefreshByStyle: forceRefreshType： ");
            sb2.append(liveTabForceRefreshStyle);
            C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
            int i = C920290Zwm.LIZ[liveTabForceRefreshStyle.ordinal()];
            if (i != 1) {
                if (i == 2 && (c933440aHzLIZJ2 = LIZJ()) != null) {
                    c933440aHzLIZJ2.el1(RefreshMethod.REVISIT_FORCE_REFRESH);
                }
            } else {
                C933440aHz c933440aHzLIZJ3 = LIZJ();
                if (c933440aHzLIZJ3 != null) {
                    c933440aHzLIZJ3.dl1(RefreshMethod.REFRESH_AUTO_FORCE);
                }
            }
        } else if (C932460aGP.LIZ() && (c933440aHzLIZJ = LIZJ()) != null) {
            c933440aHzLIZJ.el1(RefreshMethod.REVISIT_FORCE_REFRESH);
        }
        this.e = SystemClock.elapsedRealtime();
        this.j = false;
        this.k = LiveTabForceRefreshStyle.NO_OP;
        String str3 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("refresh once due to force refresh. reset full refresh start time: ");
        sb3.append(this.e);
        C932530aGW.LJ(str3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveChannelRefreshControlComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "LiveChannelRefreshControlComponent";
        this.d = Long.MAX_VALUE;
        this.e = Long.MAX_VALUE;
        Lazy lazy = NewLiveChannelRefreshSetting.LIZIZ;
        long j = 1000;
        this.g = ((C932780aGv) lazy.getValue()).LIZIZ() * j;
        this.h = ((C932780aGv) lazy.getValue()).LIZ() * j;
        this.i = true;
        this.k = LiveTabForceRefreshStyle.NO_OP;
        this.l = true;
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop PartialRefreshTask on handlePauseP: ");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LJIJI();
    }

    @Subscribe
    public final void onForceRefresh(C925010a4O event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive force refresh, ");
        sb.append(event.LIZ);
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        if (!this.i) {
            this.j = true;
            this.k = event.LIZIZ;
            String str2 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("force refresh is true, ");
            sb2.append(event.LIZ);
            C932530aGW.LIZIZ(str2, StringBuilderCache.release(sb2));
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        Integer numValueOf;
        LJIJ();
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start PartialRefreshTask on handleResumeP: ");
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        if (c1690660tzJ != null && (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4)) {
            if (!this.l) {
                LJIJJ();
            }
            if (LiveTabPenetrationImproveExp.LIZ()) {
                long j = this.e;
                ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 808);
                if (SystemClock.elapsedRealtime() - j >= this.g) {
                    LJIJI();
                    C933440aHz c933440aHzLIZJ = LIZJ();
                    if (c933440aHzLIZJ != null) {
                        c933440aHzLIZJ.el1(RefreshMethod.TIMER);
                    }
                    C932530aGW.LJ(this.c, "partial refresh trigged");
                    aLambdaS853S0100000_22.invoke();
                }
                this.e = SystemClock.elapsedRealtime();
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.e >= this.h) {
                    LJIJI();
                    C933440aHz c933440aHzLIZJ2 = LIZJ();
                    if (c933440aHzLIZJ2 != null) {
                        c933440aHzLIZJ2.dl1(RefreshMethod.REFRESH_AUTO_TRIGGER);
                    }
                    String str2 = this.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("curTime: ");
                    sb2.append(jElapsedRealtime);
                    sb2.append(", lastTime: ");
                    sb2.append(this.d);
                    sb2.append(", duraiton: ");
                    sb2.append(jElapsedRealtime - this.d);
                    sb2.append(". trig full refresh.");
                    C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
                }
                this.e = jElapsedRealtime;
            }
        }
        this.l = false;
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            C374230Ef4.LIZIZ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveChannelRefreshControlComponent$onViewCreated$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C933160aHX) obj).LIZ);
                }
            }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.LiveChannelRefreshControlComponent$onViewCreated$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C933160aHX) obj).LJIIJ;
                }
            }, new LiveChannelRefreshControlComponent$onViewCreated$3(this, null));
        }
        EventBusWrapper.register(this);
    }
}
