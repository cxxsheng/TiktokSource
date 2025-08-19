package com.bytedance.jedi.model.repository;

import X.C15F6;
import X.C15F7;
import X.C15F8;
import X.C15F9;
import X.C350690DiC;
import X.InterfaceC350900DiX;
import X.InterfaceC350960Did;
import X.InterfaceC351220Dj3;
import com.bytedance.jedi.model.cache.ICache;
import com.bytedance.jedi.model.fetcher.AbstractBatchFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.jedi.model.sync.ISyncReceipt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes38.dex */
public abstract class SyncExtensions {

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncChangedItemTo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public static final class C2428971 extends Lambda implements Function2 {
        public static final C2428971 INSTANCE = new C2428971();

        public C2428971() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return obj2 != null ? obj2 : obj;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncChangedItemTo$6, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass6 extends Lambda implements Function2 {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return obj2 != null ? obj2 : obj;
        }
    }

    public abstract <K, V, K1, V1> ISyncReceipt sync(InterfaceC351220Dj3<K, V> interfaceC351220Dj3, InterfaceC351220Dj3<K1, V1> interfaceC351220Dj32, C15F9<K, V, K1, V1> c15f9);

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncAppendedListTo$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public static final class C2428963 extends Lambda implements Function1 {
        public static final C2428963 INSTANCE = new C2428963();

        public C2428963() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncAppendedListTo$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public static final class C2428952 extends Lambda implements Function1 {
        public static final C2428952 INSTANCE = new C2428952();

        public C2428952() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            List it = (List) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$batchSyncTo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C15F7) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$keySyncTo$2, reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C15F6) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$keySyncTo$3, reason: invalid class name */
    /* loaded from: classes12.dex */
    public static final class AnonymousClass3 extends Lambda implements Function1 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C15F6) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$predicatedSyncTo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428921 extends Lambda implements Function1 {
        public static final C2428921 INSTANCE = new C2428921();

        public C2428921() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C15F8) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$predicatedSyncTo$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428932 extends Lambda implements Function1 {
        public static final C2428932 INSTANCE = new C2428932();

        public C2428932() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((C15F8) obj, "$this$null");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncChangedItemTo$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass4 extends Lambda implements Function1 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            if (obj == null) {
                throw new RuntimeException();
            }
            return obj;
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncAppendedListTo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes17.dex */
    public static final class C2428941 extends Lambda implements Function1 {
        public static final C2428941 INSTANCE = new C2428941();

        public C2428941() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intrinsics.reifiedOperationMarker(4, "K");
            Intrinsics.reifiedOperationMarker(4, "K1");
            if (Intrinsics.areEqual(Object.class, Object.class)) {
                Intrinsics.reifiedOperationMarker(1, "K1");
                return obj;
            }
            Intrinsics.reifiedOperationMarker(4, "K1");
            if (Intrinsics.areEqual(Object.class, Unit.class)) {
                Unit unit = Unit.INSTANCE;
                Intrinsics.reifiedOperationMarker(1, "K1");
                return unit;
            }
            throw new RuntimeException();
        }
    }

    /* renamed from: com.bytedance.jedi.model.repository.SyncExtensions$syncRemovedItemTo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public static final class C2428981 extends Lambda implements Function2 {
        public static final C2428981 INSTANCE = new C2428981();

        public C2428981() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
        }
    }

    public final <V, K1, V1> ISyncReceipt syncChangedListTo(IFetcher<?, List<V>, ?, ?> iFetcher, ICache<K1, V1> to, Function1<? super V, ? extends Pair<? extends K1, ? extends V1>> map) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(map, "map");
        return batchSyncTo(iFetcher, to, new ALambdaS925S0100000_41(map, 19));
    }

    public final <K, V, K1, V1> ISyncReceipt batchSyncTo(InterfaceC350960Did<K, V> interfaceC350960Did, ICache<K1, V1> to, Function1<? super C15F7<K, List<V>, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(interfaceC350960Did, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZIZ = C350690DiC.LIZIZ(interfaceC350960Did);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ = C350690DiC.LIZ(to);
        C15F7 c15f7 = new C15F7(null);
        block.invoke(c15f7);
        return sync(interfaceC351220Dj3LIZIZ, interfaceC351220Dj3LIZ, c15f7);
    }

    public final <K, V, K1, V1> ISyncReceipt keySyncTo(InterfaceC350900DiX<K, V, ?> interfaceC350900DiX, ICache<K1, V1> to, Function1<? super C15F6<K, V, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(interfaceC350900DiX, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3 = (InterfaceC351220Dj3) ((AbstractBatchFetcher) interfaceC350900DiX).LIZ.getValue();
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ = C350690DiC.LIZ(to);
        C15F6 c15f6 = new C15F6(0);
        block.invoke(c15f6);
        return sync(interfaceC351220Dj3, interfaceC351220Dj3LIZ, c15f6);
    }

    public final <K, V, K1, V1> ISyncReceipt predicatedSyncTo(ICache<K, V> iCache, InterfaceC350960Did<K1, V1> to, Function1<? super C15F8<K, V, K1, List<V1>>, Unit> block) {
        Intrinsics.checkNotNullParameter(iCache, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZ = C350690DiC.LIZ(iCache);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZIZ = C350690DiC.LIZIZ(to);
        C15F8 c15f8 = new C15F8(null);
        block.invoke(c15f8);
        return sync(interfaceC351220Dj3LIZ, interfaceC351220Dj3LIZIZ, c15f8);
    }

    public final <V, K1, V1> ISyncReceipt syncChangedListTo(InterfaceC350960Did<?, V> interfaceC350960Did, ICache<K1, V1> to, Function1<? super V, ? extends Pair<? extends K1, ? extends V1>> map) {
        Intrinsics.checkNotNullParameter(interfaceC350960Did, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(map, "map");
        return batchSyncTo(interfaceC350960Did, to, new ALambdaS925S0100000_41(map, 21));
    }

    public final <K, V, K1, V1> ISyncReceipt batchSyncTo(IFetcher<K, List<V>, ?, ?> iFetcher, ICache<K1, V1> to, Function1<? super C15F7<K, List<V>, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZJ = C350690DiC.LIZJ(iFetcher);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ = C350690DiC.LIZ(to);
        C15F7 c15f7 = new C15F7(null);
        block.invoke(c15f7);
        return sync(interfaceC351220Dj3LIZJ, interfaceC351220Dj3LIZ, c15f7);
    }

    public final <K, V, K1, V1> ISyncReceipt keySyncTo(IFetcher<K, V, ?, ?> iFetcher, ICache<K1, V1> to, Function1<? super C15F6<K, V, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZJ = C350690DiC.LIZJ(iFetcher);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ = C350690DiC.LIZ(to);
        C15F6 c15f6 = new C15F6(0);
        block.invoke(c15f6);
        return sync(interfaceC351220Dj3LIZJ, interfaceC351220Dj3LIZ, c15f6);
    }

    public final <K, V, K1, V1> ISyncReceipt predicatedSyncTo(IFetcher<K, V, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super C15F8<K, V, K1, List<V1>>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZJ = C350690DiC.LIZJ(iFetcher);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZIZ = C350690DiC.LIZIZ(to);
        C15F8 c15f8 = new C15F8(null);
        block.invoke(c15f8);
        return sync(interfaceC351220Dj3LIZJ, interfaceC351220Dj3LIZIZ, c15f8);
    }

    public final <K, V, K1, V1> ISyncReceipt keySyncTo(ICache<K, V> iCache, ICache<K1, V1> to, Function1<? super C15F6<K, V, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(iCache, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZ = C350690DiC.LIZ(iCache);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ2 = C350690DiC.LIZ(to);
        C15F6 c15f6 = new C15F6(0);
        block.invoke(c15f6);
        return sync(interfaceC351220Dj3LIZ, interfaceC351220Dj3LIZ2, c15f6);
    }

    public final <K, V, K1, V1> ISyncReceipt predicatedSyncTo(ICache<K, V> iCache, ICache<K1, V1> to, Function1<? super C15F8<K, V, K1, V1>, Unit> block) {
        Intrinsics.checkNotNullParameter(iCache, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZ = C350690DiC.LIZ(iCache);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZ2 = C350690DiC.LIZ(to);
        C15F8 c15f8 = new C15F8(null);
        block.invoke(c15f8);
        return sync(interfaceC351220Dj3LIZ, interfaceC351220Dj3LIZ2, c15f8);
    }

    public final <K, V, K1, V1> ISyncReceipt keySyncTo(IFetcher<K, V, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super C15F6<K, V, K1, List<V1>>, Unit> block) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC351220Dj3<K, V> interfaceC351220Dj3LIZJ = C350690DiC.LIZJ(iFetcher);
        InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3LIZIZ = C350690DiC.LIZIZ(to);
        C15F6 c15f6 = new C15F6(0);
        block.invoke(c15f6);
        return sync(interfaceC351220Dj3LIZJ, interfaceC351220Dj3LIZIZ, c15f6);
    }

    public final <K, V, K1, V1> ISyncReceipt syncChangedItemTo(IFetcher<K, V, ?, ?> iFetcher, ICache<K1, V1> to, Function1<? super K, ? extends K1> where, Function2<? super V1, ? super V, ? extends V1> update) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(update, "update");
        return keySyncTo(iFetcher, to, new ALambdaS515S0200000_42(where, update, 19));
    }

    public final <K, V, K1, V1> ISyncReceipt syncAddedItemTo(IFetcher<K, V, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super K, ? extends K1> function1, Function1<? super V, ? extends V1> map) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(map, "map");
        if (function1 == null) {
            return predicatedSyncTo(iFetcher, to, new ALambdaS926S0100000_42((Function1) map, 109));
        }
        return keySyncTo(iFetcher, to, new ALambdaS515S0200000_42(function1, map, 17));
    }

    public final <K, V, K1, V1> ISyncReceipt syncRemovedItemTo(IFetcher<K, V, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super K, ? extends K1> function1, Function2<? super V1, ? super V, Boolean> needRemove) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(needRemove, "needRemove");
        if (function1 == null) {
            return predicatedSyncTo(iFetcher, to, new ALambdaS926S0100000_42((Function2) needRemove, 110));
        }
        return keySyncTo(iFetcher, to, new ALambdaS515S0200000_42(function1, needRemove, 21));
    }

    public final <V, V1> ISyncReceipt syncChangedItemTo(ICache<?, V> iCache, InterfaceC350960Did<?, V1> to, Function2<? super V1, ? super V, ? extends V1> update, Function2<? super V1, ? super V, Boolean> needUpdate) {
        Intrinsics.checkNotNullParameter(iCache, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(needUpdate, "needUpdate");
        return predicatedSyncTo(iCache, to, new ALambdaS515S0200000_42(needUpdate, update, 20));
    }

    public final /* synthetic */ <K, V, K1, V1> ISyncReceipt syncAppendedListTo(IFetcher<K, List<V>, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super K, ? extends K1> where, Function1<? super List<? extends V>, ? extends List<? extends V1>> map, Function1<? super K, Boolean> needRefresh) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(needRefresh, "needRefresh");
        Intrinsics.needClassReification();
        return keySyncTo(iFetcher, to, new ALambdaS265S0300000_42(where, needRefresh, map, 0));
    }

    public final <K, V, K1, V1> ISyncReceipt syncChangedItemTo(IFetcher<K, V, ?, ?> iFetcher, InterfaceC350960Did<K1, V1> to, Function1<? super K, ? extends K1> function1, Function2<? super V1, ? super V, ? extends V1> update, Function2<? super V1, ? super V, Boolean> needUpdate) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(needUpdate, "needUpdate");
        if (function1 == null) {
            return predicatedSyncTo(iFetcher, to, new ALambdaS515S0200000_42(needUpdate, update, 18));
        }
        return keySyncTo(iFetcher, to, new ALambdaS265S0300000_42(function1, needUpdate, update, 1));
    }

    public static /* synthetic */ ISyncReceipt keySyncTo$default(SyncExtensions syncExtensions, IFetcher iFetcher, ICache iCache, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function1 = AFLambdaS401S0000000_42.get$arr$(14);
            }
            return syncExtensions.keySyncTo(iFetcher, iCache, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: keySyncTo");
    }
}
