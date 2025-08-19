package com.ss.android.ugc.aweme.profile.api;

import X.C19397310nw;
import X.C19397410nx;
import X.C19397510ny;
import X.C19397610nz;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserProfileTaskApiManager {
    public static final UserProfileApi LIZ = (UserProfileApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(UserProfileApi.class);

    public interface UserProfileApi {
        @POST("/aweme/lite/v1/social/done/authorize_address_book")
        Call<C19397310nw<C19397610nz>> finishAuthorizeAddressTask();

        @POST("/aweme/lite/v1/social/done/user_info_completion")
        Call<C19397310nw<C19397610nz>> finishModifyProfileTask();

        @POST("/aweme/lite/v1/social/excitation_social_image/detail")
        Call<C19397310nw<C19397410nx>> requestUserProfileTasks(@Body C19397510ny c19397510ny);
    }

    public static void LIZIZ() {
        int i;
        UserProfileTaskManager userProfileTaskManager = UserProfileTaskManager.LIZ;
        if (UserProfileTaskManager.LJIIJJI()) {
            i = 1;
        } else {
            i = -1;
        }
        LIZ.requestUserProfileTasks(new C19397510ny(Integer.valueOf(i))).enqueue(new Callback<C19397310nw<C19397410nx>>() { // from class: X.10nv
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<C19397310nw<C19397410nx>> call, Throwable t2) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<C19397310nw<C19397410nx>> call, SsResponse<C19397310nw<C19397410nx>> response) {
                C19397410nx c19397410nxLIZ;
                String strLIZIZ;
                String strLIZIZ2;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful() && response.body().LIZJ() && (c19397410nxLIZ = response.body().LIZ()) != null) {
                    int iLIZIZ = c19397410nxLIZ.LIZIZ();
                    UserProfileTaskManager.LIZJ = iLIZIZ;
                    UserProfileTaskManager.LIZIZ.storeInt(C08RA.LIZ("limit_show_task_times"), iLIZIZ);
                    if (c19397410nxLIZ.LIZJ() != null && (strLIZIZ2 = c19397410nxLIZ.LIZJ().LIZIZ()) != null && strLIZIZ2.length() != 0 && c19397410nxLIZ.LIZJ().LIZ() != null) {
                        UserProfileTaskManager.LJIILJJIL(1, c19397410nxLIZ.LIZJ().LIZ(), c19397410nxLIZ.LIZJ().LIZIZ());
                    } else {
                        UserProfileTaskManager.LJIILL(1, -1);
                    }
                    if (c19397410nxLIZ.LIZ() != null && (strLIZIZ = c19397410nxLIZ.LIZ().LIZIZ()) != null && strLIZIZ.length() != 0 && c19397410nxLIZ.LIZ().LIZ() != null) {
                        UserProfileTaskManager.LJIILJJIL(2, c19397410nxLIZ.LIZ().LIZ(), c19397410nxLIZ.LIZ().LIZIZ());
                    } else {
                        UserProfileTaskManager.LJIILL(2, -1);
                    }
                }
            }
        });
    }

    @JvmStatic
    public static final void LIZ(final int i) {
        Call<C19397310nw<C19397610nz>> callFinishModifyProfileTask;
        Call<C19397310nw<C19397610nz>> call = null;
        if (i != 1) {
            if (i == 2) {
                callFinishModifyProfileTask = LIZ.finishAuthorizeAddressTask();
            }
            Intrinsics.throwUninitializedPropertyAccessException("userProfileApi");
            call.enqueue(new Callback<C19397310nw<C19397610nz>>() { // from class: X.10nu
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<C19397310nw<C19397610nz>> call2, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<C19397310nw<C19397610nz>> call2, SsResponse<C19397310nw<C19397610nz>> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful() && response.body().LIZJ()) {
                        C19397610nz c19397610nzLIZ = response.body().LIZ();
                        if (c19397610nzLIZ != null) {
                            UserProfileTaskManager.LJIILL(i, 3);
                            UserProfileTaskManager.LIZLLL = 0;
                            UserProfileTaskManager.LIZIZ.storeInt(C08RA.LIZ("cur_task_show_times"), 0);
                            if (c19397610nzLIZ.LIZ() != null) {
                                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), c19397610nzLIZ.LIZ()).show();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!StringUtilsKt.isNonNullOrEmpty(response.body().LIZIZ())) {
                        return;
                    }
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), response.body().LIZIZ()).show();
                }
            });
        }
        callFinishModifyProfileTask = LIZ.finishModifyProfileTask();
        if (callFinishModifyProfileTask != null) {
            call = callFinishModifyProfileTask;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("userProfileApi");
        }
        call.enqueue(new Callback<C19397310nw<C19397610nz>>() { // from class: X.10nu
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<C19397310nw<C19397610nz>> call2, Throwable t2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<C19397310nw<C19397610nz>> call2, SsResponse<C19397310nw<C19397610nz>> response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful() && response.body().LIZJ()) {
                    C19397610nz c19397610nzLIZ = response.body().LIZ();
                    if (c19397610nzLIZ != null) {
                        UserProfileTaskManager.LJIILL(i, 3);
                        UserProfileTaskManager.LIZLLL = 0;
                        UserProfileTaskManager.LIZIZ.storeInt(C08RA.LIZ("cur_task_show_times"), 0);
                        if (c19397610nzLIZ.LIZ() != null) {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), c19397610nzLIZ.LIZ()).show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!StringUtilsKt.isNonNullOrEmpty(response.body().LIZIZ())) {
                    return;
                }
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), response.body().LIZIZ()).show();
            }
        });
    }
}
