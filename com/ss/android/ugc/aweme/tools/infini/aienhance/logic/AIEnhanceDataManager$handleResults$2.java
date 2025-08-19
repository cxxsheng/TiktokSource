package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.AbstractC1376480loZ;
import X.AbstractC1376490loa;
import X.C1376410loS;
import X.C1376440loV;
import X.C1376450loW;
import X.C1376460loX;
import X.C1376470loY;
import X.C1993807kj;
import X.C1G59;
import X.C765390TtW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$handleResults$2", f = "AIEnhanceDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$handleResults$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1376480loZ $aipResult;
    public final /* synthetic */ AbstractC1376490loa $effectResult;
    public final /* synthetic */ C1376410loS $input;
    public int label;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$handleResults$2(AbstractC1376480loZ abstractC1376480loZ, AbstractC1376490loa abstractC1376490loa, AIEnhanceDataManager aIEnhanceDataManager, C1376410loS c1376410loS, Continuation<? super AIEnhanceDataManager$handleResults$2> continuation) {
        super(2, continuation);
        this.$aipResult = abstractC1376480loZ;
        this.$effectResult = abstractC1376490loa;
        this.this$0 = aIEnhanceDataManager;
        this.$input = c1376410loS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$handleResults$2(this.$aipResult, this.$effectResult, this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1376470loY c1376470loY;
        C1376440loV c1376440loV;
        C1376460loX c1376460loX;
        C1376450loW c1376450loW;
        Object message;
        ?? r0;
        Throwable th;
        C1993807kj c1993807kj;
        C1993807kj c1993807kj2;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC1376480loZ abstractC1376480loZ = this.$aipResult;
            AigcException aigcException = null;
            str = null;
            String str2 = null;
            if (abstractC1376480loZ instanceof C1376470loY) {
                c1376470loY = (C1376470loY) abstractC1376480loZ;
            } else {
                c1376470loY = null;
            }
            AbstractC1376490loa abstractC1376490loa = this.$effectResult;
            if (abstractC1376490loa instanceof C1376440loV) {
                c1376440loV = (C1376440loV) abstractC1376490loa;
            } else {
                c1376440loV = null;
            }
            if (abstractC1376480loZ instanceof C1376460loX) {
                c1376460loX = (C1376460loX) abstractC1376480loZ;
            } else {
                c1376460loX = null;
            }
            if (abstractC1376490loa instanceof C1376450loW) {
                c1376450loW = (C1376450loW) abstractC1376490loa;
            } else {
                c1376450loW = null;
            }
            this.this$0.LJII().remove(this.$input.LIZIZ);
            if (c1376470loY != null && (c1993807kj2 = c1376470loY.LIZ) != null && (str = c1993807kj2.LIZ) != null) {
                this.this$0.LJFF.put(this.$input.LIZIZ, str);
            }
            if (c1376440loV != null) {
                List<Effect> list = c1376440loV.LIZ;
                if (list != null) {
                    this.this$0.LJI.put(this.$input.LIZIZ, list);
                }
                AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel = this.$input.LIZJ;
                List<Effect> list2 = c1376440loV.LIZ;
                if (c1376470loY != null && (c1993807kj = c1376470loY.LIZ) != null) {
                    str2 = c1993807kj.LIZ;
                }
                this.this$0.LJIIJ(this.$input.LIZIZ, new AIEnhanceApplyResourceModel(aigcEnhanceAlgorithmModel, list2, str2));
            } else {
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[handleResults] failed, input: ");
                sb.append(this.$input);
                sb.append(", error: ");
                if (c1376450loW == null || (th = c1376450loW.LIZ) == null || (message = th.getMessage()) == null) {
                    if (c1376460loX != null) {
                        message = c1376460loX.LIZ;
                    } else {
                        message = null;
                    }
                }
                sb.append(message);
                C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
                AIEnhanceDataManager aIEnhanceDataManager = this.this$0;
                C1376410loS c1376410loS = this.$input;
                if (c1376450loW != null && (r0 = c1376450loW.LIZ) != null) {
                    aigcException = r0;
                } else if (c1376460loX != null) {
                    aigcException = c1376460loX.LIZ;
                }
                aIEnhanceDataManager.LJIIIZ(c1376410loS, aigcException);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
