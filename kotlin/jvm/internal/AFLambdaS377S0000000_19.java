package kotlin.jvm.internal;

import X.AbstractC797690VAu;
import X.AbstractC797720VAx;
import X.AnonymousClass0277;
import X.C0USU;
import X.C0UTF;
import X.C0UU0;
import X.C0UUA;
import X.C0UUS;
import X.C0UWP;
import X.C0UYW;
import X.C0V6N;
import X.C0VE7;
import X.C0VGH;
import X.C0VGI;
import X.C0VGK;
import X.C0VJ5;
import X.C0VMW;
import X.C0VPT;
import X.C0VW1;
import X.C0VWC;
import X.C0VWE;
import X.C0W02;
import X.C0W1N;
import X.C0W44;
import X.C1139710feg;
import X.C1241810iJM;
import X.C1325190kTq;
import X.C1620030s9O;
import X.C19452010wl;
import X.C196900ia;
import X.C197347123a;
import X.C19759412Cn;
import X.C1987407jh;
import X.C1EWD;
import X.C20984083v;
import X.C212500l6;
import X.C21629419e5;
import X.C2284211EMe;
import X.C368901Oq;
import X.C399790FfC;
import X.C411590FyE;
import X.C411600FyF;
import X.C413690G3w;
import X.C692702gM;
import X.C776680URz;
import X.C777170UTw;
import X.C777200UTz;
import X.C778190UXu;
import X.C778240UXz;
import X.C779860Ubl;
import X.C780340UcX;
import X.C781050Udg;
import X.C781090Udk;
import X.C781120Udn;
import X.C781400UeF;
import X.C784920Ujv;
import X.C786450UmO;
import X.C786760Umt;
import X.C786770Umu;
import X.C787870Uog;
import X.C790100UsH;
import X.C791910UvC;
import X.C792380Uvx;
import X.C796200V5b;
import X.C797620VAn;
import X.C797630VAo;
import X.C797660VAr;
import X.C799400VHj;
import X.C799900VJh;
import X.C803140VVt;
import X.C803420VWv;
import X.C803430VWw;
import X.C810580VkD;
import X.C815500Vs9;
import X.C817760Vvn;
import X.C820340Vzx;
import X.C821320W3r;
import X.C821330W3s;
import X.C821350W3u;
import X.C947970afQ;
import X.C950330ajE;
import X.HandlerC789710Ure;
import X.InterfaceC784090Uia;
import X.InterfaceC800540VLt;
import X.InterfaceC812920Vnz;
import X.InterfaceC912680ZkV;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.annotation.MonitorTimeCost;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action;
import com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.ProcessableData;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.router.SmartRouter;
import com.bytedance.salamander.endlive.UrgeState;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.lynx.tasm.TemplateBundle;
import com.relax.relaxframework.ModifierValue_Color;
import com.relax.relaxframework.TapEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.LoginPanelDetainManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideKeva;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.CountThenDaysCond;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.UserPopType;
import com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemStyle;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.KeyboardAction;
import com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;
import com.ss.android.ugc.aweme.account.business.ui.TimerStatus;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$startFetchGroupTrust$1;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.account.shared.reader.AccountReader;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.AtmosphereIntensityStyle;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.FeedShopCardViewHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyLifeServiceCommonCardViewHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.PoiMallCardViewHolder;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config.AbstractDualCameraConfigAcquirer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.CarVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.XiGuaVideoViewHolderV2;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchLogImpressionStruct;
import com.ss.android.ugc.aweme.feed.quick.degrade.QUIModuleDegradeProxy;
import com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder;
import com.ss.android.ugc.aweme.flux.core.strategy.business.BasicModeStrategy;
import com.ss.android.ugc.aweme.following.fans.notice.FansToolsNoticeType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper;
import com.ss.android.ugc.aweme.profile.follower.api.ProfileFollowerNoticeMarkReadResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.api.PrivacySettingInfoResponse;
import com.ss.android.ugc.aweme.setting.privacy.browserecord.BrowseRecordSettingManager;
import com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel;
import com.ss.android.ugc.aweme.setting.privacy.profilevisitor.ProfileVisitorSettingManager;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ItemDetail;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.LastLoginTimeLimitDaySettings;
import defpackage.LastLoginTimeLimitMonthSettings;
import defpackage.LastLoginTimeLimitYearSettings;
import io.reactivex.disposables.Disposable;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AFLambdaS377S0000000_19 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(502);
    public final int $t;

    public static AFLambdaS377S0000000_19 get$arr$(int i) {
        AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = (AFLambdaS377S0000000_19) arr$.get(i);
        if (aFLambdaS377S0000000_19 != null) {
            return aFLambdaS377S0000000_19;
        }
        arr$.compareAndSet(i, null, new AFLambdaS377S0000000_19(i));
        return (AFLambdaS377S0000000_19) arr$.get(i);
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
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            case 501:
                return invoke$501(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS377S0000000_19(int i) {
        super(1);
        this.$t = i;
    }

    public final boolean invoke$0(InterfaceC812920Vnz interfaceC812920Vnz) {
        String name = interfaceC812920Vnz.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "this@isAccountParam.javaClass.name");
        return StringsKt__StringsJVMKt.startsWith$default(name, "com.bytedance.sdk.account.ticketguard", false, 2, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return " : ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Runnable) obj).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(obj instanceof MonitorTimeCost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(obj instanceof MonitorTimeCost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(obj instanceof MonitorTimeCost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(obj instanceof PbRequest);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(obj instanceof PbRequest);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Throwable) obj).getMessage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C790100UsH it = (C790100UsH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        UrgeState urgeState = (UrgeState) obj;
        Intrinsics.checkNotNullParameter(urgeState, "urgeState");
        return UrgeState.UrgeStateReward;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPrivacyProtocolComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C796200V5b.LIZ().LIZIZ(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return new C781050Udg(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        return MultiAccountsDataManager.LJFF(uid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        return MultiAccountsDataManager.LJFF(uid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).intValue();
        AccountLog.LIZIZ("fetch vcd fail through third party login");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPrivacyProtocolComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        AbstractC797720VAx it = (AbstractC797720VAx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountEmailInputComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPasswordInputView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPrivacyProtocolComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        AbstractC797690VAu it = (AbstractC797690VAu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        AbstractC797690VAu it = (AbstractC797690VAu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPasswordInputView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        AbstractC797690VAu it = (AbstractC797690VAu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C692702gM it = (C692702gM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZ instanceof DYLoginActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DYLoginActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof DYLoginActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C803430VWw state = (C803430VWw) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C803430VWw.LIZ(state, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797660VAr state = (C797660VAr) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C797660VAr.LIZ(state, 0, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C803430VWw state = (C803430VWw) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C803430VWw.LIZ(state, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797660VAr state = (C797660VAr) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C797660VAr.LIZ(state, 0, true, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, true, null, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, true, null, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountPasswordInputView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountHeaderView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountHeaderView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797660VAr state = (C797660VAr) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C797660VAr.LIZ(state, 0, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797660VAr state = (C797660VAr) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C797660VAr.LIZ(state, 1, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VMW.LIZ("app_cold_launch");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationService.INSTANCE.convertData(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LoginPanelDetainManager.LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LoginPanelDetainManager.LIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UUA setState = (C0UUA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C0UUA(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        return MultiAccountsDataManager.LJFF(uid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VE7 it = (C0VE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C799400VHj.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C799400VHj.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C799400VHj.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new C815500Vs9(p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams param = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        return new FeedShopCardViewHolder(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams param = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        return new FeedShopCardViewHolder(param);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new NearbyLifeServiceCommonCardViewHolder(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new PoiMallCardViewHolder(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C781400UeF t2 = (C781400UeF) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Integer.valueOf(t2.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            num.intValue();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        HashMap params = (HashMap) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.remove("list_item_id");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C781090Udk(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String repoName = (String) obj;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        return new C792380Uvx(repoName);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new XiGuaVideoViewHolderV2(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new CarVideoViewHolder(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new XiGuaVideoViewHolderV2(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        FeedCacheLiveStatusHelper.LIZIZ.onError((Throwable) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((C786450UmO) it.data).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        FeedCacheLiveStatusHelper.LIZIZ.onError((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedTreasureBoxLiveViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        FrescoHelper.bindDrawableResource((RemoteImageView) obj, R.drawable.__res_0x7f08142f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        QUIModule it = (QUIModule) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it instanceof QUIModuleDegradeProxy));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C791910UvC it = (C791910UvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C791910UvC.LIZ(it, null, null, it.LIZIZ, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C791910UvC it = (C791910UvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C791910UvC(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        IMLog.e(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return ((C786450UmO) response.data).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C1EWD.LIZJ(4, "IMLiveStatusViewModel", "fetchUserListStatus_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C1EWD.LIZJ(4, "IMLiveStatusViewModel", "startHeartbeatTask_error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return ((C786450UmO) response.data).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C1EWD.LIZJ(3, "VSLogger", "report success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C1EWD.LIZ("VSLogger", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LIZ = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LIZIZ = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LIZJ = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LIZLLL = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LJ = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LJI = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C787870Uog.LJFF = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DaspPlayerListeners.LIZ(DaspPlayerListeners.PlayerDemandListener.DemandType.Default, ((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Long.valueOf(ModifierValue_Color.White.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        return Long.valueOf(ModifierValue_Color.Black.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return ((C786450UmO) response.data).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Disposable safeOperator = (Disposable) obj;
        Intrinsics.checkNotNullParameter(safeOperator, "$this$safeOperator");
        safeOperator.dispose();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return ((C786450UmO) response.data).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable ignore = (Throwable) obj;
        Intrinsics.checkNotNullParameter(ignore, "ignore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Intrinsics.checkNotNullParameter((Throwable) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ad0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ItemDetail item = (ItemDetail) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vag);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "onClear when exit activity.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "load finished.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "release.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "action list is null.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "use context cache.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "create context.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "not recycle error component";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = "slice release.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv error = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        error.LIZIZ = "error to use empty action handler.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            th.getMessage();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(aFLambdaS377S0000000_19.invoke$0((InterfaceC812920Vnz) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ALog.e("PlayletRankWidget42Action", "createRecordCardView failed.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flushDeviceInfo fail ");
        sb.append(((Throwable) obj).getMessage());
        C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String errorMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to load Bg webp, error: ");
        sb.append(errorMsg);
        C197347123a.LIZLLL("CloudAnimationLoadingView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String errorMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to load progress webp, error: ");
        sb.append(errorMsg);
        C197347123a.LIZLLL("CloudAnimationLoadingView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String str = (String) obj;
        if (!TextUtils.equals(C1241810iJM.LIZIZ, str)) {
            C1241810iJM.LIZIZ = str;
            C1241810iJM.LIZ(null, str, null, 5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UYW setState = (C0UYW) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UYW.LIZ(setState, null, null, false, false, true, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("classroom_page_monitor", new JSONObject(it), "com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomBaseActivity", "com.bytedance.ies.ugc.classroom_host_impl.ui.base.ClassroomBaseActivity$monitorUICreateError$1", "invoke", "(Ljava/util/HashMap;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getSecond() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getSecond() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C799900VJh it = (C799900VJh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C799900VJh.LIZ(it, Float.valueOf(0.5f), null, null, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn state = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C797620VAn.LIZ(state, false, PrivacyDialogShowScene.LOGIN_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable th = (Throwable) obj;
        EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
        Intrinsics.checkNotNull(th);
        AccountLog.LIZLLL("EBusinessMultiAccountsManagerActivity", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.LOGIN_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGH it = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGH.LIZ(it, null, false, 0, KeyboardAction.HIDE, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGI it = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGI.LIZ(it, false, null, false, KeyboardAction.HIDE, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797630VAo state = (C797630VAo) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        String errorMsg = state.LIZ;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new C797630VAo(errorMsg, 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797630VAo state = (C797630VAo) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        String errorMsg = state.LIZ;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new C797630VAo(errorMsg, 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGH it = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGH.LIZ(it, null, false, 0, KeyboardAction.SHOW, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.LOGIN_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGH it = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGH.LIZ(it, null, false, 0, KeyboardAction.SHOW, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGI it = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGI.LIZ(it, false, null, false, KeyboardAction.SHOW, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0V6N it = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0V6N.LIZ(it, 0L, false, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0V6N state = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0V6N.LIZ(state, 60L, true, TimerStatus.START, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.SHOW, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0V6N it = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0V6N.LIZ(it, 0L, false, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0V6N state = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0V6N.LIZ(state, 60L, true, TimerStatus.START, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.SHOW, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGK.LIZ(state, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.SHOW, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK it = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0VGK.LIZ(it, null, false, OverseasKeyboardAction.HIDE, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGI state = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGI.LIZ(state, false, "", false, null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.LOGIN_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.LOGIN_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.SMS_CODE_SEND_BUTTON, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0V6N it = (C0V6N) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0V6N.LIZ(it, 0L, false, TimerStatus.FINISHED, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGH state = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGH.LIZ(state, "", false, 0, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGK state = (C0VGK) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGK.LIZ(state, "", false, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGI state = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGI.LIZ(state, !state.LIZ, null, false, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VGI state = (C0VGI) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C0VGI.LIZ(state, false, "", false, null, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C799900VJh state = (C799900VJh) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        return C799900VJh.LIZ(state, null, null, null, null, null, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VE7 it = (C0VE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HandlerC789710Ure<C0VE7> handlerC789710Ure = AccountReader.LIZIZ;
        Intrinsics.checkNotNull(handlerC789710Ure);
        handlerC789710Ure.LJI(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isExpired());
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isExpired());
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryFeedDetailComponent", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryFeedDetailComponent", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryFeedDetailComponent", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryPublishManager", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryPublishManager", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        ALog.e("StoryPublishManager", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UTF it = (C0UTF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ.getValue(), AbstractDualCameraConfigAcquirer.DualCameraConfigType.DragViewStateConfig.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UTF it = (C0UTF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ.getValue(), AbstractDualCameraConfigAcquirer.DualCameraConfigType.DualCameraParamConfig.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (HadesEmojiResManager.LJ((String) it.getValue()).length() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZ.isAwemeFromDongCheDi());
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZ.isAwemeFromXiGua());
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(LiveFeedTypeConfigKt.LIZIZ(it.LIZ, it.getEventType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room roomLIZ = AwemeUtilsKt.LIZ(it.LIZ);
        if (roomLIZ != null && roomLIZ.isMergeVSRoom()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room roomLIZ = AwemeUtilsKt.LIZ(it);
        if (roomLIZ != null && roomLIZ.isMergeVSRoom()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$332(kotlin.jvm.internal.AFLambdaS377S0000000_19 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r2 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r0)
            if (r2 == 0) goto L1d
            boolean r0 = r2.liveTypeVsLive
            r1 = 1
            if (r1 == r0) goto L18
            boolean r0 = r2.liveTypeVsPremiere
            if (r1 != r0) goto L1d
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1d:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS377S0000000_19.invoke$332(kotlin.jvm.internal.AFLambdaS377S0000000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C810580VkD c810580VkD = (C810580VkD) obj;
        AwemeService.LJIJI().LIZJ(c810580VkD.LIZIZ, c810580VkD.LIZ);
        EventBusWrapper.post(new C21629419e5(13, c810580VkD.LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C810580VkD c810580VkD = (C810580VkD) obj;
        AwemeService.LJIJI().LIZJ(c810580VkD.LIZIZ, c810580VkD.LIZ);
        EventBusWrapper.post(new C21629419e5(13, c810580VkD.LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkGameInstallStatus: ");
        sb.append(((Throwable) obj).getMessage());
        C1EWD.LIZJ(4, "ExtendAreaWidget_", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C791910UvC it = (C791910UvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C791910UvC.LIZ(it, null, SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C791910UvC it = (C791910UvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C791910UvC.LIZ(it, null, null, SetsKt__SetsKt.emptySet(), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C791910UvC it = (C791910UvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C791910UvC.LIZ(it, null, null, SetsKt__SetsKt.emptySet(), 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> list = BasicModeStrategy.LIZ;
        return Boolean.valueOf(BasicModeStrategy.LIZ.contains(it.getKey()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        FansToolsNoticeType it = (FansToolsNoticeType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != FansToolsNoticeType.NoNotice) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C781120Udn setRecordUserState = (C781120Udn) obj;
        Intrinsics.checkNotNullParameter(setRecordUserState, "$this$setRecordUserState");
        return C781120Udn.LIZ(setRecordUserState, true, null, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        InterfaceC912680ZkV it = (InterfaceC912680ZkV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String simpleName = it.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("FeedTaskCardCallback", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("IconFrame", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click OK e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("BigRedPacketDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click close e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZIZ("BigRedPacketDialog", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Npth.addTag("incentive_task_page", "true");
        } else {
            Npth.addTag("incentive_task_page", "false");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C778240UXz setState = (C778240UXz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<C413690G3w> data = setState.b;
        Intrinsics.checkNotNullParameter(data, "data");
        return new C778240UXz(false, data);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C777200UTz setState = (C777200UTz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        setState.getClass();
        return new C777200UTz(bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UU0 setState = (C0UU0) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        setState.getClass();
        return new C0UU0(bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C777170UTw setState = (C777170UTw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        setState.getClass();
        return new C777170UTw(bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0UUS setState = (C0UUS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C0UUS(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchIMLiveRoomInfo failed ");
        sb.append((Throwable) obj);
        C1EWD.LIZJ(6, "IMLiveStatusViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getEventType(), "record_inspire_detail"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((Header) obj).getName(), "x-tt-logid"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("PredictManager", "Test View Count preCreate Task Run", null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        return Boolean.valueOf(events.contains(C786760Umt.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        return Boolean.valueOf(events.contains(C786770Umu.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:///");
        sb.append(R.drawable.icon);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:///");
        sb.append(R.drawable.__res_0x7f081358);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        C947970afQ.LIZ.getClass();
        return 352321535L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        C947970afQ.LIZ.getClass();
        return 4294967295L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        C947970afQ.LIZ.getClass();
        return 2164260863L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).longValue();
        C947970afQ.LIZ.getClass();
        return 4293634085L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C776680URz it = (C776680URz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf((int) (it.LIZIZ - it.LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C776680URz param = (C776680URz) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        return Integer.valueOf((param.LIZ - ((int) param.LIZJ)) + param.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart, interval exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("CoverSpeechRecognizer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart, interval exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("LinkSpeechRecognizer", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0USU setState = (C0USU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C0USU(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GoldBoosterDowngradeImpl.LIZ().startPolarisIgnoreTeenMode(C196900ia.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZJ("WeChatTaskPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click e:");
        sb.append((Throwable) obj);
        C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("polling data=");
        sb.append((C368901Oq) obj);
        C779860Ubl.LIZJ("DyliteVideoTaskProgressReporter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String errorMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPendantData failed, errorMsg = ");
        sb.append(errorMsg);
        C779860Ubl.LIZIZ("PlayletInnerAdComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribe EnterBackground error:");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("WatchVideoTaskComponent", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZ = "Live_Slice";
        log.LIZIZ = "url is onError.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZ = "Live_Slice";
        log.LIZIZ = "url is success.";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init From Local PB Error ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C1620030s9O.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = LastLoginTimeLimitYearSettings.LIZ;
        int iIntValue = ((Number) LastLoginTimeLimitYearSettings.LIZ.getValue()).intValue();
        Lazy lazy2 = LastLoginTimeLimitMonthSettings.LIZ;
        int iIntValue2 = ((Number) LastLoginTimeLimitMonthSettings.LIZ.getValue()).intValue();
        Lazy lazy3 = LastLoginTimeLimitDaySettings.LIZ;
        return Boolean.valueOf(!it.loginTimeIsSomeTimeAgo(iIntValue, iIntValue2, ((Number) LastLoginTimeLimitDaySettings.LIZ.getValue()).intValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        PhoneLoginMethod phoneLoginMethod;
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof PhoneLoginMethod) && (phoneLoginMethod = (PhoneLoginMethod) it) != null) {
            Map<String, PhoneNumberUtil.PhoneNumber> map = LoginMethodManager.LIZLLL;
            if (((ConcurrentHashMap) map).containsKey(phoneLoginMethod.getUid())) {
                phoneLoginMethod.updatePhoneNumber((PhoneNumberUtil.PhoneNumber) ((ConcurrentHashMap) map).get(phoneLoginMethod.getUid()));
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C799900VJh it = (C799900VJh) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C799900VJh.LIZ(it, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String schema = (String) obj;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", schema));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(31));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        List data = (List) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((!data.isEmpty()) && C212500l6.LIZ > 0) {
            FetchIntegratedLoginDataTask.a.getClass();
            FetchIntegratedLoginDataTask.d = BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FetchIntegratedLoginDataTask$startFetchGroupTrust$1(data, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String strLJIIIIZZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null) {
            strLJIIIIZZ = c0vj5.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        SmartRouter.buildRoute(currentActivity, strLJIIIIZZ).open();
        Disposable disposable = LoginShowThemeHelperV2.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String aid;
        SearchLogImpressionStruct searchLogImpressionStruct;
        String str;
        MixStruct mixInfo;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1) {
            z = true;
        }
        if (z) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null && (str = mixInfo2.mixId) != null) {
                return str;
            }
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (searchLogImpressionStruct = searchExtraStruct.getSearchLogImpressionStruct()) != null) {
                return searchLogImpressionStruct.getSearchResultId();
            }
        } else if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 130 && FeedShopCardStructKt.LIZ(it.LIZ.getFeedShopCardStruct()) == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$287(kotlin.jvm.internal.AFLambdaS377S0000000_19 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r3 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LIZ
            int r1 = r0.getAwemeType()
            r0 = 130(0x82, float:1.82E-43)
            if (r1 != r0) goto L30
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LIZ
            com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct r0 = r0.getFeedShopCardStruct()
            int r0 = com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt.LIZ(r0)
            r2 = 1
            if (r0 == r2) goto L2b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LIZ
            com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct r0 = r0.getFeedShopCardStruct()
            int r1 = com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStructKt.LIZ(r0)
            r0 = 2
            if (r1 != r0) goto L30
        L2b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L30:
            r2 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS377S0000000_19.invoke$287(kotlin.jvm.internal.AFLambdaS377S0000000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        PoiMallCardStruct poiMallCardStruct;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.LIZ.getAwemeType() == 123 && (poiMallCardStruct = it.LIZ.getPoiMallCardStruct()) != null && poiMallCardStruct.getStyle() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String aid;
        SearchLogImpressionStruct searchLogImpressionStruct;
        String str;
        MixStruct mixInfo;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1) {
            z = true;
        }
        if (z) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null && (str = mixInfo2.mixId) != null) {
                return str;
            }
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (searchLogImpressionStruct = searchExtraStruct.getSearchLogImpressionStruct()) != null) {
                return searchLogImpressionStruct.getSearchResultId();
            }
        } else if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String aid;
        SearchLogImpressionStruct searchLogImpressionStruct;
        String str;
        MixStruct mixInfo;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1) {
            z = true;
        }
        if (z) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null && (str = mixInfo2.mixId) != null) {
                return str;
            }
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (searchLogImpressionStruct = searchExtraStruct.getSearchLogImpressionStruct()) != null) {
                return searchLogImpressionStruct.getSearchResultId();
            }
        } else if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String aid;
        SearchLogImpressionStruct searchLogImpressionStruct;
        String str;
        MixStruct mixInfo;
        Aweme aweme = (Aweme) obj;
        boolean z = false;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1) {
            z = true;
        }
        if (z) {
            MixStruct mixInfo2 = aweme.getMixInfo();
            if (mixInfo2 != null && (str = mixInfo2.mixId) != null) {
                return str;
            }
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (searchLogImpressionStruct = searchExtraStruct.getSearchLogImpressionStruct()) != null) {
                return searchLogImpressionStruct.getSearchResultId();
            }
        } else if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextLIZ = C817760Vvn.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getAppContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextLIZ, C817760Vvn.LJFF(R.string.__res_0x7f112af5), null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success:");
        sb.append(c1139710feg.LIZIZ());
        sb.append(',');
        sb.append(c1139710feg.LIZJ());
        ALog.e("FeedTaskCardCallback", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (((C780340UcX) it.getFirst()).LIZ.length() != 0 || ((C780340UcX) it.getFirst()).LIZIZ != 0 || ((C780340UcX) it.getFirst()).LIZLLL) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, it, C19452010wl.LIZIZ.LJFF().LJIIIZ().LIZJ(), null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ((Number) obj).intValue();
        Iterator<InterfaceC784090Uia> it = DaspPlayerListeners.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC784090Uia next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        DaspPlayerListeners.PlayerDemandListener.DemandType type = DaspPlayerListeners.PlayerDemandListener.DemandType.Default;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<DaspPlayerListeners.PlayerDemandListener> it = DaspPlayerListeners.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DaspPlayerListeners.PlayerDemandListener next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(type, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = FollowerNoticeHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchFollowerNotice onFailed ");
        sb.append(it.getMessage());
        ALog.i("FollowerNotice", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = FollowerNoticeHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markFollowerNoticeRead request failed ");
        sb.append(it.getMessage());
        ALog.i("FollowerNotice", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Exception exc;
        Exception exc2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CrashlyticsWrapper.log(it.getMessage());
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = it instanceof Exception;
        if (z) {
            exc = (Exception) it;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) it;
        } else {
            exc2 = null;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_block_result", 0, null);
        c821320W3r.LJ = iLJJIIZI;
        c821320W3r.LJFF = strLJJIJ;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = th instanceof Exception;
        Exception exc2 = null;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 0, "agree_video_store_view");
        c821320W3r.LIZLLL = BrowseRecordSettingManager.LIZLLL();
        c821320W3r.LJ = iLJJIIZI;
        c821320W3r.LJFF = strLJJIJ;
        privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$461(kotlin.jvm.internal.AFLambdaS377S0000000_19 r2, java.lang.Object r3) {
        /*
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.ref.WeakReference<X.0Vzy> r0 = com.ss.android.ugc.aweme.setting.privacy.onekeyguard.PrivacyOneKeyGuardModel.LIZJ
            if (r0 == 0) goto L11
            java.lang.Object r0 = r0.get()
            X.0Vzy r0 = (X.InterfaceC820350Vzy) r0
            if (r0 == 0) goto L11
            r0.onComplete()
        L11:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r3 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r3
            int r1 = r3.getErrorCode()
            r0 = 3008036(0x2de624, float:4.215156E-39)
            if (r1 != r0) goto L30
            java.lang.String r0 = r3.getErrorMsg()
            com.bytedance.dux.toast.DuxToast.showText(r2, r0)
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            r0 = 2131848125(0x7f116bbd, float:1.9329747E38)
            com.bytedance.dux.toast.DuxToast.showText(r2, r0)
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS377S0000000_19.invoke$461(kotlin.jvm.internal.AFLambdaS377S0000000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = th instanceof Exception;
        Exception exc2 = null;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 0, "profile_visitor_permission");
        c821320W3r.LIZLLL = ProfileVisitorSettingManager.LIZJ().getInt("profile_visitor_permission", 0);
        c821320W3r.LJ = iLJJIIZI;
        c821320W3r.LJFF = strLJJIJ;
        privacyPermissionService.LJJIFFI(new C821330W3s(c821320W3r));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Exception exc;
        Exception exc2;
        Throwable th = (Throwable) obj;
        CrashlyticsWrapper.log(th.getMessage());
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = th instanceof Exception;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        } else {
            exc2 = null;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_block_result", 0, null);
        c821320W3r.LJFF = strLJJIJ;
        c821320W3r.LJ = iLJJIIZI;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", "sslocal://webcast_redirect?entry=guild_setting"));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(16));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0UaR, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ?? r2 = new Object() { // from class: X.0UaR

            @SerializedName("gift_id")
            public long LIZ;

            @SerializedName("event_type")
            public int LIZIZ;

            public final void LIZ(int i) {
                this.LIZIZ = i;
            }

            public final void LIZIZ(long j) {
                this.LIZ = j;
            }
        };
        r2.LIZIZ(((Number) it.getSecond()).longValue());
        boolean zBooleanValue = ((Boolean) it.getFirst()).booleanValue();
        int i = 1;
        if (!zBooleanValue) {
            if (!zBooleanValue) {
                i = 2;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        r2.LIZ(i);
        return r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", "snssdk1128://aweme/detail/6976104833983974664"));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        List<C2284211EMe> res = (List) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        ArrayList arrayList = new ArrayList();
        for (C2284211EMe c2284211EMe : res) {
            if (c2284211EMe != null && c2284211EMe.LJIIZILJ()) {
                arrayList.add(c2284211EMe);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdate failed, error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("PlayletGoldCoinWidget42Action", StringBuilderCache.release(sb));
        Disposable disposable = PlayletGoldCoinWidget42Action.g;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletGoldCoinWidget42Action.g = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdate failed, error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("PlayletRankWidget42Action", StringBuilderCache.release(sb));
        PlayletRankWidget42Action.f.getClass();
        int i = 1;
        if (PlayletRankWidget42Action.k == 1) {
            i = 2;
        }
        PlayletRankWidget42Action.k = i;
        Disposable disposable = PlayletRankWidget42Action.h;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletRankWidget42Action.h = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadRequest failed, error: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("PlayletRankWidget42Action", StringBuilderCache.release(sb));
        Disposable disposable = PlayletRankWidget42Action.g;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletRankWidget42Action.g = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String str;
        C1987407jh c1987407jh = (C1987407jh) obj;
        String str2 = null;
        if (c1987407jh != null) {
            str = c1987407jh.LIZ;
            str2 = c1987407jh.LIZIZ;
        } else {
            str = null;
        }
        final String strLIZ = AnonymousClass0277.LIZ(str, str2);
        if (strLIZ != null) {
            try {
                ForestLoader.LJII(ForestLoader.INSTANCE, strLIZ, false, UUID.randomUUID().toString(), PreloadType.LYNX, "preload_task_by_usage", null, false, new ForestPostProcessor<TemplateBundle>(strLIZ) { // from class: X.0plm
                    public final String LIZ;

                    {
                        super(true);
                        this.LIZ = strLIZ;
                    }

                    @Override // com.bytedance.forest.postprocessor.ForestPostProcessor
                    public final ProcessedData<TemplateBundle> onProcess(ProcessableData data) throws Throwable {
                        String str3 = "TemplateBundleProcessor";
                        Intrinsics.checkNotNullParameter(data, "data");
                        InputStream inputStream = (InputStream) data.LJII.getValue();
                        Throwable th = null;
                        try {
                            ResourceFrom resourceFrom = data.LJ;
                            if (resourceFrom == ResourceFrom.MEMORY || resourceFrom == null) {
                                resourceFrom = data.LJFF;
                            }
                            if (resourceFrom == ResourceFrom.GECKO) {
                                try {
                                    LogUtils logUtils = LogUtils.INSTANCE;
                                    logUtils.getClass();
                                    LogUtils.LJFF("TemplateBundleProcessor", "TemplateBundleProcessor onProcess", false, null, "", null);
                                    byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                                    int length = (bytes.length * 3) / 2;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("size: ");
                                    sb.append(length);
                                    String strRelease = StringBuilderCache.release(sb);
                                    logUtils.getClass();
                                    str3 = "TemplateBundleProcessor";
                                    LogUtils.LJFF(str3, strRelease, false, null, "", null);
                                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("TemplateBundleProcessor size: ");
                                    sb2.append(length);
                                    hybridLogger.i("UrlUsageTracker", StringBuilderCache.release(sb2), null, null);
                                    TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bytes);
                                    String str4 = this.LIZ;
                                    if (str4 != null && str4.length() != 0) {
                                        templateBundleFromTemplate.postJsCacheGenerationTask(this.LIZ, false);
                                    }
                                    throw new Throwable("Only preload with out callback data");
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.ie.bul.for2.TemplateBundleProcessorWithoutCallback", "opr", "java/lang/Throwable", ProfileManager.VERSION);
                                    LogUtils.INSTANCE.getClass();
                                    LogUtils.LIZJ(str3, "error occurs when read data", th2, true, null, "", null);
                                    throw th2;
                                }
                            }
                            throw new Throwable("preload resource not from gecko");
                        } catch (Throwable th3) {
                            try {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.bul.for2.TemplateBundleProcessorWithoutCallback", "opr", "java/lang/Throwable", ProfileManager.VERSION);
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            try {
                                throw th3;
                            } catch (Throwable th5) {
                                th = th5;
                                th = th3;
                                CloseableKt.closeFinally(inputStream, th);
                                throw th;
                            }
                        }
                    }
                }, 1409);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann1.opt.UsageLynxOptimize$startCodeCachePreloadTasks$1$preloadTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ForestLoader preloadWithProcessor without callback error:");
                sb.append(e.getMessage());
                hybridLogger.i("UrlUsageTracker", StringBuilderCache.release(sb), null, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Pair pair = (Pair) obj;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" showActivityBg ");
        sb.append(zBooleanValue);
        sb.append(" atmosphereIntensityStyle ");
        sb.append(iIntValue);
        CrashlyticsWrapper.log("NearbyC2BackgroundComponent", StringBuilderCache.release(sb));
        if (zBooleanValue && iIntValue == AtmosphereIntensityStyle.STRONG_ATMOSPHERE.getValue()) {
            C0UWP badgeStyleAbility = EzHomePage.INSTANCE.getBadgeStyleAbility();
            if (badgeStyleAbility != null) {
                badgeStyleAbility.YW(true);
            }
        } else {
            C0UWP badgeStyleAbility2 = EzHomePage.INSTANCE.getBadgeStyleAbility();
            if (badgeStyleAbility2 != null) {
                badgeStyleAbility2.YW(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C803420VWv it = (C803420VWv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Integer numValueOf2 = Integer.valueOf(iRoundToInt);
        AccountOtherLoginSectionItemStyle style = it.LIZ;
        boolean z = it.LIZIZ;
        it.getClass();
        Intrinsics.checkNotNullParameter(style, "style");
        return new C803420VWv(style, z, false, numValueOf, numValueOf2, R.drawable.__res_0x7f08074a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Keva keva = C0VWC.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileAddLoginGuideKeva, convert is ");
        Keva keva2 = C0VWC.LIZ;
        int i = 0;
        sb.append(keva2.getBoolean("mine_tab_login_guide_convert_v2", false));
        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
        if (!keva2.getBoolean("mine_tab_login_guide_convert_v2", false)) {
            AccountLog.LIZJ("AccountLoginGuidePlatformization", "ProfileAddLoginGuideKeva, convert start");
            int i2 = keva2.getInt("key_guide_show", 0);
            int i3 = keva2.getInt("key_history_guide_show", 0);
            long j = keva2.getLong("key_last_time", 0L);
            it.LJIIJ(i2);
            if (i2 > 0) {
                i = 1;
            }
            it.LJIILIIL(i);
            it.LJIIIZ(i3);
            it.LJIIL(j);
            keva2.storeBoolean("mine_tab_login_guide_convert_v2", true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) throws JSONException {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0VPT c0vpt = new C0VPT(it.getUid(), it.getSecUid(), it.getUserAvatarUrl(), it.getUsername());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", c0vpt.LIZ);
            jSONObject.put("secUid", c0vpt.LIZIZ);
            jSONObject.put("avatarUrl", c0vpt.LIZJ);
            jSONObject.put("showName", c0vpt.LIZLLL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.mo.his4", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        AccountLog.LIZJ("FetchThemeConfigTask", "fetch theme data success");
        C411590FyE c411590FyELIZ = ((C411600FyF) obj).LIZ();
        if (c411590FyELIZ != null) {
            Lazy lazy = LoginShowThemeHelperV2.LIZ;
            LoginShowThemeHelperV2.LIZJ = c411590FyELIZ;
            Lazy lazy2 = LoginShowThemeHelperV2.LIZ;
            ((Keva) lazy2.getValue()).storeInt("key_fetch_theme_day", DateUtils.LIZIZ(System.currentTimeMillis()));
            ((Keva) lazy2.getValue()).storeString("key_theme_cache", GsonProtectorUtils.toJson(new Gson(), c411590FyELIZ));
        }
        FetchThemeConfigTask.b = true;
        Iterator it = ((ArrayList) FetchThemeConfigTask.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC800540VLt) it.next()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to upload. message: ");
        sb.append(it.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        C821350W3u.LIZ.LIZIZ(2, 1, strRelease);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "response return");
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "coldLaunch");
        eventJsonBuilderNewBuilder.addValuePair("response", strRelease);
        ALog.e("contact_list_upload", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        JSONObject jSONObjectOptJSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C19759412Cn it = (C19759412Cn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = "";
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(FastJSONObject.anyToJSONObject(it.LIZIZ), "data")).optJSONObject("structure");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.tea2.TeamPlayEntranceEffect$handleRefresh$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        List<UserLiveStatus> listLIZIZ;
        CheckUserLiveStatusResponse it = (CheckUserLiveStatusResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap map = new HashMap();
        for (C778190UXu c778190UXu : it.getData()) {
            if (c778190UXu != null && (listLIZIZ = c778190UXu.LIZIZ()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                for (UserLiveStatus userLiveStatus : listLIZIZ) {
                    arrayList.add(new Pair(Long.valueOf(userLiveStatus.LIZLLL()), userLiveStatus));
                }
                if (!arrayList.isEmpty()) {
                    Integer numValueOf = Integer.valueOf((int) c778190UXu.LIZ());
                    Object map2 = map.get(numValueOf);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(numValueOf, map2);
                    }
                    MapsKt__MapsKt.putAll((Map) map2, arrayList);
                }
            }
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ArrayList<C399790FfC> arrayListLIZIZ;
        C399790FfC c399790FfC;
        C1325190kTq c1325190kTqLIZ;
        C20984083v it = (C20984083v) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLIZ = it.LIZ();
        String uid = null;
        if (numLIZ == null || numLIZ.intValue() != 0 || (arrayListLIZIZ = it.LIZIZ()) == null || (c399790FfC = (C399790FfC) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZIZ)) == null || (c1325190kTqLIZ = c399790FfC.LIZ()) == null) {
            return null;
        }
        String strLJIJJ = c1325190kTqLIZ.LJIJJ();
        int iLJIIJ = c1325190kTqLIZ.LJIIJ();
        long jLJIIIZ = c1325190kTqLIZ.LJIIIZ();
        User userLIZ = c1325190kTqLIZ.LIZ();
        if (userLIZ != null) {
            uid = userLIZ.getUid();
        }
        return new C781090Udk(jLJIIIZ, uid, strLJIJJ, iLJIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        Object next;
        int i;
        PrivacyOneKeyGuardModel.ShieldButtonDataResp shieldButtonDataResp = (PrivacyOneKeyGuardModel.ShieldButtonDataResp) obj;
        List<C820340Vzx> listLJJLIIIJLJLI = shieldButtonDataResp.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C820340Vzx) next).LIZ() == 3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        Lazy lazy = PrivacyOneKeyGuardModel.LIZ;
        if (next != null) {
            i = 1;
        } else {
            i = 0;
        }
        C0W1N.LIZIZ.LIZJ(i, "one_key_guard_searched_strangers");
        List<C820340Vzx> listLJJLIIIJLJLI2 = shieldButtonDataResp.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            Iterator<T> it2 = listLJJLIIIJLJLI2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C820340Vzx) next2).LIZ() == 6) {
                    if (next2 != null) {
                        Lazy<MutableLiveData<Integer>> lazy2 = PrivacySettingViewModel.i;
                        C0W02.LIZIZ().setValue(next2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        int i;
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = LoginThemeKevaV2.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountLoginGuidePlatformization,LoginThemeKevaV2 convert is ");
        Lazy lazy2 = LoginThemeKevaV2.LIZ;
        sb.append(((Keva) lazy2.getValue()).getBoolean("coldstart_login_guide_convert_v2", false));
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        if (!((Keva) lazy2.getValue()).getBoolean("coldstart_login_guide_convert_v2", false)) {
            AccountLog.LIZIZ("AccountLoginGuidePlatformization,LoginThemeKevaV2 convert start");
            int i2 = ((Keva) lazy2.getValue()).getInt("key_guide_show_counts", 0);
            int i3 = LoginThemeKevaV2.LIZ().getInt("key_guide_history_show_times", 0);
            int i4 = LoginThemeKevaV2.LIZ().getInt("key_guide_reset_period_times", 0);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("key_guide_reset_period_times", LoginThemeKevaV2.LIZ().getInt("key_guide_reset_period_times", 0));
            eventMapBuilderNewBuilder.appendParam("original_show_times", Keva.getRepo("sp_login_guide_login_guide_1910").getInt("key_dialog_show_counts", 0));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cold_start_login_guide_original_show_times", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2", "com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2", "getOriginalShowTimes", "()I", "0");
            if (LoginThemeKevaV2.LIZ().getInt("key_guide_reset_period_times", 0) > 1) {
                i = 0;
            } else {
                i = Keva.getRepo("sp_login_guide_login_guide_1910").getInt("key_dialog_show_counts", 0);
            }
            it.LJIIJ(i2 + i);
            it.LJIILIIL(i4);
            it.LJIIIZ(i3);
            it.LJIIL(UnitUtils.day2Mill(((Keva) lazy2.getValue()).getInt("key_last_show_dialog_day", 0)) + 72000000);
            ((Keva) lazy2.getValue()).storeBoolean("coldstart_login_guide_convert_v2", true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        int i;
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = LoginAndContactGuideKeva.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountLoginGuidePlatformization,LoginAndContactGuideKeva convert is ");
        sb.append(LoginAndContactGuideKeva.LIZ().getBoolean("find_friend_convert_v2", false));
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        if (!LoginAndContactGuideKeva.LIZ().getBoolean("find_friend_convert_v2", false)) {
            AccountLog.LIZIZ("AccountLoginGuidePlatformization,LoginAndContactGuideKeva convert start");
            int i2 = LoginAndContactGuideKeva.LIZ().getInt("key_dialog_show_counts", 0);
            long jDay2Mill = UnitUtils.day2Mill(LoginAndContactGuideKeva.LIZ().getInt("key_last_show_dialog_day", 0));
            it.LJIIJ(i2);
            if (i2 > 0) {
                i = 1;
            } else {
                i = 0;
            }
            it.LJIILIIL(i);
            it.LJIIIZ(i2);
            it.LJIIL(jDay2Mill);
            it.LJIIJJI(UnitUtils.day2Mill(LoginAndContactGuideKeva.LIZ().getInt("key_last_refuse_day", 0)));
            it.LJIIIIZZ(LoginAndContactGuideKeva.LIZ().getInt("key_refuse_counts", 0));
            LoginAndContactGuideKeva.LIZ().storeBoolean("find_friend_convert_v2", true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        C0VWE it = (C0VWE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AwemeAccountStrategyService.LIZ.getClass();
        String strOptString = C0VW1.LIZ().LIZ("force_login_guide").optString("user_pop_type", "");
        C803140VVt c803140VVt = UserPopType.Companion;
        Intrinsics.checkNotNull(strOptString);
        c803140VVt.getClass();
        if (C803140VVt.LIZ(strOptString) == UserPopType.NEW_USER_POP) {
            CountThenDaysCond countThenDaysCond = new CountThenDaysCond("account_force_login_login_failure");
            CountThenDaysCond countThenDaysCond2 = new CountThenDaysCond("account_force_login_guide_downgrade");
            if (!((Keva) countThenDaysCond.LIZIZ.getValue()).getBoolean("has_convert", false)) {
                ((Keva) countThenDaysCond.LIZIZ.getValue()).storeBoolean("has_convert", true);
                it.LJ().storeInt(it.LJIIIZ, ((Keva) countThenDaysCond.LIZIZ.getValue()).getInt("current_count", 0));
                it.LJ().storeLong(it.LJII, ((Keva) countThenDaysCond.LIZIZ.getValue()).getLong("next_launch_time", 0L));
            }
            if (!((Keva) countThenDaysCond2.LIZIZ.getValue()).getBoolean("has_convert", false)) {
                ((Keva) countThenDaysCond2.LIZIZ.getValue()).storeBoolean("has_convert", true);
                it.LJIIIIZZ(((Keva) countThenDaysCond2.LIZIZ.getValue()).getInt("current_count", 0));
                it.LJIIJJI(((Keva) countThenDaysCond2.LIZIZ.getValue()).getLong("next_launch_time", 0L));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[LOOP:0: B:10:0x0042->B:12:0x0048, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$265(kotlin.jvm.internal.AFLambdaS377S0000000_19 r5, java.lang.Object r6) {
        /*
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            int r3 = com.ss.android.ugc.aweme.utils.DateUtils.LIZIZ(r0)
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZ
            java.lang.Object r1 = r2.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "key_fetch_theme_day"
            r5 = 0
            int r0 = r1.getInt(r0, r5)
            int r3 = r3 - r0
            r0 = 1
            r6 = 0
            if (r3 < r0) goto L58
            com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZJ = r6
            com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZLLL = r6
            java.lang.Object r0 = r2.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            r0.clear()
        L2d:
            r0 = 0
        L2e:
            java.lang.String r1 = "FetchThemeConfigTask"
            if (r0 == 0) goto L52
            java.lang.String r0 = "has load theme data from cache"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r1, r0)
            r5 = 1
        L38:
            com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask.b = r5
            java.util.List<X.0VLt> r0 = com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L42:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r1.next()
            X.0VLt r0 = (X.InterfaceC800540VLt) r0
            r0.LIZ()
            goto L42
        L52:
            java.lang.String r0 = "fetch theme data failed"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r1, r0)
            goto L38
        L58:
            java.lang.Object r2 = r2.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.String r1 = "key_theme_cache"
            java.lang.String r0 = ""
            java.lang.String r2 = r2.getString(r1, r0)
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L75
            r1.<init>()     // Catch: java.lang.Throwable -> L75
            java.lang.Class<X.0FyE> r0 = X.C411590FyE.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L75
            X.0FyE r0 = (X.C411590FyE) r0     // Catch: java.lang.Throwable -> L75
            r6 = r0
            goto L81
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ac.ui.the.log35"
            java.lang.String r0 = "halothefca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L81:
            if (r6 != 0) goto L96
            java.lang.String r1 = "null"
        L85:
            java.lang.String r0 = "fetch cache is "
            java.lang.String r1 = r0.concat(r1)
            java.lang.String r0 = "LoginShowThemeHelperV2"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            if (r6 == 0) goto L2d
            com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2.LIZJ = r6
            r0 = 1
            goto L2e
        L96:
            java.lang.String r1 = "has data"
            goto L85
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS377S0000000_19.invoke$265(kotlin.jvm.internal.AFLambdaS377S0000000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        ArrayList arrayList;
        CheckUserLiveStatusResponse it = (CheckUserLiveStatusResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (C778190UXu c778190UXu : it.getData()) {
            if (c778190UXu != null) {
                List<UserLiveStatus> listLIZIZ = c778190UXu.LIZIZ();
                ArrayList arrayList2 = null;
                if (listLIZIZ != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    for (UserLiveStatus userLiveStatus : listLIZIZ) {
                        arrayList.add(new Pair(Long.valueOf(userLiveStatus.LIZLLL()), userLiveStatus));
                    }
                } else {
                    arrayList = null;
                }
                List<UserLiveStatus> listLIZIZ2 = c778190UXu.LIZIZ();
                if (listLIZIZ2 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                    Iterator<T> it2 = listLIZIZ2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new Pair(Long.valueOf(((UserLiveStatus) it2.next()).LIZLLL()), Long.valueOf(System.currentTimeMillis())));
                    }
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    Integer numValueOf = Integer.valueOf((int) c778190UXu.LIZ());
                    Object map3 = map.get(numValueOf);
                    if (map3 == null) {
                        map3 = new HashMap();
                        map.put(numValueOf, map3);
                    }
                    MapsKt__MapsKt.putAll((Map) map3, arrayList);
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    Integer numValueOf2 = Integer.valueOf((int) c778190UXu.LIZ());
                    Object map4 = map2.get(numValueOf2);
                    if (map4 == null) {
                        map4 = new HashMap();
                        map2.put(numValueOf2, map4);
                    }
                    MapsKt__MapsKt.putAll((Map) map4, arrayList2);
                }
            }
        }
        return new Pair(map, map2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        String uid;
        Integer count;
        Long readTime;
        C0W44 c0w44;
        ProfileNewFollowerNotice newFollowerNotice;
        ProfileNewFollowerNotice newFollowerNotice2;
        ProfileFollowerNoticeMarkReadResponse profileFollowerNoticeMarkReadResponse = (ProfileFollowerNoticeMarkReadResponse) obj;
        ProfileNewFollowerNotice newFollowerNotice3 = null;
        if (profileFollowerNoticeMarkReadResponse != null) {
            uid = profileFollowerNoticeMarkReadResponse.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUser().getUid())) {
            boolean z = FollowerNoticeHelper.LIZ;
            ALog.i("FollowerNotice", "markProfileFollowerNoticeReadAsync onResponse not same uid");
        } else {
            boolean z2 = FollowerNoticeHelper.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markFollowerNoticeRead onResponse count:");
            if (profileFollowerNoticeMarkReadResponse != null && (newFollowerNotice2 = profileFollowerNoticeMarkReadResponse.getNewFollowerNotice()) != null) {
                count = newFollowerNotice2.getCount();
            } else {
                count = null;
            }
            sb.append(count);
            sb.append(" readTime:");
            if (profileFollowerNoticeMarkReadResponse != null && (newFollowerNotice = profileFollowerNoticeMarkReadResponse.getNewFollowerNotice()) != null) {
                readTime = newFollowerNotice.getReadTime();
            } else {
                readTime = null;
            }
            sb.append(readTime);
            ALog.i("FollowerNotice", StringBuilderCache.release(sb));
            if (profileFollowerNoticeMarkReadResponse != null) {
                newFollowerNotice3 = profileFollowerNoticeMarkReadResponse.getNewFollowerNotice();
            }
            FollowerNoticeHelper.LJI(newFollowerNotice3, Integer.valueOf(FollowerNoticeHelper.UpdateCountScene.MARK_READ.getVALUE()));
            WeakReference<C0W44> weakReference = FollowerNoticeHelper.LIZJ;
            if (weakReference != null && (c0w44 = weakReference.get()) != null) {
                c0w44.LIZ(FollowerNoticeHelper.LIZIZ(), FollowerNoticeHelper.LIZJ());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS377S0000000_19 aFLambdaS377S0000000_19, Object obj) {
        PrivacySettingInfoResponse privacySettingInfoResponse = (PrivacySettingInfoResponse) obj;
        PrivacySettingViewModel.u.getValue().setValue(privacySettingInfoResponse.LJJZZI());
        PrivacySettingViewModel.x.getValue().setValue(privacySettingInfoResponse.LJJLIIIJLLLLLLLZ());
        PrivacySettingViewModel.w.getValue().setValue(privacySettingInfoResponse.LJJLJ());
        PrivacySettingViewModel.z.getValue().setValue(privacySettingInfoResponse.LJJLL());
        PrivacySettingViewModel.y.getValue().setValue(privacySettingInfoResponse.LJJLIIJ());
        PrivacySettingViewModel.B.getValue().setValue(privacySettingInfoResponse.LJJLJLI());
        PrivacySettingViewModel.A.getValue().setValue(privacySettingInfoResponse.LJJZ());
        PrivacySettingViewModel.E.getValue().setValue(privacySettingInfoResponse.LJJLIIIJLJLI());
        PrivacyPermissionService.LIZIZ.LJJIFFI(new C821330W3s(new C821320W3r("awe_privacy_settings_block_result", 1, null)));
        return Unit.INSTANCE;
    }
}
