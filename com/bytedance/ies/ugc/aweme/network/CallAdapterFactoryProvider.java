package com.bytedance.ies.ugc.aweme.network;

import X.C1637500sbZ;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.rxjava2.adapter.Result;
import com.ss.android.ugc.aweme.network.ICallAdapterFactoryProvider;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes50.dex */
public final class CallAdapterFactoryProvider implements ICallAdapterFactoryProvider {
    public static volatile CallAdapterFactoryProvider LIZ;

    public static CallAdapterFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (CallAdapterFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new CallAdapterFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0sbZ] */
    @Override // com.ss.android.ugc.aweme.network.ICallAdapterFactoryProvider
    public final C1637500sbZ LIZ() {
        return new CallAdapter.Factory() { // from class: X.0sbZ
            public final boolean LIZ = false;

            @Override // com.bytedance.retrofit2.CallAdapter.Factory
            public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                final boolean z;
                final boolean z2;
                final boolean z3;
                final boolean z4;
                final boolean z5;
                final boolean z6;
                String str;
                Class<?> rawType = CallAdapter.Factory.getRawType(type);
                if (rawType == Completable.class) {
                    final Class<Void> cls = Void.class;
                    final boolean z7 = this.LIZ;
                    final boolean z8 = false;
                    final boolean z9 = true;
                    return new CallAdapter<R, Object>(cls, z7, z8, z9, z8, z8, z8, z9, z8, z8) { // from class: X.0sb4
                        public final Type LIZ;
                        public final boolean LIZIZ;
                        public final boolean LIZJ;
                        public final boolean LIZLLL;
                        public final boolean LJ;
                        public final boolean LJFF;
                        public final boolean LJI;
                        public final boolean LJII;
                        public final boolean LJIIIIZZ;
                        public final boolean LJIIIZ;

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Type responseType() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Object adapt(Call<R> call) {
                            ReentrantLock reentrantLock;
                            String strSubstring = "";
                            if (this.LJIIIZ) {
                                String url = call.request().getUrl();
                                if (!TextUtils.isEmpty(url) && url.contains("?")) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("preload:");
                                    sb.append(url.substring(0, url.indexOf("?")));
                                    StringBuilderCache.release(sb);
                                    strSubstring = url.substring(0, url.indexOf("?"));
                                } else {
                                    strSubstring = null;
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preloadKey:");
                            sb2.append(strSubstring);
                            StringBuilderCache.release(sb2);
                            if (!TextUtils.isEmpty(strSubstring)) {
                                C1637200sb5 c1637200sb5LIZ = C1637200sb5.LIZ();
                                synchronized (c1637200sb5LIZ.LIZ) {
                                    reentrantLock = (ReentrantLock) ((LinkedHashMap) c1637200sb5LIZ.LIZ).get(strSubstring);
                                    if (reentrantLock == null) {
                                        reentrantLock = new ReentrantLock();
                                        c1637200sb5LIZ.LIZ.put(strSubstring, reentrantLock);
                                        if (c1637200sb5LIZ.LIZ.size() > 3) {
                                            Iterator it = ((LinkedHashMap) c1637200sb5LIZ.LIZ).values().iterator();
                                            ReentrantLock reentrantLock2 = (ReentrantLock) it.next();
                                            if (reentrantLock2 != reentrantLock && !reentrantLock2.isLocked()) {
                                                it.remove();
                                            }
                                        }
                                    }
                                }
                                reentrantLock.lock();
                                Object objLIZ = LIZ(call, strSubstring);
                                C1637200sb5.LIZ().LIZIZ(strSubstring);
                                return objLIZ;
                            }
                            return LIZ(call, strSubstring);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
                        /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final <R> java.lang.Object LIZ(com.bytedance.retrofit2.Call<R> r6, java.lang.String r7) {
                            /*
                                r5 = this;
                                X.0sb6 r2 = X.C1637210sb6.LIZ()
                                r2.getClass()
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "PreloadManager.get().key:"
                                r1.append(r0)
                                r1.append(r7)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto L46
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.LIZ
                                java.lang.Object r3 = r0.get(r7)
                                if (r3 == 0) goto L46
                                X.0sb6 r2 = X.C1637210sb6.LIZ()
                                r2.getClass()
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "PreloadManager.remove():"
                                r1.append(r0)
                                r1.append(r7)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto L45
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.LIZ
                                r0.remove(r7)
                            L45:
                                return r3
                            L46:
                                boolean r0 = r5.LIZIZ
                                if (r0 == 0) goto Le2
                                X.0sb2 r3 = new X.0sb2
                                r3.<init>(r6)
                            L4f:
                                boolean r0 = r5.LJIIIIZZ
                                if (r0 == 0) goto Lcd
                                X.0saw r0 = new X.0saw
                                r0.<init>(r3)
                            L58:
                                r3 = r0
                            L59:
                                X.0sb6 r4 = X.C1637210sb6.LIZ()
                                r4.getClass()
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "PreloadManager.put().key:"
                                r1.append(r0)
                                r1.append(r7)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto Lc2
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                                int r1 = r0.size()
                                r0 = 3
                                if (r1 <= r0) goto Lb0
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                                java.util.Set r0 = r0.keySet()
                                java.util.Iterator r1 = r0.iterator()
                                java.lang.Object r0 = r1.next()
                                java.lang.String r0 = (java.lang.String) r0
                                boolean r0 = android.text.TextUtils.equals(r0, r7)
                                if (r0 != 0) goto L97
                                r1.remove()
                            L97:
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r0 = r4.LIZIZ
                                java.util.Set r0 = r0.keySet()
                                java.util.Iterator r1 = r0.iterator()
                                java.lang.Object r0 = r1.next()
                                java.lang.String r0 = (java.lang.String) r0
                                boolean r0 = android.text.TextUtils.equals(r0, r7)
                                if (r0 != 0) goto Lb0
                                r1.remove()
                            Lb0:
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r2 = r4.LIZIZ
                                long r0 = android.os.SystemClock.elapsedRealtime()
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                                r2.put(r7, r0)
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                                r0.put(r7, r3)
                            Lc2:
                                boolean r0 = r5.LJ
                                if (r0 == 0) goto Le9
                                io.reactivex.BackpressureStrategy r0 = io.reactivex.BackpressureStrategy.LATEST
                                io.reactivex.Flowable r0 = r3.toFlowable(r0)
                                return r0
                            Lcd:
                                boolean r0 = r5.LIZJ
                                if (r0 == 0) goto Ld7
                                X.0sas r0 = new X.0sas
                                r0.<init>(r3)
                                goto L58
                            Ld7:
                                boolean r0 = r5.LIZLLL
                                if (r0 == 0) goto L59
                                X.0sav r0 = new X.0sav
                                r0.<init>(r3)
                                goto L58
                            Le2:
                                X.0sb0 r3 = new X.0sb0
                                r3.<init>(r6)
                                goto L4f
                            Le9:
                                boolean r0 = r5.LJFF
                                if (r0 == 0) goto Lf2
                                io.reactivex.Single r0 = r3.singleOrError()
                                return r0
                            Lf2:
                                boolean r0 = r5.LJI
                                if (r0 == 0) goto Lfb
                                io.reactivex.Maybe r0 = r3.singleElement()
                                return r0
                            Lfb:
                                boolean r0 = r5.LJII
                                if (r0 == 0) goto L45
                                io.reactivex.Completable r0 = r3.ignoreElements()
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1637190sb4.LIZ(com.bytedance.retrofit2.Call, java.lang.String):java.lang.Object");
                        }

                        {
                            this.LIZ = cls;
                            this.LIZIZ = z7;
                            this.LIZJ = z8;
                            this.LIZLLL = z9;
                            this.LJ = z8;
                            this.LJFF = z8;
                            this.LJI = z8;
                            this.LJII = z9;
                            this.LJIIIIZZ = z8;
                            this.LJIIIZ = z8;
                        }
                    };
                }
                final boolean z10 = true;
                final boolean z11 = false;
                if (rawType == Flowable.class) {
                    z = true;
                } else {
                    z = false;
                }
                if (rawType == Single.class) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (rawType == Maybe.class) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rawType == AbstractC1637080sat.class) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (rawType != Observable.class && !z && !z2 && !z3 && !z4) {
                    return null;
                }
                if (!(type instanceof ParameterizedType)) {
                    if (!z) {
                        if (!z2) {
                            if (z3) {
                                str = "Maybe";
                            } else {
                                str = "Observable";
                            }
                        } else {
                            str = "Single";
                        }
                    } else {
                        str = "Flowable";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" return type must be parameterized as ");
                    sb.append(str);
                    sb.append("<Foo> or ");
                    sb.append(str);
                    sb.append("<? extends Foo>");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                final Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
                Class<?> rawType2 = CallAdapter.Factory.getRawType(parameterUpperBound);
                if (InterfaceC1331780keT.class.isAssignableFrom(rawType2)) {
                    z5 = true;
                    z6 = true;
                    z10 = false;
                } else {
                    if (rawType2 == SsResponse.class) {
                        if (parameterUpperBound instanceof ParameterizedType) {
                            parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                            z10 = false;
                        } else {
                            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
                        }
                    } else if (rawType2 == Result.class) {
                        if (parameterUpperBound instanceof ParameterizedType) {
                            parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                        } else {
                            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
                        }
                    } else {
                        z5 = true;
                        z10 = false;
                        z6 = false;
                    }
                    z5 = false;
                    z6 = false;
                }
                final boolean z12 = this.LIZ;
                return new CallAdapter<R, Object>(parameterUpperBound, z12, z10, z5, z, z2, z3, z11, z6, z4) { // from class: X.0sb4
                    public final Type LIZ;
                    public final boolean LIZIZ;
                    public final boolean LIZJ;
                    public final boolean LIZLLL;
                    public final boolean LJ;
                    public final boolean LJFF;
                    public final boolean LJI;
                    public final boolean LJII;
                    public final boolean LJIIIIZZ;
                    public final boolean LJIIIZ;

                    @Override // com.bytedance.retrofit2.CallAdapter
                    public final Type responseType() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.retrofit2.CallAdapter
                    public final Object adapt(Call<R> call) {
                        ReentrantLock reentrantLock;
                        String strSubstring = "";
                        if (this.LJIIIZ) {
                            String url = call.request().getUrl();
                            if (!TextUtils.isEmpty(url) && url.contains("?")) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("preload:");
                                sb2.append(url.substring(0, url.indexOf("?")));
                                StringBuilderCache.release(sb2);
                                strSubstring = url.substring(0, url.indexOf("?"));
                            } else {
                                strSubstring = null;
                            }
                        }
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("preloadKey:");
                        sb22.append(strSubstring);
                        StringBuilderCache.release(sb22);
                        if (!TextUtils.isEmpty(strSubstring)) {
                            C1637200sb5 c1637200sb5LIZ = C1637200sb5.LIZ();
                            synchronized (c1637200sb5LIZ.LIZ) {
                                reentrantLock = (ReentrantLock) ((LinkedHashMap) c1637200sb5LIZ.LIZ).get(strSubstring);
                                if (reentrantLock == null) {
                                    reentrantLock = new ReentrantLock();
                                    c1637200sb5LIZ.LIZ.put(strSubstring, reentrantLock);
                                    if (c1637200sb5LIZ.LIZ.size() > 3) {
                                        Iterator it = ((LinkedHashMap) c1637200sb5LIZ.LIZ).values().iterator();
                                        ReentrantLock reentrantLock2 = (ReentrantLock) it.next();
                                        if (reentrantLock2 != reentrantLock && !reentrantLock2.isLocked()) {
                                            it.remove();
                                        }
                                    }
                                }
                            }
                            reentrantLock.lock();
                            Object objLIZ = LIZ(call, strSubstring);
                            C1637200sb5.LIZ().LIZIZ(strSubstring);
                            return objLIZ;
                        }
                        return LIZ(call, strSubstring);
                    }

                    public final <R> Object LIZ(Call<R> v, String v2) {
                        /*
                            this = this;
                            X.0sb6 r2 = X.C1637210sb6.LIZ()
                            r2.getClass()
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "PreloadManager.get().key:"
                            r1.append(r0)
                            r1.append(r7)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            boolean r0 = android.text.TextUtils.isEmpty(r7)
                            if (r0 != 0) goto L46
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.LIZ
                            java.lang.Object r3 = r0.get(r7)
                            if (r3 == 0) goto L46
                            X.0sb6 r2 = X.C1637210sb6.LIZ()
                            r2.getClass()
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "PreloadManager.remove():"
                            r1.append(r0)
                            r1.append(r7)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            boolean r0 = android.text.TextUtils.isEmpty(r7)
                            if (r0 != 0) goto L45
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r2.LIZ
                            r0.remove(r7)
                        L45:
                            return r3
                        L46:
                            boolean r0 = r5.LIZIZ
                            if (r0 == 0) goto Le2
                            X.0sb2 r3 = new X.0sb2
                            r3.<init>(r6)
                        L4f:
                            boolean r0 = r5.LJIIIIZZ
                            if (r0 == 0) goto Lcd
                            X.0saw r0 = new X.0saw
                            r0.<init>(r3)
                        L58:
                            r3 = r0
                        L59:
                            X.0sb6 r4 = X.C1637210sb6.LIZ()
                            r4.getClass()
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "PreloadManager.put().key:"
                            r1.append(r0)
                            r1.append(r7)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            boolean r0 = android.text.TextUtils.isEmpty(r7)
                            if (r0 != 0) goto Lc2
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                            int r1 = r0.size()
                            r0 = 3
                            if (r1 <= r0) goto Lb0
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                            java.util.Set r0 = r0.keySet()
                            java.util.Iterator r1 = r0.iterator()
                            java.lang.Object r0 = r1.next()
                            java.lang.String r0 = (java.lang.String) r0
                            boolean r0 = android.text.TextUtils.equals(r0, r7)
                            if (r0 != 0) goto L97
                            r1.remove()
                        L97:
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r0 = r4.LIZIZ
                            java.util.Set r0 = r0.keySet()
                            java.util.Iterator r1 = r0.iterator()
                            java.lang.Object r0 = r1.next()
                            java.lang.String r0 = (java.lang.String) r0
                            boolean r0 = android.text.TextUtils.equals(r0, r7)
                            if (r0 != 0) goto Lb0
                            r1.remove()
                        Lb0:
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r2 = r4.LIZIZ
                            long r0 = android.os.SystemClock.elapsedRealtime()
                            java.lang.Long r0 = java.lang.Long.valueOf(r0)
                            r2.put(r7, r0)
                            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r4.LIZ
                            r0.put(r7, r3)
                        Lc2:
                            boolean r0 = r5.LJ
                            if (r0 == 0) goto Le9
                            io.reactivex.BackpressureStrategy r0 = io.reactivex.BackpressureStrategy.LATEST
                            io.reactivex.Flowable r0 = r3.toFlowable(r0)
                            return r0
                        Lcd:
                            boolean r0 = r5.LIZJ
                            if (r0 == 0) goto Ld7
                            X.0sas r0 = new X.0sas
                            r0.<init>(r3)
                            goto L58
                        Ld7:
                            boolean r0 = r5.LIZLLL
                            if (r0 == 0) goto L59
                            X.0sav r0 = new X.0sav
                            r0.<init>(r3)
                            goto L58
                        Le2:
                            X.0sb0 r3 = new X.0sb0
                            r3.<init>(r6)
                            goto L4f
                        Le9:
                            boolean r0 = r5.LJFF
                            if (r0 == 0) goto Lf2
                            io.reactivex.Single r0 = r3.singleOrError()
                            return r0
                        Lf2:
                            boolean r0 = r5.LJI
                            if (r0 == 0) goto Lfb
                            io.reactivex.Maybe r0 = r3.singleElement()
                            return r0
                        Lfb:
                            boolean r0 = r5.LJII
                            if (r0 == 0) goto L45
                            io.reactivex.Completable r0 = r3.ignoreElements()
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1637190sb4.LIZ(com.bytedance.retrofit2.Call, java.lang.String):java.lang.Object");
                    }

                    {
                        this.LIZ = parameterUpperBound;
                        this.LIZIZ = z12;
                        this.LIZJ = z10;
                        this.LIZLLL = z5;
                        this.LJ = z;
                        this.LJFF = z2;
                        this.LJI = z3;
                        this.LJII = z11;
                        this.LJIIIIZZ = z6;
                        this.LJIIIZ = z4;
                    }
                };
            }
        };
    }
}
