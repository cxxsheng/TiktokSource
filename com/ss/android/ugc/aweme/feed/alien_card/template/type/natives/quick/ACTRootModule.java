package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1675240taR;
import X.C1675280taV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ACTRootModule extends QUIModule {
    public final View a;
    public final ViewGroup b;
    public final C1675280taV c;
    public final Lazy d;
    public final Lazy e;
    public final C1675240taR f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ACTRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QGroupPresenter) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0taR] */
    public ACTRootModule(View quickRoot, ViewGroup holderView, C1675280taV actUIManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(actUIManager, "actUIManager");
        this.a = quickRoot;
        this.b = holderView;
        this.c = actUIManager;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 287));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 286));
        this.f = new FeedKtAsyncPresenter() { // from class: X.0taR
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                VideoItemParams videoItemParams;
                super.mustBind(qModel, qUIManager);
                C1675280taV c1675280taV = this.q.c;
                if (qModel instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) qModel;
                } else {
                    videoItemParams = null;
                }
                c1675280taV.LIZLLL = videoItemParams;
                c1675280taV.LIZIZ = C1675200taN.LIZ(LJJIZ().getAweme());
                this.q.c.LJ.clear();
            }
        };
    }
}
