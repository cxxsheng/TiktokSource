package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C815040VrP;
import X.C818150VwQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedVideoMusicBlockModule extends QUIModule {
    public static final /* synthetic */ int b = 0;
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoMusicBlockModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818150VwQ() { // from class: X.0Uu7
            @Override // X.C818150VwQ
            public final void observeVM(Fragment fragment) {
            }

            @Override // X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoMusicBlockModule(View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            return 0;
        }
        return C815040VrP.LIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
