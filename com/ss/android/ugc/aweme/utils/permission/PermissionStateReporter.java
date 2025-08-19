package com.ss.android.ugc.aweme.utils.permission;

import X.C19343610fH;
import X.CallableC2207021BJh;
import X.InterfaceC1277160jEN;
import bolts.Task;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes42.dex */
public final class PermissionStateReporter implements InterfaceC1277160jEN {
    public static volatile PermissionStateReporter c;
    public boolean a = true;
    public ReportPermissionApi b;

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    public interface ReportPermissionApi {
        @FormUrlEncoded
        @POST("/aweme/v1/app/data/access/")
        Task<BaseResponse> report(@Header("x-tt-request-tag") String str, @Field("address_book_access") Integer num, @Field("user_address_book_access") Integer num2, @Field("location_mode") Integer num3, @Field("gps_access") Integer num4);

        @FormUrlEncoded
        @POST("/aweme/v1/app/data/access/")
        Task<BaseResponse> report(@Header("x-tt-request-tag") String str, @Field("address_book_access") Integer num, @Field("user_address_book_access") Integer num2, @Field("location_mode") Integer num3, @Field("gps_access") Integer num4, @Field("upload_type") int i, @Field("impression_ids") String str2);

        /* renamed from: com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter$ReportPermissionApi$-CC, reason: invalid class name */
        /* loaded from: classes26.dex */
        public final /* synthetic */ class CC {
            public static ReportPermissionApi instance() {
                return (ReportPermissionApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(ReportPermissionApi.class);
            }
        }
    }

    public static PermissionStateReporter LIZ() {
        if (c == null) {
            synchronized (PermissionStateReporter.class) {
                if (c == null) {
                    c = new PermissionStateReporter();
                }
            }
        }
        return c;
    }

    public final void LIZIZ() {
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        if (this.a) {
            this.a = false;
            return;
        }
        if (this.b == null) {
            this.b = ReportPermissionApi.CC.instance();
        }
        Task.callInBackground(new CallableC2207021BJh(this, bDNetworkTagContextProviderAdapter));
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        if (!this.a) {
            C19343610fH.LIZIZ.LIZIZ().LJ();
        }
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter.2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        };
        if (this.a) {
            this.a = false;
            return;
        }
        if (this.b == null) {
            this.b = ReportPermissionApi.CC.instance();
        }
        Task.callInBackground(new CallableC2207021BJh(this, bDNetworkTagContextProviderAdapter));
    }
}
