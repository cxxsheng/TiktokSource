package com.ss.android.ugc.aweme.live.feedpage;

import X.AnonymousClass1467;
import X.AnonymousClass1468;
import X.C1690660tzJ;
import X.C2037007rh;
import X.C209500kc;
import X.C215100lW;
import X.InterfaceC1659530tB6;
import Y.AConsumerS127S0100000_40;
import Y.AOSubscribeS773S0100000_27;
import Y.AObjectS177S0100000_40;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoTaskParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveGiftPreDownloadComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LiveGiftPreDownloadComponent extends AbsFeedComponent {
    public TransmitHandler j;
    public Map<String, String> k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public double f11029m;
    public int n;
    public int o;
    public long p;
    public C2037007rh q;
    public long r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f11030t;
    public volatile boolean u;
    public long v;
    public Disposable w;
    public final AnonymousClass1468 x;
    public final AnonymousClass1467 y;
    public final AObjectS177S0100000_40 z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveGiftPreDownloadComponent";
    }

    public final Map<String, String> LJJZ() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (!C209500kc.LIZ || ((iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.isSmartSDKInit())) {
            Object objLLLLIIIILLL = LiveOuterService.LLLLLLIL().LLLLIIIILLL(new LinkedHashMap(), "gift_pre_download");
            Intrinsics.checkNotNullExpressionValue(objLLLLIIIILLL, "getStrategyFactorValue(...)");
            return (Map) objLLLLIIIILLL;
        }
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        QArchLiveData<VideoTaskParams> qArchLiveData;
        TransmitHandler transmitHandler = this.j;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.x);
        }
        TransmitHandler transmitHandler2 = this.j;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, this.y);
        }
        this.j = null;
        Disposable disposable = this.w;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        C2037007rh c2037007rh = this.q;
        if (c2037007rh != null && (qArchLiveData = c2037007rh.a) != null) {
            qArchLiveData.removeObserver(this.z);
        }
        this.q = null;
    }

    public final void LJL() throws NumberFormatException {
        int i;
        int i2;
        double d;
        long j;
        QArchLiveData<VideoTaskParams> qArchLiveData;
        String str = this.k.get("check_gap");
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = 0;
        }
        this.o = i;
        String str2 = this.k.get("net_limit");
        if (str2 != null) {
            i2 = Integer.parseInt(str2);
        } else {
            i2 = 8;
        }
        this.n = i2;
        String str3 = this.k.get("cpu_limit");
        if (str3 != null) {
            d = Double.parseDouble(str3);
        } else {
            d = 999.0d;
        }
        this.f11029m = d;
        String str4 = this.k.get("request_interval");
        if (str4 != null) {
            j = Long.parseLong(str4);
        } else {
            j = 0;
        }
        this.p = j;
        this.s = true;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            LiveOuterService.LLLLLLIL().initGiftResourceManager(AppContextManager.INSTANCE.getApplicationContext());
            C2037007rh c2037007rh = this.q;
            if (c2037007rh != null && (qArchLiveData = c2037007rh.a) != null) {
                qArchLiveData.observe(fragmentP, this.z);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1468] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1467] */
    public LiveGiftPreDownloadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new LinkedHashMap();
        this.l = 1000L;
        this.o = -1;
        this.p = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.f11030t = true;
        this.x = new Runnable() { // from class: X.1468
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                LiveGiftPreDownloadComponent liveGiftPreDownloadComponent = this.a;
                liveGiftPreDownloadComponent.k = liveGiftPreDownloadComponent.LJJZ();
                liveGiftPreDownloadComponent.u = true;
                if (true ^ liveGiftPreDownloadComponent.k.isEmpty()) {
                    liveGiftPreDownloadComponent.LJL();
                }
            }
        };
        this.y = new Runnable() { // from class: X.1467
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QArchLiveData<VideoTaskParams> qArchLiveData;
                LiveGiftPreDownloadComponent liveGiftPreDownloadComponent = this.a;
                if (liveGiftPreDownloadComponent.LJJZ().isEmpty()) {
                    liveGiftPreDownloadComponent.s = false;
                    C2037007rh c2037007rh = liveGiftPreDownloadComponent.q;
                    if (c2037007rh != null && (qArchLiveData = c2037007rh.a) != null) {
                        qArchLiveData.removeObserver(liveGiftPreDownloadComponent.z);
                        return;
                    }
                    return;
                }
                int currentPosition = liveGiftPreDownloadComponent.a.feedDataContext().getCurrentPosition();
                List<Aweme> listV3 = liveGiftPreDownloadComponent.a.feedDataContext().v3();
                if (currentPosition >= listV3.size() || listV3.get(currentPosition).isLive()) {
                    return;
                }
                int i = liveGiftPreDownloadComponent.o;
                int i2 = 1;
                if (1 <= i) {
                    while (true) {
                        int i3 = currentPosition + i2;
                        if (i3 < listV3.size() && listV3.get(i3).isLive()) {
                            return;
                        }
                        if (i2 == i) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                liveGiftPreDownloadComponent.w = Observable.create(new AOSubscribeS773S0100000_27(liveGiftPreDownloadComponent, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(liveGiftPreDownloadComponent, 180), 54), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(liveGiftPreDownloadComponent, 181), 54));
            }
        };
        this.z = new AObjectS177S0100000_40(this, 66);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        TransmitHandler transmitHandler;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (!this.u && (transmitHandler = this.j) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.x);
        }
        TransmitHandler transmitHandler2 = this.j;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, this.y);
        }
        Disposable disposable = this.w;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveGiftPreDownloadComponent_onCreate_mHandler");
        this.j = transmitHandler;
        this.l = C215100lW.LIZ;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            this.q = (C2037007rh) ViewModelProviders.of(fragmentP).get(C2037007rh.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) throws NumberFormatException {
        TransmitHandler transmitHandler;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (this.f11030t) {
            this.f11030t = false;
            this.v = System.currentTimeMillis();
            if (TTLiveService.getLiveService() != null && (transmitHandler = this.j) != null) {
                transmitHandler.postDelayed(this.x, this.l);
                return;
            }
            return;
        }
        if (TTLiveService.getLiveService() == null) {
            return;
        }
        if (!this.u) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.v;
            long j = this.l;
            if (jCurrentTimeMillis >= j) {
                this.k = LJJZ();
                this.u = true;
                if (!this.k.isEmpty()) {
                    LJL();
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler2 = this.j;
            if (transmitHandler2 == null) {
                return;
            }
            transmitHandler2.postDelayed(this.x, j - jCurrentTimeMillis);
            return;
        }
        if (this.s || !(!LJJZ().isEmpty())) {
            return;
        }
        this.k = LJJZ();
        LJL();
    }
}
