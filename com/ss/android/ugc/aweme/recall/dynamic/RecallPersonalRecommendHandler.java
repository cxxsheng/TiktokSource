package com.ss.android.ugc.aweme.recall.dynamic;

import X.C0VO9;
import X.C1279580jIH;
import X.C15LJ;
import X.C2243481Ckh;
import X.RunnableC541601x5;
import Y.AConsumerS89S0100000_1;
import android.app.Activity;
import com.bytedance.android.ug.legacy.userdialog.RecallPersonalRecommendDialogInterceptImpl;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.recall.IRecallPersonalRecommendDialogInterceptService;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendScene;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendStrategy;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RecallPersonalRecommendHandler implements IDynamicPopViewHandler {
    public final RecallPersonalRecommendScene LIZ = RecallPersonalRecommendScene.HOME_RECOMMEND_DIALOG;

    public static RecallPersonalRecommendHandler LIZ() {
        return new RecallPersonalRecommendHandler();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final String getBusinessId() {
        return "setting_feed_recommend";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> LLIIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> getExtraMobParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLJJLI(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Lazy lazy = RecallPersonalRecommendStrategy.LIZ;
        RecallPersonalRecommendStrategy.LIZ(this.LIZ);
        C15LJ.LIZ("homepage_hot", "hold_on");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Lazy lazy = RecallPersonalRecommendStrategy.LIZ;
        RecallPersonalRecommendStrategy.LIZLLL(this.LIZ);
        C0VO9.LIZ(new RunnableC541601x5("homepage_hot"));
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILII(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ComplianceServiceProvider.businessService().changePersonalRecommendStatusObservable(true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.recall.dynamic.RecallPersonalRecommendHandler$onPositiveClick$ignoreDisposable$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS926S0100000_42(this, 472), 19), new AConsumerS89S0100000_1(AFLambdaS356S0000000_4.get$arr$(544), 19));
        C15LJ.LIZ("homepage_hot", "open");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLILIL(C2243481Ckh param) {
        IRecallPersonalRecommendDialogInterceptService iRecallPersonalRecommendDialogInterceptServiceLIZ;
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!RPEDialogCompatDynamicAB.LIZ()) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecallPersonalRecommendDialogInterceptService.class, false);
        if (serviceFromMap != null) {
            iRecallPersonalRecommendDialogInterceptServiceLIZ = (IRecallPersonalRecommendDialogInterceptService) serviceFromMap;
        } else {
            iRecallPersonalRecommendDialogInterceptServiceLIZ = RecallPersonalRecommendDialogInterceptImpl.LIZ();
        }
        if ((iRecallPersonalRecommendDialogInterceptServiceLIZ != null && !iRecallPersonalRecommendDialogInterceptServiceLIZ.canShowBySync(param.LIZ)) || RecallPersonalRecommendStrategy.LIZIZ().getLong("turnoff_personal_recommend", 0L) - System.currentTimeMillis() > 0 || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null || !MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentRecommendPage(currentActivity) || !RecallPersonalRecommendStrategy.LIZJ(this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLIL(DynamicPopViewDialogStyle dynamicPopViewDialogStyle, C2243481Ckh c2243481Ckh) {
        C1279580jIH.LIZ(this, dynamicPopViewDialogStyle, c2243481Ckh);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLIZIL(C2243481Ckh param, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (closeType == PopViewCloseType.CLOSE_BY_X_BTN || closeType == PopViewCloseType.CLICK_OUTSIDE_CLOSE) {
            C15LJ.LIZ("homepage_hot", "close");
        }
    }
}
