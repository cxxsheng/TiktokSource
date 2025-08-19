package com.bytedance.jedi.ext.adapter.multitype;

import X.C0DW7;
import X.C0DW9;
import X.C0DWA;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderTrashStation;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ViewHolderFactoryManager<VH extends MultiTypeViewHolder<?>> implements ViewHolderFactoryRegistry<VH> {
    public final SparseArray<Function1<ViewGroup, VH>> factories = new SparseArray<>();
    public final List<C0DW7<VH>> holderCreators;
    public final C0DWA optimizer;
    public int typeGenerator;

    public VH initViewHolder(VH holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder;
    }

    public VH tryGetCreatedViewHolder(int i) {
        return null;
    }

    public final C0DWA getOptimizer$ext_adapter_release() {
        return this.optimizer;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "no getter")
    public final boolean getAutoScrollAfterInsert() {
        "no getter".toString();
        throw new IllegalStateException("no getter");
    }

    public ViewHolderFactoryManager() {
        this.typeGenerator = 11513600;
        Function1<ViewGroup, VH> function1 = new Function1<ViewGroup, VH>(this) { // from class: com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager$holderCreators$1
            public final /* synthetic */ ViewHolderFactoryManager<VH> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(ViewGroup viewGroup) {
                ViewGroup parent = viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                return this.this$0.invisibleViewHolder(parent);
            }
        };
        ViewHolderFactoryManager$holderCreators$2 viewHolderFactoryManager$holderCreators$2 = (ViewHolderFactoryManager$holderCreators$2) new Function1<Integer, Boolean>() { // from class: com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager$holderCreators$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                num.intValue();
                return Boolean.TRUE;
            }
        };
        int i = this.typeGenerator;
        this.typeGenerator = i + 1;
        this.holderCreators = CollectionsKt__CollectionsKt.mutableListOf(new C0DW7(function1, viewHolderFactoryManager$holderCreators$2, i, null));
        this.optimizer = new C0DWA();
    }

    public final void setAutoScrollAfterInsert(boolean z) {
        this.optimizer.LIZ = z;
    }

    public VH invisibleViewHolder(final ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new MultiTypeViewHolder<Object>(parent) { // from class: X.0DW8
            @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
            public final void bind(Object item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new View(parent.getContext()));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0DWA c0dwa = this.optimizer;
        c0dwa.getClass();
        C0DW9 c0dw9 = c0dwa.LIZJ;
        c0dw9.getClass();
        c0dw9.c = null;
        recyclerView.removeOnAttachStateChangeListener(c0dw9);
        c0dwa.LIZLLL = null;
    }

    private final Function1<ViewGroup, VH> getFactory(int i) {
        if (this.factories.indexOfKey(i) >= 0) {
            Function1<ViewGroup, VH> function1 = this.factories.get(i);
            Intrinsics.checkNotNullExpressionValue(function1, "factories[viewType]");
            return function1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no factory for viewType ");
        sb.append(i);
        sb.append(" is registered");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0DWA c0dwa = this.optimizer;
        c0dwa.getClass();
        C0DW9 c0dw9 = c0dwa.LIZJ;
        c0dw9.getClass();
        c0dw9.c = recyclerView;
        recyclerView.addOnAttachStateChangeListener(c0dw9);
        c0dwa.LIZLLL = new JediViewHolderTrashStation();
        Iterator<T> it = this.holderCreators.iterator();
        while (it.hasNext()) {
            C0DW7 c0dw7 = (C0DW7) it.next();
            int i = c0dw7.LIZJ;
            Function2<Integer, RecyclerView, Unit> function2 = c0dw7.LIZLLL;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), recyclerView);
            }
        }
    }

    public final int findItemViewType(int i) {
        Object next;
        Iterator<T> it = this.holderCreators.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0DW7) next).LIZIZ.invoke(Integer.valueOf(i)).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0DW7 c0dw7 = (C0DW7) next;
        if (c0dw7 != null) {
            Function function = c0dw7.LIZ;
            int i2 = c0dw7.LIZJ;
            if (this.factories.get(i2) == null) {
                this.factories.put(i2, function);
            }
            return i2;
        }
        "no factory is registered for this item type".toString();
        throw new IllegalArgumentException("no factory is registered for this item type");
    }

    public final VH createViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VH vh = (VH) tryGetCreatedViewHolder(i);
        if (vh == null) {
            VH vhInvoke = getFactory(i).invoke(parent);
            initViewHolder(vhInvoke);
            return vhInvoke;
        }
        return vh;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry
    public ViewHolderFactoryRegistry<VH> register(Function1<? super Integer, Boolean> typeMatcher, Function2<? super Integer, ? super RecyclerView, Unit> function2, Function1<? super ViewGroup, ? extends VH> factory) {
        Intrinsics.checkNotNullParameter(typeMatcher, "typeMatcher");
        Intrinsics.checkNotNullParameter(factory, "factory");
        int size = this.holderCreators.size();
        int i = this.typeGenerator;
        this.typeGenerator = i + 1;
        this.holderCreators.add(size - 1, new C0DW7<>(factory, typeMatcher, i, function2));
        return this;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry
    public ViewHolderFactoryRegistry<VH> register(int i, Function2<? super Integer, ? super RecyclerView, Unit> function2, Function1<? super ViewGroup, ? extends VH> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Function1<ViewGroup, VH> function1 = this.factories.get(i);
        if (function1 == null) {
            this.holderCreators.add(this.holderCreators.size() - 1, new C0DW7<>(factory, (AnonymousClass2) new Function1<Integer, Boolean>() { // from class: com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager.register.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                    num.intValue();
                    return Boolean.TRUE;
                }
            }, i, function2));
            this.factories.put(i, factory);
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("factory's viewType ");
        sb.append(i);
        sb.append(' ');
        sb.append(function1.getClass().getSimpleName());
        sb.append(" is already registered");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void bindViewHolder(VH holder, Object obj, int i, List<Object> list) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (obj == null) {
            return;
        }
        holder.bind(obj, i, list);
    }
}
