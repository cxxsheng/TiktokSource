package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C1400140mQj;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.poi.PoiDouLandlordInfoStruct;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class FeedPoiDouHotTagModule extends QUIModule {
    public final C1400140mQj a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiDouHotTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mQj] */
    public FeedPoiDouHotTagModule() {
        super(-1, null);
        this.a = new FeedKtAsyncPresenter() { // from class: X.0mQj
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                VideoItemParams videoItemParams;
                Aweme aweme;
                PoiStruct poiStruct;
                PoiDouLandlordInfoStruct douLandlordInfo;
                Intrinsics.checkNotNullParameter(view, "view");
                if (qModel != null && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && StringsKt__StringsJVMKt.equals("poi_page", videoItemParams.getEventType(), true) && (aweme = videoItemParams.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null && (douLandlordInfo = poiStruct.getDouLandlordInfo()) != null && douLandlordInfo.getIsLandlord() == 1) {
                    getQuery().LJIIJ(R.id._16b_res_0x7f0ab6d6).LJJIII(douLandlordInfo.getLandlordTagTitle());
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PoiStruct poiStruct;
        PoiDouLandlordInfoStruct douLandlordInfo;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && StringsKt__StringsJVMKt.equals("poi_page", videoItemParams.getEventType(), true) && (aweme = videoItemParams.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null && (douLandlordInfo = poiStruct.getDouLandlordInfo()) != null && douLandlordInfo.getIsLandlord() == 1) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            View view = ((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0891);
            Intrinsics.checkNotNull(view);
            return view;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.p.fee173", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0891, new FrameLayout(context), false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }
}
