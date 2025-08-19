package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.feed;

import X.C03MN;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C20273214Ed;
import X.C857510Xdi;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DDPPauseFeedBottomBtnPresenter extends FeedBottomBtnTemplatePresenter {
    public C1229180hyz A;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DDPPauseFeedBottomBtnPresenter(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QArchLiveData<Aweme> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1229180hyz c1229180hyzLIZIZ = C1229170hyy.LIZIZ(fragment);
        this.A = c1229180hyzLIZIZ;
        if (c1229180hyzLIZIZ != null && (qArchLiveData = c1229180hyzLIZIZ.b) != null) {
            qArchLiveData.observe(fragment, new C03MN(new ALambdaS906S0100000_22(this, 357)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJZ(TriggerStrategy triggerStrategy, BtnShowResult result) {
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        Intrinsics.checkNotNullParameter(result, "result");
        C1229180hyz c1229180hyz = this.A;
        if (c1229180hyz != null) {
            String strMessage = result.message();
            Intrinsics.checkNotNullParameter(strMessage, "<set-?>");
            c1229180hyz.d = strMessage;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLI(View view, C20273214Ed config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        C857510Xdi c857510Xdi = new C857510Xdi();
        c857510Xdi.LIZ = Boolean.TRUE;
        C2VariableStore.INSTANCE.getClass();
        c857510Xdi.LIZIZ = C2VariableStore.LJII();
        DetailPagePanelProxy.LJIIL(getQContext().activity(), LJJIZ(), "click_recommend_button", c857510Xdi);
    }
}
