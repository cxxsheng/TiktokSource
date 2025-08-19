package com.ss.android.ugc.aweme.base.module.photoalbum2;

import X.C1167820gO1;
import X.C850710XIs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumTextCopyButtonModule extends SearchBaseUIModule {
    public final int i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPhotoAlbumTextCopyButtonModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchVideoTextCopyPresenter();
    }

    public SearchPhotoAlbumTextCopyButtonModule() {
        super(null, 0, null, null, 15);
        this.i = R.id.w3q;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        View viewInflate;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.i);
        } else {
            viewStub = null;
        }
        if ((viewStub instanceof ViewStub) && viewStub != null) {
            viewStub.setLayoutInflater(new C1167820gO1(context));
            viewStub.setLayoutResource(R.layout.__res_0x7f0d3033);
            viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                layoutParams2 = viewInflate.getLayoutParams();
            }
        } else {
            viewInflate = null;
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.goneBottomMargin = C850710XIs.LIZJ(8);
        }
        if (viewInflate == null) {
            return new Space(context);
        }
        return viewInflate;
    }
}
