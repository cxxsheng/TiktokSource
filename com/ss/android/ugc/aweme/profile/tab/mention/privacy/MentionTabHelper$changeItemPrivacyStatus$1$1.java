package com.ss.android.ugc.aweme.profile.tab.mention.privacy;

import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionTabHelper;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.mention.privacy.MentionTabHelper$changeItemPrivacyStatus$1$1", f = "MentionTabHelper.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MentionTabHelper$changeItemPrivacyStatus$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ MentionDetailFeedViewModel $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionTabHelper$changeItemPrivacyStatus$1$1(MentionDetailFeedViewModel mentionDetailFeedViewModel, Aweme aweme, Continuation<? super MentionTabHelper$changeItemPrivacyStatus$1$1> continuation) {
        super(2, continuation);
        this.$it = mentionDetailFeedViewModel;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MentionTabHelper$changeItemPrivacyStatus$1$1(this.$it, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<Integer> stateFlow = this.$it.f;
            final Aweme aweme = this.$aweme;
            FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.095h
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iIntValue = ((Number) obj2).intValue();
                    if (!MentionTabHelper.LIZ) {
                        return Unit.INSTANCE;
                    }
                    MentionTabHelper.LIZ = false;
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            aweme.setMentionItemStatus(0);
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "作品已展示");
                        }
                    } else {
                        aweme.setMentionItemStatus(1);
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "作品已隐藏");
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
