package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import X.C1657820t8L;
import X.C818380Vwn;
import X.InterfaceC1076430e0c;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public final class PhotosDescDispatchPresenter extends C818380Vwn {
    @Override // X.C818380Vwn
    public final void unBind() {
        ViewParent viewParent = (FrameLayout) getQuery().find(R.id._4lb_res_0x7f0ac672).view();
        if (viewParent instanceof InterfaceC1076430e0c) {
            InterfaceC1076430e0c interfaceC1076430e0c = (InterfaceC1076430e0c) viewParent;
            interfaceC1076430e0c.setEnableDispatch(false);
            interfaceC1076430e0c.setEventDispatcher(null);
        }
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotosDescDispatchPresenter$bind$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<ViewGroup> {
        public AnonymousClass1(Object obj) {
            super(0, obj, PhotosDescDispatchPresenter.class, "getCurrentViewPager", "getCurrentViewPager()Landroid/view/ViewGroup;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            C1657820t8L c1657820t8LBh0;
            IHorizonContext iHorizonContext;
            C818380Vwn c818380Vwn = (C818380Vwn) this.receiver;
            if (c818380Vwn.g == null) {
                c818380Vwn.g = PhotosService.LIZIZ.getFeedSlidesPhotosVM(c818380Vwn.videoItemParams.feedItemFragment);
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = c818380Vwn.g;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iHorizonContext = (IHorizonContext) c1657820t8LBh0.getValue()) != null) {
                return iHorizonContext.getHandyViewPager();
            }
            return null;
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        ViewParent viewParent = (FrameLayout) getQuery().find(R.id._4lb_res_0x7f0ac672).view();
        if (viewParent instanceof InterfaceC1076430e0c) {
            InterfaceC1076430e0c interfaceC1076430e0c = (InterfaceC1076430e0c) viewParent;
            interfaceC1076430e0c.setEnableDispatch(true);
            interfaceC1076430e0c.setEventDispatcher(new AnonymousClass1(this));
        }
    }
}
