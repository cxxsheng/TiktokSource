package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2344961Gjz;
import X.C321390Cc2;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListTopModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$14 extends FunctionReferenceImpl implements Function1<C2344961Gjz, Unit> {
    public LivePromotionListGroupPresenter$observeData$14(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "showUserChooseEntryView", "showUserChooseEntryView(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$NotifyLoadUserChooseStoreEntryEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344961Gjz c2344961Gjz) throws JSONException {
        invoke2(c2344961Gjz);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344961Gjz p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final LivePromotionListGroupPresenter livePromotionListGroupPresenter = (LivePromotionListGroupPresenter) this.receiver;
        View view = livePromotionListGroupPresenter.j;
        if (view != null) {
            view.setVisibility(0);
        } else {
            View viewInflate = ((ViewStub) livePromotionListGroupPresenter.getQuery().find(R.id.u3_).view()).inflate();
            if (viewInflate != null) {
                C321390Cc2.LIZIZ(viewInflate, null, null, new ALambdaS935S0100000_51(livePromotionListGroupPresenter, 73));
                livePromotionListGroupPresenter.j = viewInflate;
            }
        }
        livePromotionListGroupPresenter.getQContext().getUiManager().setVisibility(LivePromotionListTopModule.class, 8);
        livePromotionListGroupPresenter.getQContext().getUiManager().unbind(LivePromotionListTopModule.class);
        AsyncTaskKt.asyncEventWithoutLibra("ECBackStoreEntryShowEvent", new Runnable() { // from class: X.1GkL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C622230OLy c622230OLy = new C622230OLy("livesdk_back_store_button_show", livePromotionListGroupPresenter.LLJJL().hl1());
                c622230OLy.LIZJ("store_id", livePromotionListGroupPresenter.LLJLIL().LJLJLLL());
                c622230OLy.LJII(null);
            }
        });
    }
}
