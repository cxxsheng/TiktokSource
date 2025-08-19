package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph;

import X.C863170Xmq;
import X.C864570Xp6;
import X.C865660Xqr;
import X.InterfaceC864530Xp2;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.HashTagMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.ParagraphDisplayPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.ParagraphMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.SearchWordMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ParagraphTextComponentModule<S> extends BaseSearchComponentModule<S, C865660Xqr> {
    public SearchWordMobEventPresenter<S> l;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        InterfaceC864550Xp4<S, C865660Xqr> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ParagraphDisplayPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new C863170Xmq(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new HashTagMobEventPresenter(interfaceC864550Xp4LJJIII));
        SearchWordMobEventPresenter<S> searchWordMobEventPresenter = new SearchWordMobEventPresenter<>(interfaceC864550Xp4LJJIII);
        this.l = searchWordMobEventPresenter;
        qGroupPresenter2.add(searchWordMobEventPresenter);
        qGroupPresenter2.add(new ParagraphMobEventPresenter(interfaceC864550Xp4LJJIII));
        qGroupPresenter2.add(new C864570Xp6(interfaceC864550Xp4LJJIII, (InterfaceC864530Xp2) this.k.getValue()));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphTextComponentModule(InterfaceC864540Xp3<S, C865660Xqr> bizProcessor, View view) {
        super(bizProcessor, view, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f84);
    }
}
