package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui;

import X.C0US9;
import X.C0XNL;
import X.C1025120cfr;
import X.C1223350hpa;
import X.C1223370hpc;
import X.C1223420hph;
import X.C1351460lAD;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.vm.SearchVTagViewModel;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchVTagSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.VSearchPauseTagOnDestroySettings;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagFilterSameTag;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagOptimizeV2AB;
import com.ss.android.ugc.aweme.search.tag.helper.TagOriginHelper;
import com.ss.android.ugc.aweme.search.tag.listener.TagViewListener;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.TagCoordination;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class SearchTagViewGroup extends FrameLayout implements ByteXGenericLifecycleObserver {
    public FeedItemFragmentVM a;
    public IFeedSlidesPhotosVM b;
    public Fragment c;
    public Aweme d;
    public List<SearchTagView> e;
    public final Lazy f;
    public String g;
    public Function0<Bitmap> h;
    public View i;
    public int j;
    public TagViewListener k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS164S0100000_26 f12120m;
    public final AObjectS164S0100000_26 n;
    public final AObjectS164S0100000_26 o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final boolean getAllowPauseButton() {
        return this.l;
    }

    public final String getEnterFrom() {
        return this.g;
    }

    public final View getHolderRootView() {
        return this.i;
    }

    public final int getItemPlayTime() {
        return this.j;
    }

    public final Function0<Bitmap> getPhotoBitmap() {
        return this.h;
    }

    public final TagViewListener getTagViewListener() {
        return this.k;
    }

    private final C1223350hpa getMTagSafeAreaHelper() {
        return (C1223350hpa) this.f.getValue();
    }

    public final int getCurrentTagNum() {
        List<SearchTagView> list = this.e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJ() {
        List<SearchTagView> list = this.e;
        if (list != null) {
            for (SearchTagView searchTagView : list) {
                searchTagView.setVisibility(8);
                searchTagView.LIZIZ();
            }
        }
    }

    public final void LJFF() {
        List<SearchTagView> list = this.e;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LIZIZ();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lazy lazy = VSearchPauseTagOnDestroySettings.LIZ;
        if (((Boolean) VSearchPauseTagOnDestroySettings.LIZ.getValue()).booleanValue()) {
            LJ();
            if (EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.unregister(this);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        List<SearchTagView> list = this.e;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LIZIZ();
            }
        }
    }

    public final void LJIIIIZZ() {
        List<SearchTagView> list;
        TagOriginHelper.INSTANCE.getClass();
        if (TagOriginHelper.LIZIZ(null, null) && (list = this.e) != null) {
            for (SearchTagView searchTagView : list) {
                searchTagView.setVisibility(0);
                searchTagView.LJI();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        List<SearchTagView> list = this.e;
        if (list != null) {
            for (SearchTagView searchTagView : list) {
                if (searchTagView != null && searchTagView.getVisibility() == 0) {
                    searchTagView.LJI();
                }
            }
        }
    }

    public final void LJIIJ() {
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData;
        String aid;
        FragmentActivity activity;
        Lifecycle lifecycle;
        Fragment fragment = this.c;
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        SearchVTagViewModel searchVTagViewModel = SearchVTagViewModel.Companion.get(this.c);
        if (searchVTagViewModel != null) {
            searchVTagVisible = searchVTagViewModel.getSearchVTagVisible();
        } else {
            searchVTagVisible = null;
        }
        Aweme aweme = this.d;
        if (aweme != null && !aweme.isMultiImage() && searchVTagVisible != null) {
            searchVTagVisible.removeObserver(this.f12120m);
            Aweme aweme2 = this.d;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            searchVTagVisible.setValue(new Pair<>(aid, Boolean.TRUE));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.a;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.L5) != null) {
            mutableLiveData.removeObserver(this.n);
        }
        this.c = null;
        this.d = null;
        this.h = null;
        this.i = null;
        this.k = null;
        this.l = false;
    }

    public final void setAllowPauseButton(boolean z) {
        this.l = z;
    }

    public final void setEnterFrom(String str) {
        this.g = str;
    }

    public final void setHolderRootView(View view) {
        this.i = view;
    }

    public final void setItemPlayTime(int i) {
        this.j = i;
    }

    public final void setPhotoBitmap(Function0<Bitmap> function0) {
        this.h = function0;
    }

    public final void setTagViewListener(TagViewListener tagViewListener) {
        this.k = tagViewListener;
    }

    public final void setSearchTagViews(List<SearchTagView> list) {
        LJFF();
        this.e = list;
    }

    @Subscribe
    public final void onEvent(C1223420hph c1223420hph) {
        if (c1223420hph != null && c1223420hph.LIZ) {
            LJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAutoScanWhenPausedEvent(C0US9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LJIIIIZZ();
        } else {
            LJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LJ();
        } else {
            LJIIIIZZ();
        }
    }

    public final void LIZ(Float f) {
        LJFF();
        List<SearchTagView> list = this.e;
        if (list != null) {
            for (SearchTagView searchTagView : list) {
                addView(searchTagView);
                searchTagView.LJI();
                searchTagView.LJFF(f);
            }
        }
    }

    public final PointF LIZLLL(TagCoordination tagCoordination) {
        Float f;
        if (tagCoordination == null || (f = tagCoordination.x) == null) {
            return null;
        }
        float fFloatValue = f.floatValue();
        Float f2 = tagCoordination.y;
        if (f2 == null) {
            return null;
        }
        return new PointF(getWidth() * fFloatValue, getHeight() * f2.floatValue());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.SearchTagViewGroup", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTagViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(748));
        this.f12120m = new AObjectS164S0100000_26(this, 164);
        this.n = new AObjectS164S0100000_26(this, 163);
        this.o = new AObjectS164S0100000_26(this, 162);
    }

    public final void LIZIZ(Fragment fragment, Aweme aweme) {
        FragmentActivity activity;
        Lifecycle lifecycle;
        this.c = fragment;
        this.d = aweme;
        if (this.b == null) {
            this.b = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.util.List<com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo> r17, com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo r18) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup.LJI(java.util.List, com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo):void");
    }

    public final void LJIIIZ(SearchVTagInfo searchVTagInfo, List list, int i) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SearchTagView searchTagView = new SearchTagView(context, this, searchVTagInfo);
        searchTagView.setFragment(this.c);
        searchTagView.setPhotoBitmap(this.h);
        searchTagView.setAweme(this.d);
        searchTagView.setEnterFrom(this.g);
        searchTagView.setItemPlayTime(this.j);
        searchTagView.setTagViewListener(this.k);
        searchTagView.LIZ();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        searchTagView.setDotPosition(0);
        searchTagView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        RectF rectFLIZJ = LIZJ(searchTagView, searchVTagInfo, 0, null, null);
        if (rectFLIZJ != null) {
            searchTagView.setTranslationX(rectFLIZJ.left);
            searchTagView.setTranslationY(rectFLIZJ.top);
            list.add(searchTagView);
            getMTagSafeAreaHelper().LIZJ.put(String.valueOf(i), rectFLIZJ);
            return;
        }
        searchTagView.setDotPosition(1);
        searchTagView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        RectF rectFLIZJ2 = LIZJ(searchTagView, searchVTagInfo, 1, null, null);
        if (rectFLIZJ2 != null) {
            searchTagView.setTranslationX(rectFLIZJ2.left);
            searchTagView.setTranslationY(rectFLIZJ2.top);
            list.add(searchTagView);
            getMTagSafeAreaHelper().LIZJ.put(String.valueOf(i), rectFLIZJ2);
            return;
        }
        if (((Boolean) SearchVisionTagOptimizeV2AB.LIZ.getValue()).booleanValue()) {
            C1223370hpc c1223370hpcLIZ = getMTagSafeAreaHelper().LIZ(searchTagView.getMeasuredHeight(), searchTagView.getMeasuredWidth(), LIZLLL(searchVTagInfo.tagCoordination));
            if (c1223370hpcLIZ != null) {
                PointF pointF = c1223370hpcLIZ.LIZ;
                float f = pointF.x;
                float f2 = pointF.y;
                int i2 = c1223370hpcLIZ.LIZIZ;
                searchTagView.setDotPosition(i2);
                searchTagView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                RectF rectFLIZJ3 = LIZJ(searchTagView, searchVTagInfo, i2, Float.valueOf(f), Float.valueOf(f2));
                if (rectFLIZJ3 != null) {
                    searchTagView.setTranslationX(rectFLIZJ3.left);
                    searchTagView.setTranslationY(rectFLIZJ3.top);
                    list.add(searchTagView);
                    getMTagSafeAreaHelper().LIZJ.put(String.valueOf(i), rectFLIZJ3);
                    return;
                }
            }
        }
        searchTagView.setDotPosition(-1);
    }

    public final void LJII(List<SearchVTagInfo> tags, SearchVTagInfo searchVTagInfo, Function1<? super Function1<? super Boolean, Unit>, Unit> race, Function1<? super Boolean, Unit> addViewAction) {
        View feedHolderRootView;
        String aid;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        String str;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(race, "race");
        Intrinsics.checkNotNullParameter(addViewAction, "addViewAction");
        TagOriginHelper tagOriginHelper = TagOriginHelper.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tagOriginHelper.getClass();
        TagOriginHelper.LIZJ(context);
        C1223350hpa mTagSafeAreaHelper = getMTagSafeAreaHelper();
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.b;
        if (iFeedSlidesPhotosVM == null || (feedHolderRootView = iFeedSlidesPhotosVM.getFeedHolderRootView()) == null) {
            feedHolderRootView = this.i;
        }
        C1223350hpa.LIZLLL(mTagSafeAreaHelper, this, feedHolderRootView, getContext(), this.l, false, 16);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tags.iterator();
        int i = 0;
        while (true) {
            aid = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SearchVTagInfo searchVTagInfo2 = (SearchVTagInfo) next;
            if (arrayList.size() < SearchVTagSettings.INSTANCE.getSearchVTagSettingsData().LIZIZ()) {
                if (((Boolean) SearchVisionTagFilterSameTag.LIZ.getValue()).booleanValue() && (!arrayList.isEmpty())) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        SearchVTagInfo tagInfo = ((SearchTagView) it2.next()).getTagInfo();
                        if (tagInfo != null) {
                            str = tagInfo.tagName;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, searchVTagInfo2.tagName)) {
                            break;
                        }
                    }
                    LJIIIZ(searchVTagInfo2, arrayList, i);
                } else {
                    LJIIIZ(searchVTagInfo2, arrayList, i);
                }
            }
            i = i2;
        }
        if (arrayList.isEmpty() && searchVTagInfo != null && Intrinsics.areEqual(searchVTagInfo.tagUid, "search_same_item")) {
            race.invoke(new ALambdaS104S0400000_26(this, (SearchTagViewGroup) searchVTagInfo, (SearchVTagInfo) arrayList, (List<SearchTagView>) addViewAction, (Function1<? super Boolean, Unit>) 6));
            return;
        }
        if (arrayList.isEmpty() && searchVTagInfo != null) {
            if (searchVTagInfo.isDrawCircleTag()) {
                Lazy lazy = SearchTagExitUtil.LIZ;
                Aweme aweme = this.d;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (SearchTagExitUtil.LIZ(aid)) {
                    LJIIIZ(searchVTagInfo, arrayList, 0);
                }
            } else {
                LJIIIZ(searchVTagInfo, arrayList, 0);
            }
        }
        Fragment parentFragment = this.c;
        if (parentFragment != null) {
            SearchVTagViewModel searchVTagViewModel = SearchVTagViewModel.Companion.get(parentFragment);
            if (searchVTagViewModel != null && (searchVTagVisible = searchVTagViewModel.getSearchVTagVisible()) != null) {
                searchVTagVisible.observe(parentFragment, this.f12120m);
            }
            if (this.a == null) {
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(parentFragment).get(FeedItemFragmentVM.class);
                this.a = feedItemFragmentVM;
                if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.L5) != null) {
                    mutableLiveData.observe(parentFragment, this.n);
                }
            }
            if (parentFragment instanceof C1025120cfr) {
                parentFragment = parentFragment.getParentFragment();
            }
            CleanModeExecutor.INSTANCE.observeHolderClean(parentFragment, this.g, this.o);
        }
        setSearchTagViews(arrayList);
        addViewAction.invoke(Boolean.FALSE);
    }

    public final RectF LIZJ(SearchTagView searchTagView, SearchVTagInfo searchVTagInfo, int i, Float f, Float f2) {
        PointF pointFLIZLLL = LIZLLL(searchVTagInfo.tagCoordination);
        if (f != null && pointFLIZLLL != null) {
            pointFLIZLLL.x = f.floatValue();
        }
        if (f2 != null && pointFLIZLLL != null) {
            pointFLIZLLL.y = f2.floatValue();
        }
        if (!getMTagSafeAreaHelper().LIZIZ(pointFLIZLLL)) {
            return null;
        }
        TagOriginHelper tagOriginHelper = TagOriginHelper.INSTANCE;
        int measuredWidth = searchTagView.getMeasuredWidth();
        int measuredHeight = searchTagView.getMeasuredHeight();
        tagOriginHelper.getClass();
        RectF rectFLIZ = TagOriginHelper.LIZ(measuredWidth, measuredHeight, i, pointFLIZLLL);
        if (!getMTagSafeAreaHelper().LIZJ(rectFLIZ)) {
            return null;
        }
        return rectFLIZ;
    }
}
