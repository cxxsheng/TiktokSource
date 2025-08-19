package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.AbstractC21647719h2;
import X.C0XIN;
import X.C1303300juX;
import X.C21627919dq;
import X.InterfaceC1303290juW;
import X.InterfaceC714370RtQ;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MAKeyDownComponent extends BaseComponent<ViewModel> implements C0XIN, InterfaceC1303290juW {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(351));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 277));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAKeyDownComponent";
    }

    public final AbstractC21647719h2 LLFZ() {
        return (AbstractC21647719h2) this.b.getValue();
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((CopyOnWriteArrayList) this.a.getValue()).contains(listener)) {
            ((CopyOnWriteArrayList) this.a.getValue()).add(listener);
        }
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.a.getValue()).remove(listener);
    }

    @Override // X.InterfaceC1303290juW
    public final boolean LJJLIIIJJI(int i, KeyEvent keyEvent, C1303300juX c1303300juX) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (!((AbsActivity) activity).isViewValid()) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.a.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                z = true;
            }
        }
        if (z) {
            return true;
        }
        if (i != 4) {
            if (i != 67) {
                if (i != 24) {
                    if (i != 25) {
                        return false;
                    }
                    if (LLFZ().isCurrentPager("page_record") && LLFZ().ml1(i, keyEvent)) {
                        return true;
                    }
                    if (c1303300juX == null) {
                        return false;
                    }
                    return c1303300juX.LJJLIIIJJI(i, keyEvent, null);
                }
                if (LLFZ().isCurrentPager("page_record") && LLFZ().ml1(i, keyEvent)) {
                    return true;
                }
                if (c1303300juX == null) {
                    return false;
                }
                return c1303300juX.LJJLIIIJJI(i, keyEvent, null);
            }
            if (c1303300juX == null) {
                return false;
            }
            return c1303300juX.LJJLIIIJJI(i, keyEvent, null);
        }
        if (LLFZ().isCurrentPager("page_discover") && LLFZ().ll1("page_discover")) {
            return true;
        }
        if (LLFZ().isCurrentPager("page_profile") && LLFZ().ll1("page_profile")) {
            return true;
        }
        if ((LLFZ().isCurrentPager("page_record") && LLFZ().ml1(i, keyEvent)) || GoldBoosterDowngradeImpl.LIZ().onKeyDown(i, keyEvent)) {
            return true;
        }
        TabRouteConfig tabRouteConfig = new TabRouteConfig("ma_on_key_down", "click_back_button", "MAKeyDownComponent_onKeyDown", 0);
        C21627919dq c21627919dq = MAStateManagerComponent.b;
        FragmentActivity activity2 = getActivity();
        c21627919dq.getClass();
        if (!C21627919dq.LIZ(activity2, tabRouteConfig)) {
            if (c1303300juX == null) {
                return false;
            }
            return c1303300juX.LJJLIIIJJI(i, keyEvent, null);
        }
        return true;
    }
}
