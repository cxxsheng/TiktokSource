package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C16DV;
import X.C16EO;
import X.C21577819Px;
import X.C2401111IsM;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.nearby.LocalExposureFloatingBarStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.LocalExposureStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyNameValuePair;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.map.impl.MapService;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class FeedBottomNearbyCommonModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomNearbyCommonModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedBottomNearbyCommonModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.NEARBY_UTILITY.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0cOB
            public String s;

            /* renamed from: t, reason: collision with root package name */
            public boolean f2800t;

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

            static {
                new Object() { // from class: X.0UH0
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJIL() {
                String uniqueCode;
                LJJJZ();
                if (LJJLIIIJLLLLLLLZ()) {
                    C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI != null) {
                        uniqueCode = localExposureFloatingBarStructLJJLIIIJLJLI.getUniqueCode();
                    } else {
                        uniqueCode = null;
                    }
                    c2401111IsM.LJLI(uniqueCode);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJL() {
                String uniqueCode;
                if (LJJLIIIJLLLLLLLZ()) {
                    C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                    boolean z = this.f2800t;
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI != null) {
                        uniqueCode = localExposureFloatingBarStructLJJLIIIJLJLI.getUniqueCode();
                    } else {
                        uniqueCode = null;
                    }
                    c2401111IsM.LLJJIJIL(uniqueCode, z);
                }
            }

            public final LocalExposureFloatingBarStruct LJJLIIIJLJLI() {
                LocalExposureStruct localExposure;
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (localExposure = awemeLJJIJLIJ.getLocalExposure()) != null) {
                    return localExposure.getBar();
                }
                return null;
            }

            public final boolean LJJLIIIJLLLLLLLZ() {
                Integer type;
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI == null || (type = localExposureFloatingBarStructLJJLIIIJLJLI.getType()) == null || type.intValue() != 1011) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                Integer type;
                Integer count;
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                String eventType = null;
                if (localExposureFloatingBarStructLJJLIIIJLJLI != null) {
                    type = localExposureFloatingBarStructLJJLIIIJLJLI.getType();
                } else {
                    type = null;
                }
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI2 = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI2 != null) {
                    count = localExposureFloatingBarStructLJJLIIIJLJLI2.getCount();
                } else {
                    count = null;
                }
                if (LJJLIIIJLLLLLLLZ()) {
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("exposure_type", type);
                eventMapBuilderNewBuilder.appendParam("exposure_num", count);
                VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                if (videoItemParamsLJJIZ != null) {
                    eventType = videoItemParamsLJJIZ.getEventType();
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("click_local_exposure_bar", mapBuilder);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                Integer type;
                Integer count;
                String cityCode;
                String uniqueCode;
                String str;
                PoiStruct poiStruct;
                List<NearbyNameValuePair> reports;
                PoiStruct poiStruct2;
                String eventType = null;
                if (LJJLIIIJLLLLLLLZ()) {
                    Aweme awemeLJJIJLIJ = LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && (poiStruct2 = awemeLJJIJLIJ.getPoiStruct()) != null) {
                        cityCode = poiStruct2.getCityCode();
                    } else {
                        cityCode = null;
                    }
                    boolean zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI != null && (reports = localExposureFloatingBarStructLJJLIIIJLJLI.getReports()) != null) {
                        for (NearbyNameValuePair nearbyNameValuePair : reports) {
                            eventMapBuilderNewBuilder.appendParam(nearbyNameValuePair.getName(), nearbyNameValuePair.getValue());
                        }
                    }
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI2 = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI2 != null) {
                        uniqueCode = localExposureFloatingBarStructLJJLIIIJLJLI2.getUniqueCode();
                    } else {
                        uniqueCode = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("rank_code", uniqueCode);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                    if (zEquals) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) != null) {
                        eventType = poiStruct.getCityCode();
                    }
                    eventMapBuilderNewBuilder.appendParam("city_code", eventType);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("leaderboard_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyCommonPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomNearbyCommonPresenter", "mobShowRealImpl", "()V", "0");
                    return;
                }
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI3 = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI3 != null) {
                    type = localExposureFloatingBarStructLJJLIIIJLJLI3.getType();
                } else {
                    type = null;
                }
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI4 = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI4 != null) {
                    count = localExposureFloatingBarStructLJJLIIIJLJLI4.getCount();
                } else {
                    count = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("exposure_type", type);
                eventMapBuilderNewBuilder2.appendParam("exposure_num", count);
                VideoItemParams videoItemParamsLJJIZ = LJJIZ();
                if (videoItemParamsLJJIZ != null) {
                    eventType = videoItemParamsLJJIZ.getEventType();
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", eventType);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("show_local_exposure_bar", mapBuilder);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                String schema;
                super.LJJJJJL(qModel);
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI != null) {
                    schema = localExposureFloatingBarStructLJJLIIIJLJLI.getSchema();
                } else {
                    schema = null;
                }
                this.s = schema;
                this.f2800t = false;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                String uniqueCode;
                super.onClick(view);
                String str = this.s;
                if (str != null) {
                    SmartRouter.buildRoute(getQContext().context(), str).open();
                }
                if (LJJLIIIJLLLLLLLZ()) {
                    C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI != null) {
                        uniqueCode = localExposureFloatingBarStructLJJLIIIJLJLI.getUniqueCode();
                    } else {
                        uniqueCode = null;
                    }
                    c2401111IsM.LLLILZLLLI(uniqueCode);
                }
                this.f2800t = true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                String text;
                UrlModel icon;
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI;
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI2;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0k);
                if (StringUtilsKt.isNonNullOrEmpty(this.s) || ((localExposureFloatingBarStructLJJLIIIJLJLI2 = LJJLIIIJLJLI()) != null && Intrinsics.areEqual(localExposureFloatingBarStructLJJLIIIJLJLI2.getHasHotMap(), Boolean.TRUE))) {
                    asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813e6);
                } else {
                    asyncQueryLJIIJ.LJJIJLIJ(4);
                }
                LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI3 = LJJLIIIJLJLI();
                if (localExposureFloatingBarStructLJJLIIIJLJLI3 != null && (text = localExposureFloatingBarStructLJJLIIIJLJLI3.getText()) != null) {
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI4 = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI4 != null) {
                        icon = localExposureFloatingBarStructLJJLIIIJLJLI4.getIcon();
                    } else {
                        icon = null;
                    }
                    getQuery().LJIL(R.id.kj8, new ALambdaS907S0100000_23(icon, 392));
                    getQuery().LJIIJ(R.id.kk0).LJJIII(text);
                    if (NearbyServiceImpl.LIZIZ().LJJIL() && (localExposureFloatingBarStructLJJLIIIJLJLI = LJJLIIIJLJLI()) != null && Intrinsics.areEqual(localExposureFloatingBarStructLJJLIIIJLJLI.getHasHotMap(), Boolean.FALSE) && StringUtilsKt.isNonNullOrEmpty(this.s) && TextUtils.equals("homepage_fresh", this.h)) {
                        if (LJJLIIIJLLLLLLLZ()) {
                            getQuery().LJIIJ(R.id.f_a).LJJIJLIJ(4);
                        } else {
                            getQuery().LJIIJ(R.id.f_a).LJJIJLIJ(0);
                            getQuery().LJIIJ(R.id.f_a).LJJII(R.string.__res_0x7f111b31);
                        }
                        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.z0k);
                        asyncQueryLJIIJ2.LJJIJLIJ(0);
                        asyncQueryLJIIJ2.LJIILIIL(R.drawable.__res_0x7f0813e6);
                    }
                    LocalExposureFloatingBarStruct localExposureFloatingBarStructLJJLIIIJLJLI5 = LJJLIIIJLJLI();
                    if (localExposureFloatingBarStructLJJLIIIJLJLI5 != null && Intrinsics.areEqual(localExposureFloatingBarStructLJJLIIIJLJLI5.getHasHotMap(), Boolean.TRUE)) {
                        MapService.LIZ().load3DMapPluginAndCheckUpgrade(getQContext().context(), true, null);
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        boolean zIsFromPostList;
        String from;
        boolean z;
        LocalExposureFloatingBarStruct bar;
        Integer type;
        String from2;
        boolean zIsVideoAnalyzeShown;
        LocalExposureFloatingBarStruct bar2;
        LocalExposureFloatingBarStruct bar3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        C16DV.LIZ.getClass();
        FeedParam feedParamLJJ = params.LJJ();
        if (feedParamLJJ != null) {
            zIsFromPostList = feedParamLJJ.isFromPostList();
        } else {
            zIsFromPostList = false;
        }
        FeedParam feedParamLJJ2 = params.LJJ();
        String text = null;
        if (feedParamLJJ2 != null) {
            from = feedParamLJJ2.getFrom();
        } else {
            from = null;
        }
        if (!TextUtils.equals("from_nearby", from) && !TextUtils.equals("homepage_fresh", eventType)) {
            z = false;
        } else {
            z = true;
            LocalExposureStruct localExposure = aweme.getLocalExposure();
            if (localExposure != null && (bar = localExposure.getBar()) != null && (type = bar.getType()) != null && type.intValue() == 1011) {
                if (C2401111IsM.LIZIZ.LJJZZI(aweme)) {
                    return 0;
                }
                return 8;
            }
        }
        FeedParam feedParamLJJ3 = params.LJJ();
        if (feedParamLJJ3 != null) {
            from2 = feedParamLJJ3.getFrom();
        } else {
            from2 = null;
        }
        boolean zEquals = TextUtils.equals("from_profile_self", from2);
        if (params.LJJ() != null) {
            DetailFeedManager.LIZ.getClass();
            zIsVideoAnalyzeShown = DetailFeedManager.LIZ().isVideoAnalyzeShown(params.LJJ(), aweme);
        } else {
            zIsVideoAnalyzeShown = false;
        }
        if (zIsFromPostList) {
            if (zEquals && !zIsVideoAnalyzeShown && NearbyServiceImpl.LIZIZ().LJJLIIIJLJLI()) {
                LocalExposureStruct localExposure2 = aweme.getLocalExposure();
                if (localExposure2 != null && (bar3 = localExposure2.getBar()) != null) {
                    text = bar3.getText();
                }
                if (StringUtilsKt.isNonNullOrEmpty(text)) {
                    return 0;
                }
                return 8;
            }
            return 8;
        }
        if (z && C16EO.LJJJJJL(aweme) && !zIsVideoAnalyzeShown) {
            LocalExposureStruct localExposure3 = aweme.getLocalExposure();
            if (localExposure3 != null && (bar2 = localExposure3.getBar()) != null) {
                text = bar2.getText();
            }
            if (StringUtilsKt.isNonNullOrEmpty(text)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }
}
