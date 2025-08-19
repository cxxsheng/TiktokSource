package com.ss.android.ugc.aweme.view.swipe;

import X.AbstractC21647719h2;
import X.C2354921H0d;
import X.C2354941H0f;
import X.C565630M0g;
import X.C841900Wtd;
import X.InterfaceC2354961H0h;
import X.InterfaceC2354971H0i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SwipeDismissFrameLayout extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f;
    public int g;
    public final List<InterfaceC2354961H0h> h;
    public InterfaceC2354971H0i i;
    public final int j;
    public final Lazy<C2354921H0d> k;

    public final boolean getBanScrollWhenSwipeDisable() {
        return this.e;
    }

    public final List<InterfaceC2354961H0h> getDragCallbacks() {
        return this.h;
    }

    public final boolean getEnableDragDown() {
        return this.b;
    }

    public final boolean getEnableShareElementOut() {
        return this.d;
    }

    public final boolean getEnableSwipeDismiss() {
        return this.a;
    }

    public final boolean getEnableSwipeFreeWithShrink() {
        return this.c;
    }

    public final InterfaceC2354971H0i getOnInterceptCallback() {
        return this.i;
    }

    public final int getQuickDragExitDuration() {
        return this.g;
    }

    public final float getSwipeSlowDownThreshold() {
        return this.f;
    }

    private final boolean getStarted() {
        return getDismissController().LJIJ;
    }

    public final float getDismissMinDragWidthRatio() {
        return getDismissController().LJIJI;
    }

    public final boolean getIsDragDown() {
        return getDismissController().LJJI;
    }

    private final C2354921H0d getDismissController() {
        return this.k.getValue();
    }

    public final void setBanScrollWhenSwipeDisable(boolean z) {
        this.e = z;
    }

    public final void setEnableDragDown(boolean z) {
        this.b = z;
    }

    public final void setEnableShareElementOut(boolean z) {
        this.d = z;
    }

    public final void setEnableSwipeDismiss(boolean z) {
        this.a = z;
    }

    public final void setEnableSwipeFreeWithShrink(boolean z) {
        this.c = z;
    }

    public final void setQuickDragExitDuration(int i) {
        this.g = i;
    }

    public final void setSwipeSlowDownThreshold(float f) {
        this.f = f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        getDismissController().LJFF(z);
    }

    public final void setDismissMinDragWidthRatio(float f) {
        getDismissController().LJIJI = f;
    }

    public final void setOnInterceptCallback(InterfaceC2354971H0i onInterceptCallback) {
        Intrinsics.checkNotNullParameter(onInterceptCallback, "onInterceptCallback");
        this.i = onInterceptCallback;
    }

    public final void LIZ(InterfaceC2354961H0h dragCallback) {
        Intrinsics.checkNotNullParameter(dragCallback, "dragCallback");
        ((ArrayList) this.h).add(dragCallback);
    }

    public final void setCurAid(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        C2354921H0d dismissController = getDismissController();
        dismissController.getClass();
        dismissController.LJJ = aid;
    }

    @Deprecated(message = "只用于图文详情页的bug修复")
    public final void setSlidesAppBarResId(int i) {
        if (getDismissController() instanceof C2354941H0f) {
            C2354921H0d dismissController = getDismissController();
            Intrinsics.checkNotNull(dismissController, "null cannot be cast to non-null type com.ss.android.ugc.aweme.view.swipe.SlidesSwipeDismissController");
            ((C2354941H0f) dismissController).LJJIIZI = i;
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        C2354921H0d dismissController = getDismissController();
        if ((dismissController.LIZ.getBanScrollWhenSwipeDisable() && !dismissController.LIZ.getEnableSwipeDismiss()) || i >= 0 || dismissController.LIZ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x011c, code lost:
    
        r0 = true;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeDismissFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d2d}, 0, 0);
        this.j = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.b = true;
        this.c = true;
        this.f = 1.0f;
        this.h = new ArrayList(3);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS576S0200000_51(this, context, 74));
    }

    public final void LIZIZ(FragmentActivity activity, C841900Wtd model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        C2354921H0d dismissController = getDismissController();
        dismissController.getClass();
        dismissController.LJIJJLI = activity;
        dismissController.LJIL = model;
        AbstractC21647719h2.w.getClass();
        dismissController.LJJIFFI = C565630M0g.LIZ(activity);
    }
}
