package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C834890WiK;
import X.InterfaceC830340Waz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuConfLandScapeMoveDurationAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuConfPortraitMoveDurationAB;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$landscapeAdapterData$2;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$padAdapterData$2;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$portraitAdapterData$2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DanmakuConfigUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$landscapeAdapterData$2) new Function0<DanmakuConfigUtil$landscapeAdapterData$2.AnonymousClass1>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$landscapeAdapterData$2

        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$landscapeAdapterData$2$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC830340Waz {
            public final float LIZIZ = C834890WiK.LIZJ(17);
            public final long LIZJ = ((Number) DanmakuConfLandScapeMoveDurationAB.LIZ.getValue()).longValue();
            public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(;
            public final Lazy LJ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$landscapeAdapterData$2$1$regionSteps$2) ;
            public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, ;
            public final Lazy LJI = LazyKt__LazyJVMKt.lazy(;
            public final int LJII = 2;
            public final int LJIIIIZZ = 1;
            public final int LJIIIZ = 2;

            @Override // X.InterfaceC830340Waz
            public final List<Integer> LJJIII() {
                return null;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJII() {
                return this.LJIIIZ;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJIIIZ() {
                return this.LJII;
            }

            @Override // X.InterfaceC830340Waz
            public final long LJIJ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC830340Waz
            public final float LJIJI() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJJIJ() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC830340Waz
            public final List<String> LJ() {
                return (List) this.LJFF.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Float> LJI() {
                return (List) this.LJ.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Pair<Long, String>> LJIJJLI() {
                return (List) this.LJI.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Triple<Integer, Float, String>> LJIL() {
                return (List) this.LIZLLL.getValue();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AnonymousClass1 invoke() {
            return new AnonymousClass1();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$padAdapterData$2) new Function0<DanmakuConfigUtil$padAdapterData$2.AnonymousClass1>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$padAdapterData$2

        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$padAdapterData$2$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC830340Waz {
            public final float LIZIZ = C834890WiK.LIZJ(17);
            public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(;
            public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(;
            public final int LJ = 2;
            public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$padAdapterData$2$1$regionSteps$2) ;
            public final int LJI = 3;
            public final int LJII = 2;
            public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$padAdapterData$2$1$lineSteps$2) ;

            @Override // X.InterfaceC830340Waz
            public final long LJIJ() {
                return 5000L;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJII() {
                return this.LJII;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJIIIZ() {
                return this.LJ;
            }

            @Override // X.InterfaceC830340Waz
            public final float LJIJI() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJJIJ() {
                return this.LJI;
            }

            @Override // X.InterfaceC830340Waz
            public final List<Float> LJI() {
                return (List) this.LJFF.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Pair<Long, String>> LJIJJLI() {
                return (List) this.LIZLLL.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Triple<Integer, Float, String>> LJIL() {
                return (List) this.LIZJ.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Integer> LJJIII() {
                return (List) this.LJIIIIZZ.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<String> LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AnonymousClass1 invoke() {
            return new AnonymousClass1();
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$portraitAdapterData$2) new Function0<DanmakuConfigUtil$portraitAdapterData$2.AnonymousClass1>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$portraitAdapterData$2

        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil$portraitAdapterData$2$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC830340Waz {
            public final long LIZIZ = ((Number) DanmakuConfPortraitMoveDurationAB.LIZ.getValue()).longValue();
            public final float LIZJ = C834890WiK.LIZJ(15);
            public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(;
            public final Lazy LJ = LazyKt__LazyJVMKt.lazy(;
            public final int LJFF = 2;
            public final Lazy LJI = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$portraitAdapterData$2$1$regionSteps$2) ;
            public final int LJII = 2;
            public final int LJIIIIZZ = 2;
            public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((DanmakuConfigUtil$portraitAdapterData$2$1$lineSteps$2) ;

            @Override // X.InterfaceC830340Waz
            public final int LJII() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJIIIZ() {
                return this.LJFF;
            }

            @Override // X.InterfaceC830340Waz
            public final long LJIJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC830340Waz
            public final float LJIJI() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC830340Waz
            public final int LJJIJ() {
                return this.LJII;
            }

            @Override // X.InterfaceC830340Waz
            public final List<Float> LJI() {
                return (List) this.LJI.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Pair<Long, String>> LJIJJLI() {
                return (List) this.LJ.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Triple<Integer, Float, String>> LJIL() {
                return (List) this.LIZLLL.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<Integer> LJJIII() {
                return (List) this.LJIIIZ.getValue();
            }

            @Override // X.InterfaceC830340Waz
            public final List<String> LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AnonymousClass1 invoke() {
            return new AnonymousClass1();
        }
    });
}
