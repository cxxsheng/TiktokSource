package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct.presenter;

import X.C1200500hEj;
import X.C1207240hPb;
import X.C778602uD;
import X.C882050YcC;
import X.RunnableC887300Ykf;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct.presenter.AiVideoStructAutoHidePresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiVideoStructAutoHidePresenter extends C882050YcC<C1207240hPb<C778602uD>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy((AiVideoStructAutoHidePresenter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct.presenter.AiVideoStructAutoHidePresenter$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AiVideoStructAutoHidePresenter$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final RunnableC887300Ykf d = new Runnable() { // from class: X.0Ykf
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            FeedStructModel feedStructModel;
            AiVideoStructAutoHidePresenter aiVideoStructAutoHidePresenter = this.a;
            C1207240hPb c1207240hPb = (C1207240hPb) aiVideoStructAutoHidePresenter.b;
            if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null && aiVideoStructAutoHidePresenter.hasBind()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideRunnable run ");
                sb.append(feedStructModel.getId());
                C1200500hEj.LIZJ("AiVideoStructAutoHide", StringBuilderCache.release(sb));
                FlatFeedModelToListHelperKt.LJIIIIZZ(feedStructModel.getFeedModel()).LIZ(feedStructModel).remove();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String id;
        FeedStructModel feedStructModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind ");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LIZJ("AiVideoStructAutoHide", StringBuilderCache.release(sb));
        super.onUnBind();
        QmiHandler.removeCallbacks2((Handler) this.c.getValue(), this.d);
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C778602uD> model) {
        String id;
        FeedStructModel feedStructModel;
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind ");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
            id = feedStructModel.getId();
        } else {
            id = null;
        }
        sb.append(id);
        C1200500hEj.LIZJ("AiVideoStructAutoHide", StringBuilderCache.release(sb));
        ((Handler) this.c.getValue()).postDelayed(this.d, PageSessionHandleDelay.DEFAULT);
    }
}
