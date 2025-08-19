package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C0KPY;
import X.C521110KPa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.List;
import java.util.NavigableMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager$onChatCreate$1", f = "AutoEmojiUselessKeywordCacheManager.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AutoEmojiUselessKeywordCacheManager$onChatCreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0KPY $dao;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiUselessKeywordCacheManager$onChatCreate$1(C0KPY c0kpy, Continuation<? super AutoEmojiUselessKeywordCacheManager$onChatCreate$1> continuation) {
        super(2, continuation);
        this.$dao = c0kpy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEmojiUselessKeywordCacheManager$onChatCreate$1(this.$dao, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager$onChatCreate$1$1", f = "AutoEmojiUselessKeywordCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager$onChatCreate$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<C521110KPa> $entities;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<C521110KPa> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$entities = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$entities, continuation);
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
                for (C521110KPa c521110KPa : this.$entities) {
                    ((HashMap) AutoEmojiUselessKeywordCacheManager.LJI).put(c521110KPa.LIZ, c521110KPa);
                    NavigableMap<Long, String> navigableMap = AutoEmojiUselessKeywordCacheManager.LJII;
                    long j = AutoEmojiUselessKeywordCacheManager.LJIIJ;
                    AutoEmojiUselessKeywordCacheManager.LJIIJ = 1 + j;
                    navigableMap.put(Boxing.boxLong(j), c521110KPa.LIZ);
                }
                AutoEmojiUselessKeywordCacheManager.LJIIIIZZ = true;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
                List<C521110KPa> listLIZIZ = this.$dao.LIZIZ(AutoEmojiUselessKeywordCacheManager.LIZJ);
                IMModuleTag iMModuleTag = AutoEmojiUselessKeywordCacheManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loaded ");
                sb.append(listLIZIZ.size());
                sb.append(" items");
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(listLIZIZ, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.AutoEmojiUselessKeywordCacheManager$onChatCreate$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJFF(AutoEmojiUselessKeywordCacheManager.LIZ, e);
        }
        return Unit.INSTANCE;
    }
}
