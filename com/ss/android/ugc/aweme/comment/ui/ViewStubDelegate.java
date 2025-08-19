package com.ss.android.ugc.aweme.comment.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ViewStubDelegate<V extends View> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final ViewStub LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public final Map<Integer, View> LIZLLL;
    public final Lazy LJ;
    public View.OnClickListener LJFF;
    public View.OnLongClickListener LJI;
    public Integer LJII;
    public V LJIIIIZZ;

    public final boolean LIZ() {
        if (this.LJIIIIZZ != null) {
            return true;
        }
        return false;
    }

    public final V LIZIZ() {
        return (V) this.LJ.getValue();
    }

    public final V LIZJ() {
        V v = this.LJIIIIZZ;
        if (v != null && this.LIZIZ) {
            return v;
        }
        return (V) LIZIZ();
    }

    public final void LJFF(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ) {
            V v = this.LJIIIIZZ;
            if (v != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(v, listener);
                return;
            }
            return;
        }
        if (this.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(), listener);
        } else {
            this.LJFF = listener;
        }
    }

    public final void LJI(View.OnLongClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ) {
            V v = this.LJIIIIZZ;
            if (v != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(v, listener);
                return;
            }
            return;
        }
        if (this.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LIZIZ(), listener);
        } else {
            this.LJI = listener;
        }
    }

    public final void LJII(int i) {
        if (this.LIZIZ) {
            V v = this.LJIIIIZZ;
            if (v != null) {
                v.setVisibility(i);
                return;
            }
            return;
        }
        if (this.LIZJ) {
            LIZIZ().setVisibility(i);
        } else {
            this.LJII = Integer.valueOf(i);
        }
    }

    public final <V extends View> V LIZLLL(int i) {
        V v = this.LJIIIIZZ;
        if (v != null && this.LIZIZ) {
            V v2 = (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, i);
            Intrinsics.checkNotNullExpressionValue(v2, "findViewById(...)");
            return v2;
        }
        V v3 = (V) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (v3 == null) {
            V v4 = (V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), i);
            this.LIZLLL.put(Integer.valueOf(i), v4);
            Intrinsics.checkNotNull(v4);
            return v4;
        }
        return v3;
    }

    public final void LJ(final Function0<Unit> callback) throws InterruptedException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!CommentListQualityOptExp.LIZ()) {
            return;
        }
        new AsyncLayoutInflater(this.LIZ.getContext()).LIZ(this.LIZ.getLayoutResource(), null, new AsyncLayoutInflater.OnInflateFinishedListener(this) { // from class: X.0dg4
            public final /* synthetic */ ViewStubDelegate<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final /* synthetic */ void onCancel(int i) {
                AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(view, "view");
                view.setId(this.LIZ.LIZ.getId());
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate$inflateView$1.onInflateFinished()");
                ViewStubDelegate<V> viewStubDelegate = this.LIZ;
                ViewParent parent = viewStubDelegate.LIZ.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup2.indexOfChild(viewStubDelegate.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup2, viewStubDelegate.LIZ);
                    ViewGroup.LayoutParams layoutParams = viewStubDelegate.LIZ.getLayoutParams();
                    if (layoutParams != null) {
                        viewGroup2.addView(view, iIndexOfChild, layoutParams);
                    } else {
                        viewGroup2.addView(view, iIndexOfChild);
                    }
                }
                Integer num = this.LIZ.LJII;
                if (num != null) {
                    view.setVisibility(num.intValue());
                }
                ViewStubDelegate<V> viewStubDelegate2 = this.LIZ;
                viewStubDelegate2.LJIIIIZZ = view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, viewStubDelegate2.LJFF);
                ViewStubDelegate<V> viewStubDelegate3 = this.LIZ;
                V v = viewStubDelegate3.LJIIIIZZ;
                if (v != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(v, viewStubDelegate3.LJI);
                }
                callback.invoke();
                ViewStubDelegate<V> viewStubDelegate4 = this.LIZ;
                viewStubDelegate4.LJFF = null;
                viewStubDelegate4.LJI = null;
                viewStubDelegate4.LJII = null;
            }
        });
    }

    public ViewStubDelegate(ViewStub viewStub, boolean z) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZ = viewStub;
        this.LIZIZ = z;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 361));
    }
}
