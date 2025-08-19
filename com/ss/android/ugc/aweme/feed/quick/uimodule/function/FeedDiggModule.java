package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C21607119aU;
import X.C792610UwK;
import X.C814920VrD;
import X.InterfaceC792540UwD;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public class FeedDiggModule extends FeedBasicModeModule {
    public C21607119aU a;
    public final QGroupPresenter2 b;
    public final int c;
    public final InterfaceC792540UwD d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        C792610UwK c792610UwKLIZ;
        QGroupPresenter2 qGroupPresenter2 = this.b;
        if (this.a == null) {
            InterfaceC792540UwD interfaceC792540UwD = this.d;
            if (interfaceC792540UwD == null) {
                c792610UwKLIZ = null;
            } else {
                c792610UwKLIZ = interfaceC792540UwD.LIZ();
            }
            this.a = new C21607119aU(c792610UwKLIZ);
        }
        qGroupPresenter2.addAll(C814920VrD.LIZIZ(this.a));
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return C814920VrD.LIZJ((VideoItemParams) qModel);
        }
        return this.c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedDiggModule(InterfaceC792540UwD interfaceC792540UwD) {
        this(R.id.f6p, interfaceC792540UwD.LIZIZ().LIZ.LIZ);
        interfaceC792540UwD.LIZIZ().getClass();
        this.d = interfaceC792540UwD;
    }

    public FeedDiggModule(int i, int i2) {
        super(i);
        this.b = new QGroupPresenter2();
        this.c = i2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        if (FeedLargeScreenAdaption.LIZ() && (this.uiManager.rootView() instanceof ViewGroup)) {
            return C814920VrD.LIZ(context, (ViewGroup) this.uiManager.rootView());
        }
        return C814920VrD.LIZ(context, viewGroup);
    }
}
