package com.ss.android.ugc.aweme.kiwi.util;

import X.C1672760tWR;
import X.C19853012fF;
import X.RunnableC1228570hy0;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS155S0110000_44;
import kotlin.jvm.internal.ALambdaS170S0101000_26;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.ALambdaS32S0100001_44;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AsyncQuery {
    public static final Thread LJFF;
    public final View LIZ;
    public final SparseArray<View> LIZIZ = new SparseArray<>();
    public final C19853012fF LIZJ = C19853012fF.LIZ;
    public final int LIZLLL = -99;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(698));

    public final void LJIIL() {
        LJJIJLIJ(8);
    }

    @Deprecated(message = "view 可能为空", replaceWith = @ReplaceWith(expression = "this.viewNullable()", imports = {}))
    public final <T extends View> T LJJIJIL() {
        T t2 = (T) this.LIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.kiwi.util.AsyncQuery.view");
        return t2;
    }

    public final <T extends View> T LJJIJL() {
        T t2 = (T) this.LIZ;
        if (!(t2 instanceof View)) {
            return null;
        }
        return t2;
    }

    public final CharSequence LJIIJJI() {
        View view = this.LIZ;
        if (view instanceof TextView) {
            return ((TextView) view).getText();
        }
        return null;
    }

    public final boolean LJIIZILJ() {
        View view = this.LIZ;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    static {
        new Object() { // from class: X.19dm
        };
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getThread(...)");
        LJFF = looperThread;
    }

    public final Object LIZ() {
        QConfig qConfigLIZ = C1672760tWR.LIZ();
        Intrinsics.checkNotNull(qConfigLIZ);
        if (qConfigLIZ.LJIIJ()) {
            return this.LJ.getValue();
        }
        return new Object();
    }

    public final void LJIILLIIL() {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageBitmap(null);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this, 403);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS875S0100000_44);
    }

    public final AsyncQuery LJIJJLI() {
        View view;
        View view2;
        synchronized (LIZ()) {
            view = this.LIZIZ.get(this.LIZLLL);
        }
        if (view == null && (view2 = this.LIZ) != null) {
            view = (View) view2.getParent();
        }
        synchronized (LIZ()) {
            this.LIZIZ.put(this.LIZLLL, view);
        }
        return new AsyncQuery(view);
    }

    public final void LJJIJIIJI(View.OnTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, listener, 62);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public AsyncQuery(View view) {
        this.LIZ = view;
    }

    public final void LIZIZ(View view) {
        View view2;
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            if (view != null && (view2 = this.LIZ) != null) {
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).addView(view);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, view, 53);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LIZJ(float f) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setAlpha(f);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS32S0100001_44 aLambdaS32S0100001_44 = new ALambdaS32S0100001_44(this, f, 0);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS32S0100001_44);
    }

    public final void LIZLLL(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setBackgroundColor(i);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 1);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final void LJ(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), i));
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS170S0101000_26 aLambdaS170S0101000_26 = new ALambdaS170S0101000_26(this, i, 2);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS170S0101000_26);
    }

    public final void LJFF(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, onClickListener, 54);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJI(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof ImageView) {
                ((ImageView) view).setColorFilter(i);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 2);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final void LJII(CharSequence contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setContentDescription(contentDescription);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, contentDescription, 55);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJIIIIZZ(boolean z) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setEnabled(z);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS155S0110000_44 aLambdaS155S0110000_44 = new ALambdaS155S0110000_44(this, z, 2);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS155S0110000_44);
    }

    public final void LJIILIIL(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof ImageView) {
                if (i == 0) {
                    ((ImageView) view).setImageBitmap(null);
                    return;
                } else {
                    ((ImageView) view).setImageResource(i);
                    return;
                }
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 3);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final void LJIILJJIL(Bitmap bitmap) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageBitmap(bitmap);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, bitmap, 57);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJIILL(Drawable drawable) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(drawable);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, drawable, 56);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJIJ(ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, params);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, params, 58);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJIJI(View.OnLongClickListener onLongClickListener) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, onLongClickListener);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, onLongClickListener, 59);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJIJJ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(this, rect, 36);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS551S0200000_26);
    }

    public final void LJJ(Function0 updater) {
        Intrinsics.checkNotNullParameter(updater, "updater");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            updater.invoke();
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(updater, (Function0<Unit>) 404);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS875S0100000_44);
    }

    public final void LJJI(boolean z) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                view.setSelected(z);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS155S0110000_44 aLambdaS155S0110000_44 = new ALambdaS155S0110000_44(this, z, 3);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS155S0110000_44);
    }

    public final void LJJIFFI(ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            animator.start();
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(animator, 405);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS875S0100000_44);
    }

    public final void LJJII(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setText(i);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 4);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final void LJJIII(CharSequence charSequence) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setText(charSequence);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(this, charSequence, 50);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS537S0200000_12);
    }

    public final void LJJIIJ(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 5);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final void LJJIIJZLJL(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), i));
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS170S0101000_26 aLambdaS170S0101000_26 = new ALambdaS170S0101000_26(this, i, 3);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS170S0101000_26);
    }

    public final void LJJIIZI(float f) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setTextSize(f);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS32S0100001_44 aLambdaS32S0100001_44 = new ALambdaS32S0100001_44(this, f, 1);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS32S0100001_44);
    }

    public final void LJJIJIIJIL(Typeface tf) {
        Intrinsics.checkNotNullParameter(tf, "tf");
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setTypeface(tf);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, tf, 63);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS569S0200000_44);
    }

    public final void LJJIJLIJ(int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null && view.getVisibility() != i) {
                this.LIZ.setVisibility(i);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS187S0101000_44 aLambdaS187S0101000_44 = new ALambdaS187S0101000_44(this, i, 6);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS187S0101000_44);
    }

    public final AsyncQuery LJIIJ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            return new AsyncQuery(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        synchronized (LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.LIZIZ.get(i);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            try {
                View view2 = this.LIZ;
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.uti.asy24", "fin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        synchronized (LIZ()) {
            this.LIZIZ.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return new AsyncQuery(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final void LJIL(int i, Function1 updater) {
        Intrinsics.checkNotNullParameter(updater, "updater");
        View viewLJJIJIL = LJIIJ(i).LJJIJIL();
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            updater.invoke(viewLJJIJIL);
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(updater, (Function1<Object, Unit>) viewLJJIJIL, (Object) 74);
        c19853012fF.getClass();
        C19853012fF.LIZJ(aLambdaS544S0200000_19);
    }

    public final void LJJIJ(final float f, final int i) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view instanceof TextView) {
                ((TextView) view).setTextSize(i, f);
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.util.AsyncQuery$textSize$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View view2 = this.this$0.LIZ;
                if (view2 instanceof TextView) {
                    ((TextView) view2).setTextSize(i, f);
                }
                return Unit.INSTANCE;
            }
        };
        c19853012fF.getClass();
        C19853012fF.LIZJ(function0);
    }

    public final void LJJIIZ(final CharSequence text, Executor executor) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(executor, "executor");
        View view = this.LIZ;
        if (view instanceof AppCompatTextView) {
            if (!Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
                PrecomputedTextCompat precomputedTextCompatCreate = PrecomputedTextCompat.create(text, TextViewCompat.getTextMetricsParams((TextView) this.LIZ));
                C19853012fF c19853012fF = this.LIZJ;
                ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(this, precomputedTextCompatCreate, 60);
                c19853012fF.getClass();
                C19853012fF.LIZJ(aLambdaS569S0200000_44);
                return;
            }
            Future<PrecomputedTextCompat> textFuture = PrecomputedTextCompat.getTextFuture(text, TextViewCompat.getTextMetricsParams((TextView) this.LIZ), executor);
            C19853012fF c19853012fF2 = this.LIZJ;
            ALambdaS569S0200000_44 aLambdaS569S0200000_442 = new ALambdaS569S0200000_44(this, (AsyncQuery) textFuture, (Future<PrecomputedTextCompat>) 61);
            c19853012fF2.getClass();
            C19853012fF.LIZJ(aLambdaS569S0200000_442);
            return;
        }
        if (view instanceof TextView) {
            if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
                ((TextView) this.LIZ).setText(text);
            } else {
                TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0Jk0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ((TextView) this.a.LIZ).setText(text);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.uti.AsyncQuery$textFutureOnExecutor$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
            }
        }
    }

    public final void LJIIIZ(final int i, final int i2, final int i3, final int i4) {
        if (Intrinsics.areEqual(LJFF, ThreadMethodProxy.currentThread())) {
            View view = this.LIZ;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new RunnableC1228570hy0(this, i2, i4, i, i3));
                return;
            }
            return;
        }
        C19853012fF c19853012fF = this.LIZJ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.kiwi.util.AsyncQuery$expandTouchSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                AsyncQuery asyncQuery = this.this$0;
                int i5 = i2;
                int i6 = i4;
                int i7 = i;
                int i8 = i3;
                View view2 = asyncQuery.LIZ;
                if (view2 != null) {
                    TimonTransmit.android_view_View_post(view2, new RunnableC1228570hy0(asyncQuery, i5, i6, i7, i8));
                }
                return Unit.INSTANCE;
            }
        };
        c19853012fF.getClass();
        C19853012fF.LIZJ(function0);
    }
}
