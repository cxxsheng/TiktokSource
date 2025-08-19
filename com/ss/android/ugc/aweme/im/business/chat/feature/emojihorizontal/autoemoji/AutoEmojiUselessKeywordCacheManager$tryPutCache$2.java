package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C0KPY;
import X.C1866710yZG;
import X.C521110KPa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager$tryPutCache$2", f = "AutoEmojiUselessKeywordCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AutoEmojiUselessKeywordCacheManager$tryPutCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C521110KPa $entity;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiUselessKeywordCacheManager$tryPutCache$2(C521110KPa c521110KPa, Continuation<? super AutoEmojiUselessKeywordCacheManager$tryPutCache$2> continuation) {
        super(2, continuation);
        this.$entity = c521110KPa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEmojiUselessKeywordCacheManager$tryPutCache$2(this.$entity, continuation);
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
            C0KPY c0kpyLIZ = AutoEmojiUselessKeywordCacheManager.LIZ();
            if (c0kpyLIZ == null) {
                return Unit.INSTANCE;
            }
            try {
                c0kpyLIZ.LJ(this.$entity);
                C1866710yZG.LJFF("auto_emoji_useless_keyword_cache_trim", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("size", String.valueOf(c0kpyLIZ.LIZLLL()))));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.AutoEmojiUselessKeywordCacheManager$tryPutCache$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LJFF(AutoEmojiUselessKeywordCacheManager.LIZ, e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
