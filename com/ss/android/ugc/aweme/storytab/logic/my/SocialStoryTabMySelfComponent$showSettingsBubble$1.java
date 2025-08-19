package com.ss.android.ugc.aweme.storytab.logic.my;

import X.C2253271D1e;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.logic.my.SocialStoryTabMySelfComponent$showSettingsBubble$1", f = "SocialStoryTabMySelfComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialStoryTabMySelfComponent$showSettingsBubble$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isDestroyed;
    public final /* synthetic */ boolean $isTabSelected;
    public int label;
    public final /* synthetic */ SocialStoryTabMySelfComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialStoryTabMySelfComponent$showSettingsBubble$1(boolean z, boolean z2, SocialStoryTabMySelfComponent socialStoryTabMySelfComponent, Continuation<? super SocialStoryTabMySelfComponent$showSettingsBubble$1> continuation) {
        super(2, continuation);
        this.$isDestroyed = z;
        this.$isTabSelected = z2;
        this.this$0 = socialStoryTabMySelfComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialStoryTabMySelfComponent$showSettingsBubble$1(this.$isDestroyed, this.$isTabSelected, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$isDestroyed && this.$isTabSelected) {
                this.this$0.getClass();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skip show bubble, isDestroyed:");
                sb.append(this.$isDestroyed);
                sb.append(", isTabSelected:");
                sb.append(this.$isTabSelected);
                C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
