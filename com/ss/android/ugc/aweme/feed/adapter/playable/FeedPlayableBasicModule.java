package com.ss.android.ugc.aweme.feed.adapter.playable;

import X.C815100VrV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomShareCompleteModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPlayableBasicModule extends QUIModule {
    public final View a;
    public final LegacyParams b;
    public final FeedCoverModule c;
    public final QGroupPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPlayableBasicModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FeedLongPressLayoutModule(this.b));
        arrayList.add(this.c);
        arrayList.add(NunkiKt.LJ(new FeedBottomShareCompleteModule(), "FeedBottomShareCompleteModule"));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayableBasicModule(View quickRoot, LegacyParams legacyParams, FeedCoverModule coverModule) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        this.a = quickRoot;
        this.b = legacyParams;
        this.c = coverModule;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ViewHolderAdaptationPresenter(quickRoot));
        qGroupPresenter.add(new C815100VrV());
        this.d = qGroupPresenter;
    }
}
