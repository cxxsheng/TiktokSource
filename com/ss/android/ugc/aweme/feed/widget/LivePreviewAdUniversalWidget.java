package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C920120ZwV;
import X.C929060aAv;
import X.C929260aBF;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewAdUniversalWidget extends AbstractC925730a5Y {
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 695));
    public Aweme p;
    public final TransmitHandler q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10147t;
    public final Lazy u;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewCommerceWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.b) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
    }

    public final C1673740tY1 ui() {
        return (C1673740tY1) this.r.getValue();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        C1673830tYA<Boolean> c1673830tYA;
        super.gi();
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.d) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        C1673830tYA<Boolean> c1673830tYA;
        super.hi();
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.d) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C1673830tYA<Boolean> c1673830tYA;
        super.Yh();
        C929060aAv c929060aAv = (C929060aAv) this.s.getValue();
        if (c929060aAv != null && (c1673830tYA = c929060aAv.c) != null) {
            Boolean value = c1673830tYA.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1673830tYA.setValue(bool);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        C1673830tYA<Boolean> c1673830tYA;
        super.Zh();
        C929060aAv c929060aAv = (C929060aAv) this.s.getValue();
        if (c929060aAv != null && (c1673830tYA = c929060aAv.c) != null) {
            Boolean value = c1673830tYA.getValue();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1673830tYA.setValue(bool);
            }
        }
    }

    public LivePreviewAdUniversalWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePreviewAdUniversalWidget_<init>_handler");
        this.q = transmitHandler;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 691));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 692));
        this.f10147t = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 694));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 693));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.Th(i);
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.g) != null) {
            c1673830tYA.setValue(new C929260aBF(false, 1));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.Vh(i);
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.g) != null) {
            c1673830tYA.setValue(new C929260aBF(true, 1));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C1673830tYA<Boolean> c1673830tYA;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
        C1673740tY1 c1673740tY1Ui = ui();
        if (c1673740tY1Ui != null && (c1673830tYA = c1673740tY1Ui.b) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
