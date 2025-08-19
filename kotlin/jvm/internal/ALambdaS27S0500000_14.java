package kotlin.jvm.internal;

import X.C0OF1;
import X.C0OFG;
import X.C0OFI;
import X.C0OFQ;
import X.C0OJ6;
import X.C337620D5h;
import X.C502460JgP;
import X.C607210Nky;
import X.C607250Nl2;
import X.C607310Nl8;
import X.C620240OEh;
import X.C620270OEk;
import X.C620380OEv;
import X.C620530OFk;
import X.C621410OIu;
import X.C622090OLk;
import X.InterfaceC607050Nki;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.PlaybackEventExtraData;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowDataSourceConfig;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS27S0500000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0500000_14 aLambdaS27S0500000_14, Object obj) {
        boolean zBooleanValue;
        C622090OLk c622090OLk;
        View entryView = (View) obj;
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Context context = ((IronListHeaderEntryView) aLambdaS27S0500000_14.l4).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Boolean showDisclaimer = ((ECPromotionEntry) aLambdaS27S0500000_14.l1).getShowDisclaimer();
        if (showDisclaimer != null) {
            zBooleanValue = showDisclaimer.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ListHeaderJumpDispatcher.LIZ(context, (C0OJ6) aLambdaS27S0500000_14.l3, (ECPromotionEntry) aLambdaS27S0500000_14.l0, (IronListHeaderEntryView) aLambdaS27S0500000_14.l4, (Map) aLambdaS27S0500000_14.l2, zBooleanValue);
        int type = ((ECPromotionEntry) aLambdaS27S0500000_14.l0).getType();
        String trackName = ((ECPromotionEntry) aLambdaS27S0500000_14.l0).getTrackName();
        if (trackName == null) {
            trackName = "";
        }
        Map<String, String> trackParams = ((ECPromotionEntry) aLambdaS27S0500000_14.l0).getTrackParams();
        String url = ((ECPromotionEntry) aLambdaS27S0500000_14.l0).getUrl();
        Map map = (Map) aLambdaS27S0500000_14.l2;
        C0OJ6 c0oj6 = (C0OJ6) aLambdaS27S0500000_14.l3;
        if (c0oj6 != null) {
            c622090OLk = c0oj6.f;
        } else {
            c622090OLk = null;
        }
        C621410OIu.LIZ(type, trackName, trackParams, url, map, c622090OLk);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0500000_14 aLambdaS27S0500000_14, Object obj) {
        String str;
        ShopWindowDataSourceConfig config = (ShopWindowDataSourceConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        WindowTabViewModel windowTabViewModel = (WindowTabViewModel) aLambdaS27S0500000_14.l4;
        String str2 = windowTabViewModel.f;
        String str3 = windowTabViewModel.g;
        Long l = (Long) aLambdaS27S0500000_14.l2;
        Boolean bool = (Boolean) aLambdaS27S0500000_14.l0;
        WindowNavigationParam windowNavigationParam = (WindowNavigationParam) aLambdaS27S0500000_14.l1;
        if (windowNavigationParam != null) {
            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
            String str4 = windowTabViewModel.p;
            c607310Nl8.getClass();
            str = (String) C607310Nl8.LIZ(windowNavigationParam, str4);
        } else {
            str = null;
        }
        String str5 = ((WindowTabViewModel) aLambdaS27S0500000_14.l4).i;
        if (config instanceof C607210Nky) {
            C607210Nky c607210Nky = (C607210Nky) config;
            c607210Nky.getClass();
            c607210Nky.LIZLLL = false;
            c607210Nky.LIZIZ().setTargetFilterType(C337620D5h.LJIIIZ(str5));
            c607210Nky.LIZIZ().setForceInsertInfo(str);
            WindowProductTabRequestParam windowProductTabRequestParamLIZIZ = c607210Nky.LIZIZ();
            if (str2 == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            windowProductTabRequestParamLIZIZ.setTargetCategory(str2);
            WindowProductTabRequestParam windowProductTabRequestParamLIZIZ2 = c607210Nky.LIZIZ();
            if (str3 == null) {
                str3 = "";
            }
            windowProductTabRequestParamLIZIZ2.setTargetSubCategory(str3);
            c607210Nky.LIZIZ().setSortType(l);
            c607210Nky.LIZIZ().setSort(C502460JgP.LIZ(bool));
        } else if (config instanceof C607250Nl2) {
            ((InterfaceC607050Nki) config.LIZIZ()).setForceInsertInfo(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0500000_14 aLambdaS27S0500000_14, Object obj) {
        ExplainPlaybackVideoInfo videoInfo;
        int iIntValue;
        ECUrlModel backgroundPic;
        String title;
        ECRitTag eCRitTag;
        String roomSchema;
        C0OFI c0ofi;
        List<ECRitTag> commentaryTags;
        PlaybackEventExtraData playbackEventExtraData;
        Integer replayStartTime;
        C0OF1 setState = (C0OF1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ExplainReplayResponse explainReplayResponse = (ExplainReplayResponse) aLambdaS27S0500000_14.l0;
        if (explainReplayResponse != null) {
            videoInfo = explainReplayResponse.getVideoInfo();
        } else {
            videoInfo = null;
        }
        ECReplayVideo eCReplayVideo = (ECReplayVideo) aLambdaS27S0500000_14.l3;
        C620530OFk c620530OFk = ((ExplainPlaybackViewModel) aLambdaS27S0500000_14.l4).h;
        if (c620530OFk != null && (playbackEventExtraData = c620530OFk.LJ) != null && (replayStartTime = playbackEventExtraData.getReplayStartTime()) != null) {
            iIntValue = replayStartTime.intValue();
        } else {
            iIntValue = 0;
        }
        C0OFQ c0ofq = new C0OFQ(videoInfo, eCReplayVideo, iIntValue, (List) aLambdaS27S0500000_14.l1);
        ExplainReplayResponse explainReplayResponse2 = (ExplainReplayResponse) aLambdaS27S0500000_14.l0;
        if (explainReplayResponse2 != null) {
            backgroundPic = explainReplayResponse2.getBackgroundPic();
        } else {
            backgroundPic = null;
        }
        C0OFG c0ofg = new C0OFG((ECUIPromotion) aLambdaS27S0500000_14.l2, 2);
        ExplainPlaybackVideoInfo videoInfo2 = ((ExplainReplayResponse) aLambdaS27S0500000_14.l0).getVideoInfo();
        if (videoInfo2 == null || (title = videoInfo2.getTitle()) == null) {
            ECReplayVideo eCReplayVideo2 = (ECReplayVideo) aLambdaS27S0500000_14.l3;
            if (eCReplayVideo2 != null) {
                title = eCReplayVideo2.getTitle();
            } else {
                title = null;
            }
        }
        ExplainReplayResponse explainReplayResponse3 = (ExplainReplayResponse) aLambdaS27S0500000_14.l0;
        if (explainReplayResponse3 != null && (commentaryTags = explainReplayResponse3.getCommentaryTags()) != null) {
            eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.getOrNull(commentaryTags, 0);
        } else {
            eCRitTag = null;
        }
        ExplainPlaybackViewModel explainPlaybackViewModel = (ExplainPlaybackViewModel) aLambdaS27S0500000_14.l4;
        boolean z = explainPlaybackViewModel.g;
        ExplainPlaybackFinalParams explainPlaybackFinalParams = explainPlaybackViewModel.i;
        if (explainPlaybackFinalParams != null) {
            roomSchema = explainPlaybackFinalParams.getRoomSchema();
        } else {
            roomSchema = null;
        }
        C620240OEh c620240OEh = new C620240OEh(z, roomSchema);
        C620270OEk c620270OEk = new C620270OEk(((ExplainReplayResponse) aLambdaS27S0500000_14.l0).getRoomTitle(), ((ExplainReplayResponse) aLambdaS27S0500000_14.l0).getRoomSchemaV2());
        C620380OEv c620380OEv = new C620380OEv(((ExplainReplayResponse) aLambdaS27S0500000_14.l0).getReplayViewCnt());
        ExplainPlaybackViewModel explainPlaybackViewModel2 = (ExplainPlaybackViewModel) aLambdaS27S0500000_14.l4;
        ExplainReplayResponse explainReplayResponse4 = (ExplainReplayResponse) aLambdaS27S0500000_14.l0;
        explainPlaybackViewModel2.getClass();
        if (ExplainPlaybackUtils.LIZLLL()) {
            c0ofi = new C0OFI(null, false);
        } else {
            c0ofi = new C0OFI(explainReplayResponse4.getAuthorInfo(), true);
        }
        return C0OF1.LIZ(setState, false, false, c0ofq, c0ofg, backgroundPic, title, eCRitTag, c620240OEh, null, c0ofi, c620380OEv, c620270OEk, ((ExplainReplayResponse) aLambdaS27S0500000_14.l0).getReplayCards(), null, null, ((ExplainReplayResponse) aLambdaS27S0500000_14.l0).LIZ(), 24835);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0500000_14(WindowTabViewModel windowTabViewModel, WindowTabViewModel windowTabViewModel2, Long l, Boolean bool, WindowLayoutType windowLayoutType, WindowNavigationParam<String> windowNavigationParam) {
        super(1);
        this.$t = windowNavigationParam;
        this.l4 = windowTabViewModel;
        this.l2 = windowTabViewModel2;
        this.l0 = l;
        this.l3 = bool;
        this.l1 = windowLayoutType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0500000_14(IronListHeaderEntryView ironListHeaderEntryView, IronListHeaderEntryView ironListHeaderEntryView2, ECPromotionEntry eCPromotionEntry, C0OJ6 c0oj6, ECPromotionEntry eCPromotionEntry2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l4 = ironListHeaderEntryView;
        this.l1 = ironListHeaderEntryView2;
        this.l3 = eCPromotionEntry;
        this.l0 = c0oj6;
        this.l2 = eCPromotionEntry2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0500000_14(ExplainReplayResponse explainReplayResponse, ExplainReplayResponse explainReplayResponse2, ECReplayVideo eCReplayVideo, ExplainPlaybackViewModel explainPlaybackViewModel, List<ExplainReplaySubTitle> list, ECUIPromotion eCUIPromotion) {
        super(1);
        this.$t = eCUIPromotion;
        this.l0 = explainReplayResponse;
        this.l3 = explainReplayResponse2;
        this.l4 = eCReplayVideo;
        this.l1 = explainPlaybackViewModel;
        this.l2 = list;
    }
}
