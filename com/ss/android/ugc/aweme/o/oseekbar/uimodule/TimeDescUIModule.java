package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import X.C1366230lY2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TimeDescUIModule extends BaseOSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TimeDescUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final QIPresenter LJIJ() {
        return new C1366230lY2(this.a);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.uimodule.BaseOSeekbarUIModule
    public final int LJIIZILJ() {
        Integer num;
        TimeDescConfig timeDescConfig = this.a.getTimeDescConfig();
        if (timeDescConfig != null && (num = timeDescConfig.a) != null) {
            return num.intValue();
        }
        return R.layout.__res_0x7f0d276c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeDescUIModule(OSeekbarConfig config) {
        super(R.id.srh, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
