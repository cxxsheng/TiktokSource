package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C817060Vuf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public class FeedAvatarModule extends FeedBasicModeModule {
    public final int a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAvatarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return C817060Vuf.LIZJ();
    }

    public FeedAvatarModule(int i) {
        super(R.id.be5);
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return C817060Vuf.LIZ((VideoItemParams) qModel);
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return C817060Vuf.LIZIZ(context, viewGroup);
    }
}
