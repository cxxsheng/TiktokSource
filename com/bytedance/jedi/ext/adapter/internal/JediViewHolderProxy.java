package com.bytedance.jedi.ext.adapter.internal;

import X.C0DWI;
import X.InterfaceC323140Cer;
import androidx.lifecycle.JediViewHolderProxyViewModelStore;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediViewHolderProxy implements C0DWI, InterfaceC323140Cer, ByteXGenericLifecycleObserver {
    public JediViewHolder b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean a = true;
    public final Lazy<JediViewHolderProxyViewModelStore> d = LazyKt__LazyJVMKt.lazy((JediViewHolderProxy$realStore$1) new Function0<JediViewHolderProxyViewModelStore>() { // from class: com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxy$realStore$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JediViewHolderProxyViewModelStore invoke() {
            return new JediViewHolderProxyViewModelStore();
        }
    });
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new Function0<LifecycleRegistry>() { // from class: com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxy$lifecycleRegistry$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LifecycleRegistry invoke() {
            return new LifecycleRegistry(this.this$0);
        }
    });

    @Override // com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC323140Cer
    public final boolean oO0() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    public final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.g.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        if (this.c) {
            return null;
        }
        return this.b;
    }

    @Override // X.C0DWI
    public final JediViewHolderProxyViewModelStore getStore() {
        return this.d.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.e = false;
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (!this.c && this.b != null) {
            this.a = true;
            if (this.f) {
                getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (!this.c && this.b != null) {
            this.a = true;
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        if (this.d.isInitialized()) {
            JediViewHolderProxyViewModelStore store = getStore();
            Collection collectionValues = ((HashMap) store.LIZ.getValue()).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "viewModels.values");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((ViewModel) it.next()).onCleared();
            }
            ((HashMap) store.LIZ.getValue()).clear();
        }
        this.e = true;
    }

    public final String toString() {
        String hexString;
        StringBuilder sb = new StringBuilder("Proxy@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("(holder@");
        JediViewHolder jediViewHolder = this.b;
        if (jediViewHolder != null) {
            hexString = Integer.toHexString(jediViewHolder.hashCode());
        } else {
            hexString = null;
        }
        sb.append(hexString);
        sb.append(",detached:");
        sb.append(this.c);
        sb.append(",state:");
        sb.append(getLifecycleRegistry().getCurrentState());
        sb.append(')');
        return sb.toString();
    }

    public final void LIZ(JediViewHolderProxyManager manager, JediViewHolder jediViewHolder) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (jediViewHolder != null) {
            this.b = jediViewHolder;
            jediViewHolder.setCurrentProxy$ext_adapter_release(this);
            this.c = false;
            manager.getClass();
            if (manager.LIZLLL.add(this)) {
                manager.LIZ.addObserver(this);
                return;
            }
            return;
        }
        this.b = null;
    }
}
