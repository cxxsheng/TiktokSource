package com.ss.android.ugc.aweme.feed.widget.widgetgroup;

import X.AbstractC916920ZrL;
import X.C776400UQx;
import X.C904310ZSw;
import X.C904540ZTt;
import X.C908190ZdG;
import X.C916910ZrK;
import X.C920120ZwV;
import X.C926970a7Y;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LiveMixPreviewGestureWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewAdWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveRevenueWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveVSPreviewWidgetV2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class PreviewLayerRootAreaWidget extends VHWidget {
    public View o;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(892));

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewLayerRootAreaWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<AbstractC916920ZrL> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        C920120ZwV c920120ZwV;
        InterfaceC1616790s4A<C776400UQx> interfaceC1616790s4AUl1;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AIl1;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe4;
        super.Wh();
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh != null && (interfaceC1616790s4AIl1 = vHPreviewContextEh.il1()) != null && (publishSubjectOnEvent4 = interfaceC1616790s4AIl1.onEvent()) != null && (disposableSubscribe4 = publishSubjectOnEvent4.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 565), 216))) != null) {
            autoDispose(disposableSubscribe4);
        }
        ViewGroup viewGroup = this.containerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j8a);
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VHPreviewContext vHPreviewContextEh2 = Eh();
        if ((vHPreviewContextEh2 instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh2) != null && (interfaceC1616790s4AUl1 = c920120ZwV.ul1()) != null && (publishSubjectOnEvent3 = interfaceC1616790s4AUl1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 566), 216))) != null) {
            autoDispose(disposableSubscribe3);
        }
        C908190ZdG c908190ZdG = (C908190ZdG) Nh(C908190ZdG.class);
        if (c908190ZdG != null && (interfaceC1616790s4AAl1 = c908190ZdG.al1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 567), 216))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null && (interfaceC1616790s4AZk1 = c916910ZrK.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 568), 216))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        if (C904540ZTt.LIZ) {
            View view = this.o;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.o;
        if (view2 == null) {
            return;
        }
        view2.setAlpha(C904540ZTt.LIZ());
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        C920120ZwV c920120ZwV;
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(LivePlayerWidget.class);
        registerAction.invoke(LiveRevenueWidget.class);
        if (((Boolean) this.p.getValue()).booleanValue()) {
            registerAction.invoke(C904310ZSw.class);
        }
        boolean z = C926970a7Y.LIZ;
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContextEh;
        } else {
            c920120ZwV = null;
        }
        if (C926970a7Y.LIZ(c920120ZwV)) {
            registerAction.invoke(LiveMixPreviewGestureWidget.class);
        } else {
            registerAction.invoke(LivePreviewGestureWidget.class);
        }
        registerAction.invoke(LiveVSPreviewWidgetV2.class);
        registerAction.invoke(LivePreviewCoverWidget.class);
        registerAction.invoke(LivePreviewAdWidget.class);
    }
}
