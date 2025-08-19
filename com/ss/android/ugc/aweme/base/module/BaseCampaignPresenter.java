package com.ss.android.ugc.aweme.base.module;

import X.AbstractC1161480gDn;
import X.C1161470gDm;
import X.InterfaceC1161490gDo;
import android.net.Uri;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BaseCampaignPresenter extends QFragmentPresenter {
    public final C1161470gDm a;

    public final String LLJJL() {
        if (getFragment() instanceof InterfaceC1161490gDo) {
            ActivityResultCaller fragment = getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.module.IFragmentPage");
            return ((InterfaceC1161490gDo) fragment).dc();
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gDm] */
    public BaseCampaignPresenter(AbstractC1161480gDn fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new IBulletLifeCycle.Base() { // from class: X.0gDm
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJIILLIIL(this.a.LLJJL(), "failed", e.getMessage(), null, null);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadStart(uri, iBulletContainer);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJIILLIIL(this.a.LLJJL(), "start", null, null, "bullet");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJIILLIIL(this.a.LLJJL(), "success", null, null, null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.iv8).view();
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIJJLI(LLJJL(), "start", null, 28);
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            iLuckyDogServiceProviderLJIILJJIL.LJII(new ALambdaS498S0200000_25(this, frameLayout, 17));
        }
    }
}
