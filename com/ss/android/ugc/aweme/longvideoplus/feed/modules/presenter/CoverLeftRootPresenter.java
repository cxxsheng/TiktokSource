package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C2300908tA;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class CoverLeftRootPresenter extends C2300908tA {
    @Override // X.C2300908tA, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        ((Query) LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 469)).getValue()).find(R.id.nv7).gone();
    }
}
