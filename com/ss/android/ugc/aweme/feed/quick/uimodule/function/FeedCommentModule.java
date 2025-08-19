package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C030J;
import X.C1077430e2E;
import X.C792590UwI;
import X.C792740UwX;
import X.InterfaceC792530UwC;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedCommentModule extends FeedBasicModeModule {
    public C1077430e2E a;
    public final QGroupPresenter2 b;
    public final int c;
    public final InterfaceC792530UwC d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        C792590UwI c792590UwILIZ;
        QGroupPresenter2 qGroupPresenter2 = this.b;
        if (this.a == null) {
            InterfaceC792530UwC interfaceC792530UwC = this.d;
            if (interfaceC792530UwC == null) {
                c792590UwILIZ = null;
            } else {
                c792590UwILIZ = interfaceC792530UwC.LIZ();
            }
            this.a = new C1077430e2E(c792590UwILIZ);
        }
        C1077430e2E mainPresenter = this.a;
        int i = C792740UwX.LIZ;
        Intrinsics.checkNotNullParameter(mainPresenter, "mainPresenter");
        qGroupPresenter2.addAll(C030J.LIZ(FeedDecoupleScene.FEED_COMMENT, mainPresenter));
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            return C792740UwX.LIZJ((VideoItemParams) qModel);
        }
        return this.c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedCommentModule(InterfaceC792530UwC interfaceC792530UwC) {
        this(R.id.comment_layout, interfaceC792530UwC.LIZIZ().LIZ.LIZ);
        interfaceC792530UwC.LIZIZ().getClass();
        this.d = interfaceC792530UwC;
    }

    public FeedCommentModule(int i, int i2) {
        super(i);
        this.b = new QGroupPresenter2();
        this.c = i2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        if (FeedLargeScreenAdaption.LIZ() && (this.uiManager.rootView() instanceof ViewGroup)) {
            return C792740UwX.LIZIZ(context, (ViewGroup) this.uiManager.rootView());
        }
        return C792740UwX.LIZIZ(context, viewGroup);
    }
}
