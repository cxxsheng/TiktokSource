package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21577819Px;
import X.C2401111IsM;
import android.view.View;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.FromNearbyBarStruct;
import com.ss.ugc.aweme.NameValuePair;
import java.util.List;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class FeedBottomNearbySubpageModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomNearbySubpageModule";
    }

    public FeedBottomNearbySubpageModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0cOD
            public String s;

            /* renamed from: t, reason: collision with root package name */
            public FromNearbyBarStruct f2801t;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJJJLL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJLI() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                String cityCode;
                String aid;
                String str;
                String backendTypeCode;
                String str2;
                PoiStruct poiStruct;
                PoiStruct poiStruct2;
                PoiStruct poiStruct3;
                String authorUid;
                List<NameValuePair> list;
                PoiStruct poiStruct4;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String cityCode2 = null;
                if (awemeLJJIJLIJ != null && (poiStruct4 = awemeLJJIJLIJ.getPoiStruct()) != null) {
                    cityCode = poiStruct4.getCityCode();
                } else {
                    cityCode = null;
                }
                boolean zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FromNearbyBarStruct fromNearbyBarStruct = this.f2801t;
                if (fromNearbyBarStruct != null && (list = fromNearbyBarStruct.reportValues) != null) {
                    for (NameValuePair nameValuePair : list) {
                        eventMapBuilderNewBuilder.appendParam(nameValuePair.name, nameValuePair.value);
                    }
                }
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                String str3 = "";
                if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (authorUid = awemeLJJIJLIJ3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (poiStruct3 = awemeLJJIJLIJ4.getPoiStruct()) != null) {
                    str = poiStruct3.poiId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", str);
                Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                if (awemeLJJIJLIJ5 != null && (poiStruct2 = awemeLJJIJLIJ5.getPoiStruct()) != null) {
                    backendTypeCode = poiStruct2.getBackendTypeCode();
                } else {
                    backendTypeCode = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
                if (zEquals) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
                Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
                if (awemeLJJIJLIJ6 != null && (poiStruct = awemeLJJIJLIJ6.getPoiStruct()) != null) {
                    cityCode2 = poiStruct.getCityCode();
                }
                eventMapBuilderNewBuilder.appendParam("poi_city", cityCode2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_feed_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbySubpagePresent", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbySubpagePresent", "mobClickImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                String cityCode;
                String aid;
                String str;
                String backendTypeCode;
                String str2;
                PoiStruct poiStruct;
                PoiStruct poiStruct2;
                PoiStruct poiStruct3;
                String authorUid;
                List<NameValuePair> list;
                PoiStruct poiStruct4;
                C2401111IsM.LIZIZ.LJII(LJJIJLIJ());
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String cityCode2 = null;
                if (awemeLJJIJLIJ != null && (poiStruct4 = awemeLJJIJLIJ.getPoiStruct()) != null) {
                    cityCode = poiStruct4.getCityCode();
                } else {
                    cityCode = null;
                }
                boolean zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FromNearbyBarStruct fromNearbyBarStruct = this.f2801t;
                if (fromNearbyBarStruct != null && (list = fromNearbyBarStruct.reportValues) != null) {
                    for (NameValuePair nameValuePair : list) {
                        eventMapBuilderNewBuilder.appendParam(nameValuePair.name, nameValuePair.value);
                    }
                }
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                String str3 = "";
                if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (authorUid = awemeLJJIJLIJ3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (poiStruct3 = awemeLJJIJLIJ4.getPoiStruct()) != null) {
                    str = poiStruct3.poiId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", str);
                Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                if (awemeLJJIJLIJ5 != null && (poiStruct2 = awemeLJJIJLIJ5.getPoiStruct()) != null) {
                    backendTypeCode = poiStruct2.getBackendTypeCode();
                } else {
                    backendTypeCode = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
                if (zEquals) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
                Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
                if (awemeLJJIJLIJ6 != null && (poiStruct = awemeLJJIJLIJ6.getPoiStruct()) != null) {
                    cityCode2 = poiStruct.getCityCode();
                }
                eventMapBuilderNewBuilder.appendParam("poi_city", cityCode2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fresh_feed_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbySubpagePresent", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbySubpagePresent", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                FromNearbyBarStruct fromNearbyBarStruct;
                super.LJJJJJL(qModel);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                String str = null;
                if (awemeLJJIJLIJ != null) {
                    fromNearbyBarStruct = awemeLJJIJLIJ.fromNearbyBar;
                } else {
                    fromNearbyBarStruct = null;
                }
                this.f2801t = fromNearbyBarStruct;
                if (fromNearbyBarStruct != null) {
                    str = fromNearbyBarStruct.schema;
                }
                this.s = str;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                super.onClick(view);
                String str = this.s;
                if (str != null) {
                    SmartRouter.buildRoute(getQContext().context(), str).open();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                String str;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0k);
                if (StringUtilKt.isNotNullOrEmpty(this.s)) {
                    asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813e6);
                } else {
                    asyncQueryLJIIJ.LJJIJLIJ(4);
                }
                FromNearbyBarStruct fromNearbyBarStruct = this.f2801t;
                UrlModel urlModel = null;
                if (fromNearbyBarStruct != null) {
                    str = fromNearbyBarStruct.text;
                    urlModel = fromNearbyBarStruct.icon;
                } else {
                    str = null;
                }
                getQuery().LJIL(R.id.kj8, new ALambdaS907S0100000_23(urlModel, 393));
                getQuery().LJIIJ(R.id.kk0).LJJIII(str);
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C2401111IsM.LIZIZ.LJJLIIIIJ(aweme)) {
            return 0;
        }
        return 8;
    }
}
