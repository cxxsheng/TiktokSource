package com.ss.android.ugc.aweme.compliance.protection.teenrecommend;

import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import android.app.Application;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenRecommend;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TeenRecommendManager {
    public static final TeenRecommendManager LIZ = new TeenRecommendManager();

    public static void LIZIZ(int i) {
        Application application = ApplicationHolder.getApplication();
        DuxToast.showText(application, application.getString(i), 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1);
    }

    public static void LIZ(FragmentActivity activity, long j) {
        int roleType;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_recommend_click", bundle, "com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager", "com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager", "mobClick", "()V", "0");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        TeenRecommend teenRecommendLJI = ComplianceManager.LJI();
        if (teenRecommendLJI != null) {
            roleType = teenRecommendLJI.getRoleType();
        } else {
            TeenRecommend.Companion.getClass();
            roleType = TeenRecommend.ROLE_TYPE_EXPERT;
        }
        TeenRecommendApi.LIZ.getClass();
        Object objCreate = TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ().create(Api.LIZIZ).create(TeenRecommendApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((TeenRecommendApi) objCreate).teenRecommendReport(j, roleType, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(47), 3)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(activity, 88), 32), new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(48), 32));
    }
}
