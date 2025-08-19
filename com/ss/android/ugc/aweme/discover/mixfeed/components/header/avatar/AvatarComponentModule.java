package com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar;

import X.C863150Xmo;
import X.C863990XoA;
import X.C864500Xoz;
import X.C864510Xp0;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.presenter.AvatarMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AvatarComponentModule extends BaseSearchComponentModule<SearchCardParams, C863150Xmo> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AvatarComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C863150Xmo> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C863150Xmo>(interfaceC864540Xp3) { // from class: X.0XoH
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C863150Xmo c863150Xmo) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C863150Xmo> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C863990XoA(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new AvatarMobEventPresenter(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f7f);
    }
}
