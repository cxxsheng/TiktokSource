package com.bytedance.jedi.ext.adapter;

import X.C0DWA;
import X.C0DWB;
import X.C0DWC;
import X.C318450CTo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxy;
import com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class JediListUpdateCallback<T extends RecyclerView.Adapter<?> & GenericViewHolderFactoryManagerOwner<?, ? extends JediViewHolderFactoryManager<?>>> implements ListUpdateCallback {

    /* JADX INFO: Incorrect field signature: TT; */
    public final RecyclerView.Adapter adapter;
    public final Function1<Integer, Integer> positionMapper;

    private final C0DWA getOptimizer() {
        return ((GenericViewHolderFactoryManagerOwner) this.adapter).getManager().getOptimizer$ext_adapter_release();
    }

    private final C0DWC getManager() {
        return ((JediViewHolderFactoryManager) ((GenericViewHolderFactoryManagerOwner) this.adapter).getManager()).getProxyProvider$ext_adapter_release().LIZJ;
    }

    private final C0DWB getProxyWidgetStore() {
        return ((JediViewHolderFactoryManager) ((GenericViewHolderFactoryManagerOwner) this.adapter).getManager()).getProxyProvider$ext_adapter_release().LIZLLL;
    }

    /* renamed from: com.bytedance.jedi.ext.adapter.JediListUpdateCallback$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<Integer, Integer> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return Integer.valueOf(num.intValue());
        }
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Lkotlin/jvm/functions/Function1<-Ljava/lang/Integer;Ljava/lang/Integer;>;)V */
    public JediListUpdateCallback(RecyclerView.Adapter adapter, Function1 positionMapper) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(positionMapper, "positionMapper");
        this.adapter = adapter;
        this.positionMapper = positionMapper;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int i, int i2) {
        ArrayList arrayList = (ArrayList) getManager().LIZ;
        if (i < arrayList.size() && i2 < arrayList.size()) {
            boolean zBooleanValue = ((Boolean) arrayList.get(i)).booleanValue();
            arrayList.set(i, arrayList.get(i2));
            arrayList.set(i2, Boolean.valueOf(zBooleanValue));
        }
        ArrayList arrayList2 = (ArrayList) getProxyWidgetStore().LIZIZ;
        if (i < arrayList2.size() && i2 < arrayList2.size()) {
            Object obj = arrayList2.get(i);
            arrayList2.set(i, arrayList2.get(i2));
            arrayList2.set(i2, obj);
        }
        this.adapter.notifyItemMoved(this.positionMapper.invoke(Integer.valueOf(i)).intValue(), this.positionMapper.invoke(Integer.valueOf(i2)).intValue());
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int i, int i2) {
        JediViewHolderProxy jediViewHolderProxy;
        if (i2 == 0) {
            return;
        }
        C0DWC manager = getManager();
        if (i == 0 && i2 >= ((ArrayList) manager.LIZ).size()) {
            if (((ArrayList) manager.LIZ).size() != 0) {
                ((ArrayList) manager.LIZ).clear();
            }
            getProxyWidgetStore().LIZ();
            this.adapter.notifyDataSetChanged();
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (i < ((ArrayList) manager.LIZ).size()) {
                ((ArrayList) manager.LIZ).remove(i);
            }
            C0DWB proxyWidgetStore = getProxyWidgetStore();
            if (i < ((ArrayList) proxyWidgetStore.LIZIZ).size() && (jediViewHolderProxy = (JediViewHolderProxy) ((ArrayList) proxyWidgetStore.LIZIZ).remove(i)) != null) {
                proxyWidgetStore.LIZ.LIZ(jediViewHolderProxy);
            }
        }
        this.adapter.notifyItemRangeRemoved(this.positionMapper.invoke(Integer.valueOf(i)).intValue(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int i, int i2) {
        RecyclerView recyclerView;
        int i3;
        RecyclerView recyclerView2;
        if (i2 == 0) {
            return;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i + i4;
            getManager().LIZ(i5, false);
            getProxyWidgetStore().LIZIZ(i5, null);
        }
        C0DWA optimizer = getOptimizer();
        if (optimizer.LIZ && (recyclerView2 = optimizer.LIZJ.c) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                optimizer.LIZIZ = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                optimizer.LIZIZ = staggeredGridLayoutManager.findFirstVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()])[0];
            }
        }
        int iIntValue = this.positionMapper.invoke(Integer.valueOf(i)).intValue();
        this.adapter.notifyItemRangeInserted(iIntValue, i2);
        C0DWA optimizer2 = getOptimizer();
        if (optimizer2.LIZ && (recyclerView = optimizer2.LIZJ.c) != null && (i3 = optimizer2.LIZIZ) != -241 && i3 >= iIntValue) {
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof LinearLayoutManager) {
                layoutManager2.scrollToPosition(optimizer2.LIZIZ);
            } else {
                if (!(layoutManager2 instanceof StaggeredGridLayoutManager)) {
                    return;
                }
                layoutManager2.scrollToPosition(optimizer2.LIZIZ);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int i, int i2, Object obj) {
        this.adapter.notifyItemRangeChanged(this.positionMapper.invoke(Integer.valueOf(i)).intValue(), i2, TuplesKt.to(obj, C318450CTo.LIZ));
    }
}
