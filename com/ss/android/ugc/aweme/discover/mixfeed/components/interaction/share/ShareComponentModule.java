package com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.share;

import X.C864250Xoa;
import X.C864260Xob;
import X.C864500Xoz;
import X.C864510Xp0;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ShareComponentModule extends BaseSearchComponentModule<SearchCardParams, C864250Xoa> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShareComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C864250Xoa> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C864250Xoa>(interfaceC864540Xp3) { // from class: X.0XoY
            public Aweme LIZLLL;
            public String LJ;

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C864250Xoa c864250Xoa) {
                Aweme aweme;
                Aweme aweme2;
                SearchCardParams searchCardParams2 = searchCardParams;
                String strLJ = null;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
                if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null) {
                    strLJ = C877450YNo.LJ(aweme2);
                }
                this.LJ = strLJ;
            }

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                String strLJ;
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                Aweme aweme = newModel.f8617m;
                if (aweme != null) {
                    strLJ = C877450YNo.LJ(aweme);
                } else {
                    strLJ = null;
                }
                if (Intrinsics.areEqual(this.LIZLLL, newModel.f8617m) && Intrinsics.areEqual(this.LJ, strLJ)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C864250Xoa> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C864260Xob(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f85);
    }
}
