package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common;

import X.C815100VrV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class SimpleUIModule extends QUIModule {
    public final View a;
    public final String b;
    public final FeedPlayerModule c;
    public final FeedCoverModule d;
    public final QGroupPresenter e;

    public List<QUIModule> LJIIZILJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.d);
        arrayList.add(this.c);
        List<QUIModule> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            arrayList.addAll(listLJIIZILJ);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleUIModule(View quickRoot, String eventType, FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        this.a = quickRoot;
        this.b = eventType;
        this.c = playerModule;
        this.d = coverModule;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ViewHolderAdaptationPresenter(quickRoot));
        qGroupPresenter.add(new C815100VrV());
        qGroupPresenter.add(new FeedBottomMaskPresenter());
        this.e = qGroupPresenter;
    }
}
