package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.AbstractC21647719h2;
import X.C1303310juY;
import X.InterfaceC1303320juZ;
import X.InterfaceC1303330jua;
import X.InterfaceC1345630l0o;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MAKeyLongPressComponent extends BaseComponent<ViewModel> implements InterfaceC1345630l0o, InterfaceC1303330jua {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(352));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 278));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAKeyLongPressComponent";
    }

    public final AbstractC21647719h2 LLFZ() {
        return (AbstractC21647719h2) this.b.getValue();
    }

    @Override // X.InterfaceC1345630l0o
    public final void registerActivityOnKeyLongPressListener(InterfaceC1303320juZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((CopyOnWriteArrayList) this.a.getValue()).contains(listener)) {
            ((CopyOnWriteArrayList) this.a.getValue()).add(listener);
        }
    }

    @Override // X.InterfaceC1345630l0o
    public final void unRegisterActivityOnKeyLongPressListener(InterfaceC1303320juZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.a.getValue()).remove(listener);
    }

    @Override // X.InterfaceC1303330jua
    public final boolean LL(int i, KeyEvent keyEvent, C1303310juY c1303310juY) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (!((AbsActivity) activity).isViewValid()) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.a.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC1303320juZ) it.next()).onKeyLongPress(i, keyEvent)) {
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
                    if (LLFZ().isCurrentPager("page_record") && LLFZ().nl1(i, keyEvent)) {
                        return true;
                    }
                    if (c1303310juY == null) {
                        return false;
                    }
                    return c1303310juY.LL(i, keyEvent, null);
                }
                if (LLFZ().isCurrentPager("page_record") && LLFZ().nl1(i, keyEvent)) {
                    return true;
                }
                if (c1303310juY == null) {
                    return false;
                }
                return c1303310juY.LL(i, keyEvent, null);
            }
            if (c1303310juY == null) {
                return false;
            }
            return c1303310juY.LL(i, keyEvent, null);
        }
        if (LLFZ().isCurrentPager("page_record") && LLFZ().nl1(i, keyEvent)) {
            return true;
        }
        if (c1303310juY == null) {
            return false;
        }
        return c1303310juY.LL(i, keyEvent, null);
    }
}
