package com.ss.android.ugc.aweme.playlet.feed.bottom;

import X.C1080210e6i;
import X.C1695010u6K;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1697580uAT;
import X.C1697640uAZ;
import X.C1697760uAl;
import X.C1698720uCJ;
import X.C372301Py;
import Y.AObjectS134S0300000_33;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PlayletBtnEnableExp;
import com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.trackevent.IsTrailer;
import com.ss.android.ugc.aweme.playlet.exp.FixPlayletBarShow;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedNewSeriesBarProvider implements IBottomBarProvider {
    public static volatile FeedNewSeriesBarProvider o;
    public VideoItemParams c;
    public boolean d;
    public C1695010u6K e;
    public C1697370uA8 f;
    public C1697580uAT g;
    public boolean i;
    public String j;
    public String k;
    public AObjectS134S0300000_33 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11629m;
    public boolean n;
    public final String a = "playlet_bar";
    public int b = UserPublishActiveness.INVALID_VALUE;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS297S0000000_1.get$arr$(770));

    public static FeedNewSeriesBarProvider LJIJJ() {
        if (o == null) {
            synchronized (FeedNewSeriesBarProvider.class) {
                if (o == null) {
                    o = new FeedNewSeriesBarProvider();
                }
            }
        }
        return o;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return CollectionsKt__CollectionsJVMKt.listOf("playlet_guidance");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        if (PlayletBarExp.LIZ() && !RTSPlayletBarExp.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        if (!RTSPlayletBarExp.LIZ()) {
            return this.a;
        }
        return "";
    }

    public FeedNewSeriesBarProvider() {
        ((Number) PlayletBarExp.LIZLLL.getValue()).intValue();
        this.j = "";
    }

    public final Map<String, String> LJJIIJZLJL() {
        String str;
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        } else {
            str = null;
        }
        try {
            return new HashMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.fee25", "gadpma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public final String LJJIIZI() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (!c1697760uAl.LJIIL(aweme)) {
            return null;
        }
        if (c1697760uAl.LJI(aweme) && !c1697760uAl.LJIILLIIL(aweme)) {
            return IsTrailer.YES.getValue();
        }
        return IsTrailer.NO.getValue();
    }

    public final boolean LJJIJIL() {
        String eventType;
        VideoItemParams videoItemParams = this.c;
        String eventType2 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!TextUtils.equals(eventType, "homepage_playlet_stream")) {
            VideoItemParams videoItemParams2 = this.c;
            if (videoItemParams2 != null) {
                eventType2 = videoItemParams2.getEventType();
            }
            if (!TextUtils.equals(eventType2, "playlet_center_page_stream")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean LJJJJI() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if ((((Boolean) PlayletBarNewStyleExp.LIZJ.getValue()).booleanValue() && !LJJIJL(aweme) && C1697640uAZ.LIZIZ(aweme) && !PlayletIncentiveAb.LIZ()) || aweme.isSeriesContinueAdAweme()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZ(videoItemParams);
    }

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZ(videoItemParams);
    }

    public final HashMap<String, String> LJJJJL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (((Boolean) FixPlayletBarShow.LIZ.getValue()).booleanValue() && !LJJIII(videoItemParams)) {
            return true;
        }
        return false;
    }

    public final boolean LJJIII(VideoItemParams videoItemParams) {
        Aweme aweme;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            for (Object obj : list) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) obj).basicInfo;
                if (commonBtnBasicInfoStruct != null) {
                    str = commonBtnBasicInfoStruct.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "playlet_btn")) {
                    if (obj != null && PlayletBtnEnableExp.LIZ()) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0023 A[PHI: r3
      0x0023: PHI (r3v2 long) = (r3v1 long), (r3v4 long) binds: [B:17:0x0020, B:10:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r7.seriesPlayInfo
            r5 = 1
            if (r0 != 0) goto L26
            com.ss.ugc.aweme.SeriesStructV2 r1 = r7.seriesInfo
            if (r1 == 0) goto L1a
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L1b
            long r3 = r0.currentEpisode
        Lf:
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L23
            long r1 = r0.updatedToEpisode
        L15:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1a
            r5 = 0
        L1a:
            return r5
        L1b:
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r1 == 0) goto L23
            goto Lf
        L23:
            r1 = -9223372036854775808
            goto L15
        L26:
            r3 = 0
            com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo r0 = r0.outflowContinuePlayInfo
            if (r0 == 0) goto L33
            long r1 = r0.nextItemEpisode
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L33
            r5 = 0
        L33:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJIJL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJJJ(BottomBarInfo bottomBarInfo) throws JSONException {
        JSONObject jSONObjectLJIIIZ;
        String eventType;
        if (this.f11629m) {
            return;
        }
        this.f11629m = true;
        VideoItemParams videoItemParams = this.c;
        Aweme aweme = null;
        if (videoItemParams != null) {
            jSONObjectLJIIIZ = LJIIIZ(videoItemParams, bottomBarInfo, null, null);
        } else {
            jSONObjectLJIIIZ = null;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        VideoItemParams videoItemParams3 = this.c;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        }
        C1697090u9g.LJIILLIIL(eventType, "playlet_toast_show", jSONObjectLJIIIZ, true, aweme);
    }

    public final String LJJIIJ(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        String str = null;
        if (aweme == null) {
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        }
        try {
            String json = GsonUtil.toJson((C372301Py) GsonUtil.fromJson(new JSONObject(str).optString("log_extra"), C372301Py.class));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.fee25", "gadp", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final Aweme LJJIJIIJIL(Aweme aweme) {
        long j;
        Aweme awemeZk1;
        SeriesFlowVM seriesFlowVM;
        Integer numGl1;
        SeriesFlowVM seriesFlowVM2;
        List<Aweme> listNl1;
        Aweme aweme2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j = seriesStatsStruct.currentEpisode;
        } else {
            j = Long.MAX_VALUE;
        }
        C1695010u6K c1695010u6K = this.e;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (numGl1 = seriesFlowVM.Gl1(j)) != null) {
            int iIntValue = numGl1.intValue();
            C1695010u6K c1695010u6K2 = this.e;
            if (c1695010u6K2 != null && (seriesFlowVM2 = c1695010u6K2.a) != null && (listNl1 = seriesFlowVM2.nl1()) != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, Math.abs(iIntValue + 1))) != null && aweme2.isSeriesAweme()) {
                return aweme2;
            }
        }
        C1697580uAT c1697580uAT = this.g;
        if (c1697580uAT == null || (awemeZk1 = c1697580uAT.Zk1(aweme)) == null) {
            return null;
        }
        return awemeZk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJJ(android.view.ViewGroup r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.c
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L13
            boolean r0 = r0.isSeriesContinueAdAweme()
            if (r0 != r2) goto L13
            return r4
        L13:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.c
            r3 = 0
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.getPreviousPage()
        L22:
            java.lang.String r0 = "incentive_task_page"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L35
            X.0fWA r0 = X.C1134430fWA.LIZ
            r0.getClass()
            boolean r0 = X.C1134430fWA.LJFF()
            if (r0 == 0) goto L45
        L35:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.c
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L45
            com.ss.ugc.aweme.SeriesUgTaskStruct r0 = r0.seriesUgTask
            if (r0 == 0) goto L45
            java.lang.String r3 = r0.guideText
        L45:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L6a
            r0 = 8
            r5.LJJJI(r0, r6)
            r0 = 2131404154(0x7f0aa57a, float:1.8429267E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L67
            r1.setText(r3)
            java.lang.String r0 = "#EBA825"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.setTextColor(r0)
        L67:
            return r2
        L68:
            r1 = r3
            goto L22
        L6a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJJJJ(android.view.ViewGroup):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJJIJ(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJIJ(android.content.Context):java.util.HashMap");
    }

    public final String LJJII(Context context) throws JSONException {
        String eventType;
        String str;
        String groupId;
        String aid;
        String eventType2;
        String playletSchemaTransferParams;
        String playletSchemaBizParam;
        String eventType3;
        Aweme aweme;
        Aweme aweme2;
        String string;
        String eventType4;
        Aweme aweme3;
        String strLl1;
        String seriesId;
        String eventType5;
        SeriesFlowVM seriesFlowVM;
        SeriesFlowVM seriesFlowVM2;
        SeriesFlowVM seriesFlowVM3;
        String str2;
        SeriesFlowVM seriesFlowVM4;
        String str3;
        Aweme aweme4;
        SeriesFlowVM seriesFlowVM5;
        Aweme aweme5;
        SeriesPlayDetailInfo seriesPlayDetailInfo;
        Aweme aweme6;
        Long lValueOf;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        Aweme aweme7;
        Aweme aweme8;
        Aweme aweme9;
        SeriesStructV2 seriesStructV2;
        Uri.Builder builderAuthority = new Uri.Builder().scheme("aweme").authority("playlet");
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Uri.Builder builderAppendQueryParameter = builderAuthority.appendQueryParameter("from", eventType);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (aweme9 = videoItemParams2.getAweme()) != null && (seriesStructV2 = aweme9.seriesInfo) != null) {
            str = seriesStructV2.seriesId;
        } else {
            str = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("playlet_id", str);
        VideoItemParams videoItemParams3 = this.c;
        if (videoItemParams3 != null && (aweme8 = videoItemParams3.getAweme()) != null) {
            groupId = aweme8.getGroupId();
        } else {
            groupId = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId);
        VideoItemParams videoItemParams4 = this.c;
        if (videoItemParams4 != null && (aweme7 = videoItemParams4.getAweme()) != null) {
            aid = aweme7.getAid();
        } else {
            aid = null;
        }
        String str4 = "feed";
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("aid", aid).appendQueryParameter("from_bar_name", "playlet").appendQueryParameter("enter_method", "feed").appendQueryParameter("is_feed_playlet", ProfileManager.VERSION);
        VideoItemParams videoItemParams5 = this.c;
        if (videoItemParams5 == null || (eventType2 = videoItemParams5.getEventType()) == null) {
            eventType2 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("previous_page", eventType2);
        VideoItemParams videoItemParams6 = this.c;
        if (videoItemParams6 == null || (feedParamLJJ2 = videoItemParams6.LJJ()) == null || (playletSchemaTransferParams = feedParamLJJ2.getPlayletSchemaTransferParams()) == null) {
            playletSchemaTransferParams = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("transfer_params", playletSchemaTransferParams);
        VideoItemParams videoItemParams7 = this.c;
        if (videoItemParams7 == null || (feedParamLJJ = videoItemParams7.LJJ()) == null || (playletSchemaBizParam = feedParamLJJ.getPlayletSchemaBizParam()) == null) {
            playletSchemaBizParam = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("biz_param", playletSchemaBizParam);
        MobTracker mobTracker = MobTracker.INSTANCE;
        VideoItemParams videoItemParams8 = this.c;
        if (videoItemParams8 == null || (eventType3 = videoItemParams8.getEventType()) == null) {
            eventType3 = "";
        }
        VideoItemParams videoItemParams9 = this.c;
        if (videoItemParams9 != null) {
            aweme = videoItemParams9.getAweme();
        } else {
            aweme = null;
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, eventType3, true);
        if (mapLJII != null) {
            for (Map.Entry entry : mapLJII.entrySet()) {
                builderAppendQueryParameter7.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        VideoItemParams videoItemParams10 = this.c;
        if (videoItemParams10 != null && (aweme6 = videoItemParams10.getAweme()) != null && (lValueOf = Long.valueOf(aweme6.getSeriesCurrentEpisode())) != null) {
            builderAppendQueryParameter7.appendQueryParameter("from_order", String.valueOf(lValueOf.longValue()));
        }
        VideoItemParams videoItemParams11 = this.c;
        if (videoItemParams11 != null && (aweme5 = videoItemParams11.getAweme()) != null && (seriesPlayDetailInfo = aweme5.seriesPlayInfo) != null) {
            builderAppendQueryParameter7.appendQueryParameter("series_aweme_index", String.valueOf(seriesPlayDetailInfo.seriesAwemeIndex));
        }
        Integer num = 1;
        num.intValue();
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        VideoItemParams videoItemParams12 = this.c;
        if (videoItemParams12 != null) {
            aweme2 = videoItemParams12.getAweme();
        } else {
            aweme2 = null;
        }
        if (!c1697760uAl.LIZIZ(aweme2) || (string = num.toString()) == null) {
            string = "";
        }
        builderAppendQueryParameter7.appendQueryParameter("hide_panel", string);
        C1695010u6K c1695010u6K = this.e;
        if (c1695010u6K != null && c1695010u6K.a != null) {
            if (c1695010u6K != null && (seriesFlowVM5 = c1695010u6K.a) != null) {
                strLl1 = seriesFlowVM5.Ll1();
            } else {
                strLl1 = null;
            }
            VideoItemParams videoItemParams13 = this.c;
            if (videoItemParams13 != null && (aweme4 = videoItemParams13.getAweme()) != null) {
                seriesId = aweme4.getSeriesId();
            } else {
                seriesId = null;
            }
            if (Intrinsics.areEqual(strLl1, seriesId)) {
                C1695010u6K c1695010u6K2 = this.e;
                if (c1695010u6K2 != null && (seriesFlowVM4 = c1695010u6K2.a) != null && (str3 = seriesFlowVM4.x) != null) {
                    builderAppendQueryParameter7.appendQueryParameter("recommend_info", str3);
                }
                C1695010u6K c1695010u6K3 = this.e;
                if (c1695010u6K3 != null && (seriesFlowVM3 = c1695010u6K3.a) != null && (str2 = seriesFlowVM3.y) != null) {
                    builderAppendQueryParameter7.appendQueryParameter("advertise_param", str2);
                }
                VideoItemParams videoItemParams14 = this.c;
                if (videoItemParams14 != null) {
                    eventType5 = videoItemParams14.getEventType();
                } else {
                    eventType5 = null;
                }
                if (Intrinsics.areEqual(eventType5, "homepage_hot")) {
                    C1695010u6K c1695010u6K4 = this.e;
                    if (c1695010u6K4 != null && (seriesFlowVM2 = c1695010u6K4.a) != null) {
                        builderAppendQueryParameter7.appendQueryParameter("pre_current_series_material_type", String.valueOf(seriesFlowVM2.G));
                    }
                    C1695010u6K c1695010u6K5 = this.e;
                    if (c1695010u6K5 != null && (seriesFlowVM = c1695010u6K5.a) != null) {
                        builderAppendQueryParameter7.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(seriesFlowVM.F));
                    }
                }
            }
        }
        builderAppendQueryParameter7.appendQueryParameter("track_params", LJJIIJ(null));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJJIJIIJI(context, null));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builderAppendQueryParameter7.appendQueryParameter("log_extra", Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        String string2 = builderAppendQueryParameter7.build().toString();
        VideoItemParams videoItemParams15 = this.c;
        if (videoItemParams15 == null || (eventType4 = videoItemParams15.getEventType()) == null) {
            eventType4 = "";
        }
        VideoItemParams videoItemParams16 = this.c;
        if (videoItemParams16 != null) {
            aweme3 = videoItemParams16.getAweme();
        } else {
            aweme3 = null;
        }
        if (!LJJIJIL()) {
            str4 = null;
        }
        String strLJIL = C1697090u9g.LJIL(aweme3, string2, eventType4, "debar", str4, null);
        if (strLJIL == null) {
            return "";
        }
        return strLJIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJJIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJJJL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
            aweme = videoItemParams.getAweme();
        } else {
            eventType = null;
            aweme = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "tail_icon_show_failed", null, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
            aweme = videoItemParams.getAweme();
        } else {
            eventType = null;
            aweme = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "head_icon_show_failed", null, aweme, null);
    }

    public final void LJJJI(int i, ViewGroup viewGroup) {
        if (this.c == null) {
            return;
        }
        int i2 = 8;
        if (!LJJJJI()) {
            LJJJJ(8, viewGroup);
            return;
        }
        LJJJJ(i, viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zcf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (i != 0) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
    }

    public final void LJJJJ(int i, View view) {
        int i2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0k);
        if (imageView != null) {
            if (i == 0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            imageView.setVisibility(i2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (i != 0) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        SeriesStructV2 seriesStructV2;
        Integer num;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if ((!SearchBottomBarShowSwitchAB.LIZ() || !Intrinsics.areEqual(videoItemParams.getEventType(), "general_search") || videoItemParams.isInFlowFeed || (seriesStructV2 = videoItemParams.getAweme().seriesInfo) == null || (num = seriesStructV2.disableDisplayBarInner) == null || num.intValue() != 1) && PlayletBarExp.LIZ() && !LJJIII(videoItemParams)) {
            return true;
        }
        return false;
    }

    public final JSONObject LJJIJIIJI(Context context, Aweme aweme) throws JSONException {
        SeriesStructV2 seriesStructV2;
        HashMap<String, String> mapLJJIJ = LJJIJ(context);
        String str = null;
        if (aweme == null) {
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        }
        JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(mapLJJIJ);
        if (!TextUtils.isEmpty(str)) {
            try {
                String strOptString = new JSONObject(str).optString("log_extra");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    JsonUtils.LIZ(jSONObject, new JSONObject(strOptString));
                }
                jSONObject.put("log_extra", strOptString);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.fee25", "gmerlexj", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(android.view.View r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJIJLIJ(android.view.View, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    public final void LJJIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, String str) throws JSONException {
        String eventType;
        JSONObject jSONObjectLJIIIZ = LJIIIZ(videoItemParams, bottomBarInfo, str, null);
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        C1697090u9g.LJIILLIIL(eventType, "ce_adpage_playlet_bar_click", jSONObjectLJIIIZ, true, videoItemParams.getAweme());
    }

    public static void LJJJIL(int i, int i2, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), i));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.z0d);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), i2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
        Handler handler = (Handler) this.h.getValue();
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
    }

    public final void LJJIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, String str) throws JSONException {
        JSONObject jSONObjectLJIIIZ = LJIIIZ(videoItemParams, bottomBarInfo, str, C1698720uCJ.LIZIZ(videoItemParams.getAweme(), videoItemParams.getEventType()));
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        C1697090u9g.LJIILLIIL(eventType, "click_playlet_entrance", jSONObjectLJIIIZ, true, videoItemParams.getAweme());
    }

    public final void LJJJJJL(ViewGroup viewGroup, BottomBarInfo bottomBarInfo, int i) {
        Aweme aweme;
        String strOptString;
        MutableLiveData<Boolean> mutableLiveData;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        VideoItemParams videoItemParams = this.c;
        String str = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (TextUtils.isEmpty(this.k)) {
            try {
                String str2 = bottomBarInfo.extra;
                if (str2 != null) {
                    strOptString = new JSONObject(str2).optString("status_desc");
                } else {
                    strOptString = null;
                }
                this.k = strOptString;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.f.bot.fee25", "scoudow1v", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String str3 = this.k;
        if (str3 == null) {
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
                str = seriesStatusStruct.statusDesc;
            }
        } else {
            str = str3;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zcf);
        C1695010u6K c1695010u6K = this.e;
        if (c1695010u6K != null && (mutableLiveData = c1695010u6K.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            if (!LJJJJJ(viewGroup)) {
                LJJJI(0, viewGroup);
                if (textView != null) {
                    textView.setText(String.valueOf(str));
                }
            }
            if (!PlayletFeedInsertAdExp.LIZ() && !PlayletContinueInsertAdStrategyExp.LIZ()) {
                return;
            }
            LJJJJIZL(viewGroup, bottomBarInfo, i, aweme);
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        if (!PlayletFeedInsertAdExp.LIZ() && !PlayletContinueInsertAdStrategyExp.LIZ()) {
            if (i > 0) {
                LJJJI(8, viewGroup);
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("s后播放下一集");
                    textView.setText(StringBuilderCache.release(sb));
                }
                LJJJ(bottomBarInfo);
                return;
            }
            if (LJJJJJ(viewGroup)) {
                return;
            }
            LJJJI(0, viewGroup);
            if (textView == null) {
                return;
            }
            textView.setText(String.valueOf(str));
            return;
        }
        if (!LJJJJJ(viewGroup)) {
            LJJJI(0, viewGroup);
            if (textView != null) {
                textView.setText(String.valueOf(str));
            }
        }
        LJJJJIZL(viewGroup, bottomBarInfo, i, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:45:0x00a6, B:47:0x00ae, B:49:0x00bf, B:51:0x00c9, B:53:0x00cf, B:56:0x00d7, B:58:0x00dd, B:61:0x00e4, B:63:0x00ea, B:65:0x00f0, B:67:0x00f6, B:71:0x0101, B:73:0x0107, B:75:0x010d, B:77:0x0113, B:70:0x00fe, B:78:0x0116, B:80:0x011c, B:82:0x0122, B:84:0x0126, B:85:0x012c, B:87:0x0130, B:88:0x0134, B:90:0x0138, B:91:0x013c, B:92:0x0140, B:96:0x014a), top: B:122:0x00a6 }] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBarClick(com.ss.android.ugc.aweme.feed.model.VideoItemParams r12, android.view.View r13, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.onBarClick(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c A[ADDED_TO_REGION, REMOVE] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBarShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams r13, android.view.View r14, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.onBarShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x030b  */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, android.view.View r10, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r11) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJIIJJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0198  */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r18, android.view.View r19, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):void");
    }

    public final void LJJJJIZL(View view, BottomBarInfo bottomBarInfo, int i, Aweme aweme) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1695010u6K c1695010u6K;
        Aweme aweme2;
        String strRelease;
        SeriesFlowVM seriesFlowVM;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        MutableLiveData<Boolean> mutableLiveData;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qd9);
        if (textView == null) {
            return;
        }
        if (i > 0 && ((c1695010u6K = this.e) == null || (mutableLiveData = c1695010u6K.b) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
            if (aweme != null && aweme.isSeriesContinueAdAweme()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("| 广告倒计时");
                sb.append(i);
                sb.append('s');
                strRelease = StringBuilderCache.release(sb);
            } else {
                C1695010u6K c1695010u6K2 = this.e;
                if (c1695010u6K2 != null && (seriesFlowVM = c1695010u6K2.a) != null) {
                    aweme2 = seriesFlowVM.K;
                } else {
                    aweme2 = null;
                }
                if (aweme2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("| ");
                    sb2.append(i);
                    sb2.append("s后播放广告");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    LJJJ(bottomBarInfo);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("| ");
                    sb3.append(i);
                    sb3.append("s后播放下一集");
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            textView.setText(strRelease);
            ViewExtensionsKt.LJIIIIZZ(textView);
            if (this.n && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_o)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
            if (!LJJJJI() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcf)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                return;
            }
            return;
        }
        textView.setText("");
        ViewExtensionsKt.makeGone(textView);
        if (this.n && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_o)) != null) {
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (LJJJJI() || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcf)) == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x060a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r21, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r22, java.lang.String r23, java.util.Map<java.lang.String, java.lang.String> r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.FeedNewSeriesBarProvider.LJIIIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, java.lang.String, java.util.Map):org.json.JSONObject");
    }
}
