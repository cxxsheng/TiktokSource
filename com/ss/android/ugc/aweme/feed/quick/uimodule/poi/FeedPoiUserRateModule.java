package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C819820Vz7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import kotlin.jvm.internal.ALambdaS14S2400000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPoiUserRateModule extends QUIModule {
    public final C819820Vz7 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiUserRateModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Vz7] */
    public FeedPoiUserRateModule() {
        super(R.id.t_c_res_0x7f0a8543);
        this.a = new FeedKtAsyncPresenter() { // from class: X.0Vz7
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                boolean z;
                VideoItemParams videoItemParams;
                Aweme aweme;
                PoiBizStruct poiBizStruct;
                PoiAwemeTagRateStruct poiAwemeTagRateStruct;
                String eventType;
                VideoItemParams videoItemParams2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (qModel != null && ((z = qModel instanceof VideoItemParams)) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiAwemeTagRateStruct = poiBizStruct.getPoiAwemeTagRateStruct()) != null) {
                    if (!z || (videoItemParams2 = (VideoItemParams) qModel) == null || (eventType = videoItemParams2.getEventType()) == null) {
                        eventType = "";
                    }
                    String str = poiAwemeTagRateStruct.lynxUrl;
                    if (str != null) {
                        getQuery().LJJ(new ALambdaS14S2400000_23(view, str, this, aweme, poiAwemeTagRateStruct, eventType, 1));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateStruct poiAwemeTagRateStruct;
        String str = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiAwemeTagRateStruct = poiBizStruct.getPoiAwemeTagRateStruct()) != null) {
            str = poiAwemeTagRateStruct.lynxUrl;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, layoutParams);
        return bulletContainerView;
    }
}
