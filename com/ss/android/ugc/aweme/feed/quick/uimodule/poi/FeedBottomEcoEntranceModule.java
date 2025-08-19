package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C16DV;
import X.C21577819Px;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyEcomEntranceStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class FeedBottomEcoEntranceModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomEcoEntranceModule";
    }

    public FeedBottomEcoEntranceModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0cOA
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_commerce_bar_click", LJJLIIIJLJLI(), "com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiEcoEntrancePresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiEcoEntrancePresenter", "mobClickImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_commerce_bar_show", LJJLIIIJLJLI(), "com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiEcoEntrancePresenter", "com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiEcoEntrancePresenter", "mobShowRealImpl", "()V", "0");
            }

            public final Map<String, String> LJJLIIIJLJLI() {
                String aid;
                Long l;
                NearbyEcomEntranceStruct nearbyEcomEntranceStruct;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String str = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    l = awemeLJJIJLIJ2.authorUserId;
                } else {
                    l = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", l);
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (nearbyEcomEntranceStruct = awemeLJJIJLIJ3.nearbyEcomEntranceInfo) != null) {
                    str = nearbyEcomEntranceStruct.text;
                }
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                return mapBuilder;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                NearbyEcomEntranceStruct nearbyEcomEntranceStruct;
                String str;
                super.onClick(view);
                if (!NetworkUtils.isNetworkAvailable(getQContext().context())) {
                    DmtToast.makeNeutralToast(getQContext().context(), R.string.network_unavailable).show();
                    return;
                }
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (nearbyEcomEntranceStruct = awemeLJJIJLIJ.nearbyEcomEntranceInfo) != null && (str = nearbyEcomEntranceStruct.schema) != null && !StringsKt__StringsKt.isBlank(str)) {
                    SmartRouter.buildRoute(getQContext().context(), str).open();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                NearbyEcomEntranceStruct nearbyEcomEntranceStruct;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                getQuery().LJIL(R.id.kj8, AFLambdaS381S0000000_23.get$arr$(213));
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String str = null;
                if (awemeLJJIJLIJ != null && (nearbyEcomEntranceStruct = awemeLJJIJLIJ.nearbyEcomEntranceInfo) != null) {
                    str = nearbyEcomEntranceStruct.text;
                }
                asyncQueryLJIIJ.LJJIII(str);
                getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f081428);
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        NearbyEcomEntranceStruct nearbyEcomEntranceStruct = aweme.nearbyEcomEntranceInfo;
        if (nearbyEcomEntranceStruct != null && StringUtilsKt.isNonNullOrEmpty(nearbyEcomEntranceStruct.schema) && StringUtilsKt.isNonNullOrEmpty(nearbyEcomEntranceStruct.text)) {
            return 0;
        }
        return 8;
    }
}
