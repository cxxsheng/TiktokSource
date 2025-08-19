package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C02JM;
import X.C0YR2;
import X.C1074280dx9;
import X.C1163630gHG;
import X.C1181120gjT;
import X.C1660070tBy;
import X.C21629519e6;
import X.C8398039t;
import X.C850710XIs;
import X.C860140Xhx;
import X.C860660Xin;
import X.C860760Xix;
import X.C860810Xj2;
import X.C860880Xj9;
import X.C860940XjF;
import X.C860980XjJ;
import X.C860990XjK;
import X.C861150Xja;
import X.C861490Xk8;
import X.C861570XkG;
import X.C861580XkH;
import X.C861680XkR;
import X.C862390Xla;
import X.C862600Xlv;
import X.C863720Xnj;
import X.C865370XqO;
import X.C872240Y3n;
import X.C874000YAh;
import X.C876050YIe;
import X.C883320YeF;
import X.InterfaceC1660120tC3;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661730tEe;
import X.InterfaceC1992507kW;
import X.InterfaceC862100Xl7;
import X.InterfaceC867220XtN;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.horizon.ui.IHorizonPagerInterceptor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.OppoSlidesCrossTalkOptimize;
import com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesMusicLeakFix;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoModule;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.exp.StaggerAutoPlayBugFix;
import com.ss.android.ugc.aweme.discover.widget.EdgeOverScrollEventDispatchView;
import com.ss.android.ugc.aweme.discover.widget.LinearLayoutForSlidesPhotos;
import com.ss.android.ugc.aweme.discover.widget.LongPressLayoutForSlidesPhotos;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchSlidesPhotosPresenter extends SearchBasePresenter implements WeakHandler.IHandler {
    public SearchSlidesPhotosAlbum i;
    public C1660070tBy j;
    public Function0<Unit> k;
    public boolean l;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8631t;
    public long u;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8630m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 58));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 49));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 47));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 53));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 54));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 57));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 56));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 48));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 55));
    public final MutableLiveData<MusicProgressParams> x = new MutableLiveData<>();
    public final AObjectS159S0100000_21 y = new AObjectS159S0100000_21(this, 42);
    public final AObjectS159S0100000_21 z = new AObjectS159S0100000_21(this, 35);
    public final AObjectS159S0100000_21 A = new AObjectS159S0100000_21(this, 33);
    public final AObjectS159S0100000_21 B = new AObjectS159S0100000_21(this, 31);
    public final AObjectS159S0100000_21 C = new AObjectS159S0100000_21(this, 41);
    public final AObjectS159S0100000_21 D = new AObjectS159S0100000_21(this, 39);
    public final AObjectS159S0100000_21 E = new AObjectS159S0100000_21(this, 40);
    public final AObjectS159S0100000_21 F = new AObjectS159S0100000_21(this, 36);
    public final C1163630gHG<Integer> G = new C1163630gHG<>(new ALambdaS958S0100000_21(this, 0));
    public final AObjectS159S0100000_21 H = new AObjectS159S0100000_21(this, 34);
    public final AObjectS159S0100000_21 I = new AObjectS159S0100000_21(this, 38);

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8629J = new AObjectS159S0100000_21(this, 37);
    public final AObjectS159S0100000_21 K = new AObjectS159S0100000_21(this, 32);
    public final C860760Xix L = new IProgressCallback() { // from class: X.0Xix
        @Override // com.bytedance.android.horizon.progress.IProgressCallback
        public final void onPlayCompleted(int i) {
        }

        @Override // com.bytedance.android.horizon.progress.IProgressCallback
        public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
            C860660Xin c860660XinN0 = this.a.n0();
            if (c860660XinN0 != null) {
                c860660XinN0.e.setValue(new C408760Ftf(i, f, f2, j, z, j2));
            }
        }
    };
    public final C860810Xj2 M = new IHorizonProgressEnable() { // from class: X.0Xj2
        @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
        public final boolean checkRepeatEnabled() {
            return true;
        }

        @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
        public final Boolean checkNextEnabled() {
            return Boolean.TRUE;
        }

        @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
        public final boolean checkTaskEnable() {
            boolean z;
            String str;
            QLiveData<C860990XjK> qLiveData;
            C860990XjK value;
            if (((Boolean) SearchSlidesMusicLeakFix.LIZ.getValue()).booleanValue()) {
                Fragment fragment = this.LIZ.getQContext().getUiManager().getFragment();
                if (fragment != null && fragment.isVisible() && fragment.getUserVisibleHint() && fragment.isResumed()) {
                    z = true;
                } else {
                    z = false;
                }
                C865370XqO c865370XqOU = this.LIZ.U();
                String aid = null;
                if (c865370XqOU != null && (qLiveData = c865370XqOU.h) != null && (value = qLiveData.getValue()) != null) {
                    str = value.LIZ;
                } else {
                    str = null;
                }
                Aweme aweme = this.LIZ.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                boolean zEquals = TextUtils.equals(str, aid);
                if (!z || !zEquals) {
                    return false;
                }
            }
            return true;
        }
    };

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final C860660Xin n0() {
        return (C860660Xin) this.p.getValue();
    }

    public final SearchSwipeBackViewModel o0() {
        return (SearchSwipeBackViewModel) this.r.getValue();
    }

    public final LinearLayoutForSlidesPhotos p0() {
        Object value = this.f8630m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayoutForSlidesPhotos) value;
    }

    public final void k0() {
        if (s0() && !this.l) {
            this.l = true;
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0XiS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ItemMobParam itemMobParamLIZJ;
                    SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.a;
                    SearchCardParams searchCardParams = searchSlidesPhotosPresenter.h;
                    Intrinsics.checkNotNull(searchCardParams);
                    Aweme aweme = this.a.getAweme();
                    Intrinsics.checkNotNull(aweme);
                    SearchCardParams searchCardParams2 = this.a.h;
                    if (searchCardParams2 != null) {
                        itemMobParamLIZJ = searchCardParams2.LIZJ();
                    } else {
                        itemMobParamLIZJ = null;
                    }
                    searchSlidesPhotosPresenter.d0(searchCardParams, aweme, itemMobParamLIZJ);
                    SearchSlidesPhotosPresenter searchSlidesPhotosPresenter2 = this.a;
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchSlidesPhotosPresenter2.i;
                    if (searchSlidesPhotosAlbum != null) {
                        searchSlidesPhotosAlbum.LJIIJ = searchSlidesPhotosPresenter2.w0();
                    }
                    C1660070tBy c1660070tBy = searchSlidesPhotosPresenter2.j;
                    if (c1660070tBy != null) {
                        c1660070tBy.LJIIIIZZ = searchSlidesPhotosPresenter2.w0();
                    }
                }
            });
        }
    }

    public final Map<String, String> m0() {
        SearchResultParam searchResultParamLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Context context = getQContext().context();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            searchResultParamLJ = searchCardParams.LJ();
        } else {
            searchResultParamLJ = null;
        }
        C1074280dx9.LIZ(linkedHashMap, context, searchResultParamLJ);
        return linkedHashMap;
    }

    public final boolean s0() {
        C863720Xnj c863720Xnj;
        if (SearchColumnDynamicAddViewExp.LIZ()) {
            SearchCardParams searchCardParams = this.h;
            String str = null;
            if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null) {
                    str = searchCardParams2.q;
                }
                if (Intrinsics.areEqual(str, "dual")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final Boolean u0() {
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.j;
            if (c1660070tBy == null) {
                return null;
            }
            return Boolean.valueOf(c1660070tBy.LJIIIIZZ());
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
        if (searchSlidesPhotosAlbum == null) {
            return null;
        }
        return Boolean.valueOf(searchSlidesPhotosAlbum.LJII());
    }

    public final boolean v0() {
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        C1181120gjT.LIZ(str, "[isLoopingForSearch]");
        if (!((Boolean) OppoSlidesCrossTalkOptimize.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.j;
            if (c1660070tBy == null || !c1660070tBy.LJIILLIIL) {
                return false;
            }
        } else {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
            if (searchSlidesPhotosAlbum == null || !searchSlidesPhotosAlbum.LJIIZILJ) {
                return false;
            }
        }
        return true;
    }

    public final boolean w0() {
        QLiveData<Integer> qLiveData;
        Integer value;
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.s.getValue();
        if (c861490Xk8 != null && (qLiveData = c861490Xk8.b) != null && (value = qLiveData.getValue()) != null && value.intValue() == 16) {
            return true;
        }
        return false;
    }

    public final Boolean x0() {
        SlidesPhotosView slidesPhotosView;
        CommonHorizonView commonHorizonView;
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.j;
            if (c1660070tBy == null || (commonHorizonView = c1660070tBy.LIZLLL) == null) {
                return null;
            }
            return Boolean.valueOf(commonHorizonView.isStoppedByDrag());
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
        if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
            return null;
        }
        return Boolean.valueOf(slidesPhotosView.isStoppedByDrag());
    }

    public final void c0() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xds);
        if (C21629519e6.LJJJIL(getAweme()) && !PhotosProgressService.INSTANCE.checkShowNotesDotLineIndicator(getAweme())) {
            if (C860140Xhx.LIZ()) {
                if (appCompatImageView != null) {
                    Lazy lazy = SearchTools.LIZ;
                    appCompatImageView.setImageDrawable(SearchTools.LJFF(R.drawable.__res_0x7f08567f));
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) C850710XIs.LIZIZ(18);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
                } else {
                    return;
                }
            } else {
                if (appCompatImageView == null) {
                    return;
                }
                Lazy lazy2 = SearchTools.LIZ;
                appCompatImageView.setImageDrawable(SearchTools.LJFF(R.drawable.__res_0x7f081fa0));
                ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) C850710XIs.LIZIZ(26);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams2);
            }
            appCompatImageView.setVisibility(0);
            return;
        }
        if (appCompatImageView == null) {
            return;
        }
        appCompatImageView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String aid;
        String nickname;
        EdgeOverScrollEventDispatchView edgeOverScrollEventDispatchView;
        LongPressLayoutForSlidesPhotos longPressLayoutForSlidesPhotos;
        Aweme aweme;
        User author;
        Aweme aweme2;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slide unbind : ");
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme2 = searchCardParams.f8617m) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" name:");
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (aweme = searchCardParams2.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        EventBusWrapper.unregister(this);
        p0().setVisibility(8);
        LongPressLayout longPressLayout = (LongPressLayout) getQuery().findViewByIdFromParent(R.id.p23);
        if ((longPressLayout instanceof LongPressLayoutForSlidesPhotos) && (longPressLayoutForSlidesPhotos = (LongPressLayoutForSlidesPhotos) longPressLayout) != null) {
            longPressLayoutForSlidesPhotos.setTouchPassThroughTargetView(null);
        }
        List<String> list = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptAB.LIZLLL(getQContext().context()) && (edgeOverScrollEventDispatchView = (EdgeOverScrollEventDispatchView) this.o.getValue()) != null && C21629519e6.LJJJIL(getAweme())) {
            edgeOverScrollEventDispatchView.setEnabledDispatch(false);
            edgeOverScrollEventDispatchView.setGestureMappingEnabled(false);
            edgeOverScrollEventDispatchView.setTargetView(null);
            edgeOverScrollEventDispatchView.setEdgeSwipeCallback(null);
            SearchSwipeBackViewModel searchSwipeBackViewModelO0 = o0();
            if (searchSwipeBackViewModelO0 != null) {
                searchSwipeBackViewModelO0.al1(this.G);
            }
        }
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.j;
            if (c1660070tBy != null) {
                c1660070tBy.LJIIZILJ();
            }
            this.j = null;
        } else {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
            if (searchSlidesPhotosAlbum != null) {
                searchSlidesPhotosAlbum.LJIILIIL();
            }
            this.i = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(p0());
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            function0.invoke();
        }
        this.k = null;
        this.l = false;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        C863720Xnj c863720Xnj;
        C862600Xlv c862600Xlv;
        QLiveData<Boolean> qLiveData;
        QLiveData<Unit> qLiveData2;
        QLiveData<Integer> qLiveData3;
        QLiveData<Integer> qLiveData4;
        QArchLiveData<C861570XkG> qArchLiveData;
        QLiveData<C860990XjK> qLiveData5;
        QLiveData<C860990XjK> qLiveData6;
        QLiveData<PlayerEvent> qLiveData7;
        QLiveData<C860990XjK> qLiveData8;
        QLiveData<C860980XjJ> qLiveData9;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData9 = c865370XqOU.g) != null) {
            qLiveData9.observe(getQContext().lifecycleOwner(), this.y);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData8 = c865370XqOU2.d) != null) {
            qLiveData8.observe(getQContext().lifecycleOwner(), this.z);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData7 = c865370XqOU3.a) != null) {
            qLiveData7.observe(getQContext().lifecycleOwner(), this.A);
        }
        C865370XqO c865370XqOU4 = U();
        if (c865370XqOU4 != null && (qLiveData6 = c865370XqOU4.h) != null) {
            qLiveData6.observe(getQContext().lifecycleOwner(), this.B);
        }
        C865370XqO c865370XqOU5 = U();
        if (c865370XqOU5 != null && (qLiveData5 = c865370XqOU5.e) != null) {
            qLiveData5.observe(getQContext().lifecycleOwner(), this.C);
        }
        C860660Xin c860660XinN0 = n0();
        if (c860660XinN0 != null && (qArchLiveData = c860660XinN0.g) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.E);
        }
        C860660Xin c860660XinN02 = n0();
        if (c860660XinN02 != null) {
            c860660XinN02.j = new ALambdaS852S0100000_21(this, 50);
        }
        if (((Boolean) OppoSlidesCrossTalkOptimize.LIZ.getValue()).booleanValue()) {
            C860660Xin c860660XinN03 = n0();
            if (c860660XinN03 != null) {
                c860660XinN03.k = new ALambdaS852S0100000_21(this, 51);
            }
        } else {
            C860660Xin c860660XinN04 = n0();
            if (c860660XinN04 != null) {
                c860660XinN04.k = new ALambdaS852S0100000_21(this, 52);
            }
        }
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.s.getValue();
        if (c861490Xk8 != null && (qLiveData4 = c861490Xk8.b) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.F);
        }
        C862390Xla c862390XlaV = V();
        if (c862390XlaV != null && (qLiveData3 = c862390XlaV.a) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.H);
        }
        C860660Xin c860660XinN05 = n0();
        if (c860660XinN05 != null && (qLiveData2 = c860660XinN05.h) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.I);
        }
        if (StaggerAutoPlayBugFix.LIZ()) {
            SearchCardParams searchCardParams = this.h;
            String str = null;
            if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null) {
                    str = searchCardParams2.q;
                }
                if (Intrinsics.areEqual(str, "dual") && (c862600Xlv = (C862600Xlv) this.q.getValue()) != null && (qLiveData = c862600Xlv.c) != null) {
                    qLiveData.observe(getQContext().lifecycleOwner(), this.D);
                }
            }
        }
    }

    public final boolean q0(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (SearchExperienceOptForAlbumCardExperiment.LIZIZ()) {
            if (!SearchExperienceOptForAlbumCardExperiment.LIZ(aweme)) {
                return false;
            }
            return true;
        }
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        C1181120gjT.LIZ(str, "[getStopByDrag] ftExperienceOptForAlbumCardDisable");
        return false;
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        SearchCardParams searchCardParams;
        C863720Xnj c863720Xnj;
        int displayPosition;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!SearchIterationCodeSettings.LIZIZ("fix_search_stagger_auto_play_image_detail_return_play")) {
            String str = event.LIZIZ;
            Aweme aweme = getAweme();
            String str2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null) {
                    str2 = searchCardParams2.q;
                }
                if (Intrinsics.areEqual(str2, "dual") && (searchCardParams = this.h) != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
                    SearchCardParams searchCardParams3 = this.h;
                    if (searchCardParams3 != null && (interfaceC862100Xl7 = searchCardParams3.a) != null) {
                        displayPosition = interfaceC862100Xl7.getDisplayPosition();
                    } else {
                        displayPosition = 0;
                    }
                    EventBusWrapper.post(new C883320YeF(3, "SearchSlidesPhotosPresenter", displayPosition));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(final SearchCardParams model) {
        String aid;
        QLiveData<Aweme> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(model, "model");
        final Aweme aweme = model.f8617m;
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slide bind : ");
        Aweme aweme2 = model.f8617m;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        final ItemMobParam itemMobParamLIZJ = model.LIZJ();
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_slides_photos_memory_leak")) && getQContext().getUiManager().getFragment() != null) {
            EventBusWrapper.safeRegisterOnCreate(this, getQContext().getUiManager().getFragment());
        }
        if (C21629519e6.LJJJIL(aweme) && !s0()) {
            C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
            if (Intrinsics.areEqual(model.q, "dual") && model.V.LIZ() != null) {
                TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0XiT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d0(model, aweme, itemMobParamLIZJ);
                    }
                });
            } else {
                d0(model, aweme, itemMobParamLIZJ);
            }
        }
        C860880Xj9 c860880Xj9LIZ = C860940XjF.LIZ(getQContext().getUiManager());
        if (c860880Xj9LIZ != null && (qLiveData3 = c860880Xj9LIZ.b) != null) {
            qLiveData3.removeObserver(this.f8629J);
        }
        C860880Xj9 c860880Xj9LIZ2 = C860940XjF.LIZ(getQContext().getUiManager());
        if (c860880Xj9LIZ2 != null && (qLiveData2 = c860880Xj9LIZ2.b) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.f8629J);
        }
        C861150Xja c861150Xja = (C861150Xja) this.e.getValue();
        if (c861150Xja != null && (qLiveData = c861150Xja.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.K);
        }
    }

    public final void y0(boolean z) {
        ItemMobParam itemMobParamLIZJ;
        String eventType;
        String str;
        String str2;
        String str3;
        VideoPlayFinishMobEvent videoPlayFinishMobEvent;
        Function1<? super Aweme, String> function1;
        String strInvoke;
        if (!z && (this.f8631t || PhotosService.LIZIZ.LJJIZ())) {
            return;
        }
        this.f8631t = true;
        Aweme aweme = getAweme();
        SearchCardParams searchCardParams = this.h;
        String eventType2 = null;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        if (aweme == null) {
            return;
        }
        if (aweme.isAd() && C861680XkR.LIZ() && itemMobParamLIZJ != null) {
            itemMobParamLIZJ.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(65));
        }
        VideoPlayFinishMobEvent videoPlayFinishMobEvent2 = new VideoPlayFinishMobEvent(itemMobParamLIZJ);
        videoPlayFinishMobEvent2.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(aweme.getAid());
        SearchCardParams searchCardParams2 = this.h;
        String str4 = "";
        if (searchCardParams2 == null || (eventType = searchCardParams2.getEventType()) == null) {
            eventType = "";
        }
        videoPlayFinishMobEvent2.LIZJ = eventType;
        videoPlayFinishMobEvent2.LJJLIIIIJ = "";
        videoPlayFinishMobEvent2.LJJJJJ(aweme);
        videoPlayFinishMobEvent2.LJJL = "";
        videoPlayFinishMobEvent2.LJIJJLI = "";
        if (itemMobParamLIZJ != null && (function1 = itemMobParamLIZJ.LJJIFFI) != null && (strInvoke = function1.invoke(aweme)) != null) {
            str4 = strInvoke;
        }
        videoPlayFinishMobEvent2.LJJIJIIJIL = str4;
        int followStatus = 0;
        videoPlayFinishMobEvent2.LJJLIIIJJIZ = 0;
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJFF;
        } else {
            str = null;
        }
        videoPlayFinishMobEvent2.LJLJL = str;
        videoPlayFinishMobEvent2.appendExtraParams(m0());
        User author = aweme.getAuthor();
        if (author != null) {
            followStatus = author.getFollowStatus();
        }
        String strValueOf = String.valueOf(followStatus);
        videoPlayFinishMobEvent2.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayFinishMobEvent2.LJ("relation_tag", strValueOf, c8398039t);
        videoPlayFinishMobEvent2.LJ("mix_pic_type", C874000YAh.LIZJ(aweme), c8398039t);
        if (!aweme.isImageBeat) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        videoPlayFinishMobEvent2.LJ("is_image_beat", str2, c8398039t);
        videoPlayFinishMobEvent2.LJ("is_note", AwemeUtilKt.LJFF(aweme), c8398039t);
        videoPlayFinishMobEvent2.LJ("is_aladdin", "0", c8398039t);
        videoPlayFinishMobEvent2.LJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(i0(null, null)), c8398039t);
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null) {
            str3 = searchCardParams3.U;
        } else {
            str3 = null;
        }
        EventTrackingUtils.mergeBtmReportParams(videoPlayFinishMobEvent2, str3, getView());
        if ((videoPlayFinishMobEvent2 instanceof VideoPlayFinishMobEvent) && (videoPlayFinishMobEvent = videoPlayFinishMobEvent2) != null) {
            SearchCardParams searchCardParams4 = this.h;
            if (searchCardParams4 != null) {
                eventType2 = searchCardParams4.getEventType();
            }
            videoPlayFinishMobEvent.LJJJJZ(C0YR2.LIZLLL(aweme, "video_play_finish", eventType2));
        }
        if (aweme.isAd() && C861680XkR.LIZ()) {
            C876050YIe.LIZ(AwemeRawAdExtensions.LIZIZ(aweme), videoPlayFinishMobEvent2, true);
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayFinishMobEvent2, aweme.getDcmInfo(), Boolean.FALSE);
        videoPlayFinishMobEvent2.post();
    }

    public final SearchTouchDelegate r0(View view, SearchCardParams searchCardParams) {
        if (view == null) {
            return null;
        }
        SearchTouchDelegate searchTouchDelegate = (SearchTouchDelegate) ((Map) searchCardParams.H.getValue()).get(view);
        if (searchTouchDelegate == null) {
            searchTouchDelegate = new SearchTouchDelegate();
        }
        ((Map) searchCardParams.H.getValue()).put(view, searchTouchDelegate);
        return searchTouchDelegate;
    }

    public final JSONObject i0(ItemMobParam itemMobParam, String str) throws JSONException {
        String str2;
        String str3;
        String string;
        SearchResultParam searchResultParamLJ = null;
        if (itemMobParam == null) {
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null) {
                itemMobParam = searchCardParams.LIZJ();
            } else {
                itemMobParam = null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        if (itemMobParam != null) {
            str2 = itemMobParam.LJIIL;
        } else {
            str2 = null;
        }
        jSONObject.put("search_id", str2);
        if (str == null) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                str = aweme.getAid();
            } else {
                str = null;
            }
        }
        jSONObject.put("search_result_id", str);
        if (itemMobParam != null) {
            str3 = itemMobParam.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("search_keyword", str3);
        jSONObject.put("enter_from", "general_search");
        jSONObject.put("token_type", SearchCardMobHelper.LIZLLL(getAweme()));
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            string = Integer.valueOf(searchCardParams2.p).toString();
        } else {
            string = null;
        }
        jSONObject.put("rank", string);
        jSONObject.put("is_fullscreen", "0");
        Context context = getQContext().context();
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null) {
            searchResultParamLJ = searchCardParams3.LJ();
        }
        C1074280dx9.LIZIZ(jSONObject, context, searchResultParamLJ);
        return jSONObject;
    }

    public final void d0(SearchCardParams searchCardParams, Aweme aweme, ItemMobParam itemMobParam) {
        boolean z;
        CommonHorizonView commonHorizonView;
        SlidesPhotosView slidesPhotosView;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        C863720Xnj c863720Xnj2;
        AutoPlayConfig autoPlayConfigLIZ2;
        EdgeOverScrollEventDispatchView edgeOverScrollEventDispatchView;
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            f0(searchCardParams, aweme, itemMobParam);
        } else {
            e0(searchCardParams, aweme, itemMobParam);
        }
        List<String> list = SearchBackGestureOptAB.LIZ;
        boolean z2 = true;
        if (SearchBackGestureOptAB.LIZLLL(getQContext().context()) && (edgeOverScrollEventDispatchView = (EdgeOverScrollEventDispatchView) this.o.getValue()) != null) {
            ViewGroup viewGroup = null;
            if (C21629519e6.LJJJIL(aweme)) {
                edgeOverScrollEventDispatchView.setEnabledDispatch(true);
                edgeOverScrollEventDispatchView.setGestureMappingEnabled(true);
                View rootView = getQContext().getUiManager().getRootView(SearchVideoModule.class);
                if (rootView instanceof ViewGroup) {
                    viewGroup = (ViewGroup) rootView;
                }
                edgeOverScrollEventDispatchView.setTargetView(viewGroup);
                edgeOverScrollEventDispatchView.setEdgeSwipeCallback(new ALambdaS494S0200000_21(this, aweme, 0));
                SearchSwipeBackViewModel searchSwipeBackViewModelO0 = o0();
                if (searchSwipeBackViewModelO0 != null) {
                    searchSwipeBackViewModelO0.Zk1(getQContext().lifecycleOwner(), this.G);
                }
            } else {
                edgeOverScrollEventDispatchView.setEnabledDispatch(false);
                edgeOverScrollEventDispatchView.setGestureMappingEnabled(false);
                edgeOverScrollEventDispatchView.setTargetView(null);
                edgeOverScrollEventDispatchView.setEdgeSwipeCallback(null);
                SearchSwipeBackViewModel searchSwipeBackViewModelO02 = o0();
                if (searchSwipeBackViewModelO02 != null) {
                    searchSwipeBackViewModelO02.al1(this.G);
                }
            }
        }
        c0();
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (c863720Xnj2 = searchCardParams2.V) != null && (autoPlayConfigLIZ2 = c863720Xnj2.LIZ()) != null && autoPlayConfigLIZ2.needPartPlay()) {
            z = true;
        } else {
            z = false;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIJJI(!z);
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.i;
        if (searchSlidesPhotosAlbum2 != null) {
            searchSlidesPhotosAlbum2.LJIIL = 1800L;
            searchSlidesPhotosAlbum2.LJIILIIL = 700L;
        }
        C1660070tBy c1660070tBy = this.j;
        if (c1660070tBy != null) {
            c1660070tBy.LJIILJJIL(!z);
        }
        C1660070tBy c1660070tBy2 = this.j;
        if (c1660070tBy2 != null) {
            c1660070tBy2.LJIIIZ = 1800L;
            c1660070tBy2.LJIIJ = 700L;
        }
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 == null || (c863720Xnj = searchCardParams3.V) == null || (autoPlayConfigLIZ = c863720Xnj.LIZ()) == null || !autoPlayConfigLIZ.needMute()) {
            z2 = false;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum3 = this.i;
        if (searchSlidesPhotosAlbum3 != null && (slidesPhotosView = searchSlidesPhotosAlbum3.LIZLLL) != null) {
            slidesPhotosView.setVideoMute(z2);
        }
        C1660070tBy c1660070tBy3 = this.j;
        if (c1660070tBy3 != null && (commonHorizonView = c1660070tBy3.LIZLLL) != null) {
            commonHorizonView.setVideoMute(z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.ss.android.ugc.aweme.discover.widget.LongPressLayoutForSlidesPhotos] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
    public final void e0(final SearchCardParams searchCardParams, final Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        String strInvoke;
        ?? r3;
        Function1<? super Aweme, String> function1;
        SlidesPhotosView slidesPhotosView;
        p0().setVisibility(0);
        if (this.i == null) {
            this.i = new SearchSlidesPhotosAlbum(p0(), getQContext().getUiManager().getFragment(), getView().getLayoutParams().width, getView().getLayoutParams().height, Integer.valueOf(searchCardParams.c), PlayMobType.DRIVEN, 64);
            searchCardParams.L = new ALambdaS852S0100000_21(this, 43);
            Function0<Unit> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
            this.k = null;
            this.k = PhotosService.LIZIZ.LJJLIIIJLJLI(new PlayFinishObserveParam(getQContext().context(), getQContext().getUiManager().getFragment(), new ALambdaS905S0100000_21(this, 3), new ALambdaS852S0100000_21(this, 44), null, true));
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.i;
            if (searchSlidesPhotosAlbum != null) {
                searchSlidesPhotosAlbum.LIZ(new ViewPager.OnPageChangeListener() { // from class: X.0Xil
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            c860660XinN0.d.setValue(Integer.valueOf(i));
                        }
                        if (aweme.isAd() && i == 1) {
                            SearchAdDataUtils.INSTANCE.logAd(aweme, "slide", "image", false, 0L, null, true);
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        boolean zBooleanValue;
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            Boolean boolX0 = this.a.x0();
                            if (boolX0 != null) {
                                zBooleanValue = boolX0.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            c860660XinN0.Yk1(i, zBooleanValue);
                        }
                        List<ImageUrlStruct> list = aweme.images;
                        if (list != null) {
                            SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.a;
                            if (list.size() > 1 && list.size() - 1 == i) {
                                searchSlidesPhotosPresenter.y0(false);
                            }
                        }
                        searchCardParams.y = i;
                        aweme.photosCurPos = i;
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            c860660XinN0.b.setValue(new C775990UPi(i, f, i2));
                        }
                    }
                });
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.i;
            if (searchSlidesPhotosAlbum2 != null) {
                searchSlidesPhotosAlbum2.LJI = new InterfaceC1661720tEd() { // from class: X.0Xio
                    @Override // X.InterfaceC1661720tEd
                    public final void isInFastSpeedMode() {
                    }

                    @Override // X.InterfaceC1661720tEd
                    public final MutableLiveData getProgressLiveData() {
                        return this.LIZ.x;
                    }

                    @Override // X.InterfaceC1661720tEd
                    public final LifecycleOwner getLifeCycleOwner() {
                        Fragment fragment = this.LIZ.getQContext().getUiManager().getFragment();
                        if (fragment != null) {
                            return fragment.getViewLifecycleOwner();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1661720tEd
                    public final boolean isPlaying() {
                        QLiveData<Boolean> qLiveData;
                        C865370XqO c865370XqOU = this.LIZ.U();
                        if (c865370XqOU != null && (qLiveData = c865370XqOU.y) != null) {
                            return Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE);
                        }
                        return false;
                    }
                };
                searchSlidesPhotosAlbum2.LJIIJJI = new ALambdaS905S0100000_21(this, 4);
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum3 = this.i;
            if (searchSlidesPhotosAlbum3 != null) {
                ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor = new ISlidesPhotosViewPagerInterceptor() { // from class: X.0XiZ
                    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
                    public final boolean interceptInLastPage() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
                    public final boolean interceptInFirstPage() {
                        List<String> list = SearchBackGestureOptAB.LIZ;
                        return SearchBackGestureOptAB.LIZLLL(this.LIZ.getQContext().context());
                    }
                };
                SlidesPhotosView slidesPhotosView2 = searchSlidesPhotosAlbum3.LIZLLL;
                if (slidesPhotosView2 != null) {
                    slidesPhotosView2.setSlidesPhotosViewPagerInterceptor(iSlidesPhotosViewPagerInterceptor);
                }
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum4 = this.i;
            if (searchSlidesPhotosAlbum4 != null) {
                SimpleScrollInterceptor simpleScrollInterceptor = new SimpleScrollInterceptor() { // from class: X.0Xiy
                };
                SlidesPhotosView slidesPhotosView3 = searchSlidesPhotosAlbum4.LIZLLL;
                if (slidesPhotosView3 != null) {
                    slidesPhotosView3.setScrollInterceptor(simpleScrollInterceptor);
                }
            }
            LinearLayoutForSlidesPhotos linearLayoutForSlidesPhotosP0 = p0();
            if (linearLayoutForSlidesPhotosP0 != null) {
                TimonTransmit.android_view_View_post(linearLayoutForSlidesPhotosP0, new Runnable() { // from class: X.0Xit
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.a;
                        SearchTouchDelegate searchTouchDelegateR0 = searchSlidesPhotosPresenter.r0(searchSlidesPhotosPresenter.p0(), searchCardParams);
                        if (searchTouchDelegateR0 != null) {
                            SearchTouchDelegate.LIZIZ(searchTouchDelegateR0, this.a.p0(), 0, 0, (int) C850710XIs.LIZIZ(66), 0, null, SearchTouchDelegate.MoveType.X_MOVE, true, false, 288);
                        }
                    }
                });
            }
            LinearLayoutForSlidesPhotos linearLayoutForSlidesPhotosP02 = p0();
            if (linearLayoutForSlidesPhotosP02 != null) {
                linearLayoutForSlidesPhotosP02.setHandler((Handler) this.v.getValue());
                linearLayoutForSlidesPhotosP02.setMsgTap(0);
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum5 = this.i;
            if (searchSlidesPhotosAlbum5 != null) {
                searchSlidesPhotosAlbum5.LJIILJJIL = new InterfaceC1660120tC3() { // from class: X.0Xiq
                    @Override // X.InterfaceC1660120tC3
                    public final void LIZ() {
                        String nickname;
                        QLiveData<Unit> qLiveData;
                        Aweme aweme2;
                        User author;
                        if (this.LIZ.s0()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("aweme.name:");
                            SearchCardParams searchCardParams2 = searchCardParams;
                            if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null && (author = aweme2.getAuthor()) != null) {
                                nickname = author.getNickname();
                            } else {
                                nickname = null;
                            }
                            sb.append(nickname);
                            StringBuilderCache.release(sb);
                            C860660Xin c860660XinN0 = this.LIZ.n0();
                            if (c860660XinN0 != null && (qLiveData = c860660XinN0.i) != null) {
                                qLiveData.postValue(null);
                            }
                        }
                    }
                };
            }
        }
        if (!PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !aweme.isImageBeat) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum6 = this.i;
            if (searchSlidesPhotosAlbum6 != null && (slidesPhotosView = searchSlidesPhotosAlbum6.LIZLLL) != null) {
                str = null;
                slidesPhotosView.setCustomProgressCallback(null);
            } else {
                str = null;
            }
        } else {
            str = null;
            str = null;
            str = null;
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum7 = this.i;
            if (searchSlidesPhotosAlbum7 != null) {
                InterfaceC1661730tEe interfaceC1661730tEe = new InterfaceC1661730tEe() { // from class: X.0Xj1
                    @Override // X.InterfaceC1661730tEe
                    public final void checkNextEnabled() {
                    }

                    @Override // X.InterfaceC1661730tEe
                    public final void checkRepeatEnabled() {
                    }

                    @Override // X.InterfaceC1661730tEe
                    public final void onPlayCompleted(int i) {
                    }

                    @Override // X.InterfaceC1661730tEe
                    public final boolean checkTaskEnable() {
                        boolean z;
                        String str2;
                        QLiveData<C860990XjK> qLiveData;
                        C860990XjK value;
                        if (((Boolean) SearchSlidesMusicLeakFix.LIZ.getValue()).booleanValue()) {
                            Fragment fragment = this.LIZ.getQContext().getUiManager().getFragment();
                            if (fragment != null && fragment.isVisible() && fragment.getUserVisibleHint() && fragment.isResumed()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C865370XqO c865370XqOU = this.LIZ.U();
                            String aid = null;
                            if (c865370XqOU != null && (qLiveData = c865370XqOU.h) != null && (value = qLiveData.getValue()) != null) {
                                str2 = value.LIZ;
                            } else {
                                str2 = null;
                            }
                            Aweme aweme2 = aweme;
                            if (aweme2 != null) {
                                aid = aweme2.getAid();
                            }
                            boolean zEquals = TextUtils.equals(str2, aid);
                            if (!z || !zEquals) {
                                return false;
                            }
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1661730tEe
                    public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                        C860660Xin c860660XinN0 = this.LIZ.n0();
                        if (c860660XinN0 != null) {
                            c860660XinN0.e.setValue(new C408760Ftf(i, f, f2, j, z, j2));
                        }
                    }
                };
                SlidesPhotosView slidesPhotosView4 = searchSlidesPhotosAlbum7.LIZLLL;
                if (slidesPhotosView4 != null) {
                    slidesPhotosView4.setCustomProgressCallback(interfaceC1661730tEe);
                }
            }
        }
        if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
            strInvoke = function1.invoke(aweme);
        } else {
            strInvoke = str;
        }
        HashMap<String, String> mapLIZIZ = C02JM.LIZIZ(i0(itemMobParam, strInvoke));
        LongPressLayout longPressLayout = (LongPressLayout) getQuery().findViewByIdFromParent(R.id.p23);
        if ((longPressLayout instanceof LongPressLayoutForSlidesPhotos) && (r3 = (LongPressLayoutForSlidesPhotos) longPressLayout) != 0) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum8 = this.i;
            ?? slidesViewPager = str;
            if (searchSlidesPhotosAlbum8 != null) {
                SlidesPhotosView slidesPhotosView5 = searchSlidesPhotosAlbum8.LIZLLL;
                slidesViewPager = str;
                if (slidesPhotosView5 != null) {
                    slidesViewPager = slidesPhotosView5.getSlidesViewPager();
                }
            }
            r3.setTouchPassThroughTargetView(slidesViewPager);
        }
        if (searchCardParams.x == null) {
            searchCardParams.x = new InterfaceC867220XtN() { // from class: X.0XiU
                @Override // X.InterfaceC867220XtN
                public final Bitmap LIZ() {
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum9 = this.LIZ.i;
                    if (searchSlidesPhotosAlbum9 != null) {
                        return searchSlidesPhotosAlbum9.LJFF();
                    }
                    return null;
                }
            };
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum9 = this.i;
        if (searchSlidesPhotosAlbum9 != null) {
            searchSlidesPhotosAlbum9.LIZIZ(aweme, getView().getLayoutParams().width, getView().getLayoutParams().height, mapLIZIZ, ScaleType.AUTO_MODE, true, q0(aweme), 300L, true, 0);
        }
        getQContext().getUiManager().addBindFinishListener(new QIManagerBindListener() { // from class: X.0XjA
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
                this.LIZ.getQContext().getUiManager().removeBindFinishListener(this);
                Handler handlerMain = QExecutor.INSTANCE.main();
                final SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.LIZ;
                handlerMain.post(new Runnable() { // from class: X.0XiQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum10 = searchSlidesPhotosPresenter.i;
                        if (searchSlidesPhotosAlbum10 != null) {
                            searchSlidesPhotosAlbum10.LIZLLL();
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.ss.android.ugc.aweme.discover.widget.LongPressLayoutForSlidesPhotos] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
    public final void f0(final SearchCardParams searchCardParams, final Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        String strInvoke;
        ?? r3;
        Function1<? super Aweme, String> function1;
        p0().setVisibility(0);
        if (this.j == null) {
            this.j = new C1660070tBy(p0(), getQContext().getUiManager().getFragment(), Integer.valueOf(searchCardParams.c), PlayMobType.DRIVEN, null, null, 48);
            searchCardParams.M = new ALambdaS852S0100000_21(this, 45);
            Function0<Unit> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
            this.k = null;
            this.k = PhotosService.LIZIZ.LJJLIIIJLJLI(new PlayFinishObserveParam(getQContext().context(), getQContext().getUiManager().getFragment(), new ALambdaS905S0100000_21(this, 5), new ALambdaS852S0100000_21(this, 46), null, true));
            C1660070tBy c1660070tBy = this.j;
            if (c1660070tBy != null) {
                c1660070tBy.LIZ(new ViewPager.OnPageChangeListener() { // from class: X.0Xim
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            c860660XinN0.d.setValue(Integer.valueOf(i));
                        }
                        if (aweme.isAd() && i == 1) {
                            SearchAdDataUtils.INSTANCE.logAd(aweme, "slide", "image", false, 0L, null, true);
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        boolean zBooleanValue;
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            Boolean boolX0 = this.a.x0();
                            if (boolX0 != null) {
                                zBooleanValue = boolX0.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            c860660XinN0.Yk1(i, zBooleanValue);
                        }
                        List<ImageUrlStruct> list = aweme.images;
                        if (list != null) {
                            SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.a;
                            if (list.size() > 1 && list.size() - 1 == i) {
                                searchSlidesPhotosPresenter.y0(false);
                            }
                        }
                        searchCardParams.y = i;
                        aweme.photosCurPos = i;
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        C860660Xin c860660XinN0 = this.a.n0();
                        if (c860660XinN0 != null) {
                            c860660XinN0.b.setValue(new C775990UPi(i, f, i2));
                        }
                    }
                });
            }
            C1660070tBy c1660070tBy2 = this.j;
            if (c1660070tBy2 != null) {
                c1660070tBy2.LJI = new IPlayerContext() { // from class: X.0Xip
                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final LiveData<MusicProgressParams> getProgressLiveData() {
                        return this.a.x;
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final boolean isInFastSpeedMode() {
                        return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final boolean isPlaying() {
                        QLiveData<Boolean> qLiveData;
                        C865370XqO c865370XqOU = this.a.U();
                        if (c865370XqOU != null && (qLiveData = c865370XqOU.y) != null) {
                            return Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE);
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final LifecycleOwner getLifeCycleOwner() {
                        LifecycleOwner viewLifecycleOwner = null;
                        try {
                            Fragment fragment = this.a.getQContext().getUiManager().getFragment();
                            if (fragment != null) {
                                viewLifecycleOwner = fragment.getViewLifecycleOwner();
                                return viewLifecycleOwner;
                            }
                        } catch (IllegalStateException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pho27.SearchSlidesPhotosPresenter$bindSlidesPhotosNew$5", "getLifeCycleOwner", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        }
                        return viewLifecycleOwner;
                    }
                };
                c1660070tBy2.LJIIZILJ = new ALambdaS905S0100000_21(this, 6);
            }
            C1660070tBy c1660070tBy3 = this.j;
            if (c1660070tBy3 != null) {
                IHorizonPagerInterceptor iHorizonPagerInterceptor = new IHorizonPagerInterceptor() { // from class: X.0Xia
                    @Override // com.bytedance.android.horizon.ui.IHorizonPagerInterceptor
                    public final boolean interceptInLastPage() {
                        return false;
                    }

                    @Override // com.bytedance.android.horizon.ui.IHorizonPagerInterceptor
                    public final boolean interceptInFirstPage() {
                        List<String> list = SearchBackGestureOptAB.LIZ;
                        return SearchBackGestureOptAB.LIZLLL(this.LIZ.getQContext().context());
                    }
                };
                CommonHorizonView commonHorizonView = c1660070tBy3.LIZLLL;
                if (commonHorizonView != null) {
                    commonHorizonView.pagerInterceptor = iHorizonPagerInterceptor;
                }
            }
            C1660070tBy c1660070tBy4 = this.j;
            if (c1660070tBy4 != null) {
                SimpleScrollInterceptor simpleScrollInterceptor = new SimpleScrollInterceptor() { // from class: X.0Xiz
                };
                CommonHorizonView commonHorizonView2 = c1660070tBy4.LIZLLL;
                if (commonHorizonView2 != null) {
                    commonHorizonView2.scrollInterceptor = simpleScrollInterceptor;
                }
            }
            LinearLayoutForSlidesPhotos linearLayoutForSlidesPhotosP0 = p0();
            if (linearLayoutForSlidesPhotosP0 != null) {
                TimonTransmit.android_view_View_post(linearLayoutForSlidesPhotosP0, new Runnable() { // from class: X.0Xiw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.a;
                        SearchTouchDelegate searchTouchDelegateR0 = searchSlidesPhotosPresenter.r0(searchSlidesPhotosPresenter.p0(), searchCardParams);
                        if (searchTouchDelegateR0 != null) {
                            SearchTouchDelegate.LIZIZ(searchTouchDelegateR0, this.a.p0(), 0, 0, (int) C850710XIs.LIZIZ(66), 0, null, SearchTouchDelegate.MoveType.X_MOVE, true, false, 288);
                        }
                    }
                });
            }
            LinearLayoutForSlidesPhotos linearLayoutForSlidesPhotosP02 = p0();
            if (linearLayoutForSlidesPhotosP02 != null) {
                linearLayoutForSlidesPhotosP02.setHandler((Handler) this.v.getValue());
                linearLayoutForSlidesPhotosP02.setMsgTap(0);
            }
            C1660070tBy c1660070tBy5 = this.j;
            if (c1660070tBy5 != null) {
                c1660070tBy5.LJIILIIL = new InterfaceC1660120tC3() { // from class: X.0Xir
                    @Override // X.InterfaceC1660120tC3
                    public final void LIZ() {
                        String nickname;
                        QLiveData<Unit> qLiveData;
                        Aweme aweme2;
                        User author;
                        if (this.LIZ.s0()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("aweme.name:");
                            SearchCardParams searchCardParams2 = searchCardParams;
                            if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null && (author = aweme2.getAuthor()) != null) {
                                nickname = author.getNickname();
                            } else {
                                nickname = null;
                            }
                            sb.append(nickname);
                            StringBuilderCache.release(sb);
                            C860660Xin c860660XinN0 = this.LIZ.n0();
                            if (c860660XinN0 != null && (qLiveData = c860660XinN0.i) != null) {
                                qLiveData.postValue(null);
                            }
                        }
                    }
                };
            }
        }
        if (!PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !aweme.isImageBeat) {
            C1660070tBy c1660070tBy6 = this.j;
            if (c1660070tBy6 != null) {
                C860760Xix c860760Xix = this.L;
                CommonHorizonView commonHorizonView3 = c1660070tBy6.LIZLLL;
                if (commonHorizonView3 != null) {
                    commonHorizonView3.removeProgressCallback(c860760Xix);
                }
            }
            C1660070tBy c1660070tBy7 = this.j;
            str = null;
            str = null;
            if (c1660070tBy7 != null) {
                c1660070tBy7.LJIILIIL(null);
            }
        } else {
            str = null;
            str = null;
            C1660070tBy c1660070tBy8 = this.j;
            if (c1660070tBy8 != null) {
                C860760Xix c860760Xix2 = this.L;
                CommonHorizonView commonHorizonView4 = c1660070tBy8.LIZLLL;
                if (commonHorizonView4 != null) {
                    commonHorizonView4.addProgressCallback(c860760Xix2);
                }
            }
            C1660070tBy c1660070tBy9 = this.j;
            if (c1660070tBy9 != null) {
                c1660070tBy9.LJIILIIL(this.M);
            }
        }
        if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
            strInvoke = function1.invoke(aweme);
        } else {
            strInvoke = str;
        }
        HashMap<String, String> mapLIZIZ = C02JM.LIZIZ(i0(itemMobParam, strInvoke));
        LongPressLayout longPressLayout = (LongPressLayout) getQuery().findViewByIdFromParent(R.id.p23);
        if ((longPressLayout instanceof LongPressLayoutForSlidesPhotos) && (r3 = (LongPressLayoutForSlidesPhotos) longPressLayout) != 0) {
            C1660070tBy c1660070tBy10 = this.j;
            ?? handyViewPager = str;
            if (c1660070tBy10 != null) {
                CommonHorizonView commonHorizonView5 = c1660070tBy10.LIZLLL;
                handyViewPager = str;
                if (commonHorizonView5 != null) {
                    handyViewPager = commonHorizonView5.getHandyViewPager();
                }
            }
            r3.setTouchPassThroughTargetView(handyViewPager);
        }
        if (searchCardParams.x == null) {
            searchCardParams.x = new InterfaceC867220XtN() { // from class: X.0XiV
                @Override // X.InterfaceC867220XtN
                public final Bitmap LIZ() {
                    C1660070tBy c1660070tBy11 = this.LIZ.j;
                    if (c1660070tBy11 != null) {
                        return c1660070tBy11.LJFF();
                    }
                    return null;
                }
            };
        }
        C1660070tBy c1660070tBy11 = this.j;
        if (c1660070tBy11 != null) {
            c1660070tBy11.LIZIZ(aweme, mapLIZIZ, HorizonScaleType.AUTO_MODE, true, q0(aweme), 300L, true, 0);
        }
        getQContext().getUiManager().addBindFinishListener(new QIManagerBindListener() { // from class: X.0XjB
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
                this.LIZ.getQContext().getUiManager().removeBindFinishListener(this);
                Handler handlerMain = QExecutor.INSTANCE.main();
                final SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = this.LIZ;
                handlerMain.post(new Runnable() { // from class: X.0XiR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1660070tBy c1660070tBy12 = searchSlidesPhotosPresenter.j;
                        if (c1660070tBy12 != null) {
                            c1660070tBy12.LIZLLL();
                        }
                    }
                });
            }
        });
    }
}
