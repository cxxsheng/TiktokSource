package com.ss.android.ugc.aweme.discover;

import X.C1105340elF;
import X.C20846816b9;
import Y.AConsumerS112S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class StarListHelper {
    public static final IStarListApi LIZ = (IStarListApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(IStarListApi.class);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07oO] */
    public static void LIZIZ() {
        List<C20846816b9> list = C1105340elF.LIZ;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        arrayList.clear();
        LIZ.report(new Object(mutableList) { // from class: X.07oO

            @SerializedName("reports")
            public final List<C20846816b9> LIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C2016507oO) && Intrinsics.areEqual(this.LIZ, ((C2016507oO) obj).LIZ);
            }

            public final int hashCode() {
                List<C20846816b9> list2 = this.LIZ;
                if (list2 == null) {
                    return 0;
                }
                return list2.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StarData(data=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = mutableList;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Z2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(292), 39));
    }

    public static void LIZ(FeedParam param, Aweme aweme, C20846816b9 model) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(model, "model");
        if (AccountProxyService.userService().isLogin() && aweme.isReportAction()) {
            ((ArrayList) C1105340elF.LIZ).add(model);
        }
    }
}
