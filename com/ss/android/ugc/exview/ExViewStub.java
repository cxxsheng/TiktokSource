package com.ss.android.ugc.exview;

import X.C0ISB;
import X.C1865710yXe;
import X.InterfaceC1865720yXf;
import X.InterfaceC2386981IPl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ExViewStub implements View.OnAttachStateChangeListener, InterfaceC2386981IPl {
    public View parentView;
    public ViewStub viewStub;
    public int expiredVisibility = -1;
    public final Lazy vsInflater$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 947));

    public View getReuseView(Context context) {
        return null;
    }

    public abstract void init(View view);

    public abstract int layoutDesc();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final int getExpiredVisibility() {
        return this.expiredVisibility;
    }

    public final View getParentView() {
        return this.parentView;
    }

    public final ViewStub getViewStub() {
        return this.viewStub;
    }

    public final View getRealView() {
        View view = this.parentView;
        if (view == null) {
            return this.viewStub;
        }
        return view;
    }

    public final boolean hasInflate() {
        if (this.parentView != null) {
            return true;
        }
        return false;
    }

    private final C1865710yXe getVsInflater() {
        return (C1865710yXe) this.vsInflater$delegate.getValue();
    }

    @Override // X.InterfaceC2386981IPl
    public int getVisibility() {
        View realView = getRealView();
        if (realView != null) {
            return realView.getVisibility();
        }
        return 8;
    }

    public FragmentActivity getActivity() {
        Context context;
        ViewStub viewStub = this.viewStub;
        if (viewStub != null) {
            context = viewStub.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) context;
    }

    public final synchronized boolean tryInflate() {
        View viewInflate;
        float translationY;
        ViewStub viewStub;
        if (this.parentView == null && this.viewStub != null) {
            if (C0ISB.LIZIZ.LIZ() && (viewStub = this.viewStub) != null) {
                viewStub.setLayoutInflater(getVsInflater());
            }
            ViewStub viewStub2 = this.viewStub;
            if (viewStub2 != null) {
                viewInflate = viewStub2.inflate();
            } else {
                viewInflate = null;
            }
            this.parentView = viewInflate;
            if (viewInflate != null) {
                viewInflate.addOnAttachStateChangeListener(this);
                ViewStub viewStub3 = this.viewStub;
                if (viewStub3 != null) {
                    translationY = viewStub3.getTranslationY();
                } else {
                    translationY = 0.0f;
                }
                viewInflate.setTranslationY(translationY);
                onViewAttachedToWindow(viewInflate);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getClass().getSimpleName());
                sb.append(' ');
                sb.append(hashCode());
                sb.append(" init");
                IMLog.i("ImPerf", StringBuilderCache.release(sb));
                init(viewInflate);
                int i = this.expiredVisibility;
                if (i == 8) {
                    setVisibility(i);
                }
                this.viewStub = null;
            }
            return false;
        }
        return true;
    }

    public final void setExpiredVisibility(int i) {
        this.expiredVisibility = i;
    }

    public final void setParentView(View view) {
        this.parentView = view;
    }

    public final void setViewStub(ViewStub viewStub) {
        this.viewStub = viewStub;
    }

    public ExViewStub(ViewStub viewStub) {
        this.viewStub = viewStub;
    }

    public void setVisibility(int i) {
        this.expiredVisibility = i;
        if (i == 8) {
            View view = this.parentView;
            if (view != null) {
                view.setVisibility(8);
                View view2 = this.parentView;
                if (view2 != null) {
                    view2.clearAnimation();
                    return;
                }
                return;
            }
            return;
        }
        tryInflate();
        View view3 = this.parentView;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(i);
    }

    public final void replaceSelfWithView(View view) {
        ViewParent parent;
        ViewGroup.LayoutParams layoutParams;
        ViewStub viewStub = this.viewStub;
        if (viewStub != null && (parent = viewStub.getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(this.viewStub);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, this.viewStub);
            ViewStub viewStub2 = this.viewStub;
            if (viewStub2 != null && (layoutParams = viewStub2.getLayoutParams()) != null) {
                viewGroup.addView(view, iIndexOfChild, layoutParams);
            } else {
                viewGroup.addView(view, iIndexOfChild);
            }
        }
    }

    public void setVisibility(int i, boolean z) {
        setVisibility(i);
    }

    private final void tryInflateAsync(InterfaceC1865720yXf interfaceC1865720yXf, final int i, final String str) throws InterruptedException {
        Context context;
        int layoutResource;
        ViewStub viewStub = this.viewStub;
        if (viewStub != null && viewStub.getContext() != null) {
            ViewStub viewStub2 = this.viewStub;
            if (viewStub2 != null) {
                context = viewStub2.getContext();
            } else {
                context = null;
            }
            Intrinsics.checkNotNull(context);
            AsyncLayoutInflater asyncLayoutInflater = new AsyncLayoutInflater(context);
            ViewStub viewStub3 = this.viewStub;
            if (viewStub3 != null) {
                layoutResource = viewStub3.getLayoutResource();
            } else {
                layoutResource = 0;
            }
            asyncLayoutInflater.LIZ(layoutResource, null, new AsyncLayoutInflater.OnInflateFinishedListener(i, str) { // from class: X.0yXd
                public final /* synthetic */ int LIZIZ;

                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final /* synthetic */ void onCancel(int i2) {
                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i2);
                }

                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                public final void onInflateFinished(View view, int i2, ViewGroup viewGroup) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.LIZ.setParentView(view);
                    view.setVisibility(this.LIZIZ);
                    this.LIZ.replaceSelfWithView(view);
                    this.LIZ.init(view);
                    this.LIZ.onViewAttachedToWindow(view);
                    throw null;
                }
            });
            return;
        }
        setVisibility(i);
    }

    public final void setVisibilityAsync(int i, String str, InterfaceC1865720yXf callback) throws InterruptedException {
        View view;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i == 8 && (view = this.parentView) != null) {
            view.setVisibility(8);
            View view2 = this.parentView;
            if (view2 != null) {
                view2.clearAnimation();
                return;
            }
            return;
        }
        View view3 = this.parentView;
        if (view3 != null) {
            view3.setVisibility(i);
            Intrinsics.checkNotNull(this.parentView);
            callback.LIZ();
            return;
        }
        tryInflateAsync(callback, i, str);
    }
}
