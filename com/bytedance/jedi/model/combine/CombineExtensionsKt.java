package com.bytedance.jedi.model.combine;

import X.C350690DiC;
import X.C351270Dj8;
import X.InterfaceC350960Did;
import X.InterfaceC351220Dj3;
import com.bytedance.jedi.model.cache.ICache;
import com.bytedance.jedi.model.combine.Combine;
import com.bytedance.jedi.model.fetcher.IFetcher;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class CombineExtensionsKt {

    /* renamed from: com.bytedance.jedi.model.combine.CombineExtensionsKt$withCache$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function1 {
        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((Combine.Mapper) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.combine.CombineExtensionsKt$withCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends Lambda implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((Combine.Mapper) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    public static final <K, V, REQ, RESP, K1, V1> Combine<K, V, REQ, RESP, K1, V1> withCache(IFetcher<K, V, REQ, RESP> iFetcher, ICache<K1, V1> cache, Function1<? super Combine.Mapper<K, RESP, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(block, "block");
        C351270Dj8 c351270Dj8 = Combine.Companion;
        InterfaceC351220Dj3 interfaceC351220Dj3LIZ = C350690DiC.LIZ(cache);
        c351270Dj8.getClass();
        return C351270Dj8.LIZ(iFetcher, interfaceC351220Dj3LIZ, block);
    }

    public static final <K, V, REQ, RESP, K1, V1> Combine<K, V, REQ, RESP, K1, List<V1>> withCache(IFetcher<K, V, REQ, RESP> iFetcher, InterfaceC350960Did<K1, V1> cache, Function1<? super Combine.Mapper<K, RESP, K1, List<V1>>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(block, "block");
        C351270Dj8 c351270Dj8 = Combine.Companion;
        InterfaceC351220Dj3 interfaceC351220Dj3LIZIZ = C350690DiC.LIZIZ(cache);
        c351270Dj8.getClass();
        return C351270Dj8.LIZ(iFetcher, interfaceC351220Dj3LIZIZ, block);
    }
}
