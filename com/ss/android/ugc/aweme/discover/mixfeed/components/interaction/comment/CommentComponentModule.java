package com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.comment;

import X.C864280Xod;
import X.C864310Xog;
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
public class CommentComponentModule extends BaseSearchComponentModule<SearchCardParams, C864310Xog> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C864310Xog> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C864310Xog>(interfaceC864540Xp3) { // from class: X.0Xof
            public Aweme LIZLLL;
            public String LJ;

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C864310Xog c864310Xog) {
                Aweme aweme;
                Aweme aweme2;
                SearchCardParams searchCardParams2 = searchCardParams;
                String strLIZ = null;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
                if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null) {
                    strLIZ = C877450YNo.LIZ(aweme2);
                }
                this.LJ = strLIZ;
            }

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                String strLIZ;
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                Aweme aweme = newModel.f8617m;
                if (aweme != null) {
                    strLIZ = C877450YNo.LIZ(aweme);
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(this.LIZLLL, newModel.f8617m) && Intrinsics.areEqual(this.LJ, strLIZ)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C864310Xog> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C864280Xod(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f7d);
    }
}
