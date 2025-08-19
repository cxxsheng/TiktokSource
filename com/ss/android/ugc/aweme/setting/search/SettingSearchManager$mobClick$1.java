package com.ss.android.ugc.aweme.setting.search;

import X.C2244361Cm7;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.search.SettingSearchManager$mobClick$1", f = "SettingSearchManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class SettingSearchManager$mobClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $keyWord;
    public final /* synthetic */ C2244361Cm7 $settingSearchOptionResult;
    public int label;
    public final /* synthetic */ SettingSearchManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingSearchManager$mobClick$1(C2244361Cm7 c2244361Cm7, SettingSearchManager settingSearchManager, String str, Continuation<? super SettingSearchManager$mobClick$1> continuation) {
        super(2, continuation);
        this.$settingSearchOptionResult = c2244361Cm7;
        this.this$0 = settingSearchManager;
        this.$keyWord = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingSearchManager$mobClick$1(this.$settingSearchOptionResult, this.this$0, this.$keyWord, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object second;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2244361Cm7 c2244361Cm7 = this.$settingSearchOptionResult;
            String str = c2244361Cm7.LIZ;
            Pair pairLIZJ = SettingSearchManager.LIZJ(this.this$0.LJIIJ, c2244361Cm7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$settingSearchOptionResult.LJ.getValue());
            sb.append(',');
            String str2 = null;
            if (pairLIZJ != null) {
                second = pairLIZJ.getSecond();
            } else {
                second = null;
            }
            sb.append(second);
            String strRelease = StringBuilderCache.release(sb);
            String str3 = this.$keyWord;
            if (pairLIZJ != null) {
                str2 = (String) pairLIZJ.getFirst();
            }
            C2251331CxM.LIZJ("click", str3, str2, str, strRelease);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
