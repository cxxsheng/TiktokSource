package com.bytedance.creativex.mediaimport.repository.internal.providers;

import X.C0GRD;
import X.C0IFB;
import X.C0M9I;
import X.C0M9L;
import X.C0M9M;
import X.C0M9X;
import X.C567770M8m;
import X.C567810M8q;
import X.C567980M9h;
import Y.AActionS577S0100000_13;
import Y.AConsumerS100S0100000_13;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.providers.DefaultMediaCursorProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class DefaultMediaCursorProvider implements C0IFB, C0M9L {
    public final Function1<Boolean, Integer> a;
    public final Function0<Context> b;
    public final Function1<C0GRD, C567770M8m> c;
    public final Map<C0M9M, Pair<Cursor, C567770M8m>> d;
    public final Map<C0M9M, Unit> e;
    public final CompositeDisposable f;
    public C0M9I g;

    @Override // X.C0M9L
    public final void release() {
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            Cursor cursor = (Cursor) ((Pair) it.next()).getFirst();
            if (!cursor.isClosed()) {
                cursor.close();
                C0M9X.LIZIZ().i("AlbumKit call release cursor close!");
                C0M9X.LIZIZ().LIZ(new RuntimeException("release cursor"));
            }
        }
        this.f.clear();
    }

    public final int LIZJ(C0M9M c0m9m) {
        if (((LinkedHashMap) this.e).get(c0m9m) == null) {
            this.e.put(c0m9m, Unit.INSTANCE);
            return this.a.invoke(Boolean.TRUE).intValue();
        }
        return this.a.invoke(Boolean.FALSE).intValue();
    }

    @Override // X.C0IFB
    public final Observable<Cursor> LIZ(C0M9M queryParam) {
        C567770M8m other;
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        if (queryParam.LIZ == MediaType.IMAGE) {
            other = this.c.invoke(BuiltInMaterialType.IMAGE);
        } else {
            other = this.c.invoke(BuiltInMaterialType.VIDEO);
        }
        Pair pair = (Pair) ((LinkedHashMap) this.d).get(queryParam);
        if (pair != null) {
            Cursor cursor = (Cursor) pair.getFirst();
            C567770M8m c567770M8m = (C567770M8m) pair.getSecond();
            if (cursor.isClosed()) {
                c567770M8m.getClass();
                Intrinsics.checkNotNullParameter(other, "other");
                if ((!C567810M8q.LIZ(c567770M8m) || !C567810M8q.LIZ(other)) && !C567810M8q.LIZ(c567770M8m) && (C567810M8q.LIZ(other) || (c567770M8m.LIZ + c567770M8m.LIZIZ) - (other.LIZ + other.LIZIZ) < 0)) {
                    int i = (other.LIZ + other.LIZIZ) - (c567770M8m.LIZ + c567770M8m.LIZIZ);
                    int iLIZJ = LIZJ(queryParam);
                    if (iLIZJ <= 0) {
                        iLIZJ = RangesKt___RangesKt.coerceAtLeast(i, -1);
                    } else if (i >= 0) {
                        iLIZJ = RangesKt___RangesKt.coerceAtMost(i, iLIZJ);
                    }
                    return LIZIZ(queryParam, new C567770M8m(c567770M8m.LIZ + c567770M8m.LIZIZ, iLIZJ));
                }
            }
            Observable<Cursor> observableJust = Observable.just(cursor);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        int i2 = other.LIZIZ;
        int iLIZJ2 = LIZJ(queryParam);
        if (iLIZJ2 <= 0) {
            iLIZJ2 = RangesKt___RangesKt.coerceAtLeast(i2, -1);
        } else if (i2 >= 0) {
            iLIZJ2 = RangesKt___RangesKt.coerceAtMost(i2, iLIZJ2);
        }
        return LIZIZ(queryParam, new C567770M8m(other.LIZ, iLIZJ2));
    }

    public final Observable<Cursor> LIZIZ(final C0M9M c0m9m, final C567770M8m c567770M8m) {
        final C567980M9h c567980M9h = new C567980M9h();
        Observable<Cursor> observableDoOnTerminate = Observable.create(new ObservableOnSubscribe() { // from class: X.0M9J
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Cursor> emitter) {
                Cursor cursorLIZ;
                String strLIZ;
                String[] strArrLIZIZ;
                Object obj;
                CancellationSignal cancellationSignal;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (emitter.isDisposed()) {
                    return;
                }
                if (c567770M8m.LIZIZ == 0) {
                    emitter.onComplete();
                }
                MediaType mediaType = c0m9m.LIZ;
                C0M9I c0m9i = this.g;
                int count = -1;
                if (c0m9i != null) {
                    c0m9i.LIZIZ(true, mediaType, c567770M8m, -1);
                }
                DefaultMediaCursorProvider defaultMediaCursorProvider = this;
                Context contextInvoke = defaultMediaCursorProvider.b.invoke();
                C0M9M c0m9m2 = c0m9m;
                C567770M8m c567770M8m2 = c567770M8m;
                C567980M9h c567980M9h2 = c567980M9h;
                try {
                    if (C568020M9l.LIZLLL()) {
                        Bundle bundleLIZ = C0M9K.LIZ(c0m9m2, c567770M8m2);
                        if (c567980M9h2 != null) {
                            synchronized (c567980M9h2) {
                                if (c567980M9h2.LIZJ == null) {
                                    CancellationSignal cancellationSignalLIZIZ = C567920M9b.LIZIZ();
                                    c567980M9h2.LIZJ = cancellationSignalLIZIZ;
                                    if (c567980M9h2.LIZ) {
                                        C567920M9b.LIZ(cancellationSignalLIZIZ);
                                    }
                                }
                                obj = c567980M9h2.LIZJ;
                            }
                        } else {
                            obj = null;
                        }
                        if (obj instanceof CancellationSignal) {
                            cancellationSignal = (CancellationSignal) obj;
                        } else {
                            cancellationSignal = null;
                        }
                        cursorLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contextInvoke.getContentResolver(), c0m9m2.LIZ.getContentUri(), (String[]) c0m9m2.LIZIZ.toArray(new String[0]), bundleLIZ, cancellationSignal);
                    } else {
                        Context contextInvoke2 = defaultMediaCursorProvider.b.invoke();
                        Uri contentUri = c0m9m2.LIZ.getContentUri();
                        String[] strArr = (String[]) c0m9m2.LIZIZ.toArray(new String[0]);
                        AbstractC567930M9c abstractC567930M9c = c0m9m2.LIZJ;
                        if (abstractC567930M9c != null) {
                            strLIZ = abstractC567930M9c.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        AbstractC567930M9c abstractC567930M9c2 = c0m9m2.LIZJ;
                        if (abstractC567930M9c2 != null) {
                            strArrLIZIZ = abstractC567930M9c2.LIZIZ();
                        } else {
                            strArrLIZIZ = null;
                        }
                        cursorLIZ = C0M9Z.LIZ(contextInvoke2.getContentResolver(), contentUri, strArr, strLIZ, strArrLIZIZ, c0m9m2.LIZIZ(c567770M8m2), c567980M9h2);
                    }
                    C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AlbumKit query cursor:");
                    sb.append(cursorLIZ);
                    c0i35LIZIZ.i(StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cre.med4.rep.in.pro171.def40", "q", "java/lang/Throwable", ProfileManager.VERSION);
                    C0I35 c0i35LIZIZ2 = C0M9X.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AlbumKit, query error! reason: ");
                    sb2.append(th.getMessage());
                    c0i35LIZIZ2.e(StringBuilderCache.release(sb2));
                    cursorLIZ = null;
                }
                C0M9I c0m9i2 = this.g;
                if (c0m9i2 != null) {
                    C567770M8m c567770M8m3 = c567770M8m;
                    if (cursorLIZ != null) {
                        count = cursorLIZ.getCount();
                    }
                    c0m9i2.LIZIZ(false, mediaType, c567770M8m3, count);
                }
                if (cursorLIZ != null) {
                    if (cursorLIZ.getCount() > 0) {
                        this.d.put(c0m9m, TuplesKt.to(cursorLIZ, c567770M8m));
                        emitter.onNext(cursorLIZ);
                    }
                    if (!cursorLIZ.isClosed() && cursorLIZ.getCount() == 0) {
                        cursorLIZ.close();
                    }
                }
                emitter.onComplete();
            }
        }).doOnSubscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 34), 9)).doOnDispose(new AActionS577S0100000_13(c567980M9h, 0)).doOnTerminate(new AActionS577S0100000_13(c567980M9h, 1));
        Intrinsics.checkNotNullExpressionValue(observableDoOnTerminate, "doOnTerminate(...)");
        return observableDoOnTerminate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultMediaCursorProvider(DefaultMaterialRepositoryReleaser releaser, Function1<? super Boolean, Integer> maxCursorSizeProvider, Function0<? extends Context> context, Function1<? super C0GRD, C567770M8m> materialRangeProvider) {
        Intrinsics.checkNotNullParameter(releaser, "releaser");
        Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(materialRangeProvider, "materialRangeProvider");
        this.a = maxCursorSizeProvider;
        this.b = context;
        this.c = materialRangeProvider;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new CompositeDisposable();
        ((List) releaser.b.getValue()).add(this);
    }
}
