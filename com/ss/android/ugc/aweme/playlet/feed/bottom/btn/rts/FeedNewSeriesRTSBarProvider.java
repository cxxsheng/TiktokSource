package com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts;

import X.C03FM;
import X.C1025120cfr;
import X.C1080210e6i;
import X.C1080410e72;
import X.C1695010u6K;
import X.C1695440u71;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1697580uAT;
import X.C1697640uAZ;
import X.C1697760uAl;
import X.C1698720uCJ;
import X.C21620319cc;
import X.C372301Py;
import X.C806302yg;
import X.C947650aeu;
import X.C947970afQ;
import X.C949970aie;
import Y.AObjectS134S0300000_33;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.XElementBehavior;
import com.lynx.tasm.ui.image.LynxImage;
import com.relax.RelaxView;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxPageImpl;
import com.relax.runtime.gen.GlobalEventCallback;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.exp.PlayletBtnEnableExp;
import com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV5;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV6;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarIcon;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.trackevent.IsTrailer;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxIndexKt;
import com.ss.android.ugc.aweme.playlet.exp.FixPlayletBarShow;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletBarExp;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletBarNewStyleExp;
import com.ss.android.ugc.aweme.playlet.feed.bottom.RTSPlayletBarExp;
import com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.SeriesBarTagInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedNewSeriesRTSBarProvider implements IBottomBarProvider {
    public static volatile FeedNewSeriesRTSBarProvider r;
    public VideoItemParams b;
    public C949970aie c;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;
    public String j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public AObjectS134S0300000_33 f11631m;
    public C1695010u6K n;
    public C1697370uA8 o;
    public C1697580uAT p;
    public List<Function0<Unit>> q;
    public final String a = "playlet_bar";
    public int d = UserPublishActiveness.INVALID_VALUE;
    public String i = "";
    public final C806302yg l = C21620319cc.LIZIZ.dataService().LIZLLL();

    public static FeedNewSeriesRTSBarProvider LJJII() {
        if (r == null) {
            synchronized (FeedNewSeriesRTSBarProvider.class) {
                if (r == null) {
                    r = new FeedNewSeriesRTSBarProvider();
                }
            }
        }
        return r;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        if (PlayletBarExp.LIZ() && RTSPlayletBarExp.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        if (RTSPlayletBarExp.LIZ()) {
            return this.a;
        }
        return "";
    }

    public final List<Function0<Unit>> LJJIJL() {
        if (this.q == null && ViewLeakFixV6.LIZ()) {
            this.q = new ArrayList();
        }
        return this.q;
    }

    public final Map<String, String> LJJIIZ() {
        String str;
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        } else {
            str = null;
        }
        try {
            return new HashMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.btn.rts.FeedNewSeriesRTSBarProvider", "gadpma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public final String LJJIJ() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.b;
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

    public final boolean LJJIJLIJ() {
        String eventType;
        VideoItemParams videoItemParams = this.b;
        String eventType2 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!TextUtils.equals(eventType, "homepage_playlet_stream")) {
            VideoItemParams videoItemParams2 = this.b;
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
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if ((((Boolean) PlayletBarNewStyleExp.LIZJ.getValue()).booleanValue() && !LJJIL(aweme) && C1697640uAZ.LIZIZ(aweme) && !PlayletIncentiveAb.LIZ()) || aweme.isSeriesContinueAdAweme()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJJ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.b
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L13
            boolean r0 = r0.isSeriesContinueAdAweme()
            if (r0 != r3) goto L13
            return r2
        L13:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.b
            r4 = 0
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L7e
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
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.b
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L45
            com.ss.ugc.aweme.SeriesUgTaskStruct r0 = r0.seriesUgTask
            if (r0 == 0) goto L45
            java.lang.String r4 = r0.guideText
        L45:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L80
            X.0aie r2 = r5.c
            if (r2 == 0) goto L58
            X.0afN r0 = X.C947970afQ.LIZJ
            java.lang.String r1 = r0.LJIJJLI
            java.lang.String r0 = "0"
            r2.LIZ(r0, r1)
        L58:
            X.0aie r1 = r5.c
            java.lang.String r2 = "1"
            if (r1 == 0) goto L65
            X.0afN r0 = X.C947970afQ.LIZJ
            java.lang.String r0 = r0.LJIL
            r1.LIZ(r2, r0)
        L65:
            if (r4 == 0) goto L72
            X.0aie r1 = r5.c
            if (r1 == 0) goto L72
            X.0afN r0 = X.C947970afQ.LIZJ
            java.lang.String r0 = r0.LJIIJ
            r1.LIZ(r4, r0)
        L72:
            X.0aie r1 = r5.c
            if (r1 == 0) goto L7d
            X.0afN r0 = X.C947970afQ.LIZJ
            java.lang.String r0 = r0.LJ
            r1.LIZ(r2, r0)
        L7d:
            return r3
        L7e:
            r1 = r4
            goto L22
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJJJJJ():boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    public final HashMap<String, String> LJIIIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZI(videoItemParams);
    }

    public final HashMap<String, String> LJJJJL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZI(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (((Boolean) FixPlayletBarShow.LIZ.getValue()).booleanValue() && !LJJIIJ(videoItemParams)) {
            return true;
        }
        return false;
    }

    public final int LJ(int i) {
        C806302yg c806302yg;
        if (FeedMainModuleLargeFontAdaption.LIZ() && (c806302yg = this.l) != null) {
            return (int) (c806302yg.LIZLLL * TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return UnitExtKt.LIZIZ(i);
    }

    public final boolean LJJIIJ(VideoItemParams videoItemParams) {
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
    public final boolean LJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJJIL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJJJIL(BottomBarInfo bottomBarInfo) throws JSONException {
        JSONObject jSONObjectLJIIZILJ;
        String eventType;
        if (this.f) {
            return;
        }
        this.f = true;
        VideoItemParams videoItemParams = this.b;
        Aweme aweme = null;
        if (videoItemParams != null) {
            jSONObjectLJIIZILJ = LJIIZILJ(videoItemParams, bottomBarInfo, null, null);
        } else {
            jSONObjectLJIIZILJ = null;
        }
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        VideoItemParams videoItemParams3 = this.b;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        }
        C1697090u9g.LJIILLIIL(eventType, "playlet_toast_show", jSONObjectLJIIZILJ, true, aweme);
    }

    public final void LJJJJ(int i) {
        if (this.b == null) {
            return;
        }
        if (!LJJJJI()) {
            C949970aie c949970aie = this.c;
            if (c949970aie != null) {
                c949970aie.LIZ("0", C947970afQ.LIZJ.LJIJJLI);
                return;
            }
            return;
        }
        C949970aie c949970aie2 = this.c;
        if (c949970aie2 != null) {
            c949970aie2.LIZ(String.valueOf(i), C947970afQ.LIZJ.LJIJJLI);
        }
        C949970aie c949970aie3 = this.c;
        if (c949970aie3 != null) {
            c949970aie3.LIZ(String.valueOf(1 - i), C947970afQ.LIZJ.LJIL);
        }
    }

    public final String LJJIIJZLJL(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        String str = null;
        if (aweme == null) {
            VideoItemParams videoItemParams = this.b;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.btn.rts.FeedNewSeriesRTSBarProvider", "gadp", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final Aweme LJJIJIL(Aweme aweme) {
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
        C1695010u6K c1695010u6K = this.n;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (numGl1 = seriesFlowVM.Gl1(j)) != null) {
            int iIntValue = numGl1.intValue();
            C1695010u6K c1695010u6K2 = this.n;
            if (c1695010u6K2 != null && (seriesFlowVM2 = c1695010u6K2.a) != null && (listNl1 = seriesFlowVM2.nl1()) != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, Math.abs(iIntValue + 1))) != null && aweme2.isSeriesAweme()) {
                return aweme2;
            }
        }
        C1697580uAT c1697580uAT = this.p;
        if (c1697580uAT == null || (awemeZk1 = c1697580uAT.Zk1(aweme)) == null) {
            return null;
        }
        return awemeZk1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJJIJIIJI(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJJIJIIJI(android.content.Context):java.util.HashMap");
    }

    public final String LJJIII(Context context) throws JSONException {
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
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Uri.Builder builderAppendQueryParameter = builderAuthority.appendQueryParameter("from", eventType);
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null && (aweme9 = videoItemParams2.getAweme()) != null && (seriesStructV2 = aweme9.seriesInfo) != null) {
            str = seriesStructV2.seriesId;
        } else {
            str = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("playlet_id", str);
        VideoItemParams videoItemParams3 = this.b;
        if (videoItemParams3 != null && (aweme8 = videoItemParams3.getAweme()) != null) {
            groupId = aweme8.getGroupId();
        } else {
            groupId = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId);
        VideoItemParams videoItemParams4 = this.b;
        if (videoItemParams4 != null && (aweme7 = videoItemParams4.getAweme()) != null) {
            aid = aweme7.getAid();
        } else {
            aid = null;
        }
        String str4 = "feed";
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("aid", aid).appendQueryParameter("from_bar_name", "playlet").appendQueryParameter("enter_method", "feed").appendQueryParameter("is_feed_playlet", ProfileManager.VERSION);
        VideoItemParams videoItemParams5 = this.b;
        if (videoItemParams5 == null || (eventType2 = videoItemParams5.getEventType()) == null) {
            eventType2 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("previous_page", eventType2);
        VideoItemParams videoItemParams6 = this.b;
        if (videoItemParams6 == null || (feedParamLJJ2 = videoItemParams6.LJJ()) == null || (playletSchemaTransferParams = feedParamLJJ2.getPlayletSchemaTransferParams()) == null) {
            playletSchemaTransferParams = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("transfer_params", playletSchemaTransferParams);
        VideoItemParams videoItemParams7 = this.b;
        if (videoItemParams7 == null || (feedParamLJJ = videoItemParams7.LJJ()) == null || (playletSchemaBizParam = feedParamLJJ.getPlayletSchemaBizParam()) == null) {
            playletSchemaBizParam = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("biz_param", playletSchemaBizParam);
        MobTracker mobTracker = MobTracker.INSTANCE;
        VideoItemParams videoItemParams8 = this.b;
        if (videoItemParams8 == null || (eventType3 = videoItemParams8.getEventType()) == null) {
            eventType3 = "";
        }
        VideoItemParams videoItemParams9 = this.b;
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
        VideoItemParams videoItemParams10 = this.b;
        if (videoItemParams10 != null && (aweme6 = videoItemParams10.getAweme()) != null && (lValueOf = Long.valueOf(aweme6.getSeriesCurrentEpisode())) != null) {
            builderAppendQueryParameter7.appendQueryParameter("from_order", String.valueOf(lValueOf.longValue()));
        }
        VideoItemParams videoItemParams11 = this.b;
        if (videoItemParams11 != null && (aweme5 = videoItemParams11.getAweme()) != null && (seriesPlayDetailInfo = aweme5.seriesPlayInfo) != null) {
            builderAppendQueryParameter7.appendQueryParameter("series_aweme_index", String.valueOf(seriesPlayDetailInfo.seriesAwemeIndex));
        }
        Integer num = 1;
        num.intValue();
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        VideoItemParams videoItemParams12 = this.b;
        if (videoItemParams12 != null) {
            aweme2 = videoItemParams12.getAweme();
        } else {
            aweme2 = null;
        }
        if (!c1697760uAl.LIZIZ(aweme2) || (string = num.toString()) == null) {
            string = "";
        }
        builderAppendQueryParameter7.appendQueryParameter("hide_panel", string);
        C1695010u6K c1695010u6K = this.n;
        if (c1695010u6K != null && c1695010u6K.a != null) {
            if (c1695010u6K != null && (seriesFlowVM5 = c1695010u6K.a) != null) {
                strLl1 = seriesFlowVM5.Ll1();
            } else {
                strLl1 = null;
            }
            VideoItemParams videoItemParams13 = this.b;
            if (videoItemParams13 != null && (aweme4 = videoItemParams13.getAweme()) != null) {
                seriesId = aweme4.getSeriesId();
            } else {
                seriesId = null;
            }
            if (Intrinsics.areEqual(strLl1, seriesId)) {
                C1695010u6K c1695010u6K2 = this.n;
                if (c1695010u6K2 != null && (seriesFlowVM4 = c1695010u6K2.a) != null && (str3 = seriesFlowVM4.x) != null) {
                    builderAppendQueryParameter7.appendQueryParameter("recommend_info", str3);
                }
                C1695010u6K c1695010u6K3 = this.n;
                if (c1695010u6K3 != null && (seriesFlowVM3 = c1695010u6K3.a) != null && (str2 = seriesFlowVM3.y) != null) {
                    builderAppendQueryParameter7.appendQueryParameter("advertise_param", str2);
                }
                VideoItemParams videoItemParams14 = this.b;
                if (videoItemParams14 != null) {
                    eventType5 = videoItemParams14.getEventType();
                } else {
                    eventType5 = null;
                }
                if (Intrinsics.areEqual(eventType5, "homepage_hot")) {
                    C1695010u6K c1695010u6K4 = this.n;
                    if (c1695010u6K4 != null && (seriesFlowVM2 = c1695010u6K4.a) != null) {
                        builderAppendQueryParameter7.appendQueryParameter("pre_current_series_material_type", String.valueOf(seriesFlowVM2.G));
                    }
                    C1695010u6K c1695010u6K5 = this.n;
                    if (c1695010u6K5 != null && (seriesFlowVM = c1695010u6K5.a) != null) {
                        builderAppendQueryParameter7.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(seriesFlowVM.F));
                    }
                }
            }
        }
        builderAppendQueryParameter7.appendQueryParameter("track_params", LJJIIJZLJL(null));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJJIJIIJIL(context, null));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builderAppendQueryParameter7.appendQueryParameter("log_extra", Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        String string2 = builderAppendQueryParameter7.build().toString();
        VideoItemParams videoItemParams15 = this.b;
        if (videoItemParams15 == null || (eventType4 = videoItemParams15.getEventType()) == null) {
            eventType4 = "";
        }
        VideoItemParams videoItemParams16 = this.b;
        if (videoItemParams16 != null) {
            aweme3 = videoItemParams16.getAweme();
        } else {
            aweme3 = null;
        }
        if (!LJJIJLIJ()) {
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
    public final java.util.HashMap<java.lang.String, java.lang.String> LJJIIZI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJJIIZI(com.ss.android.ugc.aweme.feed.model.VideoItemParams):java.util.HashMap");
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
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJJJL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIIIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        SeriesStructV2 seriesStructV2;
        Integer num;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if ((!SearchBottomBarShowSwitchAB.LIZ() || !Intrinsics.areEqual(videoItemParams.getEventType(), "general_search") || videoItemParams.isInFlowFeed || (seriesStructV2 = videoItemParams.getAweme().seriesInfo) == null || (num = seriesStructV2.disableDisplayBarInner) == null || num.intValue() != 1) && PlayletBarExp.LIZ() && !LJJIIJ(videoItemParams)) {
            return true;
        }
        return false;
    }

    public final JSONObject LJJIJIIJIL(Context context, Aweme aweme) throws JSONException {
        SeriesStructV2 seriesStructV2;
        HashMap<String, String> mapLJJIJIIJI = LJJIJIIJI(context);
        String str = null;
        if (aweme == null) {
            VideoItemParams videoItemParams = this.b;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        }
        JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(mapLJJIJIIJI);
        if (!TextUtils.isEmpty(str)) {
            try {
                String strOptString = new JSONObject(str).optString("log_extra");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    JsonUtils.LIZ(jSONObject, new JSONObject(strOptString));
                }
                jSONObject.put("log_extra", strOptString);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.btn.rts.FeedNewSeriesRTSBarProvider", "gmerlexj", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public final void LJJJJJL(BottomBarInfo bottomBarInfo, int i) {
        Aweme aweme;
        String strOptString;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        VideoItemParams videoItemParams = this.b;
        String str = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (TextUtils.isEmpty(this.g)) {
            try {
                String str2 = bottomBarInfo.extra;
                if (str2 != null) {
                    strOptString = new JSONObject(str2).optString("status_desc");
                } else {
                    strOptString = null;
                }
                this.g = strOptString;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.f.bot.btn.rts.FeedNewSeriesRTSBarProvider", "scoudow1v", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String str3 = this.g;
        if (str3 == null) {
            if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
                str = seriesStatusStruct.statusDesc;
            }
        } else {
            str = str3;
        }
        C949970aie c949970aie = this.c;
        if (c949970aie != null) {
            c949970aie.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIL);
        }
        C949970aie c949970aie2 = this.c;
        if (c949970aie2 != null) {
            c949970aie2.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJFF);
        }
        if (!PlayletFeedInsertAdExp.LIZ() && !PlayletContinueInsertAdStrategyExp.LIZ()) {
            if (i > 0) {
                LJJJJ(0);
                C949970aie c949970aie3 = this.c;
                if (c949970aie3 != null) {
                    c949970aie3.LIZ(i + "s后播放下一集", C947970afQ.LIZJ.LJIIJ);
                }
                LJJJIL(bottomBarInfo);
                return;
            }
            if (LJJJJJ()) {
                return;
            }
            LJJJJ(1);
            C949970aie c949970aie4 = this.c;
            if (c949970aie4 == null) {
                return;
            }
            c949970aie4.LIZ(String.valueOf(str), C947970afQ.LIZJ.LJIIJ);
            return;
        }
        if (!LJJJJJ()) {
            LJJJJ(1);
            C949970aie c949970aie5 = this.c;
            if (c949970aie5 != null) {
                c949970aie5.LIZ(String.valueOf(str), C947970afQ.LIZJ.LJIIJ);
            }
        }
        LJJJJIZL(bottomBarInfo, i, aweme);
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
    public final void LJJIZ(android.view.View r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJJIZ(android.view.View, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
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

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIIIZZ(videoItemParams, view, bottomBarInfo);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
    }

    public final void LJJJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, String str) throws JSONException {
        JSONObject jSONObjectLJIIZILJ = LJIIZILJ(videoItemParams, bottomBarInfo, str, null);
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        C1697090u9g.LJIILLIIL(eventType, "ce_adpage_playlet_bar_click", jSONObjectLJIIZILJ, true, videoItemParams.getAweme());
    }

    public final void LJJJI(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams, String str) throws JSONException {
        JSONObject jSONObjectLJIIZILJ = LJIIZILJ(videoItemParams, bottomBarInfo, str, C1698720uCJ.LIZIZ(videoItemParams.getAweme(), videoItemParams.getEventType()));
        String eventType = videoItemParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        C1697090u9g.LJIILLIIL(eventType, "click_playlet_entrance", jSONObjectLJIIZILJ, true, videoItemParams.getAweme());
    }

    public final void LJJJJIZL(BottomBarInfo bottomBarInfo, int i, Aweme aweme) {
        C949970aie c949970aie;
        Aweme aweme2;
        String strRelease;
        SeriesFlowVM seriesFlowVM;
        C949970aie c949970aie2;
        if (i > 0) {
            if (aweme != null && aweme.isSeriesContinueAdAweme()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" | 广告倒计时");
                sb.append(i);
                sb.append('s');
                strRelease = StringBuilderCache.release(sb);
            } else {
                C1695010u6K c1695010u6K = this.n;
                if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null) {
                    aweme2 = seriesFlowVM.K;
                } else {
                    aweme2 = null;
                }
                if (aweme2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" | ");
                    sb2.append(i);
                    sb2.append("s后播放广告");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    LJJJIL(bottomBarInfo);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" | ");
                    sb3.append(i);
                    sb3.append("s后播放下一集");
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            C949970aie c949970aie3 = this.c;
            if (c949970aie3 != null) {
                c949970aie3.LIZ(strRelease, C947970afQ.LIZJ.LJIIJJI);
            }
            C949970aie c949970aie4 = this.c;
            if (c949970aie4 != null) {
                c949970aie4.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIJJ);
            }
            C949970aie c949970aie5 = this.c;
            if (c949970aie5 != null) {
                c949970aie5.LIZ("0", C947970afQ.LIZJ.LJIJI);
            }
            if (!LJJJJI() && (c949970aie2 = this.c) != null) {
                c949970aie2.LIZ("0", C947970afQ.LIZJ.LJIL);
                return;
            }
            return;
        }
        C949970aie c949970aie6 = this.c;
        if (c949970aie6 != null) {
            c949970aie6.LIZ("", C947970afQ.LIZJ.LJIIJJI);
        }
        C949970aie c949970aie7 = this.c;
        if (c949970aie7 != null) {
            c949970aie7.LIZ("0", C947970afQ.LIZJ.LJIJJ);
        }
        C949970aie c949970aie8 = this.c;
        if (c949970aie8 != null) {
            c949970aie8.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIJI);
        }
        if (LJJJJI() || (c949970aie = this.c) == null) {
            return;
        }
        c949970aie.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIL);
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.onBarShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.android.ugc.aweme.feed.model.BottomBarInfo):void");
    }

    /* JADX WARN: Type inference failed for: r3v31, types: [X.0uAa] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, final BottomBarInfo barInfo) {
        ViewGroup viewGroup;
        RelaxView relaxView;
        String aid;
        C1695010u6K c1695010u6K;
        C1697370uA8 c1697370uA8;
        C1697580uAT c1697580uAT;
        String eventType;
        Aweme aweme;
        String eventType2;
        C1025120cfr c1025120cfr;
        QLiveData<Float> qLiveData;
        LifecycleOwner lifecycleOwner;
        VideoItemParams videoItemParams2;
        C1025120cfr c1025120cfr2;
        QLiveData<Float> qLiveData2;
        String eventType3;
        String eventType4;
        String eventType5;
        String eventType6;
        String str;
        C949970aie c949970aie;
        C949970aie c949970aie2;
        SeriesBarTagInfo seriesBarTagInfo;
        UrlModel urlModel;
        String uri;
        String str2;
        C949970aie c949970aie3;
        String str3;
        C949970aie c949970aie4;
        UrlModel urlModel2;
        List<String> urlList;
        List<String> urlList2;
        Object objFirstOrNull;
        C949970aie c949970aie5;
        String previousPage;
        String eventType7;
        C1025120cfr c1025120cfr3;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        String eventType8 = null;
        if ((bar instanceof ViewGroup) && (viewGroup = (ViewGroup) bar) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            final Context context = viewGroup.getContext();
            AnnieX annieX = AnnieX.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            annieX.getClass();
            AnnieX.LIZJ((Application) applicationContext);
            C947650aeu c947650aeu = new C947650aeu();
            Intrinsics.checkNotNull(context);
            c947650aeu.LIZ.addBehaviors(new BehaviorBundle(context) { // from class: X.0aer
                public final List<Behavior> LIZ;

                @Override // com.lynx.tasm.behavior.BehaviorBundle
                public final List<Behavior> create() {
                    List<Behavior> list = this.LIZ;
                    List<Behavior> listCreate = LynxImage.imageBehaviorBundle().create();
                    Intrinsics.checkNotNullExpressionValue(listCreate, "create(...)");
                    ((ArrayList) list).addAll(listCreate);
                    List<Behavior> list2 = this.LIZ;
                    List<Behavior> listCreate2 = new XElementBehavior().create();
                    Intrinsics.checkNotNullExpressionValue(listCreate2, "create(...)");
                    ((ArrayList) list2).addAll(listCreate2);
                    return this.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullExpressionValue(context.getApplicationContext(), "getApplicationContext(...)");
                    this.LIZ = new ArrayList();
                }
            }.create());
            this.c = new C949970aie(context, c947650aeu);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            C949970aie c949970aie6 = this.c;
            if (c949970aie6 != null) {
                relaxView = c949970aie6.LIZ;
            } else {
                relaxView = null;
            }
            viewGroup.addView(relaxView, layoutParams);
            C949970aie c949970aie7 = this.c;
            if (c949970aie7 != null) {
                Function2<Object, RelaxInstance, RxPageImpl> function2 = AWEShowRelaxIndexKt.LIZ;
                Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"params\")] kotlin.Any, @[ParameterName(name = \"context\")] com.relax.relaxframework.RelaxInstance, kotlin.Unit>");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2);
                final Function2<Object, RelaxInstance, RxPageImpl> function22 = function2;
                new Object(function22) { // from class: X.0uAa
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function22, "function");
                        this.LIZ = function22;
                    }

                    public final /* synthetic */ void LIZ(Object obj, RelaxInstance relaxInstance) {
                        this.LIZ.invoke(obj, relaxInstance);
                    }
                }.LIZ(Unit.INSTANCE, c949970aie7.LIZIZ);
            }
            String str4 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBarBind ");
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            ALog.i(str4, StringBuilderCache.release(sb));
            String str5 = "";
            C1695440u71.LIZIZ(videoItemParams.getAweme(), videoItemParams.getEventType(), "playlet_bar_bind", "");
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && fragment.getActivity() != null) {
                c1695010u6K = (C1695010u6K) ViewModelProviders.of(fragment).get(C1695010u6K.class);
            } else {
                c1695010u6K = null;
            }
            this.n = c1695010u6K;
            Fragment fragment2 = videoItemParams.fragment;
            if (fragment2 != null && fragment2.getActivity() != null) {
                c1697370uA8 = (C1697370uA8) ViewModelProviders.of(fragment2).get(C1697370uA8.class);
            } else {
                c1697370uA8 = null;
            }
            this.o = c1697370uA8;
            Fragment fragment3 = videoItemParams.fragment;
            if (fragment3 != null && fragment3.getActivity() != null) {
                c1697580uAT = (C1697580uAT) ViewModelProviders.of(fragment3).get(C1697580uAT.class);
            } else {
                c1697580uAT = null;
            }
            this.p = c1697580uAT;
            if (ViewLeakFixV6.LIZ() && (c1025120cfr3 = videoItemParams.feedItemFragment) != null) {
                ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr3).get(FeedItemFragmentVM.class)).Yk1().observe(c1025120cfr3, new C03FM(new ALambdaS885S0100000_1(this, 244)));
            }
            this.g = null;
            C1697580uAT c1697580uAT2 = this.p;
            if (c1697580uAT2 != null) {
                FeedParam feedParamLJJ = videoItemParams.LJJ();
                if (feedParamLJJ != null && (eventType7 = feedParamLJJ.getEventType()) != null) {
                    str5 = eventType7;
                }
                c1697580uAT2.a = str5;
            }
            C1697580uAT c1697580uAT3 = this.p;
            if (c1697580uAT3 != null) {
                FeedParam feedParamLJJ2 = videoItemParams.LJJ();
                if (feedParamLJJ2 != null) {
                    previousPage = feedParamLJJ2.getPreviousPage();
                } else {
                    previousPage = null;
                }
                c1697580uAT3.b = previousPage;
            }
            C1080210e6i.LJII(videoItemParams, bar, barInfo);
            this.b = videoItemParams;
            C949970aie c949970aie8 = this.c;
            if (c949970aie8 != null) {
                Function0 function0LIZIZ = c949970aie8.LIZIZ(C947970afQ.LIZJ.LIZJ, new GlobalEventCallback(barInfo) { // from class: X.0uAY
                    @Override // com.relax.runtime.gen.GlobalEventCallback
                    public final void invoke(Object obj) {
                        C949970aie c949970aie9;
                        FeedNewSeriesRTSBarProvider feedNewSeriesRTSBarProvider = this.LIZ;
                        VideoItemParams videoItemParams3 = feedNewSeriesRTSBarProvider.b;
                        if (videoItemParams3 != null && (c949970aie9 = feedNewSeriesRTSBarProvider.c) != null && c949970aie9.LIZ != null) {
                            C1697090u9g.LJIILJJIL(videoItemParams3.getEventType(), "rts_show_playlet_entrance", null, videoItemParams3.getAweme(), null);
                        }
                    }
                });
                List<Function0<Unit>> listLJJIJL = LJJIJL();
                if (listLJJIJL != null) {
                    ((ArrayList) listLJJIJL).add(function0LIZIZ);
                }
            }
            C949970aie c949970aie9 = this.c;
            if (c949970aie9 != null) {
                Function0 function0LIZIZ2 = c949970aie9.LIZIZ(C947970afQ.LIZJ.LIZIZ, new GlobalEventCallback() { // from class: X.0uAS
                    /* JADX WARN: Removed duplicated region for block: B:82:0x0113 A[Catch: Exception -> 0x0153, TryCatch #0 {Exception -> 0x0153, blocks: (B:50:0x00a9, B:52:0x00b1, B:54:0x00c2, B:56:0x00cc, B:58:0x00d2, B:61:0x00da, B:63:0x00e0, B:66:0x00e7, B:68:0x00ed, B:70:0x00f3, B:72:0x00f9, B:75:0x0100, B:77:0x0106, B:79:0x010c, B:83:0x0115, B:82:0x0113, B:84:0x0118, B:86:0x011e, B:88:0x0124, B:90:0x0128, B:91:0x012e, B:93:0x0132, B:94:0x0136, B:96:0x013a, B:97:0x013e, B:98:0x0142, B:102:0x014c), top: B:128:0x00a9 }] */
                    @Override // com.relax.runtime.gen.GlobalEventCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(java.lang.Object r15) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 427
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1697570uAS.invoke(java.lang.Object):void");
                    }
                });
                List<Function0<Unit>> listLJJIJL2 = LJJIJL();
                if (listLJJIJL2 != null) {
                    ((ArrayList) listLJJIJL2).add(function0LIZIZ2);
                }
            }
            C949970aie c949970aie10 = this.c;
            if (c949970aie10 != null) {
                Function0 function0LIZIZ3 = c949970aie10.LIZIZ(C947970afQ.LIZJ.LIZ, new GlobalEventCallback() { // from class: X.0uAR
                    /* JADX WARN: Removed duplicated region for block: B:108:0x01e6  */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x0211  */
                    /* JADX WARN: Removed duplicated region for block: B:127:0x023c  */
                    /* JADX WARN: Removed duplicated region for block: B:160:0x02a6  */
                    /* JADX WARN: Removed duplicated region for block: B:163:0x02b0  */
                    /* JADX WARN: Removed duplicated region for block: B:166:0x02ba  */
                    /* JADX WARN: Removed duplicated region for block: B:170:0x02ce  */
                    /* JADX WARN: Removed duplicated region for block: B:171:0x02d1  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x014f  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0163  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x016f  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0193  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
                    /* JADX WARN: Removed duplicated region for block: B:89:0x0198  */
                    @Override // com.relax.runtime.gen.GlobalEventCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(java.lang.Object r18) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 724
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1697560uAR.invoke(java.lang.Object):void");
                    }
                });
                List<Function0<Unit>> listLJJIJL3 = LJJIJL();
                if (listLJJIJL3 != null) {
                    ((ArrayList) listLJJIJL3).add(function0LIZIZ3);
                }
            }
            C949970aie c949970aie11 = this.c;
            if (c949970aie11 != null) {
                Function0 function0LIZIZ4 = c949970aie11.LIZIZ(C947970afQ.LIZJ.LIZLLL, new GlobalEventCallback() { // from class: X.0uAX
                    @Override // com.relax.runtime.gen.GlobalEventCallback
                    public final void invoke(Object obj) {
                        FeedNewSeriesRTSBarProvider feedNewSeriesRTSBarProvider = this.LIZ;
                        VideoItemParams videoItemParams3 = feedNewSeriesRTSBarProvider.b;
                        if (videoItemParams3 != null && (obj instanceof String)) {
                            String str6 = feedNewSeriesRTSBarProvider.j;
                            HashMap map = new HashMap();
                            map.put("button_type", obj);
                            if (str6 != null) {
                                map.put("button_text", str6);
                            }
                            C1697090u9g.LJIILJJIL(videoItemParams3.getEventType(), "rts_show_playlet_right_button", map, videoItemParams3.getAweme(), null);
                        }
                    }
                });
                List<Function0<Unit>> listLJJIJL4 = LJJIJL();
                if (listLJJIJL4 != null) {
                    ((ArrayList) listLJJIJL4).add(function0LIZIZ4);
                }
            }
            C949970aie c949970aie12 = this.c;
            if (c949970aie12 != null) {
                Function0 function0LIZIZ5 = c949970aie12.LIZIZ(C947970afQ.LIZJ.LJI, new GlobalEventCallback() { // from class: X.0uAW
                    @Override // com.relax.runtime.gen.GlobalEventCallback
                    public final void invoke(Object obj) {
                        FeedNewSeriesRTSBarProvider feedNewSeriesRTSBarProvider = this.LIZ;
                        VideoItemParams videoItemParams3 = feedNewSeriesRTSBarProvider.b;
                        if (videoItemParams3 != null && (obj instanceof String)) {
                            String str6 = feedNewSeriesRTSBarProvider.j;
                            if (feedNewSeriesRTSBarProvider.k != Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                                HashMap map = new HashMap();
                                map.put("visible", obj);
                                if (str6 != null) {
                                    map.put("button_text", str6);
                                }
                                C1697090u9g.LJIILJJIL(videoItemParams3.getEventType(), "rts_switch_playlet_right_button", map, videoItemParams3.getAweme(), null);
                                feedNewSeriesRTSBarProvider.k = Intrinsics.areEqual(obj, ProfileManager.VERSION);
                            }
                        }
                    }
                });
                List<Function0<Unit>> listLJJIJL5 = LJJIJL();
                if (listLJJIJL5 != null) {
                    ((ArrayList) listLJJIJL5).add(function0LIZIZ5);
                }
            }
            Float fLIZJ = C1080410e72.LIZJ(13.0f, 13.0f, 15.0f, 17.0f);
            if (fLIZJ != null) {
                float fFloatValue = fLIZJ.floatValue();
                C949970aie c949970aie13 = this.c;
                if (c949970aie13 != null) {
                    c949970aie13.LIZ(String.valueOf(fFloatValue), C947970afQ.LIZJ.LJIIZILJ);
                }
            }
            Float fLIZJ2 = C1080410e72.LIZJ(12.0f, 12.0f, 14.0f, 16.0f);
            if (fLIZJ2 != null) {
                float fFloatValue2 = fLIZJ2.floatValue();
                C949970aie c949970aie14 = this.c;
                if (c949970aie14 != null) {
                    c949970aie14.LIZ(String.valueOf(fFloatValue2), C947970afQ.LIZJ.LJIJ);
                }
            }
            LJJJJJL(barInfo, 0);
            BottomBarIcon bottomBarIcon = barInfo.headIcon;
            if (bottomBarIcon != null && (urlModel2 = bottomBarIcon.iconUrl) != null && (urlList = urlModel2.getUrlList()) != null && (!urlList.isEmpty()) && bottomBarIcon.show == 1) {
                UrlModel urlModel3 = bottomBarIcon.iconUrl;
                if (urlModel3 != null && (urlList2 = urlModel3.getUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) != null && (c949970aie5 = this.c) != null) {
                    c949970aie5.LIZ(objFirstOrNull, C947970afQ.LIZJ.LJIIIIZZ);
                }
            } else {
                C949970aie c949970aie15 = this.c;
                if (c949970aie15 != null && c949970aie15.LIZ != null) {
                    VideoItemParams videoItemParams3 = this.b;
                    if (videoItemParams3 != null) {
                        eventType = videoItemParams3.getEventType();
                        aweme = videoItemParams3.getAweme();
                    } else {
                        eventType = null;
                        aweme = null;
                    }
                    C1697090u9g.LJIILJJIL(eventType, "head_icon_show_failed", null, aweme, null);
                }
            }
            BottomBarTitle bottomBarTitle = barInfo.title;
            if (bottomBarTitle != null && (str3 = bottomBarTitle.text) != null && (c949970aie4 = this.c) != null) {
                c949970aie4.LIZ(str3, C947970afQ.LIZJ.LJII);
            }
            BottomBarContent bottomBarContent = barInfo.mainContent;
            if (bottomBarContent != null && (str2 = bottomBarContent.text) != null && (c949970aie3 = this.c) != null) {
                c949970aie3.LIZ(str2, C947970afQ.LIZJ.LJIIIZ);
            }
            String str6 = barInfo.extra;
            if (str6 != null && str6.length() > 0) {
                C949970aie c949970aie16 = this.c;
                if (c949970aie16 != null) {
                    c949970aie16.LIZ("0", C947970afQ.LIZJ.LJIJI);
                }
                try {
                    String strOptString = new JSONObject(str6).optString("series_bar_tag_info");
                    if (StringExtKt.isNotNullOrEmpty(strOptString) && strOptString != null && (seriesBarTagInfo = (SeriesBarTagInfo) GsonUtil.fromJson(strOptString, SeriesBarTagInfo.class)) != null && (urlModel = seriesBarTagInfo.iconForBar) != null && (uri = urlModel.getUri()) != null) {
                        C949970aie c949970aie17 = this.c;
                        if (c949970aie17 != null) {
                            c949970aie17.LIZ(uri, C947970afQ.LIZJ.LJIIL);
                        }
                        C949970aie c949970aie18 = this.c;
                        if (c949970aie18 != null) {
                            c949970aie18.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIJI);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.btn.rts.FeedNewSeriesRTSBarProvider", "setag", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            VideoItemParams videoItemParams4 = this.b;
            if (videoItemParams4 != null) {
                this.j = null;
                this.k = false;
                Aweme aweme3 = videoItemParams4.getAweme();
                if (LJJJJI()) {
                    if (aweme3 != null && aweme3.isSeriesContinueAdAweme()) {
                        C949970aie c949970aie19 = this.c;
                        if (c949970aie19 != null) {
                            c949970aie19.LIZ("跳过广告", C947970afQ.LIZJ.LJIILIIL);
                        }
                        this.j = "跳过广告";
                        if (PlayletFeedInsertAdExp.LIZIZ().LIZIZ() == 1 && (c949970aie2 = this.c) != null) {
                            c949970aie2.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJJ);
                        }
                    } else {
                        Lazy lazy = PlayletBarNewStyleExp.LJ;
                        if (!TextUtils.isEmpty((String) lazy.getValue())) {
                            str = (String) lazy.getValue();
                        } else {
                            str = (String) PlayletBarNewStyleExp.LIZLLL.getValue();
                        }
                        if (!TextUtils.isEmpty(str)) {
                            C949970aie c949970aie20 = this.c;
                            if (c949970aie20 != null) {
                                c949970aie20.LIZ(str, C947970afQ.LIZJ.LJIILIIL);
                            }
                            this.j = str;
                        }
                        if (PlayletFeedInsertAdExp.LIZIZ().LIZIZ() == 1 && (c949970aie = this.c) != null) {
                            c949970aie.LIZ("0", C947970afQ.LIZJ.LJJ);
                        }
                    }
                    C949970aie c949970aie21 = this.c;
                    if (c949970aie21 != null) {
                        c949970aie21.LIZ(ProfileManager.VERSION, C947970afQ.LIZJ.LJIJJLI);
                    }
                } else {
                    C949970aie c949970aie22 = this.c;
                    if (c949970aie22 != null) {
                        c949970aie22.LIZ("0", C947970afQ.LIZJ.LJIJJLI);
                    }
                }
            }
            BottomBarIcon bottomBarIcon2 = barInfo.tailIcon;
            if (bottomBarIcon2 != null) {
                int i = bottomBarIcon2.width;
                int i2 = 8;
                if (i <= 0) {
                    i = 8;
                }
                int i3 = bottomBarIcon2.height;
                if (i3 > 0) {
                    i2 = i3;
                }
                int iLJ = LJ(i);
                int iLJ2 = LJ(i2);
                C949970aie c949970aie23 = this.c;
                if (c949970aie23 != null) {
                    c949970aie23.LIZ(String.valueOf(iLJ), C947970afQ.LIZJ.LJIILL);
                }
                C949970aie c949970aie24 = this.c;
                if (c949970aie24 != null) {
                    c949970aie24.LIZ(String.valueOf(iLJ2), C947970afQ.LIZJ.LJIILLIIL);
                }
            }
            FpsMonitorFactory.Companion.create("series_bar_fps").LIZ("lynx", "type").LJIIIIZZ(500L);
            VideoItemParams videoItemParams5 = this.b;
            if (videoItemParams5 != null) {
                eventType2 = videoItemParams5.getEventType();
            } else {
                eventType2 = null;
            }
            if (!TextUtils.equals(eventType2, "homepage_hot")) {
                VideoItemParams videoItemParams6 = this.b;
                if (videoItemParams6 != null) {
                    eventType3 = videoItemParams6.getEventType();
                } else {
                    eventType3 = null;
                }
                if (!TextUtils.equals(eventType3, "homepage_fresh")) {
                    VideoItemParams videoItemParams7 = this.b;
                    if (videoItemParams7 != null) {
                        eventType4 = videoItemParams7.getEventType();
                    } else {
                        eventType4 = null;
                    }
                    if (!TextUtils.equals(eventType4, "homepage_follow")) {
                        VideoItemParams videoItemParams8 = this.b;
                        if (videoItemParams8 != null) {
                            eventType5 = videoItemParams8.getEventType();
                        } else {
                            eventType5 = null;
                        }
                        if (!TextUtils.equals(eventType5, "homepage_playlet_stream")) {
                            VideoItemParams videoItemParams9 = this.b;
                            if (videoItemParams9 != null) {
                                eventType6 = videoItemParams9.getEventType();
                            } else {
                                eventType6 = null;
                            }
                            if (!TextUtils.equals(eventType6, "playlet_center_page_stream")) {
                                VideoItemParams videoItemParams10 = this.b;
                                if (videoItemParams10 != null) {
                                    eventType8 = videoItemParams10.getEventType();
                                }
                                if (!TextUtils.equals(eventType8, "homepage_familiar")) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            if (this.f11631m == null) {
                this.f11631m = new AObjectS134S0300000_33(this, bar, barInfo, 4);
            } else {
                VideoItemParams videoItemParams11 = this.b;
                if (videoItemParams11 != null && videoItemParams11.fragment != null && (c1025120cfr = videoItemParams11.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                    ViewModelProvider.Factory factory = c1025120cfr.getFactory();
                    Intrinsics.checkNotNullExpressionValue(factory, "<get-factory>(...)");
                    FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, factory).get(FeedItemFragmentVM.class);
                    if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u2) != null) {
                        AObjectS134S0300000_33 aObjectS134S0300000_33 = this.f11631m;
                        Intrinsics.checkNotNull(aObjectS134S0300000_33);
                        qLiveData.removeObserver(aObjectS134S0300000_33);
                    }
                }
            }
            if (ViewLeakFixV5.LIZ()) {
                VideoItemParams videoItemParams12 = this.b;
                if (videoItemParams12 == null) {
                    return;
                } else {
                    lifecycleOwner = videoItemParams12.feedItemFragment;
                }
            } else {
                VideoItemParams videoItemParams13 = this.b;
                if (videoItemParams13 == null) {
                    return;
                } else {
                    lifecycleOwner = videoItemParams13.fragment;
                }
            }
            if (lifecycleOwner == null || (videoItemParams2 = this.b) == null || (c1025120cfr2 = videoItemParams2.feedItemFragment) == null || c1025120cfr2.getActivity() == null) {
                return;
            }
            ViewModelProvider.Factory factory2 = c1025120cfr2.getFactory();
            Intrinsics.checkNotNullExpressionValue(factory2, "<get-factory>(...)");
            FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr2, factory2).get(FeedItemFragmentVM.class);
            if (feedItemFragmentVM2 == null || (qLiveData2 = feedItemFragmentVM2.u2) == null) {
                return;
            }
            AObjectS134S0300000_33 aObjectS134S0300000_332 = this.f11631m;
            Intrinsics.checkNotNull(aObjectS134S0300000_332);
            qLiveData2.observe(lifecycleOwner, aObjectS134S0300000_332);
        }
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
    public final org.json.JSONObject LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r21, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r22, java.lang.String r23, java.util.Map<java.lang.String, java.lang.String> r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.bottom.btn.rts.FeedNewSeriesRTSBarProvider.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, java.lang.String, java.util.Map):org.json.JSONObject");
    }
}
