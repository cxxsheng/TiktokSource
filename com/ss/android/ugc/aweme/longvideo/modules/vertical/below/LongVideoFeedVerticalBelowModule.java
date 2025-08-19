package com.ss.android.ugc.aweme.longvideo.modules.vertical.below;

import X.C2297908sg;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.longvideo.AbsLVVerticalUIModule;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalBelowModule extends AbsLVVerticalUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongVideoFeedVerticalBelowModule";
    }

    public LongVideoFeedVerticalBelowModule() {
        super(R.id.p_a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbsLVFeedPresenter() { // from class: com.ss.android.ugc.aweme.longvideo.modules.vertical.below.LongVideoFeedVerticalBelowModule.presenter.1
            @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
            public final void bind(VideoItemParams videoItemParams) {
                int i;
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                    i = albumInfoStruct.seqsCount;
                } else {
                    i = 0;
                }
                if (i > 1 && videoItemParams.isFeedLongVideoCardCanOperate) {
                    getQuery().find(R.id.p_c).visible();
                } else {
                    getQuery().find(R.id.p_c).gone();
                    C2297908sg.LIZLLL(getQuery().find(R.id.p_b).view(), AFLambdaS353S0000000_1.get$arr$(332));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LongVideoFeedVerticalTitleModule());
        arrayList.add(new LongVideoFeedVerticalDetailModule());
        arrayList.add(new LongVideoFeedVerticalSelectEpisodeModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2c8b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
