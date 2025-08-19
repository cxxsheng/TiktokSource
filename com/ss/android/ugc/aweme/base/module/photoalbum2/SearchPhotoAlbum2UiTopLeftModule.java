package com.ss.android.ugc.aweme.base.module.photoalbum2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbum2UiTopLeftModule extends SearchBaseUIModule {
    public final int i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchPhotoAlbum2UiTopLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xij
            public C865800Xr5 i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Video video;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(model, "model");
                List<VideoTag> videoTags = null;
                if (this.i == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.w_7_res_0x7f0a97fb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.lk0)) != null) {
                        this.i = new C865800Xr5(viewGroup, null, null, null);
                    } else {
                        Lazy lazy = SearchTool.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[onBindSafe] videoLayout==null! r:");
                        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        SearchTool.LIZLLL(new Exception(StringBuilderCache.release(sb)));
                    }
                }
                C865800Xr5 c865800Xr5 = this.i;
                if (c865800Xr5 != null) {
                    Aweme aweme = model.f8617m;
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        videoTags = video.getVideoTags();
                    }
                    c865800Xr5.LIZ(model.f8617m, videoTags);
                    c865800Xr5.LIZLLL();
                }
                if (model.f8615J != null) {
                    C864710XpK.LJI(this.i, model.f8617m);
                }
            }
        };
    }

    public SearchPhotoAlbum2UiTopLeftModule() {
        super(null, 0, null, null, 15);
        this.i = R.id.w3s;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.a;
        if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.i)) == null) {
            return new Space(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
