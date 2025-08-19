package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum;

import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import com.ss.android.ugc.aweme.photo.SearchAlbumModelData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class HorizonSearchPresenterRegistry implements IHorizonPresenterRegistry {
    public static HorizonSearchPresenterRegistry LIZ() {
        return new HorizonSearchPresenterRegistry();
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final String getId() {
        return IHorizonPresenterRegistry.DefaultImpls.getId(this);
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final IHorizonViewPresenter createPresenter(final CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new BaseCommonHorizonPresenter(params) { // from class: X.0tBg
            @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
            public final void onUnbind() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params);
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
            public final void onBind(CommonHorizonModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                SearchAlbumModelData searchAlbumModelData = new SearchAlbumModelData();
                Aweme aweme = getParams().getAweme();
                if (aweme != null) {
                    Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "video_play", getParams().getEventType());
                    JSONObject jSONObjectLIZJ = EventTrackingUtils.LIZJ(getActivity(), aweme, "video_play");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "getSearchParams(...)");
                    searchAlbumModelData.addSearchParamsIfNeeded(mapLIZLLL, jSONObjectLIZJ);
                }
                model.putBizData("com.ss.android.ugc.aweme.photo.SearchAlbumModelData", searchAlbumModelData);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry
    public final boolean isEnable(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ().LJJJ == HorizonEnterFrom.FEED) {
            return true;
        }
        return false;
    }
}
