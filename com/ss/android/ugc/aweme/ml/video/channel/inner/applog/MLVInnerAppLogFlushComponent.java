package com.ss.android.ugc.aweme.ml.video.channel.inner.applog;

import X.C03RJ;
import X.C2381421I4b;
import X.C958503i8;
import X.InterfaceC1659530tB6;
import X.RunnableC2381441I4d;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan.JingXuanAppLogForceFlushExp;
import com.ss.android.ugc.aweme.ml.video.channel.inner.applog.MLVInnerAppLogFlushComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MLVInnerAppLogFlushComponent extends AbsFeedComponent {
    public Aweme j;
    public final long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11340m;
    public final RunnableC2381441I4d n;
    public final TransmitHandler o;
    public final C2381421I4b p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MLVInnerAppLogFlushComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList = C958503i8.LIZ;
        C958503i8.LIZJ(this.p);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        if (this.j == null) {
            this.j = this.a.feedDataContext().getCurrentItem();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList = C958503i8.LIZ;
        C958503i8.LIZ(this.p);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1I4d] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1I4b] */
    public MLVInnerAppLogFlushComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = ((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getInterval();
        this.l = true;
        this.n = new Runnable() { // from class: X.1I4d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MLVInnerAppLogFlushComponent mLVInnerAppLogFlushComponent = this.a;
                mLVInnerAppLogFlushComponent.l = true;
                if (mLVInnerAppLogFlushComponent.f11340m) {
                    mLVInnerAppLogFlushComponent.f11340m = false;
                    mLVInnerAppLogFlushComponent.l = false;
                    mLVInnerAppLogFlushComponent.o.postDelayed(mLVInnerAppLogFlushComponent.n, mLVInnerAppLogFlushComponent.k);
                    AppLog.flush();
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MLVInnerAppLogFlushComponent_<init>_handler");
        this.o = transmitHandler;
        this.p = new C03RJ() { // from class: X.1I4b
            @Override // X.C03RJ
            public void onEvent(String event) {
                List listLIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                if (((JingXuanAppLogForceFlushConfig) JingXuanAppLogForceFlushExp.LIZIZ.getValue()).getEnable() && Intrinsics.areEqual(this.LIZ.j, feedContext.feedDataContext().getCurrentItem()) && Intrinsics.areEqual(ActivityStack.getValidTopActivity(), this.LIZ.LJJLIIJ()) && (listLIZ = C03WU.LIZ()) != null && listLIZ.contains(event)) {
                    final MLVInnerAppLogFlushComponent mLVInnerAppLogFlushComponent = this.LIZ;
                    mLVInnerAppLogFlushComponent.o.post(new Runnable() { // from class: X.1I4c
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MLVInnerAppLogFlushComponent mLVInnerAppLogFlushComponent2 = mLVInnerAppLogFlushComponent;
                            if (mLVInnerAppLogFlushComponent2.l) {
                                mLVInnerAppLogFlushComponent2.l = false;
                                mLVInnerAppLogFlushComponent2.o.postDelayed(mLVInnerAppLogFlushComponent2.n, mLVInnerAppLogFlushComponent2.k);
                                AppLog.flush();
                                return;
                            }
                            mLVInnerAppLogFlushComponent2.f11340m = true;
                        }
                    });
                }
            }
        };
    }
}
