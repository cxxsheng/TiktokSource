package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$preloadRecommendFriendInfoUsers$1", f = "IMUserPreloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserPreloader$preloadRecommendFriendInfoUsers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<RecommendFriendsInfo> $recommendFriendsInfoList;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserPreloader$preloadRecommendFriendInfoUsers$1(List<? extends RecommendFriendsInfo> list, String str, Continuation<? super IMUserPreloader$preloadRecommendFriendInfoUsers$1> continuation) {
        super(2, continuation);
        this.$recommendFriendsInfoList = list;
        this.$source = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserPreloader$preloadRecommendFriendInfoUsers$1(this.$recommendFriendsInfoList, this.$source, continuation);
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
            List<RecommendFriendsInfo> list = this.$recommendFriendsInfoList;
            String str = this.$source;
            for (RecommendFriendsInfo recommendFriendsInfo : list) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("-IMUserPreloader-preloadIMUser");
                c0ff8.LIZJ(StringBuilderCache.release(sb));
                String strLJIIL = recommendFriendsInfo.LJIIL();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = strLJIIL;
                IMUserRepository.LJJIFFI(userRequestParam);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
