package com.bytedance.android.ug.expore;

import X.C463200HzH;
import X.C463690I0e;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.SysSuggestionService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ug.expore.ExploreServiceImpl$onDeeplinkOpen$1", f = "ExploreServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ExploreServiceImpl$onDeeplinkOpen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ Uri $uri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreServiceImpl$onDeeplinkOpen$1(Uri uri, Intent intent, Continuation<? super ExploreServiceImpl$onDeeplinkOpen$1> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExploreServiceImpl$onDeeplinkOpen$1(this.$uri, this.$intent, continuation);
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
            int i = UserEngagementManager.LIZ;
            Uri uri = this.$uri;
            Intent intent = this.$intent;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(intent, "intent");
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uri：");
                sb.append(uri);
                Log.d("UserEngagementManager", StringBuilderCache.release(sb));
                String queryParameter = uri.getQueryParameter("launch_mode");
                if (queryParameter != null && Intrinsics.areEqual(queryParameter, "os_suggest")) {
                    SysSuggestionService sysSuggestionServiceLIZIZ = C463200HzH.LIZ.LIZIZ();
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sysSuggestionServiceLIZIZ.onSysSuggestionClick(string, null);
                    C463690I0e.LIZ(this.$intent, this.$uri);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.use22", "hsys2sug1uriop", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deviceInfo：");
                sb2.append(e.getStackTrace());
                Log.e("UserEngagementManager", StringBuilderCache.release(sb2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
