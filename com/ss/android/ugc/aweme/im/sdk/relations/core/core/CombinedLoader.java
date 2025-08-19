package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.AbstractC1845140y0T;
import X.C0FQF;
import X.C1845160y0V;
import X.C1845170y0W;
import X.C1849720y7r;
import X.C789360Ur5;
import Y.AConsumerS106S0100000_19;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.setting.SettingNewUserRelationLoadFix;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS60S0210000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class CombinedLoader<R> extends AbstractC1845140y0T<R> {
    public static final /* synthetic */ int LJIILIIL = 0;
    public LoaderProvider<R> LIZIZ;
    public Function0<Boolean> LIZJ;
    public Function1<? super C1845160y0V<R>, Boolean> LJ;
    public Function1<? super C1845170y0W<R>, ? extends List<R>> LJFF;
    public volatile boolean LJII;
    public final TransmitHandler LJIIIIZZ;
    public int LJIIIZ;
    public final ConcurrentHashMap<Loader<?, ?>, List<R>> LJIIJ;
    public final ConcurrentHashMap<Loader<?, ?>, String> LJIIJJI;
    public C0FQF LJIIL;
    public String LIZLLL = "";
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(654));

    public final void LJIIIZ() {
        if (LJI()) {
            LJIIIIZZ(true);
        }
    }

    public final boolean LJ() {
        Function0<Boolean> function0 = this.LIZJ;
        if (function0 != null) {
            return function0.invoke().booleanValue();
        }
        return true;
    }

    public final boolean LJI() {
        LoaderProvider<R> loaderProvider;
        List mutableList;
        if (this.LJII || (loaderProvider = this.LIZIZ) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) loaderProvider.LIZIZ())) == null || mutableList.isEmpty() || this.LIZ == null) {
            return false;
        }
        return true;
    }

    public CombinedLoader() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CombinedLoader_<init>_mainHandler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIIZ = UserPublishActiveness.INVALID_VALUE;
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = new ConcurrentHashMap<>();
    }

    @Override // X.AbstractC1845140y0T
    public final boolean LIZ() {
        LoaderProvider<R> loaderProvider;
        if (((Boolean) SettingNewUserRelationLoadFix.LIZ.getValue()).booleanValue()) {
            if (LJ() && (loaderProvider = this.LIZIZ) != null && loaderProvider.LIZJ() != null) {
                return true;
            }
            return false;
        }
        LoaderProvider<R> loaderProvider2 = this.LIZIZ;
        if (loaderProvider2 != null && loaderProvider2.LIZJ() != null) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        List<Loader<?, R>> listLIZIZ;
        if (LJI()) {
            if (Intrinsics.areEqual(this.LIZLLL, "jsb_get_relation")) {
                this.LJII = true;
                ((CompositeDisposable) this.LJI.getValue()).clear();
                LoaderProvider<R> loaderProvider = this.LIZIZ;
                if (loaderProvider != null && (listLIZIZ = loaderProvider.LIZIZ()) != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        final Loader<?, ?> loader = (Loader) it.next();
                        this.LJIIJJI.put(loader, "");
                        ((CompositeDisposable) this.LJI.getValue()).add(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1
                            public final /* synthetic */ boolean LIZIZ = false;

                            /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
                            
                                r8.LIZ.getClass();
                             */
                            /* JADX WARN: Type inference failed for: r0v22, types: [T, java.util.List] */
                            @Override // io.reactivex.ObservableOnSubscribe
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void subscribe(io.reactivex.ObservableEmitter<java.util.List<java.lang.Object>> r9) {
                                /*
                                    r8 = this;
                                    java.lang.String r0 = "emitter"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r0 = r8.LIZ
                                    boolean r0 = r0.LJ()
                                    if (r0 != 0) goto L16
                                    java.util.ArrayList r0 = new java.util.ArrayList
                                    r0.<init>()
                                    r9.onNext(r0)
                                    return
                                L16:
                                    boolean r0 = r8.LIZIZ
                                    r2 = 1
                                    if (r0 != 0) goto L2d
                                    com.ss.android.ugc.aweme.im.selectpanel.Loader<?, java.lang.Object> r1 = r3
                                    r1.getClass()
                                    kotlin.Lazy r0 = r1.LJFF
                                    java.lang.Object r0 = r0.getValue()
                                    io.reactivex.disposables.CompositeDisposable r0 = (io.reactivex.disposables.CompositeDisposable) r0
                                    r0.clear()
                                    r1.LJII = r2
                                L2d:
                                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                                    r5.<init>()
                                    com.ss.android.ugc.aweme.im.selectpanel.Loader<?, java.lang.Object> r4 = r3
                                    r1 = 0
                                    r7 = 0
                                L36:
                                    boolean r0 = r8.LIZIZ
                                    if (r0 == 0) goto L98
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$1 r0 = new com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$1
                                    r0.<init>(r4)
                                L3f:
                                    java.lang.Object r2 = r0.invoke()
                                    java.util.List r2 = (java.util.List) r2
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r0 = r8.LIZ
                                    X.0y0V r1 = new X.0y0V
                                    r1.<init>(r5, r2, r4)
                                    kotlin.jvm.functions.Function1<? super X.0y0V<R>, java.lang.Boolean> r0 = r0.LJ
                                    if (r0 == 0) goto Laa
                                    java.lang.Object r0 = r0.invoke(r1)
                                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                                    boolean r0 = r0.booleanValue()
                                    if (r0 == 0) goto Laa
                                    boolean r0 = r8.LIZIZ
                                    if (r0 != 0) goto L90
                                    if (r7 != 0) goto L90
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r0 = r8.LIZ
                                    r0.getClass()
                                    kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                                    r6.<init>()
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r1 = r8.LIZ
                                    X.0y0W r0 = new X.0y0W
                                    r0.<init>(r5)
                                    java.util.List r0 = r1.LIZLLL(r0)
                                    r6.element = r0
                                    int r1 = r0.size()
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r3 = r8.LIZ
                                    int r0 = r3.LJIIIZ
                                    if (r1 < r0) goto L90
                                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r3.LJIIIIZZ
                                    X.0y0X r1 = new X.0y0X
                                    boolean r0 = r8.LIZIZ
                                    r1.<init>()
                                    r2.post(r1)
                                    r7 = 1
                                L90:
                                    com.ss.android.ugc.aweme.im.selectpanel.Loader<?, java.lang.Object> r0 = r3
                                    boolean r0 = r0.LJII
                                    if (r0 == 0) goto Laf
                                    r1 = r4
                                    goto L36
                                L98:
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
                                    if (r0 == 0) goto La4
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$2 r0 = new com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$2
                                    r0.<init>(r4)
                                    goto L3f
                                La4:
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$3 r0 = new com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1$loadMethod$3
                                    r0.<init>(r4)
                                    goto L3f
                                Laa:
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r0 = r8.LIZ
                                    r0.getClass()
                                Laf:
                                    com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader<java.lang.Object> r1 = r8.LIZ
                                    X.0y0W r0 = new X.0y0W
                                    r0.<init>(r5)
                                    java.util.List r0 = r1.LIZLLL(r0)
                                    r9.onNext(r0)
                                    r9.onComplete()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternalOpt$1$disposable$1.subscribe(io.reactivex.ObservableEmitter):void");
                            }
                        }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS60S0210000_36((CombinedLoader) this, (CombinedLoader<Object>) loader, (Loader<?, Object>) false, true), 164), new AConsumerS106S0100000_19((Function1) new ALambdaS60S0210000_36((CombinedLoader) this, (CombinedLoader<Object>) loader, (Loader<?, Object>) false, true), 164)));
                    }
                    return;
                }
                return;
            }
            LJIIIIZZ(false);
        }
    }

    public final List<R> LIZLLL(C1845170y0W<R> c1845170y0W) {
        List<R> listInvoke;
        Function1<? super C1845170y0W<R>, ? extends List<R>> function1 = this.LJFF;
        if (function1 == null || (listInvoke = function1.invoke(c1845170y0W)) == null) {
            return C789360Ur5.LIZ(c1845170y0W.LIZ);
        }
        return listInvoke;
    }

    public final void LJIIIIZZ(final boolean z) {
        this.LJII = true;
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe(this) { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader$loadInternal$disposable$1
            public final /* synthetic */ CombinedLoader<R> LIZ;

            {
                this.LIZ = this;
            }

            /* JADX WARN: Type inference failed for: r0v26, types: [T, java.util.List] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<R>> emitter) {
                Function0 combinedLoader$loadInternal$disposable$1$loadMethod$3;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (!this.LIZ.LJ()) {
                    emitter.onNext(new ArrayList());
                    return;
                }
                if (!z) {
                    LoaderProvider<R> loaderProvider = this.LIZ.LIZIZ;
                    Intrinsics.checkNotNull(loaderProvider);
                    for (Loader loader : loaderProvider.LIZIZ()) {
                        loader.getClass();
                        ((CompositeDisposable) loader.LJFF.getValue()).clear();
                        loader.LJII = true;
                    }
                }
                C0FQF c0fqf = this.LIZ.LJIIL;
                if (c0fqf != null) {
                    c0fqf.LIZ();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Loader loader2 = null;
                boolean z2 = false;
                while (true) {
                    LoaderProvider<R> loaderProvider2 = this.LIZ.LIZIZ;
                    Intrinsics.checkNotNull(loaderProvider2);
                    Loader loaderLIZJ = loaderProvider2.LIZJ();
                    if (loaderLIZJ == null) {
                        break;
                    }
                    if (loader2 == null && z) {
                        combinedLoader$loadInternal$disposable$1$loadMethod$3 = new CombinedLoader$loadInternal$disposable$1$loadMethod$1(loaderLIZJ);
                    } else if (Intrinsics.areEqual(loaderLIZJ, loader2)) {
                        combinedLoader$loadInternal$disposable$1$loadMethod$3 = new CombinedLoader$loadInternal$disposable$1$loadMethod$2(loaderLIZJ);
                    } else {
                        combinedLoader$loadInternal$disposable$1$loadMethod$3 = new CombinedLoader$loadInternal$disposable$1$loadMethod$3(loaderLIZJ);
                    }
                    List list = (List) combinedLoader$loadInternal$disposable$1$loadMethod$3.invoke();
                    C1849720y7r c1849720y7r = C1849720y7r.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CombinedLoader: ");
                    sb.append(loaderLIZJ);
                    c1849720y7r.LIZ(StringBuilderCache.release(sb), list);
                    CombinedLoader<R> combinedLoader = this.LIZ;
                    C1845160y0V c1845160y0V = new C1845160y0V(linkedHashMap, list, loaderLIZJ);
                    Function1<? super C1845160y0V<R>, Boolean> function1 = combinedLoader.LJ;
                    if (function1 == 0 || !function1.invoke(c1845160y0V).booleanValue()) {
                        break;
                    }
                    if (!z && !z2) {
                        this.LIZ.getClass();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? r0 = (T) this.LIZ.LIZLLL(new C1845170y0W(linkedHashMap));
                        objectRef.element = r0;
                        int size = r0.size();
                        CombinedLoader<R> combinedLoader2 = this.LIZ;
                        if (size >= combinedLoader2.LJIIIZ) {
                            C0FQF c0fqf2 = combinedLoader2.LJIIL;
                            if (c0fqf2 != null) {
                                c0fqf2.LJ = System.currentTimeMillis();
                            }
                            final CombinedLoader<R> combinedLoader3 = this.LIZ;
                            TransmitHandler transmitHandler = combinedLoader3.LJIIIIZZ;
                            final boolean z3 = z;
                            transmitHandler.post(new Runnable() { // from class: X.0y0Y
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    combinedLoader3.LIZIZ((List) objectRef.element, z3);
                                }
                            });
                            z2 = true;
                        }
                    }
                    loader2 = loaderLIZJ;
                }
                this.LIZ.getClass();
                List listLIZLLL = this.LIZ.LIZLLL(new C1845170y0W(linkedHashMap));
                C0FQF c0fqf3 = this.LIZ.LJIIL;
                if (c0fqf3 != null) {
                    c0fqf3.LIZIZ(listLIZLLL.size());
                }
                emitter.onNext(listLIZLLL);
                emitter.onComplete();
            }
        }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS104S0110000_36((CombinedLoader) this, z, true), 164), new AConsumerS106S0100000_19((Function1) new ALambdaS104S0110000_36((CombinedLoader) this, z, true), 164));
        ((CompositeDisposable) this.LJI.getValue()).clear();
        ((CompositeDisposable) this.LJI.getValue()).add(disposableSubscribe);
    }

    public final void LJFF(boolean z) {
        List<Loader<?, R>> listLIZIZ;
        Set<Map.Entry<Loader<?, ?>, String>> setEntrySet = this.LJIIJJI.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        String str = ProfileManager.VERSION;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), "0")) {
                str = "0";
            } else {
                CharSequence charSequence = (CharSequence) entry.getValue();
                if (charSequence == null || charSequence.length() == 0) {
                    str = "";
                }
            }
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            this.LJII = false;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LoaderProvider<R> loaderProvider = this.LIZIZ;
            if (loaderProvider != null && (listLIZIZ = loaderProvider.LIZIZ()) != null) {
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    List<R> list = this.LJIIJ.get(it2.next());
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<R of com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader>");
                    arrayList2.addAll(list);
                }
            }
            arrayList.addAll(new LinkedHashSet(arrayList2));
            LIZIZ(arrayList, z);
            return;
        }
        if (Intrinsics.areEqual(str, "0")) {
            this.LJII = false;
            LIZJ(new Throwable(), z);
        }
    }
}
