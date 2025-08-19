package com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen;

import X.C0OY9;
import X.C0OYD;
import X.C15ZQ;
import X.C19887112kk;
import X.C2346411GmK;
import X.C623660ORl;
import X.InterfaceC2271211DoK;
import X.InterfaceC2344371Gj2;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PublicScreenBottomWidget extends C15ZQ implements InterfaceC2271211DoK {
    public final Context c;
    public final C2346411GmK d;
    public final InterfaceC2344371Gj2 e;
    public View f;

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.AbsECPublicScreenBottomWidget
    public final String getBusinessName() {
        return "livehead_goods_guide";
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realView");
            return null;
        }
        return view;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.AbsECExternalWidget, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
        String biz = getBiz();
        if (biz == null) {
            biz = "";
        }
        String str = C0OY9.LIZ;
        Disposable disposableSubscribe = C0OY9.LIZIZ(C0OYD.LJJJJ, new C19887112kk(biz)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 8), 5), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 9), 5));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, this.d.cl1().getValue());
    }

    public PublicScreenBottomWidget(Context context, C2346411GmK ecContext, InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.c = context;
        this.d = ecContext;
        this.e = handler;
    }
}
