package com.ss.android.ugc.tools.repository.internal.downloader;

import X.AbstractC1633080sUR;
import X.C1357650lKC;
import X.C1358060lKr;
import X.C1358260lLB;
import X.C567970M9g;
import X.InterfaceC1357640lKB;
import X.InterfaceC1358270lLC;
import Y.AConsumerS116S0100000_29;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.SettableFuture;
import com.ss.android.ugc.tools.repository.api.DownloadState;
import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import com.ss.android.ugc.tools.repository.internal.downloader.DownloadException;
import com.ss.android.ugc.tools.utils.ComparableThreadPoolExecutor;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public abstract class AbstractCukaieDownloader<KEY, RESULT, INFO> implements InterfaceC1357640lKB<KEY, RESULT, INFO> {
    public final int LIZ;
    public final AbstractC1633080sUR<C1357650lKC<KEY, RESULT>> LIZIZ;
    public final ConcurrentHashMap<String, DownloadTask<KEY, RESULT>> LIZJ;
    public final AtomicInteger LIZLLL;
    public final Lazy LJ;
    public final int LJFF;
    public final Lazy LJI;

    public abstract void LJ(Object obj, C1358060lKr c1358060lKr);

    public void LJI(Object obj, String position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    public abstract String LJII(KEY key);

    public final ComparableThreadPoolExecutor LJFF() {
        return (ComparableThreadPoolExecutor) this.LJI.getValue();
    }

    public final Observable<C1357650lKC<KEY, RESULT>> observeDownloadEvent() {
        Observable<C1357650lKC<KEY, RESULT>> observableHide = this.LIZIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1357640lKB
    public final Pair<DownloadState, Boolean> LIZLLL(KEY key) {
        DownloadTask<KEY, RESULT> downloadTask = this.LIZJ.get(LJII(key));
        DownloadState downloadState = null;
        if (downloadTask == null) {
            return null;
        }
        C1357650lKC<KEY, RESULT> value = downloadTask.f.getValue();
        if (value != null) {
            downloadState = value.LIZ;
        }
        return TuplesKt.to(downloadState, Boolean.valueOf(downloadTask.d));
    }

    public final void addDownloadObserver(InterfaceC1358270lLC<KEY, INFO> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1358260lLB c1358260lLB = (C1358260lLB) this.LJ.getValue();
        c1358260lLB.getClass();
        if (!((ArrayList) c1358260lLB.LIZ).contains(observer)) {
            ((ArrayList) c1358260lLB.LIZ).add(observer);
        }
    }

    public AbstractCukaieDownloader(int i) {
        this.LIZ = i;
        AbstractC1633080sUR<C1357650lKC<KEY, RESULT>> abstractC1633080sUR = (AbstractC1633080sUR<C1357650lKC<KEY, RESULT>>) PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(abstractC1633080sUR, "toSerialized(...)");
        this.LIZIZ = abstractC1633080sUR;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new AtomicInteger(0);
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(779));
        this.LJFF = Math.min((Runtime.getRuntime().availableProcessors() * 2) + 1, i);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((AbstractCukaieDownloader) this, 1282));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.List] */
    @Override // X.InterfaceC1357640lKB
    public final void LIZJ(boolean z) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.LIZJ) {
            if (z) {
                Collection<DownloadTask<KEY, RESULT>> collectionValues = this.LIZJ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (!((DownloadTask) obj).d) {
                        arrayList.add(obj);
                    }
                }
                ?? list = CollectionsKt___CollectionsKt.toList(arrayList);
                objectRef.element = list;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.LIZJ.remove(LJII(((DownloadTask) it.next()).a));
                }
            } else {
                Collection<DownloadTask<KEY, RESULT>> collectionValues2 = this.LIZJ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                objectRef.element = CollectionsKt___CollectionsKt.toList(collectionValues2);
                this.LIZJ.clear();
            }
        }
        for (DownloadTask downloadTask : (Iterable) objectRef.element) {
            downloadTask.f.onNext(new C1357650lKC<>(DownloadState.FAILED, downloadTask.a, null, null));
            downloadTask.f.onComplete();
            Future<?> future = downloadTask.e;
            if (future != null) {
                future.cancel(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0lLA] */
    @Override // X.InterfaceC1357640lKB
    public final BehaviorSubject LIZIZ(Object obj, boolean z) {
        boolean z2;
        T t2;
        C1357650lKC<KEY, RESULT> c1357650lKC;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LJI(obj, "invokeDownload");
        synchronized (this.LIZJ) {
            ConcurrentHashMap<String, DownloadTask<KEY, RESULT>> concurrentHashMap = this.LIZJ;
            String strLJII = LJII(obj);
            Object obj2 = concurrentHashMap.get(strLJII);
            if (obj2 == null) {
                LJI(obj, "createDownloadTask");
                final C1358260lLB c1358260lLB = (C1358260lLB) this.LJ.getValue();
                DownloadTask downloadTask = new DownloadTask(obj, this.LIZLLL.getAndIncrement(), new BiFunction() { // from class: X.0lLA
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object downloadKey, Object obj3) throws Exception {
                        InterfaceC1358270lLC<Object, Object> interfaceC1358270lLC;
                        InterfaceC1358270lLC<Object, Object> interfaceC1358270lLC2;
                        Function1 progressSubject = (Function1) obj3;
                        Intrinsics.checkNotNullParameter(downloadKey, "downloadKey");
                        Intrinsics.checkNotNullParameter(progressSubject, "progressSubject");
                        SettableFuture settableFuture = new SettableFuture();
                        C1358060lKr c1358060lKr = new C1358060lKr(settableFuture, progressSubject);
                        try {
                            AbstractCukaieDownloader<Object, Object, Object> abstractCukaieDownloader = this.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("createDownloadFunction maxThreads:");
                            sb.append(this.LIZ.LJFF().getPoolSize());
                            sb.append(" idleThreads:");
                            sb.append(this.LIZ.LJFF().getPoolSize() - this.LIZ.LJFF().getActiveCount());
                            sb.append(" waitTaskSize:");
                            sb.append(this.LIZ.LJFF().getQueue().size());
                            sb.append('}');
                            abstractCukaieDownloader.LJI(downloadKey, StringBuilderCache.release(sb));
                            this.LIZ.LJ(downloadKey, c1358060lKr);
                            C1357790lKQ c1357790lKQ = (C1357790lKQ) settableFuture.get();
                            Object obj4 = c1357790lKQ.LIZ;
                            RESULT result = c1357790lKQ.LIZIZ;
                            boolean z3 = c1357790lKQ.LIZJ;
                            Object obj5 = c1357790lKQ.LIZLLL;
                            Long l = c1357790lKQ.LJ;
                            Exception exc = c1357790lKQ.LJFF;
                            if (result == 0) {
                                InterfaceC1358270lLC<Object, Object> interfaceC1358270lLC3 = c1358260lLB;
                                if (interfaceC1358270lLC3 != null) {
                                    interfaceC1358270lLC3.LIZJ(obj4, l, exc, obj5);
                                }
                                throw new DownloadException(exc);
                            }
                            if (!z3 && (interfaceC1358270lLC2 = c1358260lLB) != null) {
                                interfaceC1358270lLC2.LIZ(l, obj4, obj5);
                            }
                            return result;
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.t.rep.in.dow.AbstractCukaieDownloader$createDownloadFunction$1", "app1", "java/lang/InterruptedException", ProfileManager.VERSION);
                            throw e;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.rep.in.dow.AbstractCukaieDownloader$createDownloadFunction$1", "app1", "java/lang/Exception", ProfileManager.VERSION);
                            if (!(e2 instanceof DownloadException) && !(e2 instanceof InterruptedException) && (interfaceC1358270lLC = c1358260lLB) != null) {
                                interfaceC1358270lLC.LIZJ(downloadKey, 0L, e2, null);
                            }
                            throw e2;
                        }
                    }
                }, z);
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strLJII, downloadTask);
                DownloadTask downloadTask2 = downloadTask;
                if (objPutIfAbsent != null) {
                    downloadTask2 = objPutIfAbsent;
                }
                z2 = true;
                t2 = downloadTask2;
            } else {
                z2 = false;
                t2 = obj2;
            }
            objectRef.element = t2;
            ((DownloadTask) t2).d = z;
            c1357650lKC = null;
            if ((z2 || ((DownloadTask) objectRef.element).f.getValue() == null) && z) {
                ((DownloadTask) objectRef.element).d = z;
                c1357650lKC = new C1357650lKC<>(DownloadState.PENDING, obj, null, null);
            }
            ((C1358260lLB) this.LJ.getValue()).LIZIZ(this.LIZJ.size(), this.LJFF, obj);
        }
        if (c1357650lKC != null) {
            ((DownloadTask) objectRef.element).f.onNext(c1357650lKC);
        }
        if (z2) {
            DownloadTask downloadTask3 = (DownloadTask) objectRef.element;
            downloadTask3.f.observeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29(this, 193), C567970M9g.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submitDownloadTask maxThreads:");
            sb.append(LJFF().getPoolSize());
            sb.append(" idleThreads:");
            sb.append(LJFF().getPoolSize() - LJFF().getActiveCount());
            sb.append(" waitTaskSize:");
            sb.append(LJFF().getQueue().size());
            sb.append('}');
            LJI(downloadTask3.a, StringBuilderCache.release(sb));
            downloadTask3.e = LJFF().submit(downloadTask3);
        }
        return ((DownloadTask) objectRef.element).f;
    }
}
