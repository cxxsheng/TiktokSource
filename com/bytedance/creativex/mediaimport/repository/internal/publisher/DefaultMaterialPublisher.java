package com.bytedance.creativex.mediaimport.repository.internal.publisher;

import X.AbstractC1633080sUR;
import X.C0M8V;
import X.C0M8W;
import X.C0M9L;
import X.C0M9T;
import X.C0M9W;
import X.InterfaceC567540M7p;
import X.InterfaceC568000M9j;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.PublisherResult;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S0200100_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class DefaultMaterialPublisher<DATA, REGROUP_PARAM> implements C0M8V<DATA, REGROUP_PARAM> {
    public final Function0<C0M8W<DATA, REGROUP_PARAM>> LIZ;
    public final C0M9W LIZIZ;
    public final CompositeDisposable LIZJ;
    public C0M8W<DATA, REGROUP_PARAM> LIZLLL;
    public C0M8W<DATA, REGROUP_PARAM> LJ;
    public C0M9T<DATA, REGROUP_PARAM> LJFF;
    public final BehaviorSubject<PublisherResult<DATA>> LJI;
    public final AbstractC1633080sUR<PublisherResult<DATA>> LJII;
    public final List<InterfaceC568000M9j> LJIIIIZZ;
    public final AtomicBoolean LJIIIZ;
    public final AtomicBoolean LJIIJ;
    public final AtomicBoolean LJIIJJI;
    public final AtomicBoolean LJIIL;

    public C0M8W<DATA, REGROUP_PARAM> LJ() {
        return new OuterGroupByIterator();
    }

    public final C0M8W<DATA, REGROUP_PARAM> LJI() {
        C0M8W<DATA, REGROUP_PARAM> c0m8w = this.LIZLLL;
        if (c0m8w != null) {
            return c0m8w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actualIterator");
        return null;
    }

    public final void LJII() {
        if (!this.LJIIL.compareAndSet(false, true)) {
            return;
        }
        LIZIZ();
    }

    @Override // X.C0M8V
    public final Observable<PublisherResult<DATA>> LIZ() {
        if (this.LJIIIZ.compareAndSet(false, true)) {
            LJII();
        }
        Observable<PublisherResult<DATA>> observableHide = this.LJII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public C0M9T<DATA, REGROUP_PARAM> LIZLLL() {
        final C0M8W<DATA, REGROUP_PARAM> c0m8wLJI = LJI();
        final C0M9W indexer = this.LIZIZ;
        Intrinsics.checkNotNullParameter(c0m8wLJI, "<this>");
        Intrinsics.checkNotNullParameter(indexer, "indexer");
        return new C0M9T<DATA, REGROUP_PARAM>(c0m8wLJI, indexer) { // from class: X.0M9P
            public final C0M9W LIZ;
            public final C0M8W<DATA, REGROUP_PARAM> LIZIZ;

            @Override // X.C0M9U
            public final boolean hasNext() {
                return this.LIZIZ.hasNext();
            }

            @Override // X.C0M9U
            public final Single<List<DATA>> next() {
                return C0M9S.LIZ(this);
            }

            @Override // X.C0M9U
            public final Single<Pair<List<DATA>, Unit>> LIZ() {
                if (this.LIZIZ.LIZJ().isCacheIdle()) {
                    return this.LIZIZ.nextWithExtra(LivePhotoEditExperiments.DEFAULT);
                }
                return this.LIZIZ.nextWithExtra(this.LIZ.nextIndex());
            }

            @Override // X.C0M9T
            public final Single<? extends List<DATA>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                return this.LIZIZ.LIZIZ(materialList);
            }

            {
                Intrinsics.checkNotNullParameter(indexer, "indexer");
                Intrinsics.checkNotNullParameter(c0m8wLJI, "delegate");
                this.LIZ = indexer;
                this.LIZIZ = c0m8wLJI;
            }
        };
    }

    public final void LIZIZ() {
        LIZJ(false);
        C0M9T<DATA, REGROUP_PARAM> c0m9t = this.LJFF;
        C0M9T<DATA, REGROUP_PARAM> c0m9t2 = null;
        if (c0m9t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fixedIterator");
            c0m9t = null;
        }
        if (!c0m9t.hasNext()) {
            this.LJIIL.compareAndSet(true, false);
            if (this.LJIIJJI.compareAndSet(true, false)) {
                LIZJ(true);
                LJII();
                return;
            }
            return;
        }
        C0M9T<DATA, REGROUP_PARAM> c0m9t3 = this.LJFF;
        if (c0m9t3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fixedIterator");
            c0m9t3 = null;
        }
        if (c0m9t3.hasNext()) {
            DefaultMaterialPublisher$actualIterate$1 defaultMaterialPublisher$actualIterate$1 = new DefaultMaterialPublisher$actualIterate$1(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0M9T<DATA, REGROUP_PARAM> c0m9t4 = this.LJFF;
            if (c0m9t4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fixedIterator");
            } else {
                c0m9t2 = c0m9t4;
            }
            Disposable disposableSubscribe = c0m9t2.next().subscribeOn(Schedulers.io()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS28S0200100_13(jCurrentTimeMillis, (long) this, (DefaultMaterialPublisher<Object, Object>) defaultMaterialPublisher$actualIterate$1, (Function0<Unit>) 1), 10), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 37), 10));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZJ.add(disposableSubscribe);
        }
    }

    public final class OuterGroupByIterator implements C0M8W<DATA, REGROUP_PARAM> {
        public final /* synthetic */ C0M8W<DATA, REGROUP_PARAM> a;

        @Override // X.C0M8W
        public final Single<? extends List<DATA>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
            Intrinsics.checkNotNullParameter(materialList, "materialList");
            return this.a.LIZIZ(materialList);
        }

        @Override // X.C0M8W
        public final InterfaceC567540M7p LIZJ() {
            return this.a.LIZJ();
        }

        @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
        public final Single<List<DATA>> next(int i) {
            return this.a.next(i);
        }

        public OuterGroupByIterator() {
            this.a = DefaultMaterialPublisher.this.LJI();
        }

        @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
        public final Single<Pair<List<DATA>, Unit>> nextWithExtra(int i) {
            if (DefaultMaterialPublisher.this.LJIIIZ.get()) {
                Single<Pair<List<DATA>, Unit>> singleJust = Single.just(TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE));
                Intrinsics.checkNotNull(singleJust);
                return singleJust;
            }
            Single<Pair<List<DATA>, Unit>> single = (Single<Pair<List<DATA>, Unit>>) DefaultMaterialPublisher.this.LJI().nextWithExtra(i).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(DefaultMaterialPublisher.this, 35), 8));
            Intrinsics.checkNotNull(single);
            return single;
        }
    }

    public final void LIZJ(boolean z) {
        if (this.LIZLLL == null || z) {
            C0M8W<DATA, REGROUP_PARAM> c0m8wInvoke = this.LIZ.invoke();
            Intrinsics.checkNotNullParameter(c0m8wInvoke, "<set-?>");
            this.LIZLLL = c0m8wInvoke;
            this.LJFF = LIZLLL();
            if (z) {
                this.LJ = LJ();
            }
        }
    }

    public static void LJFF(DefaultMaterialPublisher defaultMaterialPublisher, List itemList, boolean z) {
        PublisherResult.Status status;
        defaultMaterialPublisher.getClass();
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        AbstractC1633080sUR<PublisherResult<DATA>> abstractC1633080sUR = defaultMaterialPublisher.LJII;
        if (z) {
            status = PublisherResult.Status.RUNNING;
        } else {
            status = PublisherResult.Status.END;
        }
        abstractC1633080sUR.onNext(new PublisherResult<>(itemList, status, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultMaterialPublisher(Function0<? extends C0M8W<DATA, REGROUP_PARAM>> iteratorProvider, C0M9W iteratorIndexer, DefaultMaterialRepositoryReleaser releaser) {
        Intrinsics.checkNotNullParameter(iteratorProvider, "iteratorProvider");
        Intrinsics.checkNotNullParameter(iteratorIndexer, "iteratorIndexer");
        Intrinsics.checkNotNullParameter(releaser, "releaser");
        this.LIZ = iteratorProvider;
        this.LIZIZ = iteratorIndexer;
        this.LIZJ = new CompositeDisposable();
        C0M9L c0m9l = new C0M9L(this) { // from class: X.0M9V
            public final /* synthetic */ DefaultMaterialPublisher<DATA, REGROUP_PARAM> a;

            @Override // X.C0M9L
            public final void release() {
                this.a.LIZJ.clear();
            }

            {
                this.a = this;
            }
        };
        releaser.getClass();
        ((List) releaser.b.getValue()).add(c0m9l);
        BehaviorSubject<PublisherResult<DATA>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJI = behaviorSubjectCreate;
        AbstractC1633080sUR<PublisherResult<DATA>> serialized = behaviorSubjectCreate.toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        this.LJII = serialized;
        this.LJIIIIZZ = new CopyOnWriteArrayList();
        this.LJIIIZ = new AtomicBoolean(false);
        this.LJIIJ = new AtomicBoolean(false);
        this.LJIIJJI = new AtomicBoolean(false);
        this.LJIIL = new AtomicBoolean(false);
    }
}
