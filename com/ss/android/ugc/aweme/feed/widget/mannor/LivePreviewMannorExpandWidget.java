package com.ss.android.ugc.aweme.feed.widget.mannor;

import X.AbstractC916820ZrB;
import X.C916570Zqm;
import X.C916610Zqq;
import X.C916660Zqv;
import X.C916790Zr8;
import X.C916980ZrR;
import X.C920120ZwV;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC1616790s4A;
import X.InterfaceC916870ZrG;
import X.InterfaceC916960ZrP;
import Y.AConsumerS109S0100000_22;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.ab.FeedPreviewLoadOptimizeAB;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class LivePreviewMannorExpandWidget extends AbstractC916820ZrB implements InterfaceC916960ZrP {

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10192t;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewMannorExpandWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.p1z;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        AbstractC916820ZrB.vi(this, false, 7);
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        C925390a50.LIZIZ(this, false);
        Disposable disposable = this.f10192t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.AD_EXPAND_WIDGET;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(C916660Zqv.class);
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listListOf, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(0.0f);
        }
        C916790Zr8 c916790Zr8 = new C916790Zr8(0L, 300L, Float.valueOf(1.0f), null, null, null, 248);
        C916790Zr8 c916790Zr82 = C925080a4V.LIZIZ;
        ViewGroup viewGroup2 = this.containerView;
        if (!(viewGroup2 instanceof ViewGroup)) {
            viewGroup2 = null;
        }
        wi(c916790Zr8, c916790Zr82, new C916610Zqq(viewGroup2, C925080a4V.LIZJ));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C916980ZrR> interfaceC1616790s4ATl1;
        PublishSubject publishSubjectOnEvent;
        C920120ZwV c920120ZwV2;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        VHPreviewContext vHPreviewContextEh = Eh();
        Disposable disposableSubscribe = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV2 = (C920120ZwV) vHPreviewContextEh) != null && (aweme = c920120ZwV2.x2) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.adData != null && aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.styleTemplate != null) {
            C925390a50.LIZIZ(this, true);
        }
        VHPreviewContext vHPreviewContextEh2 = Eh();
        if ((vHPreviewContextEh2 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh2) != null && (interfaceC1616790s4ATl1 = c920120ZwV.tl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ATl1.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 554), 209));
        }
        this.f10192t = disposableSubscribe;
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
