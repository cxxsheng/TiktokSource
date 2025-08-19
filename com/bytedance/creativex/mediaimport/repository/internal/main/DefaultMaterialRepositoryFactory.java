package com.bytedance.creativex.mediaimport.repository.internal.main;

import X.C0GRD;
import X.C0I30;
import X.C0IFC;
import X.C0M92;
import X.C0M93;
import X.C0M95;
import X.C0M96;
import X.C0M97;
import X.C0M99;
import X.C0M9A;
import X.C0M9B;
import X.C0M9M;
import X.C0M9W;
import X.C464410I2y;
import X.C567530M7o;
import X.C567770M8m;
import X.C567850M8u;
import X.C567860M8v;
import X.C567890M8y;
import X.C567900M8z;
import X.InterfaceC567600M7v;
import X.InterfaceC567820M8r;
import X.InterfaceC567830M8s;
import X.InterfaceC568000M9j;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher;
import com.bytedance.creativex.mediaimport.repository.internal.strategy.DefaultCategoryStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class DefaultMaterialRepositoryFactory {
    public final LifecycleOwner LIZ;
    public final Function0<? extends Context> LIZIZ;
    public Function1<? super Boolean, Integer> LIZJ;
    public final boolean LIZLLL;
    public Function2<? super Long, ? super Long, Long> LJ;
    public InterfaceC567600M7v<InterfaceC568000M9j> LJFF;
    public Function0<C0M9M> LJI;
    public Function0<C0M9M> LJII;
    public List<? extends C0GRD> LJIIIIZZ;
    public int LJIIIZ;
    public Function1<? super C0GRD, C567770M8m> LJIIJ;
    public List<? extends C0GRD> LJIIJJI;
    public C567530M7o LJIIL;
    public DefaultCategoryStrategy LJIILIIL;
    public C0M9A LJIILJJIL;
    public final Map<C0GRD, Function0<C0M96<InterfaceC568000M9j, C0IFC>>> LJIILL;
    public final Map<Class<Object>, Function0<Object>> LJIILLIIL;
    public C567900M8z LJIIZILJ;
    public C567850M8u LJIJ;
    public Function0<? extends C0M97> LJIJI;
    public Function0<? extends C0M9W> LJIJJ;
    public Function1<? super C0GRD, ? extends C0M9W> LJIJJLI;

    public final Function1<C0GRD, C0M9W> LIZJ() {
        Function1 function1 = this.LJIJJLI;
        if (function1 == null) {
            AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(21);
            this.LJIJJLI = aFLambdaS367S0000000_13;
            return aFLambdaS367S0000000_13;
        }
        return function1;
    }

    public final List<C0GRD> LJ() {
        List list = this.LJIIIIZZ;
        if (list == null) {
            List<C0GRD> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{BuiltInMaterialType.VIDEO, BuiltInMaterialType.IMAGE});
            this.LJIIIIZZ = listListOf;
            return listListOf;
        }
        return list;
    }

    public final InterfaceC567820M8r LIZIZ() {
        C567530M7o c567530M7o = this.LJIIL;
        if (c567530M7o == null) {
            List<? extends C0GRD> sourceTypesInFolder = this.LJIIJJI;
            if (sourceTypesInFolder == null) {
                sourceTypesInFolder = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{BuiltInMaterialType.VIDEO, BuiltInMaterialType.IMAGE});
                this.LJIIJJI = sourceTypesInFolder;
            }
            Context context = this.LIZIZ.invoke();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sourceTypesInFolder, "sourceTypesInFolder");
            C567530M7o c567530M7o2 = new C567530M7o(context, sourceTypesInFolder);
            this.LJIIL = c567530M7o2;
            return c567530M7o2;
        }
        return c567530M7o;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0M91] */
    public final C567890M8y LIZ() {
        C0M97 c0m92;
        Function0<? extends C0M97> function0 = this.LJIJI;
        if (function0 == null || (c0m92 = function0.invoke()) == null) {
            c0m92 = new C0M92(CollectionsKt__CollectionsKt.listOf((Object[]) new C0M99[]{C0M93.LIZ(), C0M93.LIZJ(), C0M93.LIZIZ()}));
        }
        final C567860M8v listIterableSource = LIZLLL();
        final Function1<C0GRD, C0M9W> iteratorIndexerProvider = LIZJ();
        Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
        Intrinsics.checkNotNullParameter(iteratorIndexerProvider, "iteratorIndexerProvider");
        final DefaultMaterialRepositoryReleaser defaultMaterialRepositoryReleaser = new DefaultMaterialRepositoryReleaser(this.LIZ);
        return new C567890M8y(listIterableSource, new C0M9B(listIterableSource, iteratorIndexerProvider, defaultMaterialRepositoryReleaser) { // from class: X.0M91
            public final InterfaceC567630M7y LIZ;
            public final Function1<C0GRD, C0M9W> LIZIZ;
            public final DefaultMaterialRepositoryReleaser LIZJ;

            @Override // X.C0M9B
            public final DefaultMaterialPublisher LIZ() {
                InterfaceC567630M7y listIterableSource2 = this.LIZ;
                C0M9W iteratorIndexer = this.LIZIZ.invoke(null);
                DefaultMaterialRepositoryReleaser releaser = this.LIZJ;
                Intrinsics.checkNotNullParameter(listIterableSource2, "listIterableSource");
                Intrinsics.checkNotNullParameter(iteratorIndexer, "iteratorIndexer");
                Intrinsics.checkNotNullParameter(releaser, "releaser");
                return new DefaultMaterialPublisher(new ALambdaS844S0100000_13(listIterableSource2, 26), iteratorIndexer, releaser);
            }

            {
                Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
                Intrinsics.checkNotNullParameter(iteratorIndexerProvider, "indexerProvider");
                Intrinsics.checkNotNullParameter(defaultMaterialRepositoryReleaser, "releaser");
                this.LIZ = listIterableSource;
                this.LIZIZ = iteratorIndexerProvider;
                this.LIZJ = defaultMaterialRepositoryReleaser;
            }
        }, c0m92, LIZJ(), new DefaultMaterialRepositoryReleaser(this.LIZ));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0M90] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0M8u] */
    public final C567860M8v LIZLLL() {
        C567900M8z c567900M8z = this.LJIIZILJ;
        if (c567900M8z == null) {
            Function0<? extends Context> function0 = this.LIZIZ;
            AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = this.LJIIJ;
            if (aFLambdaS367S0000000_13 == null) {
                aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(22);
                this.LJIIJ = aFLambdaS367S0000000_13;
            }
            ALambdaS287S0300000_13 aLambdaS287S0300000_13 = new ALambdaS287S0300000_13(this, (DefaultMaterialRepositoryFactory) function0, (Function0<? extends Context>) aFLambdaS367S0000000_13, (Function1<? super C0GRD, C567770M8m>) 1);
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 22);
            AFLambdaS310S0000000_13 imageQueryParamProvider = this.LJI;
            if (imageQueryParamProvider == null) {
                imageQueryParamProvider = AFLambdaS310S0000000_13.get$arr$(26);
            }
            AFLambdaS310S0000000_13 videoQueryParamProvider = this.LJII;
            if (videoQueryParamProvider == null) {
                videoQueryParamProvider = AFLambdaS310S0000000_13.get$arr$(27);
            }
            final Map<C0GRD, Function0<C0M96<InterfaceC568000M9j, C0IFC>>> map = this.LJIILL;
            ?? r2 = new C0M95<InterfaceC568000M9j, C0IFC>(map) { // from class: X.0M90
                public final Map<C0GRD, Function0<C0M96<InterfaceC568000M9j, C0IFC>>> LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(map, "fetcherBuilderMap");
                    this.LIZ = map;
                }

                @Override // X.C0M95
                public final C0M96<InterfaceC568000M9j, C0IFC> LIZ(C0GRD sourceType, C567770M8m materialRange) {
                    C0M96<InterfaceC568000M9j, C0IFC> c0m96Invoke;
                    Intrinsics.checkNotNullParameter(sourceType, "sourceType");
                    Intrinsics.checkNotNullParameter(materialRange, "materialRange");
                    Function0<C0M96<InterfaceC568000M9j, C0IFC>> function02 = this.LIZ.get(sourceType);
                    if (function02 != null && (c0m96Invoke = function02.invoke()) != null) {
                        return c0m96Invoke;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AlbumKit: FetcherProvider error, current source type is ");
                    sb.append(sourceType);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            };
            Intrinsics.checkNotNullParameter(imageQueryParamProvider, "imageQueryParamProvider");
            Intrinsics.checkNotNullParameter(videoQueryParamProvider, "videoQueryParamProvider");
            c567900M8z = new C567900M8z(aLambdaS287S0300000_13, aLambdaS844S0100000_13, imageQueryParamProvider, videoQueryParamProvider, r2);
            this.LJIIZILJ = c567900M8z;
        }
        C567850M8u c567850M8u = this.LJIJ;
        C567850M8u c567850M8u2 = c567850M8u;
        if (c567850M8u == null) {
            ?? r6 = new InterfaceC567830M8s() { // from class: X.0M8u
                public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 24));
                public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 23));

                @Override // X.InterfaceC567830M8s
                public final InterfaceC567750M8k LIZ(Class<? extends InterfaceC567750M8k> clazz) {
                    InterfaceC567750M8k interfaceC567750M8k;
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    if (Intrinsics.areEqual(clazz, C567790M8o.class)) {
                        interfaceC567750M8k = (InterfaceC567750M8k) this.LIZ.getValue();
                    } else {
                        if (Intrinsics.areEqual(clazz, C567800M8p.class)) {
                            interfaceC567750M8k = (InterfaceC567750M8k) this.LIZIZ.getValue();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AlbumKit: GroupStrategyProvider error, current clazz is ");
                        sb.append(clazz);
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                    if (interfaceC567750M8k != null) {
                        return interfaceC567750M8k;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AlbumKit: GroupStrategyProvider error, current clazz is ");
                    sb2.append(clazz);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    strRelease2.toString();
                    throw new IllegalArgumentException(strRelease2);
                }
            };
            this.LJIJ = r6;
            c567850M8u2 = r6;
        }
        DefaultCategoryStrategy defaultCategoryStrategy = this.LJIILIIL;
        if (defaultCategoryStrategy == null) {
            defaultCategoryStrategy = new DefaultCategoryStrategy();
            this.LJIILIIL = defaultCategoryStrategy;
        }
        InterfaceC567820M8r folderStrategy = LIZIZ();
        AFLambdaS310S0000000_13 broadcastSourceIndexerProvider = this.LJIJJ;
        if (broadcastSourceIndexerProvider == null) {
            broadcastSourceIndexerProvider = AFLambdaS310S0000000_13.get$arr$(28);
            this.LJIJJ = broadcastSourceIndexerProvider;
        }
        AFLambdaS367S0000000_13 materialRangeProvider = this.LJIIJ;
        if (materialRangeProvider == null) {
            materialRangeProvider = AFLambdaS367S0000000_13.get$arr$(22);
            this.LJIIJ = materialRangeProvider;
        }
        List<C0GRD> sourceTypesInAllMaterialSource = LJ();
        Map<Class<Object>, Function0<Object>> processorBuilderMap = this.LJIILLIIL;
        int i = this.LJIIIZ;
        Intrinsics.checkNotNullParameter(processorBuilderMap, "processorBuilderMap");
        Intrinsics.checkNotNullParameter(materialRangeProvider, "materialRangeProvider");
        Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
        Intrinsics.checkNotNullParameter(broadcastSourceIndexerProvider, "broadcastSourceIndexerProvider");
        Intrinsics.checkNotNullParameter(sourceTypesInAllMaterialSource, "sourceTypesInAllMaterialSource");
        return new C567860M8v(c567900M8z, processorBuilderMap, materialRangeProvider, c567850M8u2, defaultCategoryStrategy, folderStrategy, broadcastSourceIndexerProvider, sourceTypesInAllMaterialSource, i, this.LJIILJJIL);
    }

    public DefaultMaterialRepositoryFactory(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = AFLambdaS310S0000000_13.get$arr$(25);
        this.LIZJ = AFLambdaS353S0000000_1.get$arr$(25);
        this.LIZLLL = true;
        this.LJFF = InterfaceC567600M7v.LIZ;
        this.LJIILL = new LinkedHashMap();
        this.LJIILLIIL = new LinkedHashMap();
    }

    public C0I30 LJFF(boolean z, InterfaceC567600M7v cursorParseFilter) {
        Intrinsics.checkNotNullParameter(cursorParseFilter, "cursorParseFilter");
        return new C464410I2y(z, cursorParseFilter, this.LJIILJJIL, this.LJ);
    }
}
