package com.ss.android.ugc.aweme.feed.pick;

import X.C2248551Css;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomPresenter;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomTempPresenter;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class QFeedBottomModule extends BaseFeedRootSubModule {
    public final View b;
    public final List<QUIModule> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QFeedBottomModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2248551Css c2248551Css = C2248551Css.LIZIZ;
        if (c2248551Css.LJIILJJIL()) {
            if (c2248551Css.LJIILL()) {
                return new QPadFeedBottomPresenter(this.b);
            }
            return new QPadFeedBottomTempPresenter(this.b);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public QFeedBottomModule(View root, List<? extends QUIModule> list, FeedRootModuleConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = root;
        this.c = list;
    }
}
