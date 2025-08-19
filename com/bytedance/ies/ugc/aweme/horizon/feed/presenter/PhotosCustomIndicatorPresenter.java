package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import X.C018E;
import X.C1657820t8L;
import X.C1657890t8S;
import X.C1658090t8m;
import X.C1659340tAn;
import X.C1660490tCe;
import X.C1690660tzJ;
import X.C21629519e6;
import X.C818380Vwn;
import X.InterfaceC1076330e0S;
import X.InterfaceC1658140t8r;
import X.InterfaceC1658150t8s;
import X.InterfaceC1658160t8t;
import X.InterfaceC1659530tB6;
import X.InterfaceC1681720tkt;
import X.InterfaceC285530B0y;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class PhotosCustomIndicatorPresenter extends C818380Vwn implements WeakHandler.IHandler, InterfaceC1076330e0S, InterfaceC1658160t8t, InterfaceC1658150t8s {

    /* renamed from: m, reason: collision with root package name */
    public final Function2<ViewGroup, String, ICustomProgressBar> f7697m;
    public ICustomProgressBar n;
    public View o;
    public C1659340tAn p;
    public InterfaceC1658140t8r q;
    public int r;
    public IPinchViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7698t;
    public float u;
    public float v;
    public C1657890t8S w;
    public final C1658090t8m x;
    public final AObjectS170S0100000_33 y;

    @Override // X.InterfaceC1658160t8t
    public final void LJI() {
    }

    @Override // X.InterfaceC1076310e0Q
    public final boolean LJLI() {
        return true;
    }

    public int W() {
        return 0;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onLongPress() {
    }

    @Override // X.C818380Vwn
    public void unBind() {
    }

    public final void X() {
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Set<Integer> exposureItemSet;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        String aid = null;
        if (iFeedSlidesPhotosVM != null) {
            C1659340tAn c1659340tAn = this.p;
            if (c1659340tAn != null) {
                exposureItemSet = c1659340tAn.getExposureItemSet();
            } else {
                exposureItemSet = null;
            }
            iFeedSlidesPhotosVM.EW0(exposureItemSet, false);
        }
        C1659340tAn c1659340tAn2 = this.p;
        if (c1659340tAn2 != null) {
            c1659340tAn2.LJ();
        }
        C1659340tAn c1659340tAn3 = this.p;
        if (c1659340tAn3 != null) {
            c1659340tAn3.setVisibility(8);
        }
        C1659340tAn c1659340tAn4 = this.p;
        if (c1659340tAn4 != null) {
            ViewParent parent = c1659340tAn4.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.p);
            }
        }
        V(false);
        ICustomProgressBar iCustomProgressBar = this.n;
        if (iCustomProgressBar != null) {
            view = iCustomProgressBar.getView();
        } else {
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(true);
        }
        ICustomProgressBar iCustomProgressBar2 = this.n;
        if (iCustomProgressBar2 != null) {
            iCustomProgressBar2.LIZJ(true);
        }
        IPinchViewModel iPinchViewModel = this.s;
        if (iPinchViewModel != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            iPinchViewModel.NR(aid, false);
        }
    }

    @Override // X.InterfaceC1658150t8s
    public final int LJJIII(int i) {
        if (C21629519e6.LJJJLL(this.j) && C1660490tCe.LJIIL(this.j, i)) {
            return 0;
        }
        return 1;
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onDown(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.u = ev.getRawX();
        this.v = ev.getRawY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0t8m] */
    public PhotosCustomIndicatorPresenter(Function2<? super ViewGroup, ? super String, ? extends ICustomProgressBar> customIndicatorSupplier) {
        Intrinsics.checkNotNullParameter(customIndicatorSupplier, "customIndicatorSupplier");
        this.f7697m = customIndicatorSupplier;
        this.r = -1;
        this.f7698t = true;
        this.x = new InterfaceC1681720tkt() { // from class: X.0t8m
            @Override // X.InterfaceC1681720tkt
            public final void LJ() {
            }

            @Override // X.InterfaceC1681720tkt
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1681720tkt
            public final Rect getDelegateBound() {
                ViewGroup viewGroup;
                ICustomProgressBar iCustomProgressBar;
                Rect rect = new Rect();
                PhotosCustomIndicatorPresenter photosCustomIndicatorPresenter = this.a;
                if (!photosCustomIndicatorPresenter.f7698t) {
                    return rect;
                }
                boolean z = C018E.LIZ;
                Object obj = null;
                if (C018E.LIZ && (iCustomProgressBar = photosCustomIndicatorPresenter.n) != null && !iCustomProgressBar.canShow()) {
                    return null;
                }
                View view = this.a.b;
                if (view != null) {
                    View rootView = view.getRootView();
                    Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
                    for (ViewParent parent = view.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
                        if (parent instanceof InterfaceC285530B0y) {
                            obj = parent;
                        }
                    }
                    obj = (InterfaceC285530B0y) obj;
                }
                if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
                    View view2 = this.a.o;
                    if (view2 == null) {
                        return new Rect();
                    }
                    C847350X5u.LIZIZ(viewGroup, view2, rect);
                    rect.set(rect.left, rect.top - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rect.right, rect.bottom + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return rect;
                }
                return new Rect();
            }

            @Override // X.InterfaceC1681720tkt
            public final boolean LIZ(String enterMethod, MotionEvent motionEvent) {
                IPinchViewModel iPinchViewModel;
                View view;
                ICustomProgressBar iCustomProgressBar;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                IPinchViewModel iPinchViewModel2 = this.a.s;
                if ((iPinchViewModel2 != null && iPinchViewModel2.Eg1()) || ((iPinchViewModel = this.a.s) != null && iPinchViewModel.YM0())) {
                    boolean z = C018E.LIZ;
                    if (C018E.LIZ && (iCustomProgressBar = this.a.n) != null && !iCustomProgressBar.canShow()) {
                        return false;
                    }
                }
                if (motionEvent != null && (view = this.a.o) != null && view.dispatchTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            }
        };
        this.y = new AObjectS170S0100000_33(this, 10);
    }

    @Override // X.InterfaceC1076310e0Q
    public final void LJIILIIL(MotionEvent motionEvent) {
        boolean zLJJJJI;
        QLiveData<Boolean> qLiveData;
        ICustomProgressBar iCustomProgressBar;
        View view;
        Aweme aweme = this.j;
        if (aweme != null) {
            if (C018E.LIZ) {
                zLJJJJI = C21629519e6.LJJJIL(aweme);
            } else {
                zLJJJJI = C21629519e6.LJJJJI(aweme);
            }
            if (!(true ^ zLJJJJI)) {
                X();
                if (C21629519e6.LJJJJI(this.j) && (iCustomProgressBar = this.n) != null && (view = iCustomProgressBar.getView()) != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                FeedItemFragmentVM feedItemFragmentVM = this.e;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.Y5) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
                this.r = -1;
            }
        }
    }

    @Override // X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) {
        C1657820t8L c1657820t8LBh0;
        IPhotosViewPager iPhotosViewPager;
        ICustomProgressBar iCustomProgressBar;
        ICustomProgressBar iCustomProgressBar2 = this.n;
        if (iCustomProgressBar2 != null) {
            iCustomProgressBar2.showProgressBar(this.j);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iPhotosViewPager = (IPhotosViewPager) c1657820t8LBh0.getValue()) != null && (iCustomProgressBar = this.n) != null) {
            iCustomProgressBar.LIZ(iPhotosViewPager);
        }
    }

    @Override // X.C818380Vwn
    public void initView(View rootView) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (W() > 0) {
            rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, W());
            Intrinsics.checkNotNull(rootView);
        }
        View view = null;
        if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
            ICustomProgressBar iCustomProgressBarInvoke = this.f7697m.invoke(viewGroup, this.h);
            this.n = iCustomProgressBarInvoke;
            if (iCustomProgressBarInvoke != null) {
                iCustomProgressBarInvoke.LIZIZ(this);
            }
            ICustomProgressBar iCustomProgressBar = this.n;
            if (iCustomProgressBar != null) {
                view = iCustomProgressBar.getView();
            }
            this.o = view;
            viewGroup.addView(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(boolean r7) {
        /*
            r6 = this;
            androidx.fragment.app.Fragment r1 = r6.c
            boolean r0 = r1 instanceof X.C148R
            r4 = 0
            if (r0 == 0) goto L57
            if (r1 == 0) goto La
            goto Lc
        La:
            r2 = r4
            goto L26
        Lc:
            androidx.fragment.app.FragmentActivity r0 = r1.getActivity()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La
            android.view.WindowManager r0 = r0.getWindowManager()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto La
            int r0 = r0.getRotation()     // Catch: java.lang.Throwable -> L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2a
        L26:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L2a
            goto L3d
        L2a:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.hor.f.pre.pho41"
            java.lang.String r0 = "encle1mod1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        L3d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L44
            r2 = r4
        L44:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L57
            int r1 = r2.intValue()
            r0 = 3
            if (r0 == r1) goto L56
            int r1 = r2.intValue()
            r0 = 1
            if (r0 != r1) goto L57
        L56:
            return
        L57:
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService r3 = com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService.INSTANCE
            androidx.fragment.app.Fragment r0 = r6.c
            if (r0 == 0) goto L61
            androidx.fragment.app.FragmentActivity r4 = r0.getActivity()
        L61:
            java.lang.String r2 = r6.h
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand r1 = new com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand
            java.lang.String r0 = "slides_gallery"
            r1.<init>(r7, r0)
            r3.toggleCleanMode(r4, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter.V(boolean):void");
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        C1657890t8S c1657890t8S;
        QLiveData<Boolean> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        C1657820t8L c1657820t8LBh0;
        IPhotosViewPager iPhotosViewPager;
        ICustomProgressBar iCustomProgressBar;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Fragment fragmentP;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && fragmentP.isAdded() && fragmentP.getActivity() != null) {
            c1657890t8S = (C1657890t8S) ViewModelProviders.of(fragmentP).get(C1657890t8S.class);
        } else {
            c1657890t8S = null;
        }
        this.w = c1657890t8S;
        this.s = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), this.h);
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iPhotosViewPager = (IPhotosViewPager) c1657820t8LBh0.getValue()) != null && (iCustomProgressBar = this.n) != null) {
            iCustomProgressBar.LIZ(iPhotosViewPager);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.L4) != null) {
            qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 34));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.K4) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 35));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.b) != null) {
            qLiveData.observe(fragment, this.y);
        }
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onMove(MotionEvent motionEvent) {
        boolean zLJJJJI;
        float rawX;
        C1659340tAn c1659340tAn;
        QLiveData<Boolean> qLiveData;
        ViewGroup viewGroup;
        C1659340tAn c1659340tAn2;
        C1659340tAn c1659340tAn3;
        View view;
        C1659340tAn c1659340tAn4;
        ViewGroup viewGroup2;
        Aweme aweme = this.j;
        if (aweme != null) {
            if (C018E.LIZ) {
                zLJJJJI = C21629519e6.LJJJIL(aweme);
            } else {
                zLJJJJI = C21629519e6.LJJJJI(aweme);
            }
            if (!(!zLJJJJI)) {
                float rawY = 0.0f;
                if (motionEvent != null) {
                    rawX = motionEvent.getRawX();
                } else {
                    rawX = 0.0f;
                }
                float f = rawX - this.u;
                if (motionEvent != null) {
                    rawY = motionEvent.getRawY();
                }
                if (Math.abs(rawY - this.v) > Math.abs(f)) {
                    return;
                }
                View view2 = this.b;
                if (view2 != null && this.p == null) {
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1659340tAn c1659340tAn5 = new C1659340tAn(context);
                    this.p = c1659340tAn5;
                    c1659340tAn5.setVisibility(8);
                    c1659340tAn5.d.setVisibility(8);
                    c1659340tAn5.g.setVisibility(8);
                    c1659340tAn5.setGalleryLayoutListener(this);
                    c1659340tAn5.setPreviewDataCallback(this);
                }
                ICustomProgressBar iCustomProgressBar = this.n;
                View view3 = null;
                if (iCustomProgressBar != null && (view = iCustomProgressBar.getView()) != null && (c1659340tAn4 = this.p) != null && c1659340tAn4.getParent() == null) {
                    View rootView = view.getRootView();
                    Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
                    Object obj = null;
                    for (ViewParent parent = view.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
                        if (parent instanceof InterfaceC285530B0y) {
                            obj = parent;
                        }
                    }
                    Object obj2 = (InterfaceC285530B0y) obj;
                    if (obj2 != null && (obj2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) obj2) != null) {
                        viewGroup2.addView(this.p);
                    }
                }
                C1659340tAn c1659340tAn6 = this.p;
                int currentPosition = 0;
                if (c1659340tAn6 != null && c1659340tAn6.getVisibility() == 8) {
                    if ((IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && this.p != null) {
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0t8x
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1659340tAn c1659340tAn7;
                                ViewGroup.LayoutParams layoutParams;
                                ViewGroup.LayoutParams layoutParams2;
                                FragmentActivity activity;
                                MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
                                C1681970tlI value;
                                Fragment fragment = this.a.c;
                                int i = -1;
                                if (fragment != null && (activity = fragment.getActivity()) != null) {
                                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                                    if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(activity) && (mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(activity)) != null && (value = mutableLiveDataLJJIII.getValue()) != null) {
                                        i = value.LIZIZ;
                                    }
                                }
                                C1659340tAn c1659340tAn8 = this.a.p;
                                if (c1659340tAn8 != null && c1659340tAn8.getLayoutParams() != null) {
                                    C1659340tAn c1659340tAn9 = this.a.p;
                                    if ((c1659340tAn9 != null && (layoutParams2 = c1659340tAn9.getLayoutParams()) != null && layoutParams2.width == i) || (c1659340tAn7 = this.a.p) == null || (layoutParams = c1659340tAn7.getLayoutParams()) == null) {
                                        return;
                                    }
                                    layoutParams.width = i;
                                }
                            }
                        });
                    }
                    C1659340tAn c1659340tAn7 = this.p;
                    if (c1659340tAn7 != null) {
                        c1659340tAn7.setVisibility(0);
                    }
                    LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
                    List<ImageUrlStruct> listLJFF = HorizonPhotoUrlSelector.LJFF(this.j);
                    if (listLJFF != null && (c1659340tAn3 = this.p) != null) {
                        c1659340tAn3.setData(listLJFF);
                    }
                    if (motionEvent != null && (c1659340tAn2 = this.p) != null) {
                        ICustomProgressBar iCustomProgressBar2 = this.n;
                        if (iCustomProgressBar2 != null) {
                            currentPosition = iCustomProgressBar2.getCurrentPosition();
                        }
                        c1659340tAn2.LIZJ(currentPosition, motionEvent);
                    }
                    ICustomProgressBar iCustomProgressBar3 = this.n;
                    if (iCustomProgressBar3 != null) {
                        view3 = iCustomProgressBar3.getView();
                    }
                    if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                        viewGroup.requestDisallowInterceptTouchEvent(true);
                    }
                    FeedItemFragmentVM feedItemFragmentVM = this.e;
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.Y5) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (motionEvent == null || (c1659340tAn = this.p) == null) {
                    return;
                }
                c1659340tAn.LJIIIZ(new ALambdaS917S0100000_33(this, 38), motionEvent.getRawX(), motionEvent.getRawY());
            }
        }
    }
}
