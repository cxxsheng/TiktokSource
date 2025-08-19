package com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen;

import X.AbstractC1617650s5Y;
import X.C0OY9;
import X.C0OYD;
import X.C19887112kk;
import X.C2346411GmK;
import X.C623660ORl;
import X.InterfaceC2271211DoK;
import X.InterfaceC2344371Gj2;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PublicScreenBottomWidgetV2 extends AbstractC1617650s5Y implements InterfaceC2271211DoK {
    public final Context c;
    public final C2346411GmK d;
    public final InterfaceC2344371Gj2 e;
    public View f;

    @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget
    public final String getBusinessName() {
        return "livehead_goods_guide";
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget, X.InterfaceC1447650nfM
    public final View getView() {
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realView");
            return null;
        }
        return view;
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onLoad() {
        String biz = getBiz();
        if (biz == null) {
            biz = "";
        }
        String str = C0OY9.LIZ;
        Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJJJ, new C19887112kk(biz)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 10), 6), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 11), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, this.d.cl1().getValue());
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final boolean onTriggerAnimation(long j) {
        return IECExternalWidget.DefaultImpls.onTriggerAnimation(this, j);
    }

    public PublicScreenBottomWidgetV2(Context context, C2346411GmK ecContext, InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.c = context;
        this.d = ecContext;
        this.e = handler;
    }
}
