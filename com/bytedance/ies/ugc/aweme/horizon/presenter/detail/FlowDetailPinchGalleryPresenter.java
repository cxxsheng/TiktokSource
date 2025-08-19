package com.bytedance.ies.ugc.aweme.horizon.presenter.detail;

import X.C0G0D;
import X.C1072130dtg;
import X.C1072310dty;
import X.C1659340tAn;
import X.C1663080tGp;
import X.C506530Jmy;
import X.InterfaceC1076330e0S;
import X.InterfaceC1658140t8r;
import X.InterfaceC1658150t8s;
import X.InterfaceC1658160t8t;
import X.RunnableC1659150tAU;
import android.content.Context;
import android.os.Message;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.IGalleryLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PinchStableViewEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchStableView;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class FlowDetailPinchGalleryPresenter extends BaseCommonHorizonPresenter implements WeakHandler.IHandler, InterfaceC1076330e0S, InterfaceC1658160t8t, InterfaceC1658150t8s {
    public RectListProgressBar l;

    /* renamed from: m, reason: collision with root package name */
    public View f7708m;
    public ViewGroup n;
    public IPinchViewModel o;
    public C1663080tGp p;
    public C1659340tAn q;
    public InterfaceC1658140t8r r;
    public final WeakHandler s;

    /* renamed from: t, reason: collision with root package name */
    public float f7709t;
    public float u;
    public final RunnableC1659150tAU v;

    @Override // X.InterfaceC1658160t8t
    public final void LJI() {
    }

    @Override // X.InterfaceC1658150t8s
    public final int LJJIII(int i) {
        return 1;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onLongPress() {
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    @Override // X.InterfaceC1076310e0Q
    public final boolean LJLI() {
        C1072130dtg<Boolean> c1072130dtg;
        C1663080tGp c1663080tGp = this.p;
        if (c1663080tGp != null && (c1072130dtg = c1663080tGp.e) != null) {
            return Intrinsics.areEqual(c1072130dtg.getValue(), Boolean.TRUE);
        }
        return false;
    }

    public final void LJJIJIIJI() {
        String aid;
        ViewGroup viewGroup;
        C1659340tAn c1659340tAn = this.q;
        if (c1659340tAn != null) {
            c1659340tAn.LJ();
        }
        C1659340tAn c1659340tAn2 = this.q;
        if (c1659340tAn2 != null) {
            IGalleryLayout.LLLLJI.getClass();
            c1659340tAn2.setVisibility(8);
        }
        C1659340tAn c1659340tAn3 = this.q;
        if (c1659340tAn3 != null) {
            ViewParent parentView = c1659340tAn3.getParentView();
            if ((parentView instanceof ViewGroup) && (viewGroup = (ViewGroup) parentView) != null) {
                C1659340tAn c1659340tAn4 = this.q;
                if (c1659340tAn4 != null) {
                    c1659340tAn4.getRealView();
                } else {
                    c1659340tAn4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1659340tAn4);
            }
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null) {
            viewGroup2.requestDisallowInterceptTouchEvent(false);
        }
        RectListProgressBar rectListProgressBar = this.l;
        if (rectListProgressBar != null) {
            rectListProgressBar.requestDisallowInterceptTouchEvent(false);
        }
        LJJIJIL(true);
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            iPinchViewModel.NR(aid, false);
        }
        this.r = null;
        QmiHandler.removeCallbacks2(this.s, this.v);
    }

    public void LJJIJIL(boolean z) {
        RectListProgressBar rectListProgressBar = this.l;
        if (rectListProgressBar != null) {
            ViewExtentionKt.LIZIZ(rectListProgressBar, z);
        }
    }

    @Override // X.InterfaceC1076310e0Q
    public final void LJIILIIL(MotionEvent motionEvent) {
        C1663080tGp c1663080tGp = this.p;
        if (c1663080tGp != null) {
            c1663080tGp.k.setValue(Boolean.FALSE);
        }
        LJJIJIIJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tAU] */
    public FlowDetailPinchGalleryPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "FlowDetailPinchGalleryPresenter_<init>_mHandler");
        this.s = weakHandler;
        this.v = new Runnable() { // from class: X.0tAU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.a.getClass();
                long j = jCurrentTimeMillis - 0;
                if (j > 1500) {
                    this.a.LJJIJIIJI();
                } else {
                    this.a.s.postDelayed(this, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL - j);
                }
            }
        };
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onDown(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.f7709t = ev.getRawX();
        this.u = ev.getRawY();
    }

    public final void onPinchEvent(PinchStableViewEvent pinchStableViewEvent) {
        if (Intrinsics.areEqual(pinchStableViewEvent.LIZIZ, "exit_start") && SlidesUtils.LIZ(getAweme())) {
            LJJIJIL(false);
        }
    }

    public void LJJIJIIJIL(boolean z) {
        Integer numValueOf;
        IHorizonView iHorizonView = getParams().LJIIIZ;
        Boolean boolValueOf = null;
        if (iHorizonView != null) {
            numValueOf = Integer.valueOf(iHorizonView.getClipCount());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        if (iLJI >= 2 && z) {
            RectListProgressBar rectListProgressBar = this.l;
            if (rectListProgressBar != null) {
                boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(rectListProgressBar));
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                RectListProgressBar rectListProgressBar2 = this.l;
                if (rectListProgressBar2 != null) {
                    rectListProgressBar2.show(iLJI);
                }
                RectListProgressBar rectListProgressBar3 = this.l;
                if (rectListProgressBar3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(rectListProgressBar3);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View rootView = getParams().getRootView();
        if (rootView != null) {
            this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fin);
            this.l = (RectListProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kqc);
            this.f7708m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2n);
            LJJIJL(rootView);
        }
    }

    public void LJJIJL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        RectListProgressBar rectListProgressBar = this.l;
        if (rectListProgressBar != null) {
            rectListProgressBar.setMaskView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        RectListProgressBar rectListProgressBar2 = this.l;
        if (rectListProgressBar2 != null) {
            rectListProgressBar2.setClickEnabled(true);
        }
        RectListProgressBar rectListProgressBar3 = this.l;
        if (rectListProgressBar3 != null) {
            rectListProgressBar3.setProgressBarGestureListener(this);
        }
        View view = this.f7708m;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        if (AlbumDetailFontSizeChangeAB.LIZ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, -1, -1, 0);
            }
            RectListProgressBar rectListProgressBar4 = this.l;
            if (rectListProgressBar4 != null) {
                ViewUtilsKt.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectListProgressBar4);
            }
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void observeVM(Fragment fragment) {
        Object objCreateFailure;
        C1072130dtg<PinchStableViewEvent> c1072130dtg;
        C1072130dtg<Boolean> c1072130dtg2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        try {
            objCreateFailure = (C1663080tGp) ViewModelProviders.of(fragment).get(C1663080tGp.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.de.FlowDetailPinchGalleryPresenter", "obsvm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.p = (C1663080tGp) objCreateFailure;
        this.o = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), getParams().getEventType());
        C1663080tGp c1663080tGp = this.p;
        if (c1663080tGp != null && (c1072130dtg2 = c1663080tGp.e) != null) {
            c1072130dtg2.LIZLLL(fragment, new C506530Jmy(new ALambdaS917S0100000_33(this, 49)));
        }
        C1663080tGp c1663080tGp2 = this.p;
        if (c1663080tGp2 != null && (c1072130dtg = c1663080tGp2.f) != null) {
            c1072130dtg.LJFF(fragment, new C506530Jmy(new ALambdaS917S0100000_33(this, 50)));
        }
    }

    @Override // X.InterfaceC1076310e0Q
    public final void onMove(MotionEvent motionEvent) {
        float rawX;
        C1659340tAn c1659340tAn;
        C1659340tAn c1659340tAn2;
        C1072310dty c1072310dty;
        C1659340tAn c1659340tAn3;
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        float f = rawX - this.f7709t;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        if (Math.abs(rawY - this.u) > Math.abs(f)) {
            return;
        }
        QmiHandler.removeCallbacks2(this.s, this.v);
        if (motionEvent == null) {
            this.s.postDelayed(this.v, 2000L);
        }
        ViewGroup viewGroup = this.n;
        Integer numValueOf = null;
        if (viewGroup != null) {
            View rootView = getParams().getRootView();
            if (rootView != null && this.q == null) {
                Context context = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1659340tAn c1659340tAn4 = new C1659340tAn(context);
                this.q = c1659340tAn4;
                IGalleryLayout.LLLLJI.getClass();
                c1659340tAn4.setVisibility(8);
                c1659340tAn4.d.setVisibility(8);
                c1659340tAn4.g.setVisibility(8);
                c1659340tAn4.setGalleryLayoutListener(this);
                c1659340tAn4.setPreviewDataCallback(this);
            }
            C1659340tAn c1659340tAn5 = this.q;
            if (c1659340tAn5 != null && c1659340tAn5.getParentView() == null) {
                View rootView2 = viewGroup.getRootView();
                Intrinsics.checkNotNullExpressionValue(rootView2, "getRootView(...)");
                ViewParent viewParent = null;
                for (ViewParent parent = viewGroup.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView2); parent = parent.getParent()) {
                    if (parent instanceof PinchStableView) {
                        viewParent = parent;
                    }
                }
                ViewGroup viewGroup2 = (ViewGroup) viewParent;
                if (viewGroup2 != null) {
                    C1659340tAn c1659340tAn6 = this.q;
                    if (c1659340tAn6 != null) {
                        c1659340tAn6.getRealView();
                    } else {
                        c1659340tAn6 = null;
                    }
                    viewGroup2.addView(c1659340tAn6);
                }
            }
        }
        C1659340tAn c1659340tAn7 = this.q;
        if (c1659340tAn7 != null) {
            IGalleryLayout.LLLLJI.getClass();
            if (c1659340tAn7.getVisibility() == 8) {
                C1659340tAn c1659340tAn8 = this.q;
                if (c1659340tAn8 != null) {
                    IGalleryLayout.LLLLJI.getClass();
                    c1659340tAn8.setVisibility(0);
                }
                LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
                List<ImageUrlStruct> listLJFF = HorizonPhotoUrlSelector.LJFF(getAweme());
                if (listLJFF != null && (c1659340tAn3 = this.q) != null) {
                    c1659340tAn3.setData(listLJFF);
                }
                if (motionEvent != null && (c1659340tAn2 = this.q) != null) {
                    C1663080tGp c1663080tGp = this.p;
                    if (c1663080tGp != null && (c1072310dty = c1663080tGp.c) != null) {
                        numValueOf = Integer.valueOf(c1072310dty.LIZLLL);
                    }
                    c1659340tAn2.LIZJ(C0G0D.LJI(numValueOf), motionEvent);
                }
                ViewGroup viewGroup3 = this.n;
                if (viewGroup3 != null) {
                    viewGroup3.requestDisallowInterceptTouchEvent(true);
                }
                RectListProgressBar rectListProgressBar = this.l;
                if (rectListProgressBar != null) {
                    rectListProgressBar.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
        }
        if (motionEvent == null || (c1659340tAn = this.q) == null) {
            return;
        }
        c1659340tAn.LJIIIZ(new ALambdaS917S0100000_33(this, 51), motionEvent.getRawX(), motionEvent.getRawY());
    }
}
