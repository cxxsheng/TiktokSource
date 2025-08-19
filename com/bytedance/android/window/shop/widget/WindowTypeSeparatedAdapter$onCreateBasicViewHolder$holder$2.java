package com.bytedance.android.window.shop.widget;

import X.C0NPE;
import X.RunnableC597410NOm;
import android.view.View;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final /* synthetic */ class WindowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2 extends FunctionReferenceImpl implements Function2<C0NPE, ECLynxCardEvent, Unit> {
    public WindowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2(Object obj) {
        super(2, obj, WindowTypeSeparatedAdapter.class, "postFallbackEvent", "postFallbackEvent(Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;Lcom/bytedance/android/ec/window/base/product/lynxcard/ECLynxCardEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C0NPE c0npe, ECLynxCardEvent eCLynxCardEvent) {
        invoke2(c0npe, eCLynxCardEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0NPE p0, ECLynxCardEvent p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        WindowTypeSeparatedAdapter windowTypeSeparatedAdapter = (WindowTypeSeparatedAdapter) this.receiver;
        View view = windowTypeSeparatedAdapter.b.getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new RunnableC597410NOm(windowTypeSeparatedAdapter, p1, p0));
        }
    }
}
