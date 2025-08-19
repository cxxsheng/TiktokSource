package com.ss.android.ugc.aweme.feed.bottombar.components;

import X.AbstractC550300LbN;
import X.AbstractC550510Lbi;
import X.C0LUY;
import X.C547910LUc;
import X.C549660LaL;
import X.InterfaceC550250LbI;
import Y.AConsumerS100S0100000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.DetailCommentInputPanelDelayOpt;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.bottombar.operation.BottomInputComponentOperation;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BaseDetailBottomOperation implements C0LUY {
    public final InterfaceC550250LbI LIZ;
    public View LIZIZ;
    public AbstractC550300LbN LIZJ;
    public List<? extends AbstractC550300LbN> LIZLLL;
    public final C547910LUc LJ;
    public Disposable LJFF;

    @Override // X.C0LUY
    public void LIZIZ() {
    }

    @Override // X.C0LUY
    public boolean LIZJ() {
        return this instanceof BottomInputComponentOperation;
    }

    public abstract AbstractC550300LbN LIZLLL();

    public List<AbstractC550300LbN> LJ() {
        return null;
    }

    public boolean LJFF() {
        return this instanceof C549660LaL;
    }

    @Override // X.C0LUY
    public void destroy() {
        AbstractC550300LbN abstractC550300LbN = this.LIZJ;
        if (abstractC550300LbN != null) {
            abstractC550300LbN.LJIIIZ();
        }
        List<? extends AbstractC550300LbN> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC550510Lbi) it.next()).LJIIIZ();
            }
        }
    }

    @Override // X.C0LUY
    public void hide() {
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        LJII();
    }

    public void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTag());
        sb.append(" hiding");
        CrashlyticsWrapper.log(3, "DetailBottomOperation", StringBuilderCache.release(sb));
        AbstractC550300LbN abstractC550300LbN = this.LIZJ;
        if (abstractC550300LbN != null) {
            abstractC550300LbN.LJIJI();
        }
        AbstractC550300LbN abstractC550300LbN2 = this.LIZJ;
        if (abstractC550300LbN2 != null) {
            abstractC550300LbN2.p = false;
        }
        List<? extends AbstractC550300LbN> list = this.LIZLLL;
        if (list != null) {
            for (AbstractC550300LbN abstractC550300LbN3 : list) {
                abstractC550300LbN3.LJIJI();
                abstractC550300LbN3.p = false;
            }
        }
    }

    public void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTag());
        sb.append(" showing");
        CrashlyticsWrapper.log(3, "DetailBottomOperation", StringBuilderCache.release(sb));
        AbstractC550300LbN abstractC550300LbN = this.LIZJ;
        if (abstractC550300LbN != null) {
            abstractC550300LbN.onShow();
        }
        AbstractC550300LbN abstractC550300LbN2 = this.LIZJ;
        if (abstractC550300LbN2 != null) {
            abstractC550300LbN2.p = true;
        }
        List<? extends AbstractC550300LbN> list = this.LIZLLL;
        if (list != null) {
            for (AbstractC550300LbN abstractC550300LbN3 : list) {
                abstractC550300LbN3.onShow();
                abstractC550300LbN3.p = true;
            }
        }
    }

    public BaseDetailBottomOperation(InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.LIZ = managerContext;
        this.LJ = managerContext.getViewModel();
    }

    @Override // X.C0LUY
    public void onPageSelected(int i) {
        AbstractC550300LbN abstractC550300LbN = this.LIZJ;
        if (abstractC550300LbN != null) {
            abstractC550300LbN.LJIJJLI(i);
        }
        List<? extends AbstractC550300LbN> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC550300LbN) it.next()).LJIJJLI(i);
            }
        }
    }

    public final void LJIIIZ(List<? extends AbstractC550300LbN> components) {
        List<? extends AbstractC550300LbN> list;
        Intrinsics.checkNotNullParameter(components, "components");
        this.LIZLLL = components;
        LifecycleOwner lifecycleOwnerHa = this.LIZ.Ha();
        if (lifecycleOwnerHa != null && (list = this.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC550300LbN) it.next()).LJIJ(lifecycleOwnerHa);
            }
        }
    }

    @Override // X.C0LUY
    public void LIZ(boolean z) {
        int iLIZ = DetailCommentInputPanelDelayOpt.LIZ(this.LIZ.LJJIL().getEventType());
        Runnable runnable = new Runnable() { // from class: X.0LbO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup;
                BaseDetailBottomOperation baseDetailBottomOperation = this.a;
                ViewGroup viewGroupAz = baseDetailBottomOperation.LIZ.Az(baseDetailBottomOperation.LJFF());
                View viewLJI = this.a.LJI(viewGroupAz);
                if (viewLJI != null) {
                    BaseDetailBottomOperation baseDetailBottomOperation2 = this.a;
                    if (!Intrinsics.areEqual(viewGroupAz, viewLJI.getParent())) {
                        ViewParent parent = viewLJI.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJI);
                        }
                        viewGroupAz.addView(viewLJI);
                    }
                    viewLJI.setVisibility(0);
                    viewLJI.setAlpha(1.0f);
                    baseDetailBottomOperation2.LJIIIIZZ();
                }
            }
        };
        if (iLIZ < 0) {
            runnable.run();
            return;
        }
        if (!z) {
            Disposable disposable = this.LJFF;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
        } else {
            Disposable disposable2 = this.LJFF;
            if (disposable2 != null && !disposable2.isDisposed()) {
                Disposable disposable3 = this.LJFF;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                runnable.run();
                return;
            }
        }
        if (this.LJFF == null) {
            this.LJFF = Observable.just(1).delay(iLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, runnable, 34), 26));
        } else {
            runnable.run();
        }
    }

    public View LJI(ViewGroup container) {
        List<AbstractC550300LbN> listLJ;
        AbstractC550300LbN abstractC550300LbN;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.LIZIZ == null) {
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), getLayoutId(), container, false);
        }
        if (this.LIZJ == null) {
            this.LIZJ = LIZLLL();
            LifecycleOwner lifecycleOwnerHa = this.LIZ.Ha();
            if (lifecycleOwnerHa != null && (abstractC550300LbN = this.LIZJ) != null) {
                abstractC550300LbN.LJIJ(lifecycleOwnerHa);
            }
        }
        if (this.LIZLLL == null && (listLJ = LJ()) != null) {
            LJIIIZ(listLJ);
        }
        return this.LIZIZ;
    }

    @Override // X.C0LUY
    public void onPageScrolled(int i, float f, int i2) {
        AbstractC550300LbN abstractC550300LbN = this.LIZJ;
        if (abstractC550300LbN != null) {
            abstractC550300LbN.LJIJJ(i, f, i2);
        }
        List<? extends AbstractC550300LbN> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC550300LbN) it.next()).LJIJJ(i, f, i2);
            }
        }
    }
}
