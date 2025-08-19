package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BottomVideoInfoPanelModule extends BaseLVRecommendModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BottomVideoInfoPanelModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseLVRecommendModule[]{new LVideoBottomVideoInfoPanelModule(), new SeriesBottomVideoInfoPanelModule()});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomVideoInfoPanelModule(View rootView) {
        super(0, 3);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
