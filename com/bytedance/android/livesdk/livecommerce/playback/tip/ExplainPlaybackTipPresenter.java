package com.bytedance.android.livesdk.livecommerce.playback.tip;

import X.C0OF1;
import X.C2308241FGp;
import X.C620230OEg;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ExplainPlaybackTipPresenter extends QFragmentPresenter {
    public ExplainPlaybackViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackTipPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) getQContext().vmOfFragment(ExplainPlaybackViewModel.class);
        this.a = explainPlaybackViewModel;
        if (explainPlaybackViewModel != null) {
            C2308241FGp.LIZ(explainPlaybackViewModel, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.tip.ExplainPlaybackTipPresenter.onBind.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF1) obj).LJI;
                }
            }, new ALambdaS898S0100000_14(this, 111));
        }
    }
}
