package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1201890hGy;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiMobPresenter extends QFragmentPresenter {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMobPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 583));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.registerBtmPageOnCreate(getFragment(), "a1128.b91781", (String) null);
        C1201890hGy c1201890hGy = (C1201890hGy) this.a.getValue();
        if (c1201890hGy != null) {
            c1201890hGy.b = btmSDK.getPageId(PageFinder.via(getFragment()));
        }
    }
}
