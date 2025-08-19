package com.ss.android.ugc.aweme.aggregation.presenter.widget;

import X.AbstractC1659010tAG;
import X.InterfaceC1655340t4L;
import X.InterfaceC1661100tDd;
import Y.AObserverS259S0100000_29;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.ui.StoryHorizontalViewPager;
import com.ss.android.ugc.aweme.aggregation.ui.adapter.FamiliarStoryListAdapter;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchPodcastToastSettings;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedSlidePresenter extends BaseAggregatedPresenter {
    public final Lazy LJIIIZ;

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final void onPageSelected(int i) {
    }

    public final IFeedViewHolder LJIIL() {
        IFeedViewHolder currentViewHolderP = this.LIZ.getCurrentViewHolderP();
        if (!(currentViewHolderP instanceof IFeedViewHolder)) {
            return null;
        }
        return currentViewHolderP;
    }

    public final IPinchViewModel LJIILIIL() {
        return (IPinchViewModel) this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    public final void init() {
        boolean z;
        AbstractC1659010tAG abstractC1659010tAG;
        AbstractC1659010tAG abstractC1659010tAG2;
        String strLJI = LJI();
        if (!TextUtils.equals(strLJI, "personal_homepage") && !TextUtils.equals(strLJI, "personal_diary")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object viewPager = this.LIZ.getViewPager();
            if ((viewPager instanceof StoryHorizontalViewPager) && (abstractC1659010tAG2 = (AbstractC1659010tAG) viewPager) != null) {
                abstractC1659010tAG2.setSwipeOutListener(new InterfaceC1661100tDd() { // from class: X.0t4P
                    @Override // X.InterfaceC1661100tDd
                    public final void LIZ() {
                        FragmentActivity fragmentActivityLIZJ;
                        IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                        if ((iPinchViewModelLJIILIIL == null || !iPinchViewModelLJIILIIL.Eg1()) && (fragmentActivityLIZJ = this.LIZ.LIZJ()) != null) {
                            fragmentActivityLIZJ.finish();
                        }
                    }

                    @Override // X.InterfaceC1661100tDd
                    public final void LIZJ() {
                        IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                        if (iPinchViewModelLJIILIIL != null && iPinchViewModelLJIILIIL.Eg1()) {
                            return;
                        }
                        FragmentActivity fragmentActivityLIZJ = this.LIZ.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            fragmentActivityLIZJ.finish();
                        }
                        FragmentActivity fragmentActivityLIZJ2 = this.LIZ.LIZJ();
                        if (fragmentActivityLIZJ2 != null) {
                            fragmentActivityLIZJ2.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                    }

                    @Override // X.InterfaceC1661100tDd
                    public final boolean LIZIZ() {
                        IFeedViewHolder iFeedViewHolderLJIIL;
                        C1655810t56 feedFamiliarVM;
                        Integer value;
                        IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                        if (iPinchViewModelLJIILIIL != null && iPinchViewModelLJIILIIL.Eg1()) {
                            return false;
                        }
                        FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = this.LIZ.LIZLLL();
                        Aweme item = null;
                        if (familiarStoryListAdapterLIZLLL != null) {
                            item = familiarStoryListAdapterLIZLLL.getItem(this.LIZ.LJFF());
                        }
                        if (!C21629519e6.LJJJJI(item) || (iFeedViewHolderLJIIL = this.LIZ.LJIIL()) == null || (feedFamiliarVM = iFeedViewHolderLJIIL.getFeedFamiliarVM()) == null || (((value = feedFamiliarVM.z.getValue()) == null || value.intValue() == 0) && this.LIZ.LJFF() == 0)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1661100tDd
                    public final boolean LIZLLL() {
                        IFeedViewHolder iFeedViewHolderLJIIL;
                        C1655810t56 feedFamiliarVM;
                        int iIntValue;
                        int size;
                        List<ImageUrlStruct> list;
                        IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                        if (iPinchViewModelLJIILIIL != null && iPinchViewModelLJIILIIL.Eg1()) {
                            return false;
                        }
                        FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = this.LIZ.LIZLLL();
                        Aweme item = null;
                        if (familiarStoryListAdapterLIZLLL != null) {
                            item = familiarStoryListAdapterLIZLLL.getItem(this.LIZ.LJFF());
                        }
                        if (C21629519e6.LJJJJI(item) && (iFeedViewHolderLJIIL = this.LIZ.LJIIL()) != null && (feedFamiliarVM = iFeedViewHolderLJIIL.getFeedFamiliarVM()) != null) {
                            Integer value = feedFamiliarVM.z.getValue();
                            if (value != null) {
                                iIntValue = value.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (item != null && (list = item.images) != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (iIntValue != size - 1 || this.LIZ.LJFF() != this.LIZ.LJII().o90(this.LIZ.LJIIIIZZ()) - 1) {
                                return false;
                            }
                        }
                        return true;
                    }
                });
            }
        }
        Object viewPager2 = this.LIZ.getViewPager();
        if ((viewPager2 instanceof StoryHorizontalViewPager) && (abstractC1659010tAG = (AbstractC1659010tAG) viewPager2) != null) {
            abstractC1659010tAG.setScrollInterceptor(new SimpleScrollInterceptor() { // from class: X.0t4R
                @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
                public final boolean interceptSlideRight() {
                    IFeedViewHolder iFeedViewHolderLJIIL;
                    C1655810t56 feedFamiliarVM;
                    IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                    if (iPinchViewModelLJIILIIL == null || !iPinchViewModelLJIILIIL.Eg1()) {
                        return false;
                    }
                    FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = this.LIZ.LIZLLL();
                    Aweme item = null;
                    if (familiarStoryListAdapterLIZLLL != null) {
                        item = familiarStoryListAdapterLIZLLL.getItem(this.LIZ.LJFF());
                    }
                    if (C21629519e6.LJJJJI(item) && (iFeedViewHolderLJIIL = this.LIZ.LJIIL()) != null && (feedFamiliarVM = iFeedViewHolderLJIIL.getFeedFamiliarVM()) != null && !Intrinsics.areEqual(feedFamiliarVM.L.getValue(), Boolean.FALSE)) {
                        Integer value = feedFamiliarVM.z.getValue();
                        if ((value == null || value.intValue() == 0) && this.LIZ.LJFF() == 0) {
                            return true;
                        }
                        return false;
                    }
                    if (this.LIZ.LJFF() == 0) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
                public final boolean notInterceptFromActionDown() {
                    IFeedViewHolder iFeedViewHolderLJIIL;
                    C1655810t56 feedFamiliarVM;
                    int iIntValue;
                    int size;
                    List<ImageUrlStruct> list;
                    FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = this.LIZ.LIZLLL();
                    Aweme item = null;
                    if (familiarStoryListAdapterLIZLLL != null) {
                        item = familiarStoryListAdapterLIZLLL.getItem(this.LIZ.LJFF());
                    }
                    if (!PhotosService.LIZIZ.LIZ() || !C21629519e6.LJJJJI(item) || (iFeedViewHolderLJIIL = this.LIZ.LJIIL()) == null || (feedFamiliarVM = iFeedViewHolderLJIIL.getFeedFamiliarVM()) == null) {
                        return false;
                    }
                    Integer value = feedFamiliarVM.z.getValue();
                    if (value != null && (iIntValue = value.intValue()) != 0) {
                        if (item != null && (list = item.images) != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        if (iIntValue != size - 1) {
                            return false;
                        }
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
                public final void onInterceptSlideLeft() {
                    String strLIZIZ;
                    IPinchViewModel iPinchViewModelLJIILIIL;
                    IPinchViewModel iPinchViewModelLJIILIIL2;
                    C1655420t4T c1655420t4T = (C1655420t4T) PinchPodcastToastSettings.LIZIZ.getValue();
                    if (c1655420t4T == null || (strLIZIZ = c1655420t4T.LIZIZ()) == null) {
                        strLIZIZ = PinchPodcastToastSettings.LIZ.LIZIZ();
                    }
                    if (!TextUtils.isEmpty(strLIZIZ) && (iPinchViewModelLJIILIIL2 = this.LIZ.LJIILIIL()) != null) {
                        iPinchViewModelLJIILIIL2.ft0();
                    }
                    IPinchViewModel iPinchViewModelLJIILIIL3 = this.LIZ.LJIILIIL();
                    if (iPinchViewModelLJIILIIL3 != null && iPinchViewModelLJIILIIL3.Eg1() && (iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL()) != null) {
                        iPinchViewModelLJIILIIL.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                    }
                }

                @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
                public final void onInterceptSlideRight() {
                    String strLIZ;
                    IPinchViewModel iPinchViewModelLJIILIIL;
                    IPinchViewModel iPinchViewModelLJIILIIL2;
                    C1655420t4T c1655420t4T = (C1655420t4T) PinchPodcastToastSettings.LIZIZ.getValue();
                    if (c1655420t4T == null || (strLIZ = c1655420t4T.LIZ()) == null) {
                        strLIZ = PinchPodcastToastSettings.LIZ.LIZ();
                    }
                    if (!TextUtils.isEmpty(strLIZ) && (iPinchViewModelLJIILIIL2 = this.LIZ.LJIILIIL()) != null) {
                        iPinchViewModelLJIILIIL2.ft0();
                    }
                    IPinchViewModel iPinchViewModelLJIILIIL3 = this.LIZ.LJIILIIL();
                    if (iPinchViewModelLJIILIIL3 != null && iPinchViewModelLJIILIIL3.Eg1() && (iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL()) != null) {
                        iPinchViewModelLJIILIIL.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                    }
                }

                @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
                public final boolean interceptSlideLeft() {
                    IFeedViewHolder iFeedViewHolderLJIIL;
                    C1655810t56 feedFamiliarVM;
                    int iIntValue;
                    int size;
                    List<ImageUrlStruct> list;
                    IPinchViewModel iPinchViewModelLJIILIIL = this.LIZ.LJIILIIL();
                    if (iPinchViewModelLJIILIIL == null || !iPinchViewModelLJIILIIL.Eg1()) {
                        return false;
                    }
                    FamiliarStoryListAdapter familiarStoryListAdapterLIZLLL = this.LIZ.LIZLLL();
                    Aweme item = null;
                    if (familiarStoryListAdapterLIZLLL != null) {
                        item = familiarStoryListAdapterLIZLLL.getItem(this.LIZ.LJFF());
                    }
                    if (C21629519e6.LJJJJI(item) && (iFeedViewHolderLJIIL = this.LIZ.LJIIL()) != null && (feedFamiliarVM = iFeedViewHolderLJIIL.getFeedFamiliarVM()) != null && !Intrinsics.areEqual(feedFamiliarVM.L.getValue(), Boolean.FALSE)) {
                        Integer value = feedFamiliarVM.z.getValue();
                        if (value != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (item != null && (list = item.images) != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        if (iIntValue == size - 1 && this.LIZ.LJFF() == this.LIZ.LIZ.getAdapter().R - 1) {
                            return true;
                        }
                        return false;
                    }
                    if (this.LIZ.LJFF() == this.LIZ.LIZ.getAdapter().R - 1) {
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedSlidePresenter(InterfaceC1655340t4L aggregationContext) {
        super(aggregationContext);
        Intrinsics.checkNotNullParameter(aggregationContext, "aggregationContext");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 142));
    }

    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter
    public final void LJIIIZ(Fragment wrappedHolderFragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(wrappedHolderFragment, "wrappedHolderFragment");
        super.LJIIIZ(wrappedHolderFragment);
        FeedItemFragmentVM feedItemFragmentVM = this.LJI;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(wrappedHolderFragment, new AObserverS259S0100000_29(this, 25));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r1 == (r0 - 1)) goto L28;
     */
    @Override // com.ss.android.ugc.aweme.aggregation.presenter.widget.BaseAggregatedPresenter, X.InterfaceC1655650t4q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(boolean r6) {
        /*
            r5 = this;
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            boolean r0 = r0.LIZ()
            r3 = 0
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJ()
            boolean r0 = X.C21629519e6.LJJJJI(r0)
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJIIIIZZ()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
        L1f:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct
            if (r0 != 0) goto L52
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r5.LJIIL()
            if (r0 == 0) goto L55
            X.0t56 r0 = r0.getFeedFamiliarVM()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r0 = r0.z
            if (r0 == 0) goto L55
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L55
            int r1 = r0.intValue()
        L3f:
            if (r6 == 0) goto L59
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJ()
            if (r0 == 0) goto L53
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L53
            int r0 = r0.size()
        L4f:
            int r0 = r0 - r4
            if (r1 != r0) goto L5c
        L52:
            return r2
        L53:
            r0 = 0
            goto L4f
        L55:
            r1 = 0
            goto L3f
        L57:
            r0 = r3
            goto L1f
        L59:
            if (r1 != 0) goto L5c
            return r2
        L5c:
            com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel r2 = r5.LJII()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJIIIIZZ()
            if (r0 == 0) goto L6a
            java.lang.String r3 = r0.getAid()
        L6a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r3, r0)
            r2.getClass()
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.String, java.lang.Boolean>> r0 = r2.F
            r0.setValue(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedSlidePresenter.LIZ(boolean):boolean");
    }
}
