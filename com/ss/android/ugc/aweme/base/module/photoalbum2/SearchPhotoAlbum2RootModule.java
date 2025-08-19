package com.ss.android.ugc.aweme.base.module.photoalbum2;

import X.C1181120gjT;
import X.C861700XkT;
import X.C864720XpL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumModule;
import com.ss.android.ugc.aweme.base.module.photoalbum2.GeneralSearchSoAlbumExp;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoPlayMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoBottomBarModule;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoHotSearchBarModule;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoMixEnterModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoClickGuideModule;
import com.ss.android.ugc.aweme.base.module.press.VideoPressTapPresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbum2RootModule extends SearchBaseUIModule {
    public final List<QUIModule> i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPhotoAlbum2RootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new VideoPressTapPresenter());
        ScrollStatePresenter scrollStatePresenter = new ScrollStatePresenter();
        LJJ(scrollStatePresenter);
        qGroupPresenter2.add(scrollStatePresenter);
        SearchVideoPlayerPresenter searchVideoPlayerPresenter = new SearchVideoPlayerPresenter();
        LJJ(searchVideoPlayerPresenter);
        qGroupPresenter2.add(searchVideoPlayerPresenter);
        qGroupPresenter2.add(new SearchVideoMobPresenter());
        qGroupPresenter2.add(new SearchVideoPlayMobPresenter());
        qGroupPresenter2.add(new C861700XkT());
        SearchBasePresenter searchBasePresenter = new SearchBasePresenter() { // from class: X.0XiX
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                int i;
                Intrinsics.checkNotNullParameter(model, "model");
                boolean zLIZIZ = GeneralSearchSoAlbumExp.LIZIZ(model);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onBindSafe] view:");
                sb.append(getView().hashCode());
                sb.append(" ok:");
                sb.append(zLIZIZ);
                sb.append(' ');
                sb.append(C0YYD.LIZ(model.f8617m));
                C1181120gjT.LIZ("SearchPhotoAlbum2Pre", StringBuilderCache.release(sb));
                View view = getView();
                if (zLIZIZ) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
        };
        LJJ(searchBasePresenter);
        qGroupPresenter2.add(searchBasePresenter);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof SearchCardParams) {
            Lazy lazy = GeneralSearchSoAlbumExp.LIZ;
            if (!GeneralSearchSoAlbumExp.LIZIZ((SearchCardParams) qModel)) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPhotoAlbum2RootModule(View rootView, SearchCardParams searchCardParams) {
        super(null, 0, null, searchCardParams, 7);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SearchPhotoAlbumModule());
        arrayList.add(new SearchPhotoAlbum2UIModule());
        arrayList.add(new SearchVideoBottomBarModule(R.id.w3o, CollectionsKt__CollectionsKt.listOf((Object[]) new SearchPriorityModule[]{new SearchVideoMixEnterModule(), new SearchVideoHotSearchBarModule()})));
        arrayList.add(new SearchVideoClickGuideModule());
        this.i = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        C864720XpL c864720XpL;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3031);
        SearchCardParams searchCardParams = this.b;
        Integer numValueOf = null;
        if (searchCardParams != null) {
            c864720XpL = searchCardParams.f8615J;
            if (c864720XpL != null) {
                c864720XpL.LJIIIZ(viewLJIIZILJ);
            }
        } else {
            c864720XpL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreateView] delegate:");
        if (c864720XpL != null) {
            numValueOf = Integer.valueOf(c864720XpL.hashCode());
        }
        sb.append(numValueOf);
        sb.append(" inflate:");
        sb.append(viewLJIIZILJ.hashCode());
        sb.append(" parent:");
        sb.append(viewGroup);
        C1181120gjT.LIZ("SearchPhotoAlbumModule2", StringBuilderCache.release(sb));
        return viewLJIIZILJ;
    }
}
