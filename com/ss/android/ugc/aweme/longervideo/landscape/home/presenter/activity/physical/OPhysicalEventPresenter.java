package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.physical;

import X.C2304908to;
import X.C2331008y1;
import X.C23529093s;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OPhysicalEventPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPhysicalEventPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 402));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        QArchLiveData<C2331008y1> qArchLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            LLJLLL().z.observe(getQContext().lifecycleOwner(), new C2304908to(new ALambdaS888S0100000_4(this, 494)), false);
            LLJLLL().i.observe(getQContext().lifecycleOwner(), new C2304908to(new ALambdaS888S0100000_4(this, 495)), true);
            C23529093s c23529093s = (C23529093s) this.u.getValue();
            if (c23529093s != null && (qArchLiveData = c23529093s.v) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), new C2304908to(new ALambdaS477S0200000_4(aweme, this, 74)));
            }
            LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2304908to(new ALambdaS888S0100000_4(this, 496)));
        }
    }
}
