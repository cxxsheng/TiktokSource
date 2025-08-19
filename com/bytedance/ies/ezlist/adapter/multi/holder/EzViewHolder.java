package com.bytedance.ies.ezlist.adapter.multi.holder;

import X.C09BE;
import X.C0X2O;
import X.C850960XJr;
import X.C850970XJs;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class EzViewHolder<T> extends RecyclerView.ViewHolder implements ViewModelStoreOwner {
    public static final C850970XJs Companion = new Object() { // from class: X.0XJs
    };
    public static final Field itemViewField;
    public EzListAdapter<Object, T> adapter;
    public ViewModelStore ezViewModelStore;
    public C850960XJr lifecycleManager;
    public LifecycleOwner parent;

    public abstract View createView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void onCreate() {
    }

    public boolean onFailedToRecycleView() {
        return false;
    }

    public void onPageSelected(int i) {
    }

    public void onPageUnSelected(int i) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void onViewRecycled() {
    }

    public final LifecycleOwner getParent() {
        return this.parent;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.ezViewModelStore;
    }

    public void onDestroy() {
        getViewModelStore().clear();
    }

    public void onViewDetachedFromWindow() {
        C850960XJr c850960XJr = this.lifecycleManager;
        if (c850960XJr != null) {
            c850960XJr.LIZ();
        }
    }

    public final EzListAdapter<Object, T> getAdapter() {
        EzListAdapter<Object, T> ezListAdapter = this.adapter;
        if (ezListAdapter != null) {
            return ezListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XJs] */
    static {
        Field declaredField = RecyclerView.ViewHolder.class.getDeclaredField("itemView");
        declaredField.setAccessible(true);
        itemViewField = declaredField;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EzViewHolder() {
        this((View) C0X2O.LIZ.getValue());
        Lazy lazy = C0X2O.LIZ;
    }

    public void onViewAttachedToWindow() {
        C850960XJr c850960XJr = this.lifecycleManager;
        if (c850960XJr != null) {
            c850960XJr.c = true;
            int i = C09BE.LIZ[c850960XJr.getLifecycleRegistry().getCurrentState().ordinal()];
            if (i != 2) {
                if (i == 3) {
                    c850960XJr.LIZIZ();
                }
            } else {
                if (c850960XJr.c) {
                    c850960XJr.a.onStart();
                    c850960XJr.getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
                }
                c850960XJr.LIZIZ();
            }
        }
    }

    public final void setParent(LifecycleOwner lifecycleOwner) {
        this.parent = lifecycleOwner;
    }

    public final void setAdapter(EzListAdapter<Object, T> ezListAdapter) {
        Intrinsics.checkNotNullParameter(ezListAdapter, "<set-?>");
        this.adapter = ezListAdapter;
    }

    public EzViewHolder(View view) {
        super(view);
        this.ezViewModelStore = new ViewModelStore();
    }

    public final void setParent$ezlist_release(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            this.parent = lifecycleOwner;
            this.lifecycleManager = new C850960XJr(this, lifecycleOwner);
        }
    }

    public final void onCreateView(Context context, ViewGroup parent) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewCreateView = createView(context, layoutInflaterFrom, parent);
        itemViewField.set(this, viewCreateView);
        onViewCreated(viewCreateView);
    }

    public void onBind(T t2, int i, List<? extends Object> list) {
        C850960XJr c850960XJr = this.lifecycleManager;
        if (c850960XJr != null) {
            c850960XJr.b.getLifecycle().removeObserver(c850960XJr);
            c850960XJr.LIZ();
            c850960XJr.c = true;
            c850960XJr.b.getLifecycle().addObserver(c850960XJr);
        }
    }
}
