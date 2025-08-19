package com.ss.android.ugc.aweme.shadow.quick;

import X.C2234651CRo;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shadow.ITopShadowManager;
import com.ss.android.ugc.aweme.shadow.TopShadowManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FeedTopShadowModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTopShadowModule";
    }

    public FeedTopShadowModule() {
        super(R.id.jm);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedKtAsyncPresenter() { // from class: X.03dZ
            public View q;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                ITopShadowManager iTopShadowManagerLIZIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_5_res_0x7f0acaae);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopShadowManager.class, false);
                if (serviceFromMap != null) {
                    iTopShadowManagerLIZIZ = (ITopShadowManager) serviceFromMap;
                } else {
                    iTopShadowManagerLIZIZ = TopShadowManager.LIZIZ();
                }
                if (iTopShadowManagerLIZIZ != null) {
                    iTopShadowManagerLIZIZ.LIZ(this.q, new C930303da(LJJIZ().getAweme()));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setId(R.id._4_5_res_0x7f0acaae);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.shadow.quick.FeedTopShadowModule.onCreateView()");
        C2234651CRo c2234651CRo = new C2234651CRo(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c2234651CRo.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, c2234651CRo);
        return view;
    }
}
