package com.ss.android.ugc.aweme.tools.infini.aienhance.logic;

import X.AbstractC1376490loa;
import X.C1376410loS;
import X.C1376440loV;
import X.C1376450loW;
import X.C1G59;
import X.C765390TtW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectOnly$job$1", f = "AIEnhanceDataManager.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class AIEnhanceDataManager$downloadEffectOnly$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aipCache;
    public final /* synthetic */ C1376410loS $input;
    public int label;
    public final /* synthetic */ AIEnhanceDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIEnhanceDataManager$downloadEffectOnly$job$1(C1376410loS c1376410loS, AIEnhanceDataManager aIEnhanceDataManager, String str, Continuation<? super AIEnhanceDataManager$downloadEffectOnly$job$1> continuation) {
        super(2, continuation);
        this.$input = c1376410loS;
        this.this$0 = aIEnhanceDataManager;
        this.$aipCache = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIEnhanceDataManager$downloadEffectOnly$job$1(this.$input, this.this$0, this.$aipCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long reqTimeoutInS = AIEnhanceSwitch.LIZ().getReqTimeoutInS() * 1000;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$input, this.$aipCache, null);
                this.label = 1;
                if (TimeoutKt.withTimeout(reqTimeoutInS, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.log1.AIEnhanceDataManager$downloadEffectOnly$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765390TtW c765390TtW = C765390TtW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downloadEffectOnly] error, input: ");
            sb.append(this.$input);
            sb.append(", error: ");
            sb.append(e.getMessage());
            C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
            this.this$0.LJIIIZ(this.$input, e);
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectOnly$job$1$1", f = "AIEnhanceDataManager.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager$downloadEffectOnly$job$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aipCache;
        public final /* synthetic */ C1376410loS $input;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AIEnhanceDataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIEnhanceDataManager aIEnhanceDataManager, C1376410loS c1376410loS, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIEnhanceDataManager;
            this.$input = c1376410loS;
            this.$aipCache = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$input, this.$aipCache, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C1376440loV c1376440loV;
            C1376450loW c1376450loW;
            String message;
            Throwable th;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AIEnhanceDataManager$downloadEffectOnly$job$1$1$effectDeferred$1(this.this$0, this.$input, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AbstractC1376490loa abstractC1376490loa = (AbstractC1376490loa) obj;
            if (abstractC1376490loa instanceof C1376440loV) {
                c1376440loV = (C1376440loV) abstractC1376490loa;
            } else {
                c1376440loV = null;
            }
            if (abstractC1376490loa instanceof C1376450loW) {
                c1376450loW = (C1376450loW) abstractC1376490loa;
            } else {
                c1376450loW = null;
            }
            this.this$0.LJII().remove(this.$input.LIZIZ);
            if (c1376440loV != null) {
                List<Effect> list = c1376440loV.LIZ;
                if (list != null) {
                    this.this$0.LJI.put(this.$input.LIZIZ, list);
                }
                AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel = new AIEnhanceApplyResourceModel(this.$input.LIZJ, c1376440loV.LIZ, this.$aipCache);
                C765390TtW c765390TtW = C765390TtW.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadEffectOnly] input: ");
                sb.append(this.$input);
                sb.append(", result: ");
                sb.append(aIEnhanceApplyResourceModel);
                C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
                this.this$0.LJIIJ(this.$input.LIZIZ, aIEnhanceApplyResourceModel);
            } else {
                C765390TtW c765390TtW2 = C765390TtW.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[downloadEffectOnly] failed, input: ");
                sb2.append(this.$input);
                sb2.append(", error: ");
                if (c1376450loW != null && (th2 = c1376450loW.LIZ) != null) {
                    message = th2.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                C1G59.LJI(c765390TtW2, StringBuilderCache.release(sb2));
                AIEnhanceDataManager aIEnhanceDataManager = this.this$0;
                C1376410loS c1376410loS = this.$input;
                if (c1376450loW != null) {
                    th = c1376450loW.LIZ;
                } else {
                    th = null;
                }
                aIEnhanceDataManager.LJIIIZ(c1376410loS, th);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[downloadEffectOnly] filePath: ");
            sb3.append(this.$input.LIZIZ);
            AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb3), null);
            AIEnhancePerfHelper.LIZ("[downloadEffectOnly]", this.$input.LIZLLL);
            return Unit.INSTANCE;
        }
    }
}
