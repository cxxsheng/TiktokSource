package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule;

import X.C843120Wvb;
import X.C843180Wvh;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EPSeekbarUIModule extends EPBaseSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EPSeekbarUIModule";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final QIPresenter LJIJ() {
        return new C843120Wvb(this.a);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final int LJIIZILJ() {
        this.a.a.getClass();
        return R.layout.__res_0x7f0d06b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPSeekbarUIModule(C843180Wvh config) {
        super(R.id.ff9, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
