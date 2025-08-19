package kotlin.jvm.internal;

import X.AbstractC2255671DAk;
import X.C02JK;
import X.C088700Ew;
import X.C094J;
import X.C10Z6;
import X.C14P3;
import X.C1844710xzm;
import X.C1919470zwM;
import X.C19448510wC;
import X.C1CZR;
import X.C1CZS;
import X.C1CZU;
import X.C1CZV;
import X.C1CZW;
import X.C1CZX;
import X.C1CZY;
import X.C1D0H;
import X.C1D0I;
import X.C1D0J;
import X.C1D1U;
import X.C1D4Y;
import X.C1D5F;
import X.C1D6Y;
import X.C1D9D;
import X.C1D9S;
import X.C1DEE;
import X.C1DGQ;
import X.C1DIN;
import X.C1DJK;
import X.C1DJX;
import X.C1DJY;
import X.C1DK6;
import X.C1DK8;
import X.C1DK9;
import X.C1DKS;
import X.C1DKU;
import X.C21337318Vk;
import X.C21337418Vl;
import X.C2178271A6s;
import X.C2208331BOi;
import X.C2236531CYu;
import X.C2236541CYv;
import X.C2236641CZf;
import X.C2236651CZg;
import X.C2236731CZo;
import X.C2236781CZt;
import X.C2237591CbC;
import X.C2237881Cbf;
import X.C2237941Cbl;
import X.C2245581Co5;
import X.C2246251CpA;
import X.C2252831Czm;
import X.C2252851Czo;
import X.C2253271D1e;
import X.C2253471D1y;
import X.C2253531D2e;
import X.C2254411D5o;
import X.C2254431D5q;
import X.C2254461D5t;
import X.C2254521D5z;
import X.C2254531D6a;
import X.C2255961DBn;
import X.C2257091DFw;
import X.C2257481DHj;
import X.C2257491DHk;
import X.C2257501DHl;
import X.C2257511DHm;
import X.C2257521DHn;
import X.C2257651DIa;
import X.C2257661DIb;
import X.C2257941DJd;
import X.C2257951DJe;
import X.C2257961DJf;
import X.C2257971DJg;
import X.C2257981DJh;
import X.C2257991DJi;
import X.C2259771DQe;
import X.C2259781DQf;
import X.C2264831De2;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.C383650EuG;
import X.C383660EuH;
import X.C460300Hub;
import X.C692702gM;
import X.C802830VUo;
import X.C909720Zfj;
import X.C909800Zfr;
import X.C967230bAU;
import X.InterfaceC1659530tB6;
import X.InterfaceC2242101CiT;
import X.InterfaceC2249861Cuz;
import X.InterfaceC2249871Cv0;
import X.InterfaceC2249881Cv1;
import X.InterfaceC2254291D5c;
import X.InterfaceC460310Huc;
import X.WindowCallbackC2337311GUk;
import Y.AFunctionS476S0100000_44;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.beat.api.BeatTimeUnit;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelClearIntervalDaysSettings;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesShowBeat;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesSyncBeat;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$addAIEmoji$2$1;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.exp.FamiliarNoticeNewStoryConfigSettings;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitColdLaunchMobLimitConfigSettings;
import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotLess;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationUnreadDotMore;
import com.ss.android.ugc.aweme.feed.experiment.FeedSurfaceSizeMonitorSettings;
import com.ss.android.ugc.aweme.feed.experiment.PersonalRecommendBottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager;
import com.ss.android.ugc.aweme.feed.recommend.userlist.RecommendUserHolderType;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusState;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushPortingService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.manager.InnerPushManager;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushPortingService;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.RecInviteUserResp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.livehostimpl.InviteSimpleUserDelegate;
import com.ss.android.ugc.aweme.mate.feedcard.exp.MateObdFeedCardSettings;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfig;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfigUtil;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardEventHandler;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStorage;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStore;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.network.bean.MusicList;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteExternalEventListenersManager;
import com.ss.android.ugc.aweme.payment.adcharge.ADCenter;
import com.ss.android.ugc.aweme.payment.state.StateMachine;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListViewModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastTryCastMediaOpt3Experiment;
import com.ss.android.ugc.aweme.projectscreen_impl.control.CastControlHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.social.relation.privatetab.timedrequest.PrivateTabDataTimedRequestBeat;
import com.ss.android.ugc.aweme.social.relation.storytab.ui.UnMateCanSeeStorySettingBubbleBeats;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.PreviewAudioPlayState;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class AFLambdaS407S0000000_48 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(206);
    public final int $t;

    public static AFLambdaS407S0000000_48 get$arr$(int i) {
        AFLambdaS407S0000000_48 aFLambdaS407S0000000_48 = (AFLambdaS407S0000000_48) arr$.get(i);
        if (aFLambdaS407S0000000_48 != null) {
            return aFLambdaS407S0000000_48;
        }
        arr$.compareAndSet(i, null, new AFLambdaS407S0000000_48(i));
        return (AFLambdaS407S0000000_48) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS407S0000000_48(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return ((C1D0I) obj).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return ((C1D9S) obj).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return ((C1D9S) obj).LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Boolean.valueOf(obj instanceof InviteSimpleUserDelegate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        return Boolean.valueOf(obj instanceof InviteSimpleUserDelegate);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        ECExceptionMonitor.INSTANCE.showToast("top接口拉取失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        boolean z = ADCenter.LIZ;
        ADCenter.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        boolean z = ADCenter.LIZ;
        ADCenter.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        AbstractC2255671DAk it = (AbstractC2255671DAk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        AbstractC2255671DAk it = (AbstractC2255671DAk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDestroyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        AbstractC2255671DAk it = (AbstractC2255671DAk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        AbstractC2255671DAk it = (AbstractC2255671DAk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2255961DBn it = (C2255961DBn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        View views = (View) obj;
        Intrinsics.checkNotNullParameter(views, "$this$views");
        views.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MediaMixListViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MediaPlayletList it = (MediaPlayletList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediaPlayletListViewModel.e = false;
        return Observable.just(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MediaPlayletList it = (MediaPlayletList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Observable.just(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2254291D5c it = (InterfaceC2254291D5c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppBackground();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2254291D5c it = (InterfaceC2254291D5c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAppForeground();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2254291D5c it = (InterfaceC2254291D5c) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2242101CiT batchOptPageStateChange = (InterfaceC2242101CiT) obj;
        Intrinsics.checkNotNullParameter(batchOptPageStateChange, "$this$batchOptPageStateChange");
        batchOptPageStateChange.c2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2242101CiT batchOptPageStateChange = (InterfaceC2242101CiT) obj;
        Intrinsics.checkNotNullParameter(batchOptPageStateChange, "$this$batchOptPageStateChange");
        batchOptPageStateChange.LJLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InterfaceC2242101CiT batchOptPageStateChange = (InterfaceC2242101CiT) obj;
        Intrinsics.checkNotNullParameter(batchOptPageStateChange, "$this$batchOptPageStateChange");
        batchOptPageStateChange.d1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2253471D1y featureConfig = (C2253471D1y) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D0J it = (C1D0J) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(C1D0H.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D0J it = (C1D0J) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1D0H.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D0J it = (C1D0J) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1D0H.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D0J it = (C1D0J) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1D0H.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FTDListener it = (FTDListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.o1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FTDListener it = (FTDListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.q1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S it = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S it = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S t2 = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Boolean.valueOf(t2.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S it = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S it = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AwemeSearchMusicList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C19448510wC.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2253471D1y featureConfig = (C2253471D1y) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.LIZIZ = true;
        featureConfig.LIZJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9D it = (C1D9D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9D it = (C1D9D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9D it = (C1D9D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.reset();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254521D5z exitAdvanced = (C2254521D5z) obj;
        Intrinsics.checkNotNullParameter(exitAdvanced, "$this$exitAdvanced");
        exitAdvanced.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InnerPushMessage it = (InnerPushMessage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InnerPushMessage it = (InnerPushMessage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecInviteUserResp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new RecInviteUserResp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InviteSimpleUserDelegate it = (InviteSimpleUserDelegate) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        InviteSimpleUserDelegate it = (InviteSimpleUserDelegate) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2252851Czo it = (C2252851Czo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C2252831Czm(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(1L, BeatTimeUnit.CALENDAR_DAY);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "一天只能触发一次";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1 天内大于 X 次投稿触发";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        BdpAppEvent.Builder event = (BdpAppEvent.Builder) obj;
        Intrinsics.checkNotNullParameter(event, "$this$event");
        MglFeedCardConfigUtil.getConfig(new ALambdaS932S0100000_48(event, 267));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("click_position", "consent_verify");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "退场：X 次展现后永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1DEE c1dee = (C1DEE) ((WeakReference) obj).get();
        boolean z = false;
        if (c1dee != null && c1dee.isShowing()) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C1CZR.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C1CZS.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 60));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254531D6a build = (C2254531D6a) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.getClass();
        build.LIZIZ = AFLambdaS396S0000000_38.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        build.LIZJ = new C1D6Y() { // from class: X.1D6c
            @Override // X.C1D6Y
            public final void LIZ(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            ALog.i("beat_log", msg);
                            return;
                        } else {
                            ALog.e("beat_log", msg);
                            return;
                        }
                    }
                    ALog.w("beat_log", msg);
                    return;
                }
                ALog.i("beat_log", msg);
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MediaMixList(null, 0L, 0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MediaPlayletList(null, 0L, 0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MediaPlayletList(null, 0L, 0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MediaPlayletListViewModel.e = false;
        C2178271A6s.LIZIZ("enter_compilation_list_monitor", (Throwable) obj, null, null, null, null, 124);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C094J c094j = (C094J) obj;
        if (!ICastInnerService.LIZ.getInstance().LIZ() && c094j != null) {
            ICastService iCastService = CastDataHelper.LIZ;
            CastDataHelper.LJIIIZ(c094j.LIZIZ, c094j.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!ICastInnerService.LIZ.getInstance().LIZ() && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            CastDataHelper.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1次永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storytab,onPublishFail from moment camera ");
        sb.append(((Throwable) obj).getMessage());
        C2253271D1e.LJ("post_operate", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, 0, 0.0f, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.PLAYING.getValue(), 0.0f, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.PAUSE.getValue(), 0.0f, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.PLAYING.getValue(), 0.0f, 47);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, true, false, null, 0, 0.0f, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, true, null, 0, 0.0f, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, 0, 0.0f, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.STOP.getValue(), 0.0f, 40);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.STOP.getValue(), 0.0f, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, 0, 0.0f, 61);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, PreviewAudioPlayState.STOP.getValue(), 0.0f, 43);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, true, false, false, null, 0, 0.0f, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, 0, 0.0f, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257491DHk.class), new ALambdaS984S0100000_48(receiver, 75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257651DIa.class), new ALambdaS984S0100000_48(receiver, 82));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DIN.class), new ALambdaS984S0100000_48(receiver, 85));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DK6.class), new ALambdaS984S0100000_48(receiver, 101));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DK9.class), new ALambdaS984S0100000_48(receiver, 104));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DJX.class), new ALambdaS984S0100000_48(receiver, 105));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DJK.class), new ALambdaS984S0100000_48(receiver, 108));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DKU.class), new ALambdaS984S0100000_48(receiver, 109));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FTDListener it = (FTDListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.m1(53, "cold_launch");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DKS.class), new ALambdaS984S0100000_48(receiver, 110));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C2257091DFw c2257091DFw = C1DGQ.LIZ;
        C1DGQ.LIZ.LIZ.LIZ(reason);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "prop");
        creativeMobEvent.appendParam("to_status", "successful");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "placeholder");
        creativeMobEvent.appendParam("to_status", "successful");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "首次新朋友通知展示 1 次";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1 天内大于 X 次触发";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9S t2 = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Boolean.valueOf(TextUtils.equals(t2.LIZJ, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "展现x次未点击";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "一天捕获限制次数";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "一天上报限制次数";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "x 秒钟最多请求 1 次";
        rule.LIZLLL = new C2254431D5q(C088700Ew.LIZ, BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "弹窗展示 1 次后不再展示引导";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "最多展示 3 次";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object param) {
        C2253531D2e c2253531D2e;
        Intrinsics.checkNotNullParameter(param, "param");
        if ((param instanceof C2253531D2e) && (c2253531D2e = (C2253531D2e) param) != null) {
            FamiliarRecommendRequestManager.LIZ.LIZJ(c2253531D2e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "展示 1 次后退场 n 小时";
        rule.LIZLLL = new C2254431D5q(8L, BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "超出上限永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "超出上限永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!C19448510wC.LIZIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(C802830VUo.LIZ() - it.recommendTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1次永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1 天内大于 X 次点击未读色环触发";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C1D9D component = (C1D9D) obj;
        Intrinsics.checkNotNullParameter(component, "component");
        if (component.LJ()) {
            EventBusWrapper.unregister(component);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        LiveStatusState setState = (LiveStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LiveStatusState(LiveStatus.NORMAL_LIVE, "直播中", "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        LiveStatusState setState = (LiveStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LiveStatusState(LiveStatus.NORMAL_UN_LIVE, "直播结束", "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "退场：X 次展现后永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(8L, BeatTimeUnit.HOURS);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "发生一次，退场x小时";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "激进策略尝试过x轮后，用户仍未点击";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(1L, BeatTimeUnit.CALENDAR_DAY);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "一天只能触发一次";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "展现x次未点击";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        if (((IMUser) obj) == null) {
            FriendActivePushHandler.Companion.getClass();
            IMLog.i(FriendActivePushHandler.tag, "setUserActiveStatus onQuery fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && !NoticeInnerPushManager.isBackGround) {
            NoticeInnerPushManager.INSTANCE.showAggregatedNotification(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1 次退场 1 天";
        rule.LIZLLL = new C2254431D5q(1L, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            InnerPushManager.INSTANCE.onAppEnterBackGround();
        } else {
            InnerPushManager.INSTANCE.onAppEnterForeground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        String request = (String) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        IInnerPushPortingService iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin = InnerPushPortingService.createIInnerPushPortingServicebyMonsterPlugin(false);
        if (iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin != null) {
            iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin.pullInnerPush(request);
            return "{ \"ret\": true }";
        }
        return "{ \"ret\": true }";
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "安装成功后永久退场";
        rule.LIZIZ(C2254411D5o.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inviteFriend result, ");
        sb.append((InviteFriendResp) obj);
        BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inviteFriend result, ");
        sb.append((InviteFriendResp) obj);
        BdpLogger.i("SocialInvite", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        BdpAppEvent.Builder event = (BdpAppEvent.Builder) obj;
        Intrinsics.checkNotNullParameter(event, "$this$event");
        event.kv("click_type", "dislike");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        BdpAppEvent.Builder event = (BdpAppEvent.Builder) obj;
        Intrinsics.checkNotNullParameter(event, "$this$event");
        event.kv("click_type", "play");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ALog.e("MglFeedCardFrequencyHandler", "request mgl feed card  request target user fail", th);
        InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request target user fail, throwable: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        MglFeedCardStore.LIZ(StringBuilderCache.release(sb));
        C2236531CYu.a.onFeedDynamicRequestResult(new MglFeedCardResult(9, 0, "fail", null, null, 0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MusicList result = (MusicList) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C2259781DQf c2259781DQf = new C2259781DQf();
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        List<Music> items = result.getItems();
        if (items == null) {
            items = CollectionsKt__CollectionsKt.emptyList();
        }
        c2259771DQe.getClass();
        c2259781DQf.LIZ = C2259771DQe.LIZLLL(items);
        c2259781DQf.LIZIZ = Integer.valueOf(result.LJJLIIIJLJLI());
        c2259781DQf.LIZJ = result.getLogPb();
        return c2259781DQf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C21337418Vl c21337418Vl = (C21337418Vl) obj;
        MuteExternalEventListenersManager muteExternalEventListenersManager = MuteExternalEventListenersManager.a;
        Iterator it = ((Set) MuteExternalEventListenersManager.e.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2249871Cv0) it.next()).LIZ(c21337418Vl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C21337318Vk c21337318Vk = (C21337318Vk) obj;
        MuteExternalEventListenersManager muteExternalEventListenersManager = MuteExternalEventListenersManager.a;
        Iterator it = ((Set) MuteExternalEventListenersManager.f.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC2249881Cv1) it.next()).LIZIZ(c21337318Vk);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C02JK.LIZIZ("app enter foreground in mute", new String[]{"a_log"});
            MuteExternalEventListenersManager muteExternalEventListenersManager = MuteExternalEventListenersManager.a;
            Iterator it = ((Set) MuteExternalEventListenersManager.g.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2249861Cuz) it.next()).onAppEnterForeground();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Activity activity;
        C692702gM c692702gM = (C692702gM) obj;
        if (c692702gM != null && (activity = c692702gM.LIZ) != null) {
            Window.Callback callback = activity.getWindow().getCallback();
            Window window = activity.getWindow();
            Intrinsics.checkNotNull(callback);
            window.setCallback(new WindowCallbackC2337311GUk(callback));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C1CZY.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 51));
        state.LIZ(C909720Zfj.LIZ(C1CZW.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 52));
        state.LIZ(C909720Zfj.LIZ(C1CZS.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 53));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "7天1次";
        Lazy lazy = AbFilterLabelClearIntervalDaysSettings.LIZ;
        rule.LIZLLL = new C2254431D5q(((Number) AbFilterLabelClearIntervalDaysSettings.LIZ.getValue()).intValue(), BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2237881Cbf it = (C2237881Cbf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZIZ());
        sb.append(": [");
        sb.append(ArraysKt___ArraysKt.joinToString$default(it.LIZ(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "用户曝光过个人页的提醒后，累计X次内未点击，本次提醒消失；且Y天内不再向用户新增粉丝提醒";
        rule.LIZLLL = new C2254431D5q(SettingsManager.getInstance().getIntValue("new_fans_count_exit_days", 10), BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(SyncContactFriendNamesShowBeat.LJFF * 1, BeatTimeUnit.DAYS);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZ(get$arr$(14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(PrivateTabDataTimedRequestBeat.LJFF, BeatTimeUnit.DAYS);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZ(get$arr$(150));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        long jIntValue;
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "1次永久退场";
        UnMateCanSeeStorySettingBubbleBeats.LJ.getClass();
        Integer numLIZJ = ((C10Z6) UnMateCanSeeStorySettingBubbleBeats.LJFF.getValue()).LIZJ();
        if (numLIZJ != null) {
            jIntValue = numLIZJ.intValue();
        } else {
            jIntValue = 2147483647L;
        }
        rule.LIZLLL = new C2254431D5q(jIntValue, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(SyncContactFriendNamesSyncBeat.LJFF * 1, BeatTimeUnit.DAYS);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZ(get$arr$(16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257521DHn.class), new ALambdaS984S0100000_48(receiver, 76));
        receiver.LIZ(C909800Zfr.LIZ(C2257501DHl.class), new ALambdaS984S0100000_48(receiver, 77));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257481DHj.class), new ALambdaS984S0100000_48(receiver, 78));
        receiver.LIZ(C909800Zfr.LIZ(C2257501DHl.class), new ALambdaS984S0100000_48(receiver, 79));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257511DHm.class), new ALambdaS984S0100000_48(receiver, 80));
        receiver.LIZ(C909800Zfr.LIZ(C2257501DHl.class), new ALambdaS984S0100000_48(receiver, 81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DIN.class), new ALambdaS984S0100000_48(receiver, 83));
        receiver.LIZ(C909800Zfr.LIZ(C2257661DIb.class), new ALambdaS984S0100000_48(receiver, 84));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257971DJg.class), new ALambdaS984S0100000_48(receiver, 95));
        receiver.LIZ(C909800Zfr.LIZ(C2257991DJi.class), new ALambdaS984S0100000_48(receiver, 96));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257941DJd.class), new ALambdaS984S0100000_48(receiver, 97));
        receiver.LIZ(C909800Zfr.LIZ(C2257991DJi.class), new ALambdaS984S0100000_48(receiver, 98));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257941DJd.class), new ALambdaS984S0100000_48(receiver, 99));
        receiver.LIZ(C909800Zfr.LIZ(C2257991DJi.class), new ALambdaS984S0100000_48(receiver, 100));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DK8.class), new ALambdaS984S0100000_48(receiver, 102));
        receiver.LIZ(C909800Zfr.LIZ(C1DK9.class), new ALambdaS984S0100000_48(receiver, 103));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C1DJK.class), new ALambdaS984S0100000_48(receiver, 106));
        receiver.LIZ(C909800Zfr.LIZ(C1DJY.class), new ALambdaS984S0100000_48(receiver, 107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        int iLIZIZ;
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "24 小时最多展示 1 次";
        C1D4Y c1d4yLIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZ();
        if (c1d4yLIZ != null) {
            iLIZIZ = c1d4yLIZ.LIZIZ();
        } else {
            iLIZIZ = 24;
        }
        rule.LIZLLL = new C2254431D5q(iLIZIZ, BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        int iLIZLLL;
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "连续展现 2 次，用户都没有点击气泡 or 朋友tab，则气泡未来z小时不出现（z=72）";
        C1D4Y c1d4yLIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZ();
        if (c1d4yLIZ != null) {
            iLIZLLL = c1d4yLIZ.LIZLLL();
        } else {
            iLIZLLL = 72;
        }
        rule.LIZLLL = new C2254431D5q(iLIZLLL, BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "y 秒内大于 x 次触发";
        C383660EuH c383660EuH = FamiliarFeedDeteriorationUnreadDotLess.LIZ;
        rule.LIZLLL = new C2254431D5q(TimeUnit.MINUTES.toSeconds(((C383660EuH) FamiliarFeedDeteriorationUnreadDotLess.LIZIZ.getValue()).LIZIZ()), BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "y 秒内大于 x 次触发";
        C383650EuG c383650EuG = FamiliarFeedDeteriorationUnreadDotMore.LIZ;
        rule.LIZLLL = new C2254431D5q(TimeUnit.MINUTES.toSeconds(((C383660EuH) FamiliarFeedDeteriorationUnreadDotMore.LIZIZ.getValue()).LIZIZ()), BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "z 秒内最多展示 1 次";
        rule.LIZLLL = new C2254431D5q(SettingsManager.getInstance().getLongValue("slide_enter_familiar_request_dot_limit_time", 1800L), BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "24 小时最多上报 1 次";
        Lazy lazy = FTPortraitColdLaunchMobLimitConfigSettings.LIZ;
        rule.LIZLLL = new C2254431D5q(((Number) FTPortraitColdLaunchMobLimitConfigSettings.LIZ.getValue()).intValue(), BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(C14P3.LIZ().LIZ(), BeatTimeUnit.CALENDAR_DAY);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "退场y天";
        rule.LIZ(get$arr$(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "连续显示7次退场5天";
        PersonalRecommendBottomBarConfig.LIZ.getClass();
        int iLIZ = PersonalRecommendBottomBarConfig.LIZIZ.LIZ();
        if (PersonalRecommendBottomBarConfig.LIZ()) {
            iLIZ = ((C1919470zwM) PersonalRecommendBottomBarConfig.LIZJ.getValue()).LIZ();
        }
        rule.LIZLLL = new C2254431D5q(iLIZ, BeatTimeUnit.DAYS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "n小时最多显示1次";
        PersonalRecommendBottomBarConfig.LIZ.getClass();
        int iLIZJ = PersonalRecommendBottomBarConfig.LIZIZ.LIZJ();
        if (PersonalRecommendBottomBarConfig.LIZ()) {
            iLIZJ = ((C1919470zwM) PersonalRecommendBottomBarConfig.LIZJ.getValue()).LIZJ();
        }
        rule.LIZLLL = new C2254431D5q(iLIZJ, BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "每次捕获时间间隔";
        rule.LIZLLL = new C2254431D5q(FeedSurfaceSizeMonitorSettings.LIZ().getReplayDuration(), BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "每次上报时间间隔";
        rule.LIZLLL = new C2254431D5q(FeedSurfaceSizeMonitorSettings.LIZ().getUploadDuration(), BeatTimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "展示 k 次后退场 n 自然日";
        Integer numValueOf = Integer.valueOf(C967230bAU.LIZIZ().LIZ());
        int iIntValue = 1;
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        }
        rule.LIZLLL = new C2254431D5q(iIntValue, BeatTimeUnit.CALENDAR_DAY);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        String strOptString;
        String request = (String) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            strOptString = new JSONObject(request).optString("trigger");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.ColdLaunchFriendOnlinePushHandlerCompanion$registerPush$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            strOptString = "";
        }
        if (Intrinsics.areEqual(strOptString, "notify_online_friends") && !C2245581Co5.LIZ().getPass()) {
            return "{ \"result\": false }";
        }
        return "{ \"result\": true }";
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(30L, BeatTimeUnit.CALENDAR_DAY);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "退场x天";
        rule.LIZ(get$arr$(69));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        C2254431D5q c2254431D5q = new C2254431D5q(7L, BeatTimeUnit.CALENDAR_DAY);
        rule.getClass();
        rule.LIZLLL = c2254431D5q;
        rule.LIZIZ = "退场x天";
        rule.LIZ(get$arr$(71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && !C2246251CpA.e) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("ImInnerPushManagerNew_observeAntiAddictionState", true);
            C2246251CpA.c.LIZIZ(false, false, false, traceLog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        Boolean boolValueOf;
        String request = (String) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        IInnerPushPortingService iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin = InnerPushPortingService.createIInnerPushPortingServicebyMonsterPlugin(false);
        if (iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin != null) {
            boolValueOf = Boolean.valueOf(iInnerPushPortingServiceCreateIInnerPushPortingServicebyMonsterPlugin.hasPulledWhenColdStart());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return "{ \"result\": true }";
        }
        return "{ \"result\": false }";
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        C2254461D5t rule = (C2254461D5t) obj;
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        rule.getClass();
        rule.LIZIZ = "间隔N小时";
        rule.LIZLLL = new C2254431D5q(MateObdFeedCardSettings.LIZ().LJ(), BeatTimeUnit.HOURS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        BdpAppEvent.Builder event = (BdpAppEvent.Builder) obj;
        Intrinsics.checkNotNullParameter(event, "$this$event");
        event.kv("duration", Long.valueOf(System.currentTimeMillis() - MglFeedCardEventHandler.c));
        event.kv("leave_type", MglFeedCardEventHandler.b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        String schema;
        MglFeedCardConfig getConfig = (MglFeedCardConfig) obj;
        Intrinsics.checkNotNullParameter(getConfig, "$this$getConfig");
        if (getConfig.getPreload()) {
            MglFeedCardEventHandler.a.getClass();
            MglFeedCardResult mglFeedCardResult = MglFeedCardEventHandler.f;
            if (mglFeedCardResult != null && (schema = mglFeedCardResult.getSchema()) != null) {
                BdpPool.runOnAsyncIfMain(new ALambdaS132S1000000_39(schema, 15));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MusicList result = (MusicList) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C2259781DQf c2259781DQf = new C2259781DQf();
        c2259781DQf.LIZLLL = Integer.valueOf(result.getCursor());
        c2259781DQf.LJ = Boolean.valueOf(result.isHasMore());
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        List<Music> items = result.getItems();
        if (items == null) {
            items = CollectionsKt__CollectionsKt.emptyList();
        }
        c2259771DQe.getClass();
        c2259781DQf.LIZ = C2259771DQe.LIZLLL(items);
        c2259781DQf.LIZIZ = Integer.valueOf(result.LJJLIIIJLJLI());
        c2259781DQf.LIZJ = result.getLogPb();
        return c2259781DQf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MusicList result = (MusicList) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C2259781DQf c2259781DQf = new C2259781DQf();
        c2259781DQf.LIZLLL = Integer.valueOf(result.getCursor());
        c2259781DQf.LJ = Boolean.valueOf(result.isHasMore());
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        List<Music> items = result.getItems();
        if (items == null) {
            items = CollectionsKt__CollectionsKt.emptyList();
        }
        c2259771DQe.getClass();
        c2259781DQf.LIZ = C2259771DQe.LIZLLL(items);
        c2259781DQf.LIZIZ = Integer.valueOf(result.LJJLIIIJLJLI());
        c2259781DQf.LIZJ = result.getLogPb();
        return c2259781DQf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MusicList result = (MusicList) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C2259781DQf c2259781DQf = new C2259781DQf();
        C2259771DQe c2259771DQe = MusicBuzModel.Companion;
        List<Music> items = result.getItems();
        if (items == null) {
            items = CollectionsKt__CollectionsKt.emptyList();
        }
        c2259771DQe.getClass();
        ArrayList arrayListLIZLLL = C2259771DQe.LIZLLL(items);
        c2259781DQf.LIZ = arrayListLIZLLL;
        Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getMusicList(...)");
        Iterator it = arrayListLIZLLL.iterator();
        while (it.hasNext()) {
            ((MusicBuzModel) it.next()).setChannelId(100);
        }
        c2259781DQf.LIZIZ = Integer.valueOf(result.LJJLIIIJLJLI());
        c2259781DQf.LIZJ = result.getLogPb();
        c2259781DQf.LIZLLL = Integer.valueOf(result.getCursor());
        boolean z = true;
        if (result.getHasMore() != 1) {
            z = false;
        }
        c2259781DQf.LJ = Boolean.valueOf(z);
        return c2259781DQf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C1CZX.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 41));
        state.LIZ(C909720Zfj.LIZ(C1CZU.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 42));
        state.LIZ(C909720Zfj.LIZ(C2236641CZf.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 43));
        state.LIZ(C909720Zfj.LIZ(C1CZY.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 44));
        state.LIZ(C909720Zfj.LIZ(C1CZW.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 45));
        state.LIZ(C909720Zfj.LIZ(C1CZS.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C2236641CZf.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 47));
        state.LIZ(C909720Zfj.LIZ(C1CZU.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 48));
        state.LIZ(C909720Zfj.LIZ(C1CZW.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 49));
        state.LIZ(C909720Zfj.LIZ(C1CZS.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZ(C909720Zfj.LIZ(C1CZX.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 54));
        state.LIZ(C909720Zfj.LIZ(C2236641CZf.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 55));
        state.LIZ(C909720Zfj.LIZ(C1CZU.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 56));
        state.LIZ(C909720Zfj.LIZ(C1CZY.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 57));
        state.LIZ(C909720Zfj.LIZ(C1CZW.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 58));
        state.LIZ(C909720Zfj.LIZ(C1CZS.class), new ALambdaS984S0100000_48(state, (StateMachine.GraphBuilder<C2236651CZg, C1CZV, C2237591CbC>.StateDefinitionBuilder<C2236731CZo>) 59));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        FragmentActivity fragmentActivity;
        C2264901De9 c2264901De9 = (C2264901De9) obj;
        if (!ICastInnerService.LIZ.getInstance().LIZ()) {
            if (c2264901De9 != null) {
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                CastControlHelper keyEventListener = CastControlHelper.a;
                C2264831De2 c2264831De2 = CastControlHelper.b;
                castSourceUIManager.removeGlobalPlayListener(c2264831De2);
                castSourceUIManager.addGlobalPlayListener(c2264831De2);
                WeakReference<FragmentActivity> weakReference = c2264901De9.LIZLLL;
                if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
                    C460300Hub.LIZ(fragmentActivity);
                    Intrinsics.checkNotNullParameter(keyEventListener, "keyEventListener");
                    ArrayList<InterfaceC460310Huc> arrayList = C460300Hub.LIZ;
                    arrayList.remove(keyEventListener);
                    arrayList.add(keyEventListener);
                }
            } else {
                CastSourceUIManager castSourceUIManager2 = CastSourceUIManager.INSTANCE;
                CastControlHelper keyEventListener2 = CastControlHelper.a;
                castSourceUIManager2.removeGlobalPlayListener(CastControlHelper.b);
                Intrinsics.checkNotNullParameter(keyEventListener2, "keyEventListener");
                C460300Hub.LIZ.remove(keyEventListener2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        int i;
        String aid;
        C2264901De9 c2264901De9 = (C2264901De9) obj;
        if (!ICastInnerService.LIZ.getInstance().LIZ() && c2264901De9 != null) {
            C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
            if (c2264931DeC != null) {
                c2264931DeC.setValue(c2264901De9);
            }
            C2264931DeC<Boolean> c2264931DeC2 = C2264881De7.LJIILJJIL;
            if ((c2264931DeC2 == null || !Intrinsics.areEqual(c2264931DeC2.getValue(), Boolean.TRUE) || !((Boolean) CastTryCastMediaOpt3Experiment.LIZ.getValue()).booleanValue()) && ((i = c2264901De9.LJI) == 109 || i == 101)) {
                CastSourceUIManager.INSTANCE.forceReplay(CastControlHelper.a.LIZ(c2264901De9));
                ICastService iCastService = CastDataHelper.LIZ;
                Aweme aweme = c2264901De9.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                CastDataHelper.LJI(aid);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        AiEmoji aiEmoji = (AiEmoji) obj;
        Intrinsics.checkNotNullParameter(aiEmoji, "aiEmoji");
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        String str = AiEmoji.LJIIL;
        String imgPath = aiEmoji.LIZIZ(null);
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        IIMInternalService.Companion.getClass();
        return C1844710xzm.LIZ().getEmojiService().LJI(imgPath).onErrorResumeNext(new AFunctionS476S0100000_44((AIEmojiViewModel$addAIEmoji$2$1) new Function1<Throwable, ObservableSource<? extends String>>() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$addAIEmoji$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends String> invoke(Throwable th) {
                Throwable throwable = th;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add emoji, upload error, ");
                sb.append(throwable.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return Observable.empty();
            }
        }, 3)).map(new AFunctionS476S0100000_44(new ALambdaS932S0100000_48(aiEmoji, 78), 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257941DJd.class), new ALambdaS984S0100000_48(receiver, 86));
        receiver.LIZ(C909800Zfr.LIZ(C2257981DJh.class), new ALambdaS984S0100000_48(receiver, 87));
        receiver.LIZ(C909800Zfr.LIZ(C2257971DJg.class), new ALambdaS984S0100000_48(receiver, 88));
        receiver.LIZ(C909800Zfr.LIZ(C2257991DJi.class), new ALambdaS984S0100000_48(receiver, 89));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder receiver = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ(C909800Zfr.LIZ(C2257981DJh.class), new ALambdaS984S0100000_48(receiver, 90));
        receiver.LIZ(C909800Zfr.LIZ(C2257961DJf.class), new ALambdaS984S0100000_48(receiver, 91));
        receiver.LIZ(C909800Zfr.LIZ(C2257951DJe.class), new ALambdaS984S0100000_48(receiver, 92));
        receiver.LIZ(C909800Zfr.LIZ(C2257971DJg.class), new ALambdaS984S0100000_48(receiver, 93));
        receiver.LIZ(C909800Zfr.LIZ(C2257991DJi.class), new ALambdaS984S0100000_48(receiver, 94));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        SocialTabConfigBuilder.SocialTabHolderFactoryRegister holderFactory = (SocialTabConfigBuilder.SocialTabHolderFactoryRegister) obj;
        Intrinsics.checkNotNullParameter(holderFactory, "$this$holderFactory");
        C1D1U<FriendRecommendLabelUserStruct> c1d1u = new C1D1U<FriendRecommendLabelUserStruct>() { // from class: X.1D23
            @Override // X.C1D1U
            public final Enum<?> type() {
                return RecommendUserHolderType.USER;
            }

            @Override // X.C1D1U
            public final String LIZ(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
                Long lValueOf;
                FriendRecommendLabelUserStruct data = friendRecommendLabelUserStruct;
                Intrinsics.checkNotNullParameter(data, "data");
                RelationLabelUser relationLabelUser = data.user;
                if (relationLabelUser != null) {
                    lValueOf = Long.valueOf(relationLabelUser.getUid());
                } else {
                    lValueOf = null;
                }
                return String.valueOf(lValueOf);
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(FriendRecommendLabelUserStruct data1, FriendRecommendLabelUserStruct data2) {
                Intrinsics.checkNotNullParameter(data1, "data1");
                Intrinsics.checkNotNullParameter(data2, "data2");
                return false;
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 18);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj2) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        AFLambdaS407S0000000_48 aFLambdaS407S0000000_482 = get$arr$(53);
        ((ArrayList) holderFactory.LIZ).add(c1d1u);
        LinkedHashMap linkedHashMap = (LinkedHashMap) holderFactory.LIZJ;
        Object arrayList = linkedHashMap.get(FriendRecommendLabelUserStruct.class);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(FriendRecommendLabelUserStruct.class, arrayList);
        }
        Enum<?> enumType = c1d1u.type();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS407S0000000_482, 1);
        ((List) arrayList).add(TuplesKt.to(enumType, aFLambdaS407S0000000_482));
        C1D1U<FriendRecommendLabelUserStruct> c1d1u2 = new C1D1U<FriendRecommendLabelUserStruct>() { // from class: X.1D22
            @Override // X.C1D1U
            public final Enum<?> type() {
                return RecommendUserHolderType.SELF;
            }

            @Override // X.C1D1U
            public final String LIZ(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
                Long lValueOf;
                FriendRecommendLabelUserStruct data = friendRecommendLabelUserStruct;
                Intrinsics.checkNotNullParameter(data, "data");
                RelationLabelUser relationLabelUser = data.user;
                if (relationLabelUser != null) {
                    lValueOf = Long.valueOf(relationLabelUser.getUid());
                } else {
                    lValueOf = null;
                }
                return String.valueOf(lValueOf);
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(FriendRecommendLabelUserStruct data1, FriendRecommendLabelUserStruct data2) {
                Intrinsics.checkNotNullParameter(data1, "data1");
                Intrinsics.checkNotNullParameter(data2, "data2");
                return false;
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 17);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj2) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        AFLambdaS407S0000000_48 aFLambdaS407S0000000_483 = get$arr$(54);
        ((ArrayList) holderFactory.LIZ).add(c1d1u2);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) holderFactory.LIZJ;
        Object arrayList2 = linkedHashMap2.get(FriendRecommendLabelUserStruct.class);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            linkedHashMap2.put(FriendRecommendLabelUserStruct.class, arrayList2);
        }
        Enum<?> enumType2 = c1d1u2.type();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aFLambdaS407S0000000_483, 1);
        ((List) arrayList2).add(TuplesKt.to(enumType2, aFLambdaS407S0000000_483));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        List<Map> eventList = (List) obj;
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        if (!eventList.isEmpty()) {
            for (Map map : eventList) {
                map.put("report_reason", "cold_launch");
                map.put("duration", "0");
                long jLJFF = DataTransferHelperKt.LJFF((String) map.get("hp_enter_timestamp"));
                long jLJFF2 = DataTransferHelperKt.LJFF((String) map.get("hp_absolute_duration"));
                if (jLJFF > 0) {
                    map.put("hp_cold_launch_delay_duration", String.valueOf((System.currentTimeMillis() - jLJFF) - jLJFF2));
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_stay_time", (Map<String, String>) map, "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy", "com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy$realMobLastDiskStayTimeEventList$1", "invoke", "(Ljava/util/List;)V", "0");
            }
        }
        Keva keva = C2208331BOi.LIZ;
        C2208331BOi.LIZ.erase("tab_stay_time_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS407S0000000_48 aFLambdaS407S0000000_48, Object obj) {
        MglFeedCardConfig getConfig = (MglFeedCardConfig) obj;
        Intrinsics.checkNotNullParameter(getConfig, "$this$getConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureInit enable: ");
        sb.append(getConfig.getEnable());
        ALog.i("MglFeedCardDispatcher", StringBuilderCache.release(sb));
        if (getConfig.getEnable()) {
            List<IMglFeedCardLifecycle> list = C2236531CYu.b;
            ((ArrayList) list).add(new C2236541CYv() { // from class: X.1CZr
                @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
                public final void onAppEnterBackground(boolean z) {
                }

                @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
                public final void onDynamicCardOpen() {
                }

                @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
                public final void onDynamicCardSkip() {
                    MglFeedCardStorage.LIZ.put("key_yesterday_skip", Long.valueOf(System.currentTimeMillis()));
                }

                @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
                public final void onDynamicCardDislike() {
                    JSONArray jSONArray;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MglFeedCardStorage mglFeedCardStorage = MglFeedCardStorage.LIZ;
                    mglFeedCardStorage.put("key_yesterday_dislike", Long.valueOf(jCurrentTimeMillis));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dislike timestamp ");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("!!!");
                    ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb2));
                    mglFeedCardStorage.put("key_dislike_count", Integer.valueOf(mglFeedCardStorage.getInt("key_dislike_count", 0) + 1));
                    String string = mglFeedCardStorage.getString("key_dislike_timestamp_data", "");
                    if (string.length() == 0) {
                        ALog.i("MglFeedCardStorageWrapper", "dislike data was empty!!!");
                        jSONArray = new JSONArray();
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dislike data was not empty,data: ");
                        sb3.append(string);
                        sb3.append("!!!");
                        ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb3));
                        jSONArray = new JSONArray(string);
                    }
                    int length = jSONArray.length();
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < length; i++) {
                        long jOptLong = jSONArray.optLong(i);
                        if (C1805100wxt.LIZ(jOptLong, jCurrentTimeMillis)) {
                            if (!DateUtils.LJI(jOptLong, jCurrentTimeMillis)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("this time: ");
                                sb4.append(jCurrentTimeMillis);
                                sb4.append(" lastTime: ");
                                sb4.append(jOptLong);
                                sb4.append(" is not in same day!!!");
                                ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb4));
                                jSONArray2.put(jOptLong);
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("this time: ");
                                sb5.append(jCurrentTimeMillis);
                                sb5.append(" lastTime: ");
                                sb5.append(jOptLong);
                                sb5.append(" is in same day!!!");
                                ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb5));
                            }
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("this timeStamp: ");
                            sb6.append(jOptLong);
                            sb6.append(" is out of seven day!!!");
                            ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb6));
                        }
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("this time: ");
                    sb7.append(jCurrentTimeMillis);
                    sb7.append(" add 2 storage!!!");
                    ALog.i("MglFeedCardStorageWrapper", StringBuilderCache.release(sb7));
                    jSONArray2.put(jCurrentTimeMillis);
                    MglFeedCardStorage.LIZ.put("key_dislike_timestamp_data", jSONArray2.toString());
                }

                @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
                public final void onFeedDynamicRequestResult(MglFeedCardResult cardResult) {
                    Intrinsics.checkNotNullParameter(cardResult, "cardResult");
                }
            });
            ((ArrayList) list).add(MglFeedCardEventHandler.a);
        }
        if (getConfig.getForceInsert()) {
            ((ArrayList) C2236531CYu.b).add(C2236781CZt.a);
        }
        return Unit.INSTANCE;
    }
}
