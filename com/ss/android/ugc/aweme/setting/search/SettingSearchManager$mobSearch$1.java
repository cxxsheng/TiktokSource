package com.ss.android.ugc.aweme.setting.search;

import X.C2251331CxM;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.search.SettingSearchManager$mobSearch$1", f = "SettingSearchManager.kt", i = {0}, l = {376}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes30.dex */
public final class SettingSearchManager$mobSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $keyWord;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SettingSearchManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingSearchManager$mobSearch$1(SettingSearchManager settingSearchManager, String str, Continuation<? super SettingSearchManager$mobSearch$1> continuation) {
        super(2, continuation);
        this.this$0 = settingSearchManager;
        this.$keyWord = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SettingSearchManager$mobSearch$1 settingSearchManager$mobSearch$1 = new SettingSearchManager$mobSearch$1(this.this$0, this.$keyWord, continuation);
        settingSearchManager$mobSearch$1.L$0 = obj;
        return settingSearchManager$mobSearch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            long jIntValue = ((Number) SettingSearchTrackDelay.LIZ.getValue()).intValue();
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(jIntValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
        if (job == null || !job.isCancelled()) {
            z = false;
        }
        if (z) {
            this.this$0.LJIIJJI = null;
            C2251331CxM.LIZIZ("延迟上报取消成功1");
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上报搜索成功");
        sb.append(this.$keyWord);
        C2251331CxM.LIZIZ(StringBuilderCache.release(sb));
        String str2 = this.$keyWord;
        Pair pairLIZJ = SettingSearchManager.LIZJ(this.this$0.LJIIJ, null);
        if (pairLIZJ != null) {
            str = (String) pairLIZJ.getFirst();
        } else {
            str = null;
        }
        C2251331CxM.LIZJ("search", str2, str, null, null);
        this.this$0.LJIIJJI = null;
        return Unit.INSTANCE;
    }
}
