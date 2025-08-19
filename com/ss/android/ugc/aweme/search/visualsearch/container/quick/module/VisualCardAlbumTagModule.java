package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import X.C870700Xyz;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisualCardAlbumTagModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardAlbumTagModule";
    }

    public VisualCardAlbumTagModule() {
        super(R.id._00__res_0x7f0aafc5);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchCardBasePresenter() { // from class: X.08hU
            @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
            public final void Y(SearchCardStaggerModel model) {
                List<ImageUrlStruct> list;
                Intrinsics.checkNotNullParameter(model, "model");
                View viewViewNullable = getQuery().find(R.id.xdu).viewNullable();
                Aweme aweme = model.f8617m;
                if (C21629519e6.LJJJIL(aweme) && aweme != null && (list = aweme.images) != null && list.size() > 0) {
                    PhotosService.LIZIZ.LJJIJL(viewViewNullable, aweme);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3232, viewGroup, false);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xdu) != null) {
            C870700Xyz.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, SearchTools.LJII(20), SearchTools.LJII(20), 0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
