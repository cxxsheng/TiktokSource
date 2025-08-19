package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedPlayletInnerEntranceModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPlayletInnerEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedPlayletInnerEntrancePresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayletInnerEntranceModule(ViewGroup container) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        List<EntertainmentButtonInfo> listEmptyList;
        List<EntertainmentButtonInfo> list;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                Aweme aweme = videoItemParams.getAweme();
                String eventType = videoItemParams.getEventType();
                if (!aweme.isSeriesAweme()) {
                    return 8;
                }
                EntertainmentUIConfig entertainmentUIConfig = aweme.entertainmentUiConfig;
                if (entertainmentUIConfig == null || (listEmptyList = entertainmentUIConfig.guidanceButtons) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    return 8;
                }
                EntertainmentUIConfig entertainmentUIConfig2 = aweme.entertainmentUiConfig;
                if (entertainmentUIConfig2 != null && (list = entertainmentUIConfig2.guidanceButtons) != null) {
                    for (Object obj : list) {
                        EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) obj;
                        if (entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM.getValue() || entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
                            if (obj != null) {
                                return 8;
                            }
                        }
                    }
                }
                if (eventType != null) {
                    switch (eventType.hashCode()) {
                        case -1901757666:
                            if (!eventType.equals("playlet_center_page_stream")) {
                            }
                            break;
                        case -1842036323:
                            if (!eventType.equals("homepage_fresh")) {
                            }
                            break;
                        case -1289597002:
                            if (!eventType.equals("homepage_familiar")) {
                            }
                            break;
                        case -1271119582:
                            if (eventType.equals("homepage_follow")) {
                            }
                            break;
                        case 1077888201:
                            if (!eventType.equals("homepage_playlet_stream")) {
                            }
                            break;
                        case 1691937916:
                            if (!eventType.equals("homepage_hot")) {
                            }
                            break;
                    }
                    return 8;
                }
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroup2 = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d2831, viewGroup2, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
