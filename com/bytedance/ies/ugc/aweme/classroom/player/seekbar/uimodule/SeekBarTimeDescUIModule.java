package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule;

import X.C843100WvZ;
import X.C843180Wvh;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SeekBarTimeDescUIModule extends EPBaseSeekbarUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SeekBarTimeDescUIModule";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final QIPresenter LJIJ() {
        return new C843100WvZ(this.a);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPBaseSeekbarUIModule
    public final int LJIIZILJ() {
        this.a.b.getClass();
        return R.layout.__res_0x7f0d06ba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarTimeDescUIModule(C843180Wvh config) {
        super(R.id.ff__res_0x7f0a27ab, null, config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (this.a.b.a) {
            return 0;
        }
        return 8;
    }
}
