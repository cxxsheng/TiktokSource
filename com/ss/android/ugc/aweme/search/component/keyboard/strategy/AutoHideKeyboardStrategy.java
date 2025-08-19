package com.ss.android.ugc.aweme.search.component.keyboard.strategy;

import X.C0K2G;
import X.InterfaceC1162390gFG;
import X.InterfaceC1163310gGk;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AutoHideKeyboardStrategy implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC1162390gFG
    public final void onPause() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onResume() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStart() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStop() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void unBind() {
    }

    public final View LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.LIZLLL;
        if (view != null) {
            return view;
        }
        View view2 = this.LIZ.LIZIZ.getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dr_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        ((LiveData) ((InterceptTouchEventViewModel) this.LIZ.LJFF.getValue()).a.getValue()).observe(this.LIZ.LIZIZ, new C0K2G(new ALambdaS910S0100000_26(this, 432)));
        ((LiveData) ((InterceptTouchEventViewModel) this.LIZ.LJFF.getValue()).b.getValue()).observe(this.LIZ.LIZIZ, new C0K2G(new ALambdaS910S0100000_26(this, 433)));
    }

    public AutoHideKeyboardStrategy(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 842));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 844));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 843));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(695));
    }

    public static boolean LIZIZ(MotionEvent motionEvent, View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int[] iArr2 = {iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight()};
        if (motionEvent.getX() <= iArr2[0] || motionEvent.getX() >= iArr2[2] || motionEvent.getY() <= iArr2[1] || motionEvent.getY() >= iArr2[3]) {
            return false;
        }
        return true;
    }
}
