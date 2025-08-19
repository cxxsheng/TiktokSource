package com.ss.android.ugc.aweme.base.module.photoalbum2;

import X.C1167820gO1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbum2UIModule extends SearchBaseUIModule {
    public final int i;
    public final List<QUIModule> j;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPhotoAlbum2UIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QGroupPresenter2();
    }

    public SearchPhotoAlbum2UIModule() {
        super(null, 0, null, null, 15);
        this.i = R.id.s_2_res_0x7f0a7f1f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SearchPhotoAlbum2UiTopLeftModule());
        arrayList.add(new SearchPhotoAlbumTextCopyButtonModule());
        this.j = arrayList;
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
            viewStub.setLayoutResource(R.layout.__res_0x7f0d3032);
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                return viewInflate;
            }
        }
        return new Space(context);
    }
}
