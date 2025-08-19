package com.ss.android.ugc.aweme.base.module.interaction;

import X.C0YHP;
import X.C14HI;
import X.C860140Xhx;
import X.C860160Xhz;
import X.C864440Xot;
import X.C899050Z8q;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class InteractionBasePresenter extends SearchBasePresenter implements C0YHP {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS319S0000000_21.get$arr$(27));

    public void k0(int i) {
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public void Z() {
        Log.INSTANCE.d("gongcong111", "onCardViewAttach");
        getQContext().context().registerComponentCallbacks(this);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public void a0() {
        Log.INSTANCE.d("gongcong111", "onCardViewDetach");
        getQContext().context().unregisterComponentCallbacks(this);
    }

    public static void d0(TextView textView) {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        if (textView != null) {
            textView.setTypeface(typefaceCreate);
            textView.setTextSize(14);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        getQContext().lifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xos
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.getQContext().context().unregisterComponentCallbacks(this.a);
            }
        });
    }

    public final int f0(Integer num) {
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && searchCardParams.F) {
            int i = SearchUiQualityUpgradeHelper.LIZ;
            return SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(getView().getContext(), num, null)) / 4;
        }
        if (C860140Xhx.LIZ()) {
            return SearchUiQualityUpgradeHelper.LIZ;
        }
        return (int) C864440Xot.LJIL;
    }

    public final SearchTouchDelegate i0(View view) {
        if (view == null) {
            return null;
        }
        SearchTouchDelegate searchTouchDelegate = (SearchTouchDelegate) ((Map) this.i.getValue()).get(view);
        if (searchTouchDelegate == null) {
            searchTouchDelegate = new SearchTouchDelegate();
        }
        ((Map) this.i.getValue()).put(view, searchTouchDelegate);
        return searchTouchDelegate;
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!C860160Xhz.LIZ || !C899050Z8q.LIZ || !hasBind()) {
            return;
        }
        k0((int) UIUtils.dip2Px(getQContext().context(), newConfig.screenWidthDp));
    }

    public static Pair e0(InteractionBasePresenter interactionBasePresenter, View view, Integer num) {
        int iIntValue;
        Integer numValueOf;
        interactionBasePresenter.getClass();
        Integer numValueOf2 = null;
        if (view != null) {
            numValueOf2 = Integer.valueOf(view.getWidth());
        }
        int iIntValue2 = 0;
        if (numValueOf2 != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf3 = Integer.valueOf(iIntValue);
        if (num != null) {
            iIntValue2 = num.intValue();
        } else if (view != null && (numValueOf = Integer.valueOf(view.getHeight())) != null) {
            iIntValue2 = numValueOf.intValue();
        }
        return new Pair(numValueOf3, Integer.valueOf(iIntValue2));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(android.view.View r9, int r10, android.view.View r11, float r12, android.view.View r13, float r14) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r8.h
            if (r0 == 0) goto L58
            boolean r1 = r0.F
            r0 = 1
            if (r1 != r0) goto L58
        L9:
            r4 = 0
            r2 = r12
            r1 = r11
            if (r0 == 0) goto L33
            if (r9 == 0) goto L24
            int r0 = r9.getVisibility()
            if (r0 != 0) goto L24
            X.C1044620dBJ.LJJJZ(r9, r10)
            boolean r0 = r9 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L24
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r0 = 17
            r9.setGravity(r0)
        L24:
            if (r1 == 0) goto L2d
            r3 = r2
            r5 = r4
            r6 = r4
            r7 = r4
            X.C870700Xyz.LIZJ(r1, r2, r3, r4, r5, r6, r7)
        L2d:
            if (r13 == 0) goto L32
            X.C870700Xyz.LIZ(r14, r4, r13)
        L32:
            return
        L33:
            if (r9 == 0) goto L49
            int r0 = r9.getVisibility()
            if (r0 != 0) goto L49
            X.C1044620dBJ.LJJJZ(r9, r10)
            boolean r0 = r9 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L49
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r0 = 16
            r9.setGravity(r0)
        L49:
            if (r1 == 0) goto L52
            r3 = r2
            r5 = r4
            r6 = r4
            r7 = r4
            X.C870700Xyz.LIZJ(r1, r2, r3, r4, r5, r6, r7)
        L52:
            if (r13 == 0) goto L32
            X.C870700Xyz.LIZ(r14, r4, r13)
            return
        L58:
            r0 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter.c0(android.view.View, int, android.view.View, float, android.view.View, float):void");
    }
}
