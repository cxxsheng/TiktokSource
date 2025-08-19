package com.ss.android.ugc.aweme.feed.uimodule;

import X.AnonymousClass1618;
import X.C1036190cxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.comment.FeedPoiCommentCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedPoiCommentCardModule extends FeedBasePoiCardModule<FeedPoiCommentCardPresenter> {
    public final FeedPoiCommentCardPresenter a = new FeedPoiCommentCardPresenter();
    public VideoItemParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiCommentCardModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final FeedKtAsyncPresenter LJIJ() {
        return this.a;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String eventType;
        String eventType2;
        String eventType3;
        String str = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            VideoItemParams videoItemParams2 = this.b;
            String str2 = "";
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "";
            }
            if (!iPoiServiceLLJJJJLIIL.LJLIIL(aweme, eventType, true)) {
                IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
                VideoItemParams videoItemParams3 = this.b;
                if (videoItemParams3 == null || (eventType2 = videoItemParams3.getEventType()) == null) {
                    eventType2 = "";
                }
                if (!iPoiServiceLLJJJJLIIL2.LLIIJLIL(aweme, eventType2, true)) {
                    IPoiService iPoiServiceLLJJJJLIIL3 = PoiServiceImpl.LLJJJJLIIL();
                    VideoItemParams videoItemParams4 = this.b;
                    if (videoItemParams4 != null && (eventType3 = videoItemParams4.getEventType()) != null) {
                        str2 = eventType3;
                    }
                    if (!iPoiServiceLLJJJJLIIL3.LJJJZ(aweme, str2)) {
                        return 8;
                    }
                }
            }
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null) {
                str = poiStruct.poiId;
            }
            if (!C1036190cxi.LIZIZ(str)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule
    public final void LJIIZILJ(Context context, ViewGroup viewGroup) {
        Aweme aweme;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        VideoItemParams videoItemParams = this.b;
        List<PoiTagRateCardExpGroupStruct> expGroups = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct()) != null) {
            expGroups = poiAwemeTagRateCardStruct.getExpGroups();
        }
        if (AnonymousClass1618.LIZLLL(expGroups)) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d288d, viewGroup);
        } else if (UIUtils.getScreenWidth(context) < DimensUtilKt.getDp(Float.valueOf(365.0f))) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d288e, viewGroup);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d288c, viewGroup);
        }
    }
}
