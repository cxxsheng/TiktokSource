package kotlin.jvm.internal;

import X.C0OBI;
import X.C0OBM;
import X.C0Z4V;
import X.C1056203xt;
import X.C1166420gLl;
import X.C1168970gPs;
import X.C1170640gSZ;
import X.C1181120gjT;
import X.C1192050h16;
import X.C1199830hDe;
import X.C1205140hMD;
import X.C1213590hZq;
import X.C1213630hZu;
import X.C1224800hrv;
import X.C1229970i0G;
import X.C1231710i34;
import X.C1339250kqW;
import X.C19512111Fk;
import X.C410650Fwi;
import X.C562600LvD;
import X.C568960MDb;
import X.C877770YOu;
import X.C898510Z6o;
import X.InterfaceC1192080h19;
import X.InterfaceC1192100h1B;
import X.InterfaceC1203780hK1;
import X.InterfaceC537170KvI;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment;
import com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeResult;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryDTO;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.tabguide.ImageGuide;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenDetailVideoListMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.OpenVideoListMethod;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRemoveRightArrowExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hubble.feed.component.MiddlePageMonitorComponent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter;
import com.ss.android.ugc.aweme.profile.model.PostTabFragmentViewModel;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.router.SearchAiRouterInterceptor;
import com.ss.android.ugc.aweme.search.ai.router.SearchOriginalPageRouterInterceptor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiCommandHandleViewModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.CommonSearchServiceImpl;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModule;
import com.ss.android.ugc.aweme.search.mob.ECSearchReCreateEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.videonotes.detailbutton.SearchVideoNotesBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.widget.scandot.PhotoSearchScanDotContainer;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ALambdaS249S0300000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(Context context, LPPSearchVideoSnapshotModule lPPSearchVideoSnapshotModule, LongPressPanelCommonItemView longPressPanelCommonItemView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = lPPSearchVideoSnapshotModule;
        this.l1 = longPressPanelCommonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(RelativeLayout relativeLayout, Aweme aweme, PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = relativeLayout;
        this.l0 = aweme;
        this.l2 = pinchSlidesButtonBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(SearchHistoryPO searchHistoryPO, AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager, SearchHistoryDTO searchHistoryDTO, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchHistoryPO;
        this.l2 = absCrossDeviceSearchHistoryManager;
        this.l0 = searchHistoryDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(ImageGuide imageGuide, SearchTabWithTagView searchTabWithTagView, SearchTabWithTagView searchTabWithTagView2, int i) {
        super(1);
        this.$t = i;
        this.l2 = imageGuide;
        this.l0 = searchTabWithTagView;
        this.l1 = searchTabWithTagView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(DetailPagePanelParams detailPagePanelParams, DetailPagePanelParams detailPagePanelParams2, Aweme aweme, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = detailPagePanelParams;
        this.l0 = detailPagePanelParams2;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(QModel qModel, QUIManager qUIManager, SearchVideoNotesBottomBtnPresenter searchVideoNotesBottomBtnPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = qUIManager;
        this.l2 = searchVideoNotesBottomBtnPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(PandaTabLayout pandaTabLayout, PostTabFragmentViewModel postTabFragmentViewModel, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l2 = pandaTabLayout;
        this.l1 = postTabFragmentViewModel;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(SearchAiRouterInterceptor searchAiRouterInterceptor, Context context, RouteIntent routeIntent, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchAiRouterInterceptor;
        this.l0 = context;
        this.l1 = routeIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(SearchOriginalPageRouterInterceptor searchOriginalPageRouterInterceptor, Context context, RouteIntent routeIntent, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchOriginalPageRouterInterceptor;
        this.l0 = context;
        this.l1 = routeIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(SearchAiCommandHandleViewModule searchAiCommandHandleViewModule, AiStreamCommand aiStreamCommand, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchAiCommandHandleViewModule;
        this.l0 = aiStreamCommand;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(ECSearchParam eCSearchParam, ECSearchParam eCSearchParam2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l0 = eCSearchParam;
        this.l1 = eCSearchParam2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(PhotoSearchModelV1 photoSearchModelV1, CommodityResultParam commodityResultParam, SearchPhotoRequest searchPhotoRequest, int i) {
        super(1);
        this.$t = i;
        this.l2 = photoSearchModelV1;
        this.l1 = commodityResultParam;
        this.l0 = searchPhotoRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(PhotoSearchModelV1 photoSearchModelV1, SearchPhotoRequest searchPhotoRequest, CommodityResultParam commodityResultParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = photoSearchModelV1;
        this.l0 = searchPhotoRequest;
        this.l1 = commodityResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(PhotoSearchScanDotContainer photoSearchScanDotContainer, C1199830hDe c1199830hDe, C1056203xt c1056203xt, int i) {
        super(1);
        this.$t = i;
        this.l2 = photoSearchScanDotContainer;
        this.l1 = c1199830hDe;
        this.l0 = c1056203xt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(List list, List<SearchHistoryPO> list2, AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager, List<SearchHistoryDTO> list3) {
        super(1);
        this.$t = list3;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = absCrossDeviceSearchHistoryManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(List list, List<String> list2, List<String> list3, List<IBridgeMethod> list4) {
        super(1);
        this.$t = list4;
        this.l2 = list;
        this.l1 = list2;
        this.l0 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TopOneCardModule topOneCardModule, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = topOneCardModule;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SearchVideoNotesBottomBtnPresenter.LJJJJLI((QModel) aLambdaS249S0300000_26.l0, (QUIManager) aLambdaS249S0300000_26.l1, (SearchVideoNotesBottomBtnPresenter) aLambdaS249S0300000_26.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        ((PhotoSearchModelV1) aLambdaS249S0300000_26.l2).ml1((SearchPhotoRequest) aLambdaS249S0300000_26.l0, (CommodityResultParam) aLambdaS249S0300000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ((ImageGuide) aLambdaS249S0300000_26.l2).LJ((SearchTabWithTagView) aLambdaS249S0300000_26.l0, bitmap);
        ((ImageGuide) aLambdaS249S0300000_26.l2).LIZLLL((SearchTabWithTagView) aLambdaS249S0300000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        IBridgeMethod it = (IBridgeMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringsKt__StringsJVMKt.startsWith$default(it.getName(), "x.", false, 2, null)) {
            ((List) aLambdaS249S0300000_26.l2).add(it.getName());
        }
        boolean zContains = ((List) aLambdaS249S0300000_26.l1).contains(it.getName());
        if (zContains) {
            ((List) aLambdaS249S0300000_26.l0).add(it);
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        IBridgeMethod it = (IBridgeMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (StringsKt__StringsJVMKt.startsWith$default(it.getName(), "x.", false, 2, null)) {
            ((List) aLambdaS249S0300000_26.l2).add(it.getName());
        }
        boolean zContains = ((List) aLambdaS249S0300000_26.l1).contains(it.getName());
        if (zContains) {
            ((List) aLambdaS249S0300000_26.l0).add(it);
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        CrashlyticsWrapper.log("SearchAiRouterInterceptor", "syncLoadPlugin load success.");
        return Boolean.valueOf(((SearchAiRouterInterceptor) aLambdaS249S0300000_26.l2).innerOnInterceptRoute((Context) aLambdaS249S0300000_26.l0, (RouteIntent) aLambdaS249S0300000_26.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        CrashlyticsWrapper.log("SearchAiRouterInterceptor", "syncLoadPlugin load success.");
        return Boolean.valueOf(((SearchOriginalPageRouterInterceptor) aLambdaS249S0300000_26.l2).innerOnInterceptRoute((Context) aLambdaS249S0300000_26.l0, (RouteIntent) aLambdaS249S0300000_26.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        C1170640gSZ c1170640gSZ = (C1170640gSZ) obj;
        if (c1170640gSZ != null && !Intrinsics.areEqual(c1170640gSZ.LIZLLL(), ((C1170640gSZ) aLambdaS249S0300000_26.l1).LIZLLL())) {
            ((ECSearchFragment) aLambdaS249S0300000_26.l2).updateSkin((SmartImageView) aLambdaS249S0300000_26.l0, (C1170640gSZ) aLambdaS249S0300000_26.l1, c1170640gSZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<C1199830hDe, Boolean> pointClickCallback = ((PhotoSearchScanDotContainer) aLambdaS249S0300000_26.l2).getPointClickCallback();
        if (pointClickCallback != null && pointClickCallback.invoke((C1199830hDe) aLambdaS249S0300000_26.l1).booleanValue()) {
            ((PhotoSearchScanDotContainer) aLambdaS249S0300000_26.l2).setLastSelectedDotView((C1056203xt) aLambdaS249S0300000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        ((SearchHistoryPO) aLambdaS249S0300000_26.l1).setSyncSuccessful(true);
        AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager = (AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2;
        absCrossDeviceSearchHistoryManager.LJJIIJZLJL(absCrossDeviceSearchHistoryManager.memorySearchHistory);
        String strLJIJJLI = ((AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2).currentUserId);
        sb.append(" pushSearchHistory success, history: ");
        sb.append((SearchHistoryDTO) aLambdaS249S0300000_26.l0);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        SearchAwemeResult searchAwemeResult = (SearchAwemeResult) obj;
        Intrinsics.checkNotNull(searchAwemeResult);
        C562600LvD.LIZ = new C410650Fwi(searchAwemeResult);
        Bundle bundle = new Bundle();
        bundle.putString("id", ((InterfaceC1192100h1B) aLambdaS249S0300000_26.l1).getCurrent_item_id());
        String enter_from = ((InterfaceC1192100h1B) aLambdaS249S0300000_26.l1).getEnter_from();
        if (enter_from == null) {
            enter_from = "general_search";
        }
        bundle.putString("refer", enter_from);
        bundle.putString("video_from", "from_search_mix");
        bundle.putInt("page_type", 9);
        C1192050h16 c1192050h16 = (C1192050h16) aLambdaS249S0300000_26.l2;
        c1192050h16.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) c1192050h16.provideContext(Context.class), "//aweme/detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS249S0300000_26.l0, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1192080h19.class)), null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PandaTabLayout pandaTabLayout = (PandaTabLayout) aLambdaS249S0300000_26.l2;
        if (zBooleanValue) {
            i = 2;
        } else {
            i = 3;
        }
        pandaTabLayout.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("to_layout_status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_video_switch_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "com.ss.android.ugc.aweme.profile.panda.PandaTabLayout", "mobSerialSwitchClick", "(I)V", "0");
        if (zBooleanValue) {
            ((PostTabFragmentViewModel) aLambdaS249S0300000_26.l1).Zk1().postValue(1);
        } else {
            ((PostTabFragmentViewModel) aLambdaS249S0300000_26.l1).Zk1().postValue(2);
        }
        final PandaTabLayout pandaTabLayout2 = (PandaTabLayout) aLambdaS249S0300000_26.l2;
        DmtTabLayout dmtTabLayout = pandaTabLayout2.e;
        if (dmtTabLayout != null) {
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS249S0300000_26.l0;
            TimonTransmit.android_view_View_postDelayed(dmtTabLayout, new Runnable() { // from class: X.0hiA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxPopover duxPopover;
                    if (!fragmentActivity.isFinishing() && (duxPopover = pandaTabLayout2.i) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                }
            }, 260L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        SearchAiCommandHandleViewModule searchAiCommandHandleViewModule = (SearchAiCommandHandleViewModule) aLambdaS249S0300000_26.l2;
        AiStreamCommand aiStreamCommand = (AiStreamCommand) aLambdaS249S0300000_26.l0;
        searchAiCommandHandleViewModule.getClass();
        Integer dataToken = aiStreamCommand.getDataToken();
        C1205140hMD c1205140hMD2 = null;
        if (dataToken != null) {
            int iIntValue = dataToken.intValue();
            C0Z4V c0z4vI0 = searchAiCommandHandleViewModule.I0();
            if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iIntValue);
            } else {
                aiCardClientDataHolderLJLIL = null;
            }
        } else {
            aiCardClientDataHolderLJLIL = null;
        }
        SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
        C898510Z6o c898510Z6oK0 = searchAiCommandHandleViewModule.K0();
        C0Z4V c0z4vI02 = searchAiCommandHandleViewModule.I0();
        if (c0z4vI02 != null) {
            c1205140hMD2 = c0z4vI02.b;
        }
        searchAiKeepLiveStructGenerate.LIZIZ(aiStreamCommand, aiCardClientDataHolderLJLIL, c898510Z6oK0, c1205140hMD2, searchAiCommandHandleViewModule.d, true, new ALambdaS910S0100000_26(searchAiCommandHandleViewModule, 349));
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = ((SearchAiCommandHandleViewModule) aLambdaS249S0300000_26.l2).L0();
        if (searchAiStreamControlManageVML0 != null) {
            searchAiStreamControlManageVML0.Zk1((AiStreamCommand) aLambdaS249S0300000_26.l0);
        }
        ((Ref.BooleanRef) aLambdaS249S0300000_26.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        int bottom;
        C1170640gSZ c1170640gSZ = (C1170640gSZ) obj;
        if (c1170640gSZ != null && !Intrinsics.areEqual(c1170640gSZ.LIZLLL(), ((C1170640gSZ) aLambdaS249S0300000_26.l1).LIZLLL())) {
            if (((SearchResultCommodityFragment) aLambdaS249S0300000_26.l2).f9497Y != null) {
                bottom = (int) (r0.getBottom() + UIUtils.dip2Px(((SearchResultCommodityFragment) aLambdaS249S0300000_26.l2).getContext(), 20.0f));
            } else {
                bottom = 0;
            }
            SearchResultCommodityFragment searchResultCommodityFragment = (SearchResultCommodityFragment) aLambdaS249S0300000_26.l2;
            C1168970gPs c1168970gPs = searchResultCommodityFragment.S4;
            if (c1168970gPs != null) {
                c1168970gPs.Yk1((SmartImageView) aLambdaS249S0300000_26.l0, searchResultCommodityFragment.l, searchResultCommodityFragment.f9480m, (C1170640gSZ) aLambdaS249S0300000_26.l1, c1170640gSZ, searchResultCommodityFragment.getActivity(), bottom, ((SearchResultCommodityFragment) aLambdaS249S0300000_26.l2).R4);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        String enterFrom;
        String searchChannel;
        String searchEntrance;
        ECSearchCommodityResponse eCSearchCommodityResponse = (ECSearchCommodityResponse) obj;
        if (eCSearchCommodityResponse != null && eCSearchCommodityResponse.status_code == 0) {
            PhotoSearchModelV1 photoSearchModelV1 = (PhotoSearchModelV1) aLambdaS249S0300000_26.l2;
            photoSearchModelV1.N = true;
            photoSearchModelV1.kl1(eCSearchCommodityResponse, false, (CommodityResultParam) aLambdaS249S0300000_26.l1);
            ((PhotoSearchModelV1) aLambdaS249S0300000_26.l2).il1(eCSearchCommodityResponse, (CommodityResultParam) aLambdaS249S0300000_26.l1);
            ECSearchReCreateEvent eCSearchReCreateEvent = new ECSearchReCreateEvent();
            PhotoEnterModel photoEnterModel = ((PhotoSearchModelV1) aLambdaS249S0300000_26.l2).e;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("search_scene", "ecom_photo_search");
            String str = "";
            if (photoEnterModel == null || (enterFrom = photoEnterModel.getEnterFrom()) == null) {
                enterFrom = "";
            }
            linkedHashMap.put("search_enter_from", enterFrom);
            if (photoEnterModel == null || (searchChannel = photoEnterModel.getSearchChannel()) == null) {
                searchChannel = "";
            }
            linkedHashMap.put("channel", searchChannel);
            if (photoEnterModel != null && (searchEntrance = photoEnterModel.getSearchEntrance()) != null) {
                str = searchEntrance;
            }
            linkedHashMap.put("search_entrance", str);
            eCSearchReCreateEvent.appendExtraParams(linkedHashMap);
            eCSearchReCreateEvent.post();
        } else {
            ((PhotoSearchModelV1) aLambdaS249S0300000_26.l2).ml1((SearchPhotoRequest) aLambdaS249S0300000_26.l0, (CommodityResultParam) aLambdaS249S0300000_26.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        Iterator it = ((List) aLambdaS249S0300000_26.l0).iterator();
        while (it.hasNext()) {
            ((SearchHistoryPO) it.next()).setSyncSuccessful(true);
        }
        AbsCrossDeviceSearchHistoryManager absCrossDeviceSearchHistoryManager = (AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2;
        absCrossDeviceSearchHistoryManager.LJJIIJZLJL(absCrossDeviceSearchHistoryManager.memorySearchHistory);
        String strLJIJJLI = ((AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2).LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbsCrossDeviceSearchHistoryManager) aLambdaS249S0300000_26.l2).currentUserId);
        sb.append(" batchPushSearchHistory success, syncList: ");
        sb.append((List) aLambdaS249S0300000_26.l1);
        C1181120gjT.LIZLLL(strLJIJJLI, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        SearchAwemeResult searchAwemeResult = (SearchAwemeResult) obj;
        Intrinsics.checkNotNull(searchAwemeResult);
        C562600LvD.LIZ = new C410650Fwi(searchAwemeResult);
        Bundle bundle = new Bundle();
        bundle.putString("id", ((JSONObject) aLambdaS249S0300000_26.l1).optString("current_item_id"));
        bundle.putString("refer", ((JSONObject) aLambdaS249S0300000_26.l1).optString("enter_from", "general_search"));
        bundle.putString("video_from", "from_search_mix");
        bundle.putInt("page_type", 9);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((OpenVideoListMethod) aLambdaS249S0300000_26.l2).getContext(), "//aweme/detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
        ((InterfaceC537170KvI) aLambdaS249S0300000_26.l0).onSuccess(new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        String str;
        String str2;
        HashMap extras = (HashMap) obj;
        Intrinsics.checkNotNullParameter(extras, "$this$extras");
        extras.put("dpp_detail_title", ((DetailPagePanelParams) aLambdaS249S0300000_26.l2).s);
        Aweme aweme = ((DetailPagePanelParams) aLambdaS249S0300000_26.l2).b.getAweme();
        if (aweme != null && aweme.isAd()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extras.put("from_group_if_ad", str);
        DetailPagePanelParams detailPagePanelParams = (DetailPagePanelParams) aLambdaS249S0300000_26.l2;
        String aid = ((Aweme) aLambdaS249S0300000_26.l0).getAid();
        Map map = (Map) aLambdaS249S0300000_26.l1;
        if (map != null) {
            str2 = (String) map.get("key_word");
        } else {
            str2 = null;
        }
        extras.put("recommend_rank", String.valueOf(detailPagePanelParams.LLIILII(aid, str2)));
        extras.put("enter_panel_action", ((DetailPagePanelParams) aLambdaS249S0300000_26.l2).d);
        Aweme aweme2 = (Aweme) aLambdaS249S0300000_26.l0;
        String eventType = ((DetailPagePanelParams) aLambdaS249S0300000_26.l2).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        extras.put("detail_panel_flow", C1229970i0G.LIZ(aweme2, eventType, true, ((DetailPagePanelParams) aLambdaS249S0300000_26.l2).getAweme().getAid(), null, null, 48));
        Map map2 = (Map) aLambdaS249S0300000_26.l1;
        if (map2 != null) {
            extras.putAll(map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        TypeWords typeWords;
        Word word;
        String word2;
        String id;
        String requestId;
        List<TypeWords> listLIZ;
        TypeWords typeWords2;
        List<Word> listLIZLLL;
        Word word3;
        List<TypeWords> listLIZ2;
        TypeWords typeWords3;
        List<Word> listLIZLLL2;
        Word word4;
        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) obj;
        List<TypeWords> listLIZ3 = suggestWordResponse.LIZ();
        if (listLIZ3 != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) != null) {
            TextView textView = (TextView) aLambdaS249S0300000_26.l1;
            DoubleColumnFragment doubleColumnFragment = (DoubleColumnFragment) aLambdaS249S0300000_26.l2;
            Aweme aweme = (Aweme) aLambdaS249S0300000_26.l0;
            List<Word> listLIZLLL3 = typeWords.LIZLLL();
            if (listLIZLLL3 != null && (word = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL3)) != null && (word2 = word.getWord()) != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(240L);
                objectAnimatorOfFloat.start();
                doubleColumnFragment.q = suggestWordResponse;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("words_source", "search_bar_outer");
                eventMapBuilder.appendParam("search_entrance_style", "input");
                eventMapBuilder.appendParam("is_search_button", ProfileManager.VERSION);
                eventMapBuilder.appendParam("enter_from_second", "global_model");
                eventMapBuilder.appendParam("enter_from", doubleColumnFragment.f9873m);
                SuggestWordResponse suggestWordResponse2 = doubleColumnFragment.q;
                String word5 = null;
                if (suggestWordResponse2 != null && (listLIZ2 = suggestWordResponse2.LIZ()) != null && (typeWords3 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null && (listLIZLLL2 = typeWords3.LIZLLL()) != null && (word4 = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL2)) != null) {
                    id = word4.getId();
                } else {
                    id = null;
                }
                eventMapBuilder.appendParam("group_id", id);
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                eventMapBuilder.appendParam("impr_id", requestId);
                SuggestWordResponse suggestWordResponse3 = doubleColumnFragment.q;
                if (suggestWordResponse3 != null && (listLIZ = suggestWordResponse3.LIZ()) != null && (typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (listLIZLLL = typeWords2.LIZLLL()) != null && (word3 = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null) {
                    word5 = word3.getWord();
                }
                eventMapBuilder.appendParam("words_content", word5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment", "com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment", "mobWordShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                if (textView != null) {
                    textView.setText(word2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        RefreshStatus refreshStatus = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(refreshStatus, "refreshStatus");
        int i = C568960MDb.LIZ[refreshStatus.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i == 2) {
                MiddlePageMonitorComponent middlePageMonitorComponent = (MiddlePageMonitorComponent) aLambdaS249S0300000_26.l2;
                boolean z = ((Ref.BooleanRef) aLambdaS249S0300000_26.l0).element;
                long j = ((Ref.LongRef) aLambdaS249S0300000_26.l1).element;
                if (!z) {
                    middlePageMonitorComponent.getClass();
                } else {
                    C1231710i34 c1231710i34 = middlePageMonitorComponent.b;
                    if (C1224800hrv.LJIIIIZZ != 0 && C1224800hrv.LJIIIZ != 0) {
                        c1231710i34.LJII = C1224800hrv.LJIIIIZZ;
                        c1231710i34.LJIIIIZZ = C1224800hrv.LJIIIZ;
                    } else {
                        c1231710i34.LJII = j;
                        c1231710i34.LJIIIIZZ = System.currentTimeMillis();
                    }
                }
                ((Ref.BooleanRef) aLambdaS249S0300000_26.l0).element = false;
                C1231710i34 c1231710i342 = ((MiddlePageMonitorComponent) aLambdaS249S0300000_26.l2).b;
                if (C1224800hrv.LJIIJ != 0) {
                    c1231710i342.LJ = C1224800hrv.LJIIJ;
                    c1231710i342.LJI = System.currentTimeMillis();
                    C1224800hrv.LJIIJ = 0L;
                    c1231710i342.LJIIL = 0;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1231710i342.LJ = jCurrentTimeMillis;
                    c1231710i342.LJI = jCurrentTimeMillis;
                    if (C1224800hrv.LJIIJJI) {
                        i2 = 2;
                    }
                    c1231710i342.LJIIL = i2;
                }
            }
        } else {
            ((Ref.LongRef) aLambdaS249S0300000_26.l1).element = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        ICommonSearchService iCommonSearchServiceLJFF;
        SearchResultParam searchResultParam;
        SearchEnterParam searchEnterParam;
        String str;
        ?? userId;
        List<C0OBI> list = (List) obj;
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            ECSearchParam eCSearchParam = (ECSearchParam) aLambdaS249S0300000_26.l0;
            if (eCSearchParam != null) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS249S0300000_26.l1;
                if (eCSearchParam.getEnterFrom() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) objectRef.element);
                    sb.append(eCSearchParam.getEnterFrom());
                    objectRef.element = StringBuilderCache.release(sb);
                }
                if (eCSearchParam.getSearchChannel() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) objectRef.element);
                    sb2.append(eCSearchParam.getSearchChannel());
                    objectRef.element = StringBuilderCache.release(sb2);
                }
                if (eCSearchParam.getAuthorId() != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) objectRef.element);
                    sb3.append(eCSearchParam.getAuthorId());
                    objectRef.element = StringBuilderCache.release(sb3);
                }
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonSearchService.class, false);
            if (serviceFromMap != null) {
                iCommonSearchServiceLJFF = (ICommonSearchService) serviceFromMap;
            } else {
                iCommonSearchServiceLJFF = CommonSearchServiceImpl.LJFF();
            }
            if (iCommonSearchServiceLJFF != null && (userId = iCommonSearchServiceLJFF.getUserId()) != 0) {
                ((Ref.ObjectRef) aLambdaS249S0300000_26.l2).element = userId;
            }
            ECSearchParam eCSearchParam2 = (ECSearchParam) aLambdaS249S0300000_26.l0;
            for (C0OBI c0obi : list) {
                if (eCSearchParam2 != null && (searchResultParam = eCSearchParam2.getSearchResultParam()) != null && (searchEnterParam = eCSearchParam2.getSearchEnterParam()) != null && (str = c0obi.LIZLLL) != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null) {
                        iCommodityBusinessServiceLIZ.LJI(searchEnterParam, searchResultParam, str);
                    }
                    C0OBM.LIZIZ.LIZ().LIZ(c0obi);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) throws Throwable {
        int i;
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS249S0300000_26.l0), R.layout.__res_0x7f0d0945, customTail, true);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wia);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).f12114m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wh__res_0x7f0a936b);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2m8_res_0x7f0aba1f);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).j = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e3);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).k = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9__res_0x7f0a58e5);
        ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).o = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_a_res_0x7f0a58e6);
        DuxImageView duxImageView = ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).o;
        if (duxImageView != null) {
            if (LongPressPanelRemoveRightArrowExp.LIZ()) {
                i = 8;
            } else {
                i = 0;
            }
            duxImageView.setVisibility(i);
        }
        ((LongPressPanelCommonItemView) aLambdaS249S0300000_26.l1).E1(((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).l);
        if (((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).LJIL().LIZ()) {
            ((LPPSearchVideoSnapshotModule) aLambdaS249S0300000_26.l2).LJJIL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0120 A[PHI: r4
      0x0120: PHI (r4v12 android.graphics.Bitmap) = (r4v7 android.graphics.Bitmap), (r4v13 android.graphics.Bitmap) binds: [B:51:0x011e, B:16:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS249S0300000_26 r48, java.lang.Object r49) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS249S0300000_26.invoke$14(kotlin.jvm.internal.ALambdaS249S0300000_26, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        List<? extends Aweme> list = (List) obj;
        try {
            String string = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS249S0300000_26.l1, "currentAwemeId");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = ((JSONObject) aLambdaS249S0300000_26.l1).optString("enterFrom");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            boolean z = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS249S0300000_26.l1, "hasMore");
            boolean z2 = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS249S0300000_26.l1, "needProxyLoadMoreRequest");
            Bundle bundle = new Bundle();
            if (!z2) {
                C562600LvD.LIZ = C19512111Fk.LIZIZ.createAwemeModel(list);
                bundle.putString("id", string);
                bundle.putString("video_from", "from_rn_search");
            } else {
                C1213590hZq c1213590hZqLIZ = C1213630hZu.LIZ();
                Intrinsics.checkNotNull(list);
                c1213590hZqLIZ.LJJZ(list, z);
                C562600LvD.LIZ = c1213590hZqLIZ;
                bundle.putString("id", string);
                bundle.putString("video_from", "from_rn_search");
            }
            if (TextUtils.equals("entertainment", strOptString)) {
                bundle.putString("refer", "entertainment");
                String strOptString2 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("entertainment_id");
                String strOptString3 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("type");
                String strOptString4 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("order");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                C1339250kqW.LJFF(strOptString, strOptString2, strOptString3, strOptString4);
            } else {
                bundle.putString("refer", "general_search");
            }
            bundle.putInt("page_type", 9);
            SearchCrossPlatformServiceImpl.LIZ().getSearchKeyword();
            bundle.putString("search_keyword", "");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((OpenDetailVideoListMethod) aLambdaS249S0300000_26.l2).getContext(), "//detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            VideoPreLoadHelper.LIZ(list.get(0));
            JSONArray jSONArray = new JSONArray();
            InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aLambdaS249S0300000_26.l0;
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(jSONArray);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.OpenDetailVideoListMethod$handle$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "OpenDetailVideoListMethod");
            InterfaceC537170KvI interfaceC537170KvI2 = (InterfaceC537170KvI) aLambdaS249S0300000_26.l0;
            if (interfaceC537170KvI2 != null) {
                interfaceC537170KvI2.onFailed(0, e.getMessage());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS249S0300000_26 aLambdaS249S0300000_26, Object obj) {
        Context context;
        List<? extends Aweme> list = (List) obj;
        try {
            String string = JSONObjectProtectorUtils.getString((JSONObject) aLambdaS249S0300000_26.l1, "currentAwemeId");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = ((JSONObject) aLambdaS249S0300000_26.l1).optString("enterFrom");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            boolean z = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS249S0300000_26.l1, "hasMore");
            boolean z2 = JSONObjectProtectorUtils.getBoolean((JSONObject) aLambdaS249S0300000_26.l1, "needProxyLoadMoreRequest");
            Bundle bundle = new Bundle();
            if (!z2) {
                C562600LvD.LIZ = C19512111Fk.LIZIZ.createAwemeModel(list);
                bundle.putString("id", string);
                bundle.putString("video_from", "from_rn_search");
            } else {
                C1213590hZq c1213590hZqLIZ = C1213630hZu.LIZ();
                Intrinsics.checkNotNull(list);
                c1213590hZqLIZ.LJJZ(list, z);
                C562600LvD.LIZ = c1213590hZqLIZ;
                bundle.putString("id", string);
                bundle.putString("video_from", "from_rn_search");
            }
            if (TextUtils.equals("entertainment", strOptString)) {
                bundle.putString("refer", "entertainment");
                String strOptString2 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("entertainment_id");
                String strOptString3 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("type");
                String strOptString4 = ((JSONObject) aLambdaS249S0300000_26.l1).optString("order");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                C1339250kqW.LJFF(strOptString, strOptString2, strOptString3, strOptString4);
            } else {
                bundle.putString("refer", "general_search");
            }
            bundle.putInt("page_type", 9);
            SearchCrossPlatformServiceImpl.LIZ().getSearchKeyword();
            bundle.putString("search_keyword", "");
            WeakReference<Context> weakReference = ((com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.OpenDetailVideoListMethod) aLambdaS249S0300000_26.l2).b;
            if (weakReference != null) {
                context = weakReference.get();
            } else {
                context = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            VideoPreLoadHelper.LIZ(list.get(0));
            JSONArray jSONArray = new JSONArray();
            BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aLambdaS249S0300000_26.l0;
            if (iReturn != null) {
                iReturn.onSuccess(jSONArray);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.de.OpenDetailVideoListMethod$handle$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "OpenDetailVideoListMethod");
            BaseCommonJavaMethod.IReturn iReturn2 = (BaseCommonJavaMethod.IReturn) aLambdaS249S0300000_26.l0;
            if (iReturn2 != null) {
                iReturn2.onFailed(0, e.getMessage());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:283:0x03e3, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0318 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS249S0300000_26 r13, java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS249S0300000_26.invoke$6(kotlin.jvm.internal.ALambdaS249S0300000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(C1170640gSZ c1170640gSZ, ECSearchFragment eCSearchFragment, SmartImageView smartImageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1170640gSZ;
        this.l2 = eCSearchFragment;
        this.l0 = smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(JSONObject jSONObject, OpenDetailVideoListMethod openDetailVideoListMethod, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = openDetailVideoListMethod;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(Ref.LongRef longRef, MiddlePageMonitorComponent middlePageMonitorComponent, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = longRef;
        this.l2 = middlePageMonitorComponent;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(JSONObject jSONObject, com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail.OpenDetailVideoListMethod openDetailVideoListMethod, BaseCommonJavaMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = openDetailVideoListMethod;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(TextView textView, DoubleColumnFragment doubleColumnFragment, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = textView;
        this.l2 = doubleColumnFragment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(JSONObject jSONObject, OpenVideoListMethod openVideoListMethod, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = openVideoListMethod;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS249S0300000_26(InterfaceC1192100h1B interfaceC1192100h1B, InterfaceC1192100h1B interfaceC1192100h1B2, C1192050h16 c1192050h16, CompletionBlock<InterfaceC1192080h19> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l1 = interfaceC1192100h1B;
        this.l2 = interfaceC1192100h1B2;
        this.l0 = c1192050h16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS249S0300000_26(C1170640gSZ c1170640gSZ, SearchResultCommodityFragment searchResultCommodityFragment, SmartImageView smartImageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1170640gSZ;
        this.l2 = searchResultCommodityFragment;
        this.l0 = smartImageView;
    }
}
