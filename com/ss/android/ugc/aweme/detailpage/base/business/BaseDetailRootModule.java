package com.ss.android.ugc.aweme.detailpage.base.business;

import X.AbstractC2239808jJ;
import com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule;
import com.ss.android.ugc.aweme.detailpage.base.components.title.BaseTitleModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBottomActionModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailContentModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseDetailRootModule extends BaseDetailModule {
    public final Function0<Unit> b;
    public final List<QUIModule> c;

    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final AbstractC2239808jJ LJIJ() {
        return new BaseDetailRootPresenter(this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ((ArrayList) this.c).add(new BaseTitleModule(0));
        ((ArrayList) this.c).add(new NewVideoCutDetailHeaderListModule());
        ((ArrayList) this.c).add(new VideoCutDetailContentModule());
        ((ArrayList) this.c).add(new VideoCutDetailBottomActionModule());
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDetailRootModule(Function0<Unit> initData) {
        super(0);
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.b = initData;
        this.c = new ArrayList();
    }
}
