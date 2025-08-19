package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.filter;

import X.C0RQX;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public final class InsertEffectFilter {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(612));

    public static abstract class FilterLogic {
        public final Function1<Effect, Boolean> LIZ;

        public FilterLogic() {
            throw null;
        }

        public static final class AIGCSticker extends FilterLogic {
            public static final AIGCSticker LIZIZ = new AIGCSticker();

            public AIGCSticker() {
                super(AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.filter.InsertEffectFilter$FilterLogic$AIGCSticker$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isAICreationProp", "isAICreationProp(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJIIIZ(effect));
                }
            }
        }

        public static final class OutputVideoAIGCSticker extends FilterLogic {
            public static final OutputVideoAIGCSticker LIZIZ = new OutputVideoAIGCSticker();

            public OutputVideoAIGCSticker() {
                super(AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.filter.InsertEffectFilter$FilterLogic$OutputVideoAIGCSticker$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "outputVideoAIGC", "outputVideoAIGC(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJJJJI(effect));
                }
            }
        }

        public static final class SyncAIGCSticker extends FilterLogic {
            public static final SyncAIGCSticker LIZIZ = new SyncAIGCSticker();

            public SyncAIGCSticker() {
                super(AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.filter.InsertEffectFilter$FilterLogic$SyncAIGCSticker$1, reason: invalid class name */
            /* loaded from: classes54.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isSyncAIEffect", "isSyncAIEffect(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJJIJLIJ(effect));
                }
            }
        }

        public FilterLogic(Function1 function1) {
            this.LIZ = function1;
        }
    }
}
