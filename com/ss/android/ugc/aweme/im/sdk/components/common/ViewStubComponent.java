package com.ss.android.ugc.aweme.im.sdk.components.common;

import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ViewStubComponent extends VisibleComponent implements View.OnAttachStateChangeListener {
    public View i;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 442));
    public int j = -1;

    public abstract void LJIJI();

    public abstract Integer LJIJJ();

    public abstract void LJIJJLI(View view);

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC2386981IPl
    public final int getVisibility() {
        View view = this.i;
        if (view == null && (view = (View) this.h.getValue()) == null) {
            return 8;
        }
        return view.getVisibility();
    }

    public final boolean LJJ() {
        ViewStub viewStub;
        View viewInflate;
        if (this.i == null && (viewStub = (ViewStub) this.h.getValue()) != null) {
            Integer numLJIJJ = LJIJJ();
            if (numLJIJJ != null) {
                viewStub.setLayoutResource(numLJIJJ.intValue());
            }
            try {
                viewInflate = viewStub.inflate();
                viewInflate.addOnAttachStateChangeListener(this);
                viewInflate.setTranslationY(viewStub.getTranslationY());
                Intrinsics.checkNotNull(viewInflate);
                IMLog.i("ImPerf", viewStub.getClass().getSimpleName() + ' ' + viewStub.hashCode() + " init");
                LJIJJLI(viewInflate);
                int i = this.j;
                if (i == 8) {
                    viewStub.setVisibility(i);
                }
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com7.com.vie42", "trinf", "java/lang/RuntimeException", ProfileManager.VERSION);
                viewInflate = null;
            }
            this.i = viewInflate;
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent
    public final void LJIJ(int i) {
        this.j = i;
        if (i == 8) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
                View view2 = this.i;
                if (view2 != null) {
                    view2.clearAnimation();
                    return;
                }
                return;
            }
            return;
        }
        LJJ();
        View view3 = this.i;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(i);
    }
}
