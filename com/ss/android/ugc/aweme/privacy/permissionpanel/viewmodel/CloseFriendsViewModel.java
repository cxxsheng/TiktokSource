package com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel;

import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.ViewModel;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.privacy.CloseFriendsCountApi;
import com.ss.android.ugc.aweme.privacy.CloseFriendsCountModel;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CloseFriendsViewModel extends ViewModel {
    public final PermissionPanelParams a;
    public CloseFriendsCountModel b;
    public boolean c;

    public final void Yk1() {
        CloseFriendsCountApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(CloseFriendsCountApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((CloseFriendsCountApi) objCreate).getCloseFriendsCount(this.a.getAwemeId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 329), 85), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(488), 85));
    }

    public CloseFriendsViewModel(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }
}
