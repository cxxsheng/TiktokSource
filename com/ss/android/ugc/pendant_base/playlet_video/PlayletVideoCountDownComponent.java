package com.ss.android.ugc.pendant_base.playlet_video;

import X.C03FW;
import X.C1114080ezL;
import X.C1136570fZc;
import X.C1136580fZd;
import X.C1136590fZe;
import X.C1136600fZf;
import X.C1136610fZg;
import X.C1136680fZn;
import X.C1397400mMJ;
import X.C1690660tzJ;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694520u5X;
import X.C1694940u6D;
import X.C1697760uAl;
import X.C871930Y2i;
import X.C943410aY4;
import X.C943420aY5;
import X.InterfaceC1129310fNu;
import X.InterfaceC1659530tB6;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoCountDownComponent;
import com.ss.android.ugc.pendant_base.playlet_video.hepler.CountDownCacheHelper;
import com.ss.android.ugc.pendant_base.playlet_video.net.IPlayletVideoNetApi;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class PlayletVideoCountDownComponent extends AbsFeedComponent implements CountDownTimer.CountDownTimerListener {
    public CountDownTimer j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f14063m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public int q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletVideoCountDownComponent";
    }

    public final C1136600fZf LJLIL() {
        return (C1136600fZf) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.p.getValue(), null);
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = null;
    }

    public final Integer LJL() {
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (!(currentActivity instanceof InterfaceC1129310fNu) || (interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity) == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null) {
            return null;
        }
        return Integer.valueOf(playletVideoParamM.getInspireTypeByGoldTask());
    }

    public final int LJLJI() {
        SeriesStructV2 seriesStructV2;
        if (C1694520u5X.LIZIZ.LJIIJJI(getCurrentAweme())) {
            return 1;
        }
        if (C1697760uAl.LIZIZ.LJIIL(getCurrentAweme())) {
            return 3;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (seriesStructV2 = currentAweme.seriesInfo) != null) {
            Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV2), Boolean.TRUE);
        }
        Integer numLJL = LJL();
        if (numLJL != null && numLJL.intValue() == 1) {
            return 1;
        }
        return 2;
    }

    public final void LJLJJLL() {
        if (C1693090u3E.LJIIIIZZ(getCurrentAweme()) && !C1693090u3E.LJIIIZ(getCurrentAweme()) && !C1693090u3E.LJIIJ(getCurrentAweme())) {
            ALog.i("PlayletVideoCountDownComponent", "aweme is not preview type pause timer");
            return;
        }
        if (C1693080u3D.LIZJ(getCurrentAweme()) && !C1693090u3E.LJ(getCurrentAweme()) && !C1693090u3E.LJFF(getCurrentAweme())) {
            ALog.i("PlayletVideoCountDownComponent", "aweme ads is not preview type pause timer");
        } else {
            LJLIL().e.observe(LJJLIIJ(), new C03FW(new ALambdaS498S0200000_25(this, (PlayletVideoCountDownComponent) new ALambdaS909S0100000_25(this, 313), (Function1<? super C1136570fZc, Unit>) 81)));
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        List<C1136570fZc> listLIZIZ;
        String str;
        SeriesStructV2 seriesStructV2;
        ALog.i("PlayletVideoCountDownComponent", "onFinish is called.");
        LJLL(1.0f, 0L, 0L);
        C943420aY5 value = LJLIL().e.getValue();
        if (value != null) {
            int iLJLJI = LJLJI();
            C1136580fZd c1136580fZdLIZ = value.LIZ();
            Integer numLIZLLL = null;
            if (c1136580fZdLIZ != null && (listLIZIZ = c1136580fZdLIZ.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
                boolean zLJFF = false;
                for (C1136570fZc c1136570fZc : listLIZIZ) {
                    Integer numLIZJ = c1136570fZc.LIZJ();
                    if (numLIZJ != null && numLIZJ.intValue() == iLJLJI) {
                        zLJFF = c1136570fZc.LJFF();
                        numLIZLLL = c1136570fZc.LIZLLL();
                    }
                }
                if (zLJFF) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendReadTaskDone is called, isTaskCompleted = ");
                    sb.append(zLJFF);
                    sb.append('.');
                    ALog.i("PlayletVideoCountDownComponent", StringBuilderCache.release(sb));
                    return;
                }
                if (numLIZLLL != null) {
                    int iIntValue = numLIZLLL.intValue();
                    Integer numLJL = LJL();
                    if (numLJL != null) {
                        int iIntValue2 = numLJL.intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendReadTaskDone is called, taskId = ");
                        sb2.append(numLIZLLL);
                        sb2.append(", inspireType = ");
                        sb2.append(iIntValue2);
                        sb2.append('.');
                        ALog.i("PlayletVideoCountDownComponent", StringBuilderCache.release(sb2));
                        if (C1694520u5X.LIZIZ.LJIIJJI(getCurrentAweme())) {
                            str = "inc_ad";
                        } else {
                            C1697760uAl.LIZIZ.LJIIL(getCurrentAweme());
                            Aweme currentAweme = getCurrentAweme();
                            if (currentAweme != null && (seriesStructV2 = currentAweme.seriesInfo) != null && Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV2), Boolean.TRUE)) {
                                str = "inc_pay";
                            } else {
                                str = "";
                            }
                        }
                        IPlayletVideoNetApi iPlayletVideoNetApi = C943410aY4.LIZ;
                        C943410aY4.LIZ(str, iIntValue, iIntValue2, new ALambdaS909S0100000_25(this, 314), new ALambdaS909S0100000_25(this, 315));
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        LJJZ(j);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        ALog.i("PlayletVideoCountDownComponent", "handleResumeP is called.");
    }

    public final void LJLJL(long j) {
        LJJZ(j);
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.j = new CountDownTimer(j, 50L, this);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.p.getValue(), null);
        this.k = false;
        ((Handler) this.p.getValue()).postDelayed(new Runnable() { // from class: X.0fZj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CountDownTimer countDownTimer2;
                PlayletVideoCountDownComponent playletVideoCountDownComponent = this.a;
                if (!playletVideoCountDownComponent.k && (countDownTimer2 = playletVideoCountDownComponent.j) != null) {
                    countDownTimer2.start();
                }
            }
        }, 1000L);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        MutableLiveData<C1136610fZg> mutableLiveData = LJLIL().a;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(new C1136610fZg(false, aid));
        ALog.i("PlayletVideoCountDownComponent", "handlePauseP is called.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletVideoCountDownComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 467));
        this.f14063m = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 466));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 464));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 465));
        this.p = LazyKt__LazyJVMKt.lazy((PlayletVideoCountDownComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoCountDownComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletVideoCountDownComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJJZ(long j) {
        String aid;
        long j2;
        Lazy lazy = CountDownCacheHelper.LIZ;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        C1136590fZe c1136590fZeLIZJ = CountDownCacheHelper.LIZJ(aid);
        if (c1136590fZeLIZJ != null) {
            j2 = c1136590fZeLIZJ.LIZLLL;
        } else {
            j2 = 0;
        }
        float f = ((j2 - j) * 1.0f) / j2;
        if (f >= 0.0f) {
            LJLL(f, j, j2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTick is called, totalDuration = ");
        sb.append(j2);
        sb.append(", remainDuration = ");
        sb.append(j);
        sb.append(", progress = ");
        sb.append(f);
        sb.append('.');
        ALog.i("PlayletVideoCountDownComponent", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        String aid = null;
        if (i != 0) {
            if (i == 8) {
                if (event.LIZLLL) {
                    ALog.i("PlayletVideoCountDownComponent", "onVideoPlayerStatus is called, event isBuffer");
                    MutableLiveData<C1136610fZg> mutableLiveData = LJLIL().a;
                    Aweme currentAweme = getCurrentAweme();
                    if (currentAweme != null) {
                        aid = currentAweme.getAid();
                    }
                    mutableLiveData.setValue(new C1136610fZg(false, aid));
                    return;
                }
                ALog.i("PlayletVideoCountDownComponent", "onVideoPlayerStatus is called, event is not Buffer");
                MutableLiveData<C1136610fZg> mutableLiveData2 = LJLIL().a;
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid = currentAweme2.getAid();
                }
                mutableLiveData2.setValue(new C1136610fZg(true, aid));
                return;
            }
            return;
        }
        ALog.i("PlayletVideoCountDownComponent", "onVideoPlayerStatus is called, event render ready");
        MutableLiveData<C1136610fZg> mutableLiveData3 = LJLIL().a;
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            aid = currentAweme3.getAid();
        }
        mutableLiveData3.setValue(new C1136610fZg(true, aid));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventPlayletCountDownEvent(C1136680fZn c1136680fZn) {
        String aid;
        String aid2;
        if (c1136680fZn == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventPlayletCountDownEvent is called, event = ");
        sb.append(c1136680fZn);
        sb.append('.');
        ALog.i("PlayletVideoCountDownComponent", StringBuilderCache.release(sb));
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        C1136590fZe c1136590fZeLIZJ = CountDownCacheHelper.LIZJ(aid);
        if (c1136590fZeLIZJ != null) {
            c1136590fZeLIZJ.LJI = !c1136680fZn.LIZ;
        }
        if (this.a.feedPlayerContext().LJIJJLI(getCurrentAweme())) {
            MutableLiveData<C1136610fZg> mutableLiveData = LJLIL().a;
            boolean z = c1136680fZn.LIZ;
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            } else {
                aid2 = null;
            }
            mutableLiveData.setValue(new C1136610fZg(z, aid2));
            return;
        }
        LJLIL().b.removeObserver((Observer) this.o.getValue());
        LJLIL().b.observe(LJJLIIJ(), (Observer) this.o.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        String aid2;
        super.onPageSelected(i);
        if (!DateUtils.LJI(CountDownCacheHelper.LIZIZ().getLong("start_time", 0L), C1114080ezL.LIZ())) {
            ALog.i("PlayletVideoCountDownComponent", "checkCacheValid is called.");
            CountDownCacheHelper.LIZ().clear();
        }
        if (this.a.feedPlayerContext().LJIJJLI(getCurrentAweme())) {
            ALog.i("PlayletVideoCountDownComponent", "is playing start");
            MutableLiveData<C1136610fZg> mutableLiveData = LJLIL().a;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid2 = currentAweme.getAid();
            } else {
                aid2 = null;
            }
            mutableLiveData.setValue(new C1136610fZg(true, aid2));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is not playing need cancel ");
        sb.append(this.j);
        ALog.i("PlayletVideoCountDownComponent", StringBuilderCache.release(sb));
        ALog.i("PlayletVideoCountDownComponent", "pauseTimer is called.");
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.pause();
        }
        this.k = true;
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 == null || (aid = currentAweme2.getAid()) == null) {
            aid = "";
        }
        C1136590fZe c1136590fZeLIZJ = CountDownCacheHelper.LIZJ(aid);
        if (c1136590fZeLIZJ != null) {
            LJLL(c1136590fZeLIZJ.LJFF, c1136590fZeLIZJ.LJ, c1136590fZeLIZJ.LIZLLL);
        } else {
            LJLIL().c.setValue(Float.valueOf(0.0f));
        }
        LJLIL().b.observe(LJJLIIJ(), (Observer) this.o.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LJLIL().a.observe(LJJLIIJ(), new C03FW(new ALambdaS909S0100000_25(this, 312)));
        this.a.feedPlayerContext().observer(LJJLIIJ(), (C1397400mMJ) this.n.getValue());
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        Lazy lazy = CountDownCacheHelper.LIZ;
        long jLIZ = C1114080ezL.LIZ();
        if (CountDownCacheHelper.LIZ().isEmpty()) {
            CountDownCacheHelper.LIZIZ().storeLong("start_time", jLIZ);
        }
        ALog.i("PlayletVideoCountDownComponent", "onViewCreated is called.");
    }

    public final void LJLL(float f, long j, long j2) {
        String aid;
        int iIntValue;
        boolean z;
        Integer num;
        long j3 = j / 60000;
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf((j / 1000) - (60 * j3))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        LJLIL().d.setValue(StringBuilderCache.release(sb));
        LJLIL().c.setValue(Float.valueOf(f));
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        C1136590fZe c1136590fZeLIZJ = CountDownCacheHelper.LIZJ(aid);
        if (c1136590fZeLIZJ != null && c1136590fZeLIZJ.LJII) {
            return;
        }
        int iLJLJI = LJLJI();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && (num = currentAweme2.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        CountDownCacheHelper.LIZ().put(aid, new C1136590fZe(aid, iLJLJI, iIntValue, j2, j, f, z, 64));
    }
}
