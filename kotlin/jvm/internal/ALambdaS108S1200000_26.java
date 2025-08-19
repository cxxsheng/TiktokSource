package kotlin.jvm.internal;

import X.C0ZHL;
import X.C1022980ccP;
import X.C1208220hRB;
import X.C1208230hRC;
import X.InterfaceC1198180hAz;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryLocalRepository;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.AiChatOperationModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS108S1200000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S1200000_26 aLambdaS108S1200000_26, Object obj) {
        Object data;
        FeedStructModel struct = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        BusinessDataItem businessDataItem = struct.getBusinessDataItem();
        DynamicCardData dynamicCardData = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof DynamicCardData) {
            dynamicCardData = (DynamicCardData) data;
        }
        ((SearchAiHistoryLocalRepository) aLambdaS108S1200000_26.l2).LJIILJJIL(struct, aLambdaS108S1200000_26.s0, (HashMap) aLambdaS108S1200000_26.l1, dynamicCardData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS108S1200000_26 aLambdaS108S1200000_26, Object obj) {
        String enterFromSecond;
        SearchEnterParam searchEnterParamNa0;
        byte[] bArr = (byte[]) obj;
        PhotoSearchModel photoSearchModel = ((CropImagesCard) aLambdaS108S1200000_26.l2).d;
        if (photoSearchModel != null) {
            SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
            String str = aLambdaS108S1200000_26.s0;
            CropImagesCard cropImagesCard = (CropImagesCard) aLambdaS108S1200000_26.l2;
            searchPhotoRequest.LIZ = bArr;
            searchPhotoRequest.LJI = str;
            InterfaceC1198180hAz interfaceC1198180hAz = cropImagesCard.f;
            if (interfaceC1198180hAz != null && (searchEnterParamNa0 = interfaceC1198180hAz.na0()) != null) {
                enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchPhotoRequest.LJIIIZ = enterFromSecond;
            photoSearchModel.ol1(searchPhotoRequest, (CommodityResultParam) aLambdaS108S1200000_26.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS108S1200000_26 aLambdaS108S1200000_26, Object obj) {
        String enterFromSecond;
        SearchEnterParam searchEnterParamNa0;
        byte[] bArr = (byte[]) obj;
        PhotoSearchModelV1 photoSearchModelV1 = ((CropImagesCardV1) aLambdaS108S1200000_26.l2).d;
        if (photoSearchModelV1 != null) {
            SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
            String str = aLambdaS108S1200000_26.s0;
            CropImagesCardV1 cropImagesCardV1 = (CropImagesCardV1) aLambdaS108S1200000_26.l2;
            searchPhotoRequest.LIZ = bArr;
            searchPhotoRequest.LJI = str;
            InterfaceC1198180hAz interfaceC1198180hAz = cropImagesCardV1.f;
            if (interfaceC1198180hAz != null && (searchEnterParamNa0 = interfaceC1198180hAz.na0()) != null) {
                enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchPhotoRequest.LJIIIZ = enterFromSecond;
            PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest, (CommodityResultParam) aLambdaS108S1200000_26.l1, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S1200000_26 aLambdaS108S1200000_26, Object obj) {
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String eventType = ((DetailPagePanelParams) aLambdaS108S1200000_26.l2).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        track.put("enter_from", eventType);
        String aid = ((Aweme) aLambdaS108S1200000_26.l1).getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        track.put("group_id", aid);
        String authorUid = ((Aweme) aLambdaS108S1200000_26.l1).getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        track.put("author_id", authorUid);
        String str2 = ((DetailPagePanelParams) aLambdaS108S1200000_26.l2).n;
        if (str2 != null) {
            str = str2;
        }
        track.put("process_id", str);
        track.put("slide_type", ((DetailPagePanelParams) aLambdaS108S1200000_26.l2).E);
        C1022980ccP.LIZIZ("enter_method", aLambdaS108S1200000_26.s0, track);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS108S1200000_26 aLambdaS108S1200000_26, Object obj) {
        Fragment fragment;
        Map map;
        String clickType = (String) obj;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        C0ZHL c0zhlB0 = ((AiChatOperationModule) aLambdaS108S1200000_26.l2).B0();
        Fragment fragment2 = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b91781.c32539", pageFinderVia);
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL(clickType);
        searchResultClickEvent.LJJIIZ(mapCreateReportParams);
        Map map2 = (Map) aLambdaS108S1200000_26.l1;
        if (map2 != null) {
            map = MapsKt__MapsKt.toMap(map2);
        } else {
            map = null;
        }
        searchResultClickEvent.LJJ(map, false);
        searchResultClickEvent.post();
        Map map3 = (Map) aLambdaS108S1200000_26.l1;
        String strLIZ = C1208230hRC.LIZ(((AiChatOperationModule) aLambdaS108S1200000_26.l2).L0(), aLambdaS108S1200000_26.s0);
        C0ZHL c0zhlB02 = ((AiChatOperationModule) aLambdaS108S1200000_26.l2).B0();
        if (c0zhlB02 != null) {
            fragment2 = c0zhlB02.LIZIZ;
        }
        C1208220hRB.LIZ(map3, "select_text", strLIZ, clickType, fragment2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1200000_26(CropImagesCardV1 cropImagesCardV1, CommodityResultParam commodityResultParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = cropImagesCardV1;
        this.l1 = commodityResultParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1200000_26(DetailPagePanelParams detailPagePanelParams, Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = detailPagePanelParams;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S1200000_26(AiChatOperationModule aiChatOperationModule, AiChatOperationModule aiChatOperationModule2, Map<String, ? extends Object> map, String str) {
        super(1);
        this.$t = str;
        this.l2 = aiChatOperationModule;
        this.l1 = aiChatOperationModule2;
        this.s0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1200000_26(CropImagesCard cropImagesCard, CommodityResultParam commodityResultParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = cropImagesCard;
        this.l1 = commodityResultParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S1200000_26(SearchAiHistoryLocalRepository searchAiHistoryLocalRepository, SearchAiHistoryLocalRepository searchAiHistoryLocalRepository2, String str, HashMap<String, Map<String, List<String>>> map) {
        super(1);
        this.$t = map;
        this.l2 = searchAiHistoryLocalRepository;
        this.s0 = searchAiHistoryLocalRepository2;
        this.l1 = str;
    }
}
