package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C21629419e5;
import X.C861040XjP;
import X.C861580XkH;
import X.C862500Xll;
import X.C870870XzG;
import X.InterfaceC871420Y0j;
import android.os.Message;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.widget.SearchHorizontalSlideAlbumLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public final class SearchNewSlidesPhotosPresenter extends SearchBasePresenter implements WeakHandler.IHandler {
    public SearchHorizontalSlideAlbumLayout i;
    public final SearchPhotoAlbumOptHelper j = new SearchPhotoAlbumOptHelper();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 39));
    public C862500Xll l;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.j;
        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.i;
        Aweme aweme = getAweme();
        searchPhotoAlbumOptHelper.getClass();
        SearchPhotoAlbumOptHelper.LJ(searchHorizontalSlideAlbumLayout, aweme);
        C870870XzG.LIZ(QPresenterKt.getActivity(this), this);
        C862500Xll c862500Xll = this.l;
        if (c862500Xll != null) {
            c862500Xll.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        C870870XzG.LIZIZ(QPresenterKt.getActivity(this), this);
        SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper = this.j;
        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout = this.i;
        Aweme aweme = getAweme();
        searchPhotoAlbumOptHelper.getClass();
        SearchPhotoAlbumOptHelper.LIZLLL(searchHorizontalSlideAlbumLayout, aweme);
        C862500Xll c862500Xll = this.l;
        if (c862500Xll != null) {
            c862500Xll.LIZIZ();
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPhotosChangeEvent(C861580XkH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(getAweme())) {
            this.j.onPhotosChangeEvent(getView(), event, this.i, getAweme(), (InterfaceC871420Y0j) this.k.getValue());
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(getAweme())) {
            this.j.onVideoEvent(getView(), event, null, this.i, getAweme(), (InterfaceC871420Y0j) this.k.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout;
        Intrinsics.checkNotNullParameter(model, "model");
        View view = getView();
        if ((view instanceof SearchHorizontalSlideAlbumLayout) && (searchHorizontalSlideAlbumLayout = (SearchHorizontalSlideAlbumLayout) view) != null) {
            this.i = searchHorizontalSlideAlbumLayout;
            this.j.LIZIZ(searchHorizontalSlideAlbumLayout, getAweme(), QPresenterKt.getContext(this), new ALambdaS597S0200000_21(this, model, 0));
            List<Runnable> list = model.h;
            if (list != null) {
                list.add(new Runnable() { // from class: X.0XlD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchNewSlidesPhotosPresenter searchNewSlidesPhotosPresenter = this.a;
                        SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout2 = searchNewSlidesPhotosPresenter.i;
                        if (searchHorizontalSlideAlbumLayout2 != null) {
                            searchHorizontalSlideAlbumLayout2.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(searchNewSlidesPhotosPresenter.getView().getContext()), 1073741824), 0);
                        }
                    }
                });
            }
            this.l = new C862500Xll(getView(), new ALambdaS905S0100000_21(model, 2));
        }
    }
}
