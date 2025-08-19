package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detailpage.base.business.BaseDetailRootModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoCutDetailRootModule extends BaseDetailRootModule {
    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final int LJIJJLI() {
        return R.layout.__res_0x7f0d0b02;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoCutDetailRootModule";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCutDetailRootModule(Function0<Unit> initData) {
        super(initData);
        Intrinsics.checkNotNullParameter(initData, "initData");
    }
}
