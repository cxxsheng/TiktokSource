package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C0ZO6;
import X.C0ZVG;
import X.C1EWD;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLoadingLineWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePreviewLoadingLineWidget extends AbstractC925730a5Y {
    public LineProgressBar o;
    public C0ZVG p;
    public boolean q;
    public boolean r;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewLoadingLineWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o2j;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C1EWD.LIZJ(4, "LivePreviewLoadingLineWidget", "onStartPreview");
        super.Yh();
        this.r = true;
        LineProgressBar lineProgressBar = this.o;
        if (lineProgressBar != null) {
            TimonTransmit.android_view_View_postDelayed(lineProgressBar, new Runnable() { // from class: X.0ZOP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ILivePlayerClient iLivePlayerClient;
                    C0ZVG c0zvg = this.a.p;
                    if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null && !iLivePlayerClient.isPlaying()) {
                        LivePreviewLoadingLineWidget livePreviewLoadingLineWidget = this.a;
                        if (livePreviewLoadingLineWidget.r) {
                            livePreviewLoadingLineWidget.ui("onStartPreview");
                        }
                    }
                }
            }, 300L);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        C1EWD.LIZJ(4, "LivePreviewLoadingLineWidget", "onStopPreview");
        super.Zh();
        this.r = false;
        vi("onStopPreview");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        LineProgressBar lineProgressBar = this.o;
        if (lineProgressBar != null) {
            lineProgressBar.clearAnimation();
        }
        LineProgressBar lineProgressBar2 = this.o;
        if (lineProgressBar2 != null) {
            lineProgressBar2.onDestroyView();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        this.o = (LineProgressBar) this.containerView;
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        this.p = c0zvg;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 423), 161))) != null) {
            autoDispose(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Eh().il1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 424), 161));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        this.q = false;
    }

    public final void ui(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(str);
        C1EWD.LIZJ(4, "LivePreviewLoadingLineWidget", StringBuilderCache.release(sb));
        if (!this.q) {
            LineProgressBar lineProgressBar = this.o;
            if (lineProgressBar != null) {
                lineProgressBar.startAnimation();
            }
            this.q = true;
        }
    }

    public final void vi(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop: ");
        sb.append(str);
        C1EWD.LIZJ(4, "LivePreviewLoadingLineWidget", StringBuilderCache.release(sb));
        if (this.q) {
            LineProgressBar lineProgressBar = this.o;
            if (lineProgressBar != null) {
                lineProgressBar.stopAnimation();
            }
            this.q = false;
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        if (ABManager.getInstance().getBooleanValue(true, "live_preview_stream_loading_state_enable", 31744, false)) {
            return true;
        }
        C1EWD.LIZJ(4, "LivePreviewLoadingLineWidget", "setting is false");
        return false;
    }
}
