package com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.uimodule;

import X.C21621719cq;
import X.C791470UuU;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedMuteCoverModule extends FeedBasicModeModule {
    public static final /* synthetic */ int b = 0;
    public final FeedMuteCoverPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMuteCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedMuteCoverModule(boolean z) {
        super(R.id._4ld_res_0x7f0ac674);
        this.a = new FeedMuteCoverPresenter(z, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (C21621719cq.LJIJ(qModel)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C791470UuU.LIZ(context, viewGroup);
    }
}
