package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import com.bytedance.im.core.model.Conversation;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1", f = "Mention2GroupViewModel.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends List<? extends Conversation>, ? extends Set<? extends Long>>>, Object> {
    public final /* synthetic */ Boolean $isChecked;
    public final /* synthetic */ Ref.BooleanRef $isHide;
    public final /* synthetic */ String $uid;
    public int label;
    public final /* synthetic */ Mention2GroupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1(Mention2GroupViewModel mention2GroupViewModel, String str, Boolean bool, Ref.BooleanRef booleanRef, Continuation<? super Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = mention2GroupViewModel;
        this.$uid = str;
        this.$isChecked = bool;
        this.$isHide = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1(this.this$0, this.$uid, this.$isChecked, this.$isHide, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends Conversation>, ? extends Set<? extends Long>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends List<? extends Conversation>, ? extends Set<Long>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends List<? extends Conversation>, ? extends Set<Long>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r4
      0x0077: PHI (r4v4 com.ss.android.ugc.aweme.profile.model.User) = (r4v2 com.ss.android.ugc.aweme.profile.model.User), (r4v5 com.ss.android.ugc.aweme.profile.model.User) binds: [B:21:0x0075, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0Kk1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
