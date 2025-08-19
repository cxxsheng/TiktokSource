package com.ss.android.ugc.aweme.longvideoplus.service;

import X.AbstractC1366120lXr;
import X.AbstractC1366260lY5;
import X.AbstractC20793016Ib;
import X.C0XIK;
import X.C0XIM;
import X.C1025120cfr;
import X.C1299680joh;
import X.C1690690tzM;
import X.C1690960tzn;
import X.C1690980tzp;
import X.C1692520u2J;
import X.C1693080u3D;
import X.C1693260u3V;
import X.C1695730u7U;
import X.C21629419e5;
import X.C2337208z1;
import X.C2377209Db;
import X.C2389061IXl;
import X.C788130Up6;
import X.C8398039t;
import X.C840603Ab;
import X.C850490XHw;
import X.InterfaceC1366170lXw;
import X.InterfaceC1681470tkU;
import X.InterfaceC1682180tld;
import X.InterfaceC1992507kW;
import X.InterfaceC2238708j8;
import X.InterfaceC816090Vt6;
import X.InterfaceC851030XJy;
import Y.AObjectS181S0100000_44;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.exp.LongVideoHighLightIdsExp;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.helper.HighlightPlayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SelectEpisodeButtonType;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.SeekBarMapperPriority;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LVideoEndingPointQualityExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoCollectLandingExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoDescFix;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoHighlightsExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoLeftBottomAB;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoPlusFeedStyleExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoStyleOptExp;
import com.ss.android.ugc.aweme.longvideoplus.abtest.PreCreateInitialStartTimeExp;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.CoverLeftRootModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.FeedAmazingCutTitleModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.FeedLVideoTitleTagModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.FeedMLVideoMidAdsBottomGroupModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.LVideoFeedCoverDecorationModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.LVideoLeftRootModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.LVideoWaterMarkModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.LandscapeHighlightEntranceControlModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.LongVideoHighlightTagModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.NewCoverLeftRootModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoEndingPointPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoHighlightPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.LongVideoFeedPlayerListenerPresenter;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightLinearLayoutManager;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightNameSwitcher;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightSeekBarDrawer;
import com.ss.android.ugc.aweme.longvideoplus.highlights.LandscapeHighlightFragment;
import com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightSeekBarDrawer;
import com.ss.android.ugc.aweme.longvideoplus.highlights.OSeekBarHighlightTitleModule;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.payment.service.PaymentUIService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoPreviewConfig;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LongVideoPlusServiceImpl implements ILongVideoPlusService {
    public static volatile LongVideoPlusServiceImpl LIZIZ;

    public static LongVideoPlusServiceImpl LJJJJJ() {
        if (LIZIZ == null) {
            synchronized (LongVideoPlusServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LongVideoPlusServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final InterfaceC1682180tld LJ() {
        return C1690960tzn.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final InterfaceC816090Vt6 LJJIJL() {
        return new InterfaceC816090Vt6() { // from class: X.0tzr
            @Override // X.InterfaceC816090Vt6
            public final boolean LIZ() {
                Lazy lazy = LongVideoExp.LIZ;
                return LongVideoExp.LIZJ;
            }

            @Override // X.InterfaceC816090Vt6
            public final boolean LIZIZ() {
                return !LongVideoStyleOptExp.LIZIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJIIIIZZ() {
        return new LVideoWaterMarkModule();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QIPresenter LJIILJJIL() {
        return new QGroupPresenter2() { // from class: X.0mQi
            {
                if (((Boolean) LVideoEndingPointQualityExp.LIZ.getValue()).booleanValue()) {
                    add(new FeedLVideoEndingPointPresenter());
                }
                if (((Boolean) LongVideoHighLightIdsExp.LIZ.getValue()).booleanValue()) {
                    add(new FeedLVideoHighlightPresenter());
                }
                add(new LongVideoFeedPlayerListenerPresenter());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Object LJJIII() {
        return new InterfaceC851030XJy() { // from class: X.0XJx
            public JSONObject LIZ;
            public JSONObject LIZIZ;
            public JSONObject LIZJ;

            public final void LIZIZ(Uri uri) {
                if (this.LIZ != null) {
                    return;
                }
                String queryParameter = uri.getQueryParameter("feed_param_extra");
                String str = "";
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (queryParameter.length() == 0) {
                    return;
                }
                try {
                    String queryParameter2 = uri.getQueryParameter("feed_param_extra");
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    JSONObject jSONObject = new JSONObject(queryParameter2);
                    this.LIZ = new JSONObject(queryParameter);
                    String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_EXTRA);
                    if (string == null) {
                        string = "";
                    }
                    this.LIZIZ = new JSONObject(string);
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "log_extra");
                    if (string2 != null) {
                        str = string2;
                    }
                    this.LIZJ = new JSONObject(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.se.lon12", "trinfeparexjsonob", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryInitFeedParamExtraJSONObject error: ");
                    sb.append(e);
                    ALogger.e("DetailHybridExtensionConfig", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC851030XJy
            public final void LIZ(Uri uri, DetailFeedRouter detailFeedRouter) throws JSONException, NumberFormatException {
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String str = "";
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(detailFeedRouter, "detailFeedRouter");
                this.LIZ = null;
                this.LIZIZ = null;
                this.LIZJ = null;
                try {
                    String queryParameter = uri.getQueryParameter("lv_auto_open_order_page");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    i = Integer.parseInt(queryParameter);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.se.lon12", "set3ext13wrou1", "java/lang/Exception", ProfileManager.VERSION);
                    i = 0;
                }
                ALogger.d("DetailHybridExtensionConfig", "setupExtensionsWithRouter lvAutoOpenOrderPage by direct: " + i);
                if (i == 0) {
                    LIZIZ(uri);
                    try {
                        JSONObject jSONObject = this.LIZIZ;
                        if (jSONObject != null) {
                            i = JSONObjectProtectorUtils.getInt(jSONObject, "lv_auto_open_order_page");
                        } else {
                            i = 0;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon11.se.lon12", "set3ext13wrou1", "java/lang/Exception", ProfileManager.VERSION);
                        i = 0;
                    }
                    ALogger.d("DetailHybridExtensionConfig", "setupExtensionsWithRouter lvAutoOpenOrderPage by extra: " + i);
                }
                String queryParameter2 = uri.getQueryParameter("log_extra");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                if (queryParameter2.length() == 0) {
                    LIZIZ(uri);
                    JSONObject jSONObject2 = this.LIZJ;
                    if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
                        str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                    queryParameter2 = str;
                }
                if (StringExtKt.isNotNullOrEmpty(queryParameter2)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("mob_extra", new JSONObject(queryParameter2));
                    detailFeedRouter.withParam("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildCeMobInitalData result: ");
                    sb.append(jSONObject3);
                    ALogger.i("DetailHybridExtensionConfig", StringBuilderCache.release(sb));
                }
                detailFeedRouter.withParam("lv_auto_open_order_page", i);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJIL() {
        return LongVideoHighlightsExp.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJJJ() {
        return LongVideoStyleOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Class<? extends QUIModule> LIZ() {
        if (LongVideoHighlightsExp.LIZ()) {
            return LongVideoHighlightTagModule.class;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJIIJ() {
        Lazy lazy = LongVideoDescFix.LIZ;
        return ((Boolean) LongVideoDescFix.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QIPresenter LJIJ() {
        return PaymentUIService.LJIILL().LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJIIZI() {
        return ((Boolean) LongVideoCollectLandingExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJJIZ() {
        return new FeedLVideoTitleTagModule(R.id.p_n_res_0x7f0a6c23);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJJJI() {
        if (LongVideoHighlightsExp.LIZ()) {
            return new LandscapeHighlightEntranceControlModule();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJIJI() {
        if (LongVideoHighlightsExp.LIZ()) {
            return new LongVideoHighlightTagModule(R.id.p_n_res_0x7f0a6c23);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJIIJJI(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        C840603Ab.LIZ(fragment).c.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJIIL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new LVideoFeedCoverDecorationModule(rootView);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Fragment LJJIIJ(LandscapeActivityVM landscapeActivityVM) {
        if (!(landscapeActivityVM instanceof LandscapeActivityVM)) {
            return null;
        }
        LandscapeHighlightFragment landscapeHighlightFragment = new LandscapeHighlightFragment();
        landscapeHighlightFragment.c = landscapeActivityVM;
        return landscapeHighlightFragment;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJJIJIL(int i) {
        if (LongVideoExp.LIZJ) {
            return new FeedAmazingCutTitleModule(i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LIZIZ(Aweme aweme) {
        if (!LJJ(aweme) || C1690960tzn.LIZ.LIZLLL() == 0.0f) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJFF(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        if (!LJJ(aweme) || !C1690960tzn.LIZ.LIZ() || aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || lVideoBriefStruct.containerType != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("LvFeedEpisodeComponent");
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJIILIIL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        if (!C1695730u7U.LJJIIZ(aweme) || aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || lVideoBriefStruct.containerType != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJIIZILJ(String str) {
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        if (str != null && currentPosition >= 0) {
            FeedEnterPageBackContinueService.LIZ = new Pair<>(str, Long.valueOf(currentPosition));
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJIJJLI(Aweme aweme) {
        if (((Boolean) LVideoEndingPointQualityExp.LIZ.getValue()).booleanValue() && C1695730u7U.LJJII(aweme) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJ(Aweme aweme) {
        if (C1695730u7U.LJJIIZ(aweme)) {
            C2389061IXl c2389061IXl = LongVideoPlusFeedStyleExp.LIZ;
            if (((Boolean) LongVideoPlusFeedStyleExp.LIZJ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Object LJJIFFI(Object obj) {
        C2337208z1 c2337208z1 = null;
        if (!LongVideoHighlightsExp.LIZIZ()) {
            return null;
        }
        if (obj instanceof C2337208z1) {
            c2337208z1 = (C2337208z1) obj;
        }
        return new OSeekBarHighlightSeekBarDrawer(c2337208z1);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJJ(CustomizedUISeekBar videoSeekBar) {
        Intrinsics.checkNotNullParameter(videoSeekBar, "videoSeekBar");
        if (LongVideoHighlightsExp.LIZIZ() && (videoSeekBar instanceof CustomizedUISeekBar)) {
            new HighlightSeekBarDrawer(videoSeekBar);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LIZLLL(Aweme aweme) {
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        if (aweme == null) {
            return false;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme) || (selectEpisodeButtonStruct = aweme.selectEpisodeButton) == null || selectEpisodeButtonStruct.buttonType != SelectEpisodeButtonType.LVIDEO_EPISODE.getType() || !((Boolean) LongVideoPlusFeedStyleExp.LIZLLL.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJII(Aweme aweme) {
        if (LJJ(aweme)) {
            if (C1690960tzn.LIZ.LIZIZ()) {
                return true;
            }
            if (C1693080u3D.LIZLLL(aweme) && aweme != null && aweme.selectEpisodeButton != null) {
                return true;
            }
            if (LongVideoLeftBottomAB.LIZ() && C1692520u2J.LIZIZ.LIZLLL(aweme) && LIZLLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final int LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int iLIZIZ = 0;
        if (!((Boolean) PreCreateInitialStartTimeExp.LIZ.getValue()).booleanValue()) {
            return 0;
        }
        if (HighlightPlayHelper.LJFF(aweme, "homepage_hot")) {
            iLIZIZ = HighlightPlayHelper.LIZIZ(0, aweme);
            String aid = aweme.getAid();
            if (aid != null) {
                Set<String> set = HighlightPlayHelper.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aid);
                sb.append('-');
                sb.append("homepage_hot");
                set.add(StringBuilderCache.release(sb));
            }
        }
        C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
        if (c1693260u3V.LJJIFFI(aweme)) {
            return c1693260u3V.LJIIL(iLIZIZ, aweme);
        }
        return iLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJIILL(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        LVideoPreviewConfig lVideoPreviewConfig;
        List<String> urlList;
        List<String> urlList2;
        List<String> urlList3;
        if (aweme != null && aweme.isCopyRightLongVideo() && (lVideoBriefStruct = aweme.lvideoBrief) != null && (lVideoPreviewConfig = lVideoBriefStruct.config) != null) {
            UrlModel urlModel = lVideoPreviewConfig.backgroudCover;
            if (urlModel != null && (urlList3 = urlModel.getUrlList()) != null && (!urlList3.isEmpty())) {
                return true;
            }
            UrlModel urlModel2 = lVideoPreviewConfig.upCover;
            if (urlModel2 != null && (urlList2 = urlModel2.getUrlList()) != null && (!urlList2.isEmpty())) {
                return true;
            }
            UrlModel urlModel3 = lVideoPreviewConfig.downCover;
            if (urlModel3 != null && (urlList = urlModel3.getUrlList()) != null && (!urlList.isEmpty())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Drawable LJIL(FragmentActivity context) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(context, "context");
        DescCommonHelper.LIZ.getClass();
        if (DescCommonHelper.LIZLLL(false) != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        Drawable drawable = context.getDrawable(R.drawable.__res_0x7f084403);
        if (drawable != null) {
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt);
        }
        return drawable;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public void onReportHighlightPlayEvent(String enterFrom, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1690980tzp.LIZ.onHighLightPlayEvent(aweme, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJI(C1025120cfr c1025120cfr, AObjectS181S0100000_44 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (c1025120cfr == null) {
            return;
        }
        C840603Ab.LIZ(c1025120cfr).a.observe(c1025120cfr, observer);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJIIJZLJL(Fragment fragment, boolean z) {
        if (fragment == null) {
            return;
        }
        C840603Ab.LIZ(fragment).b.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJJIIZ(ViewGroup.LayoutParams layoutParams, Object obj) {
        if (!(obj instanceof OSeekbarConfig) || !LongVideoHighlightsExp.LIZIZ()) {
            return null;
        }
        return new OSeekBarHighlightTitleModule(layoutParams, (OSeekbarConfig) obj);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJIJ(FragmentActivity activity, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C788130Up6.LIZ.getClass();
        C0XIM c0xim = (C0XIM) C788130Up6.LJFF(C0XIM.class, activity);
        if (c0xim != null) {
            c0xim.en(new ALambdaS864S0100000_33(function0, (Function0<Unit>) 520));
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Object LJJJJIZL(final CustomizedUISeekBar seekBar, final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LongVideoHighlightsExp.LIZIZ()) {
            return new AbstractC1366260lY5(seekBar, activity) { // from class: X.0lXt
                public final C1366110lXq LIZ;

                @Override // X.AbstractC1366260lY5
                public final void LIZ(Aweme aweme) {
                }

                @Override // X.AbstractC1366260lY5
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.AbstractC1366260lY5
                public final int LIZLLL() {
                    return SeekBarMapperPriority.LONG_VIDEO_HIGHLIGHT.ordinal();
                }

                @Override // X.AbstractC1366260lY5
                public final void LJ() {
                    this.LIZ.LIZIZ = false;
                }

                @Override // X.AbstractC1366260lY5
                public final int LIZJ(float f, MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return LIZIZ(f, event);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [X.0lXq] */
                {
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.LIZ = new AbstractC1366120lXr(seekBar, activity) { // from class: X.0lXq
                        public final C1679780thl LJIIJ;

                        @Override // X.AbstractC1366120lXr
                        public final void LJFF(int i) {
                            MutableLiveData<Integer> mutableLiveData;
                            C1679780thl c1679780thl = this.LJIIJ;
                            if (c1679780thl != null && (mutableLiveData = c1679780thl.e) != null) {
                                mutableLiveData.setValue(Integer.valueOf(i));
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(seekBar);
                            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class);
                            this.LJIIJ = c1679780thl;
                            if (c1679780thl != null) {
                                MutableLiveData<Aweme> mutableLiveData = c1679780thl.a;
                                if (mutableLiveData != null) {
                                    mutableLiveData.observeForever(new C869603Lf(new ALambdaS913S0100000_29(this, 386)));
                                }
                                MutableLiveData<Pair<String, Long>> mutableLiveData2 = c1679780thl.v;
                                if (mutableLiveData2 != null) {
                                    mutableLiveData2.observeForever(new C869603Lf(new ALambdaS913S0100000_29(this, 387)));
                                }
                            }
                            this.LJI = SeekBarTrackingPlayProgressAb.LIZJ;
                        }
                    };
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LIZJ(String eventType, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (LongVideoStyleOptExp.LIZ()) {
            return new NewCoverLeftRootModule(eventType, feedParam);
        }
        if (((Boolean) LongVideoPlusFeedStyleExp.LJFF.getValue()).booleanValue()) {
            return new CoverLeftRootModule(eventType, feedParam);
        }
        return new LVideoLeftRootModule(feedParam);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0lPS, X.0tkU, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final InterfaceC1681470tkU LJIIIZ(final FragmentActivity a, final RecyclerView r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(a, "a");
        if (LongVideoHighlightsExp.LIZIZ()) {
            ?? r2 = new HighlightNameSwitcher(a, r) { // from class: X.0lPS
                public final C1679780thl LJFF;

                @Override // com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightNameSwitcher
                public final void LIZLLL(int i) {
                    MutableLiveData<Integer> mutableLiveData;
                    C1679780thl c1679780thl = this.LJFF;
                    if (c1679780thl != null && (mutableLiveData = c1679780thl.e) != null) {
                        mutableLiveData.setValue(Integer.valueOf(i));
                    }
                }

                public final void LJFF(LifecycleOwner lifeCycleOwner, AObserverS259S0100000_29 observer) {
                    MutableLiveData<Integer> mutableLiveData;
                    Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    C1679780thl c1679780thl = this.LJFF;
                    if (c1679780thl != null && (mutableLiveData = c1679780thl.e) != null) {
                        mutableLiveData.observe(lifeCycleOwner, observer);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    MutableLiveData<Pair<String, Long>> mutableLiveData;
                    super(r);
                    Intrinsics.checkNotNullParameter(r, "recyclerView");
                    Intrinsics.checkNotNullParameter(a, "a");
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r, new View.OnTouchListener() { // from class: X.0lPU
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return true;
                        }
                    });
                    Context context = r.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    r.setLayoutManager(new HighlightLinearLayoutManager(context));
                    r.setAdapter(new C1362770lSS(this));
                    C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(a).get(C1679780thl.class);
                    this.LJFF = c1679780thl;
                    if (c1679780thl != null && (mutableLiveData = c1679780thl.v) != null) {
                        mutableLiveData.observeForever(new C03JL(new ALambdaS913S0100000_29(this, 385)));
                    }
                }
            };
            r2.LJFF(a, new AObserverS259S0100000_29(r2, 103));
            return r2;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJIILLIIL(Aweme aweme, C1025120cfr c1025120cfr) {
        Video video;
        boolean z;
        Boolean value;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return false;
        }
        if (video.getDuration() >= ((Number) LongVideoPlusFeedStyleExp.LJIIJ.getValue()).longValue() * 1000) {
            z = true;
        } else {
            z = false;
        }
        if (C1690960tzn.LIZ.LIZIZ()) {
            if (!z || (value = C840603Ab.LIZ(c1025120cfr).a.getValue()) == null || !value.booleanValue()) {
                return false;
            }
            return true;
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final Map LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        return C1690980tzp.LIZ(fragmentActivity, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJIJIIJI(Aweme aweme, AbstractC20793016Ib event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C1695730u7U.LJJIIZ(aweme)) {
            return;
        }
        event.appendExtraParams(LJIJJ(null, aweme, str));
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final QUIModule LJJJJI(boolean z, FeedParam feedParam, View view, View view2) {
        return new FeedMLVideoMidAdsBottomGroupModule(z, feedParam, view, view2);
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final InterfaceC1366170lXw LJJIJIIJIL(final OSeekBar seekBar, final FragmentActivity activity, final OSeekbarBean oSeekbarBean, final C2337208z1 c2337208z1) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!LongVideoHighlightsExp.LIZIZ()) {
            return null;
        }
        if (!(c2337208z1 instanceof C2337208z1)) {
            c2337208z1 = null;
        }
        return new AbstractC1366120lXr(seekBar, activity, oSeekbarBean, c2337208z1) { // from class: X.0lXp
            public final C2337208z1 LJIIJ;

            @Override // X.AbstractC1366120lXr
            public final int LIZJ() {
                Integer numValueOf = Integer.valueOf((int) this.LJIIIIZZ);
                if (numValueOf.intValue() > 0) {
                    return numValueOf.intValue();
                }
                return super.LIZJ();
            }

            @Override // X.AbstractC1366120lXr
            public final void LJFF(int i) {
                NextLiveData<Integer> nextLiveData;
                C2337208z1 c2337208z12 = this.LJIIJ;
                if (c2337208z12 != null && (nextLiveData = c2337208z12.c) != null) {
                    nextLiveData.setValue(Integer.valueOf(i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Aweme aweme;
                List<EpisodeHighlight> list;
                MutableLiveData<Pair<String, Long>> mutableLiveData;
                super(seekBar);
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LJIIJ = c2337208z1;
                Integer numValueOf = null;
                if (oSeekbarBean != null) {
                    aweme = oSeekbarBean.LJFF;
                } else {
                    aweme = null;
                }
                this.LJII = aweme;
                this.LJIIIIZZ = oSeekbarBean != null ? RangesKt___RangesKt.coerceAtLeast(oSeekbarBean.LIZ, 0L) : 0L;
                if (oSeekbarBean != null) {
                    list = oSeekbarBean.LIZJ;
                    numValueOf = Integer.valueOf((int) oSeekbarBean.LIZ);
                } else {
                    list = null;
                }
                LJ(numValueOf, list);
                if (c2337208z1 != null && (mutableLiveData = c2337208z1.n) != null) {
                    mutableLiveData.observeForever(new C03JK(new ALambdaS913S0100000_29(this, 384)));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final boolean LJJJIL(Aweme aweme, Map mobExtra, QContext qContext, VideoItemParams videoItemParams, Boolean bool) {
        String str;
        int i;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        C0XIK.LIZ(qContext.activity()).WP(aweme, C1695730u7U.LJIJJ(aweme));
        CharSequence charSequenceLIZ = C850490XHw.LIZ(qContext.context(), aweme, false);
        SelectEpisodeButtonStruct selectEpisodeButtonStruct = aweme.selectEpisodeButton;
        if (selectEpisodeButtonStruct == null || (str = selectEpisodeButtonStruct.albumId) == null) {
            str = "";
        }
        String strLJIJJ = C1695730u7U.LJIJJ(aweme);
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null) {
            i = (int) lVideoBriefStruct.cursor;
        } else {
            i = 0;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        EpisodePanelEnterParams episodePanelEnterParams = new EpisodePanelEnterParams(charSequenceLIZ, str, strLJIJJ, i, false, mobExtra, zBooleanValue, 16);
        if (!(videoItemParams instanceof VideoItemParams) || videoItemParams == null) {
            return false;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = videoItemParams.mOnInternalEventListener;
        if (interfaceC2238708j8 != null) {
            C1299680joh c1299680joh = new C1299680joh(episodePanelEnterParams, videoItemParams);
            c1299680joh.LJIIL = "click";
            interfaceC2238708j8.onInternalEvent(c1299680joh);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService
    public final void LJJIJLIJ(FragmentActivity activity, Aweme aweme, String str, String str2, int i, String str3, String str4, String str5, Fragment fragment, Map<String, String> map) {
        String str6;
        String str7;
        String str8;
        String str9 = str3;
        String str10 = str4;
        String str11 = str5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        VideoPlayFinishEvent videoPlayFinishEvent = new VideoPlayFinishEvent();
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        videoPlayFinishEvent.LIZJ = str6;
        videoPlayFinishEvent.LJJLIIIIJ = str2;
        videoPlayFinishEvent.LJJJJJL(i, aweme);
        if (C1695730u7U.LJJII(aweme) > 0) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayFinishEvent.LJ("is_endingpoint", str7, c8398039t);
        if (str9 == null) {
            str8 = "";
        } else {
            str8 = str9;
        }
        videoPlayFinishEvent.LJ("enter_method", str8, c8398039t);
        if (str9 == null) {
            str9 = "";
        }
        videoPlayFinishEvent.LJ("entrance", str9, c8398039t);
        if (str10 == null) {
            str10 = "";
        }
        videoPlayFinishEvent.LJ("search_params", str10, c8398039t);
        if (str11 == null) {
            str11 = "";
        }
        videoPlayFinishEvent.LJ("dcm", str11, c8398039t);
        ILongVideoPlusService.LIZ.getClass();
        videoPlayFinishEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, str));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                videoPlayFinishEvent.LIZLLL(entry.getKey(), entry.getValue());
            }
        }
        if (fragment != null) {
            C2377209Db c2377209DbLIZ = C840603Ab.LIZ(fragment);
            videoPlayFinishEvent.LIZLLL("is_highlight_info", String.valueOf(c2377209DbLIZ.d));
            videoPlayFinishEvent.LIZLLL("is_cover", String.valueOf(c2377209DbLIZ.e));
        }
        videoPlayFinishEvent.post();
    }
}
