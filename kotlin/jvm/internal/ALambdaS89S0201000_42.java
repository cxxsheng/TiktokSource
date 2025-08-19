package kotlin.jvm.internal;

import X.AbstractC1023460cdB;
import X.C1002310c54;
import X.C160M;
import X.C163O;
import X.C166Q;
import X.C166T;
import X.C16DW;
import X.C16H1;
import X.C562600LvD;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.bundle.BundleDSLUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS89S0201000_42 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S0201000_42 aLambdaS89S0201000_42, Object obj) {
        ImageView imageView;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((LinkedHashMap) ((ShareQrcodeConfig) aLambdaS89S0201000_42.l1).getDymModel().LIZIZ).get(it);
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, aLambdaS89S0201000_42.i2)) != null) {
            imageView.setImageBitmap((Bitmap) aLambdaS89S0201000_42.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S0201000_42 aLambdaS89S0201000_42, Object obj) {
        String str;
        boolean zBooleanValue;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        CollectTextConfig collectTextConfig;
        String aid;
        String str12;
        String aid2;
        long diggCount;
        User author;
        String uid;
        AwemeStatistics statistics;
        Aweme aweme = (Aweme) obj;
        PoiVideoViewHolder poiVideoViewHolder = (PoiVideoViewHolder) aLambdaS89S0201000_42.l1;
        PoiBundle poiBundle = poiVideoViewHolder.a.j.getPoiBundle();
        String str13 = "";
        if (poiBundle == null || (str = poiBundle.sessionId) == null) {
            str = "";
        }
        final C16H1 model = poiVideoViewHolder.a;
        Intrinsics.checkNotNullParameter(model, "model");
        String strValueOf = String.valueOf(model.hashCode());
        Map<String, AbstractC1023460cdB<?, ?>> map = C166Q.LIZ;
        if (map.containsKey(strValueOf)) {
            C562600LvD.LIZ = (AbstractC1023460cdB) ((LinkedHashMap) map).get(strValueOf);
        } else {
            C166T c166t = new C166T() { // from class: X.166X
                @Override // X.C166T
                public final void loadMore() {
                    model.bl1(4, true);
                }
            };
            PoiPureAwemeFeedModel poiPureAwemeFeedModel = new PoiPureAwemeFeedModel();
            List<Aweme> listLIZLLL = model.p.LIZLLL();
            Boolean boolLIZ = model.p.LIZ();
            if (boolLIZ != null) {
                zBooleanValue = boolLIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            poiPureAwemeFeedModel.LJIJJ(listLIZLLL, zBooleanValue);
            poiPureAwemeFeedModel.l = c166t;
            C562600LvD.LIZ = poiPureAwemeFeedModel;
            map.put(strValueOf, poiPureAwemeFeedModel);
            C166Q.LIZJ.put(strValueOf, c166t);
        }
        C16DW c16dw = new C16DW();
        String aid3 = null;
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        c16dw.LJIIL = str2;
        if (poiBundle != null) {
            str3 = poiBundle.enterId;
        } else {
            str3 = null;
        }
        c16dw.LIZIZ = str3;
        if (poiBundle != null) {
            str4 = poiBundle.pagePoiId;
        } else {
            str4 = null;
        }
        c16dw.LJJIJL = str4;
        if (poiBundle != null) {
            str5 = poiBundle.backendType;
        } else {
            str5 = null;
        }
        c16dw.LJJIJLIJ = str5;
        if (poiBundle != null) {
            str6 = poiBundle.cityCode;
        } else {
            str6 = null;
        }
        boolean zLIZJ = C160M.LIZJ(str6);
        String str14 = ProfileManager.VERSION;
        if (!zLIZJ) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        c16dw.LJJIL = str7;
        if (poiBundle == null || (str8 = poiBundle.enterMethod) == null) {
            str8 = "";
        }
        c16dw.LJII = str8;
        if (poiBundle == null || (str9 = poiBundle.from) == null) {
            str9 = "";
        }
        c16dw.LJI = str9;
        if (poiBundle == null || (str10 = poiBundle.enterMethod) == null) {
            str10 = "";
        }
        c16dw.LJIIJ = str10;
        if (poiBundle == null || (str11 = poiBundle.from) == null) {
            str11 = "";
        }
        c16dw.LJIIIZ = str11;
        c16dw.LJJLIIIJL = str;
        c16dw.LJIIJJI = "general_video";
        HashMap trackerData = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "click_album_page"), TuplesKt.to("module_name", "general_video"));
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        c16dw.LJJLIIIJ = trackerData;
        PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
        PoiDetail poiDetail = poiVideoViewHolder.a.j.getPoiDetail();
        if (poiDetail != null) {
            collectTextConfig = poiDetail.collectTextConfig;
        } else {
            collectTextConfig = null;
        }
        poiFeedParamLIZIZ.setCollectConfig(collectTextConfig);
        C163O[] c163oArr = new C163O[6];
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c163oArr[0] = BundleDSLUtilKt.LIZLLL("id", aid);
        c163oArr[1] = BundleDSLUtilKt.LIZLLL("enter_from", "album_page");
        c163oArr[2] = BundleDSLUtilKt.LIZLLL("video_from", "album_page");
        if (poiBundle == null || (str12 = poiBundle.from) == null) {
            str12 = "";
        }
        c163oArr[3] = BundleDSLUtilKt.LIZLLL("previous_page", str12);
        c163oArr[4] = BundleDSLUtilKt.LIZLLL("refer", "poi_page");
        c163oArr[5] = BundleDSLUtilKt.LIZJ(poiFeedParamLIZIZ);
        Bundle bundleLIZ = BundleDSLUtilKt.LIZ(c163oArr);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(poiVideoViewHolder.itemView.getContext(), "//detail");
        smartRouteBuildRoute.withParam(bundleLIZ);
        smartRouteBuildRoute.open();
        String screenMode = ((PoiVideoViewHolder) aLambdaS89S0201000_42.l1).a.j.getScreenMode();
        int iLIZJ = ((PoiVideoViewHolder) aLambdaS89S0201000_42.l1).a.p.LIZJ();
        int i = aLambdaS89S0201000_42.i2 + 1;
        Aweme aweme2 = (Aweme) aLambdaS89S0201000_42.l0;
        PoiBundle poiBundle2 = ((PoiVideoViewHolder) aLambdaS89S0201000_42.l1).a.j.getPoiBundle();
        if (poiBundle2 != null) {
            if (!C160M.LIZJ(poiBundle2.cityCode)) {
                str14 = "0";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
            eventMapBuilderNewBuilder.appendParam("previous_page", poiBundle2.previousPage);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle2.backendType);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle2.poiId);
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str14);
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle2.enterId);
            eventMapBuilderNewBuilder.appendParam("75_full_flag", screenMode);
            if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                aid2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            eventMapBuilderNewBuilder.appendParam("video_like", diggCount);
            eventMapBuilderNewBuilder.appendParam("video_cnt", iLIZJ);
            if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
                str13 = uid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str13);
            eventMapBuilderNewBuilder.appendParam("video_location", i);
            eventMapBuilderNewBuilder.appendParam("top_tab_name", "视频");
            eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle2.from);
            eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle2.enterMethod);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_video_operation", mapBuilder);
        }
        PoiVideoViewHolder poiVideoViewHolder2 = (PoiVideoViewHolder) aLambdaS89S0201000_42.l1;
        String str15 = poiVideoViewHolder2.a.r;
        Aweme aweme3 = poiVideoViewHolder2.b.getAweme();
        if (aweme3 != null) {
            aid3 = aweme3.getAid();
        }
        if (Intrinsics.areEqual(str15, aid3)) {
            ((PoiVideoViewHolder) aLambdaS89S0201000_42.l1).b.LJIILIIL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0201000_42(ShareQrcodeConfig shareQrcodeConfig, int i, Bitmap bitmap, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = shareQrcodeConfig;
        this.i2 = i;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0201000_42(PoiVideoViewHolder poiVideoViewHolder, int i, Aweme aweme, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = poiVideoViewHolder;
        this.i2 = i;
        this.l0 = aweme;
    }
}
