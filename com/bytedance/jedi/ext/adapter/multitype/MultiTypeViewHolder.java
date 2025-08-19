package com.bytedance.jedi.ext.adapter.multitype;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class MultiTypeViewHolder<ITEM> extends RecyclerView.ViewHolder {
    public final Lazy itemViewMap$delegate;
    public ITEM latestItemInternal;
    public int latestItemPositionInternal;

    public void attachToWindow() {
    }

    public abstract void bind(ITEM item, int i);

    public void detachFromWindow() {
    }

    public final int getItemPosition() {
        return this.latestItemPositionInternal;
    }

    public final int getLatestItemPositionInternal$ext_adapter_release() {
        return this.latestItemPositionInternal;
    }

    public final ITEM getItem() {
        ITEM item = this.latestItemInternal;
        Intrinsics.checkNotNull(item);
        return item;
    }

    public final SparseArray<View> getItemViewMap$ext_adapter_release() {
        return (SparseArray) this.itemViewMap$delegate.getValue();
    }

    public final void setLatestItemPositionInternal$ext_adapter_release(int i) {
        this.latestItemPositionInternal = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTypeViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.itemViewMap$delegate = LazyKt__LazyJVMKt.lazy((MultiTypeViewHolder$itemViewMap$2) new Function0<SparseArray<View>>() { // from class: com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder$itemViewMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SparseArray<View> invoke() {
                return new SparseArray<>();
            }
        });
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.0D61
            public final /* synthetic */ MultiTypeViewHolder<ITEM> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.attachToWindow();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.detachFromWindow();
            }
        });
    }

    public void bind(ITEM item, int i, List<Object> list) {
        this.latestItemPositionInternal = i;
        this.latestItemInternal = item;
        bind(item, i);
    }
}
