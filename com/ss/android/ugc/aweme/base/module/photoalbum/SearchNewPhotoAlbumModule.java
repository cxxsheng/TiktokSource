package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C861040XjP;
import X.C861960Xkt;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SearchNewPhotoAlbumModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchNewPhotoAlbumModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (SearchAlbumStyleAB.LIZLLL()) {
            qGroupPresenter2.add(new SearchNewGridPhotosPresenter());
        }
        if (SearchAlbumStyleAB.LJ()) {
            qGroupPresenter2.add(new SearchNewSlidesPhotosPresenter());
        }
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_search_mob_video_show"))) {
            qGroupPresenter2.add(new C861960Xkt());
        }
        return qGroupPresenter2;
    }

    public SearchNewPhotoAlbumModule(View view) {
        super(view, 0, null, null, 14);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof SearchCardParams) {
            if (C861040XjP.LIZ(((SearchCardParams) qModel).f8617m)) {
                return super.visibility(qModel);
            }
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchAlbumStyleAB.LIZLLL()) {
            i = R.layout.__res_0x7f0d316f;
        } else {
            i = R.layout.__res_0x7f0d3170;
        }
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, i);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 16;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, marginLayoutParams);
        }
        return viewLJIIZILJ;
    }
}
