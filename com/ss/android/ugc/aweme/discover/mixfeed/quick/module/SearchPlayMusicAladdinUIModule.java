package com.ss.android.ugc.aweme.discover.mixfeed.quick.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicAladdinPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SearchPlayMusicAladdinUIModule extends QUIModule {
    public final FrameLayout a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPlayMusicAladdinUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchPlayMusicAladdinPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SearchPlayMusicCoverSwiperUIModule());
        arrayList.add(new SearchPlayMusicInfoUIModule());
        arrayList.add(new SearchPlayMusicProgressBarUIModule());
        arrayList.add(new SearchPlayMusicListInfoUIModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlayMusicAladdinUIModule(FrameLayout itemView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
