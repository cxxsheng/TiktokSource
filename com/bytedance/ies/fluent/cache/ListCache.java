package com.bytedance.ies.fluent.cache;

import X.AbstractC2180521AFj;
import X.C1AFZ;
import X.C2180501AFh;
import X.C2180511AFi;
import X.C2180591AFq;
import X.InterfaceC2180461AFd;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent.cache.ListCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ListCache<V> implements InterfaceC2180461AFd<V> {
    public Object LIZ;
    public List<V> LIZIZ;
    public final Handler LIZJ;
    public CacheConfig<V> LIZLLL;
    public final PublishSubject<Pair<AbstractC2180521AFj, C2180501AFh<V>>> LJ;
    public final PublishSubject<AbstractC2180521AFj> LJFF;
    public final PublishSubject<Pair<AbstractC2180521AFj, Throwable>> LJI;
    public final PublishSubject<Integer> LJII;

    public ListCache() {
        throw null;
    }

    @Override // X.InterfaceC2180461AFd
    public final Observable LIZLLL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2180441AFb
    public final List<V> get() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2180461AFd
    public final Object getExtra() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2180441AFb
    public final int size() {
        return this.LIZIZ.size();
    }

    @Override // X.InterfaceC2180461AFd
    public final void LJFF(C2180591AFq c2180591AFq) {
        this.LIZ = c2180591AFq;
    }

    @Override // X.InterfaceC2180441AFb
    public final int indexOf(V v) {
        return this.LIZIZ.indexOf(v);
    }

    @Override // X.InterfaceC2180461AFd
    public final C1AFZ<V> LJ(final AbstractC2180521AFj cacheOperateSource) {
        Intrinsics.checkNotNullParameter(cacheOperateSource, "cacheOperateSource");
        return new C2180511AFi(new Function4<List<? extends C2180501AFh<V>>, List<? extends Function0<? extends Unit>>, List<? extends Function0<? extends Unit>>, Boolean, Boolean>() { // from class: com.bytedance.ies.fluent.cache.ListCache$beginTransaction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(Object obj, List<? extends Function0<? extends Unit>> list, List<? extends Function0<? extends Unit>> list2, Boolean bool) {
                List events = (List) obj;
                List<? extends Function0<? extends Unit>> callbacks = list;
                List<? extends Function0<? extends Unit>> errors = list2;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(events, "events");
                Intrinsics.checkNotNullParameter(callbacks, "callbacks");
                Intrinsics.checkNotNullParameter(errors, "errors");
                AbstractC2180521AFj abstractC2180521AFj = cacheOperateSource;
                abstractC2180521AFj.LIZJ = zBooleanValue;
                return Boolean.valueOf(this.LIZJ(abstractC2180521AFj, events, callbacks, errors));
            }
        });
    }

    public final void LJII(C2180501AFh<V> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        if (i == -1) {
            if (event.LIZLLL.size() == 1) {
                int iIndexOf = this.LIZIZ.indexOf(event.LIZLLL.get(0));
                event.LIZIZ = iIndexOf;
                this.LIZIZ.remove(iIndexOf);
                return;
            }
            this.LIZIZ.removeAll(event.LIZLLL);
            return;
        }
        event.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ.subList(i, event.LJ + i));
        ListIterator<V> listIterator = this.LIZIZ.listIterator(event.LIZIZ);
        for (int i2 = 0; i2 < event.LJ; i2++) {
            listIterator.next();
            listIterator.remove();
        }
    }

    public ListCache(int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Handler transmitHandler;
        ArrayList arrayList = new ArrayList();
        this.LIZ = null;
        this.LIZIZ = arrayList;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        if (Build.VERSION.SDK_INT >= 29) {
            transmitHandler = AsyncStackHandler.createAsync(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            Intrinsics.checkNotNullExpressionValue(transmitHandler, "createAsync(looper)");
        } else {
            try {
                Object objNewInstance = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, null, Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "Handler::class.java\n    …tance(looper, null, true)");
                transmitHandler = (Handler) objNewInstance;
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.flu.ca.ListCache$Companion", "createAsync", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "ListCache$Companion_createAsync");
            } catch (InstantiationException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.flu.ca.ListCache$Companion", "createAsync", "java/lang/InstantiationException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "ListCache$Companion_createAsync");
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.flu.ca.ListCache$Companion", "createAsync", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "ListCache$Companion_createAsync");
            } catch (InvocationTargetException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.flu.ca.ListCache$Companion", "createAsync", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "ListCache$Companion_createAsync");
            }
        }
        this.LIZJ = transmitHandler;
        PublishSubject<Pair<AbstractC2180521AFj, C2180501AFh<V>>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LJ = publishSubjectCreate;
        PublishSubject<AbstractC2180521AFj> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create()");
        this.LJFF = publishSubjectCreate2;
        PublishSubject<Pair<AbstractC2180521AFj, Throwable>> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create()");
        this.LJI = publishSubjectCreate3;
        PublishSubject<Integer> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create()");
        this.LJII = publishSubjectCreate4;
    }

    public final void LJI(C2180501AFh<V> event, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        int size = event.LIZIZ;
        if (size < 0) {
            size += this.LIZIZ.size() + 1;
        }
        CacheConfig<V> cacheConfig = this.LIZLLL;
        if (cacheConfig == null) {
            this.LIZIZ.addAll(size, items);
            return;
        }
        List<V> list = this.LIZIZ;
        Intrinsics.checkNotNull(cacheConfig);
        list.addAll(size, cacheConfig.LIZIZ.invoke(this.LIZIZ, Integer.valueOf(size), items));
    }

    public final void LJIIIIZZ(C2180501AFh<V> event, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        event.LIZLLL = new ArrayList(this.LIZIZ);
        if (event.LJI) {
            Iterator<V> it = this.LIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                if (items.contains(it.next())) {
                    this.LJII.onNext(Integer.valueOf(i));
                }
                i = i2;
            }
        }
        this.LIZIZ.clear();
        if (!items.isEmpty()) {
            this.LIZIZ.addAll(items);
        }
    }

    public final void LJIIIZ(C2180501AFh<V> event, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(items, "items");
        int i = event.LIZIZ;
        if (i == -1) {
            for (Object obj : items) {
                int iIndexOf = this.LIZIZ.indexOf(obj);
                if (iIndexOf != -1) {
                    this.LIZIZ.set(iIndexOf, obj);
                    this.LJII.onNext(Integer.valueOf(iIndexOf));
                    event.LIZIZ = iIndexOf;
                }
            }
            return;
        }
        ListIterator<V> listIterator = this.LIZIZ.listIterator(i);
        event.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ.subList(i, event.LJ + i));
        for (int i2 = 0; i2 < event.LJ; i2++) {
            listIterator.next();
            listIterator.set(items.get(i2));
            this.LJII.onNext(Integer.valueOf(i2 + i));
        }
    }

    public final boolean LIZ(List<? extends C2180501AFh<V>> events, AbstractC2180521AFj cacheOperateSource) {
        CacheConfig<V> cacheConfig;
        List<? extends V> listInvoke;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(cacheOperateSource, "cacheOperateSource");
        List<V> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ);
        C2180501AFh<V> c2180501AFh = null;
        try {
            for (C2180501AFh<V> c2180501AFh2 : events) {
                try {
                    try {
                        int i = c2180501AFh2.LIZ;
                        if ((i != 1 && i != 3) || (cacheConfig = this.LIZLLL) == null || (listInvoke = cacheConfig.LIZ.invoke(Integer.valueOf(i), c2180501AFh2.LIZJ)) == null) {
                            listInvoke = c2180501AFh2.LIZJ;
                        }
                        c2180501AFh2.LIZJ = listInvoke;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            List<V> list = this.LIZIZ;
                                            int i2 = c2180501AFh2.LIZIZ;
                                            List<V> listSubList = list.subList(i2, c2180501AFh2.LJ + i2);
                                            List list2 = CollectionsKt___CollectionsKt.toList(listSubList);
                                            listSubList.clear();
                                            this.LIZIZ.addAll(c2180501AFh2.LJFF, list2);
                                            cacheOperateSource.getClass();
                                        }
                                    } else {
                                        LJIIIZ(c2180501AFh2, listInvoke);
                                        cacheOperateSource.getClass();
                                    }
                                } else {
                                    LJIIIIZZ(c2180501AFh2, listInvoke);
                                    cacheOperateSource.getClass();
                                }
                            } else {
                                LJII(c2180501AFh2);
                                cacheOperateSource.getClass();
                            }
                        } else {
                            LJI(c2180501AFh2, listInvoke);
                            cacheOperateSource.getClass();
                        }
                        c2180501AFh = c2180501AFh2;
                    } catch (Exception e) {
                        e = e;
                        c2180501AFh = c2180501AFh2;
                        CatcherTrace.reportThrowable(e, "c.b.ie.flu.ca.ListCache", "commit$fluent_release", "java/lang/Exception", ProfileManager.VERSION);
                        this.LJI.onNext(new Pair<>(cacheOperateSource, new CacheChangeException(e, c2180501AFh)));
                        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                        this.LIZIZ = mutableList;
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            Iterator<T> it = events.iterator();
            while (it.hasNext()) {
                this.LJ.onNext(new Pair<>(cacheOperateSource, (C2180501AFh) it.next()));
            }
            return true;
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final boolean LIZJ(final AbstractC2180521AFj cacheOperateSource, final List events, final List callbacks, final List errors) {
        final Function2<? super List<? extends C2180501AFh<V>>, Object, Boolean> function2;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(cacheOperateSource, "cacheOperateSource");
        CacheConfig<V> cacheConfig = this.LIZLLL;
        if (cacheConfig == null) {
            function2 = null;
        } else {
            function2 = cacheConfig.LIZJ;
        }
        if (function2 != null && !function2.invoke(events, cacheOperateSource.LIZ).booleanValue()) {
            return false;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return LIZIZ(function2, events, cacheOperateSource, callbacks, errors);
        }
        return AsyncStackHandler.postAtFrontOfQueue(this.LIZJ, new Runnable() { // from class: X.1AFX
            @Override // java.lang.Runnable
            public final void run() {
                ListCache this$0 = this.a;
                Function2 function22 = function2;
                List events2 = events;
                AbstractC2180521AFj cacheOperateSource2 = cacheOperateSource;
                List<? extends Function0<Unit>> callbacks2 = callbacks;
                List<? extends Function0<Unit>> errors2 = errors;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(events2, "$events");
                Intrinsics.checkNotNullParameter(cacheOperateSource2, "$cacheOperateSource");
                Intrinsics.checkNotNullParameter(callbacks2, "$callbacks");
                Intrinsics.checkNotNullParameter(errors2, "$errors");
                this$0.LIZIZ(function22, events2, cacheOperateSource2, callbacks2, errors2);
            }
        });
    }

    public final boolean LIZIZ(Function2<? super List<? extends C2180501AFh<V>>, Object, Boolean> function2, List<? extends C2180501AFh<V>> list, AbstractC2180521AFj abstractC2180521AFj, List<? extends Function0<Unit>> list2, List<? extends Function0<Unit>> list3) {
        if (function2 != null && !function2.invoke(list, abstractC2180521AFj.LIZ).booleanValue()) {
            return false;
        }
        boolean zLIZ = LIZ(list, abstractC2180521AFj);
        if (zLIZ) {
            this.LJFF.onNext(abstractC2180521AFj);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        } else {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
        }
        return zLIZ;
    }
}
