package com.ss.android.ugc.aweme.commercialize.utils;

import X.InterfaceC215241195g;
import X.ViewTreeObserverOnGlobalLayoutListenerC215311197y;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.utils.AdHalfWebPageKeyBoardController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdHalfWebPageKeyBoardController {
    public final Activity LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public ViewTreeObserverOnGlobalLayoutListenerC215311197y LJ;
    public int LJFF;
    public InterfaceC215241195g LJI;

    public final void LIZIZ() {
        this.LIZ.getWindow().setSoftInputMode(this.LJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) this.LIZJ.getValue()).getViewTreeObserver(), this.LJ);
        this.LJ = null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.197y] */
    public final void LIZ() {
        Window window = this.LIZ.getWindow();
        this.LJFF = window.getAttributes().softInputMode;
        window.setSoftInputMode(16);
        this.LJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.197y
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame((View) this.a.LIZJ.getValue(), rect);
                int iHeight = rect.height();
                AdHalfWebPageKeyBoardController adHalfWebPageKeyBoardController = this.a;
                int i = adHalfWebPageKeyBoardController.LIZLLL;
                if (i == 0) {
                    adHalfWebPageKeyBoardController.LIZLLL = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                int i2 = iHeight - i;
                if (i2 < -20) {
                    View view = adHalfWebPageKeyBoardController.LIZIZ;
                    Rect rect2 = new Rect();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    int i3 = iArr[0];
                    rect2.set(i3, iArr[1], view.getWidth() + i3, iArr[1] + view.getHeight());
                    this.a.LIZIZ.animate().translationYBy(-((rect2.bottom - rect.bottom) + 30)).setDuration(100L).start();
                    InterfaceC215241195g interfaceC215241195g = this.a.LJI;
                    if (interfaceC215241195g != null) {
                        interfaceC215241195g.LIZ(true);
                    }
                } else if (i2 > 20) {
                    float height = ((((View) adHalfWebPageKeyBoardController.LIZJ.getValue()).getHeight() - this.a.LIZIZ.getHeight()) / 2.0f) - this.a.LIZIZ.getTop();
                    float height2 = this.a.LIZIZ.getHeight() + height;
                    int i4 = rect.bottom;
                    if (height2 > i4 - 30) {
                        height = (i4 - this.a.LIZIZ.getHeight()) - 30;
                    }
                    this.a.LIZIZ.animate().translationY(height).setDuration(100L).start();
                    InterfaceC215241195g interfaceC215241195g2 = this.a.LJI;
                    if (interfaceC215241195g2 != null) {
                        interfaceC215241195g2.LIZ(false);
                    }
                }
                this.a.LIZLLL = iHeight;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) this.LIZJ.getValue()).getViewTreeObserver(), this.LJ);
    }

    public AdHalfWebPageKeyBoardController(Activity mActivity, View mContainerView) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mContainerView, "mContainerView");
        this.LIZ = mActivity;
        this.LIZIZ = mContainerView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 266));
        this.LJFF = 16;
    }
}
