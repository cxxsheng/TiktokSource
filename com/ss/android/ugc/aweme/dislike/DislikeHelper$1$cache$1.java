package com.ss.android.ugc.aweme.dislike;

import X.C2319008w5;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.dislike.DislikeHelper$1$cache$1", f = "DislikeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DislikeHelper$1$cache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RenamedLruCache<String, Long>>, Object> {
    public int label;

    public DislikeHelper$1$cache$1(Continuation<? super DislikeHelper$1$cache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DislikeHelper$1$cache$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RenamedLruCache<String, Long>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Type type = new TypeToken<RenamedLruCache<String, Long>>() { // from class: X.088L
                }.getType();
                Keva keva = DislikeHelper.LIZ;
                String string = DislikeHelper.LIZ.getString("dislike_author", "{}");
                if (string != null && !Intrinsics.areEqual(string, "{}")) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "\"lock\":{}", false, 2, (Object) null)) {
                        C2319008w5 c2319008w5 = (C2319008w5) new Gson().fromJson(string, C2319008w5.class);
                        RenamedLruCache renamedLruCache = new RenamedLruCache(c2319008w5.LIZ);
                        for (Map.Entry<String, Long> entry : c2319008w5.LIZIZ.entrySet()) {
                            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                            Map.Entry<String, Long> entry2 = entry;
                            String key = entry2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                            Long value = entry2.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                            renamedLruCache.put(key, value);
                        }
                        return renamedLruCache;
                    }
                    Object objFromJson = new Gson().fromJson(string, type);
                    Intrinsics.checkNotNull(objFromJson);
                    return (RenamedLruCache) objFromJson;
                }
                return new RenamedLruCache(50);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dis1.DislikeHelper$1$cache$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                return new RenamedLruCache(50);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
