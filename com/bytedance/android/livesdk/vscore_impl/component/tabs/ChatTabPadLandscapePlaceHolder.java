package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C06KF;
import X.C07JV;
import X.C1634230sWI;
import X.C1674306aI;
import X.C1699506eM;
import X.InterfaceC1162704Zy;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ChatTabPadLandscapePlaceHolder extends LiveTetris implements C06KF {
    public final Map<Long, C1674306aI> o = new HashMap();
    public C1674306aI p;
    public ViewGroup q;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1162704Zy<C06KF> interfaceC1162704ZyLJIILIIL;
        ALogger.i("ChatTabPadLandscapePlaceHolder", "onDestroy");
        super.onDestroy();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), null);
        if (c07jvLJIJI != null && (interfaceC1162704ZyLJIILIIL = c07jvLJIJI.LJIILIIL()) != null) {
            interfaceC1162704ZyLJIILIIL.setValue(null);
        }
    }

    @Override // X.C06KF
    public final void reset() {
        C1674306aI c1674306aI = this.p;
        if (c1674306aI == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore ");
        sb.append(c1674306aI.LIZIZ);
        ALogger.i("ChatTabPadLandscapePlaceHolder", StringBuilderCache.release(sb));
        UIUtils.detachFromParent(c1674306aI.LIZJ);
        ViewGroup viewGroup = c1674306aI.LIZLLL;
        if (viewGroup != null) {
            viewGroup.addView(c1674306aI.LIZJ);
        }
        Function1<Boolean, Unit> function1 = c1674306aI.LJ;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        this.p = null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        Observable<AbstractC1443570nYm<Long>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        ALogger.i("ChatTabPadLandscapePlaceHolder", "onViewCreated");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), null);
        if (c07jvLJIJI != null) {
            InterfaceC1162704Zy<C06KF> interfaceC1162704ZyLJIILIIL = c07jvLJIJI.LJIILIIL();
            if (interfaceC1162704ZyLJIILIIL != null) {
                interfaceC1162704ZyLJIILIIL.setValue(this);
            }
            InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII = c07jvLJIJI.LJII();
            if (interfaceC1162704ZyLJII != null && (observableOnValueChanged2 = interfaceC1162704ZyLJII.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue2.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 891), 577));
            }
            InterfaceC1162704Zy<Long> interfaceC1162704ZyLJIILLIIL = c07jvLJIJI.LJIILLIIL();
            if (interfaceC1162704ZyLJIILLIIL != null && (observableOnValueChanged = interfaceC1162704ZyLJIILLIIL.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 892), 577));
            }
        }
    }

    public final void LJJJIL() {
        Long lValueOf;
        if (!OrientationUtils.LJIIL()) {
            return;
        }
        ViewGroup viewGroup = null;
        if (OrientationUtils.LJIIL() && (lValueOf = Long.valueOf(MultiTabType.PUBLIC_INTERACT_TAB.getTabId())) != null) {
            C1674306aI c1674306aI = (C1674306aI) ((HashMap) this.o).get(Long.valueOf(lValueOf.longValue()));
            if (c1674306aI != null && !Intrinsics.areEqual(this.p, c1674306aI) && OrientationUtils.LJIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mount ");
                sb.append(c1674306aI.LIZIZ);
                ALogger.i("ChatTabPadLandscapePlaceHolder", StringBuilderCache.release(sb));
                if (this.p != null) {
                    reset();
                }
                UIUtils.detachFromParent(c1674306aI.LIZJ);
                ViewGroup viewGroup2 = this.q;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
                } else {
                    viewGroup = viewGroup2;
                }
                viewGroup.addView(c1674306aI.LIZJ);
                Function1<Boolean, Unit> function1 = c1674306aI.LJ;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                this.p = c1674306aI;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(inflater.LIZIZ());
        this.q = frameLayout;
        return frameLayout;
    }

    @Override // X.C06KF
    public final void LJIIJJI(long j, String title, View tabView, Function1<? super Boolean, Unit> function1) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabView, "tabView");
        ViewParent parent = tabView.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        C1674306aI c1674306aI = new C1674306aI(j, title, tabView, viewGroup, function1);
        ((HashMap) this.o).put(Long.valueOf(j), c1674306aI);
        LJJJIL();
    }
}
