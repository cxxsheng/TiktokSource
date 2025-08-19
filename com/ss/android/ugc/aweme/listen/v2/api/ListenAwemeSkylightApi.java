package com.ss.android.ugc.aweme.listen.v2.api;

import X.C084J;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public interface ListenAwemeSkylightApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ListenAwemeSkylightApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(610));
    }

    @GET("/aweme/v1/listen/video/classification/")
    @Priority(3)
    Single<C084J> getSkylightItems();
}
