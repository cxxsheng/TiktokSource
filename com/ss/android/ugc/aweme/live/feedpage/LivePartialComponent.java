package com.ss.android.ugc.aweme.live.feedpage;

import X.C01AT;
import X.C03H4;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.feedpage.LivePartialComponent;
import com.ss.android.ugc.aweme.live.feedpage.LivePartialRefreshHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LivePartialComponent extends AbsFeedComponent {
    public long j;
    public long k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<String> f11031m;
    public TransmitHandler n;
    public LivePartialRefreshHelper o;
    public final C03H4 p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LivePartialComponent";
    }

    public final void LJJZ() {
        int i = C01AT.LIZ;
        TransmitHandler transmitHandler = this.n;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.p);
        }
        TransmitHandler transmitHandler2 = this.n;
        if (transmitHandler2 != null) {
            transmitHandler2.postDelayed(this.p, (i * this.l) - this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Disposable disposable;
        TransmitHandler transmitHandler = this.n;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.p);
        }
        this.n = null;
        LivePartialRefreshHelper livePartialRefreshHelper = this.o;
        if (livePartialRefreshHelper != null && (disposable = livePartialRefreshHelper.LIZ) != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.o = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.03H4] */
    public LivePartialComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = 60000L;
        this.f11031m = new HashSet<>();
        this.p = new Runnable() { // from class: X.03H4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LivePartialComponent livePartialComponent = this.a;
                livePartialComponent.getClass();
                livePartialComponent.j = System.currentTimeMillis();
                livePartialComponent.k = 0L;
                LivePartialRefreshHelper livePartialRefreshHelper = livePartialComponent.o;
                if (livePartialRefreshHelper != null) {
                    livePartialRefreshHelper.LIZIZ(livePartialComponent.a, livePartialComponent.f11031m);
                }
                livePartialComponent.LJJZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        TransmitHandler transmitHandler = this.n;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.p);
        }
        this.k = System.currentTimeMillis() - this.j;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePartialComponent_onCreate_mHandler");
        this.n = transmitHandler;
        this.o = new LivePartialRefreshHelper();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.j = System.currentTimeMillis();
        this.k = 0L;
        LJJZ();
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item != null && item.isLive()) {
            HashSet<String> hashSet = this.f11031m;
            String aid = item.getAid();
            if (aid == null) {
                aid = "";
            }
            hashSet.add(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (this.j == 0) {
            this.j = System.currentTimeMillis();
            this.k = 0L;
        } else {
            this.k = System.currentTimeMillis() - this.j;
        }
        if (this.k >= C01AT.LIZ * this.l) {
            this.j = System.currentTimeMillis();
            this.k = 0L;
            LivePartialRefreshHelper livePartialRefreshHelper = this.o;
            if (livePartialRefreshHelper != null) {
                livePartialRefreshHelper.LIZIZ(this.a, this.f11031m);
            }
            LJJZ();
            return;
        }
        LJJZ();
    }
}
