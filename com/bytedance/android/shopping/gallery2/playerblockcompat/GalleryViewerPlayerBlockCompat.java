package com.bytedance.android.shopping.gallery2.playerblockcompat;

import X.C0B5X;
import X.C287060B6v;
import X.C334710CxW;
import X.C334730CxY;
import X.C343520DRz;
import X.InterfaceC333440CvT;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GalleryViewerPlayerBlockCompat extends GalleryViewer {
    public Function0<Unit> dismissAction;
    public final C287060B6v mediaTabIndicator;

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C334730CxY getAdapter() {
        C343520DRz galleyAdapter = getGalleyAdapter();
        Intrinsics.checkNotNull(galleyAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.gallery2.playerblockcompat.GalleryPlayerBlockCompatAdapter");
        return (C334730CxY) galleyAdapter;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            Function0<Unit> function0 = this.dismissAction;
            if (function0 != null) {
                function0.invoke();
            }
            this.dismissAction = null;
        }
        super.dismiss();
    }

    public final void setVideoProvider(InterfaceC333440CvT interfaceC333440CvT) {
        C343520DRz galleyAdapter = getGalleyAdapter();
        Intrinsics.checkNotNull(galleyAdapter, "null cannot be cast to non-null type com.bytedance.android.shopping.gallery2.playerblockcompat.GalleryPlayerBlockCompatAdapter");
        ((C334730CxY) galleyAdapter).h = interfaceC333440CvT;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        if (getAdapter().LLLLLIL()) {
            if (i == 0) {
                this.mediaTabIndicator.LIZLLL();
            } else {
                this.mediaTabIndicator.LIZJ();
            }
        }
    }

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0 && getAdapter().LLLLLIL()) {
            this.mediaTabIndicator.LIZ(getRootContainer());
        }
    }

    public final void setIsTabIndicatorVisible(boolean z) {
        int i;
        C287060B6v c287060B6v = this.mediaTabIndicator;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        FrameLayout frameLayout = c287060B6v.LIZJ;
        if (frameLayout == null) {
            c287060B6v.LJFF = Integer.valueOf(i);
        } else {
            frameLayout.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryViewerPlayerBlockCompat(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super(context, new C334730CxY());
        Intrinsics.checkNotNullParameter(context, "context");
        C287060B6v c287060B6v = new C287060B6v();
        this.mediaTabIndicator = c287060B6v;
        c287060B6v.LIZLLL = new C0B5X() { // from class: X.0Cxe
            @Override // X.C0B5X
            public final void onSelected(int i) {
                this.LIZ.getPager().smoothScrollToPosition(i);
            }
        };
        c287060B6v.LJ = new ACListenerS40S0100000_2(this, 879);
        Map<String, String> map = C334710CxW.LIZJ;
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 384);
        if (C334710CxW.LJ) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
                UIUtils.LIZ(window, ViewCompat.MEASURED_STATE_MASK);
            }
            Window window2 = getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                OneShotPreDrawListener.Companion.add(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new ALambdaS57S0301000_7(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this, ViewCompat.MEASURED_STATE_MASK, aLambdaS891S0100000_7, 2));
            }
        }
    }
}
