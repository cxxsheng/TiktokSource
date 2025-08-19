package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C2255561D9z;
import X.C532140KnB;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class VisualSpeechApi implements CoroutineScope {
    public static final VisualSpeechApi b = new VisualSpeechApi();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(154));
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.MainScope();

    public interface API {
        @GET("/aweme/v1/video/transcribe/")
        Object queryParagraphs(@Query("item_id") String str, Continuation<? super C532140KnB> continuation);

        @POST("/aweme/v1/transcribe/update/permission/")
        Object updatePermission(@Query("item_id") String str, @Query("allow_transcribe") int i, Continuation<? super C532140KnB> continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public final void LIZ(Aweme aweme, int i, C2255561D9z consumer) {
        String aid;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VisualSpeechApi$updatePermission$1(aid, i, consumer, null), 2, null);
    }
}
