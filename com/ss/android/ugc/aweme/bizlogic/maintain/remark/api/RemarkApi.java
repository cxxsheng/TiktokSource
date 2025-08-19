package com.ss.android.ugc.aweme.bizlogic.maintain.remark.api;

import X.C19314110aW;
import X.C19343610fH;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.remark.model.RemarkTipsResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RemarkApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(106));

    public interface Api {
        @GET("/aweme/v1/user/remark/tips/")
        Observable<RemarkTipsResponse> getRemarkTips(@Query("uid") String str, @Query("enable_address_book") int i, @Query("enable_greeting") int i2, @Query("enable_mate_apply_msg") int i3, @Query("address_book_access") int i4, @Query("enter_from") String str2);
    }

    public static Observable LIZ(String uid, C19314110aW params) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(params, "params");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean z = params.LIZ;
        boolean z2 = params.LIZIZ;
        boolean z3 = params.LIZJ;
        return ((Api) value).getRemarkTips(uid, z ? 1 : 0, z2 ? 1 : 0, z3 ? 1 : 0, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), params.LIZLLL);
    }
}
