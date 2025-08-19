package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim;

import X.C1071620dsr;
import X.C1071660dsv;
import X.C1669800tRf;
import X.C21629419e5;
import X.C841830WtW;
import X.C871120Xzf;
import X.InterfaceC1665920tLP;
import X.RunnableC1668430tPS;
import X.RunnableC1668450tPU;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.ScaleSystemAnimPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.experiment.PhotoAndVideoDetailExitAnimWithMaskExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class ScaleSystemAnimPresenter extends BaseTransitionPresenter {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f7765m;
    public boolean n;
    public C1669800tRf o;
    public RunnableC1668430tPS p;
    public RunnableC1668450tPU q;
    public final Lazy r;

    @Override // X.AbstractC1077990e38
    public final boolean LJJIIJ() {
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final int LJJJ() {
        return 0;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final int LJJJI() {
        return 0;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final boolean LJJJIL() {
        return this.f7765m;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0tRf, com.bytedance.dux.window.interfaces.OnBreakPointChangeListener] */
    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJJL() {
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            ?? r1 = new OnBreakPointChangeListener() { // from class: X.0tRf
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    if (i == 0) {
                        intRef2.element = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                    } else {
                        if (i == breakPointUpdate.getHorizontalBreakPoint().LIZ) {
                            return;
                        }
                        this.n = true;
                    }
                }
            };
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LIZJ(r1);
            this.o = r1;
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        RunnableC1668430tPS runnableC1668430tPS = this.p;
        if (runnableC1668430tPS != null) {
            ThreadUtils.LIZ(runnableC1668430tPS);
            this.p = null;
        }
        RunnableC1668450tPU runnableC1668450tPU = this.q;
        if (runnableC1668450tPU != null) {
            ThreadUtils.LIZ(runnableC1668450tPU);
            this.q = null;
        }
        ((C841830WtW) this.r.getValue()).LJJL(LJJIJL().getAwemeId());
        C1669800tRf c1669800tRf = this.o;
        if (c1669800tRf != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJI(c1669800tRf);
            this.o = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tPS, java.lang.Runnable] */
    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJI() {
        C1071660dsv c1071660dsvLJJJJ = LJJJJ();
        c1071660dsvLJJJJ.f = false;
        c1071660dsvLJJJJ.g.LJIIIIZZ(Unit.INSTANCE);
        if (!PhotosFlowPageOpenOpt3AB.LIZ.getCardShootOpt()) {
            ?? r0 = new Runnable() { // from class: X.0tPS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                    SlidesStaggerScaleAnimStore.LJIIJ(this.a.LJJIJL().getAwemeId(), false);
                    ScaleSystemAnimPresenter scaleSystemAnimPresenter = this.a;
                    RunnableC1668430tPS runnableC1668430tPS = scaleSystemAnimPresenter.p;
                    if (runnableC1668430tPS != null) {
                        ThreadUtils.LIZ(runnableC1668430tPS);
                        scaleSystemAnimPresenter.p = null;
                    }
                }
            };
            this.p = r0;
            ThreadUtils.runOnUiThread(r0);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0tPU, java.lang.Runnable] */
    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BaseTransitionPresenter
    public final void LJJJJIZL() {
        Integer numValueOf;
        InterfaceC1665920tLP interfaceC1665920tLPLIZ;
        if (this.n) {
            LJJIZ(0);
            return;
        }
        if (Intrinsics.areEqual(LJJIJL().getEventType(), "general_search") && SearchAlbumStyleAB.LIZ()) {
            View viewYk1 = LJJJJ().Yk1();
            if (viewYk1 != null && (interfaceC1665920tLPLIZ = C1071620dsr.LIZ(viewYk1)) != null) {
                numValueOf = Integer.valueOf(interfaceC1665920tLPLIZ.getCurrentPosition());
            } else {
                numValueOf = null;
            }
            C21629419e5 c21629419e5 = new C21629419e5(74, numValueOf);
            c21629419e5.LJJIIZI = LJJIJL().getAwemeId();
            EventBusWrapper.post(c21629419e5);
            ?? r2 = new Runnable() { // from class: X.0tPU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJJL();
                }
            };
            this.q = r2;
            ThreadUtils.LIZJ(500L, r2);
            return;
        }
        LJJJJL();
    }

    public final void LJJJJL() {
        RunnableC1668450tPU runnableC1668450tPU = this.q;
        View viewFindViewById = null;
        if (runnableC1668450tPU != null) {
            ThreadUtils.LIZ(runnableC1668450tPU);
            this.q = null;
        }
        ImageView imageView = (ImageView) this.h.findViewById(R.id.wuk);
        View viewFindViewById2 = this.h.findViewById(R.id.hkp);
        if (PhotoAndVideoDetailExitAnimWithMaskExp.LIZ()) {
            viewFindViewById = this.h.findViewById(R.id.giw);
        }
        ((C841830WtW) this.r.getValue()).LIZLLL(LJJIJL().getAwemeId(), imageView, viewFindViewById2, null, viewFindViewById);
        if (!((C841830WtW) this.r.getValue()).LJ) {
            LJJIZ(0);
        } else {
            ((C841830WtW) this.r.getValue()).LIZIZ(new AnimatorListenerAdapter() { // from class: X.0tPT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJJIZ(2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJJIZ(2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleSystemAnimPresenter(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f7765m = true;
        this.r = CommonUtilsKt.LJJIIZ(AFLambdaS331S0000000_33.get$arr$(48));
    }

    @Subscribe
    public final void onAnimModelUpdate(C871120Xzf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, LJJIJL().getAwemeId())) {
            LJJJJL();
        }
    }
}
