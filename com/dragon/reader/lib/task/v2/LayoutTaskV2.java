package com.dragon.reader.lib.task.v2;

import X.C2216711Bic;
import Y.AFunctionS478S0100000_47;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.OperationCanceledException;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.UndeliverableException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LayoutTaskV2 {
    public final String LIZIZ;
    public volatile Disposable LJ;
    public final Single<Unit> LJFF;
    public final long LJI;
    public final long LJII;
    public final IDragonPage LJIIIIZZ;
    public final LayoutType LJIIIZ;
    public final ObservableEmitter<IDragonPage> LJIIJ;
    public final IRedirectProcessor LJIIJJI;
    public final ChapterParserProxy LJIIL;
    public final boolean LJIILIIL;
    public final C2216711Bic LJIILJJIL;
    public final LogHelper LIZ = new LogHelper("ReaderLog-LayoutTaskV2");
    public final AtomicReference<EmitterState> LIZJ = new AtomicReference<>(EmitterState.Initial);
    public final AtomicReference<State> LIZLLL = new AtomicReference<>(State.Initial);

    public enum EmitterState {
        Initial,
        Emitting,
        Terminated
    }

    public enum State {
        Initial,
        Blocked,
        Running,
        Terminated
    }

    public final void LIZ() {
        AtomicReference<State> atomicReference = this.LIZLLL;
        State state = State.Terminated;
        if (atomicReference.getAndSet(state) != state) {
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" canceled");
            LIZJ(new OperationCanceledException(StringBuilderCache.release(sb)));
            this.LJIIL.LIZJ(this.LJIIIIZZ);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutTask{id:");
        sb.append(this.LJI);
        sb.append(", tag:");
        sb.append(this.LJIIIZ);
        sb.append(", cid:");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        this.LJIILJJIL.LIZ(this);
        AtomicReference<EmitterState> atomicReference = this.LIZJ;
        EmitterState emitterState = EmitterState.Terminated;
        if (atomicReference.getAndSet(emitterState) != emitterState) {
            LogHelper logHelper = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" dispatchLoadComplete, running:");
            sb.append(System.currentTimeMillis() - this.LJII);
            logHelper.info(StringBuilderCache.release(sb));
            try {
                ObservableEmitter<IDragonPage> observableEmitter = this.LJIIJ;
                if (observableEmitter != null && !observableEmitter.isDisposed()) {
                    observableEmitter.onComplete();
                }
            } catch (UndeliverableException e) {
                LogHelper logHelper2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this);
                sb2.append(" dispatchLoadComplete:");
                sb2.append(e.getMessage());
                logHelper2.warn(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LIZJ(Throwable th) {
        this.LJIILJJIL.LIZ(this);
        AtomicReference<EmitterState> atomicReference = this.LIZJ;
        EmitterState emitterState = EmitterState.Terminated;
        if (atomicReference.getAndSet(emitterState) != emitterState) {
            LogHelper logHelper = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" dispatchLoadError:");
            sb.append(th.getMessage());
            sb.append(", running:");
            sb.append(System.currentTimeMillis() - this.LJII);
            logHelper.info(StringBuilderCache.release(sb));
            try {
                ObservableEmitter<IDragonPage> observableEmitter = this.LJIIJ;
                if (observableEmitter != null && !observableEmitter.isDisposed()) {
                    observableEmitter.onError(th);
                }
            } catch (UndeliverableException e) {
                LogHelper logHelper2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this);
                sb2.append(" dispatchLoadError:");
                sb2.append(e.getMessage());
                logHelper2.warn(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LIZLLL(IDragonPage iDragonPage) {
        AtomicReference<EmitterState> atomicReference = this.LIZJ;
        EmitterState emitterState = EmitterState.Initial;
        EmitterState emitterState2 = EmitterState.Emitting;
        while (!atomicReference.compareAndSet(emitterState, emitterState2)) {
            if (atomicReference.get() != emitterState) {
                EmitterState emitterState3 = this.LIZJ.get();
                if (emitterState3 == EmitterState.Terminated) {
                    return;
                }
                LogHelper logHelper = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchLoadResult error ");
                sb.append(this);
                sb.append(' ');
                sb.append(emitterState3);
                logHelper.error(StringBuilderCache.release(sb));
                return;
            }
        }
        ObservableEmitter<IDragonPage> observableEmitter = this.LJIIJ;
        if (observableEmitter != null && !observableEmitter.isDisposed()) {
            observableEmitter.onNext(iDragonPage);
        }
    }

    public final IDragonPage LJ(IRedirectProcessor iRedirectProcessor, IDragonPage iDragonPage, List<? extends IDragonPage> list) {
        IDragonPage redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(list);
        if (redirectTargetPage != null) {
            return redirectTargetPage;
        }
        IDragonPage iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, iDragonPage.getIndex());
        if (iDragonPage2 == null && (iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            iDragonPage2 = iDragonPage;
        }
        LogHelper logHelper = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("redirect processor reject. init page:");
        sb.append(iDragonPage);
        sb.append(", default:");
        sb.append(iDragonPage2);
        logHelper.warn(StringBuilderCache.release(sb));
        return iDragonPage2;
    }

    public LayoutTaskV2(long j, long j2, IDragonPage iDragonPage, LayoutType layoutType, ObservableEmitter<IDragonPage> observableEmitter, IRedirectProcessor iRedirectProcessor, ChapterParserProxy chapterParserProxy, boolean z, C2216711Bic c2216711Bic, Function0<? extends Single<ContentParserArgs>> function0) {
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = iDragonPage;
        this.LJIIIZ = layoutType;
        this.LJIIJ = observableEmitter;
        this.LJIIJJI = iRedirectProcessor;
        this.LJIIL = chapterParserProxy;
        this.LJIILIIL = z;
        this.LJIILJJIL = c2216711Bic;
        this.LIZIZ = iDragonPage.getChapterId();
        Single map = function0.invoke().map(new AFunctionS478S0100000_47(this, 10));
        Intrinsics.checkExpressionValueIsNotNull(map, "contentSupplier().map { …        }\n        }\n    }");
        this.LJFF = map;
    }
}
