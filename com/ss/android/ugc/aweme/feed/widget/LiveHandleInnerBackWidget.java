package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C04QE;
import X.C920120ZwV;
import X.C925420a53;
import X.InterfaceC1659530tB6;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewAutoScrollNextExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS21S0001000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveHandleInnerBackWidget extends AbstractC925730a5Y {
    public Aweme o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10142t;
    public Disposable u;
    public Disposable v;

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ALog.i(FunctoolsKt.LIZIZ(this), "unBind: ");
        EventBusWrapper.unregister(this);
    }

    public final boolean vi() {
        if (Eh().getViewHolderStatus() == PreviewViewHolderStatus.ON_SELECT) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ALog.i(FunctoolsKt.LIZIZ(this), "onViewHolderUnSelect");
        if (this.q) {
            ui();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unLoad: ");
        sb.append(this);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        this.p = false;
        this.q = false;
        this.r = false;
        Disposable disposable = this.v;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.u;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad: ");
        sb.append(this);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        this.v = Eh().cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 381), 203));
        this.u = Eh().Zk1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 382), 203));
    }

    public final void ui() {
        Disposable disposable;
        Disposable disposable2;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelScroll: scrolling = ");
        sb.append(this.q);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        if (this.q) {
            Disposable disposable3 = this.s;
            if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.s) != null) {
                disposable2.dispose();
            }
            Disposable disposable4 = this.f10142t;
            if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.f10142t) != null) {
                disposable.dispose();
            }
            ALog.i(FunctoolsKt.LIZIZ(this), "resetCountDown: ");
            xi(0);
            this.q = false;
        }
    }

    public final void wi() {
        C920120ZwV c920120ZwV;
        VideoViewHolderProducerParams videoViewHolderProducerParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendScrollEvent: state check = ");
        sb.append(vi());
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        this.q = false;
        if (vi()) {
            VHPreviewContext vHPreviewContextEh = Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (videoViewHolderProducerParams = c920120ZwV.u2) != null && (interfaceC1659530tB6 = videoViewHolderProducerParams.LIZLLL) != null) {
                String strLIZIZ2 = FunctoolsKt.LIZIZ(this);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendScrollEvent: feedContext = ");
                sb2.append(interfaceC1659530tB6);
                ALog.i(strLIZIZ2, StringBuilderCache.release(sb2));
                String strLIZIZ3 = FunctoolsKt.LIZIZ(this);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sendScrollEvent: ");
                sb3.append(Intrinsics.areEqual(this.o, interfaceC1659530tB6.feedDataContext().getCurrentItem()));
                ALog.i(strLIZIZ3, StringBuilderCache.release(sb3));
                String strLIZIZ4 = FunctoolsKt.LIZIZ(this);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("sendScrollEvent: ");
                sb4.append(interfaceC1659530tB6.feedViewPagerContext().LJIILIIL());
                ALog.i(strLIZIZ4, StringBuilderCache.release(sb4));
                if (Intrinsics.areEqual(this.o, interfaceC1659530tB6.feedDataContext().getCurrentItem()) && interfaceC1659530tB6.feedViewPagerContext().LJIILIIL()) {
                    ALog.i(FunctoolsKt.LIZIZ(this), "sendScrollEvent: move next");
                    interfaceC1659530tB6.feedViewPagerContext().moveViewPagerToNext(true);
                } else {
                    ALog.i(FunctoolsKt.LIZIZ(this), "sendScrollEvent, send failed");
                }
            }
        }
    }

    public final void yi() {
        ALog.i(FunctoolsKt.LIZIZ(this), "updateScrollText: ");
        this.q = true;
        int iLJ = ((C925420a53) LivePreviewAutoScrollNextExp.LIZIZ.getValue()).LJ();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.s = Observable.intervalRange(0L, iLJ + 1, 0L, 1L, timeUnit).map(new AFunctionS455S0100000_22(new ALambdaS21S0001000_4(iLJ, 5), 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 383), 203), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 384), 203));
        this.f10142t = Observable.timer(((C925420a53) r8.getValue()).LJFF(), timeUnit).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS92S0110000_22(this, true, 5), 203), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 385), 203));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        ALog.i(FunctoolsKt.LIZIZ(this), "onHolderPauseP: fromType");
        ui();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        super.Wh();
        ALog.i(FunctoolsKt.LIZIZ(this), "onBind: ");
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = aweme;
    }

    @Subscribe
    public final void onEvent(C04QE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: e=");
        sb.append(event);
        sb.append(", pendingBack = ");
        sb.append(this.p);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        this.p = true;
    }

    public final void xi(int i) {
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCountDownValue: sec=");
        sb.append(i);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        Eh().hl1().setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r7, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof X.C920120ZwV
            r4 = 0
            if (r0 == 0) goto Lbc
            r0 = r8
            X.0ZwV r0 = (X.C920120ZwV) r0
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.x2
        Lc:
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room name = "
            r1.append(r0)
            if (r5 == 0) goto Lb9
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            if (r0 == 0) goto Lb9
            java.lang.String r0 = r0.getNickname()
        L25:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            r3 = 1
            if (r5 == 0) goto L9c
            boolean r0 = r5.isAd()
            if (r0 != r3) goto L9c
        L38:
            r3 = 0
        L39:
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canLoad, isAD="
            r1.append(r0)
            if (r5 == 0) goto L9a
            boolean r0 = r5.isAd()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L50:
            r1.append(r0)
            java.lang.String r0 = ", page="
            r1.append(r0)
            if (r8 == 0) goto L5c
            java.lang.String r4 = r8.j
        L5c:
            r1.append(r4)
            java.lang.String r0 = ", enable = "
            r1.append(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewAutoScrollNextExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0a53 r0 = (X.C925420a53) r0
            boolean r0 = r0.LIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canLoad: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", for "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r3
        L9a:
            r0 = r4
            goto L50
        L9c:
            if (r8 == 0) goto Lb7
            java.lang.String r1 = r8.j
        La0:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L38
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewAutoScrollNextExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0a53 r0 = (X.C925420a53) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L38
            goto L39
        Lb7:
            r1 = r4
            goto La0
        Lb9:
            r0 = r4
            goto L25
        Lbc:
            r5 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveHandleInnerBackWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }
}
