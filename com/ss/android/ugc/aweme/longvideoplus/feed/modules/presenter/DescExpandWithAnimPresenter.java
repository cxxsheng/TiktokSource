package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C1214150hak;
import X.C2303408tZ;
import X.C2377209Db;
import X.C818150VwQ;
import X.C840603Ab;
import android.animation.Animator;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DescExpandWithAnimPresenter extends C818150VwQ {
    public Animator g;
    public Animator h;
    public boolean i;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 476));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 477));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 472));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 475));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 471));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 470));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 474));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 473));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 478));

    public final View T() {
        return (View) this.d.getValue();
    }

    public final View U() {
        return (View) this.b.getValue();
    }

    public final float V() {
        return ((Number) this.l.getValue()).floatValue();
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.h;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.DescExpandWithAnimPresenter.W():void");
    }

    public final void setClipCoverRight(int i) {
        View view = (View) this.c.getValue();
        if (view != null) {
            view.setClipBounds(new Rect(0, 0, i, view.getHeight()));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        View viewT;
        W();
        UseDetailTimePagesSetting useDetailTimePagesSetting = UseDetailTimePagesSetting.LIZ;
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        useDetailTimePagesSetting.getClass();
        if (UseDetailTimePagesSetting.LIZ(eventType) && (viewT = T()) != null) {
            viewT.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void setDescLayoutBottomMargin(int i) {
        View viewT = T();
        if (viewT != null && C1214150hak.LIZ(viewT) != i) {
            ViewGroup.LayoutParams layoutParams = viewT.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewT, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public final void setDescLayoutTopMargin(int i) {
        View viewT = T();
        if (viewT != null && C1214150hak.LIZLLL(viewT) != i) {
            ViewGroup.LayoutParams layoutParams = viewT.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewT, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).L5.observe(fragment, new C2303408tZ(new ALambdaS888S0100000_4(this, 535)));
        C840603Ab.LIZ(fragment).b.observe(fragment, new C2303408tZ(new ALambdaS888S0100000_4(this, 536)));
        ((C2377209Db) this.a.getValue()).c.observe(fragment, new C2303408tZ(new ALambdaS888S0100000_4(this, 537)));
    }
}
