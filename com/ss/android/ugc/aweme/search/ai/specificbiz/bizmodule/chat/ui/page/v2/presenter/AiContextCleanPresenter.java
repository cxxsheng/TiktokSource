package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.C1182004d5;
import X.C1203740hJx;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiContextCleanPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiContextCleanPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 579));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 578));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Boolean> nextLiveData;
        C1203740hJx c1203740hJx = (C1203740hJx) this.a.getValue();
        if (c1203740hJx != null && (nextLiveData = c1203740hJx.g) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C1182004d5(new ALambdaS910S0100000_26(this, 308)));
        }
    }
}
