package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton.presenter;

import X.C1200500hEj;
import X.C1207240hPb;
import X.C778402uB;
import X.C882050YcC;
import X.InterfaceC1205450hMi;
import X.RunnableC887290Yke;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton.presenter.AiDoubleFeedSkeletonAutoHidePresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiDoubleFeedSkeletonAutoHidePresenter extends C882050YcC<C1207240hPb<C778402uB>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy((AiDoubleFeedSkeletonAutoHidePresenter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.skeleton.presenter.AiDoubleFeedSkeletonAutoHidePresenter$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AiDoubleFeedSkeletonAutoHidePresenter$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final RunnableC887290Yke d = new Runnable() { // from class: X.0Yke
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            FeedStructModel feedStructModel;
            AiDoubleFeedSkeletonAutoHidePresenter aiDoubleFeedSkeletonAutoHidePresenter = this.a;
            C1207240hPb c1207240hPb = (C1207240hPb) aiDoubleFeedSkeletonAutoHidePresenter.b;
            if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null && aiDoubleFeedSkeletonAutoHidePresenter.hasBind()) {
                String str = aiDoubleFeedSkeletonAutoHidePresenter.a;
                Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideRunnable run ");
                sb.append(feedStructModel.getId());
                C1200500hEj.LIZJ(str, StringBuilderCache.release(sb));
                FlatFeedModelToListHelperKt.LJIIIIZZ(feedStructModel.getFeedModel()).LIZ(feedStructModel).remove();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String id;
        FeedStructModel feedStructModel;
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind ");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LIZJ(str, StringBuilderCache.release(sb));
        super.onUnBind();
        QmiHandler.removeCallbacks2((Handler) this.c.getValue(), this.d);
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C778402uB> c1207240hPb) {
        String id;
        FeedStructModel feedStructModel;
        C1207240hPb<C778402uB> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (feedStructModel = c1207240hPb2.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LIZJ(str, StringBuilderCache.release(sb));
        InterfaceC1205450hMi interfaceC1205450hMi = model.h;
        if (interfaceC1205450hMi != null && interfaceC1205450hMi.LIZLLL(model.LIZ())) {
            ((Handler) this.c.getValue()).post(this.d);
        } else {
            ((Handler) this.c.getValue()).postDelayed(this.d, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }
}
