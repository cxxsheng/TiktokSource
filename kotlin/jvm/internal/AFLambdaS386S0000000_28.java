package kotlin.jvm.internal;

import X.C01K7;
import X.C01NW;
import X.C03B7;
import X.C0G0D;
import X.C0I1X;
import X.C1088590eKE;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1298990jna;
import X.C1304150jvu;
import X.C1305550jyA;
import X.C1305620jyH;
import X.C1307790k1m;
import X.C1314160kC3;
import X.C1316930kGW;
import X.C1317590kHa;
import X.C1317780kHt;
import X.C1317790kHu;
import X.C1317800kHv;
import X.C1318080kIN;
import X.C1318090kIO;
import X.C1318280kIh;
import X.C1318310kIk;
import X.C1319580kKn;
import X.C1325030kTa;
import X.C1328360kYx;
import X.C1329350kaY;
import X.C1334710kjC;
import X.C1335300kk9;
import X.C1335950klC;
import X.C1338880kpv;
import X.C1339610kr6;
import X.C1339620kr7;
import X.C1340040krn;
import X.C1340210ks4;
import X.C1340290ksC;
import X.C1340910ktC;
import X.C1340940ktF;
import X.C1344720kzL;
import X.C1349530l76;
import X.C1671020tTd;
import X.C19815712Ye;
import X.C19816012Yh;
import X.C1IMO;
import X.C20690415r1;
import X.C21629519e6;
import X.C2255171D8m;
import X.C428101em;
import X.C693630R2o;
import X.C701690RXo;
import X.C818910Vxe;
import X.C821360W3v;
import X.C853520XTn;
import X.InterfaceC1304000jvf;
import X.InterfaceC1317480kHP;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341060ktR;
import X.InterfaceC1341090ktU;
import X.InterfaceC1403770mWa;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.ui_component.UiState;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserDataManager;
import com.ss.android.ugc.aweme.bizlogic.discover.loginrec.NewAccountRecommendResponse;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellState;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeSettingResp;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.RemindTypeSetting;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.RecommendRoleConfig;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenRecommend;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.FamiliarHomePageUtil;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.feed.api.story.model.FamiliarStoryGuideInfoSettingsResponse;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.familiar.sticker.api.PostPromoteResponse;
import com.ss.android.ugc.aweme.familiar.sticker.api.PromotePublishType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.ui.RawFriendsFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.soloktv.viewmodel.SoloKtvDetailState;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.publish.MemoriesBizKt;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailState;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.playlet.mob.SeriesMobParams;
import com.ss.android.ugc.aweme.profile.model.CollectTabStatus;
import com.ss.android.ugc.aweme.profile.model.StripeStatusState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.social.utils.PrivateEntranceState;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.prop.presenter.StickerPropDetailState;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserLargeCard;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.RecommendTopSpaceUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.discovery.api.AlbumFeedApi;
import com.ss.android.ugc.aweme.teen.discovery.helper.TeenDiscoveryUtilKt;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.model.ChannelListResponse;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.teen.notice.reddot.TeenNoticeCountManager;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.recommendfeed.TeenRecommendPreCacheManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenFeedItemList;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenRecommendPreCacheDataUseC2Settings;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenRecommendPreCacheDataUseSettings;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchGeneralResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.PrivacyInfoStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public class AFLambdaS386S0000000_28 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(216);
    public final int $t;

    public static AFLambdaS386S0000000_28 get$arr$(int i) {
        AFLambdaS386S0000000_28 aFLambdaS386S0000000_28 = (AFLambdaS386S0000000_28) arr$.get(i);
        if (aFLambdaS386S0000000_28 != null) {
            return aFLambdaS386S0000000_28;
        }
        arr$.compareAndSet(i, null, new AFLambdaS386S0000000_28(i));
        return (AFLambdaS386S0000000_28) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS386S0000000_28(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return new SeriesMobParams((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CollectTabStatus initialize = (CollectTabStatus) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        StripeStatusState initialize = (StripeStatusState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ProfileState initialize = (ProfileState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        PrivateEntranceState initialize = (PrivateEntranceState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ((InterfaceC1403770mWa) obj).onDestroyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        AddictionMaskStructList it = (AddictionMaskStructList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        SearchTimeLineResponse it = (SearchTimeLineResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Logger.throwException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        return new SeriesMobParams((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        UiState initialize = (UiState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return initialize;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message != null) {
            ALogger.e("AccessibilityUpload", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("AnchorLinkSettingDialog", "", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1335950klC(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        AfterLoginRecommendUserDataManager afterLoginRecommendUserDataManager = AfterLoginRecommendUserDataManager.LIZ;
        AfterLoginRecommendUserDataManager.LIZJ.set(false);
        AfterLoginRecommendUserDataManager.LIZJ(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1088590eKE it = (C1088590eKE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1340790kt0 it = (InterfaceC1340790kt0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Intrinsics.checkNotNullParameter((C1340910ktC) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b89);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF AwemeCollectComponentStrategy = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(AwemeCollectComponentStrategy, "$this$AwemeCollectComponentStrategy");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        FrescoHelper.bindDrawableResource((RemoteImageView) obj, R.drawable.__res_0x7f084c24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1341060ktR awemeCollectClient = (InterfaceC1341060ktR) obj;
        Intrinsics.checkNotNullParameter(awemeCollectClient, "$this$awemeCollectClient");
        awemeCollectClient.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1304000jvf it = (InterfaceC1304000jvf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = StatusBarUtil.getStatusBarHeight();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        TeenModeSettingResp it = (TeenModeSettingResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventBusWrapper.postSticky(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.width = -2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.width = -2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        TeenHomePageFragment.x = ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = C853520XTn.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = C853520XTn.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = C853520XTn.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("AnchorLinkSettingDialog", "", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1335950klC(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1335950klC(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1334710kjC it = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ChallengeDetail it = (ChallengeDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getChallengeSafe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        OrderSideBarCellState initialize = (OrderSideBarCellState) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return new OrderSideBarCellState(false, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("InteractPluginWidget", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318090kIO it = (C1318090kIO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318090kIO it = (C1318090kIO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318080kIN it = (C1318080kIN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318090kIO it = (C1318090kIO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318310kIk it = (C1318310kIk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1318280kIh(3, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        final C1318310kIk it = (C1318310kIk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final int i = it.LIZ;
        return new InterfaceC1317480kHP(i, it) { // from class: X.0kIi
            public final int LIZ;
            public final C1318310kIk LIZIZ;

            @Override // X.InterfaceC1317480kHP
            public final RemindEvent LIZ(C1317490kHQ overallUsage) {
                int i2;
                double d;
                double d2;
                Intrinsics.checkNotNullParameter(overallUsage, "overallUsage");
                Date date = overallUsage.LIZ;
                C1318460kIz<Long, C1317500kHR> c1318460kIz = overallUsage.LIZJ;
                int i3 = this.LIZ;
                if (i3 != 9) {
                    if (i3 != 10) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("【日级别时间管理】类型错误 级别 ");
                        sb.append(this.LIZIZ.LIZIZ);
                        sb.append(" type ");
                        sb.append(this.LIZ);
                        sb.append(" 类型 ");
                        C1318320kIl c1318320kIl = RemindTypeSetting.Companion;
                        int i4 = this.LIZ;
                        c1318320kIl.getClass();
                        sb.append(C1318320kIl.LIZ(i4));
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        return null;
                    }
                    i2 = 10;
                } else {
                    i2 = 9;
                }
                if (!AccountProxyService.userService().isLogin()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("【日级别时间管理】未登录 级别 ");
                    sb2.append(this.LIZIZ.LIZIZ);
                    sb2.append(" 类型 ");
                    C1318320kIl c1318320kIl2 = RemindTypeSetting.Companion;
                    int i5 = this.LIZ;
                    c1318320kIl2.getClass();
                    sb2.append(C1318320kIl.LIZ(i5));
                    C1316930kGW.LJ(StringBuilderCache.release(sb2));
                    return null;
                }
                if (this.LIZ == 10) {
                    Lazy lazy = FastTimeManagerRemindHelper.LIZ;
                    if (FastTimeManagerRemindHelper.LJII()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("【日级别时间管理 Dialog】避让商业化或非推荐页 级别 ");
                        sb3.append(this.LIZIZ.LIZIZ);
                        sb3.append(" 类型 ");
                        C1318320kIl c1318320kIl3 = RemindTypeSetting.Companion;
                        int i6 = this.LIZ;
                        c1318320kIl3.getClass();
                        sb3.append(C1318320kIl.LIZ(i6));
                        C1316930kGW.LJ(StringBuilderCache.release(sb3));
                        return null;
                    }
                }
                boolean zLIZLLL = C1316930kGW.LIZLLL(date);
                C1318310kIk c1318310kIk = this.LIZIZ;
                if (zLIZLLL) {
                    d = c1318310kIk.LJFF;
                    d2 = c1318310kIk.LJ;
                } else {
                    d = c1318310kIk.LJII;
                    d2 = c1318310kIk.LJI;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("【日级别时间管理】提醒规则: ");
                sb4.append(this.LIZIZ.LIZJ);
                sb4.append(" 工作日: ");
                sb4.append(zLIZLLL);
                sb4.append(", 疲劳度阈值: ");
                sb4.append(d);
                sb4.append(", 累计使用阈值: ");
                sb4.append(d2);
                sb4.append(' ');
                C1316930kGW.LJ(StringBuilderCache.release(sb4));
                C1317500kHR c1317500kHR = c1318460kIz.LIZ().get(Long.valueOf(this.LIZIZ.LJIIIIZZ));
                if (c1317500kHR == null) {
                    return null;
                }
                double dLIZ = C1317390kHG.LIZ(c1317500kHR);
                long jConvert = TimeUnit.MINUTES.convert(c1317500kHR.LIZIZ, TimeUnit.MILLISECONDS);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("【日级别时间管理】 当前疲劳度: ");
                sb5.append(dLIZ);
                sb5.append(", 当前累计使用: ");
                sb5.append(jConvert);
                sb5.append(" 分钟, 提醒方式: ");
                C1318320kIl c1318320kIl4 = RemindTypeSetting.Companion;
                int i7 = this.LIZ;
                c1318320kIl4.getClass();
                sb5.append(C1318320kIl.LIZ(i7));
                C1316930kGW.LJ(StringBuilderCache.release(sb5));
                if (jConvert >= d2 && dLIZ >= d) {
                    Platform platform = Platform.LIZ;
                    long time = date.getTime();
                    platform.getClass();
                    LongRange longRangeLIZLLL = Platform.LIZLLL(5, time);
                    String strLIZIZ = RemindIdentifierUtilsKt.LIZIZ(longRangeLIZLLL);
                    C1317770kHs c1317770kHsLIZLLL = RemindIdentifierUtilsKt.LIZLLL(longRangeLIZLLL);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("日级别时间管理 ");
                    sb6.append(C1318320kIl.LIZ(this.LIZ));
                    sb6.append(" 符合所有要求 等级 ");
                    sb6.append(this.LIZIZ.LIZIZ);
                    C1316930kGW.LJ(StringBuilderCache.release(sb6));
                    return new RemindEvent(System.currentTimeMillis(), strLIZIZ, c1317770kHsLIZLLL.LIZ, c1317770kHsLIZLLL.LIZIZ, i2, 1, 0L, 0L, String.valueOf(this.LIZIZ.LIZIZ), -1, null, MapsKt__MapsKt.emptyMap());
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("【日级别时间管理】时间或疲劳度不符合要求，级别 ");
                sb7.append(this.LIZIZ.LIZIZ);
                sb7.append(' ');
                sb7.append(C1318320kIl.LIZ(this.LIZ));
                C1316930kGW.LJ(StringBuilderCache.release(sb7));
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(it, "rule");
                this.LIZ = i;
                this.LIZIZ = it;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("InteractPluginWidget", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318310kIk it = (C1318310kIk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1318280kIh(it.LIZ, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1318310kIk it = (C1318310kIk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1318280kIh(it.LIZ, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        AntiAddictionNoticeComponent.a.getClass();
        AntiAddictionNoticeComponent.LIZLLL((RemindEvent) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        AntiAddictionNoticeComponent.a.getClass();
        AntiAddictionNoticeComponent.LIZLLL((RemindEvent) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.teenAlbumInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CountDownCancelToken finishToken = (CountDownCancelToken) obj;
        Intrinsics.checkNotNullParameter(finishToken, "finishToken");
        TimingCloseManager.LIZ.LIZ(finishToken);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("DataCollector", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return BottomBarName.NULL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        int i = C1329350kaY.LIZIZ;
        C1329350kaY.LIZ = dDoubleValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        TextView textView = (TextView) obj;
        if (textView != null) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ALogger.e("LandscapeClearStatus", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1319580kKn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxToast.showText(it, "本视频暂不支持收藏");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxToast.showText(it, "本视频暂不支持收藏");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        RawFriendsFragment rawFriendsFragment = new RawFriendsFragment();
        rawFriendsFragment.setArguments((Bundle) obj);
        return rawFriendsFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Intrinsics.checkNotNullParameter((EventMapBuilder) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        MusicMultiDetail musicMultiDetail = (MusicMultiDetail) obj;
        Intrinsics.checkNotNull(musicMultiDetail);
        C1304150jvu.LIZ(musicMultiDetail);
        LogLevel logLevel = LogLevel.VERBOSE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1338880kpv it = (C1338880kpv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJJ = "music_detail";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1334710kjC it = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1334710kjC mobParam = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        mobParam.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1334710kjC mobParam = (C1334710kjC) obj;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        mobParam.LIZ = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EffectPlatformBuilder buildEffectPlatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(buildEffectPlatform, "$this$buildEffectPlatform");
        buildEffectPlatform.setRegion("CN");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1335950klC(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean zIsLiveReplay;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        if (aweme == null) {
            zIsLiveReplay = false;
        } else {
            zIsLiveReplay = aweme.isLiveReplay();
        }
        return Boolean.valueOf(zIsLiveReplay);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C21629519e6.LJJLJLI(it.LIZ) && !C21629519e6.LJJLL(it.LIZ)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.isVr()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && aweme.isLiveReplay()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C20690415r1 commonCheckParams = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(commonCheckParams, "commonCheckParams");
        Aweme aweme = commonCheckParams.LIZ;
        boolean z = false;
        if (aweme != null && aweme.getDuetSetting() == 2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        AwemeStatus status;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (status = aweme.getStatus()) != null && status.isProhibited()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        VideoControl videoControl;
        PrivacyInfoStruct privacyInfoStruct;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean z = false;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null && (privacyInfoStruct = videoControl.duetInfo) != null && privacyInfoStruct.level != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1088590eKE it = (C1088590eKE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(ComplianceServiceProvider.teenModeService().isTeenModeON());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(107);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        if (c1297660jlRLIZIZ.LJIIL == null) {
            c1297660jlRLIZIZ.LJIIL = Boolean.TRUE;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1335300kk9.LIZIZ("hashtag_detail", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF setResponseComponentAndParams = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(setResponseComponentAndParams, "$this$setResponseComponentAndParams");
        setResponseComponentAndParams.LIZ = AFLambdaS300S0000000_4.get$arr$(835);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1341060ktR awemeCollectClient = (InterfaceC1341060ktR) obj;
        Intrinsics.checkNotNullParameter(awemeCollectClient, "$this$awemeCollectClient");
        awemeCollectClient.LIZ(get$arr$(131));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EffectPlatformBuilder buildEffectPlatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(buildEffectPlatform, "$this$buildEffectPlatform");
        buildEffectPlatform.setRegion(RegionHelper.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtToast.makePositiveToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f112626).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF setResponseComponentAndParams = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(setResponseComponentAndParams, "$this$setResponseComponentAndParams");
        setResponseComponentAndParams.LIZ = AFLambdaS300S0000000_4.get$arr$(901);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(C701690RXo.LJ().LJI);
        bizData.setEnterFrom("edit_clip_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EffectPlatformBuilder buildEffectPlatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(buildEffectPlatform, "$this$buildEffectPlatform");
        buildEffectPlatform.setRegion(RegionHelper.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(170);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1335300kk9.LIZIZ("prop_detail", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EffectPlatformBuilder buildEffectPlatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(buildEffectPlatform, "$this$buildEffectPlatform");
        buildEffectPlatform.setRegion(RegionHelper.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(171);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1335300kk9.LIZIZ("prop_detail", "prop");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("album_bottom_bar", "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("encyclopedia_entrance", "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        TeenUserSelf it = (TeenUserSelf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ModelExtKt.LIZIZ(1, C1314160kC3.LIZLLL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        TeenUserSelf it = (TeenUserSelf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ModelExtKt.LIZIZ(1, C1314160kC3.LIZLLL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.rightMargin = UnitUtils.dp2px(6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.leftMargin = UnitUtils.dp2px(25);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(46);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(331);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(331);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = UnitUtils.dp2px(331);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = UnitUtils.dp2px(13);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.height = C1307790k1m.LIZJ() - UnitUtils.dp2px(13);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = RecommendTopSpaceUtils.INSTANCE.getC2FakeTeenHomeTabLayoutMarginTop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("play_button", "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ("pause_button", "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        trackModel.LIZJ(UGCMonitor.TYPE_VIDEO, "click_type", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS859S0100000_28(it, (Function0<Unit>) 990));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EffectPlatformBuilder obtainEffectPlatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(obtainEffectPlatform, "$this$obtainEffectPlatform");
        obtainEffectPlatform.setRegion(RegionHelper.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Video video = it.getVideo();
        if (video != null) {
            video.setRationAndSourceId(it.getAid());
            return video;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF setResponseComponentAndParams = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(setResponseComponentAndParams, "$this$setResponseComponentAndParams");
        setResponseComponentAndParams.LIZ = AFLambdaS300S0000000_4.get$arr$(217);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF setResponseComponentAndParams = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(setResponseComponentAndParams, "$this$setResponseComponentAndParams");
        setResponseComponentAndParams.LIZ = AFLambdaS300S0000000_4.get$arr$(218);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String str;
        OrderSideBarCellState it = (OrderSideBarCellState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1298990jna c1298990jna = new C1298990jna();
        if (it.getShowRedDot()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1298990jna.LJ = str;
        return c1298990jna;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Video video = it.getVideo();
        if (video != null) {
            video.setRationAndSourceId(it.getAid());
            return video;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        C1317780kHt it = (C1317780kHt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ() == 17) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1317800kHv it = (C1317800kHv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.LIZLLL() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1317790kHu it = (C1317790kHu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.LIZJ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HotSearchEntity data = it.getData();
        if (data != null) {
            return data.getList();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        MusicCollectListResponse musicCollectListResponse = new MusicCollectListResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        musicCollectListResponse.status_code = errorCode;
        return musicCollectListResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Function0 it = (Function0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS859S0100000_28(it, (Function0<Unit>) 258));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("show_from", "title_toast");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("show_from", "comment_panel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("show_from", "title_toast");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1340940ktF setResponseComponentAndParams = (C1340940ktF) obj;
        Intrinsics.checkNotNullParameter(setResponseComponentAndParams, "$this$setResponseComponentAndParams");
        setResponseComponentAndParams.LIZ = AFLambdaS300S0000000_4.get$arr$(649);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        InterfaceC1341090ktU musicCardCollectClient = (InterfaceC1341090ktU) obj;
        Intrinsics.checkNotNullParameter(musicCardCollectClient, "$this$musicCardCollectClient");
        musicCardCollectClient.LIZIZ(AFLambdaS484S0000000_24.get$arr$(1));
        musicCardCollectClient.LIZ(get$arr$(72));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        SoloKtvDetailState setState = (SoloKtvDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.shareEnable, new JediUnitEvent(), setState.favoriteClickedEvent, setState.favoriteStateChangedEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error while open annie rank dialog: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("RankService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(150);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        List<Aweme> list = MemoriesDataCenter.LIZ;
        MemoriesBizKt.LIZIZ(bizData, MemoriesDataCenter.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        MusicCollectListResponse musicCollectListResponse = new MusicCollectListResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        musicCollectListResponse.status_code = errorCode;
        return musicCollectListResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(153);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        MovieDetailState setState = (MovieDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.favoriteStateChangedEvent, new C693630R2o<>(Boolean.FALSE), setState.creatorEntranceClickedEvent, setState.shareEnable, setState.shareClickedEvent, setState.currentProfilePortraitData, setState.multiPortraitDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        MovieDetailState setState = (MovieDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.favoriteStateChangedEvent, setState.favoriteSuccessEvent, setState.creatorEntranceClickedEvent, setState.shareEnable, new JediUnitEvent(), setState.currentProfilePortraitData, setState.multiPortraitDataList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1328360kYx CollectSnackBar = (C1328360kYx) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(154);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1349530l76.LIZ.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "enable_duet", 31744, true)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJJIJIIJIL == null) {
            c1imo.LJJIJIIJIL = new SharePrefCacheItem<>("can_duet", Boolean.FALSE);
        }
        return Boolean.valueOf(!c1imo.LJJIJIIJIL.getCache().booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        C20690415r1 it = (C20690415r1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1349530l76.LIZ.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "enable_duet", 31744, true)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        RegionLevel regionLevel = (RegionLevel) obj;
        boolean z = false;
        if (regionLevel.getName().length() == 1 && Character.isLetter(regionLevel.getName().charAt(0))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        StickerPropDetailState setState = (StickerPropDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.shareEnable, new JediUnitEvent(), setState.stickerMakerEntranceClickedEvent, setState.favoriteClickedEvent, setState.favoriteStateChangedEvent, setState.currentSelectedSticker, setState.currentProfilePortraitData, setState.multiPortraitDataList, setState.customButtonClickedEvent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        int i = (int) (TeenDiscoveryUtilKt.LIZ * 1.5f);
        configMarginLayoutParams.width = i;
        configMarginLayoutParams.height = i;
        configMarginLayoutParams.setMarginStart((int) (TeenDiscoveryUtilKt.LIZJ * 1.5f));
        configMarginLayoutParams.topMargin = (int) (TeenDiscoveryUtilKt.LIZLLL * 1.5f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        int i = (int) (TeenDiscoveryUtilKt.LIZIZ * 1.5f);
        configMarginLayoutParams.width = i;
        configMarginLayoutParams.height = i;
        configMarginLayoutParams.setMarginEnd((int) (TeenDiscoveryUtilKt.LJ * 1.5f));
        configMarginLayoutParams.topMargin = (int) (TeenDiscoveryUtilKt.LJFF * 1.5f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.height = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a9b);
        configMarginLayoutParams.setMarginEnd(UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a94));
        configMarginLayoutParams.setMarginStart(UnitUtils.dp2px(4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        if (statusBarHeight == 0) {
            statusBarHeight = UnitUtils.dp2px(25);
        }
        configMarginLayoutParams.topMargin = statusBarHeight + UnitUtils.dp2px(10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Object next;
        NoticeList resp = (NoticeList) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<NoticeCount> items = resp.getItems();
        int count = 0;
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((NoticeCount) next).getGroup() == 480) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NoticeCount noticeCount = (NoticeCount) next;
            if (noticeCount != null) {
                count = noticeCount.getCount();
            }
        }
        TeenNoticeCountManager.LIZ.setCount(count);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        if (((Boolean) obj).booleanValue() && C1305550jyA.LIZIZ.worksBeenPublished()) {
            Keva repo = Keva.getRepo("TeenCreationCacheManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1305620jyH.LIZIZ.getCurUserId());
            sb.append("_work_published_enter_mine_work_tab");
            repo.storeBoolean(StringBuilderCache.release(sb), true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$212(kotlin.jvm.internal.AFLambdaS386S0000000_28 r4, java.lang.Object r5) {
        /*
            com.ss.ugc.aweme.TrendsMaterial r5 = (com.ss.ugc.aweme.TrendsMaterial) r5
            r4 = 2
            java.lang.Integer[] r2 = new java.lang.Integer[r4]
            r3 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0 = 0
            r2[r0] = r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2[r3] = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            r1 = 0
            if (r5 == 0) goto L37
            int r0 = r5.materialType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L20:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r2, r0)
            if (r0 == 0) goto L35
            if (r5 == 0) goto L2a
            java.lang.String r1 = r5.id
        L2a:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L35
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L35:
            r3 = 0
            goto L30
        L37:
            r0 = r1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS386S0000000_28.invoke$212(kotlin.jvm.internal.AFLambdaS386S0000000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setCodecType(0);
        videoUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(url));
        videoUrlModel.setUri(url);
        videoUrlModel.setUrlKey(url);
        videoUrlModel.setSourceId(url);
        video.setPlayAddr(videoUrlModel);
        video.setSourceId(url);
        return video;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        RemindEvent it = (RemindEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1317590kHa.LIZIZ(it.LJIIIZ()) != RuleTypeV2.SystemNormal) {
            z = true;
        } else {
            z = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RemindFrequencyController 达到系统兜底频控限制 ");
            sb.append(it.LJIIIZ());
            sb.append(" 不能展示");
            C1316930kGW.LJ(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        if (c1671020tTd == null) {
            displayReminderManager.getClass();
        } else {
            if (displayReminderManager.LJJIIJZLJL && !c1671020tTd.LIZIZ) {
                Platform.LIZ.getClass();
                displayReminderManager.LJFF(new RemindEvent(System.currentTimeMillis(), "", "", "", 0, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap()));
            }
            displayReminderManager.LJJIIJZLJL = c1671020tTd.LIZIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String popupBackgroundImage;
        RecommendRoleConfig recommendRoleConfig;
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TeenRecommendManager.LIZ.getClass();
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        TeenRecommend teenRecommendLJI = ComplianceManager.LJI();
        if (teenRecommendLJI != null && (recommendRoleConfig = teenRecommendLJI.getRecommendRoleConfig()) != null) {
            popupBackgroundImage = recommendRoleConfig.getPopupBackgroundImage();
        } else {
            popupBackgroundImage = null;
        }
        boolean zIsInDiskCacheSync = false;
        if (popupBackgroundImage != null && popupBackgroundImage.length() != 0) {
            zIsInDiskCacheSync = Fresco.getImagePipeline().isInDiskCacheSync(ImageRequest.fromUri(Uri.parse(popupBackgroundImage)));
        }
        return Boolean.valueOf(zIsInDiskCacheSync);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 10242) {
            TeenRecommendManager.LIZ.getClass();
            TeenRecommendManager.LIZIZ(R.string.__res_0x7f111e30);
        } else {
            TeenRecommendManager.LIZ.getClass();
            TeenRecommendManager.LIZIZ(R.string.__res_0x7f112c22);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        List<HotSearchItem> list;
        HotSearchListResponse it = (HotSearchListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HotSearchEntity data = it.getData();
        if (data != null) {
            list = data.getList();
        } else {
            list = null;
        }
        Iterator it2 = C0G0D.LIZIZ(list).iterator();
        while (it2.hasNext()) {
            ((HotSearchItem) it2.next()).setLogPb(it.getLogPb());
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String token = (String) obj;
        Intrinsics.checkNotNullParameter(token, "token");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        String strLIZJ = C01K7.LIZ().LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "剪同款领奖励 {token} 复制这段话，打开【剪映】，热门视频抢先剪 a@u.gYni 1983078";
        }
        VideoCutDetailUtils.LJIJJ(StringsKt__StringsJVMKt.replace$default(strLIZJ, "{token}", token, false, 4, (Object) null), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        ArrayList arrayList;
        MusicMultiDetail res = (MusicMultiDetail) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        List<MusicDetail> musicList = res.getMusicList();
        if (musicList != null) {
            arrayList = new ArrayList();
            for (Object obj2 : musicList) {
                MusicDetail musicDetail = (MusicDetail) obj2;
                if (musicDetail.LJJLIIIJLJLI() != null) {
                    musicDetail.setLogPb(res.getLogPb());
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        return res.copy(arrayList, res.disableMusicActivitySetting, res.activityResourceInfos, res.logPb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        List<User> userList;
        NewAccountRecommendResponse newAccountRecommendResponse = (NewAccountRecommendResponse) obj;
        if (newAccountRecommendResponse != null && newAccountRecommendResponse.status_code == 0) {
            AfterLoginRecommendUserDataManager afterLoginRecommendUserDataManager = AfterLoginRecommendUserDataManager.LIZ;
            AfterLoginRecommendUserDataManager.LIZJ(1);
            if (newAccountRecommendResponse != null && (userList = newAccountRecommendResponse.getUserList()) != null && !userList.isEmpty()) {
                List<User> userList2 = newAccountRecommendResponse.getUserList();
                if (userList2 == null) {
                    userList2 = new ArrayList<>();
                }
                AfterLoginRecommendUserDataManager.LIZLLL = userList2;
                for (User user : userList2) {
                    if (user != null) {
                        user.setFollowStatus(0);
                        user.setFollowerStatus(0);
                    }
                }
                AfterLoginRecommendUserDataManager afterLoginRecommendUserDataManager2 = AfterLoginRecommendUserDataManager.LIZ;
                AfterLoginRecommendUserDataManager.LIZJ.set(true);
            }
        } else {
            AfterLoginRecommendUserDataManager afterLoginRecommendUserDataManager3 = AfterLoginRecommendUserDataManager.LIZ;
            AfterLoginRecommendUserDataManager.LIZJ.set(false);
            AfterLoginRecommendUserDataManager.LIZJ(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$111(kotlin.jvm.internal.AFLambdaS386S0000000_28 r1, java.lang.Object r2) {
        /*
            X.15r1 r2 = (X.C20690415r1) r2
            java.lang.String r0 = "commonCheckParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r2.LIZ
            boolean r0 = X.C21629519e6.LJJJJLL(r2)
            if (r0 != 0) goto L2f
            boolean r0 = X.C1975607hn.LIZJ(r2)
            if (r0 != 0) goto L43
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LIZ(r2)
            if (r0 != 0) goto L43
            boolean r0 = r1.LJII(r2)
            if (r0 != 0) goto L43
            boolean r0 = r1.LJJIJIL(r2)
            if (r0 != 0) goto L43
            boolean r0 = r1.LJIIJJI(r2)
            if (r0 != 0) goto L43
        L2f:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJJIJIIJIL(r2)
            if (r0 != 0) goto L43
            boolean r0 = r1.LJIJI(r2)
            if (r0 != 0) goto L43
            r0 = 0
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L43:
            r0 = 1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS386S0000000_28.invoke$111(kotlin.jvm.internal.AFLambdaS386S0000000_28, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        List<Channel> channelList;
        Channel channel;
        ChannelListResponse channelListResponse = (ChannelListResponse) obj;
        if (channelListResponse != null && (channelList = channelListResponse.getChannelList()) != null && (!channelList.isEmpty()) && (channel = channelList.get(0)) != null) {
            Object value = AlbumFeedApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((AlbumFeedApi.IAlbumFeedApi) value).getGeneralCards(0L, C1305620jyH.LIZIZ.getAge(), channel.getChannelId(), 20, 1, 0L, 0L, channel.getKind(), null).subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) get$arr$(164), 110), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(564), 110));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        List<Aweme> awemeList;
        List<GeneralCard> cardList = ((TeenSearchGeneralResponse) obj).getCardList();
        if (cardList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cardList, 10));
            for (GeneralCard generalCard : cardList) {
                if (generalCard.getCardType() == 4) {
                    TeenUserLargeCard userLargeCard = generalCard.getUserLargeCard();
                    if (userLargeCard != null) {
                        awemeList = userLargeCard.getAwemeList();
                    } else {
                        awemeList = null;
                    }
                    List<Aweme> listLIZ = C01NW.LIZ(awemeList, false);
                    TeenUserLargeCard userLargeCard2 = generalCard.getUserLargeCard();
                    if (userLargeCard2 != null) {
                        userLargeCard2.setAwemeList(listLIZ);
                    }
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        C19815712Ye c19815712YeLIZIZ;
        C1325030kTa it = (C1325030kTa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C428101em c428101emLIZ = it.LIZ();
        boolean z = false;
        if (c428101emLIZ != null && c428101emLIZ.LIZ() == 0) {
            z = true;
        }
        if (!z || (c19815712YeLIZIZ = it.LIZIZ()) == null) {
            return null;
        }
        String strLIZJ = c19815712YeLIZIZ.LIZJ();
        String strLJIIJJI = c19815712YeLIZIZ.LJIIJJI();
        return new C19816012Yh(c19815712YeLIZIZ.LIZIZ(), strLIZJ, c19815712YeLIZIZ.LJFF(), c19815712YeLIZIZ.LJI(), c19815712YeLIZIZ.LJII(), c19815712YeLIZIZ.LJIIIIZZ(), c19815712YeLIZIZ.LIZLLL(), c19815712YeLIZIZ.LJ(), strLJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        boolean z;
        Integer numValueOf;
        String str;
        List<NewFaceStickerBean> listLIZIZ;
        PostPromoteResponse postPromoteResponse = (PostPromoteResponse) obj;
        C1344720kzL c1344720kzLLJJLIIIJLJLI = postPromoteResponse.LJJLIIIJLJLI();
        if (c1344720kzLLJJLIIIJLJLI != null && c1344720kzLLJJLIIIJLJLI.LIZJ() == PromotePublishType.PROPS.getValue()) {
            z = true;
        } else {
            z = false;
        }
        C1340210ks4 c1340210ks4LIZ = null;
        if (z) {
            RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
            C1344720kzL c1344720kzLLJJLIIIJLJLI2 = postPromoteResponse.LJJLIIIJLJLI();
            if (c1344720kzLLJJLIIIJLJLI2 != null) {
                listLIZIZ = c1344720kzLLJJLIIIJLJLI2.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            Intrinsics.checkNotNull(listLIZIZ, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean>");
            RecommendFeedStickerCardManager.LIZIZ = TypeIntrinsics.asMutableList(listLIZIZ);
            C1344720kzL c1344720kzLLJJLIIIJLJLI3 = postPromoteResponse.LJJLIIIJLJLI();
            if (c1344720kzLLJJLIIIJLJLI3 != null) {
                c1340210ks4LIZ = c1344720kzLLJJLIIIJLJLI3.LIZ();
            }
            RecommendFeedStickerCardManager.LIZJ = c1340210ks4LIZ;
        } else {
            RecommendFeedStickerCardManager recommendFeedStickerCardManager2 = RecommendFeedStickerCardManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            C1344720kzL c1344720kzLLJJLIIIJLJLI4 = postPromoteResponse.LJJLIIIJLJLI();
            if (c1344720kzLLJJLIIIJLJLI4 != null) {
                numValueOf = Integer.valueOf(c1344720kzLLJJLIIIJLJLI4.LIZJ());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" 异常");
            StringBuilderCache.release(sb);
            RecommendFeedStickerCardManager.LIZIZ.clear();
            RecommendFeedStickerCardManager.LIZJ = null;
        }
        if (RecommendFeedStickerCardManager.LIZIZ.isEmpty()) {
            C1340290ksC.LIZIZ(false, true, 1);
        }
        BaseResponse.ServerTimeExtra serverTimeExtra = postPromoteResponse.extra;
        if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
            str = "";
        }
        RecommendFeedStickerCardManager.LJIIIZ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) {
        String imprId;
        FamiliarStoryGuideInfoSettingsResponse response = (FamiliarStoryGuideInfoSettingsResponse) obj;
        String str = C1339610kr6.LIZIZ;
        C1339610kr6 c1339610kr6LIZ = C1339620kr7.LIZ();
        Intrinsics.checkNotNull(response);
        c1339610kr6LIZ.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        Keva keva = c1339610kr6LIZ.LIZ;
        LogPbBean logPb = response.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        keva.storeString("impr_id", imprId);
        c1339610kr6LIZ.LIZ.storeLong("quick_shoot_new_daily_times", response.LJJLIIIJLLLLLLLZ());
        c1339610kr6LIZ.LIZ.storeLong("quick_shoot_new_interval_hours", response.LJJLJLI());
        c1339610kr6LIZ.LIZ.storeLong("quick_shoot_new_show_days", response.LJJZZIII());
        c1339610kr6LIZ.LIZ.storeLong("quick_shoot_lock_limit_days", response.LJJLIIJ());
        c1339610kr6LIZ.LIZ.storeLong("quick_shoot_settings_last_request_date", System.currentTimeMillis());
        c1339610kr6LIZ.LIZ.storeLong("inspire_shoot_bubble_frequency", response.LJJZ());
        c1339610kr6LIZ.LIZ.storeLong("inspire_shoot_bubble_limit", response.LJJZZI());
        Lazy lazy = FamiliarHomePageUtil.LIZ;
        long jLJJLJ = response.LJJLJ();
        Object value = FamiliarHomePageUtil.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IFamiliarToolsServiceProxy) value).LJFF();
        C2255171D8m.LIZ.LJ().storeLong("inspiration_count_down_remind", jLJJLJ);
        ArrayList arrayList = new ArrayList();
        List<C1340040krn> listLJJLL = response.LJJLL();
        if (listLJJLL != null) {
            Iterator<T> it = listLJJLL.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C1340040krn) it.next()).LIZ();
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
        }
        c1339610kr6LIZ.LIZ.storeStringArray("rec_emojis", (String[]) arrayList.toArray(new String[0]));
        Lazy lazy2 = FamiliarHomePageUtil.LIZ;
        String[] strArrLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (strArrLJJLIIIJLJLI != null) {
            Object value2 = FamiliarHomePageUtil.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((IFamiliarToolsServiceProxy) value2).LJFF();
            C2255171D8m.LIZ.LJ().storeStringArray("new_share_actions_recommended_order", strArrLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, Object obj) throws IOException {
        List<Aweme> items;
        Integer statusCode;
        Aweme aweme;
        List<Aweme> listTake;
        List listTake2;
        FileOutputStream fileOutputStream;
        String[] stringArray;
        TeenFeedItemList teenFeedItemList = (TeenFeedItemList) obj;
        if (teenFeedItemList != null && (items = teenFeedItemList.getItems()) != null && (statusCode = teenFeedItemList.getStatusCode()) != null && statusCode.intValue() == 0) {
            List<Aweme> listLIZ = C01NW.LIZ(items, false);
            List listTake3 = null;
            if (!TypeIntrinsics.isMutableList(listLIZ)) {
                listLIZ = null;
            }
            LogPbBean logPb = teenFeedItemList.getLogPb();
            if (logPb != null && !TextUtils.isEmpty(logPb.getImprId())) {
                teenFeedItemList.setRequestId(logPb.getImprId());
            }
            C821360W3v.LIZ("homepage_hot", listLIZ);
            if (TeenColdLaunchPreloadExp.LIZIZ("TeenCacheHelper_PBStore")) {
                HomePageTabActivityVM.Companion companion = HomePageTabActivityVM.Companion;
                if (Intrinsics.areEqual(companion.getLatestRecommendIsC2(), Boolean.TRUE) || (companion.getLatestRecommendIsC2() == null && TeenC2RecommendExp.INSTANCE.getLandingC2())) {
                    int iIntValue = ((Number) TeenRecommendPreCacheDataUseC2Settings.LIZ.getValue()).intValue();
                    Keva kevaLIZIZ = TeenRecommendPreCacheManager.LIZIZ();
                    if (listLIZ != null) {
                        listTake3 = CollectionsKt___CollectionsKt.take(listLIZ, iIntValue);
                    }
                    kevaLIZIZ.storeString("teen_feed_pre_cache_data", JsonParseUtils.LIZLLL(listTake3));
                } else {
                    ((Number) TeenRecommendPreCacheDataUseSettings.LIZ.getValue()).intValue();
                    Lazy lazy = TeenCacheHelper.LIZ;
                    if (listLIZ != null) {
                        listTake = CollectionsKt___CollectionsKt.take(listLIZ, 1);
                    } else {
                        listTake = null;
                    }
                    String strLIZ = TeenCacheHelper.LIZ(true);
                    if (strLIZ != null) {
                        String strLIZ2 = TeenCacheHelper.LIZ(false);
                        if (strLIZ2 != null && (stringArray = ((Keva) TeenCacheHelper.LIZ.getValue()).getStringArray("aweme_ids", null)) != null) {
                            for (String str : stringArray) {
                                File file = new File(strLIZ2 + File.separator + str + ".pb");
                                try {
                                    if (file.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.rec6.pre9.tee4", "clelasd", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                                String strLIZIZ = TeenCacheHelper.LIZIZ(str);
                                if (strLIZIZ == null) {
                                    break;
                                }
                                try {
                                    if (new File(strLIZIZ).exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strLIZIZ));
                                    }
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.rec6.pre9.tee4", "clelasd", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        if (listTake != null) {
                            for (Aweme aweme2 : listTake) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strLIZ);
                                sb.append(File.separator);
                                String aid = aweme2.getAid();
                                Intrinsics.checkNotNull(aid);
                                sb.append(aid);
                                sb.append(".temp");
                                File file2 = new File(StringBuilderCache.release(sb));
                                if (!file2.exists()) {
                                    try {
                                        file2.createNewFile();
                                        try {
                                            fileOutputStream = new FileOutputStream(file2);
                                            try {
                                                Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme2);
                                                String absolutePath = file2.getAbsolutePath();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                Intrinsics.checkNotNull(absolutePath);
                                                String strSubstring = absolutePath.substring(0, absolutePath.length() - 4);
                                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                sb2.append(strSubstring);
                                                sb2.append("pb");
                                                FileHelper.LJIL(absolutePath, StringBuilderCache.release(sb2));
                                                String aid2 = aweme2.getAid();
                                                Intrinsics.checkNotNull(aid2);
                                                arrayList.add(aid2);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.rec6.pre9.tee4", "cafed", "java/lang/Throwable", ProfileManager.VERSION);
                                                    String message = th.getMessage();
                                                    if (message == null) {
                                                        message = "cacheFeedData";
                                                    }
                                                    CrashlyticsWrapper.log("teen_cache_helper", message);
                                                } finally {
                                                    FileUtils.LIZIZ(fileOutputStream);
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            fileOutputStream = null;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.pre9.tee4", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } else {
                                    fileOutputStream = new FileOutputStream(file2);
                                    Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme2);
                                    String absolutePath2 = file2.getAbsolutePath();
                                    StringBuilder sb22 = StringBuilderCache.get();
                                    Intrinsics.checkNotNull(absolutePath2);
                                    String strSubstring2 = absolutePath2.substring(0, absolutePath2.length() - 4);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    sb22.append(strSubstring2);
                                    sb22.append("pb");
                                    FileHelper.LJIL(absolutePath2, StringBuilderCache.release(sb22));
                                    String aid22 = aweme2.getAid();
                                    Intrinsics.checkNotNull(aid22);
                                    arrayList.add(aid22);
                                }
                            }
                        }
                        ((Keva) TeenCacheHelper.LIZ.getValue()).storeStringArray("aweme_ids", (String[]) arrayList.toArray(new String[0]));
                        if (listTake != null && (listTake2 = CollectionsKt___CollectionsKt.take(listTake, 1)) != null) {
                            Iterator it = listTake2.iterator();
                            while (it.hasNext()) {
                                new C0I1X().LIZ((Aweme) it.next());
                            }
                        }
                    }
                }
            } else {
                TeenRecommendPreCacheManager.LIZIZ().storeString("teen_feed_pre_cache_data", JsonParseUtils.LIZLLL(listLIZ));
            }
            TeenRecommendPreCacheManager.LIZIZ().storeLong("teen_feed_pre_cache_date", System.currentTimeMillis());
            if (!TeenColdLaunchPreloadExp.LIZIZ("TeenCacheHelper_PBDownload")) {
                C0I1X c0i1x = new C0I1X();
                if (listLIZ != null) {
                    aweme = listLIZ.get(0);
                } else {
                    aweme = null;
                }
                c0i1x.LIZ(aweme);
            }
            TeenRecommendPreCacheManager.LIZIZ = true;
        }
        return Unit.INSTANCE;
    }
}
