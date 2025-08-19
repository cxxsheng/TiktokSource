package com.ss.android.ugc.aweme.feed.formatlvideo.paid.modules;

import X.C1348700l5l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.module.FormatFeedTipModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.module.FormatFeedTitleModule;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.PaidFormatFeedVideoViewHolder;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.ActivityResultPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatHighLightPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PaidLongVideoFeedRootModule extends QUIModule {
    public final DynamicVideoViewHolder a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PaidLongVideoFeedRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new PaidLVideoRootPresenter(this.a));
        qGroupPresenter.add(R.id._1k__res_0x7f0ab386, new C1348700l5l() { // from class: X.09Dr
            @Override // X.C1348700l5l
            public final void LJJIL(View view, VideoItemParams videoItemParams) {
                Aweme aweme;
                AsyncQuery query = getQuery();
                VideoItemParams videoItemParams2 = this.g;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                } else {
                    aweme = null;
                }
                query.LJJIII(C2378609Dp.LIZJ(aweme));
            }
        });
        qGroupPresenter.add(R.id.tq__res_0x7f0a81cf, new C1348700l5l() { // from class: X.09Ds
            @Override // X.C1348700l5l
            public final void LJJIL(View view, VideoItemParams videoItemParams) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS529S0200000_4(videoItemParams, this, 44));
            }
        });
        qGroupPresenter.add(new FormatHighLightPresenter());
        qGroupPresenter.add(new ActivityResultPresenter());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FormatFeedTitleModule());
        arrayList.add(new VideoPayInfoModule());
        arrayList.add(new PaidEntranceBtnModule());
        arrayList.add(new TryoutEndPageModule());
        arrayList.add(new FormatFeedTipModule());
        arrayList.add(new LimitDeviceModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidLongVideoFeedRootModule(PaidFormatFeedVideoViewHolder videoHolder) {
        super(R.id.jm);
        Intrinsics.checkNotNullParameter(videoHolder, "videoHolder");
        this.a = videoHolder;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(context, R.layout.__res_0x7f0d0952);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
