package kotlin.jvm.internal;

import X.AnonymousClass0841;
import X.AnonymousClass1385;
import X.AnonymousClass1416;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C018F;
import X.C03W1;
import X.C0CYR;
import X.C1007530cDU;
import X.C105Y;
import X.C1240950iHy;
import X.C13F5;
import X.C13K8;
import X.C13NO;
import X.C13Q3;
import X.C13SR;
import X.C13SZ;
import X.C13WO;
import X.C141Q;
import X.C141T;
import X.C142W;
import X.C146D;
import X.C14AO;
import X.C14D7;
import X.C14M9;
import X.C14MU;
import X.C1510205ov;
import X.C1683850toK;
import X.C1893990zHG;
import X.C1903680zWt;
import X.C19948512ue;
import X.C1ADF;
import X.C1ADH;
import X.C200035138k;
import X.C20033313Jw;
import X.C20054513Sa;
import X.C20054713Sc;
import X.C20065113Wc;
import X.C20108113fI;
import X.C20138913kG;
import X.C20166313og;
import X.C20180313qw;
import X.C20193613t5;
import X.C202550147d;
import X.C202557147k;
import X.C207707169m;
import X.C207714169t;
import X.C2203401B5j;
import X.C535900KtF;
import X.C547260LRp;
import X.C709802j7;
import X.InterfaceC19892912lg;
import X.InterfaceC200055139e;
import X.InterfaceC20148213ll;
import X.InterfaceC20188313sE;
import X.InterfaceC893803Un;
import X.RunnableC2124308Du;
import Y.ACallableS397S0100000_10;
import Y.AFunctionS472S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.clientai.SimpleFeatureQuery;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.scoreboard.RegionId;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutCardDataManager;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutInnerCacheManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.CardListResponse;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.watson.assist.utils.DebugLog;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYFireWorksComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedNormalEggComponent;
import com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.LoadMoreStatus;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECPlayerPoolManager;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflinePlayedCheckManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedInteractPositionExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.feature.producer.memory.JavaMemoryLevelSignal;
import com.ss.android.ugc.aweme.ml.utils.MLHourlyFeatureUtils;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.net.IESNetDepend;
import com.ss.android.ugc.aweme.network.NetworkConfigBuilder;
import com.ss.android.ugc.aweme.network.OptimizeConfig;
import com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance;
import com.ss.android.ugc.aweme.player.ab.PlayerDelaySettingResponse;
import com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.rank.impl.recommend.AwemeRankSimpleModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.simkit.impl.bitrateselector.FilterKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LvVideoAwemeLoader;
import com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer;
import com.ss.android.ugc.aweme.xiaoyi.DonationInfoStore;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.DaspSignalConfig;
import com.ss.ugc.aweme.HangoutCard;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.HangoutCommonLynxCard;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AFLambdaS398S0000000_40 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(138);
    public final int $t;

    public static AFLambdaS398S0000000_40 get$arr$(int i) {
        AFLambdaS398S0000000_40 aFLambdaS398S0000000_40 = (AFLambdaS398S0000000_40) arr$.get(i);
        if (aFLambdaS398S0000000_40 != null) {
            return aFLambdaS398S0000000_40;
        }
        arr$.compareAndSet(i, null, new AFLambdaS398S0000000_40(i));
        return (AFLambdaS398S0000000_40) arr$.get(i);
    }

    public static final Object invoke$122(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return obj;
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
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS398S0000000_40(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        LvVideoAwemeLoader.LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlayerDelaySettingResponse.LIZ.getClass();
        PlayerDelaySettingResponse.LIZIZ("disable for next", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlaySessionV3 it = (PlaySessionV3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20065113Wc it = (C20065113Wc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20065113Wc it = (C20065113Wc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AwemeRankSimpleModel(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String urlKey;
        C13NO c13no = (C13NO) obj;
        if (c13no != null) {
            urlKey = c13no.getUrlKey();
        } else {
            urlKey = null;
        }
        return String.valueOf(urlKey);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String urlKey;
        C13NO c13no = (C13NO) obj;
        if (c13no != null) {
            urlKey = c13no.getUrlKey();
        } else {
            urlKey = null;
        }
        return String.valueOf(urlKey);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Lazy lazy = PlayerBmfSrExp.LIZ;
        PlayerBmfSrExp.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        DonationCenterForServer donationCenterForServer = DonationCenterForServer.LIZ;
        DonationCenterForServer.LJIIIIZZ = TimeManager.INSTANCE.getCurrentTime();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        FeatureType feature = (FeatureType) obj;
        Intrinsics.checkNotNullParameter(feature, "feature");
        return Integer.valueOf(DonationInfoStore.LIZLLL(feature));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        FeatureType feature = (FeatureType) obj;
        Intrinsics.checkNotNullParameter(feature, "feature");
        return Integer.valueOf(DonationInfoStore.LIZLLL(feature));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        FeatureType it = (FeatureType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        FeatureType it = (FeatureType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("appendData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C14D7.b.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C13WO.LIZIZ("preloadData", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlayPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlayStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onRenderFirstFrame();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = DetailPagePanelC2FeedInteractPositionExp.LIZ;
        return DuxTextView.TextSpec.T1S;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = DetailPagePanelC2FeedInteractPositionExp.LIZ;
        return DuxTextView.TextSpec.T1S;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = DetailPagePanelC2FeedInteractPositionExp.LIZ;
        return DuxTextView.TextSpec.T1S;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
        FollowAidPreloadPlayDataMgr.LIZLLL("data_update");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        SkylightUnreadResp unreadResp = (SkylightUnreadResp) obj;
        Intrinsics.checkNotNullParameter(unreadResp, "unreadResp");
        return new C141T(SkyLightReq.HighValueUnreadApi, unreadResp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C142W liveFeedResponse = (C142W) obj;
        Intrinsics.checkNotNullParameter(liveFeedResponse, "liveFeedResponse");
        return new C141T(SkyLightReq.LiveFeedApi, liveFeedResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C142W liveFeedResponse = (C142W) obj;
        Intrinsics.checkNotNullParameter(liveFeedResponse, "liveFeedResponse");
        return new C141T(SkyLightReq.LiveFeedApi, liveFeedResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        SkylightUnreadResp unreadResp = (SkylightUnreadResp) obj;
        Intrinsics.checkNotNullParameter(unreadResp, "unreadResp");
        return new C141T(SkyLightReq.UnreadApi, unreadResp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C1683850toK clientExperiments = (C1683850toK) obj;
        Intrinsics.checkNotNullParameter(clientExperiments, "$this$clientExperiments");
        boolean z = C018F.LIZ;
        clientExperiments.LIZ = C018F.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C1683850toK clientExperiments = (C1683850toK) obj;
        Intrinsics.checkNotNullParameter(clientExperiments, "$this$clientExperiments");
        boolean z = C018F.LIZ;
        clientExperiments.LIZ = C018F.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C1683850toK clientExperiments = (C1683850toK) obj;
        Intrinsics.checkNotNullParameter(clientExperiments, "$this$clientExperiments");
        boolean z = C018F.LIZ;
        clientExperiments.LIZ = C018F.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20138913kG it = (C20138913kG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C105Y.LIZ(HangoutFeedHistoryManager.LIZ, "put history success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C200035138k.LIZ.LJIILJJIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MLHourlyFeatureUtils.LIZIZ.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C547260LRp it = (C547260LRp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1007530cDU.LIZ = null;
        C1007530cDU.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC20148213ll it = (InterfaceC20148213ll) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C105Y.LIZ(HangoutFeedHistoryManager.LIZ, "put history error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlayerDelaySettingResponse.LIZ.getClass();
        PlayerDelaySettingResponse.LIZIZ("reset before delay", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlayerDelaySettingResponse.LIZ.getClass();
        PlayerDelaySettingResponse.LIZIZ("success", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlayerDelaySettingResponse.LIZ.getClass();
        PlayerDelaySettingResponse.LIZIZ("reset before delay", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlayerDelaySettingResponse.LIZ.getClass();
        PlayerDelaySettingResponse.LIZIZ("success", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DebugLog.LIZLLL("FeedPlayerController", " load more callback  ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PthreadTimer pthreadTimer = DaspSampleSignal.LJII;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            DaspSampleSignal.LJII = null;
        } else {
            Lazy<DaspSignalConfig> lazy = DaspSampleSignal.LJ;
            AnonymousClass1385.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20108113fI.LIZ("PlayControl", AFLambdaS338S0000000_40.get$arr$(767));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlaySessionV3 session = (PlaySessionV3) obj;
        Intrinsics.checkNotNullParameter(session, "session");
        C20108113fI.LIZ("MultipleSessionRecycler", new ALambdaS870S0100000_39(session, 523));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        PlaySessionV3 it = (PlaySessionV3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJFF.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after allowGroup: ");
        sb.append(FilterKt.LIZIZ(it));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source: ");
        sb.append(FilterKt.LIZIZ(it));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after forbiddenGears: ");
        sb.append(FilterKt.LIZIZ(it));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after allowGears: ");
        sb.append(FilterKt.LIZIZ(it));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C13NO it = (C13NO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after forbiddenGroup: ");
        sb.append(FilterKt.LIZIZ(it));
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Map monitorShow = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorShow, "$this$monitorShow");
        monitorShow.put("show_method", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        InterfaceC200055139e it = (InterfaceC200055139e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC200055139e.W1.getClass();
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getFirst() == RegionId.B) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C146D provider = (C146D) obj;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (CommonAdUtilsKt.LJIIIIZZ(provider.getAweme())) {
            return new Feed2025CNYFireWorksComponent(provider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (FeedSocialDiggCommentModule.LIZJ()) {
            return DuxTextView.TextSpec.T2;
        }
        return DuxTextView.TextSpec.P3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        QModel it = (QModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (FeedSocialDiggCommentModule.LIZJ()) {
            return DuxTextView.TextSpec.T2;
        }
        return DuxTextView.TextSpec.P3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C20180313qw c20180313qw = (C20180313qw) obj;
        ECPlayerPoolManager eCPlayerPoolManager = ECPlayerPoolManager.LIZ;
        Intrinsics.checkNotNull(c20180313qw);
        eCPlayerPoolManager.getClass();
        return Boolean.valueOf(c20180313qw.LIZ.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            ((InterfaceC19892912lg) OfflineModeFeedInsertManager.LIZ.getValue()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        AnonymousClass1416 anonymousClass1416 = (AnonymousClass1416) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(anonymousClass1416.LIZ);
        sb.append(", ");
        sb.append(anonymousClass1416.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Float fValueOf;
        C14AO c14ao = (C14AO) obj;
        if (c14ao != null) {
            fValueOf = Float.valueOf(c14ao.LJ);
        } else {
            fValueOf = null;
        }
        return String.valueOf(fValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Float fValueOf;
        C14AO c14ao = (C14AO) obj;
        if (c14ao != null) {
            fValueOf = Float.valueOf(c14ao.LJIIJ);
        } else {
            fValueOf = null;
        }
        return String.valueOf(fValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        SkylightUnreadResp skylightUnreadResp = new SkylightUnreadResp(true, 0L, 0L, null, null, -1, false);
        skylightUnreadResp.h = throwable;
        return skylightUnreadResp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C141Q.LIZLLL.getClass();
        ALogger.e(C141Q.LJ, "fetch live live ob ", it);
        EnsureManager.ensureNotReachHere(it, "follow skylight fetch live data failed.");
        return new C142W(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HangoutFeedHistoryManager hangoutFeedHistoryManager = HangoutFeedHistoryManager.LIZ;
        return HangoutFeedHistoryManager.LIZJ("homepage_hangout_placeholder_preload", true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        SkylightUnreadResp skylightUnreadResp = new SkylightUnreadResp(true, 0L, 0L, null, null, -1, false);
        skylightUnreadResp.h = throwable;
        return skylightUnreadResp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 24) {
            FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
            FeedSmartVolumeManagerV2.LJJIFFI = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        C202550147d c202550147d = (C202550147d) obj;
        Intrinsics.checkNotNullParameter(c202550147d, "<this>");
        String strLJ = AnonymousClass1477.a.LJ();
        if (strLJ == null) {
            strLJ = null;
        }
        c202550147d.LIZJ = strLJ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String roomId;
        C202557147k c202557147k = (C202557147k) obj;
        Intrinsics.checkNotNullParameter(c202557147k, "<this>");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            roomId = anonymousClass1478.getRoomId();
        } else {
            roomId = null;
        }
        c202557147k.LIZJ = roomId;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        LoadMoreStatus status = (LoadMoreStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == LoadMoreStatus.LoadingMore) {
            C2203401B5j.LJIIL(6, "loadmore", null, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        RefreshStatus it = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == RefreshStatus.RefreshSuccess) {
            C1007530cDU.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        OptimizeConfig optimizeConfiger = (OptimizeConfig) obj;
        Intrinsics.checkNotNullParameter(optimizeConfiger, "$this$optimizeConfiger");
        AFLambdaS306S0000000_10 aFLambdaS306S0000000_10 = AFLambdaS306S0000000_10.get$arr$(234);
        optimizeConfiger.getClass();
        Intrinsics.checkNotNullParameter(aFLambdaS306S0000000_10, "<set-?>");
        optimizeConfiger.LIZ = aFLambdaS306S0000000_10;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendResult success: ");
        sb.append(msg);
        C535900KtF.LJ("AwemeAuthSilentActivity", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendResult success: ");
        sb.append(msg);
        C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        if (fFloatValue == -2.0f) {
            BrightnessEnhance.LIZLLL = null;
        }
        BrightnessEnhance.LIZJ = fFloatValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        SimpleFeatureQuery it = (SimpleFeatureQuery) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getBusinessName());
        sb.append('.');
        sb.append(it.getFeatureName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        boolean z;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (HangoutUtilsKt.LJIIIZ(aweme)) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113876);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Aweme aweme;
        HangoutClientExtra hangoutClientExtra;
        C14MU event = (C14MU) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 0 && (aweme = event.LIZ) != null && (hangoutClientExtra = aweme.getHangoutClientExtra()) != null && 6 == hangoutClientExtra.LJI()) {
            C1893990zHG.LIZ(event.LIZIZ, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$129(kotlin.jvm.internal.AFLambdaS398S0000000_40 r0, java.lang.Object r1) {
        /*
            X.13NO r1 = (X.C13NO) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate
            if (r0 == 0) goto L1c
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r1 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r1
            com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel r0 = r1.getPlayAddr()
            if (r0 == 0) goto L33
            int r0 = r0.getHeight()
        L17:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.BitRate
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.feed.model.BitRate r1 = (com.ss.android.ugc.aweme.feed.model.BitRate) r1
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.getPlayAddr()
            if (r0 == 0) goto L33
            java.lang.Integer r0 = r0.getHeight()
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            goto L17
        L33:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS398S0000000_40.invoke$129(kotlin.jvm.internal.AFLambdaS398S0000000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        RefreshStatus status = (RefreshStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == RefreshStatus.RefreshSuccess) {
            HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
            if (!(new C1ADH(RequestType.REFRESH) instanceof C1ADF) && HangoutInnerCacheManager.LIZ().isEmpty()) {
                HangoutInnerCacheManager.LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$130(kotlin.jvm.internal.AFLambdaS398S0000000_40 r0, java.lang.Object r1) {
        /*
            X.13NO r1 = (X.C13NO) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate
            if (r0 == 0) goto L1c
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r1 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r1
            com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel r0 = r1.getPlayAddr()
            if (r0 == 0) goto L33
            int r0 = r0.getWidth()
        L17:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.BitRate
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.feed.model.BitRate r1 = (com.ss.android.ugc.aweme.feed.model.BitRate) r1
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r1.getPlayAddr()
            if (r0 == 0) goto L33
            java.lang.Integer r0 = r0.getWidth()
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            goto L17
        L33:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS398S0000000_40.invoke$130(kotlin.jvm.internal.AFLambdaS398S0000000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        List<CommerceConfigData> commerceConfigDataList;
        ItemLikeEggData itemLikeEggData;
        C146D provider = (C146D) obj;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        Map<String, Float> map = CommonAdUtilsKt.LIZ;
        if (aweme == null || (commerceConfigDataList = aweme.getCommerceConfigDataList()) == null) {
            return null;
        }
        for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
            if (commerceConfigData.getType() == 1 && (itemLikeEggData = commerceConfigData.getItemLikeEggData()) != null && itemLikeEggData.subType == 2) {
                return new FeedCNYFireWorksComponent(provider);
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        List<CommerceConfigData> commerceConfigDataList;
        C146D provider = (C146D) obj;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        Map<String, Float> map = CommonAdUtilsKt.LIZ;
        if (aweme == null || (commerceConfigDataList = aweme.getCommerceConfigDataList()) == null) {
            return null;
        }
        Iterator<T> it = commerceConfigDataList.iterator();
        while (it.hasNext()) {
            if (((CommerceConfigData) it.next()).getType() == 22) {
                return new FeedNormalEggComponent(provider);
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer num = (Integer) obj;
        int iLIZLLL = OfflineKevaUtils.LIZLLL();
        if (num == null || iLIZLLL != num.intValue()) {
            InterfaceC20188313sE interfaceC20188313sELIZ = OfflineModeCacheVideoManager.LIZ();
            Intrinsics.checkNotNull(num);
            interfaceC20188313sELIZ.LIZJ(num.intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("cache_count", num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!Intrinsics.areEqual(Boolean.valueOf(C20166313og.LIZ()), bool)) {
            InterfaceC20188313sE interfaceC20188313sELIZ = OfflineModeCacheVideoManager.LIZ();
            Intrinsics.checkNotNull(bool);
            bool.booleanValue();
            interfaceC20188313sELIZ.LJJIII();
            C20166313og.LIZIZ(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer num = (Integer) obj;
        int iLIZLLL = OfflineKevaUtils.LIZLLL();
        if (num == null || iLIZLLL != num.intValue()) {
            InterfaceC20188313sE interfaceC20188313sELIZ = OfflineModeCacheVideoManager.LIZ();
            Intrinsics.checkNotNull(num);
            interfaceC20188313sELIZ.LIZJ(num.intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("cache_count", num.intValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!Intrinsics.areEqual(Boolean.valueOf(C20166313og.LIZ()), bool)) {
            InterfaceC20188313sE interfaceC20188313sELIZ = OfflineModeCacheVideoManager.LIZ();
            Intrinsics.checkNotNull(bool);
            bool.booleanValue();
            interfaceC20188313sELIZ.LJJIII();
            C20166313og.LIZIZ(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        AnonymousClass0841 anonymousClass0841 = (AnonymousClass0841) obj;
        if (anonymousClass0841 != null && anonymousClass0841.LIZ() == 0) {
            Lazy lazy = OfflinePlayedCheckManager.LIZIZ;
            ((Set) lazy.getValue()).clear();
            Lazy lazy2 = OfflineKevaUtils.LIZ;
            Set<String> set = (Set) lazy.getValue();
            Intrinsics.checkNotNullParameter(set, "set");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeStringSet("played_aids", set);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        KeyEvent keyEvent = (KeyEvent) obj;
        if (keyEvent != null && keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 25 || keyEvent.getKeyCode() == 24)) {
            FeedVolumeMocHelper.LJFF.onNext(Integer.valueOf(keyEvent.getKeyCode()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Boolean lowPower = (Boolean) obj;
        Intrinsics.checkNotNullParameter(lowPower, "lowPower");
        boolean zBooleanValue = lowPower.booleanValue();
        boolean z = false;
        if (zBooleanValue) {
            FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
            C13K8 feedSmartVolumeLowPower = PlayerSettingCenter.getFeedSmartVolumeLowPower();
            if (feedSmartVolumeLowPower.LIZIZ() && feedSmartVolumeLowPower.LJI() == 1 && FeedSmartVolumeManagerV2.LIZLLL() == 0 && FeedSmartVolumeManagerV2.LJJI != 1) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HangoutFeedHistoryManager hangoutFeedHistoryManager = HangoutFeedHistoryManager.LIZ;
        String json = GsonProtectorUtils.toJson((Gson) HangoutFeedHistoryManager.LIZIZ.getValue(), new HangoutFeedHistoryManager.DiskData((CopyOnWriteArrayList) HangoutFeedHistoryManager.LJFF.getValue()));
        if (json == null) {
            json = "";
        }
        HangoutUtilsKt.LIZ().storeStringJustDisk("hangout_feed_history", json);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        View view;
        DuxCheckBox duxCheckBox;
        Boolean bool = (Boolean) obj;
        DuxBasicPanel duxBasicPanel = ListenAwemeAlarm.LIZIZ;
        if (duxBasicPanel != null && (view = duxBasicPanel.getView()) != null && (duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dhq)) != null) {
            Intrinsics.checkNotNull(bool);
            duxCheckBox.setChecked(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        String string;
        Object obj2;
        Map<String, Object> map = ((C0CYR) obj).LIZIZ;
        if (map == null || (obj2 = map.get("level")) == null || (string = obj2.toString()) == null) {
            string = "DEFAULT";
        }
        if (!Intrinsics.areEqual(JavaMemoryLevelSignal.LIZJ, string)) {
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(JavaMemoryLevelSignal.LIZJ, "pre_level");
            c19948512ue.LJIIJJI(string, "current_level");
            MLCommonService.Companion.getClass();
            C03W1.LIZ.onNotifyCommonEvent("java_memory_change", c19948512ue);
            JavaMemoryLevelSignal.LIZJ = string;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        JsonElement jsonElement;
        Integer curIndex;
        String request = (String) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        JsonElement jsonElement2 = GsonProtectorUtils.parse(new JsonParser(), request);
        if ((jsonElement2 instanceof JsonObject) && (jsonElement = ((JsonObject) jsonElement2).get("function_name")) != null && Intrinsics.areEqual(jsonElement.getAsString(), "getRecentAwemeList")) {
            RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
            C13F5 c13f5 = AwemeAdRankPitayaService.LJIIJ;
            if (c13f5 != null) {
                curIndex = c13f5.getCurIndex();
            } else {
                curIndex = null;
            }
            String string = recentFeedRecorderService.LJIJ(0, curIndex).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        Integer num = (Integer) obj;
        if (OfflineModeCacheVideoManager.LIZ().LJJII() && num != null) {
            if (num.intValue() == 2 && OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 3) {
                OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                OfflineModeCacheVideoManager.LIZ().LJFF(false, false);
            } else if (num != null) {
                if (num.intValue() == 1) {
                    OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                    OfflineModeCacheVideoManager.LIZ().LJJ();
                } else if (num.intValue() == 3) {
                    OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                    OfflineModeCacheVideoManager.LIZ().LJFF(true, false);
                } else if (num.intValue() == 4 && OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 3) {
                    OfflineModeCacheVideoManager.LIZ().LJIJJLI(false);
                    OfflineModeCacheVideoManager.LIZ().LIZLLL(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        int iIntValue;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV2 = FeedSmartVolumeManagerV2.LIZ;
        FeedSmartVolumeManagerV2.LJJI = 1;
        FeedSmartVolumeManagerV2.LJJIFFI = false;
        FeedSmartVolumeManagerV2 feedSmartVolumeManagerV22 = FeedSmartVolumeManagerV2.LIZ;
        int iLJIIJ = FeedSmartVolumeManagerV2.LJIIJ();
        Lazy lazy = FeedSmartVolumeManagerV2.LJIL;
        if (iLJIIJ > ((Number) lazy.getValue()).intValue()) {
            iIntValue = MathKt__MathJVMKt.roundToInt(iLJIIJ * (1 - PlayerSettingCenter.getFeedSmartVolumeLowPower().LJ()));
        } else {
            Lazy lazy2 = FeedSmartVolumeManagerV2.LJJ;
            int iIntValue2 = ((Number) lazy2.getValue()).intValue() + 1;
            if (iLJIIJ <= ((Number) lazy.getValue()).intValue() && iIntValue2 <= iLJIIJ) {
                iIntValue = ((Number) lazy2.getValue()).intValue();
            } else {
                iIntValue = iLJIIJ;
            }
        }
        return new Pair(Integer.valueOf(iLJIIJ), Integer.valueOf(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        final Pair p = (Pair) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        int iLIZ = PlayerSettingCenter.getFeedSmartVolumeLowPower().LIZ();
        long jAbs = Math.abs(((Number) p.getSecond()).intValue() - ((Number) p.getFirst()).intValue());
        return Observable.intervalRange(0L, 1 + jAbs, 0L, (iLIZ * 1000) / jAbs, TimeUnit.MILLISECONDS).map(new AFunctionS472S0100000_40(new Function1<Long, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2$adjustVolumeWhenLowPower$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Triple<>(p.getFirst(), Integer.valueOf(p.getFirst().intValue() - ((int) it.longValue())), p.getSecond());
            }
        }, 14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) throws JSONException {
        PoiAnchor<?, ?> poiAnchor;
        Object obj2;
        Comparable comparable;
        PoiBundle poiBundleLJJJJI;
        String btmStandData;
        String predictionMode;
        Map map = (Map) obj;
        WeakReference<PoiAnchor<?, ?>> weakReference = PoiBaseAnchor.B;
        if (weakReference != null && (poiAnchor = weakReference.get()) != null) {
            if (!poiAnchor.j) {
                ALog.d("PoiPreloadManager", "页面被滑走，不执行原子能力");
            } else {
                ALog.d("PoiPreloadManager", "收到smart回调，开始执行原子能力111");
                C20033313Jw c20033313Jw = C20033313Jw.LIZ;
                if (C20033313Jw.LIZ(((C207707169m) poiAnchor.LJJIFFI()).d, ((C207707169m) poiAnchor.LJJIFFI()).e)) {
                    if (map == null || (obj2 = map.get("delay_time")) == null) {
                        obj2 = 0;
                    }
                    JSONObject jSONObject = null;
                    if (!(obj2 instanceof Double) || (comparable = (Double) obj2) == null) {
                        comparable = 0;
                    }
                    double dDoubleValue = ((Double) comparable).doubleValue();
                    int i = C1903680zWt.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smart触发 延迟时间 ");
                    sb.append(dDoubleValue / 1000);
                    sb.append('s');
                    C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
                    if (poiAnchor.G != null) {
                        poiBundleLJJJJI = poiAnchor.G;
                    } else {
                        poiBundleLJJJJI = poiAnchor.LJJJJI();
                    }
                    ViewGroup viewGroup = poiAnchor.a;
                    PoiItemAnchorInfo poiItemAnchorInfoFl1 = ((PoiViewModel) poiAnchor.LJJIFFI()).fl1();
                    if (poiItemAnchorInfoFl1 != null) {
                        btmStandData = poiItemAnchorInfoFl1.getBtmStandData();
                    } else {
                        btmStandData = null;
                    }
                    C20033313Jw.LIZIZ(c20033313Jw, poiBundleLJJJJI, viewGroup, btmStandData);
                    try {
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C20033313Jw.LIZIZ, map);
                        if (jSONObjectAnyToJSONObject != null) {
                            jSONObjectAnyToJSONObject.put("source", "smart");
                            jSONObject = jSONObjectAnyToJSONObject;
                        }
                        predictionMode = String.valueOf(jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.PoiBaseAnchor$Companion$callBack$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        predictionMode = "";
                    }
                    int i2 = C1903680zWt.LIZ;
                    Context context = poiAnchor.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
                    PoiBaseAnchor.A = PoiPreloadManager.LJIIJJI().LIZIZ((Activity) context, poiBundleLJJJJI, predictionMode);
                    C20033313Jw c20033313Jw2 = C20033313Jw.LIZ;
                    C20033313Jw.LIZLLL("life_anchor_detail_preload_smart", ((C207707169m) poiAnchor.LJJIFFI()).d, map);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) throws JSONException {
        PoiAnchorV2<?, ?> poiAnchorV2;
        Object obj2;
        Comparable comparable;
        PoiBundle poiBundleLJJJIL;
        String predictionMode;
        Map map = (Map) obj;
        WeakReference<PoiAnchorV2<?, ?>> weakReference = BaseAnchorV2.y;
        if (weakReference != null && (poiAnchorV2 = weakReference.get()) != null) {
            if (!poiAnchorV2.g) {
                ALog.d("PoiPreloadManagerV2", "页面被滑走，不执行原子能力");
            } else {
                ALog.d("PoiPreloadManagerV2", "收到smart回调，开始执行原子能力22");
                C20033313Jw c20033313Jw = C20033313Jw.LIZ;
                if (C20033313Jw.LIZ(((C207714169t) poiAnchorV2.LJJI()).d, ((C207714169t) poiAnchorV2.LJJI()).e)) {
                    if (map == null || (obj2 = map.get("delay_time")) == null) {
                        obj2 = 0;
                    }
                    String btmStandData = null;
                    if (!(obj2 instanceof Double) || (comparable = (Double) obj2) == null) {
                        comparable = 0;
                    }
                    double dDoubleValue = ((Double) comparable).doubleValue();
                    int i = C1903680zWt.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smart触发 延迟时间 ");
                    sb.append(dDoubleValue / 1000);
                    sb.append('s');
                    C1903680zWt.LIZLLL(StringBuilderCache.release(sb));
                    if (poiAnchorV2.D != null) {
                        poiBundleLJJJIL = poiAnchorV2.D;
                    } else {
                        poiBundleLJJJIL = poiAnchorV2.LJJJIL();
                    }
                    ViewGroup viewGroup = poiAnchorV2.a;
                    PoiItemAnchorInfo poiItemAnchorInfoEl1 = ((PoiViewModelV2) poiAnchorV2.LJJI()).el1();
                    if (poiItemAnchorInfoEl1 != null) {
                        btmStandData = poiItemAnchorInfoEl1.getBtmStandData();
                    }
                    C20033313Jw.LIZIZ(c20033313Jw, poiBundleLJJJIL, viewGroup, btmStandData);
                    try {
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C20033313Jw.LIZIZ, map);
                        jSONObjectAnyToJSONObject.put("source", "smart");
                        predictionMode = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAnyToJSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.BaseAnchorV2$Companion$callBack$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        predictionMode = "";
                    }
                    Intrinsics.checkNotNull(predictionMode);
                    int i2 = C1903680zWt.LIZ;
                    Context context = poiAnchorV2.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
                    BaseAnchorV2.x = PoiPreloadManager.LJIIJJI().LIZIZ((Activity) context, poiBundleLJJJIL, predictionMode);
                    C20033313Jw c20033313Jw2 = C20033313Jw.LIZ;
                    C20033313Jw.LIZLLL("life_anchor_detail_preload_smart", ((C207714169t) poiAnchorV2.LJJI()).d, map);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        boolean zAreEqual;
        int i;
        C13SZ type = (C13SZ) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        ConnectivityManager connectivityManager = C13SR.LIZ;
        if (connectivityManager == null) {
            zAreEqual = false;
        } else {
            Boolean boolValueOf = C13SR.LJ;
            if (boolValueOf == null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
                if (networkCapabilities != null) {
                    boolValueOf = Boolean.valueOf(networkCapabilities.hasCapability(16));
                } else {
                    boolValueOf = null;
                }
            }
            zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        if (!zAreEqual) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJIIIZ();
            OfflineActiveDownloadManager.LJIIJJI = -1;
        } else {
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            C20054513Sa c20054513Sa = C20054513Sa.LIZIZ;
            if (Intrinsics.areEqual(type, c20054513Sa)) {
                i = 1;
            } else if (Intrinsics.areEqual(type, C20054713Sc.LIZIZ)) {
                i = 0;
            } else {
                i = -1;
            }
            if (i != OfflineActiveDownloadManager.LJIIJJI) {
                if (Intrinsics.areEqual(type, C20054713Sc.LIZIZ)) {
                    OfflineActiveDownloadManager.LJIIJ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 2, 7}));
                    C1240950iHy.LIZIZ.info("OfflineDownloadManager", "wifi连接/流量下载app进后台再恢复");
                    EventBusWrapper.post(new C1510205ov(0));
                    OfflineActiveDownloadManager.LJIIJJI = 0;
                } else if (Intrinsics.areEqual(type, c20054513Sa)) {
                    C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "data连接");
                    OfflineActiveDownloadManager.LJIJJLI(4);
                    EventBusWrapper.post(new C1510205ov(1));
                    OfflineActiveDownloadManager.LJIIJJI = 1;
                } else {
                    OfflineActiveDownloadManager.LJIIIZ();
                    OfflineActiveDownloadManager.LJIIJJI = -1;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) throws JSONException {
        HangoutCard card;
        HangoutCommonLynxCard commonLynxCard;
        String schema;
        String serverData;
        CardListResponse res = (CardListResponse) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        List<Aweme> cardList = res.getCardList();
        ArrayList arrayList = null;
        if (cardList != null) {
            arrayList = new ArrayList();
            for (Object obj2 : cardList) {
                Aweme aweme = (Aweme) obj2;
                HangoutCardStruct hangoutCardStruct = aweme.hangoutCardStruct;
                if (hangoutCardStruct != null && (card = hangoutCardStruct.getCard()) != null && card.getIndex() >= 0) {
                    HangoutCardDataManager hangoutCardDataManager = HangoutCardDataManager.LIZ;
                    C14M9 c14m9 = (C14M9) HangoutCardDataManager.LJ.getValue();
                    if (c14m9 != null && HangoutUtilsKt.LJIIIIZZ(aweme)) {
                        if (c14m9.LJFF) {
                            c14m9.LJFF = false;
                        }
                    }
                    aweme.setRequestId(res.getRequestId());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("template_hangout_lynx_");
                    sb.append(card.getId());
                    aweme.setAid(StringBuilderCache.release(sb));
                    HangoutCardStruct hangoutCardStruct2 = aweme.hangoutCardStruct;
                    if (hangoutCardStruct2 != null && (commonLynxCard = hangoutCardStruct2.getCommonLynxCard()) != null && (schema = commonLynxCard.getSchema()) != null && schema.length() != 0 && (serverData = commonLynxCard.getServerData()) != null && serverData.length() != 0) {
                        String schema2 = commonLynxCard.getSchema();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("server_data", commonLynxCard.getServerData());
                        Schedulers.io().scheduleDirect(new RunnableC2124308Du(schema2, jSONObject));
                    }
                    arrayList.add(obj2);
                }
            }
        }
        return res.copy(arrayList, res.logPb);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.AFLambdaS398S0000000_40 r2, java.lang.Object r3) {
        /*
            kotlin.Triple r3 = (kotlin.Triple) r3
            boolean r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIFFI
            r2 = 0
            if (r0 != 0) goto L88
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2 r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LIZ
            int r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LIZLLL()
            if (r0 != 0) goto L88
            int r1 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJI
            r0 = 1
            if (r1 != r0) goto L88
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 == r0) goto L37
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJIILL(r0)
        L37:
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r3.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 != r0) goto L5c
            r0 = 2
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJI = r0
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII
            if (r0 == 0) goto L57
            r0.dispose()
        L57:
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII = r2
        L59:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5c:
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII
            if (r0 != 0) goto L59
            io.reactivex.subjects.PublishSubject<java.lang.Integer> r1 = com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper.LJFF
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r1.subscribeOn(r0)
            r0 = 66
            kotlin.jvm.internal.AFLambdaS398S0000000_40 r2 = get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS398S0000000_40 r2 = (kotlin.jvm.internal.AFLambdaS398S0000000_40) r2
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 49
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII = r0
            goto L59
        L88:
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2 r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LIZ
            r0 = -1
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJI = r0
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII
            if (r0 == 0) goto L94
            r0.dispose()
        L94:
            com.ss.android.ugc.aweme.feed.volume.FeedSmartVolumeManagerV2.LJJIII = r2
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS398S0000000_40.invoke$67(kotlin.jvm.internal.AFLambdaS398S0000000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS398S0000000_40 aFLambdaS398S0000000_40, Object obj) {
        NetworkConfigBuilder NetworkConfigBuilder = (NetworkConfigBuilder) obj;
        Intrinsics.checkNotNullParameter(NetworkConfigBuilder, "$this$NetworkConfigBuilder");
        NetworkConfigBuilder.LIZJ = new IESNetDepend();
        CronetDepeendAdapter cronetDepeendAdapter = CronetDepeendAdapter.INSTANCE;
        NetworkConfigBuilder.LIZLLL = cronetDepeendAdapter;
        cronetDepeendAdapter.LIZIZ = WsServiceManager.INSTANCE.getWsExperimentService().getTTNetDetectListener();
        if (WeakNetAbility.LIZ() && C709802j7.LIZIZ()) {
            C13Q3 c13q3LIZJ = C13Q3.LIZJ();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            c13q3LIZJ.getClass();
            c13q3LIZJ.LIZ = new WeakReference<>(applicationContext);
            if (c13q3LIZJ.LIZIZ == null) {
                Task.callInBackground(new ACallableS397S0100000_10(c13q3LIZJ, 0));
            }
            cronetDepeendAdapter.LIZ = C13Q3.LIZJ();
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        NetworkConfigBuilder.LJI = appContextManager.getChannel();
        NetworkConfigBuilder.LJFF = appContextManager.getAppName();
        NetworkConfigBuilder.LJ = appContextManager.getAppId();
        NetworkConfigBuilder.LJII = ThreadPoolHelper.getIOExecutor();
        String str = CommonConstants.LIZ;
        AFLambdaS338S0000000_40 aFLambdaS338S0000000_40 = AFLambdaS338S0000000_40.get$arr$(671);
        Intrinsics.checkNotNullParameter(aFLambdaS338S0000000_40, "<set-?>");
        NetworkConfigBuilder.LJIIIIZZ = aFLambdaS338S0000000_40;
        AFLambdaS338S0000000_40 aFLambdaS338S0000000_402 = AFLambdaS338S0000000_40.get$arr$(672);
        Intrinsics.checkNotNullParameter(aFLambdaS338S0000000_402, "<set-?>");
        NetworkConfigBuilder.LJIIJ = aFLambdaS338S0000000_402;
        AFLambdaS338S0000000_40 aFLambdaS338S0000000_403 = AFLambdaS338S0000000_40.get$arr$(673);
        Intrinsics.checkNotNullParameter(aFLambdaS338S0000000_403, "<set-?>");
        NetworkConfigBuilder.LJIIJJI = aFLambdaS338S0000000_403;
        AFLambdaS398S0000000_40 block = get$arr$(89);
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(NetworkConfigBuilder.LJIIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116 A[PHI: r6 r7
      0x0116: PHI (r6v6 android.view.View) = (r6v5 android.view.View), (r6v9 android.view.View) binds: [B:45:0x00a6, B:55:0x00d6] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v5 java.lang.String) binds: [B:45:0x00a6, B:55:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.AFLambdaS398S0000000_40 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS398S0000000_40.invoke$25(kotlin.jvm.internal.AFLambdaS398S0000000_40, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$81(kotlin.jvm.internal.AFLambdaS398S0000000_40 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS398S0000000_40.invoke$81(kotlin.jvm.internal.AFLambdaS398S0000000_40, java.lang.Object):java.lang.Object");
    }
}
