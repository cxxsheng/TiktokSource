package com.ss.android.ugc.aweme.teen.commonfeed.pinch;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.teen.base.quick.container.TeenModule;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class TeenCleanModeControlModule extends TeenModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenCleanModeControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public TeenCleanModeControlModule() {
        super(null);
        this.b = Integer.valueOf(R.layout.__res_0x7f0d3635);
        this.c = AFLambdaS300S0000000_4.get$arr$(950);
    }
}
