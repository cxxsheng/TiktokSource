package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.C060N;
import X.C06AF;
import X.C06EX;
import X.C06FI;
import X.C1528505rs;
import X.C1567305y8;
import X.C1612306Cw;
import X.C1614606Dt;
import X.InterfaceC1631406Kf;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait4thDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<C06FI> f6965m = new HashSet<>();

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C060N.class, BarrageCleanScreenEvent.class});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C060N) {
            Iterator<C06FI> it = this.f6965m.iterator();
            while (it.hasNext()) {
                it.next().onEvent(new ClearScreenEvent(((C060N) event).LIZ));
            }
        } else if ((event instanceof BarrageCleanScreenEvent) && C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
            Iterator<C06FI> it2 = this.f6965m.iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(new ClearScreenEvent(((BarrageCleanScreenEvent) event).isClear()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        C06EX c06exLJII;
        Intrinsics.checkNotNullParameter(element, "element");
        String[] value = C1614606Dt.LIZ.getValue();
        if ((value == null || !ArraysKt___ArraysKt.contains(value, element.e.getTag())) && (c06exLJII = element.LJII()) != null) {
            this.f6965m.add(new C06FI(c06exLJII));
        }
        ElementType elementType = element.e;
        if (!Intrinsics.areEqual(elementType, C1612306Cw.LJIIJJI) && !Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getFullVideoButton())) {
            if (Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getRoomNotify())) {
                if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                    boolean z = ClearScreenUtils.LIZ;
                    ClearScreenUtils.LJIIJJI(3, element.e);
                    ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(596));
                    return;
                }
                return;
            }
            if ((Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getCeremonyPrizeNoticeWidget()) || Intrinsics.areEqual(elementType, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getLynxAlphaPlayer())) && CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
                boolean z2 = ClearScreenUtils.LIZ;
                ClearScreenUtils.LJIIJJI(3, element.e);
                ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(597));
                return;
            }
            return;
        }
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z3 = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIIJJI(3, element.e);
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.ALPHA, true, AFLambdaS355S0000000_3.get$arr$(595));
        }
    }
}
