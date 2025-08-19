package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C1167820gO1;
import X.C21629519e6;
import X.C389501Wo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.SearchPhotoAlbumStatusPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumModule extends SearchBaseUIModule {
    public final int i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPhotoAlbumModule";
    }

    public SearchPhotoAlbumModule() {
        super(null, 0, null, null, 15);
        this.i = R.id.s_x_res_0x7f0a7f1a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new SearchPhotoAlbumStatusPresenter());
        qGroupPresenter2.add(new SearchSlidesPhotosPresenter());
        qGroupPresenter2.add(new SearchPhotoAlbumProgressBarPresenter());
        qGroupPresenter2.add(new SearchPhotoAlbumTagPresenter());
        qGroupPresenter2.add(new SearchPhotoAlbumEndMultiPhotoConsumePresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        if (qModel instanceof SearchCardParams) {
            SearchCardParams searchCardParams = (SearchCardParams) qModel;
            if (C21629519e6.LJJJIL(searchCardParams.f8617m)) {
                return 0;
            }
            if (!Intrinsics.areEqual(searchCardParams.q, "dual") || searchCardParams.V.LIZ() == null || (aweme = searchCardParams.f8617m) == null || aweme.getAwemeType() != 68) {
                return 8;
            }
            return 4;
        }
        if (C389501Wo.LIZ) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewStub viewStub = null;
        if (viewGroup != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.i);
        }
        if ((viewStub instanceof ViewStub) && viewStub != null) {
            viewStub.setLayoutInflater(new C1167820gO1(context));
            viewStub.setLayoutResource(R.layout.__res_0x7f0d31a1);
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                return viewInflate;
            }
        }
        return new View(context);
    }
}
