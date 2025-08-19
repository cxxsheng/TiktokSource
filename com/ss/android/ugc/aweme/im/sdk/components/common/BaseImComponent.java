package com.ss.android.ugc.aweme.im.sdk.components.common;

import X.AbstractC1719810ukK;
import X.AbstractC1719820ukL;
import X.C1831510xeU;
import X.InterfaceC1716320ueh;
import X.InterfaceC1719060uj7;
import X.InterfaceC1719380ujd;
import X.InterfaceC1719840ukN;
import X.InterfaceC1719850ukO;
import X.InterfaceC530230Kk6;
import X.InterfaceC540810L2u;
import X.InterfaceC540820L2v;
import X.InterfaceC566740M4n;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BaseImComponent extends AbstractC1719810ukK {
    public BaseImComponent c;
    public BaseImComponent d;
    public MarkReadComponent e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(267));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(630));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(631));

    public abstract void LJIILL();

    @Override // X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public FragmentActivity getActivity() {
        BaseImComponent baseImComponent = this.d;
        Intrinsics.checkNotNull(baseImComponent);
        return baseImComponent.getActivity();
    }

    public LifecycleOwner getLifeCycleOwner() {
        BaseImComponent baseImComponent = this.d;
        if (baseImComponent != null) {
            return baseImComponent.getLifeCycleOwner();
        }
        return null;
    }

    @Override // X.InterfaceC566740M4n
    public Lifecycle getLifecycleCompat() {
        BaseImComponent baseImComponent = this.d;
        Intrinsics.checkNotNull(baseImComponent);
        return baseImComponent.getLifecycleCompat();
    }

    @Override // X.AbstractC1719810ukK
    public void onPause() {
        super.onPause();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IMLog.i("BaseImComponent", simpleName);
    }

    @Override // X.AbstractC1719810ukK
    public void onResume() {
        super.onResume();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IMLog.i("BaseImComponent", simpleName);
    }

    @Override // X.AbstractC1719810ukK
    public final void onStart() {
        super.onStart();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IMLog.i("BaseImComponent", simpleName);
    }

    @Override // X.AbstractC1719810ukK
    public void onCreate() {
        super.onCreate();
        LJIILL();
        String strLJIIZILJ = LJIIZILJ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIIZILJ);
        sb.append(getClass().getSimpleName());
        IMLog.i("BaseImComponent", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1719810ukK
    public void onDestroy() {
        super.onDestroy();
        HashMap<String, Disposable> sReqMap = C1831510xeU.LIZ;
        Intrinsics.checkNotNullExpressionValue(sReqMap, "sReqMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Disposable> entry : sReqMap.entrySet()) {
            if (((ConcurrentHashMap) this.a.getValue()).contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IMLog.i("BaseImComponent", simpleName);
    }

    public <V extends View> V LJIILIIL(int i) {
        BaseImComponent baseImComponent = this.d;
        if (baseImComponent != null) {
            return (V) baseImComponent.LJIILIIL(i);
        }
        return null;
    }

    public static String LJIIZILJ(BaseImComponent baseImComponent) {
        if (baseImComponent != null && baseImComponent.c != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("- ");
            sb.append(LJIIZILJ(baseImComponent.c));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final <T extends BaseImComponent> T LJIILJJIL(Class<T> clazz) {
        ConcurrentHashMap concurrentHashMap;
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t3 = (T) this.d;
        if (t3 != null && Intrinsics.areEqual(clazz, t3.getClass())) {
            return t3;
        }
        BaseImComponent baseImComponent = this.d;
        if (baseImComponent != null && (concurrentHashMap = (ConcurrentHashMap) baseImComponent.f.getValue()) != null && (t2 = (T) concurrentHashMap.get(clazz)) != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getComponentByClass(");
        sb.append(clazz.getSimpleName());
        sb.append(") is Null!!!, is that right?");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return null;
    }

    public void LJIILLIIL(BaseImComponent parent) {
        Lifecycle lifecycleCompat;
        MarkReadComponent markReadComponent;
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = parent;
        BaseImComponent baseImComponent = parent.d;
        this.d = baseImComponent;
        if (baseImComponent != null && (concurrentHashMap = (ConcurrentHashMap) baseImComponent.f.getValue()) != null) {
            concurrentHashMap.put(getClass(), this);
        }
        BaseImComponent baseImComponent2 = this.d;
        if (baseImComponent2 != null && (markReadComponent = baseImComponent2.e) != null && (this instanceof InterfaceC1716320ueh)) {
            ((List) markReadComponent.h.getValue()).add(this);
        }
        BaseImComponent baseImComponent3 = this.d;
        if (baseImComponent3 != null && (lifecycleCompat = baseImComponent3.getLifecycleCompat()) != null) {
            lifecycleCompat.addObserver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(BaseImComponent child) {
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.checkNotNullParameter(child, "child");
        Class<?> cls = getClass();
        BaseImComponent baseImComponent = this.d;
        if (baseImComponent != null && (concurrentHashMap = (ConcurrentHashMap) baseImComponent.f.getValue()) != null && concurrentHashMap.contains(cls)) {
            return;
        }
        ((List) this.b.getValue()).add(child);
        InterfaceC566740M4n interfaceC566740M4n = this.d;
        if (interfaceC566740M4n != null) {
            boolean z = interfaceC566740M4n instanceof InterfaceC530230Kk6;
            if (z && (child instanceof InterfaceC1719380ujd)) {
                ((InterfaceC1719380ujd) child).LIZ(((InterfaceC530230Kk6) interfaceC566740M4n).getSessionInfo());
            }
            if ((interfaceC566740M4n instanceof InterfaceC1719060uj7) && (child instanceof InterfaceC1719380ujd)) {
                ((InterfaceC1719380ujd) child).LIZ(((InterfaceC1719060uj7) interfaceC566740M4n).getSessionInfo());
            }
            if ((interfaceC566740M4n instanceof InterfaceC540820L2v) && (child instanceof AbstractC1719820ukL)) {
                ((InterfaceC540820L2v) interfaceC566740M4n).getActivity();
                ((AbstractC1719820ukL) child).LIZ();
            }
            if ((interfaceC566740M4n instanceof InterfaceC540810L2u) && (child instanceof InterfaceC1719840ukN)) {
                ((InterfaceC540810L2u) interfaceC566740M4n).getFragment();
                ((InterfaceC1719840ukN) child).LIZ();
            }
            if (z && (child instanceof InterfaceC1719850ukO)) {
                ((InterfaceC530230Kk6) interfaceC566740M4n).ey0().add(child);
            }
        }
        if (child instanceof MarkReadComponent) {
            this.e = (MarkReadComponent) child;
        }
        child.LJIILLIIL(this);
    }
}
