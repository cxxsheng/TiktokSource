package com.ss.android.ugc.aweme.base.module.desc.component;

import X.C861880Xkl;
import X.C863170Xmq;
import X.C864510Xp0;
import X.C864570Xp6;
import X.C865660Xqr;
import X.InterfaceC864530Xp2;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.ParagraphTextComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.HashTagMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.ParagraphDisplayPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.ParagraphMobEventPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchTextParagraphModule extends ParagraphTextComponentModule<SearchCardParams> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchTextParagraphModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C865660Xqr> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C865660Xqr>(interfaceC864540Xp3) { // from class: X.0Xol
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C865660Xqr c865660Xqr) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                Integer numValueOf;
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                Aweme aweme = this.LIZLLL;
                Integer numValueOf2 = null;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(System.identityHashCode(aweme));
                } else {
                    numValueOf = null;
                }
                Aweme aweme2 = newModel.f8617m;
                if (aweme2 != null) {
                    numValueOf2 = Integer.valueOf(System.identityHashCode(aweme2));
                }
                return Intrinsics.areEqual(numValueOf, numValueOf2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.ParagraphTextComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (!SearchMaskMobConfig.LIZIZ()) {
            return super.presenter();
        }
        InterfaceC864550Xp4<SearchCardParams, C865660Xqr> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ParagraphDisplayPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new C863170Xmq(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new HashTagMobEventPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new ParagraphMobEventPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new C864570Xp6(interfaceC864550Xp4LJJIII, (InterfaceC864530Xp2) this.k.getValue()));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTextParagraphModule(C861880Xkl bizProcessor, View view) {
        super(bizProcessor, view);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.ParagraphTextComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f9b);
    }
}
