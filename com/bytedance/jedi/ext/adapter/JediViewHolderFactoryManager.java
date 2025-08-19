package com.bytedance.jedi.ext.adapter;

import X.C0D51;
import X.C0D52;
import X.C0DWA;
import X.C0DWD;
import X.C0DWX;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyManager;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyProvider;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderTrashStation;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.Widget;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediViewHolderFactoryManager<VH extends JediViewHolder> extends ViewHolderFactoryManager<VH> {
    public final LifecycleOwner owner;
    public final JediViewHolderProxyProvider proxyProvider;

    public final JediViewHolderProxyProvider getProxyProvider$ext_adapter_release() {
        return this.proxyProvider;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager
    public /* bridge */ /* synthetic */ MultiTypeViewHolder initViewHolder(MultiTypeViewHolder multiTypeViewHolder) {
        JediViewHolder jediViewHolder = (JediViewHolder) multiTypeViewHolder;
        initViewHolder((JediViewHolderFactoryManager<VH>) jediViewHolder);
        return jediViewHolder;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager
    public VH invisibleViewHolder(final ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new JediSimpleViewHolder<Object>(parent) { // from class: X.05PJ
            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new View(parent.getContext()));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    public JediViewHolderFactoryManager(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
        this.proxyProvider = new JediViewHolderProxyProvider(createProxyManager(owner));
    }

    public VH initViewHolder(VH holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.initViewHolder((JediViewHolderFactoryManager<VH>) holder);
        VH vh = holder;
        vh.setParent$ext_adapter_release(this.owner);
        vh.setProvider$ext_adapter_release(this.proxyProvider);
        vh.prepare$ext_adapter_release();
        return vh;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager
    public VH tryGetCreatedViewHolder(int i) {
        JediViewHolderTrashStation jediViewHolderTrashStation = getOptimizer$ext_adapter_release().LIZLLL;
        RecyclerView.ViewHolder viewHolder = null;
        if (jediViewHolderTrashStation == null) {
            return null;
        }
        List list = (List) ((SparseArray) jediViewHolderTrashStation.LIZ.getValue()).get(i);
        if (list != null && (!list.isEmpty())) {
            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) list.remove(list.size() - 1);
            if (viewHolder2 instanceof Object) {
                viewHolder = viewHolder2;
            }
        }
        return (VH) viewHolder;
    }

    private final JediViewHolderProxyManager createProxyManager(LifecycleOwner lifecycleOwner) {
        C0D52 c0d52LIZ;
        if (lifecycleOwner instanceof Fragment) {
            Fragment fragment = (Fragment) lifecycleOwner;
            JediViewHolderProxyManager.LJ.getClass();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            C0D52.g.getClass();
            C0D52 c0d52LIZ2 = C0D51.LIZ(null, fragment);
            Lifecycle lifecycle = c0d52LIZ2.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "proxyHost.lifecycle");
            return C0DWD.LIZ(lifecycle, c0d52LIZ2);
        }
        if (lifecycleOwner instanceof FragmentActivity) {
            FragmentActivity activity = (FragmentActivity) lifecycleOwner;
            JediViewHolderProxyManager.LJ.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C0D52.g.getClass();
            C0D52 c0d52LIZ3 = C0D51.LIZ(activity, null);
            Lifecycle lifecycle2 = c0d52LIZ3.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "proxyHost.lifecycle");
            return C0DWD.LIZ(lifecycle2, c0d52LIZ3);
        }
        if (lifecycleOwner instanceof Widget) {
            Widget widget = (Widget) lifecycleOwner;
            JediViewHolderProxyManager.LJ.getClass();
            Intrinsics.checkNotNullParameter(widget, "widget");
            Lifecycle lifecycle3 = widget.getLifecycle();
            C0D52.g.getClass();
            Object host = widget.getHost();
            if (host instanceof Fragment) {
                c0d52LIZ = C0D51.LIZ(null, (Fragment) host);
            } else if (host instanceof FragmentActivity) {
                c0d52LIZ = C0D51.LIZ((FragmentActivity) host, null);
            } else {
                throw new IllegalStateException();
            }
            return C0DWD.LIZ(lifecycle3, c0d52LIZ);
        }
        if (lifecycleOwner instanceof JediViewHolder) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JediViewHolder:");
            sb.append(this.owner);
            sb.append(" is not support for now");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("owner:");
        sb2.append(this.owner);
        sb2.append(" is not in support list ([FragmentActivity, Fragment, Widget])");
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public final void onViewRecycled(VH holder) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        RecyclerView recyclerView;
        int iLIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0DWA optimizer$ext_adapter_release = getOptimizer$ext_adapter_release();
        optimizer$ext_adapter_release.getClass();
        JediViewHolderTrashStation jediViewHolderTrashStation = optimizer$ext_adapter_release.LIZLLL;
        if (jediViewHolderTrashStation != null && (recyclerView = optimizer$ext_adapter_release.LIZJ.c) != null) {
            int itemViewType = holder.getItemViewType();
            if (optimizer$ext_adapter_release.LJ) {
                iLIZ = C0DWX.LIZ(recyclerView, itemViewType);
            } else if (optimizer$ext_adapter_release.LJFF == null) {
                try {
                    iLIZ = C0DWX.LIZ(recyclerView, itemViewType);
                    optimizer$ext_adapter_release.LJ = true;
                } catch (IllegalAccessError e) {
                    CatcherTrace.reportThrowable(e, "c.b.jed.ext2.ada.in.JediAdapterOptimizer", "ovrec7", "java/lang/IllegalAccessError", ProfileManager.VERSION);
                    iLIZ = optimizer$ext_adapter_release.LIZ(recyclerView, itemViewType);
                }
            } else {
                iLIZ = optimizer$ext_adapter_release.LIZ(recyclerView, itemViewType);
            }
            int recycledViewCount = recyclerView.getRecycledViewPool().getRecycledViewCount(itemViewType);
            if (iLIZ != -1 && iLIZ <= recycledViewCount) {
                int itemViewType2 = holder.getItemViewType();
                List arrayList = (List) ((SparseArray) jediViewHolderTrashStation.LIZ.getValue()).get(itemViewType2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ((SparseArray) jediViewHolderTrashStation.LIZ.getValue()).put(itemViewType2, arrayList);
                }
                arrayList.add(holder);
                Method method = optimizer$ext_adapter_release.LJFF;
                if (method == null) {
                    holder.resetInternal();
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, holder, new Object[0]);
                }
            }
        }
    }
}
