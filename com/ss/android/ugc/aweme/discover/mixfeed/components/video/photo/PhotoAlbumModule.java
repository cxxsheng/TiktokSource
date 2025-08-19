package com.ss.android.ugc.aweme.discover.mixfeed.components.video.photo;

import X.C1167820gO1;
import X.C21629519e6;
import X.C866660XsT;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PhotoAlbumModule<S> extends BaseSearchComponentModule<S, C866660XsT> {
    public final int l;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoAlbumModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new PhotoAlbumPlayPresenter(LJJIII()));
        qGroupPresenter2.add(new PhotoAlbumTagPresenter(LJJIII()));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final int LJJIFFI(C866660XsT c866660XsT) {
        C866660XsT c866660XsT2 = c866660XsT;
        if (c866660XsT2 != null && C21629519e6.LJJJIL(c866660XsT2.a)) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoAlbumModule(InterfaceC864540Xp3 bizProcessor, InterfaceC864550Xp4 modelProvider) {
        super(bizProcessor, null, -1, modelProvider, 26);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.l = R.id.s_x_res_0x7f0a7f1a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewStub viewStub = null;
        if (viewGroup != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.l);
        }
        if ((viewStub instanceof ViewStub) && viewStub != null) {
            viewStub.setLayoutInflater(new C1167820gO1(context));
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2f8a);
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                return viewInflate;
            }
        }
        return new View(context);
    }
}
