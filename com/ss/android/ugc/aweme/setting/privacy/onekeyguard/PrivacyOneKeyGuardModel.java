package com.ss.android.ugc.aweme.setting.privacy.onekeyguard;

import X.C0G0B;
import X.C0W02;
import X.C820340Vzx;
import X.InterfaceC820350Vzy;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyOneKeyGuardModel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(891));
    public static Disposable LIZIZ;
    public static WeakReference<InterfaceC820350Vzy> LIZJ;
    public static Disposable LIZLLL;
    public static String LJ;

    public interface PrivacyOneKeyGuardApi {
        @GET("/aweme/v3/xiaoan/toolkits/shieldbuttondata/")
        Observable<ShieldButtonDataResp> fetchShieldButtonData();

        @FormUrlEncoded
        @POST("/aweme/v3/xiaoan/toolkits/modifyshieldbutton/")
        Observable<BaseResponse> modifyShieldButton(@Field("protect_days") int i, @Field("button_type") int i2, @Field("open") boolean z);
    }

    public static final class ShieldButtonDataResp extends BaseResponse {

        @SerializedName("data")
        public List<C820340Vzx> a;

        public final List<C820340Vzx> LJJLIIIJLJLI() {
            return this.a;
        }
    }

    public static void LIZ() {
        Disposable disposable;
        Disposable disposable2 = LIZLLL;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = LIZLLL) != null) {
            disposable.dispose();
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(LJ, curUserId)) {
            LJ = curUserId;
            Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
            C0W02.LIZIZ().setValue(null);
        }
        LIZLLL = C0G0B.LIZ(((PrivacyOneKeyGuardApi) LIZ.getValue()).fetchShieldButtonData()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(460), 208), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(565), 208));
    }
}
