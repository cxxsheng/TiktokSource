package com.ss.android.ugc.aweme.hubble.dynamic.doublelist;

import X.C1230220i0f;
import X.C1231720i35;
import X.C1231730i36;
import X.C1B63;
import X.InterfaceC1231300i2P;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes43.dex */
public final class ListEventManager extends RecyclerView.OnScrollListener {
    public final LynxHubbleDoubleList a;
    public final InterfaceC1231300i2P b;
    public final EventEmitter c;

    public final LynxDetailEvent LLJJIJIL(String str, Map<String, ? extends Object> map) {
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), str);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
            }
        }
        return lynxDetailEvent;
    }

    public ListEventManager(LynxHubbleDoubleList list, InterfaceC1231300i2P composer) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(composer, "composer");
        this.a = list;
        this.b = composer;
        this.c = list.getLynxContext().getEventEmitter();
        C1B63 c1b63 = composer.getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.addOnScrollListener(this);
        }
        composer.WE0(Reflection.getOrCreateKotlinClass(C1230220i0f.class), composer.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS931S0100000_47(this, 76));
        composer.WE0(Reflection.getOrCreateKotlinClass(C1231720i35.class), composer.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS931S0100000_47(this, 77));
        composer.WE0(Reflection.getOrCreateKotlinClass(C1231730i36.class), composer.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS931S0100000_47(this, 78));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 == 0) {
            return;
        }
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        long j = 0;
        if (System.currentTimeMillis() - j > j) {
            this.c.sendCustomEvent(LLJJIJIL("scroll", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scrollTop", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(iComputeVerticalScrollOffset)))))));
        }
        if (iComputeVerticalScrollOffset == 0) {
            this.c.sendCustomEvent(LLJJIJIL("scrolltoupper", null));
        }
    }
}
