package com.bytedance.ies.ezlist.adapter.multi;

import X.C033M;
import X.C033N;
import X.C0M50;
import X.C0X20;
import X.C566850M4y;
import X.C566860M4z;
import X.C606402Hz;
import X.C850910XJm;
import X.InterfaceC850920XJn;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePoll;
import com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePollWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public abstract class EzMultiTypeAdapter extends RecyclerView.Adapter<EzViewHolder<Object>> {
    public final HolderTypePollWrapper a = new HolderTypePollWrapper();

    public abstract Object getItem(int i);

    public final HolderTypePollWrapper getTypePool() {
        return this.a;
    }

    public final /* synthetic */ <T> EzMultiTypeAdapter register(Class<? extends EzViewHolder<T>>[] holderTypeList, C033M<T> matcher) {
        Intrinsics.checkNotNullParameter(holderTypeList, "holderTypeList");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        HolderTypePollWrapper typePool = getTypePool();
        for (final Class<? extends EzViewHolder<T>> cls : (Class[]) Arrays.copyOf(holderTypeList, holderTypeList.length)) {
            Intrinsics.needClassReification();
            C0X20<T> c0x20 = new C0X20<T>(cls) { // from class: X.0XJo
                @Override // X.C0X20
                public final boolean match(Object obj) {
                    throw null;
                }
            };
            HolderTypePoll realPool = typePool.getRealPool();
            Intrinsics.reifiedOperationMarker(4, "T");
            realPool.register(Object.class, cls, c0x20);
        }
        return this;
    }

    public final /* synthetic */ <T> EzMultiTypeAdapter register(KClass<? extends EzViewHolder<T>>[] holderTypeList, C033N<T> matcher) {
        Intrinsics.checkNotNullParameter(holderTypeList, "holderTypeList");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        HolderTypePollWrapper typePool = getTypePool();
        ArrayList arrayList = new ArrayList(holderTypeList.length);
        for (KClass<? extends EzViewHolder<T>> kClass : holderTypeList) {
            arrayList.add(JvmClassMappingKt.getJavaClass((KClass) kClass));
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        for (final Class<? extends EzViewHolder<T>> cls : (Class[]) Arrays.copyOf(clsArr, clsArr.length)) {
            Intrinsics.needClassReification();
            C0X20<T> c0x20 = new C0X20<T>(cls) { // from class: X.0XJp
                @Override // X.C0X20
                public final boolean match(Object obj) {
                    throw null;
                }
            };
            HolderTypePoll realPool = typePool.getRealPool();
            Intrinsics.reifiedOperationMarker(4, "T");
            realPool.register(Object.class, cls, c0x20);
        }
        return this;
    }

    public final /* synthetic */ <T, P1> EzMultiTypeAdapter register(KClass<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HolderTypePollWrapper typePool = getTypePool();
        Class<? extends EzViewHolder<T>> javaClass = JvmClassMappingKt.getJavaClass((KClass) holderType);
        HolderTypePoll realPool = typePool.getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, javaClass, new C566850M4y(p1));
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(EzViewHolder<Object> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.onFailedToRecycleView();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(EzViewHolder<Object> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onViewAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(EzViewHolder<Object> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onViewDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(EzViewHolder<Object> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onViewRecycled();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        r4 = ((java.util.ArrayList) r7.LIZ).iterator();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
    
        if (r4.hasNext() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        r2 = (X.C850910XJm) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        if (r2.LIZ.isAssignableFrom(r6.getClass()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r2.LIZJ.match(r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        return -1;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getItemViewType(int r9) {
        /*
            r8 = this;
            com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePollWrapper r1 = r8.a
            java.lang.Object r6 = r8.getItem(r9)
            r1.getClass()
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePoll r7 = r1.LIZ
            r7.getClass()
            java.util.List<X.0XJm> r0 = r7.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L1c:
            boolean r0 = r4.hasNext()
            r5 = -1
            if (r0 == 0) goto L3f
            java.lang.Object r2 = r4.next()
            X.0XJm r2 = (X.C850910XJm) r2
            java.lang.Class<?> r1 = r2.LIZ
            java.lang.Class r0 = r6.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6c
            X.0X20<java.lang.Object> r0 = r2.LIZJ
            boolean r0 = r0.match(r6)
            if (r0 == 0) goto L6c
            if (r3 != r5) goto L70
        L3f:
            java.util.List<X.0XJm> r0 = r7.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L48:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r2 = r4.next()
            X.0XJm r2 = (X.C850910XJm) r2
            java.lang.Class<?> r1 = r2.LIZ
            java.lang.Class r0 = r6.getClass()
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 == 0) goto L69
            X.0X20<java.lang.Object> r0 = r2.LIZJ
            boolean r0 = r0.match(r6)
            if (r0 == 0) goto L69
            return r3
        L69:
            int r3 = r3 + 1
            goto L48
        L6c:
            int r3 = r3 + 1
            goto L1c
        L6f:
            return r5
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter.getItemViewType(int):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(EzViewHolder<Object> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(getItem(i), i, null);
    }

    public final /* synthetic */ <T> EzMultiTypeAdapter register(KClass<? extends EzViewHolder<T>> holderType, C0X20<T> c0x20) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        HolderTypePollWrapper typePool = getTypePool();
        Class<? extends EzViewHolder<T>> javaClass = JvmClassMappingKt.getJavaClass((KClass) holderType);
        HolderTypePoll realPool = typePool.getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, javaClass, c0x20);
        return this;
    }

    public final /* synthetic */ <T> EzMultiTypeAdapter register(Class<? extends EzViewHolder<T>> holderType, C0X20<T> c0x20) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        HolderTypePoll realPool = getTypePool().getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, holderType, c0x20);
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EzViewHolder<Object> onCreateViewHolder(ViewGroup parent, int i) {
        Class<?>[] clsArr;
        EzViewHolder<?> ezViewHolder;
        InterfaceC850920XJn interfaceC850920XJn;
        InterfaceC850920XJn interfaceC850920XJn2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C850910XJm c850910XJm = (C850910XJm) ((ArrayList) this.a.LIZ.LIZ).get(i);
        C0X20<Object> c0x20 = c850910XJm.LIZJ;
        boolean z = c0x20 instanceof InterfaceC850920XJn;
        Object[] objArrValues = null;
        if (z && (interfaceC850920XJn2 = (InterfaceC850920XJn) c0x20) != null) {
            interfaceC850920XJn2.types();
            clsArr = C606402Hz.LIZ;
        } else {
            clsArr = null;
        }
        if (z && (interfaceC850920XJn = (InterfaceC850920XJn) c0x20) != null) {
            objArrValues = interfaceC850920XJn.values();
        }
        if (z && clsArr != null && clsArr.length != 0 && objArrValues != null && objArrValues.length != 0) {
            EzViewHolder<?> ezViewHolderNewInstance = c850910XJm.LIZIZ.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)).newInstance(Arrays.copyOf(objArrValues, objArrValues.length));
            Intrinsics.checkNotNull(ezViewHolderNewInstance, "null cannot be cast to non-null type com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder<T of com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePoll.getHolder>");
            ezViewHolder = ezViewHolderNewInstance;
        } else {
            EzViewHolder<?> ezViewHolderNewInstance2 = c850910XJm.LIZIZ.newInstance();
            Intrinsics.checkNotNull(ezViewHolderNewInstance2, "null cannot be cast to non-null type com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder<T of com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePoll.getHolder>");
            ezViewHolder = ezViewHolderNewInstance2;
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ezViewHolder.onCreateView(context, parent);
        return ezViewHolder;
    }

    public final /* synthetic */ <T, P1> EzMultiTypeAdapter register(Class<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HolderTypePoll realPool = getTypePool().getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, holderType, new C566850M4y(p1));
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((EzViewHolder<Object>) viewHolder, i, (List<Object>) list);
    }

    public void onBindViewHolder(EzViewHolder<Object> holder, int i, List<Object> payloads) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        try {
            holder.onBind(getItem(i), i, payloads);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ezl.ada.mul11.ezm", "obivhol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "viewholder bind error, cur pos " + i + ", size: " + getItemCount());
        }
    }

    public final /* synthetic */ <T, P1, P2> EzMultiTypeAdapter register(Class<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1, Pair<? extends KProperty1<T, ? extends P2>, ? extends P2> p2) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        HolderTypePoll realPool = getTypePool().getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, holderType, new C566860M4z(p1, p2));
        return this;
    }

    public final /* synthetic */ <T, P1, P2> EzMultiTypeAdapter register(KClass<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1, Pair<? extends KProperty1<T, ? extends P2>, ? extends P2> p2) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        HolderTypePollWrapper typePool = getTypePool();
        Class<? extends EzViewHolder<T>> javaClass = JvmClassMappingKt.getJavaClass((KClass) holderType);
        HolderTypePoll realPool = typePool.getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, javaClass, new C566860M4z(p1, p2));
        return this;
    }

    public final /* synthetic */ <T, P1, P2, P3> EzMultiTypeAdapter register(Class<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1, Pair<? extends KProperty1<T, ? extends P2>, ? extends P2> p2, Pair<? extends KProperty1<T, ? extends P3>, ? extends P3> p3) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        HolderTypePoll realPool = getTypePool().getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, holderType, new C0M50(p1, p2, p3));
        return this;
    }

    public final /* synthetic */ <T, P1, P2, P3> EzMultiTypeAdapter register(KClass<? extends EzViewHolder<T>> holderType, Pair<? extends KProperty1<T, ? extends P1>, ? extends P1> p1, Pair<? extends KProperty1<T, ? extends P2>, ? extends P2> p2, Pair<? extends KProperty1<T, ? extends P3>, ? extends P3> p3) {
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        HolderTypePollWrapper typePool = getTypePool();
        Class<? extends EzViewHolder<T>> javaClass = JvmClassMappingKt.getJavaClass((KClass) holderType);
        HolderTypePoll realPool = typePool.getRealPool();
        Intrinsics.reifiedOperationMarker(4, "T");
        realPool.register(Object.class, javaClass, new C0M50(p1, p2, p3));
        return this;
    }
}
