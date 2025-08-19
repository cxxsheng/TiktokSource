package com.ss.android.ugc.aweme.base.module.player.widget.tag;

import X.C0Y5K;
import X.C331401Af;
import X.C862710Xm6;
import X.C863280Xn1;
import X.C863580XnV;
import X.C863680Xnf;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.GsonKt;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoJxTagMobPresenter;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoTagModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoTagModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.LEFT_TOP_TAG;
    }

    public SearchVideoTagModule() {
        super(0, 3);
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.LEFT_TOP_TAG.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C862710Xm6());
        if (JXBrandExposeServiceImpl.LJ().isEnable()) {
            qGroupPresenter2.add(new SearchVideoJxTagMobPresenter());
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        Aweme aweme;
        C863580XnV c863580XnV;
        C863680Xnf c863680Xnf;
        SearchCardParams searchCardParams = null;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null) {
            return 8;
        }
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.module.player.newplayer.config.SPlayerConfigProvider");
        C865830Xr8 config = ((InterfaceC863380XnB) qModel).getConfig();
        if (config != null && (c863580XnV = config.LIZ) != null && (c863680Xnf = c863580XnV.LIZIZ) != null && c863680Xnf.b != null) {
            return 8;
        }
        if (C863280Xn1.LIZ && aweme.videoFullText != null && C331401Af.LIZ == 1) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        if (GsonKt.INSTANCE.isFieldDirty(dirtyFields, data.getVideo(), (SearchVideoTagModule$onPatchDataMerged$1) new Function1<Set<? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoTagModule$onPatchDataMerged$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Set<? extends String> set) {
                Set<? extends String> it = set;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.contains("tags"));
            }
        })) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
