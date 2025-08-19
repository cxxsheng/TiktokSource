package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.AbstractC1657390t7e;
import X.C04T2;
import X.C0G0D;
import X.C1025120cfr;
import X.C1303190juM;
import X.C1388050m7E;
import X.C1655810t56;
import X.C1656570t6K;
import X.C1656620t6P;
import X.C1656760t6d;
import X.C1656780t6f;
import X.C1656790t6g;
import X.C1656820t6j;
import X.C1656840t6l;
import X.C1657040t75;
import X.C1657050t76;
import X.C1657080t79;
import X.C1657090t7A;
import X.C1657100t7B;
import X.C1657110t7C;
import X.C1657140t7F;
import X.C1657150t7G;
import X.C1657170t7I;
import X.C1657200t7L;
import X.C1657210t7M;
import X.C1657220t7N;
import X.C1657230t7O;
import X.C1657310t7W;
import X.C1657360t7b;
import X.C1657380t7d;
import X.C1657500t7p;
import X.C1657820t8L;
import X.C1659220tAb;
import X.C1663390tHK;
import X.C1664430tJ0;
import X.C1664950tJq;
import X.C1665260tKL;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1680020ti9;
import X.C1690660tzJ;
import X.C1965607gB;
import X.C21629519e6;
import X.C218500m4;
import X.C2277008pJ;
import X.C2319041FjH;
import X.C787580UoD;
import X.C787590UoE;
import X.C818380Vwn;
import X.C861580XkH;
import X.C931350aEc;
import X.C962320b2Z;
import X.InterfaceC1657250t7Q;
import X.InterfaceC1657260t7R;
import X.InterfaceC1657320t7X;
import X.InterfaceC1657510t7q;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659110tAQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1660680tCx;
import X.InterfaceC1660710tD0;
import X.InterfaceC1661380tE5;
import Y.AObjectS144S0100000_4;
import Y.AObjectS157S0100000_19;
import Y.AObjectS170S0100000_33;
import Y.AObserverS249S0100000_19;
import Y.AObserverS263S0100000_33;
import Y.AObserverS393S0200000_24;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.ies.ugc.aweme.ab.FixPhotosFeedPinchPivotAB;
import com.bytedance.ies.ugc.aweme.horizon.experiment.PhotoFixLongPressTouch;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.event.event.PhotosPausePhotoEvent;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPlayControlState;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdImageUnitySettings;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.playcontrol.states.ProcessLifecycleState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public class CommonPhotosInitPresenter extends C818380Vwn implements InterfaceC1660710tD0, InterfaceC1659110tAQ, InterfaceC1657510t7q, InterfaceC1657250t7Q {
    public static final /* synthetic */ int V = 0;
    public boolean A;
    public CommonHorizonConfig B;
    public int C;
    public boolean D;
    public ViewGroup E;
    public boolean F;
    public C1657050t76 G;
    public C1665260tKL H;
    public final TransmitHandler I;

    /* renamed from: J, reason: collision with root package name */
    public final C1657110t7C f7692J;
    public final C1657090t7A K;
    public final C1657380t7d L;
    public final C787590UoE M;
    public final C787580UoD N;

    /* renamed from: O, reason: collision with root package name */
    public final C1657040t75 f7693O;
    public final C1656790t6g P;
    public final C1656840t6l Q;
    public final MutableLiveData<MusicProgressParams> R;
    public final C1656780t6f S;
    public final C1657140t7F T;
    public final C1657100t7B U;

    /* renamed from: m, reason: collision with root package name */
    public final View f7694m;
    public CommonHorizonView n;
    public final C1657170t7I o;
    public final C1657150t7G p;
    public final C1657210t7M q;
    public final C1657220t7N r;
    public final C1657230t7O s;

    /* renamed from: t, reason: collision with root package name */
    public final C1657200t7L f7695t;
    public LongPressLayout u;
    public boolean v;
    public InterfaceC1657860t8P w;
    public C1657080t79 x;
    public IPinchViewModel y;
    public QPlayVM z;

    @Override // X.C818380Vwn
    public final boolean U() {
        return true;
    }

    @Override // X.InterfaceC1657250t7Q
    public final String getTag() {
        return "CommonPhotosPresenter";
    }

    @Override // X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.L;
    }

    public final int X() {
        List<ImageUrlStruct> list;
        Aweme aweme = this.j;
        if (aweme != null && (list = aweme.images) != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZIZ() {
        this.v = true;
        C1657080t79 c1657080t79 = this.x;
        if (c1657080t79 != null) {
            c1657080t79.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.BEFORE_PAUSE, false);
        }
        C1657080t79 c1657080t792 = this.x;
        if (c1657080t792 != null) {
            c1657080t792.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.AFTER_PAUSE, false);
        }
    }

    @Override // X.InterfaceC1659110tAQ
    public final void LIZJ() {
        if (this.v) {
            this.v = false;
            C1657080t79 c1657080t79 = this.x;
            if (c1657080t79 != null) {
                c1657080t79.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.BEFORE_RESUME, false);
            }
            C1657080t79 c1657080t792 = this.x;
            if (c1657080t792 != null) {
                c1657080t792.onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment.AFTER_RESUME, false);
            }
        }
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        C1673830tYA<Boolean> c1673830tYA;
        Lifecycle lifecycle;
        Map<Class<? extends C04T2>, List<C1657360t7b<?>>> map;
        List listLIZ;
        C1657170t7I c1657170t7I = this.o;
        C1657310t7W c1657310t7W = c1657170t7I.LIZIZ;
        if (c1657310t7W != null && (map = c1657310t7W.LIZ) != null) {
            for (Map.Entry<Class<? extends C04T2>, List<C1657360t7b<?>>> entry : map.entrySet()) {
                C1657310t7W c1657310t7W2 = c1657170t7I.LIZIZ;
                if (c1657310t7W2 != null && (listLIZ = c1657310t7W2.LIZ(entry.getKey())) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    Iterator it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1657320t7X) it.next()).unBind();
                        arrayList.add(Unit.INSTANCE);
                    }
                }
            }
        }
        c1657170t7I.LJII.LIZ = null;
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this.M);
        LifecycleOwner lifeCycleOwner = this.S.getLifeCycleOwner();
        if (lifeCycleOwner != null && (lifecycle = lifeCycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.N);
        }
        C1665260tKL c1665260tKL = this.H;
        if (c1665260tKL != null) {
            c1665260tKL.d = MapsKt__MapsKt.emptyMap();
            C1673740tY1 c1673740tY1 = c1665260tKL.i;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
                c1673830tYA.removeObserver(c1665260tKL.j);
            }
            c1665260tKL.b.removeIPlayListener(c1665260tKL);
        }
    }

    public void Y(CommonHorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        PhotosService.LIZIZ.LJJJJJL(this.j, config);
    }

    public final boolean W(String str) {
        Aweme aweme;
        if (str == null) {
            return false;
        }
        String aid = null;
        if (Intrinsics.areEqual(this.h, "chat")) {
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (aweme = videoItemParams.forwardOriginAweme) != null) {
                aid = aweme.getAid();
            }
            return TextUtils.equals(aid, str);
        }
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        return TextUtils.equals(aid, str);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        CommonHorizonView commonHorizonView = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this, "onVideoEvent");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.curPos", Integer.valueOf(event.LIZJ));
            c1664430tJ0LIZ.LIZLLL();
            CommonHorizonView commonHorizonView2 = this.n;
            if (commonHorizonView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            } else {
                commonHorizonView = commonHorizonView2;
            }
            commonHorizonView.setCurrentPosition(event.LIZJ, false, 0L);
        }
    }

    public final void Z(long j) {
        if (j > 0) {
            this.I.postDelayed(this.f7692J.LIZJ, j);
            return;
        }
        if (C21629519e6.LJJJLIIL(this.j)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1657110t7C c1657110t7C = this.f7692J;
            long j2 = jCurrentTimeMillis - c1657110t7C.LIZ;
            if (1 <= j2 && j2 < 4000) {
                this.I.postDelayed(c1657110t7C.LIZJ, 4000 - j2);
                return;
            }
        }
        C1657110t7C c1657110t7C2 = this.f7692J;
        if (c1657110t7C2.LJ) {
            return;
        }
        c1657110t7C2.LJ = true;
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        EventBusWrapper.post(new C1965607gB(eventType, aweme, false));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMiniDetailPlayerPositionEvent(C1656570t6K event) {
        String aid;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h)) {
            C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this, "onMiniDetailPlayerPositionEvent");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.progress", Float.valueOf(event.LIZJ));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.aid", event.LIZIZ);
            c1664430tJ0LIZ.LIZLLL();
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.seek(this.j, event.LIZJ);
            }
        }
    }

    @Subscribe
    public final void onReceiveSlidesGalleryEvent(C1656620t6P event) {
        int iHashCode;
        String aid;
        Fragment fragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this, "onReceiveSlidesGalleryEvent");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (C21629519e6.LJJJJZI(this.j)) {
            return;
        }
        Integer num = event.LIZJ;
        VideoItemParams videoItemParams = this.videoItemParams;
        CommonHorizonView commonHorizonView = null;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        if (num != null && num.intValue() == iHashCode) {
            String str = event.LIZ;
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZIZ, this.h) && event.LIZLLL) {
                c1664430tJ0LIZ.LIZIZ("cancelLoop");
                CommonHorizonView commonHorizonView2 = this.n;
                if (commonHorizonView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                } else {
                    commonHorizonView = commonHorizonView2;
                }
                commonHorizonView.stopLoop();
                if (C21629519e6.LJJJLIIL(this.j)) {
                    QmiHandler.removeCallbacks2(this.I, this.f7692J.LIZJ);
                }
            }
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSlidesPhotosDragPhotoEvent(PhotosPausePhotoEvent event) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        FeedPhotosPlayControlState.Type type;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h) && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this, "onSlidesPhotosDragPhotoEvent");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.resume", Boolean.valueOf(event.LIZJ));
            c1664430tJ0LIZ.LIZLLL();
            if (event.LIZJ) {
                type = FeedPhotosPlayControlState.Type.Resume;
            } else {
                type = FeedPhotosPlayControlState.Type.Pause;
            }
            this.o.LIZ(new FeedPhotosPlayControlState(type));
        }
    }

    @Override // X.InterfaceC1660710tD0
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View view;
        if (this.u == null) {
            this.u = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f7694m, R.id.p23);
        }
        Lazy lazy = PhotoFixLongPressTouch.LIZ;
        if (((Boolean) PhotoFixLongPressTouch.LIZ.getValue()).booleanValue()) {
            LongPressLayout longPressLayout = this.u;
            Object parent = null;
            if (longPressLayout != null) {
                parent = longPressLayout.getParent();
            }
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return false;
            }
            return view.dispatchTouchEvent(motionEvent);
        }
        LongPressLayout longPressLayout2 = this.u;
        if (longPressLayout2 == null) {
            return false;
        }
        return longPressLayout2.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0t7H] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0t7A] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0t7d] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0UoE] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0UoD] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0t75] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0t6g] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0t6l] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0t7F] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0t7B] */
    public CommonPhotosInitPresenter(View holderRootView) {
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.f7694m = holderRootView;
        this.o = new C1657170t7I(this);
        this.p = new C1657150t7G(0);
        this.q = new C1657210t7M(0);
        this.r = new C1657220t7N();
        this.s = new C1657230t7O();
        this.f7695t = new C1657200t7L(0);
        this.A = true;
        this.B = CommonHorizonConfig.LJJL;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonPhotosInitPresenter_<init>_mHandler");
        this.I = transmitHandler;
        this.f7692J = new C1657110t7C(new CommonPhotosInitPresenter$logPlayFinishEventContext$1(this), new Runnable() { // from class: X.0t7H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Z(0L);
            }
        });
        this.K = new HorizonImageLoadListener() { // from class: X.0t7A
            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onStarted(int i) {
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onBlurHashCompleted(C1664360tIt params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onCompleted(HorizonImageLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.a;
                if (params.LJ == 0) {
                    if (!commonPhotosInitPresenter.F) {
                        C1657080t79 c1657080t79 = commonPhotosInitPresenter.x;
                        if (c1657080t79 != null) {
                            c1657080t79.x40(true);
                        }
                        commonPhotosInitPresenter.F = true;
                        return;
                    }
                    return;
                }
                commonPhotosInitPresenter.getClass();
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onFailed(HorizonImageLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.a;
                if (params.LJ == 0) {
                    if (!commonPhotosInitPresenter.F) {
                        C1657080t79 c1657080t79 = commonPhotosInitPresenter.x;
                        if (c1657080t79 != null) {
                            c1657080t79.x40(false);
                        }
                        commonPhotosInitPresenter.F = true;
                        return;
                    }
                    return;
                }
                commonPhotosInitPresenter.getClass();
            }
        };
        this.L = new AbstractC1657390t7e() { // from class: X.0t7d
            @Override // X.InterfaceC1661390tE6
            public final String getModule() {
                return "Feed.Photos";
            }

            @Override // X.InterfaceC1661380tE5
            public final void LIZ(C1664430tJ0 builder) {
                String nickname;
                Intrinsics.checkNotNullParameter(builder, "builder");
                Aweme aweme = this.LIZIZ.j;
                if (aweme == null) {
                    return;
                }
                C1664430tJ0.LIZ(builder, "aid", aweme.getAid());
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                C1664430tJ0.LIZ(builder, "nickname", nickname);
                C1664430tJ0.LIZ(builder, "enter_from", this.LIZIZ.h);
                C1664430tJ0.LIZ(builder, "position", Integer.valueOf(this.LIZIZ.C));
            }
        };
        this.M = new ByteXGenericLifecycleObserver() { // from class: X.0UoE
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackgrounded();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackgrounded() {
                Boolean value;
                QLiveData<Boolean> qLiveData;
                FeedItemFragmentVM feedItemFragmentVM = this.a.e;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    value = qLiveData.getValue();
                } else {
                    value = null;
                }
                if (!C0G0D.LIZLLL(value)) {
                    return;
                }
                this.a.o.LIZ(new ProcessLifecycleState(ProcessLifecycleState.Type.ON_STOP));
            }
        };
        this.N = new ByteXGenericLifecycleObserver() { // from class: X.0UoD
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Boolean value;
                QLiveData<Boolean> qLiveData;
                FeedItemFragmentVM feedItemFragmentVM = this.a.e;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                    value = qLiveData.getValue();
                } else {
                    value = null;
                }
                if (!C0G0D.LIZLLL(value)) {
                    return;
                }
                this.a.o.LIZ(new ProcessLifecycleState(ProcessLifecycleState.Type.ON_DESTROY));
            }
        };
        this.f7693O = new ViewPager.OnPageChangeListener() { // from class: X.0t75
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C1657080t79 c1657080t79 = this.a.x;
                if (c1657080t79 != null) {
                    c1657080t79.IH(i, false);
                }
                InterfaceC1657860t8P interfaceC1657860t8P = this.a.w;
                if (interfaceC1657860t8P != null) {
                    interfaceC1657860t8P.xt(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Integer numValueOf;
                boolean z;
                List<ImageUrlStruct> list;
                QLiveData<Boolean> qLiveData;
                QLiveData<Integer> qLiveData2;
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.a;
                commonPhotosInitPresenter.C = i;
                InterfaceC1657860t8P interfaceC1657860t8P = commonPhotosInitPresenter.w;
                if (interfaceC1657860t8P != null) {
                    interfaceC1657860t8P.Xp(0.0f, i);
                }
                C1657080t79 c1657080t79 = this.a.x;
                boolean z2 = false;
                if (c1657080t79 != null) {
                    c1657080t79.RV(i, false);
                }
                VideoItemParams videoItemParams = this.a.videoItemParams;
                if (videoItemParams != null) {
                    Aweme aweme = videoItemParams.forwardOriginAweme;
                    if (aweme != null) {
                        aweme.photosCurPos = i;
                    }
                    Aweme aweme2 = videoItemParams.getAweme();
                    if (aweme2 != null) {
                        aweme2.photosCurPos = i;
                    }
                }
                C1655810t56 c1655810t56 = this.a.f;
                if (c1655810t56 != null && (qLiveData2 = c1655810t56.z) != null) {
                    qLiveData2.setValue(Integer.valueOf(i));
                }
                CommonPhotosInitPresenter commonPhotosInitPresenter2 = this.a;
                if (i == commonPhotosInitPresenter2.X() - 1 && commonPhotosInitPresenter2.X() > 1) {
                    commonPhotosInitPresenter2.Z(C1664950tJq.LJ(700L, commonPhotosInitPresenter2.j));
                    C1655810t56 c1655810t562 = commonPhotosInitPresenter2.f;
                    if (c1655810t562 != null && (qLiveData = c1655810t562.A) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                }
                C1657050t76 c1657050t76 = commonPhotosInitPresenter2.G;
                if (c1657050t76 != null) {
                    Aweme aweme3 = commonPhotosInitPresenter2.j;
                    c1657050t76.a = i;
                    if (aweme3 != null && (list = aweme3.images) != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
                    if (iAtLeastZeroInt == 0) {
                        c1657050t76.b = false;
                    } else {
                        int i2 = c1657050t76.a % iAtLeastZeroInt;
                        if (i2 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1657050t76.b = z;
                        if (i2 < iAtLeastZeroInt - 1) {
                            z2 = true;
                        }
                        c1657050t76.c = z2;
                    }
                }
                this.a.getClass();
                this.a.f7695t.getClass();
            }
        };
        this.P = new IProgressCallback() { // from class: X.0t6g
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
                FeedItemFragmentVM feedItemFragmentVM;
                QLiveData<String> qLiveData;
                String aid;
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.a;
                if (i >= commonPhotosInitPresenter.X() - 1 && (feedItemFragmentVM = commonPhotosInitPresenter.e) != null && (qLiveData = feedItemFragmentVM.P3) != null) {
                    Aweme aweme = commonPhotosInitPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    qLiveData.setValue(aid);
                }
            }

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                QLiveData<C1348690l5k> qLiveData;
                String aid;
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.a;
                C1655810t56 c1655810t56 = commonPhotosInitPresenter.f;
                if (c1655810t56 != null && (qLiveData = c1655810t56.B) != null) {
                    Aweme aweme = commonPhotosInitPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    qLiveData.setValue(new C1348690l5k(i, j, f2, aid));
                }
                C1657080t79 c1657080t79 = this.a.x;
                if (c1657080t79 != null) {
                    c1657080t79.b81(z, false);
                    c1657080t79.yB(z, false);
                }
            }
        };
        this.Q = new C1656820t6j() { // from class: X.0t6l
            /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean checkRepeatEnabled() {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r0 = r0.getFamiliarStoryService()
                    boolean r0 = r0.LJ()
                    r2 = 1
                    if (r0 != 0) goto L21
                    com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
                    boolean r0 = r0.LJJLI()
                    if (r0 != 0) goto L21
                    com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter r0 = r3.LIZ
                    X.0t8P r0 = r0.w
                    if (r0 == 0) goto L36
                    boolean r0 = r0.wL()
                    if (r0 != r2) goto L36
                L21:
                    r1 = 1
                L22:
                    com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter r0 = r3.LIZ
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                    boolean r0 = r0.LJJJLIIL()
                    if (r0 == 0) goto L35
                    if (r1 != 0) goto L35
                    com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter r0 = r3.LIZ
                    boolean r0 = r0.D
                    if (r0 != 0) goto L35
                    r2 = 0
                L35:
                    return r2
                L36:
                    X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                    com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter r0 = r3.LIZ
                    android.content.Context r0 = r0.a
                    boolean r0 = r1.LLJZ(r0)
                    if (r0 != 0) goto L21
                    com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter r0 = r3.LIZ
                    X.0t8P r1 = r0.w
                    if (r1 == 0) goto L58
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.k
                    int r0 = r1.o90(r0)
                    if (r0 != r2) goto L58
                    goto L21
                L58:
                    r1 = 0
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1656840t6l.checkRepeatEnabled():boolean");
            }

            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkTaskEnable() {
                FeedItemFragmentVM feedItemFragmentVM;
                QLiveData<Boolean> qLiveData;
                if (C1079290e5E.LIZIZ.LIZJ().LJJLIIJ()) {
                    return true;
                }
                if (this.LIZ.videoItemParams.fragment.getUserVisibleHint() && this.LIZ.videoItemParams.fragment.isResumed()) {
                    CommonPhotosInitPresenter commonPhotosInitPresenter = this.LIZ;
                    if (commonPhotosInitPresenter.f7695t.LIZ && (feedItemFragmentVM = commonPhotosInitPresenter.e) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C1656820t6j, com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                FragmentActivity activity;
                int iHashCode;
                C1660790tD8 videoModel;
                Fragment fragment;
                PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
                if (photosScaleService.LJIIIZ()) {
                    return Boolean.FALSE;
                }
                if (FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
                    return Boolean.TRUE;
                }
                VideoItemParams videoItemParams = this.LIZ.videoItemParams;
                CommonHorizonView commonHorizonView = null;
                if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                if (activity != null) {
                    iHashCode = activity.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (photosScaleService.LJIIZILJ(iHashCode)) {
                    return Boolean.TRUE;
                }
                if (C1079290e5E.LIZIZ.LIZJ().LJJLI()) {
                    CommonHorizonView commonHorizonView2 = this.LIZ.n;
                    if (commonHorizonView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                    } else {
                        commonHorizonView = commonHorizonView2;
                    }
                    CommonHorizonStruct currentStruct = commonHorizonView.getCurrentStruct();
                    if (currentStruct != null && (videoModel = currentStruct.getVideoModel()) != null && !videoModel.getVideoConfig().LIZ) {
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
                if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
                    return Boolean.TRUE;
                }
                CommentService.LIZ.getClass();
                if (!CommentServiceImpl.LLLL().LLJZ(this.LIZ.a) || photosScaleService.LJIIJ(PhotoScaleScene.COMMENT)) {
                    return null;
                }
                return Boolean.FALSE;
            }
        };
        this.R = new MutableLiveData<>();
        this.S = new C1656780t6f(this);
        this.T = new InterfaceC1660680tCx() { // from class: X.0t7F
            @Override // X.InterfaceC1660680tCx
            public final void LIZ() {
            }

            @Override // X.InterfaceC1660680tCx
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZIZ() {
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZLLL() {
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1()) {
                    return true;
                }
                return false;
            }
        };
        this.U = new SimpleScrollInterceptor() { // from class: X.0t7B
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                this.LIZ.getClass();
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel == null || !iPinchViewModel.Eg1() || this.LIZ.videoItemParams.LJJJLIIL()) {
                    return false;
                }
                CommonPhotosInitPresenter commonPhotosInitPresenter = this.LIZ;
                if (commonPhotosInitPresenter.C == commonPhotosInitPresenter.X() - 1) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL() && this.LIZ.C == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
                C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this.LIZ, "onInterceptSlideLeft");
                c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
                CommonHorizonView commonHorizonView = this.LIZ.n;
                if (commonHorizonView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                    commonHorizonView = null;
                }
                View pinchOriginView = commonHorizonView.getPinchOriginView();
                if ((pinchOriginView instanceof AssembleScaleView) && ((AssembleScaleView) pinchOriginView).LJIILIIL()) {
                    c1664430tJ0LIZ.LIZIZ("originView.scaling()");
                    c1664430tJ0LIZ.LIZJ();
                    return;
                }
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL()) {
                    c1664430tJ0LIZ.LIZIZ("notifyDismissWindow");
                    IPinchViewModel iPinchViewModel2 = this.LIZ.y;
                    if (iPinchViewModel2 != null) {
                        iPinchViewModel2.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                    }
                }
                c1664430tJ0LIZ.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.SimpleScrollInterceptor, com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
                C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this.LIZ, "onInterceptSlideRight");
                c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
                CommonHorizonView commonHorizonView = this.LIZ.n;
                if (commonHorizonView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                    commonHorizonView = null;
                }
                View pinchOriginView = commonHorizonView.getPinchOriginView();
                if ((pinchOriginView instanceof AssembleScaleView) && ((AssembleScaleView) pinchOriginView).LJIILIIL()) {
                    c1664430tJ0LIZ.LIZIZ("originView.scaling()");
                    c1664430tJ0LIZ.LIZJ();
                    return;
                }
                IPinchViewModel iPinchViewModel = this.LIZ.y;
                if (iPinchViewModel != null && iPinchViewModel.Eg1() && !this.LIZ.videoItemParams.LJJJLIIL()) {
                    c1664430tJ0LIZ.LIZIZ("notifyDismissWindow");
                    IPinchViewModel iPinchViewModel2 = this.LIZ.y;
                    if (iPinchViewModel2 != null) {
                        iPinchViewModel2.iH0(new C854520XXj(Boolean.TRUE, "slide"));
                    }
                }
                c1664430tJ0LIZ.LIZJ();
            }
        };
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.E = viewGroup;
        CommonHorizonConfig commonHorizonConfigV = V(this.videoItemParams);
        commonHorizonConfigV.LJJJJJ = Integer.valueOf(this.videoItemParams.getPageType());
        PlayMobType playMobType = PlayMobType.ACTIVE;
        Intrinsics.checkNotNullParameter(playMobType, "<set-?>");
        commonHorizonConfigV.LJJJJJL = playMobType;
        commonHorizonConfigV.LJJIL = ViewLeakFixV3.LIZ();
        this.B = commonHorizonConfigV;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        Fragment fragment = this.videoItemParams.fragment;
        ViewGroup viewGroup2 = null;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        commonHorizonParams.LIZIZ = activity;
        commonHorizonParams.setFragment(this.videoItemParams.fragment);
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        commonHorizonParams.LJIJI = c1025120cfr;
        commonHorizonParams.setLifecycleOwner(c1025120cfr);
        commonHorizonParams.LJJIIZ = getQContext();
        commonHorizonParams.setEventType(this.h);
        if (C218500m4.LIZ) {
            commonHorizonParams.LJJIIJZLJL = VideoViewHolder.LJJLIIIIJ(this.videoItemParams);
            commonHorizonParams.LJJIIJ = VideoViewHolder.LJJJZ(this.videoItemParams);
        }
        commonHorizonParams.setConfig(this.B);
        ViewGroup viewGroup3 = this.E;
        if (viewGroup3 != null) {
            viewGroup2 = viewGroup3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        }
        this.n = new CommonHorizonView(viewGroup2, commonHorizonParams);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSlidesPhotoSelectedEvent(C1656760t6d event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        Aweme aweme = this.j;
        CommonHorizonView commonHorizonView = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && TextUtils.equals(event.LIZ, this.h)) {
            C1664430tJ0 c1664430tJ0LIZ = C1657500t7p.LIZ(this, "onSlidesPhotoSelectedEvent");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.position", Integer.valueOf(event.LIZJ));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.aid", event.LIZIZ);
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "event.eventType", event.LIZ);
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "mEventType", this.h);
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "isSelectedByGallery", Boolean.valueOf(event.LIZLLL));
            c1664430tJ0LIZ.LIZLLL();
            boolean z = event.LIZLLL;
            this.p.LIZ = z;
            if ((z && !event.LJI) || event.LJ) {
                CommonHorizonView commonHorizonView2 = this.n;
                if (commonHorizonView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                    commonHorizonView2 = null;
                }
                commonHorizonView2.onDragByUser();
            }
            CommonHorizonView commonHorizonView3 = this.n;
            if (commonHorizonView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            } else {
                commonHorizonView = commonHorizonView3;
            }
            commonHorizonView.setCurrentPosition(event.LIZJ, false, 0L, event.LIZLLL, false);
        }
    }

    public CommonHorizonConfig V(VideoItemParams videoItemParams) {
        Boolean boolValueOf;
        boolean z;
        Boolean boolValueOf2;
        boolean zIsFeedMixAggregatedEnabled;
        int size;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        Aweme aweme;
        Aweme aweme2;
        boolean z5;
        List<ImageUrlStruct> list;
        StoryGroupStruct storyGroup;
        Aweme aweme3;
        Aweme aweme4 = null;
        if (videoItemParams != null) {
            boolValueOf = Boolean.valueOf(C1388050m7E.LIZ(videoItemParams));
        } else {
            boolValueOf = null;
        }
        boolean z6 = true;
        if (C0G0D.LIZLLL(boolValueOf) && !FamiliarFeedService.INSTANCE.isFromFeedShareEventType(this.h) && videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null && aweme3.getAwemeType() == 134) {
            z = true;
        } else {
            z = false;
        }
        if (videoItemParams != null) {
            Aweme awemeLJJJJI = videoItemParams.LJJJJI();
            if (awemeLJJJJI != null) {
                storyGroup = awemeLJJJJI.getStoryGroup();
            } else {
                storyGroup = null;
            }
            boolValueOf2 = Boolean.valueOf(storyGroup instanceof MixGroupStruct);
        } else {
            boolValueOf2 = null;
        }
        if (C0G0D.LIZLLL(boolValueOf2)) {
            zIsFeedMixAggregatedEnabled = FamiliarFeedService.INSTANCE.getFeedMixService().isFeedMixAggregatedEnabled(this.j, this.h);
        } else {
            Aweme aweme5 = this.j;
            if (!AwemeRawAdExtensions.LJIIJ(aweme5) && !MemoriesAweme.Companion.isSubStory(aweme5) && (C2319041FjH.LIZIZ.LJIILL(null, aweme5) || C21629519e6.LJJJIL(aweme5) || C21629519e6.LJJIFFI(aweme5))) {
                zIsFeedMixAggregatedEnabled = true;
            } else {
                zIsFeedMixAggregatedEnabled = false;
            }
        }
        Aweme aweme6 = this.j;
        if (aweme6 != null && (list = aweme6.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        builder.adapterBackGroundColorByBitmap(true);
        builder.scrollAnimationDuration(C1664950tJq.LJ(700L, this.j));
        builder.clipPlayDuration(C1664950tJq.LIZLLL(this.j));
        builder.progressInterval(500L);
        builder.showStickerTag(true);
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.getPageType());
        } else {
            numValueOf = null;
        }
        builder.pageType(numValueOf);
        if (size > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        builder.enableLoopPlay(z2);
        builder.useMusicBeatsDriver(true);
        builder.enableInnerPinch(z);
        builder.supportStableView(zIsFeedMixAggregatedEnabled);
        if (C1663390tHK.LIZIZ) {
            builder.backgroundTransformer(new C1659220tAb());
        }
        if (C1664950tJq.LJIIIIZZ(this.j, false)) {
            builder.dragEnabled(false);
            builder.pinchEnabled(FeedPinchService.INSTANCE.isVideoPinchExperimentOn());
            if (X() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            builder.autoPlay(z5);
        } else {
            builder.pinchEnabled(FeedPinchService.INSTANCE.isVideoPinchExperimentOn());
            if (X() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            builder.autoPlay(z3);
            builder.dragEnabled(true);
        }
        Aweme aweme7 = this.j;
        if (aweme7 != null && !aweme7.isAd() && size <= 1) {
            z4 = false;
        } else {
            z4 = true;
        }
        builder.useMusicBeatsDriver(z4);
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getDisableRevealButton(), Boolean.TRUE)) {
            builder.pinchEnabled(false);
        }
        if (videoItemParams != null) {
            aweme2 = videoItemParams.getAweme();
        } else {
            aweme2 = null;
        }
        if (AwemeRawAdExtensions.LJIIJ(aweme2)) {
            if (videoItemParams != null) {
                aweme4 = videoItemParams.getAweme();
            }
            if (AwemeRawAdExtensions.LJIJ(aweme4) || ((C962320b2Z) AdImageUnitySettings.LIZIZ.getValue()).LIZ()) {
                z6 = false;
            }
            builder.stopByDrag(z6);
        }
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.LJIIJJI = 500L;
        AFLambdaS410S0000000_50 config = AFLambdaS410S0000000_50.get$arr$(45);
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(commonHorizonConfigBuild.LJJIJLIJ);
        Y(commonHorizonConfigBuild);
        commonHorizonConfigBuild.configProvider(new ALambdaS917S0100000_33(this, 29));
        return commonHorizonConfigBuild;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        C1680020ti9 c1680020ti9;
        FragmentActivity fragmentActivityTryAsFragmentActivity2;
        FragmentActivity fragmentActivityTryAsFragmentActivity3;
        QLiveData<Integer> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        QLiveData<Aweme> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<C1690660tzJ> qLiveData7;
        QLiveData<C1690660tzJ> qLiveData8;
        QLiveData<Integer> qLiveData9;
        QLiveData<String> qLiveData10;
        QLiveData<String> qLiveData11;
        QLiveData<Integer> qLiveData12;
        QLiveData<Integer> qLiveData13;
        QLiveData<String> qLiveData14;
        QLiveData<Boolean> qLiveData15;
        C1657080t79 c1657080t79;
        C1657820t8L<Boolean> c1657820t8L;
        C1657820t8L<Pair<Integer, Boolean>> c1657820t8L2;
        C1657820t8L<Boolean> c1657820t8L3;
        C1657820t8L<Set<Integer>> c1657820t8L4;
        C1657820t8L<Boolean> c1657820t8L5;
        C1657820t8L<String> c1657820t8L6;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1657080t79 c1657080t79LIZ = C1303190juM.LIZ(fragment);
        this.x = c1657080t79LIZ;
        if (c1657080t79LIZ != null && (c1657820t8L6 = c1657080t79LIZ.f3566m) != null) {
            c1657820t8L6.LIZJ(fragment, new C2277008pJ(new ALambdaS888S0100000_4(this, 95)));
        }
        C1657080t79 c1657080t792 = this.x;
        if (c1657080t792 != null) {
            c1657080t792.z = new InterfaceC1657260t7R() { // from class: X.0t6h
                @Override // X.InterfaceC1657260t7R
                public final void LIZ() {
                    String aid;
                    CommonPhotosInitPresenter commonPhotosInitPresenter = this.LIZ;
                    C1657080t79 c1657080t793 = commonPhotosInitPresenter.x;
                    if (c1657080t793 != null) {
                        Aweme aweme = commonPhotosInitPresenter.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        c1657080t793.xz0(aid, false);
                    }
                }
            };
        }
        C1657080t79 c1657080t793 = this.x;
        if (c1657080t793 != null) {
            c1657080t793.setHolderRootView(this.f7694m);
        }
        C1657080t79 c1657080t794 = this.x;
        if (c1657080t794 != null) {
            c1657080t794.GC0(this.B.LJIIIIZZ, false);
        }
        C1657080t79 c1657080t795 = this.x;
        if (c1657080t795 != null && (c1657820t8L5 = c1657080t795.k) != null) {
            c1657820t8L5.LIZJ(fragment, new AObserverS263S0100000_33(this, 54));
        }
        C1657080t79 c1657080t796 = this.x;
        if (c1657080t796 != null) {
            c1657080t796.h = new ALambdaS864S0100000_33(this, 60);
        }
        C1657080t79 c1657080t797 = this.x;
        if (c1657080t797 != null && (c1657820t8L4 = c1657080t797.i) != null) {
            c1657820t8L4.LIZ(fragment, new C2277008pJ(new ALambdaS917S0100000_33(this, 31)), false, AFLambdaS377S0000000_19.get$arr$(33));
        }
        C1657080t79 c1657080t798 = this.x;
        if (c1657080t798 != null) {
            c1657080t798.o = new ALambdaS864S0100000_33(this, 61);
        }
        C1657080t79 c1657080t799 = this.x;
        if (c1657080t799 != null && (c1657820t8L3 = c1657080t799.q) != null) {
            c1657820t8L3.LIZJ(fragment, new AObserverS263S0100000_33(this, 55));
        }
        C1657080t79 c1657080t7910 = this.x;
        if (c1657080t7910 != null) {
            CommonHorizonView commonHorizonView = this.n;
            if (commonHorizonView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
                commonHorizonView = null;
            }
            c1657080t7910.k21(commonHorizonView, false);
        }
        C1657080t79 c1657080t7911 = this.x;
        if (c1657080t7911 != null) {
            c1657080t7911.Yk1(this.o);
        }
        C1657080t79 c1657080t7912 = this.x;
        if (c1657080t7912 != null && (c1657820t8L2 = c1657080t7912.A) != null) {
            c1657820t8L2.LIZJ(fragment, new C2277008pJ(new ALambdaS917S0100000_33(this, 32)));
        }
        C1657080t79 c1657080t7913 = this.x;
        if (c1657080t7913 != null && (c1657820t8L = c1657080t7913.f) != null) {
            c1657820t8L.LIZJ(fragment, new C2277008pJ(new ALambdaS917S0100000_33(this, 33)));
        }
        if (((Boolean) FixPhotosFeedPinchPivotAB.LIZ.getValue()).booleanValue() && (c1657080t79 = this.x) != null) {
            c1657080t79.E = new ALambdaS864S0100000_33(this, 59);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData15 = feedItemFragmentVM.b) != null) {
            qLiveData15.observe(fragment, new AObserverS263S0100000_33(this, 45));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData14 = feedItemFragmentVM2.k) != null) {
            qLiveData14.observe(fragment, new AObserverS263S0100000_33(this, 46));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData13 = feedItemFragmentVM3.f) != null) {
            qLiveData13.observe(fragment, new AObserverS263S0100000_33(this, 47));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData12 = feedItemFragmentVM4.e) != null) {
            qLiveData12.observe(fragment, new AObserverS263S0100000_33(this, 49));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData11 = feedItemFragmentVM5.i) != null) {
            qLiveData11.observe(fragment, new AObserverS263S0100000_33(this, 50));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.e;
        if (feedItemFragmentVM6 != null && (qLiveData10 = feedItemFragmentVM6.h) != null) {
            qLiveData10.observe(fragment, new AObserverS263S0100000_33(this, 51));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.e;
        if (feedItemFragmentVM7 != null && (qLiveData9 = feedItemFragmentVM7.A) != null) {
            qLiveData9.observe(fragment, new AObserverS249S0100000_19(this, 1));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.e;
        if (feedItemFragmentVM8 != null && (qLiveData8 = feedItemFragmentVM8.K4) != null) {
            qLiveData8.observe(fragment, new AObserverS263S0100000_33(this, 52));
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.e;
        if (feedItemFragmentVM9 != null && (qLiveData7 = feedItemFragmentVM9.L4) != null) {
            qLiveData7.observe(fragment, new AObserverS263S0100000_33(this, 53));
        }
        FeedItemFragmentVM feedItemFragmentVM10 = this.e;
        if (feedItemFragmentVM10 != null && (qLiveData6 = feedItemFragmentVM10.B5) != null) {
            qLiveData6.observe(fragment, new AObserverS263S0100000_33(this, 42));
        }
        FeedItemFragmentVM feedItemFragmentVM11 = this.e;
        if (feedItemFragmentVM11 != null && (qLiveData5 = feedItemFragmentVM11.Y5) != null) {
            qLiveData5.observe(fragment, new AObserverS263S0100000_33(this, 43));
        }
        FeedItemFragmentVM feedItemFragmentVM12 = this.e;
        if (feedItemFragmentVM12 != null && (qLiveData4 = feedItemFragmentVM12.k6) != null) {
            qLiveData4.observe(fragment, new AObserverS393S0200000_24(this, fragment, 0));
        }
        FeedItemFragmentVM feedItemFragmentVM13 = this.e;
        if (feedItemFragmentVM13 != null && (mutableLiveDataYk1 = feedItemFragmentVM13.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C2277008pJ(new ALambdaS917S0100000_33(this, 30)));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData3 = c1655810t56.f3556m) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 41));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null) {
            c1655810t562.D = new ALambdaS864S0100000_33(this, 56);
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null) {
            c1655810t563.H = new ALambdaS864S0100000_33(this, 57);
        }
        C1655810t56 c1655810t564 = this.f;
        if (c1655810t564 != null) {
            c1655810t564.f3555O = new ALambdaS864S0100000_33(this, 58);
        }
        C1655810t56 c1655810t565 = this.f;
        if (c1655810t565 != null && (qLiveData2 = c1655810t565.z) != null) {
            qLiveData2.setValue(Integer.valueOf(this.C));
        }
        InterfaceC1657860t8P interfaceC1657860t8P = this.w;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.Er0(fragment, new AObjectS170S0100000_33(this, 18));
        }
        InterfaceC1657860t8P interfaceC1657860t8P2 = this.w;
        if (interfaceC1657860t8P2 != null) {
            interfaceC1657860t8P2.Pt(fragment, new AObjectS157S0100000_19(this, 4));
        }
        InterfaceC1657860t8P interfaceC1657860t8P3 = this.w;
        if (interfaceC1657860t8P3 != null) {
            interfaceC1657860t8P3.l81(fragment, new AObjectS144S0100000_4(this, 20));
        }
        Context context = this.a;
        if (context != null && (fragmentActivityTryAsFragmentActivity3 = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            FeedPinchService.INSTANCE.getSpeedService().LIZIZ(fragmentActivityTryAsFragmentActivity3, this.h, fragment, new AObjectS157S0100000_19(this, 3));
        }
        this.videoItemParams.mFeedContext.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mNV
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.I0 | FeedPlayContextObserver.FLAG_Playing;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                CommonPhotosInitPresenter commonPhotosInitPresenter;
                C1657080t79 c1657080t7914;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                if (this.a.W(param.getId()) && (c1657080t7914 = (commonPhotosInitPresenter = this.a).x) != null) {
                    Aweme aweme = commonPhotosInitPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c1657080t7914.l = new Pair<>(aid, Boolean.FALSE);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam param) {
                CommonPhotosInitPresenter commonPhotosInitPresenter;
                C1657080t79 c1657080t7914;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                if (this.a.W(param.getId()) && (c1657080t7914 = (commonPhotosInitPresenter = this.a).x) != null) {
                    Aweme aweme = commonPhotosInitPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c1657080t7914.l = new Pair<>(aid, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        Aweme aweme = this.j;
        if (aweme != null) {
            aweme.photosCurPos = this.C;
        }
        Context context2 = this.a;
        if (context2 != null && (fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context2)) != null) {
            this.y = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity2, this.h);
        }
        IPinchViewModel iPinchViewModel = this.y;
        if (iPinchViewModel != null) {
            iPinchViewModel.ta0(fragment, new AObjectS170S0100000_33(this, 17));
        }
        AObserverS263S0100000_33 aObserverS263S0100000_33 = new AObserverS263S0100000_33(this, 56);
        QPlayVM qPlayVM = this.z;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.h) != null) {
            c1680020ti9.observe(fragment, aObserverS263S0100000_33);
        }
        Context context3 = this.a;
        if (context3 != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context3)) != null) {
            this.G = C931350aEc.LIZ(fragmentActivityTryAsFragmentActivity);
        }
        FeedItemFragmentVM feedItemFragmentVM14 = this.e;
        if (feedItemFragmentVM14 != null && (qLiveData = feedItemFragmentVM14.p) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 32));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x032d  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0t7m] */
    @Override // X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r15) {
        /*
            Method dump skipped, instructions count: 1611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
