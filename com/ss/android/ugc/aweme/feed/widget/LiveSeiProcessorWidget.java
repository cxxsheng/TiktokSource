package com.ss.android.ugc.aweme.feed.widget;

import X.C0ZO6;
import X.C0ZVG;
import X.C0ZVH;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class LiveSeiProcessorWidget extends VHWidget {
    public C0ZVH o;

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveSeiProcessorWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public LiveSeiProcessorWidget() {
        System.currentTimeMillis();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Nh(C0ZVH.class);
        C0ZVH c0zvh = (C0ZVH) Nh(C0ZVH.class);
        if (c0zvh != null) {
            c0zvh.d = Boolean.FALSE;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        super.Wh();
        this.o = (C0ZVH) Nh(C0ZVH.class);
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (interfaceC1616790s4ACl1 = c0zvg.cl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(184), 164))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C0ZVG c0zvg2 = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg2 != null && (interfaceC1616790s4ABl1 = c0zvg2.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 442), 164))) != null) {
            autoDispose(disposableSubscribe);
        }
    }
}
