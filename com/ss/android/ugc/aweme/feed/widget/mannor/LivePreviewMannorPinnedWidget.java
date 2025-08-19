package com.ss.android.ugc.aweme.feed.widget.mannor;

import X.AbstractC916820ZrB;
import X.C916980ZrR;
import X.C920120ZwV;
import X.InterfaceC1616790s4A;
import X.InterfaceC916870ZrG;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.ab.FeedPreviewLoadOptimizeAB;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class LivePreviewMannorPinnedWidget extends AbstractC916820ZrB {

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10193t;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewMannorPinnedWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.p1y;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.MANNOR_PINNED_WIDGET;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        Disposable disposable = this.f10193t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C916980ZrR> interfaceC1616790s4ATl1;
        PublishSubject publishSubjectOnEvent;
        VHPreviewContext vHPreviewContextEh = Eh();
        Disposable disposableSubscribe = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (interfaceC1616790s4ATl1 = c920120ZwV.tl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ATl1.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 555), 210));
        }
        this.f10193t = disposableSubscribe;
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        C920120ZwV c920120ZwV;
        Aweme aweme = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        }
        if (FeedPreviewLoadOptimizeAB.LIZ()) {
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.adData != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.styleTemplate != null) {
                return true;
            }
            return false;
        }
        return true;
    }
}
