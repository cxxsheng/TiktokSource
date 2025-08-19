package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C20982083t;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public interface CKTemplateServerFormatApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CKTemplateServerFormatApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(491));
    }

    @GET("/aweme/v1/format/input/")
    Object getGeneralPostInfo(@Query("format_list") String str, Continuation<? super C20982083t> continuation);
}
