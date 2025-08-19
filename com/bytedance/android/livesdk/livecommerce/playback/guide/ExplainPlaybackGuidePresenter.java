package com.bytedance.android.livesdk.livecommerce.playback.guide;

import X.C0OF1;
import X.C0OFQ;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C620210OEe;
import X.C620230OEg;
import X.C620440OFb;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ExplainPlaybackGuidePresenter extends QFragmentPresenter {
    public ExplainPlaybackViewModel a;

    public final void LLJJL() {
        C620210OEe.LIZIZ("ExplainPlaybackGuidePresenter", "hideBigProductCard");
        ECSPService.INSTANCE.setBoolean("ec_commerce_playback_live_guide_show", true);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.a;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, new C620440OFb());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackGuidePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) getQContext().vmOfFragment(ExplainPlaybackViewModel.class);
        this.a = explainPlaybackViewModel;
        if (explainPlaybackViewModel != null) {
            C2308241FGp.LIZ(explainPlaybackViewModel, C620230OEg.LIZ(getQContext()), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.guide.ExplainPlaybackGuidePresenter.onBind.1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF1) obj).LIZJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0OF1) obj).LIZJ = (C0OFQ) obj2;
                }
            }, new ALambdaS898S0100000_14(this, 87));
        }
    }
}
