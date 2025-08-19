package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1401650mTA;
import X.C508120JpX;
import X.C8389039k;
import androidx.fragment.app.Fragment;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsWidgetGuidePresenter extends MomentSyncPresenter {
    public final Lazy n;

    public CloseFriendsWidgetGuidePresenter() {
        super(0);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 177));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        if (C8389039k.LIZ() && (c1401650mTA = this.a.LIZIZ) != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, new C508120JpX(new ALambdaS913S0100000_29(this, BuildConfig.VERSION_CODE)));
        }
    }
}
