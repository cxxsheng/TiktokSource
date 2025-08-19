package com.ss.android.ugc.aweme.user.trusted;

import X.C0VE2;
import X.C20998084j;
import X.C795410V2a;
import X.C798510VDy;
import X.C798520VDz;
import Y.AContinuationS305S0200000_19;
import Y.AContinuationS668S0100000_19;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.account.business.experiment.OneKeyRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import retrofit2.http.Field;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public final class TrustedEnvApi {
    public static final Lazy LIZ;
    public static final EndPoints LIZIZ;

    public interface EndPoints {
        @FormUrlEncoded
        @POST("/passport/device/trust_users/")
        Task<C0VE2> fetchTrustedUsers(@Header("x-tt-request-tag") String str, @Field("last_sec_user_id") String str2, @Field("d_ticket") String str3, @Field("last_login_way") Integer num, @Field("last_login_time") Long l, @Field("last_login_platform") String str4, @Field("last_login_list") String str5);

        @POST("/passport/user/device_record_status/get/")
        Task<C20998084j> getLoginHistoryFeatureState(@Header("x-tt-request-tag") String str);

        @FormUrlEncoded
        @POST("/passport/user/device_record_status/set/")
        Task<C20998084j> setLoginHistoryFeatureState(@Field("user_device_record_status") int i);
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(968));
        LIZ = lazy;
        LIZIZ = (EndPoints) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder((String) lazy.getValue()).build().create(EndPoints.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi$fetchTrustedUsers$providerAdapter$1, com.ss.android.ugc.quota.IBDNetworkTagContextProvider] */
    public static void LIZ(LifecycleOwner owner, List trustedUserList, boolean z, Function1 callback) {
        Task<C0VE2> taskFetchTrustedUsers;
        Object obj;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(trustedUserList, "trustedUserList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((ArrayList) trustedUserList).isEmpty()) {
            return;
        }
        ?? r10 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi$fetchTrustedUsers$providerAdapter$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        C795410V2a c795410V2a = (C795410V2a) CollectionsKt___CollectionsKt.first(trustedUserList);
        String strLIZLLL = c795410V2a.LIZLLL();
        String strLIZ = c795410V2a.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLJ = c795410V2a.LJ();
        long jLIZIZ = c795410V2a.LIZIZ();
        String strLIZJ = c795410V2a.LIZJ();
        if (OneKeyRelatedRequestUseSaaSOpt.LIZ()) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(owner), null, null, new TrustedEnvApi$fetchTrustedUsers$task$1(strLIZLLL, strLIZ, iLJ, jLIZIZ, strLIZJ, trustedUserList, r10, taskCompletionSource, null), 3, null);
            taskFetchTrustedUsers = taskCompletionSource.getTask();
            Intrinsics.checkNotNull(taskFetchTrustedUsers);
        } else {
            EndPoints endPoints = LIZIZ;
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(r10).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            taskFetchTrustedUsers = endPoints.fetchTrustedUsers((String) second, strLIZLLL, strLIZ, Integer.valueOf(iLJ), Long.valueOf(jLIZIZ), strLIZJ, GsonUtil.toJson(trustedUserList));
        }
        if (z) {
            obj = C798520VDz.LIZ;
        } else {
            obj = C798510VDy.LIZ;
        }
        taskFetchTrustedUsers.continueWith(new AContinuationS668S0100000_19(obj, 34)).continueWith(new AContinuationS305S0200000_19(callback, owner, 6), Task.UI_THREAD_EXECUTOR);
    }
}
