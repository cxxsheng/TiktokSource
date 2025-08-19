package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.InterfaceC548090LUu;
import androidx.lifecycle.LifecycleCoroutineScope;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $increment;
    public final /* synthetic */ int $maxProgress;
    public final /* synthetic */ Integer $targetProgress;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, int i, Integer num, int i2, Continuation<? super GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$increment = i;
        this.$targetProgress = num;
        this.$maxProgress = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2(this.this$0, this.$increment, this.$targetProgress, this.$maxProgress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Job jobLaunch$default;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!SmartChapterOptExperiment.LIZIZ() && !SmartChapterOptExperiment.LIZ()) {
                GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
                int i = this.$increment;
                Integer num = this.$targetProgress;
                int i2 = this.$maxProgress;
                int i3 = generateSmartChapterWithFlowHelper.LJJIFFI;
                if (i3 <= i2) {
                    if (num != null) {
                        if (i3 < num.intValue()) {
                            GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper, num.intValue(), 0L, 6);
                        }
                    } else {
                        int i4 = i + i3;
                        if (i4 > i2) {
                            GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper, i2, 0L, 6);
                        } else {
                            GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper, i4, 0L, 6);
                        }
                    }
                }
            } else {
                GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper2 = this.this$0;
                int i5 = this.$increment;
                Integer num2 = this.$targetProgress;
                int i6 = this.$maxProgress;
                int iIntValue = generateSmartChapterWithFlowHelper2.LJJIFFI;
                if (iIntValue <= i6) {
                    if (num2 != null) {
                        if (iIntValue < num2.intValue()) {
                            iIntValue = num2.intValue();
                            GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper2, iIntValue, 200L, 4);
                        }
                    } else {
                        iIntValue += i5;
                        if (iIntValue > i6) {
                            iIntValue = i6;
                        }
                        if (iIntValue == i6) {
                            j = 300;
                        } else {
                            j = 500;
                        }
                        GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper2, iIntValue, j, 4);
                    }
                    generateSmartChapterWithFlowHelper2.LJIJJLI = iIntValue;
                    Job job = generateSmartChapterWithFlowHelper2.LJIL;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    if (generateSmartChapterWithFlowHelper2.LJIJJLI < i6) {
                        LifecycleCoroutineScope lifecycleCoroutineScope = generateSmartChapterWithFlowHelper2.LJJIII;
                        if (lifecycleCoroutineScope == null) {
                            jobLaunch$default = null;
                        } else {
                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1(generateSmartChapterWithFlowHelper2, i6, null), 3, null);
                        }
                        generateSmartChapterWithFlowHelper2.LJIL = jobLaunch$default;
                    }
                }
            }
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper3 = this.this$0;
            InterfaceC548090LUu interfaceC548090LUu = generateSmartChapterWithFlowHelper3.LIZJ;
            if (interfaceC548090LUu == null) {
                return null;
            }
            interfaceC548090LUu.OP0(generateSmartChapterWithFlowHelper3.LJJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
