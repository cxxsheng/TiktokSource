package com.ss.android.ugc.aweme.panel.trends;

import X.AbstractC1335940klB;
import X.C1024360ced;
import X.C1335410kkK;
import X.C1335900kl7;
import X.C1339450kqq;
import X.C1339460kqr;
import X.C2125108Ec;
import X.C21621719cq;
import X.C2252381Cz3;
import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApiUtil;
import com.ss.android.ugc.aweme.panel.DetailPanelNetworkManager;
import com.ss.android.ugc.aweme.panel.api.InflowType;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.trends.ab.TrendsCollectEnhanceAB;
import com.ss.android.ugc.aweme.trends.ab.TrendsCollectMaterialSaveAB;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS37S0200100_28;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class TrendsDetailFeedPanel extends AbstractC1335940klB {
    public int r4;
    public final DetailPanelNetworkManager s4;
    public final C1339460kqr t4;
    public final Lazy u4;

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int B() {
        return this.r4;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        S();
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        this.s4.LIZ();
        this.t4.close();
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void G() {
        String str;
        HashMap<String, String> map = this.P2.logExtra;
        if (map != null) {
            str = map.get("collect_status");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "collected")) {
            L();
        } else {
            M();
        }
    }

    public final void S() {
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        Aweme currentAweme = getCurrentAweme();
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.TRENDS_DETAIL_FEED;
        boolean zLIZLLL = iSocialCameraFollowShootServiceLJ.LIZLLL(currentAweme, null, null, null, page);
        J(zLIZLLL);
        if (zLIZLLL) {
            c2252381Cz3.LJ().LJFF(this.P3, page);
        }
    }

    public final Map<String, String> O() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.P2.logExtra.get("trends_id");
        if (str != null) {
            linkedHashMap.put("trends_id", str);
        }
        String str2 = this.P2.logExtra.get("trends_name");
        if (str2 != null) {
            linkedHashMap.put("trends_name", str2);
        }
        String str3 = this.P2.logExtra.get("flash_mob_id");
        if (str3 != null) {
            linkedHashMap.put("flash_mob_id", str3);
        }
        String str4 = this.P2.logExtra.get("flash_mob_title");
        if (str4 != null) {
            linkedHashMap.put("flash_mob_title", str4);
        }
        String str5 = this.P2.logExtra.get("trends_type");
        if (str5 != null) {
            linkedHashMap.put("trends_type", str5);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void I() {
        String aid;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "default";
        DetailPanelNetworkManager detailPanelNetworkManager = this.s4;
        Aweme currentAweme = getCurrentAweme();
        String aid2 = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        C2125108Ec c2125108EcLIZIZ = detailPanelNetworkManager.LIZIZ(String.valueOf(aid));
        if (c2125108EcLIZIZ != null) {
            objectRef.element = "preload_schema";
            N(c2125108EcLIZIZ);
        } else {
            this.s4.LIZ();
            Aweme currentAweme2 = getCurrentAweme();
            DetailPanelNetworkManager detailPanelNetworkManager2 = this.s4;
            FeedParam feedParam = this.P2;
            InflowType inflowType = InflowType.TRENDS;
            HashMap map = new HashMap();
            CommonUtilsKt.LIZ(map, C21621719cq.LJII(currentAweme2, feedParam));
            map.putAll(C());
            detailPanelNetworkManager2.LIZLLL(currentAweme2, feedParam, inflowType, map, new ALambdaS604S0200000_28(this, (TrendsDetailFeedPanel) objectRef, (Ref.ObjectRef<String>) 7));
        }
        C1335900kl7 c1335900kl7 = C1335900kl7.LIZ;
        String str = (String) objectRef.element;
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            aid2 = currentAweme3.getAid();
        }
        String strValueOf = String.valueOf(aid2);
        c1335900kl7.getClass();
        C1335900kl7.LIZJ("trends_page", str, strValueOf);
        if (Intrinsics.areEqual(this.P2.logExtra.get("key_trends_is_annaul_memory"), ProfileManager.VERSION)) {
            String str2 = this.P2.logExtra.get("trends_id");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_way", "flash_mob_page_feed");
            eventMapBuilderNewBuilder.appendParam("trends_id", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "mobDetailPageClickShoot", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void K() {
        Long longOrNull;
        Long longOrNull2;
        super.K();
        M();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1339450kqq c1339450kqq = new C1339450kqq(this.t4);
        Lazy lazy = FlashMobDetailApiUtil.LIZ;
        String str = this.P2.logExtra.get("flash_mob_id");
        String str2 = this.P2.logExtra.get("trends_id");
        String str3 = this.P2.logExtra.get("music_id");
        String str4 = this.P2.logExtra.get("ugid");
        Long longOrNull3 = null;
        if (str4 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
        } else {
            longOrNull = null;
        }
        String str5 = this.P2.logExtra.get("major_ug_id");
        if (str5 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str5);
        } else {
            longOrNull2 = null;
        }
        String str6 = this.P2.logExtra.get("minor_ug_id");
        if (str6 != null) {
            longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str6);
        }
        c1339450kqq.LIZ(new TrendsDetailFeedPanel$uncollect$1(FlashMobDetailApiUtil.LIZLLL(str, str2, str3, longOrNull, longOrNull2, longOrNull3).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(100), 12)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(this, jCurrentTimeMillis, c1339450kqq, 4), 78), new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(this, jCurrentTimeMillis, c1339450kqq, 5), 78))));
    }

    @Override // X.AbstractC1335940klB, com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void A() {
        String jSONString;
        Integer num;
        Long longOrNull;
        Long longOrNull2;
        super.A();
        L();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TrendsCollectEnhanceAB.LIZ()) {
            C1339450kqq c1339450kqq = new C1339450kqq(this.t4);
            c1339450kqq.LIZ(new TrendsDetailFeedPanel$addCollectEnhance$1(CoroutinesUtilsKt.LJIIIIZZ(new TrendsDetailFeedPanel$addCollectEnhance$disposable$1(this, jCurrentTimeMillis, c1339450kqq, null))));
            return;
        }
        C1339450kqq c1339450kqq2 = new C1339450kqq(this.t4);
        Long longOrNull3 = null;
        if (TrendsCollectMaterialSaveAB.LIZ()) {
            TrendsCollectEnhanceUtils trendsCollectEnhanceUtils = TrendsCollectEnhanceUtils.LIZ;
            Aweme currentAweme = getCurrentAweme();
            trendsCollectEnhanceUtils.getClass();
            List listLIZJ = TrendsCollectEnhanceUtils.LIZJ(currentAweme);
            if (listLIZJ != null) {
                jSONString = FormatExtensionKtKt.toJSONString(listLIZJ);
            } else {
                jSONString = null;
            }
            num = 1;
        } else {
            jSONString = null;
            num = null;
        }
        Lazy lazy = FlashMobDetailApiUtil.LIZ;
        String aid = this.P2.getAid();
        String str = this.P2.logExtra.get("flash_mob_id");
        String str2 = this.P2.logExtra.get("flash_mob_title");
        String str3 = this.P2.logExtra.get("trends_id");
        String str4 = this.P2.logExtra.get("music_id");
        String str5 = this.P2.logExtra.get("ugid");
        if (str5 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5);
        } else {
            longOrNull = null;
        }
        String str6 = this.P2.logExtra.get("original_material");
        String str7 = this.P2.logExtra.get("major_ug_id");
        if (str7 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str7);
        } else {
            longOrNull2 = null;
        }
        String str8 = this.P2.logExtra.get("minor_ug_id");
        if (str8 != null) {
            longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str8);
        }
        c1339450kqq2.LIZ(new TrendsDetailFeedPanel$addCollect$1(FlashMobDetailApiUtil.LIZIZ(aid, str, str2, str3, longOrNull, str4, str6, longOrNull2, longOrNull3, jSONString, num).map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(99), 12)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(this, jCurrentTimeMillis, c1339450kqq2, 2), 78), new AConsumerS115S0100000_28((Function1) new ALambdaS37S0200100_28(this, jCurrentTimeMillis, c1339450kqq2, 3), 78))));
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV
    public final void x(View view) {
        G();
        S();
    }

    @Subscribe
    public final void observeCollectEvent(C1335410kkK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            L();
        } else {
            M();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N(X.C2125108Ec r18) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel.N(X.08Ec):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailFeedPanel(FeedParam feedParam, Bundle bundle) {
        super(feedParam, bundle);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.r4 = R.string.__res_0x7f1123d7;
        this.s4 = new DetailPanelNetworkManager();
        this.t4 = new C1339460kqr();
        this.u4 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(337));
    }

    @Override // X.AbstractC1338620kpV
    public final void v(Aweme aweme, FeedParam feedParam) {
        DetailPanelNetworkManager detailPanelNetworkManager = this.s4;
        InflowType inflowType = InflowType.TRENDS;
        HashMap map = new HashMap();
        CommonUtilsKt.LIZ(map, C21621719cq.LJII(aweme, feedParam));
        map.putAll(C());
        detailPanelNetworkManager.LIZLLL(aweme, feedParam, inflowType, map, new ALambdaS965S0100000_28(this, 28));
    }

    public final void P(int i, long j, boolean z) {
        String aid;
        String str;
        Aweme currentAweme = getCurrentAweme();
        String str2 = this.P2.logExtra.get("flash_mob_id");
        String str3 = this.P2.logExtra.get("trends_id");
        String str4 = this.P2.logExtra.get("music_id");
        String str5 = this.P2.logExtra.get("ugid");
        String str6 = this.P2.logExtra.get("major_ug_id");
        String str7 = this.P2.logExtra.get("minor_ug_id");
        String str8 = this.P2.logExtra.get("flash_mob_title");
        String str9 = this.P2.logExtra.get("trends_name");
        String str10 = this.P2.logExtra.get("enter_method");
        String eventType = this.P2.logExtra.get("enter_from");
        if (eventType == null) {
            eventType = this.P2.getEventType();
        }
        String str11 = this.P2.logExtra.get("previous_page");
        String str12 = this.P2.logExtra.get("trends_type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("trends_type", str12);
        eventMapBuilderNewBuilder.appendParam("item_trends_type", str12);
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str8);
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", str2);
        eventMapBuilderNewBuilder.appendParam("previous_page", str11);
        eventMapBuilderNewBuilder.appendParam("enter_method", str10);
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("trends_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("trends_name", str9);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("ugid", str5);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("major_ug_id", str6);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("minor_ug_id", str7);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("music_id", str4);
        if (i == 1) {
            if (z) {
                str = "favourite_flash_mob";
            } else {
                str = "cancel_favourite_flash_mob";
            }
            TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), F(currentAweme), "com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel", "com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel", "mobCollect", "(ZJI)V");
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("trends_type", str12);
        eventMapBuilderNewBuilder2.appendParam("flash_mob_title", str8);
        eventMapBuilderNewBuilder2.appendParam("flash_mob_id", str2);
        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("trends_id", str3);
        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("trends_name", str9);
        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("ugid", str5);
        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("music_id", str4);
        eventMapBuilderNewBuilder2.appendParam("duration", System.currentTimeMillis() - j);
        eventMapBuilderNewBuilder2.appendParam("status", 1);
        eventMapBuilderNewBuilder2.appendParam("material_type", "trends");
        eventMapBuilderNewBuilder2.appendParam("to_collect", z ? 1 : 0);
        eventMapBuilderNewBuilder2.appendParam("status", i);
        eventMapBuilderNewBuilder2.appendParam("from_detail_page", "trends_feed_page");
        eventMapBuilderNewBuilder2.appendParam("success", i);
        if (z) {
            IAVMobService iAVMobService = (IAVMobService) this.u4.getValue();
            if (iAVMobService != null) {
                iAVMobService.onEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder2.builder());
                return;
            }
            return;
        }
        IAVMobService iAVMobService2 = (IAVMobService) this.u4.getValue();
        if (iAVMobService2 == null) {
            return;
        }
        iAVMobService2.onEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder2.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q(boolean r28, long r29, X.AbstractC1335980klF r31) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel.Q(boolean, long, X.0klF):void");
    }
}
