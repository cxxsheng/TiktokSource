package com.bytedance.android.livesdk.widgetdescriptor.delegate;

import X.AnonymousClass0639;
import X.C06AF;
import X.C06EK;
import X.C06EX;
import X.C06FI;
import X.C1528505rs;
import X.C1567305y8;
import X.C15874063h;
import X.InterfaceC1631406Kf;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class Portrait3rdDelegate extends ViewLayerDelegate<C1567305y8> implements InterfaceC1631406Kf {

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<C06FI> f6964m = new HashSet<>();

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
        return CollectionsKt__CollectionsJVMKt.listOf(BarrageCleanScreenEvent.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate
    public final void LJIIL() {
        LJIIIIZZ(new C06EK(((MiddlewareBaseLayerContext) LJFF()).getElementList().getRoomPush()));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C06FI> it = this.f6964m.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.f6964m.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        super.onCreate();
        if (C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
            MutableLiveData<AnonymousClass0639> mutableLiveData = ((C15874063h) getViewModel(C15874063h.class)).a;
            ViewProxy viewProxy = LJIIJJI();
            Intrinsics.checkNotNullParameter(viewProxy, "viewProxy");
            mutableLiveData.observe(this, new AObjectS143S0100000_3(viewProxy, 140));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof BarrageCleanScreenEvent) && C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())) {
            Iterator<C06FI> it = this.f6964m.iterator();
            while (it.hasNext()) {
                it.next().onEvent(new ClearScreenEvent(((BarrageCleanScreenEvent) event).isClear()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        C06EX c06exLJII;
        Intrinsics.checkNotNullParameter(element, "element");
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJFF())))) {
            boolean z = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIILIIL(element, ClearScreenConst$AnimType.TRANS, false, AFLambdaS355S0000000_3.get$arr$(594));
        }
        if (Intrinsics.areEqual(element.e, ((MiddlewareBaseLayerContext) LJFF()).getElementList().getGift()) && (c06exLJII = element.LJII()) != null) {
            this.f6964m.add(new C06FI(c06exLJII));
        }
    }
}
