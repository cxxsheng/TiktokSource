package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1067260dlp;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNewShowMobExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS31S1101000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S1101000_46 aLambdaS31S1101000_46, Object obj) {
        QLiveData<Bitmap> qLiveData;
        Bitmap bitmap = (Bitmap) obj;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) ((XRecommendHomeTab) aLambdaS31S1101000_46.l1).i.getValue();
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.h) != null) {
            qLiveData.setValue(bitmap);
        }
        ((XRecommendHomeTab) aLambdaS31S1101000_46.l1).LJJLIIIJLJLI(aLambdaS31S1101000_46.i2, aLambdaS31S1101000_46.s0, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S1101000_46 aLambdaS31S1101000_46, Object obj) {
        RedPacketCoverManageResponse it = (RedPacketCoverManageResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketCoverManage response=");
        sb.append(it);
        C0MRZ.LIZJ("RedPacketCoverManageViewModel", StringBuilderCache.release(sb));
        it.LJJLL(Integer.valueOf(aLambdaS31S1101000_46.i2));
        ((RedPacketCoverManageViewModel) aLambdaS31S1101000_46.l1).Yk1().setValue(it);
        if (aLambdaS31S1101000_46.i2 == RedPacketCoverManageRequest.OptType.DETAILS.getStatus() && it.LJJLIIIJLJLI() != null) {
            RedPacketCoverManageViewModel.d.getValue().put(aLambdaS31S1101000_46.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S1101000_46 aLambdaS31S1101000_46, Object obj) {
        String str;
        CardConfig.Builder cardConfig = (CardConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(cardConfig, "$this$cardConfig");
        cardConfig.LJIILLIIL = true;
        cardConfig.LJ(AFLambdaS405S0000000_46.get$arr$(138));
        Pair[] pairArr = new Pair[2];
        if (StringExtKt.isNotNullOrEmpty(aLambdaS31S1101000_46.s0)) {
            str = aLambdaS31S1101000_46.s0;
        } else {
            str = "全部推荐";
        }
        pairArr[0] = TuplesKt.to("key_word", str);
        pairArr[1] = TuplesKt.to("key_word_num", String.valueOf(aLambdaS31S1101000_46.i2 + 1));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        cardConfig.LJIIIIZZ(new String[]{"static_video"}, new ALambdaS506S0200000_33((DetailPagePanelParams) aLambdaS31S1101000_46.l1, (DetailPagePanelParams) mapHashMapOf, (HashMap<String, String>) 22));
        cardConfig.LJIIIIZZ(new String[]{"static_photo"}, new ALambdaS506S0200000_33((DetailPagePanelParams) aLambdaS31S1101000_46.l1, (DetailPagePanelParams) mapHashMapOf, (HashMap<String, String>) 23));
        if (DPPC2FeedNewShowMobExp.LIZ()) {
            cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(273));
            cardConfig.LIZ(new String[0], new ALambdaS877S0100000_46((DetailPagePanelParams) aLambdaS31S1101000_46.l1, 439));
        }
        if (SearchEntranceService.INSTANCE.getSearchC2VariableCollector().isEnable()) {
            cardConfig.LIZ(new String[0], AFLambdaS344S0000000_46.get$arr$(274));
        }
        if (C1067260dlp.LIZ()) {
            try {
                ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
                cardConfig.LJII(new ALambdaS913S0100000_29(iSearchService, 329), new ALambdaS917S0100000_33(iSearchService, 268));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.double_column.c2.DPPC2FeedKt$buildC2Feed$1$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
                CrashlyticsWrapper.log("SearchAiOriginalPage", "插件加载未完成,无法进入新版AI搜原文页");
            }
        }
        cardConfig.LIZJ(new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS31S1101000_46.l1, 402));
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add("static_video");
        listCreateListBuilder.add("static_photo");
        cardConfig.LJIIJ(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1101000_46(XRecommendHomeTab xRecommendHomeTab, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = xRecommendHomeTab;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1101000_46(String str, int i, DetailPagePanelParams detailPagePanelParams, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i2 = i;
        this.l1 = detailPagePanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S1101000_46(int i, RedPacketCoverManageViewModel redPacketCoverManageViewModel, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = redPacketCoverManageViewModel;
        this.s0 = str;
    }
}
