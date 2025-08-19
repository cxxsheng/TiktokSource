package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1654000t2B;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StoryRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final View b;
    public final LegacyParams c;
    public final boolean d;
    public final QGroupPresenter2 e;
    public final ArrayList<InterfaceC1653790t1q> f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (this.d) {
            C1654000t2B.LIZ(this, arrayList, this.f);
        } else {
            arrayList.add(new FeedCoverModule(this.a, R.id.if4));
        }
        arrayList.add(new FeedLongPressLayoutModule(this.c));
        arrayList.add(new FeedStickerModule(R.id.ikp, this.c, this.a));
        arrayList.add(FeedPinchService.INSTANCE.getPinchPagePausedImageModule(R.id.if4));
        if (this.d) {
            C1654000t2B.LIZIZ(this, arrayList, this.f);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1653570t1U
    public final void LJIILIIL(InterfaceC1653790t1q buildSubModuleListener) {
        Intrinsics.checkNotNullParameter(buildSubModuleListener, "buildSubModuleListener");
        this.f.add(buildSubModuleListener);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryRootModule(View rootView, View quickRoot, LegacyParams legacyParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = rootView;
        this.b = quickRoot;
        this.c = legacyParams;
        this.d = true;
        this.e = new QGroupPresenter2();
        this.f = new ArrayList<>();
        Iterator<T> it = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJI().iterator();
        while (it.hasNext()) {
            this.e.add((QIPresenter) it.next());
        }
    }
}
