package com.bytedance.ies.xelement.banner;

import X.C1904770zYe;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.xelement.banner.LynxSwiperItemView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LynxSwiperItemView extends UIView {
    public static final C1904770zYe Companion = new Object() { // from class: X.0zYe
    };

    public final void handleOverfow() {
        if (this.mView.getParent() instanceof ViewGroup) {
            ViewParent parent = this.mView.getParent();
            if (parent != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (getOverflow() != 0) {
                    viewGroup.setClipChildren(false);
                }
                ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxSwiperItemView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        AndroidView androidViewCreateView = super.createView(context);
        androidViewCreateView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0zYf
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }
        });
        return androidViewCreateView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(int i) {
        super.setOverflow(i);
        this.mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.0zYd
            public final WeakReference<LynxSwiperItemView> a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            {
                Intrinsics.checkNotNullParameter(this, "ui");
                this.a = new WeakReference<>(this);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                WeakReference<LynxSwiperItemView> weakReference = this.a;
                Intrinsics.checkNotNull(weakReference);
                LynxSwiperItemView lynxSwiperItemView = weakReference.get();
                if (lynxSwiperItemView != null) {
                    lynxSwiperItemView.handleOverfow();
                }
            }
        });
        handleOverfow();
    }
}
