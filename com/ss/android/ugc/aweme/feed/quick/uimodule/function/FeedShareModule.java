package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C030J;
import X.C21607219aV;
import X.C791810Uv2;
import X.C792620UwL;
import X.InterfaceC792550UwE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public class FeedShareModule extends FeedBasicModeModule {
    public final InterfaceC792550UwE a;
    public final QGroupPresenter2 b;
    public final int c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        C792620UwL c792620UwLLIZ;
        QGroupPresenter2 qGroupPresenter2 = this.b;
        InterfaceC792550UwE interfaceC792550UwE = this.a;
        if (interfaceC792550UwE == null) {
            c792620UwLLIZ = null;
        } else {
            c792620UwLLIZ = interfaceC792550UwE.LIZ();
        }
        qGroupPresenter2.addAll(C030J.LIZ(FeedDecoupleScene.FEED_SHARE, new C21607219aV(c792620UwLLIZ)));
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return C791810Uv2.LIZIZ((VideoItemParams) qModel);
        }
        return this.c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedShareModule(InterfaceC792550UwE interfaceC792550UwE) {
        this(R.id.w6m, interfaceC792550UwE.LIZIZ().LIZ.LIZ);
        interfaceC792550UwE.LIZIZ().getClass();
        this.a = interfaceC792550UwE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return C791810Uv2.LIZ(context, viewGroup);
    }

    public FeedShareModule(int i, int i2) {
        super(i);
        this.b = new QGroupPresenter2();
        this.c = i2;
    }
}
