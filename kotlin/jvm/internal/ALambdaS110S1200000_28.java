package kotlin.jvm.internal;

import X.AbstractC1335600kkd;
import X.C0SIU;
import X.C1335380kkH;
import X.C1335890kl6;
import X.C1338880kpv;
import X.C1340590ksg;
import X.C1IUN;
import X.C2125108Ec;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC940690aTg;
import android.view.ActionMode;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.fe.method.commerce.OpenPublishMethod;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.openplatform.share.OpenPlatformVideoAnchorPublishCallback;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.external.mpf.MPFPlusLongPressComponent;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS110S1200000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(MPFPlusLongPressComponent mPFPlusLongPressComponent, AlbumImportConfig albumImportConfig, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = mPFPlusLongPressComponent;
        this.l1 = albumImportConfig;
        this.s0 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS489S0200000_16((MPFPlusLongPressComponent) aLambdaS110S1200000_28.l2, (AlbumImportConfig) aLambdaS110S1200000_28.l1, 329)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS79S1000000_28(aLambdaS110S1200000_28.s0, 11)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(339)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        TextView textView;
        ActionMode.Callback searchTvSelectionCallback;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (!((DescWidget) aLambdaS110S1200000_28.l2).LJIILL().isFinishing()) {
            ((TextView) aLambdaS110S1200000_28.l1).setTextIsSelectable(true);
            TextView textView2 = (TextView) aLambdaS110S1200000_28.l1;
            textView2.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f06001f));
            TextView textView3 = (TextView) aLambdaS110S1200000_28.l1;
            ISearchTvSelectionService iSearchTvSelectionServiceK = C1IUN.LIZJ.k();
            if (iSearchTvSelectionServiceK != null && (searchTvSelectionCallback = iSearchTvSelectionServiceK.setSearchTvSelectionCallback((textView = (TextView) aLambdaS110S1200000_28.l1), new ALambdaS104S1200000_22((DescWidget) aLambdaS110S1200000_28.l2, aLambdaS110S1200000_28.s0, textView, 5), new ALambdaS147S1100000_22((DescWidget) aLambdaS110S1200000_28.l2, aLambdaS110S1200000_28.s0, 12))) != null) {
                textView3.setCustomSelectionActionModeCallback(searchTvSelectionCallback);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
        C942780aX3 c942780aX3 = new C942780aX3();
        String str = aLambdaS110S1200000_28.s0;
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("enter_from", str, c940680aTf);
        c942780aX3.LJ("shoot_way", ((OpenPublishMethod) aLambdaS110S1200000_28.l2).c, c940680aTf);
        c942780aX3.LJ("creation_id", ((OpenPublishMethod) aLambdaS110S1200000_28.l2).a, c940680aTf);
        c942780aX3.LIZ(((IExternalService) aLambdaS110S1200000_28.l1).publishService().getPublishTaskSize(), "publish_cnt");
        Map<String, String> shootCommonParams = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams();
        if (shootCommonParams != null) {
            ((HashMap) c942780aX3.LIZ).putAll(shootCommonParams);
        }
        iAVMobServiceProvideMobService.onEventV3("shoot", c942780aX3.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        JSONObject jSONObjectLIZIZ;
        AbstractC1335600kkd checkEnable = (AbstractC1335600kkd) obj;
        Intrinsics.checkNotNullParameter(checkEnable, "$this$checkEnable");
        String str = aLambdaS110S1200000_28.s0;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(checkEnable.LIZ, CommonUtilsKt.LJJIII(((C1338880kpv) aLambdaS110S1200000_28.l1).LJ()));
        String str2 = checkEnable.LIZIZ;
        String useSameAction = ((MusicDetail) aLambdaS110S1200000_28.l2).getUseSameAction();
        if (useSameAction != null) {
            jSONObjectLIZIZ = checkEnable.LIZIZ(useSameAction);
        } else {
            jSONObjectLIZIZ = null;
        }
        pairArr[1] = TuplesKt.to(str2, jSONObjectLIZIZ);
        checkEnable.LIZJ(str, CommonUtilsKt.LJIIZILJ(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        Integer type;
        boolean z = false;
        C0SIU mainAwemeService = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService();
        String aid = ((Aweme) aLambdaS110S1200000_28.l1).getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        Aweme awemeLIZIZ = ((C1340590ksg) mainAwemeService).LIZIZ(aid, "open_platform");
        if (awemeLIZIZ != null) {
            OpenPlatformVideoAnchorPublishCallback openPlatformVideoAnchorPublishCallback = (OpenPlatformVideoAnchorPublishCallback) aLambdaS110S1200000_28.l2;
            String str2 = aLambdaS110S1200000_28.s0;
            String aid2 = awemeLIZIZ.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            String authorUid = awemeLIZIZ.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            AnchorInfo anchorInfo = awemeLIZIZ.getAnchorInfo();
            if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 4) {
                z = true;
            }
            openPlatformVideoAnchorPublishCallback.reportVideoBindStatus(str2, str, authorUid, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        String strLIZJ;
        String strLIZLLL;
        Map<String, String> mapLJI;
        String str;
        Map<String, String> mapLJI2;
        String str2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS110S1200000_28.s0);
        bizData.setEnterFrom("trending_page");
        HotSpotShootModel hotSpotShootModel = (HotSpotShootModel) aLambdaS110S1200000_28.l1;
        if (hotSpotShootModel == null || (strLIZJ = hotSpotShootModel.LIZJ()) == null) {
            strLIZJ = "trends_feed";
        }
        bizData.setShootEnterFrom(strLIZJ);
        Map mapEmptyMap = (Map) aLambdaS110S1200000_28.l2;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        bizData.setCoreTrackParams(MapsKt__MapsKt.toMutableMap(mapEmptyMap));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HotSpotShootModel hotSpotShootModel2 = (HotSpotShootModel) aLambdaS110S1200000_28.l1;
        if (hotSpotShootModel2 != null && (mapLJI2 = hotSpotShootModel2.LJI()) != null && (str2 = mapLJI2.get("hotspot_params")) != null) {
            linkedHashMap.put("hotspot_params", str2);
        }
        HotSpotShootModel hotSpotShootModel3 = (HotSpotShootModel) aLambdaS110S1200000_28.l1;
        if (hotSpotShootModel3 != null && (mapLJI = hotSpotShootModel3.LJI()) != null && (str = mapLJI.get("search_params")) != null) {
            linkedHashMap.put("search_params", str);
        }
        bizData.activity(new ALambdaS893S0100000_9(linkedHashMap, (Map<String, String>) 201));
        HotSpotShootModel hotSpotShootModel4 = (HotSpotShootModel) aLambdaS110S1200000_28.l1;
        if (hotSpotShootModel4 != null && (strLIZLLL = hotSpotShootModel4.LIZLLL()) != null) {
            bizData.mainShoot(new ALambdaS79S1000000_28(strLIZLLL, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        JSONObject jSONObjectLIZIZ;
        AbstractC1335600kkd checkEnable = (AbstractC1335600kkd) obj;
        Intrinsics.checkNotNullParameter(checkEnable, "$this$checkEnable");
        String str = aLambdaS110S1200000_28.s0;
        Pair[] pairArr = new Pair[2];
        String str2 = checkEnable.LIZ;
        Pair[] pairArr2 = new Pair[4];
        pairArr2[0] = TuplesKt.to("inflow_type", Integer.valueOf(((C1335890kl6) aLambdaS110S1200000_28.l1).LIZ.getType()));
        List<OriginalMaterial> list = ((C1335890kl6) aLambdaS110S1200000_28.l1).LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectLJJIIJ = CommonUtilsKt.LJJIIJ(it.next());
            if (jSONObjectLJJIIJ != null) {
                arrayList.add(jSONObjectLJJIIJ);
            }
        }
        pairArr2[1] = TuplesKt.to("material", new JSONArray((Collection) arrayList));
        pairArr2[2] = TuplesKt.to("activity_mob_map", CommonUtilsKt.LJJIII(((C1335890kl6) aLambdaS110S1200000_28.l1).LIZJ));
        pairArr2[3] = TuplesKt.to("extra_info", CommonUtilsKt.LJJIII(((C1335890kl6) aLambdaS110S1200000_28.l1).LIZLLL));
        pairArr[0] = TuplesKt.to(str2, CommonUtilsKt.LJIIZILJ(pairArr2));
        String str3 = checkEnable.LIZIZ;
        String strLIZJ = ((C2125108Ec) aLambdaS110S1200000_28.l2).LIZJ();
        if (strLIZJ != null) {
            jSONObjectLIZIZ = checkEnable.LIZIZ(strLIZJ);
        } else {
            jSONObjectLIZIZ = null;
        }
        pairArr[1] = TuplesKt.to(str3, jSONObjectLIZIZ);
        checkEnable.LIZJ(str, CommonUtilsKt.LJIIZILJ(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        String aid;
        String aid2;
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((FeedButtonFlashMobPresenter) aLambdaS110S1200000_28.l2).h);
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", ((FeedButtonFlashMobPresenter) aLambdaS110S1200000_28.l2).h);
        eventMapBuilderNewBuilder.appendParam("creation_id", aLambdaS110S1200000_28.s0);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "flash_mob_sticker");
        Aweme awemeLJJIJLIJ = ((FeedButtonFlashMobPresenter) aLambdaS110S1200000_28.l2).LJJIJLIJ();
        String str2 = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
        Aweme awemeLJJIJLIJ2 = ((FeedButtonFlashMobPresenter) aLambdaS110S1200000_28.l2).LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            aid2 = awemeLJJIJLIJ2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS110S1200000_28.l1;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct2.text;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str);
        InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) aLambdaS110S1200000_28.l1;
        if (interactStickerStruct2 != null && (flashMobInfoStruct = interactStickerStruct2.flashMobInfo) != null) {
            str2 = flashMobInfoStruct.id;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", str2);
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS110S1200000_28 aLambdaS110S1200000_28, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Long lValueOf;
        Long lValueOf2;
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        TrendsInfo trendsInfo;
        TrendsInfo trendsInfo2;
        TrendsInfo trendsInfo3;
        Map<String, String> mobParam;
        Map<String, String> mobParam2;
        String str6;
        Map<String, String> mobParam3;
        IAVMonitorService iAVMonitorServiceMonitorService2;
        IAVMobService iAVMobServiceProvideMobService2;
        Map<String, String> mobParam4;
        Map<String, String> mobParam5;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IMemoriesService iMemoriesServiceMemoriesService = execute.memoriesService();
        String str7 = aLambdaS110S1200000_28.s0;
        C1335380kkH c1335380kkH = (C1335380kkH) aLambdaS110S1200000_28.l2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_type", "annual_memory");
        eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", iMemoriesServiceMemoriesService.dataService().getAnnualMemoryType(str7));
        TrendsDetailActivityPageData trendsDetailActivityPageData = c1335380kkH.LIZIZ;
        String str8 = "";
        if (trendsDetailActivityPageData == null || (mobParam5 = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam5.get("enter_method")) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrendsDetailActivityPageData trendsDetailActivityPageData2 = c1335380kkH.LIZIZ;
        if (trendsDetailActivityPageData2 == null || (mobParam4 = trendsDetailActivityPageData2.getMobParam()) == null || (str2 = mobParam4.get("enter_from")) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService2 = iExternalService.monitorService()) != null && (iAVMobServiceProvideMobService2 = iAVMonitorServiceMonitorService2.provideMobService()) != null) {
            iAVMobServiceProvideMobService2.onEventV3("trends_page_detail_activity_click", eventMapBuilderNewBuilder.builder());
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        C1335380kkH c1335380kkH2 = (C1335380kkH) aLambdaS110S1200000_28.l2;
        FrameLayout frameLayout = (FrameLayout) aLambdaS110S1200000_28.l1;
        TrendsDetailActivityPageData trendsDetailActivityPageData3 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData3 == null || (mobParam3 = trendsDetailActivityPageData3.getMobParam()) == null || (str3 = mobParam3.get("enter_method")) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder2.appendParam("enter_method", str3);
        TrendsDetailActivityPageData trendsDetailActivityPageData4 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData4 != null && (mobParam2 = trendsDetailActivityPageData4.getMobParam()) != null && (str6 = mobParam2.get("enter_from")) != null) {
            str8 = str6;
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from", str8);
        TrendsDetailActivityPageData trendsDetailActivityPageData5 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData5 != null && (mobParam = trendsDetailActivityPageData5.getMobParam()) != null) {
            str4 = mobParam.get("enter_method");
        } else {
            str4 = null;
        }
        if (Intrinsics.areEqual(str4, "click_cover")) {
            str5 = "single_song";
        } else {
            str5 = "flash_mob_page";
        }
        eventMapBuilderNewBuilder2.appendParam("shoot_way", str5);
        TrendsDetailActivityPageData trendsDetailActivityPageData6 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData6 != null && (trendsInfo3 = trendsDetailActivityPageData6.getTrendsInfo()) != null) {
            Long lValueOf3 = Long.valueOf(trendsInfo3.id);
            if (lValueOf3.longValue() != 0) {
                lValueOf3.longValue();
                eventMapBuilderNewBuilder2.appendParam("trends_id", frameLayout.getId());
            }
        }
        TrendsDetailActivityPageData trendsDetailActivityPageData7 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData7 != null && (trendsInfo2 = trendsDetailActivityPageData7.getTrendsInfo()) != null) {
            lValueOf = Long.valueOf(trendsInfo2.majorUgId);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder2.appendParam("major_ug_id", lValueOf);
        TrendsDetailActivityPageData trendsDetailActivityPageData8 = c1335380kkH2.LIZIZ;
        if (trendsDetailActivityPageData8 != null && (trendsInfo = trendsDetailActivityPageData8.getTrendsInfo()) != null) {
            lValueOf2 = Long.valueOf(trendsInfo.minorUgId);
        } else {
            lValueOf2 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("minor_ug_id", lValueOf2);
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService2 == null || (iAVMonitorServiceMonitorService = iExternalService2.monitorService()) == null || (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) == null) {
            return null;
        }
        iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder2.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(FeedButtonFlashMobPresenter feedButtonFlashMobPresenter, String str, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedButtonFlashMobPresenter;
        this.s0 = str;
        this.l1 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(String str, C1338880kpv c1338880kpv, MusicDetail musicDetail, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1338880kpv;
        this.l2 = musicDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(DescWidget descWidget, TextView textView, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = descWidget;
        this.l1 = textView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(String str, C1335380kkH c1335380kkH, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c1335380kkH;
        this.l1 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(String str, C1335890kl6 c1335890kl6, C2125108Ec c2125108Ec, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1335890kl6;
        this.l2 = c2125108Ec;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(String str, OpenPublishMethod openPublishMethod, IExternalService iExternalService, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = openPublishMethod;
        this.l1 = iExternalService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1200000_28(Aweme aweme, OpenPlatformVideoAnchorPublishCallback openPlatformVideoAnchorPublishCallback, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = openPlatformVideoAnchorPublishCallback;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S1200000_28(String str, String str2, HotSpotShootModel hotSpotShootModel, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = hotSpotShootModel;
    }
}
