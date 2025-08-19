package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC1587520rIx;
import X.AbstractC1588420rKP;
import X.AbstractC19783912Ly;
import X.AbstractC269400AaN;
import X.AbstractC311190C1q;
import X.C063I;
import X.C09WV;
import X.C09Y7;
import X.C09ZV;
import X.C09ZX;
import X.C0A5V;
import X.C0A68;
import X.C0ABJ;
import X.C0AED;
import X.C0AEF;
import X.C0AQ5;
import X.C0AR0;
import X.C0ARH;
import X.C0AT4;
import X.C0AZ5;
import X.C0AZ6;
import X.C0AZG;
import X.C0AZH;
import X.C0AZW;
import X.C0B2E;
import X.C0BBM;
import X.C0C07;
import X.C0C5M;
import X.C0C62;
import X.C0C7H;
import X.C0C7S;
import X.C0PRG;
import X.C0PS0;
import X.C0PSX;
import X.C0PWP;
import X.C0PWW;
import X.C0Q6W;
import X.C12M5;
import X.C1430760nE7;
import X.C1458430nwk;
import X.C1459980nzF;
import X.C1465310o7q;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1473720oLP;
import X.C1473730oLQ;
import X.C1473740oLR;
import X.C1473750oLS;
import X.C1473760oLT;
import X.C1473770oLU;
import X.C1473870oLe;
import X.C1473900oLh;
import X.C1577000r1z;
import X.C1579790r6U;
import X.C15842062b;
import X.C1621630sBy;
import X.C1627220sKz;
import X.C1713006gX;
import X.C17Y4;
import X.C2059707vM;
import X.C21223317um;
import X.C21248617yr;
import X.C23532093v;
import X.C2431209Xv;
import X.C2431409Xx;
import X.C2447509bi;
import X.C2450909cG;
import X.C2467609ex;
import X.C2478509gi;
import X.C2478709gk;
import X.C2494609jJ;
import X.C2507509lO;
import X.C2514009mR;
import X.C2522409nn;
import X.C2533109pW;
import X.C2536909q8;
import X.C2549609sB;
import X.C2551509sU;
import X.C2572909vw;
import X.C2573209vz;
import X.C2581409xJ;
import X.C2581609xL;
import X.C2582309xS;
import X.C2585809y1;
import X.C2586009y3;
import X.C260450A2m;
import X.C266820AQz;
import X.C268680AYd;
import X.C268910AZa;
import X.C268930AZc;
import X.C269310AaE;
import X.C269390AaM;
import X.C269410AaO;
import X.C269430AaQ;
import X.C269520AaZ;
import X.C269530Aaa;
import X.C269690Aaq;
import X.C269730Aau;
import X.C269750Aaw;
import X.C269780Aaz;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C270270Abm;
import X.C271160AdD;
import X.C271170AdE;
import X.C271290AdQ;
import X.C285990B2s;
import X.C288100BAv;
import X.C289910BHu;
import X.C298690BgW;
import X.C306580BtF;
import X.C307620Buv;
import X.C307640Bux;
import X.C309360Bxj;
import X.C312290C5w;
import X.C313420CAf;
import X.C648850PQi;
import X.C650330PWa;
import X.C652340PbZ;
import X.C920010ZwK;
import X.C936650aNA;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1459660nyj;
import X.InterfaceC1585630rFu;
import X.InterfaceC269330AaG;
import X.InterfaceC269820Ab3;
import X.InterfaceC270600AcJ;
import X.InterfaceC271390Ada;
import X.InterfaceC309910Byc;
import X.InterfaceC649360PSh;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.anchorlink.network.model.MultiChannelData;
import com.bytedance.android.live.anchorlink.utils.MultiChannelOptManager;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.broadcast.api.gamepromote.GameStageType;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveAnchorLinkSettingFragment;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.GamePropInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.PropListInfo;
import com.bytedance.android.live.broadcast.model.GetInteractGiftPoolResponse;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.opengame.network.GetUserPropInfoResponse;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfRuntime;
import com.bytedance.android.live.broadcastgame.view.InteractGameFeedbackDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.model.api.GetDressPageListResponse;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchGuessResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchHotWordsResponse;
import com.bytedance.android.live.ktv.common.model.api.MidiSkinList;
import com.bytedance.android.live.ktv.common.model.api.TagList;
import com.bytedance.android.live.ktv.common.model.api.WearMidiSkinResponse;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackViewModel;
import com.bytedance.android.live.ktv.common.search.viewmodel.CommonSearchViewModel;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.banner.KtvActivityLinkResponse;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.GetPositionPanelResponse;
import com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget;
import com.bytedance.android.live.liveinteract.hamlet.model.GetXplayInitInfoResponse;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkInviteListFragmentV2;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PaidExplainCardInfoResponse;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.liveinteract.revenue.guestlink.GuestLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.PunchInfo;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.api.SelfDisciplinePunchInfoResponse;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarMultiSceneGamePlayBehavior;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.impl.miniappaudience.privatemsg.AudiencePrivateMsgContextService;
import com.bytedance.android.live.profit.scoreboard.ScoreboardImClient;
import com.bytedance.android.live.profit.scoreboard.dto.GameToolCounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.IGameToolCounterMessage;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.live.soloktv.model.EnterRtChorusRoomSource;
import com.bytedance.android.live.soloktv.model.GetPersonalKtvResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeAnchorGetSongInfoResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeTabListResponse;
import com.bytedance.android.live.soloktv.view.SoloKtvMvModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.backupsei.core.BackupSeiProducer2;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceRecommendItem;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetLatestInteractResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.chatroom.publicscreen.GamePublicScreenPlugin;
import com.bytedance.android.livesdk.chatroom.replay.paid.ReplayInnerPaidTicketService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.UidPreloadRequest;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.EnterRoomAuthCompactManager;
import com.bytedance.android.livesdk.chatroom.ui.ToastMessageController;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.PopularCardIconModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.AddWatchLaterData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.AddWatchLaterResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.CancelWatchLaterData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.CancelWatchLaterResponse;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelData;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelResponse;
import com.bytedance.android.livesdk.dislike.preload.loader.watchlater.LongPanelWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.android.livesdk.interactivity.comment.share.InteractivityShareAppLogger;
import com.bytedance.android.livesdk.interactivity.comment.share.InteractivitySharePresenter;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.AIAutoReplyPublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.LiteInteractionPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.RoomIntroV2PublicScreenPlugin;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.BusinessSwitchState;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.OpenKtvComponentResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateAudienceAddSongSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateMultiChorusSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.FinishMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.JoinMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.KtvMultiChorusSyncData;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.LeaveMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.MultiChorusCommonContent;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.MultiChorusUpdateMessage;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.StartSingMultiChorusContent;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.AudienceAddSongSettingChangedContent;
import com.bytedance.android.livesdk.message.model.AudienceMultiChorusSettingChangedContent;
import com.bytedance.android.livesdk.message.model.ChorusMidiRank;
import com.bytedance.android.livesdk.message.model.IKtvMessage;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.KtvWeeklySingingHotRankPosMessage;
import com.bytedance.android.livesdk.message.model.LinkmicEcologyMessage;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OpenKtvComponentContent;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.PaidLiveTicketSaleManager;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.locallife.tempo2.node.FontResource;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import me.drakeet.multitype.Items;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS889S0100000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C2582309xS c2582309xS, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2582309xS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C266820AQz c266820AQz, int i) {
        super(1);
        this.$t = i;
        this.l0 = c266820AQz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C0AR0 c0ar0, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0ar0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C0AZW c0azw, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0azw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C269390AaM c269390AaM, int i) {
        super(1);
        this.$t = i;
        this.l0 = c269390AaM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C269690Aaq c269690Aaq, int i) {
        super(1);
        this.$t = i;
        this.l0 = c269690Aaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InterfaceC269820Ab3 interfaceC269820Ab3, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC269820Ab3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InterfaceC270600AcJ interfaceC270600AcJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC270600AcJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C285990B2s c285990B2s, int i) {
        super(1);
        this.$t = i;
        this.l0 = c285990B2s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C0BBM c0bbm, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0bbm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AbstractC311190C1q abstractC311190C1q, int i) {
        super(1);
        this.$t = i;
        this.l0 = abstractC311190C1q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C920010ZwK c920010ZwK, int i) {
        super(1);
        this.$t = i;
        this.l0 = c920010ZwK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InterfaceC1459660nyj interfaceC1459660nyj, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1459660nyj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473720oLP c1473720oLP, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473720oLP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473730oLQ c1473730oLQ, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473730oLQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473740oLR c1473740oLR, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473740oLR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473750oLS c1473750oLS, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473750oLS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473770oLU c1473770oLU, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473770oLU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473870oLe c1473870oLe, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473870oLe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS889S0100000_5(C12M5 c12m5, C12M5<KtvComponentSetting> c12m52) {
        super(1);
        this.$t = c12m52;
        this.l0 = c12m5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AiDownloadPredictor aiDownloadPredictor, int i) {
        super(1);
        this.$t = i;
        this.l0 = aiDownloadPredictor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(MultiChannelOptManager multiChannelOptManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiChannelOptManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(FeedItem feedItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(IRoomMessage iRoomMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoomMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ScreenLiveAnchorLinkSettingFragment screenLiveAnchorLinkSettingFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = screenLiveAnchorLinkSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LiveGamePromoteView liveGamePromoteView, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveGamePromoteView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(OpenPlatformPerfRuntime openPlatformPerfRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = openPlatformPerfRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InteractGameFeedbackDialog interactGameFeedbackDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactGameFeedbackDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(BaseFirstLevelTabFragment baseFirstLevelTabFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseFirstLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvMusicFeedbackViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(CommonSearchViewModel commonSearchViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = commonSearchViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AdjustGuestPositionDialog adjustGuestPositionDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = adjustGuestPositionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LinkResultDialogFragmentV2 linkResultDialogFragmentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkResultDialogFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(HamletAvatarWidget hamletAvatarWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = hamletAvatarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(BaseTalkInviteListFragmentV2 baseTalkInviteListFragmentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseTalkInviteListFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LinkInviteListWidget linkInviteListWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkInviteListWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiLinkVoiceBaseGuestLinkWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(GuestBattleWidget guestBattleWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = guestBattleWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(GuestLinkWidget guestLinkWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = guestLinkWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(QuickInteractWidget quickInteractWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = quickInteractWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(SelfDisciplineWidget selfDisciplineWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = selfDisciplineWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InteractEmojiPanelPresenter interactEmojiPanelPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactEmojiPanelPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LinkPkUserInfoCenter linkPkUserInfoCenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkPkUserInfoCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(BasePkAudienceInviteListFragment basePkAudienceInviteListFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = basePkAudienceInviteListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(SoloKtvOrderSongViewModel soloKtvOrderSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = soloKtvOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(SoloKtvMvModel soloKtvMvModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = soloKtvMvModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(BackupSeiProducer2 backupSeiProducer2, int i) {
        super(1);
        this.$t = i;
        this.l0 = backupSeiProducer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LiveRoomEnvProvider liveRoomEnvProvider, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveRoomEnvProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(GamePublicScreenPlugin gamePublicScreenPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = gamePublicScreenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ReplayInnerPaidTicketService replayInnerPaidTicketService, int i) {
        super(1);
        this.$t = i;
        this.l0 = replayInnerPaidTicketService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(UidPreloadRequest uidPreloadRequest, int i) {
        super(1);
        this.$t = i;
        this.l0 = uidPreloadRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(EnterRoomAuthCompactManager enterRoomAuthCompactManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = enterRoomAuthCompactManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ToastMessageController toastMessageController, int i) {
        super(1);
        this.$t = i;
        this.l0 = toastMessageController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(PopularCardIconModel popularCardIconModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = popularCardIconModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ChatChannelManager chatChannelManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatChannelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AIAutoReplyPublicScreenPlugin aIAutoReplyPublicScreenPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = aIAutoReplyPublicScreenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LiteInteractionPlugin liteInteractionPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = liteInteractionPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(RoomIntroV2PublicScreenPlugin roomIntroV2PublicScreenPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomIntroV2PublicScreenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(BaseOrderSongViewModel baseOrderSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvDressViewModel ktvDressViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvDressViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ChorusWidget chorusWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = chorusWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentAnchorLogicWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvComponentAudienceLogicWidget ktvComponentAudienceLogicWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentAudienceLogicWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentTopBarControlContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvComponentUIWidget ktvComponentUIWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentUIWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvRoomContainerBaseWidget ktvRoomContainerBaseWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomContainerBaseWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvRoomCardWidget ktvRoomCardWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvRoomAnchorController ktvRoomAnchorController, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomAnchorController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(KtvRoomViewModel ktvRoomViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(MultiChorusViewModel multiChorusViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiChorusViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(MultiChorusWidget multiChorusWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = multiChorusWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(RealTimeChorusAnchorWidget realTimeChorusAnchorWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = realTimeChorusAnchorWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(DrawRoomListModel drawRoomListModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = drawRoomListModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent, int i) {
        super(1);
        this.$t = i;
        this.l0 = audienceAddSongSettingChangedContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ChorusMidiRank chorusMidiRank, int i) {
        super(1);
        this.$t = i;
        this.l0 = chorusMidiRank;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(IKtvMessage iKtvMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = iKtvMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InteractiveSongUserInfo interactiveSongUserInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactiveSongUserInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(PaidLiveTicketSaleManager paidLiveTicketSaleManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = paidLiveTicketSaleManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(Room room, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LivePreviewLabelWidget livePreviewLabelWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = livePreviewLabelWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(IMessage iMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS889S0100000_5(List list, List<InteractEntranceCell> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS889S0100000_5(Map map, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS889S0100000_5(Function1 function1, Function1<? super IBaseUser, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS889S0100000_5(Function2 function2, Function2<? super GetMVListResponse, ? super Boolean, Unit> function22) {
        super(1);
        this.$t = function22;
        this.l0 = function2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(AudiencePrivateMsgContextService audiencePrivateMsgContextService, int i) {
        super(1);
        this.$t = i;
        this.l0 = audiencePrivateMsgContextService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ALogger.e(((C0AR0) aLambdaS889S0100000_5.l0).LJ, "接口请求失败", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ALogger.e(((C0AR0) aLambdaS889S0100000_5.l0).LJ, "接口请求失败", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ALogger.e(((C266820AQz) aLambdaS889S0100000_5.l0).LIZLLL, "接口请求失败", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((Function1) aLambdaS889S0100000_5.l0).invoke(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((Function1) aLambdaS889S0100000_5.l0).invoke((C12M5) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((Function1) aLambdaS889S0100000_5.l0).invoke((C12M5) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ExceptionUtils.handleException(((ChorusWidget) aLambdaS889S0100000_5.l0).context, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0).n = ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((KtvComponentAudienceLogicWidget) aLambdaS889S0100000_5.l0).l = ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((KtvComponentUIWidget) aLambdaS889S0100000_5.l0).bi();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((MultiChorusWidget) aLambdaS889S0100000_5.l0).getClass();
        MultiChorusWidget.wh((Boolean) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((MultiChorusWidget) aLambdaS889S0100000_5.l0).getClass();
        MultiChorusWidget.wh(null, (Boolean) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        GetMVListResponse getMVListResponse = (GetMVListResponse) obj;
        Function2 function2 = (Function2) aLambdaS889S0100000_5.l0;
        if (function2 != null) {
            function2.invoke(getMVListResponse, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ExceptionUtils.handleException(((SelfDisciplineWidget) aLambdaS889S0100000_5.l0).context, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((LinkPkUserInfoCenter) aLambdaS889S0100000_5.l0).f5981m = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((BackupSeiProducer2) aLambdaS889S0100000_5.l0).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ScoreboardImClient scoreboardImClient, int i) {
        super(1);
        this.$t = i;
        this.l0 = scoreboardImClient;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.TOAST_MESSAGE.getIntType(), (ToastMessageController) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        CancelWatchLaterData cancelWatchLaterData = ((CancelWatchLaterResponse) obj).b;
        if (cancelWatchLaterData != null) {
            ((C0AR0) aLambdaS889S0100000_5.l0).LIZJ.invoke(cancelWatchLaterData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((InterfaceC269820Ab3) aLambdaS889S0100000_5.l0).LIZ(true);
        ALogger.e("LiveToolbarPermissionCheckHelper", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C0AQ5 c0aq5 = (C0AQ5) obj;
        if (c0aq5 != null && c0aq5.LIZ == 1) {
            ((Function1) aLambdaS889S0100000_5.l0).invoke(c0aq5);
        } else {
            ((Function1) aLambdaS889S0100000_5.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map<String, String> map = ((C2582309xS) aLambdaS889S0100000_5.l0).LJIIIIZZ;
        if (map != null) {
            sendEvent.putAll(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC269330AaG viewInterface = ((InteractivitySharePresenter) aLambdaS889S0100000_5.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.nS();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener("WebcastAIAutoReplyMessage", (AIAutoReplyPublicScreenPlugin) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener("WebcastRoomIntroMessage", (RoomIntroV2PublicScreenPlugin) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.putAll((Map) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.removeMessageListener((RoomIntroV2PublicScreenPlugin) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map map = (Map) aLambdaS889S0100000_5.l0;
        if (map != null) {
            sendEvent.putAll(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map<String, String> buriedPoint = ((IRoomMessage) aLambdaS889S0100000_5.l0).getBuriedPoint();
        if (buriedPoint != null) {
            sendEvent.putAll(buriedPoint);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C270270Abm c270270Abm = (C270270Abm) obj;
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS889S0100000_5.l0;
        Context context = c270270Abm.LIZ;
        C652340PbZ c652340PbZ = c270270Abm.LIZIZ;
        baseOrderSongViewModel.Oa0(context, c652340PbZ.LIZ, null, c652340PbZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL(), "cut_api_fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0).W.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String str = (String) obj;
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0;
        ktvComponentOrderSongViewModel.tl1(str, ktvComponentOrderSongViewModel.U);
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel2 = (KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0;
        ktvComponentOrderSongViewModel2.tl1(str, ktvComponentOrderSongViewModel2.V);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        TagList tagList;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null) {
            GetDressPageListResponse getDressPageListResponse = (GetDressPageListResponse) c12m5.LIZJ;
            MutableLiveData<TagList> mutableLiveData = ((KtvDressViewModel) aLambdaS889S0100000_5.l0).a;
            if (getDressPageListResponse != null) {
                tagList = getDressPageListResponse.getTagList();
            } else {
                tagList = null;
            }
            mutableLiveData.setValue(tagList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MidiSkinList midiSkinList;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null) {
            GetDressPageListResponse getDressPageListResponse = (GetDressPageListResponse) c12m5.LIZJ;
            MutableLiveData<MidiSkinList> mutableLiveData = ((KtvDressViewModel) aLambdaS889S0100000_5.l0).b;
            if (getDressPageListResponse != null) {
                midiSkinList = getDressPageListResponse.getMidiSkinList();
            } else {
                midiSkinList = null;
            }
            mutableLiveData.setValue(midiSkinList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL(), "cut_api_success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL(), "cut_api_fail");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, ((C2585809y1) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).b, 15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, ((C2585809y1) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).b, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C2586009y3 ktvStageHideLyricsSwitchChanged = ((IKtvMessage) aLambdaS889S0100000_5.l0).getKtvStageHideLyricsSwitchChanged();
        if (ktvStageHideLyricsSwitchChanged != null) {
            z = ktvStageHideLyricsSwitchChanged.b;
        } else {
            z = false;
        }
        return C269730Aau.LIZ(setState, false, false, z, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        if (((C312290C5w) obj).LIZ == 9) {
            ((KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0).Jg("function_switch", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        C269780Aaz c269780Aaz = (C269780Aaz) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (c269780Aaz != null) {
            ((KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0).Kg(c269780Aaz);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C269750Aaw c269750Aaw = (C269750Aaw) obj;
        if (c269750Aaw != null) {
            Float f = c269750Aaw.LIZ;
            if (f != null) {
                f.floatValue();
            }
            Integer num = c269750Aaw.LIZIZ;
            if (num != null) {
                num.intValue();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C269750Aaw c269750Aaw = (C269750Aaw) obj;
        if (c269750Aaw != null) {
            Float f = c269750Aaw.LIZ;
            if (f != null) {
                f.floatValue();
            }
            Integer num = c269750Aaw.LIZIZ;
            if (num != null) {
                num.intValue();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean open;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent = (AudienceAddSongSettingChangedContent) aLambdaS889S0100000_5.l0;
        if (audienceAddSongSettingChangedContent != null) {
            open = audienceAddSongSettingChangedContent.getOpen();
        } else {
            open = false;
        }
        return C269730Aau.LIZ(setState, open, false, false, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C2586009y3 ktvStageHideLyricsSwitchChanged = ((IKtvMessage) aLambdaS889S0100000_5.l0).getKtvStageHideLyricsSwitchChanged();
        if (ktvStageHideLyricsSwitchChanged != null) {
            z = ktvStageHideLyricsSwitchChanged.b;
        } else {
            z = false;
        }
        return C269730Aau.LIZ(setState, false, false, z, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        KtvRoomAnchorController ktvRoomAnchorController = (KtvRoomAnchorController) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        ktvRoomAnchorController.LJIIJ((List) C1579790r6U.LIZIZ(abstractC1443570nYm));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MultiChannelInfo multiChannelInfo;
        MultiChannelData multiChannelData = (MultiChannelData) obj;
        if (multiChannelData != null && (multiChannelInfo = multiChannelData.multiChannel) != null) {
            ((MultiChannelOptManager) aLambdaS889S0100000_5.l0).LJI.setValue(multiChannelInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        if (((C0C5M) obj).LIZ == 0) {
            MultiChorusViewModel multiChorusViewModel = ((MultiChorusWidget) aLambdaS889S0100000_5.l0).h;
            if (multiChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel = null;
            }
            multiChorusViewModel.Yk1();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, ((C2585809y1) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).b, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.ROOM_TICKET_MESSAGE.getIntType(), (PaidLiveTicketSaleManager) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        RoomViewStats viewStats;
        String displayLong;
        String subtitle = (String) obj;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Room room = (Room) aLambdaS889S0100000_5.l0;
        if (room == null || (viewStats = room.getViewStats()) == null || (displayLong = viewStats.getDisplayLong()) == null) {
            return "";
        }
        return displayLong;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String prompt = (String) obj;
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        ((Function2) aLambdaS889S0100000_5.l0).invoke(prompt, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_strategy_init", (Map) aLambdaS889S0100000_5.l0, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((KtvMusicFeedbackViewModel) aLambdaS889S0100000_5.l0).LJ.setValue(Boolean.FALSE);
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        NextLiveData<List<IssueCategory>> nextLiveData = ((KtvMusicFeedbackViewModel) aLambdaS889S0100000_5.l0).LIZLLL;
        List<IssueCategory> listLIZ = KotlinTypeUtilsKt.LIZ(((TalkRoomFeedbackIssues) ((C12M5) obj).LIZJ).getIssueCategories());
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        nextLiveData.setValue(listLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        KtvSearchHotWordsResponse ktvSearchHotWordsResponse;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (ktvSearchHotWordsResponse = (KtvSearchHotWordsResponse) c12m5.LIZJ) != null) {
            ((LiveData) ((CommonSearchViewModel) aLambdaS889S0100000_5.l0).i.getValue()).setValue(ktvSearchHotWordsResponse.getHotWords());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(it) && ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).x) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        LinkmicAudienceRecommendItem linkmicAudienceRecommendItem;
        IAudienceRecommendRoomResponse iAudienceRecommendRoomResponse;
        C12M5 c12m5 = (C12M5) obj;
        LinkResultDialogFragmentV2 linkResultDialogFragmentV2 = (LinkResultDialogFragmentV2) aLambdaS889S0100000_5.l0;
        if (c12m5 != null && (iAudienceRecommendRoomResponse = (IAudienceRecommendRoomResponse) c12m5.LIZJ) != null) {
            linkmicAudienceRecommendItem = iAudienceRecommendRoomResponse.getLinkmicAudienceRecommendItem();
        } else {
            linkmicAudienceRecommendItem = null;
        }
        linkResultDialogFragmentV2.handleRecommendRoomView(linkmicAudienceRecommendItem);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        LinkmicEcologyMessage.XPlayInitContent xPlayInitContent = ((GetXplayInitInfoResponse) ((C12M5) obj).LIZJ).b;
        if (xPlayInitContent != null) {
            ((HamletAvatarWidget) aLambdaS889S0100000_5.l0).Bh(xPlayInitContent, true, false, !C0C7H.LJIIJ().LJIIL());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ContributeShowResponse.OwnerHonorInfo ownerHonorInfo;
        C0AZ5 viewInterface;
        ContributeShowResponse.ResponseData data = ((ContributeShowResponse) obj).getData();
        if (data != null && (ownerHonorInfo = data.getOwnerHonorInfo()) != null && (viewInterface = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface.onFetchGuestHonorSuccess(ownerHonorInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFetchGuestHonorFailed(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFetchInteractEntranceFailed(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.GIFT_ICON_FLASH.getKey(), (QuickInteractWidget) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ContributeShowResponse.OwnerHonorInfo ownerHonorInfo;
        C0AZ6 viewInterface;
        ContributeShowResponse.ResponseData data = ((ContributeShowResponse) obj).getData();
        if (data != null && (ownerHonorInfo = data.getOwnerHonorInfo()) != null && (viewInterface = ((InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface.onFetchGuestHonorSuccess(ownerHonorInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFetchGuestHonorFailed(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFetchInteractEntranceFailed(throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IFollowPair iFollowPair = (IFollowPair) obj;
        InteractEmojiPanelPresenter interactEmojiPanelPresenter = (InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0;
        interactEmojiPanelPresenter.c = false;
        C0AZ6 viewInterface = interactEmojiPanelPresenter.getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(iFollowPair, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair");
            viewInterface.onFollowOperationSuccess(iFollowPair);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        InteractEmojiPanelPresenter interactEmojiPanelPresenter = (InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0;
        interactEmojiPanelPresenter.c = false;
        C0AZ6 viewInterface = interactEmojiPanelPresenter.getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFollowOperationFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C1430760nE7 response = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((Function1) aLambdaS889S0100000_5.l0).invoke(response.data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IFollowPair iFollowPair = (IFollowPair) obj;
        InteractEmojiPanelPresenter interactEmojiPanelPresenter = (InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0;
        interactEmojiPanelPresenter.c = false;
        C0AZ6 viewInterface = interactEmojiPanelPresenter.getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(iFollowPair, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair");
            viewInterface.onFollowOperationSuccess(iFollowPair);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        InteractEmojiPanelPresenter interactEmojiPanelPresenter = (InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0;
        interactEmojiPanelPresenter.c = false;
        C0AZ6 viewInterface = interactEmojiPanelPresenter.getViewInterface();
        if (viewInterface != null) {
            viewInterface.onFollowOperationFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C268930AZc.LIZIZ("AudiencePrivateMsgContextService", "request /webcast/microapp/private_msg_tab/show/ fail", (Throwable) obj);
        ((AudiencePrivateMsgContextService) aLambdaS889S0100000_5.l0).getClass();
        AudiencePrivateMsgContextService.LJI();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SoloKtvOrderSongViewModel) aLambdaS889S0100000_5.l0).e = ((GetPersonalKtvResponse) it.LIZJ).getSungSongCount();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        SoloKtvMvModel soloKtvMvModel = (SoloKtvMvModel) aLambdaS889S0100000_5.l0;
        soloKtvMvModel.LJIIIIZZ = false;
        soloKtvMvModel.LIZJ.invoke(null);
        ALogger.i("MvControlTabWrapper", "getMVList error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), (GamePublicScreenPlugin) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.ROOM_AUTH_INTERVENTION_MESSAGE.getIntType(), (EnterRoomAuthCompactManager) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(ToolbarMultiSceneGamePlayBehavior toolbarMultiSceneGamePlayBehavior, int i) {
        super(1);
        this.$t = i;
        this.l0 = toolbarMultiSceneGamePlayBehavior;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        AiDownloadPredictor aiDownloadPredictor = (AiDownloadPredictor) aLambdaS889S0100000_5.l0;
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            C0AED c0aedLIZIZ = C0AEF.LIZIZ((ToolbarGameInfo) it2.next());
            if (aiDownloadPredictor.LIZIZ(c0aedLIZIZ)) {
                arrayList.add(c0aedLIZIZ);
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ((AiDownloadPredictor) aLambdaS889S0100000_5.l0).getClass();
        jSONObject.put("user_id", HostProxy.getHostService().getUserService().getCurrentUser().getId());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ("explain_card_get_download_list_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        Long l = ((C2450909cG) ((C12M5) obj).LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        JSONObject jSONObjectPut = jSONObject.put("room_like_count", jLongValue);
        InterfaceC1459660nyj interfaceC1459660nyj = (InterfaceC1459660nyj) aLambdaS889S0100000_5.l0;
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZIZ(jSONObjectPut));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C09WV c09wv;
        C09Y7 c09y7LJIILJJIL;
        IMessage msg = (IMessage) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((msg instanceof C09WV) && (c09y7LJIILJJIL = (c09wv = (C09WV) msg).LJIILJJIL()) != null && c09y7LJIILJJIL.LIZIZ() == 0) {
            ((PopularCardIconModel) aLambdaS889S0100000_5.l0).LJII(new C1627220sKz(c09wv.LJIILJJIL().LIZ(), false));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String str;
        AddWatchLaterData addWatchLaterData = ((AddWatchLaterResponse) obj).b;
        if (addWatchLaterData == null || (str = addWatchLaterData.c) == null) {
            str = "";
        }
        if (str.length() > 0) {
            ToastUtil.centerToast(str);
        }
        if (addWatchLaterData != null) {
            ((C0AR0) aLambdaS889S0100000_5.l0).LIZJ.invoke(addWatchLaterData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<LongPanelWidget> list;
        ArrayList arrayList = new ArrayList();
        LongPanelData longPanelData = ((LongPanelResponse) obj).b;
        if (longPanelData != null && (list = longPanelData.b) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        ((C266820AQz) aLambdaS889S0100000_5.l0).LIZIZ.invoke(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.ROOM_GROUP_CHANNEL_NOTIFY.getIntType(), (ChatChannelManager) aLambdaS889S0100000_5.l0);
        int intType = MessageType.ANCHOR_CHANNEL_SYNC.getIntType();
        ChatChannelManager chatChannelManager = (ChatChannelManager) aLambdaS889S0100000_5.l0;
        if ((it instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) it) != null) {
            iWRDSMessageManager.addWRDSMessageListener(intType, chatChannelManager);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        AbstractC1587520rIx it = (AbstractC1587520rIx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Long l = ((C269390AaM) aLambdaS889S0100000_5.l0).LIZ;
        long jLJIILLIIL = it.LJIILLIIL();
        if (l != null && l.longValue() == jLJIILLIIL) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473750oLS c1473750oLS = (C1473750oLS) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C09ZV) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473750oLS.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExceptionUtils.handleException(C1621630sBy.LJI(), it);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moveOrderedSongToOtherRoom, addSong exception.");
        sb.append(", invoke class :");
        sb.append(List.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExceptionUtils.handleException(C1621630sBy.LJI(), it);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("orderPlayAllSong, addSong exception.");
        sb.append(", invoke class :");
        sb.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        ((KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0).f6689X.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("want_to_sing_song_list, failure, logId=");
        sb.append(C269830Ab4.LIZJ(error));
        sb.append("  msg = ");
        sb.append(error.getMessage());
        C0A68.LIZ("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473760oLT c1473760oLT = (C1473760oLT) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C09ZX) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473760oLT.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null) {
            WearMidiSkinResponse wearMidiSkinResponse = (WearMidiSkinResponse) c12m5.LIZJ;
            ((KtvDressViewModel) aLambdaS889S0100000_5.l0).c.setValue(wearMidiSkinResponse.getMidiSkinInfo());
            KtvContext.L1.getClass();
            C0PWP.LJI().xl1().setValue(wearMidiSkinResponse.getMidiSkinInfo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        IChorusInfo chorusInfo;
        IPlayModeInfoResponse iPlayModeInfoResponse = (IPlayModeInfoResponse) ((C12M5) obj).LIZJ;
        if (iPlayModeInfoResponse != null && (linkmicPlayModeInfo = iPlayModeInfoResponse.getLinkmicPlayModeInfo()) != null && (chorusInfo = linkmicPlayModeInfo.getChorusInfo()) != null) {
            ChorusViewModel chorusViewModel = ((ChorusWidget) aLambdaS889S0100000_5.l0).b;
            if (chorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                chorusViewModel = null;
            }
            ChorusInfo chorusInfo2 = (ChorusInfo) chorusInfo;
            chorusViewModel.b.setValue(chorusInfo2);
            C269520AaZ.LIZ.LIZIZ = chorusInfo2;
        }
        C269520AaZ.LIZLLL();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473740oLR c1473740oLR = (C1473740oLR) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C09ZV) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473740oLR.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRealTimeChorusSwitch error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.d("KtvComponentAnchorLogicWidget", StringBuilderCache.release(sb));
        ((C269690Aaq) aLambdaS889S0100000_5.l0).LJ.accept(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean open;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent = ((IKtvMessage) aLambdaS889S0100000_5.l0).getAudienceAddSongSettingChangedContent();
        if (audienceAddSongSettingChangedContent != null) {
            open = audienceAddSongSettingChangedContent.getOpen();
        } else {
            open = false;
        }
        return C269730Aau.LIZ(setState, open, false, false, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean open;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AudienceMultiChorusSettingChangedContent audienceMultiChorusSettingChangedContent = ((IKtvMessage) aLambdaS889S0100000_5.l0).getAudienceMultiChorusSettingChangedContent();
        if (audienceMultiChorusSettingChangedContent != null) {
            open = audienceMultiChorusSettingChangedContent.getOpen();
        } else {
            open = false;
        }
        return C269730Aau.LIZ(setState, false, open, false, false, 29);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473770oLU c1473770oLU = (C1473770oLU) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C09ZX) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473770oLU.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean audienceSingEnable = ((UpdateAudienceAddSongSettingResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAudienceSingEnable();
        if (audienceSingEnable != null) {
            zBooleanValue = audienceSingEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C269730Aau.LIZ(setState, zBooleanValue, false, false, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean audienceSingEnable;
        boolean multiChorusSwitch;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        OpenKtvComponentContent openKtvComponentContent = ((IKtvMessage) aLambdaS889S0100000_5.l0).getOpenKtvComponentContent();
        boolean z = false;
        if (openKtvComponentContent != null) {
            audienceSingEnable = openKtvComponentContent.getAudienceSingEnable();
        } else {
            audienceSingEnable = false;
        }
        OpenKtvComponentContent openKtvComponentContent2 = ((IKtvMessage) aLambdaS889S0100000_5.l0).getOpenKtvComponentContent();
        if (openKtvComponentContent2 != null) {
            multiChorusSwitch = openKtvComponentContent2.getMultiChorusSwitch();
        } else {
            multiChorusSwitch = false;
        }
        OpenKtvComponentContent openKtvComponentContent3 = ((IKtvMessage) aLambdaS889S0100000_5.l0).getOpenKtvComponentContent();
        if (openKtvComponentContent3 != null) {
            z = openKtvComponentContent3.d;
        }
        return C269730Aau.LIZ(setState, audienceSingEnable, multiChorusSwitch, z, false, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473720oLP c1473720oLP = (C1473720oLP) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C2431209Xv) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473720oLP.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean open;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AudienceMultiChorusSettingChangedContent audienceMultiChorusSettingChangedContent = ((IKtvMessage) aLambdaS889S0100000_5.l0).getAudienceMultiChorusSettingChangedContent();
        if (audienceMultiChorusSettingChangedContent != null) {
            open = audienceMultiChorusSettingChangedContent.getOpen();
        } else {
            open = false;
        }
        return C269730Aau.LIZ(setState, false, open, false, false, 29);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean audienceSingEnable = ((UpdateAudienceAddSongSettingResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAudienceSingEnable();
        if (audienceSingEnable != null) {
            zBooleanValue = audienceSingEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C269730Aau.LIZ(setState, zBooleanValue, false, false, false, 30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(response, (C12M5<KtvComponentSetting>) 172));
        }
        Boolean audienceSingEnable = ((UpdateAudienceAddSongSettingResponse) response.LIZJ).getAudienceSingEnable();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(audienceSingEnable, bool)) {
            ToastUtil.centerToast(R.string.__res_0x7f119dc8);
        }
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAudienceAddSongSetting fail, logId=");
        sb.append(C269830Ab4.LIZJ(it));
        ALogger.e("KSongSettingViewModel", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean multiChorusEnable = ((UpdateMultiChorusSettingResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getMultiChorusEnable();
        if (multiChorusEnable != null) {
            zBooleanValue = multiChorusEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C269730Aau.LIZ(setState, false, zBooleanValue, false, false, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(response, (C12M5<KtvComponentSetting>) 175));
        }
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMultiChorusSetting fail, logId=");
        sb.append(C269830Ab4.LIZJ(it));
        ALogger.e("KSongSettingViewModel", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = ((C2467609ex) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return C269730Aau.LIZ(setState, false, false, zBooleanValue, false, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(response, (C12M5<KtvComponentSetting>) 178));
        }
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C1473730oLQ c1473730oLQ = (C1473730oLQ) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject = new JSONObject();
        Map<String, Integer> map = ((C2431409Xx) ((ExtraResponse) obj).LIZJ).a;
        if (map != null) {
            jSONObject.put("data", new JSONObject(map));
        }
        c1473730oLQ.LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type = HIDE_LYRICS_SUBTITLE_OPEN, updateKTVComponentSetting fail, logId=");
        sb.append(C269830Ab4.LIZJ(it));
        ALogger.e("KSongSettingViewModel", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String strLJIIIZ;
        Pair pair = (Pair) obj;
        if (pair != null && !TextUtils.isEmpty((CharSequence) pair.getSecond())) {
            KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS889S0100000_5.l0;
            C0C62 c0c62LJI = C309360Bxj.LJI(ktvComponentUIWidget);
            if (c0c62LJI == null || (strLJIIIZ = c0c62LJI.LJIIIZ()) == null) {
                strLJIIIZ = "ksong_convenient";
            }
            ktvComponentUIWidget.Wh((Integer) pair.getFirst(), strLJIIIZ, (String) pair.getSecond());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        int size;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSongListChangeObserver chorusSelectedSongList onValueChanged size ");
        Intrinsics.checkNotNull(abstractC1443570nYm);
        List list = (List) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        C269310AaE.LIZ("KtvComponentUIWidget", StringBuilderCache.release(sb));
        ((KtvComponentUIWidget) aLambdaS889S0100000_5.l0).bi();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC1162704Zy<Float> interfaceC1162704ZyZk1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyZk1 = c650330PWaLIZ.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(Float.valueOf(((KtvComponentUIWidget) aLambdaS889S0100000_5.l0).vh()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        View view = (View) aLambdaS889S0100000_5.l0;
        KtvContext.L1.getClass();
        int i = 8;
        if (C0PWP.LIZJ(8) || C0PWP.LIZJ(32)) {
            i = 0;
        }
        view.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skipCurrentSong error:");
        sb.append(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIJJ());
        ALogger.i("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL(), "cut_api_fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendByIM, "$this$inviteFriendByIM");
        C0C7S.LIZJ(inviteFriendByIM, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName(), ((KtvRoomContainerBaseWidget) aLambdaS889S0100000_5.l0).getMRoom(), true, true, true, false, "", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Pair pair;
        String strLJIIIZ;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        if (abstractC1443570nYm != null && (pair = (Pair) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null && !TextUtils.isEmpty((CharSequence) pair.getSecond())) {
            KtvRoomCardWidget ktvRoomCardWidget = (KtvRoomCardWidget) aLambdaS889S0100000_5.l0;
            C0C62 c0c62LJI = C309360Bxj.LJI(ktvRoomCardWidget);
            if (c0c62LJI == null || (strLJIIIZ = c0c62LJI.LJIIIZ()) == null) {
                strLJIIIZ = "ktv_convenient";
            }
            ktvRoomCardWidget.th(strLJIIIZ, (Integer) pair.getFirst(), (String) pair.getSecond(), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = ((C2507509lO) ((ExtraResponse) obj).LIZJ).a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("orderId", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on request success, data=");
        sb.append(jSONObject);
        C1465310o7q.LJFF("CreatePropUsageOrderMethod", StringBuilderCache.release(sb));
        ((C1473900oLh) aLambdaS889S0100000_5.l0).LJIIZILJ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendFeedbackMessage exception: ");
        sb.append(((Throwable) obj).getStackTrace());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomAnchorController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("followSinger exception.");
        sb.append(", invoke class :");
        sb.append(KtvRoomViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        KtvMicLabelAnimData setState = (KtvMicLabelAnimData) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return KtvMicLabelAnimData.copy$default(setState, false, null, null, null, Integer.valueOf((int) ((KtvWeeklySingingHotRankPosMessage) ((IMessage) aLambdaS889S0100000_5.l0)).c), null, false, null, null, 495, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        MultiChorusViewModel multiChorusViewModel = (MultiChorusViewModel) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        multiChorusViewModel.f6773m = (InterfaceC649360PSh) C1579790r6U.LIZIZ(abstractC1443570nYm);
        InterfaceC649360PSh interfaceC649360PSh = ((MultiChorusViewModel) aLambdaS889S0100000_5.l0).f6773m;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), ((MultiChorusViewModel) aLambdaS889S0100000_5.l0).n, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinMultiChorus failed ");
        sb.append(th.getMessage());
        C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveMultiChorus failed ");
        sb.append(th.getMessage());
        C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            C298690BgW.f.getClass();
            C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
            if (c298690BgWLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c298690BgWLIZ.e.LIZ(c298690BgWLIZ, C298690BgW.g[1])) != null) {
                interfaceC1162304Zu.setValue(Boolean.FALSE);
            }
        } else {
            ((MultiChorusWidget) aLambdaS889S0100000_5.l0).getClass();
            MultiChorusWidget.wh(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiChorusPrepareApply failed ");
        sb.append(((Throwable) obj).getMessage());
        C0A68.LIZ("SingleBroadcastMultiChorusStrategy", StringBuilderCache.release(sb));
        ((InterfaceC270600AcJ) aLambdaS889S0100000_5.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        double dDoubleValue;
        Double doubleOrNull;
        Double doubleOrNull2;
        ChorusMidiRank it = (ChorusMidiRank) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String midiScore = ((ChorusMidiRank) aLambdaS889S0100000_5.l0).getMidiScore();
        double dDoubleValue2 = 0.0d;
        if (midiScore != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(midiScore)) != null) {
            dDoubleValue = doubleOrNull2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        String midiScore2 = it.getMidiScore();
        if (midiScore2 != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(midiScore2)) != null) {
            dDoubleValue2 = doubleOrNull.doubleValue();
        }
        return Integer.valueOf(Double.compare(dDoubleValue, dDoubleValue2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C0AZH c0azh = (C0AZH) obj;
        if (Intrinsics.areEqual(((OpenPlatformPerfRuntime) aLambdaS889S0100000_5.l0).i, c0azh.LIZ) && Intrinsics.areEqual(((OpenPlatformPerfRuntime) aLambdaS889S0100000_5.l0).h, c0azh.LIZIZ)) {
            ((OpenPlatformPerfRuntime) aLambdaS889S0100000_5.l0).LIZLLL(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        FeedItem it = (FeedItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getRoom().getId() == ((FeedItem) aLambdaS889S0100000_5.l0).getRoom().getId()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        FeedItem it = (FeedItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getRoom().getId() == ((FeedItem) aLambdaS889S0100000_5.l0).getRoom().getId()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        JSONObject fontResourceItem = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(fontResourceItem, "fontResourceItem");
        String url = fontResourceItem.optString("url");
        if (url != null && url.length() != 0) {
            List list = (List) aLambdaS889S0100000_5.l0;
            Intrinsics.checkNotNullExpressionValue(url, "url");
            list.add(url);
        }
        Intrinsics.checkNotNullExpressionValue(url, "url");
        String strOptString = fontResourceItem.optString("local");
        Intrinsics.checkNotNullExpressionValue(strOptString, "fontResourceItem.optStri…_CSS_FONT_FACE_SRC_LOCAL)");
        return new FontResource(url, strOptString);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String totalUserStr;
        RoomStats stats;
        String subtitle = (String) obj;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本场累计观看人次 ");
        Room room = (Room) aLambdaS889S0100000_5.l0;
        if (room == null || (stats = room.getStats()) == null || (totalUserStr = stats.getTotalUserStr()) == null) {
            totalUserStr = "";
        }
        sb.append(totalUserStr);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS889S0100000_5 r3, java.lang.Object r4) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.l0
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L29
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell r0 = (com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell) r0
            java.util.List<java.lang.String> r0 = r0.f5710m
            if (r0 == 0) goto Lf
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto Lf
            if (r1 != 0) goto L2a
        L29:
            r2 = 1
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS889S0100000_5.invoke$22(kotlin.jvm.internal.ALambdaS889S0100000_5, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (!((MusicPanel) it.getFirst()).getMusic().LJJIJIIJIL(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (!((MusicPanel) it.getFirst()).getMusic().LJJIJIIJIL(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z = true;
        if (!((MusicPanel) ((Pair) obj).getFirst()).getMusic().LJJIJIIJIL(((MusicPanel) aLambdaS889S0100000_5.l0).getMusic())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        if (((MusicPanel) ((Pair) obj).getFirst()).getMusic().LJIILIIL() == ((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        if (((MusicPanel) ((Pair) obj).getFirst()).getMusic().LJIILIIL() == ((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((MusicPanel) it.getFirst()).getMusic().LJIILIIL() == ((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((MusicPanel) it.getFirst()).getMusic().LJIILIIL() == ((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        if (((MusicPanel) ((Pair) obj).getFirst()).getMusic().LJIILIIL() == ((MusicPanel) aLambdaS889S0100000_5.l0).getMusic().LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        KtvSearchGuessResponse ktvSearchGuessResponse;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (ktvSearchGuessResponse = (KtvSearchGuessResponse) c12m5.LIZJ) != null) {
            CommonSearchViewModel commonSearchViewModel = (CommonSearchViewModel) aLambdaS889S0100000_5.l0;
            List<GuessWord> guessList = ktvSearchGuessResponse.getGuessList();
            if (guessList != null) {
                Iterator<T> it = guessList.iterator();
                while (it.hasNext()) {
                    ((GuessWord) it.next()).setImprId(ktvSearchGuessResponse.getImprId());
                }
            }
            ((LiveData) commonSearchViewModel.h.getValue()).setValue(ktvSearchGuessResponse.getGuessList());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            ((AdjustGuestPositionDialog) aLambdaS889S0100000_5.l0).currentUserPosition = ((GetPositionPanelResponse) data).getUserPosition();
            ((AdjustGuestPositionDialog) aLambdaS889S0100000_5.l0).guestInfoMap = ((GetPositionPanelResponse) c12m5.LIZJ).getPositionMap();
            ((AdjustGuestPositionDialog) aLambdaS889S0100000_5.l0).initData(((GetPositionPanelResponse) c12m5.LIZJ).getPositionMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMessageManager it = (IMessageManager) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addMessageListener(MessageType.LIVE_MATRIX_ENTRANCE_MESSAGE.getKey(), (HamletAvatarWidget) aLambdaS889S0100000_5.l0);
        it.addMessageListener(MessageType.LINKER.getIntType(), (HamletAvatarWidget) aLambdaS889S0100000_5.l0);
        it.addMessageListener(MessageType.LINK_MIC_BIG_EVENT.getIntType(), (HamletAvatarWidget) aLambdaS889S0100000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IMiddlewareHostSocial.InviteFriendsConfig inviteFriendByIM = (IMiddlewareHostSocial.InviteFriendsConfig) obj;
        Intrinsics.checkNotNullParameter(inviteFriendByIM, "$this$inviteFriendByIM");
        C0C7S.LIZJ(inviteFriendByIM, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getNickName(), (IRoom) aLambdaS889S0100000_5.l0, false, true, false, false, "", "");
        inviteFriendByIM.setUserListFilter(AFLambdaS357S0000000_5.get$arr$(14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS889S0100000_5.l0).sk(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPaidInfoBeforeApply failed ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        ToastUtil.centerToast(R.string.__res_0x7f11991a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ArrayList arrayList;
        String idString;
        List<ILinkmicGuestLinkUser> list = ((IGuestLinkChannelInfo) obj).b;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IBaseUser iBaseUser = ((ILinkmicGuestLinkUser) it.next()).b;
                if (iBaseUser == null || (idString = iBaseUser.getIdString()) == null) {
                    idString = "";
                }
                arrayList.add(idString);
            }
        } else {
            arrayList = null;
        }
        ((GuestLinkWidget) aLambdaS889S0100000_5.l0).dataCenter.lambda$put$1("data_guest_link_changed_list", arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        PaidExplainCardInfoResponse paidExplainCardInfoResponse;
        IPaidLinkmicExplainCardInfo iPaidLinkmicExplainCardInfo;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (paidExplainCardInfoResponse = (PaidExplainCardInfoResponse) c12m5.LIZJ) != null && Intrinsics.areEqual(paidExplainCardInfoResponse.a, Boolean.TRUE) && (iPaidLinkmicExplainCardInfo = paidExplainCardInfoResponse.b) != null) {
            ((C0AZW) aLambdaS889S0100000_5.l0).LJJJJLL(iPaidLinkmicExplainCardInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        SelfDisciplineWidget selfDisciplineWidget = (SelfDisciplineWidget) aLambdaS889S0100000_5.l0;
        if (!selfDisciplineWidget.hasCallStartIfNeed) {
            selfDisciplineWidget.hasCallStartIfNeed = true;
            Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
            Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
            selfDisciplineWidget.startIfNeededForAnchor(numLIZ.intValue(), "back_up");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS889S0100000_5.l0;
        liveGamePromoteView.u = false;
        LoadingStatusView loadingStatusView = liveGamePromoteView.f5593t;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = liveGamePromoteView.f5593t;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(loadingStatusView2);
        }
        TextView textView = ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).s;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPromoteList error ");
        sb.append(th.getMessage());
        FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<ILinkmicEntranceList> entrancePosList;
        C0AZ6 viewInterface;
        List<ILinkmicInteractEntrance> entranceList;
        C0AZ6 viewInterface2;
        C12M5 c12m5 = (C12M5) obj;
        IInteractEntranceResponse iInteractEntranceResponse = (IInteractEntranceResponse) c12m5.LIZJ;
        if (iInteractEntranceResponse != null && (entranceList = iInteractEntranceResponse.getEntranceList()) != null && (viewInterface2 = ((InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface2.onFetchInteractEntranceSuccess(entranceList);
        }
        IInteractEntranceResponse iInteractEntranceResponse2 = (IInteractEntranceResponse) c12m5.LIZJ;
        if (iInteractEntranceResponse2 != null && (entrancePosList = iInteractEntranceResponse2.getEntrancePosList()) != null && (viewInterface = ((InteractEmojiPanelPresenter) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface.onFetchEntranceListSuccess(entrancePosList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String str = ((LinkPkUserInfoCenter) aLambdaS889S0100000_5.l0).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 Background failed ");
        sb.append(throwable);
        ALogger.e(str, StringBuilderCache.release(sb));
        ALogger.stacktrace(6, ((LinkPkUserInfoCenter) aLambdaS889S0100000_5.l0).b, throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", ((C2447509bi) c12m5.LIZJ).b);
        jSONObject.put("logID", c12m5.logId);
        InterfaceC1459660nyj interfaceC1459660nyj = (InterfaceC1459660nyj) aLambdaS889S0100000_5.l0;
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZIZ(jSONObject));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String str = ((LinkPkUserInfoCenter) aLambdaS889S0100000_5.l0).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSignalV1 Foreground failed ");
        sb.append(throwable);
        ALogger.e(str, StringBuilderCache.release(sb));
        ALogger.stacktrace(6, ((LinkPkUserInfoCenter) aLambdaS889S0100000_5.l0).b, throwable.getStackTrace());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get icon background data fail, error: ");
        sb.append(th);
        C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload text poster image fail, error: ");
        sb.append(th);
        C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS889S0100000_5.l0;
        if (function1 != null) {
            function1.invoke(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", ((C2447509bi) c12m5.LIZJ).b);
        jSONObject.put("logID", c12m5.logId);
        InterfaceC1459660nyj interfaceC1459660nyj = (InterfaceC1459660nyj) aLambdaS889S0100000_5.l0;
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZIZ(jSONObject));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ((Function1) aLambdaS889S0100000_5.l0).invoke(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRecommendKtvLiveRoom error message == ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ALogger.i("GlobalDSLMap", "update is_landscape.");
        ((LiveRoomEnvProvider) aLambdaS889S0100000_5.l0).LIZLLL.put("is_landscape", Boolean.valueOf(!((Boolean) obj).booleanValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<? extends Episode> list = ((ReplayVideoInfoApi.EpisodeInfoResponseData) response.data).c;
        if (list != null && (!list.isEmpty())) {
            ((List) aLambdaS889S0100000_5.l0).addAll(list);
        }
        T t2 = response.data;
        ((ReplayVideoInfoApi.EpisodeInfoResponseData) t2).c = (List) aLambdaS889S0100000_5.l0;
        return (ReplayVideoInfoApi.EpisodeInfoResponseData) t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = new ReplayVideoInfoApi.EpisodeInfoResponseData();
        DATA data = response.LIZJ;
        if (((C0ABJ) data).LIZ == 3 && ((C0ABJ) data).LIZJ != null) {
            Episode episode = ((C0ABJ) data).LIZJ;
            Intrinsics.checkNotNull(episode);
            episodeInfoResponseData.c = CollectionsKt__CollectionsKt.mutableListOf(episode);
        }
        return episodeInfoResponseData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        ALogger.e(((ReplayInnerPaidTicketService) aLambdaS889S0100000_5.l0).a, (Throwable) obj);
        ((ReplayInnerPaidTicketService) aLambdaS889S0100000_5.l0).b.onNext(Boolean.FALSE);
        ((ReplayInnerPaidTicketService) aLambdaS889S0100000_5.l0).b.onComplete();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            C285990B2s c285990B2s = (C285990B2s) aLambdaS889S0100000_5.l0;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                c285990B2s.getClass();
                int i = feedItem.type;
                if (i == 1 || i == 2) {
                    C0B2E c0b2e = feedItem.item;
                    if (c0b2e instanceof Room) {
                        Intrinsics.checkNotNull(c0b2e, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                        Room room = (Room) c0b2e;
                        room.setLog_pb(feedItem.logPb);
                        User owner = room.getOwner();
                        if (owner != null) {
                            owner.setLogPb(feedItem.logPb);
                        }
                        room.setRequestId(feedItem.resId);
                        room.isFromRecommendCard = feedItem.isRecommendCard;
                        room.liveReason = feedItem.liveReason;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C2582309xS c2582309xS;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Iterator it = ((List) aLambdaS889S0100000_5.l0).iterator();
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = ProfileManager.VERSION;
            if (!zHasNext) {
                break;
            }
            C2581409xJ c2581409xJ = (C2581409xJ) it.next();
            String str2 = c2581409xJ.LIZ;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2581409xJ.LIZ);
                sb.append("_status");
                String strRelease = StringBuilderCache.release(sb);
                List<C2582309xS> list = c2581409xJ.LIZIZ;
                if (list == null || (c2582309xS = (C2582309xS) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !c2582309xS.LJII) {
                    str = "0";
                }
                sendEvent.put(strRelease, str);
            }
            if (Intrinsics.areEqual(c2581409xJ.LIZ, "micro_app")) {
                z = true;
            }
        }
        if (z) {
            sendEvent.put("is_has_mp", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).o = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrderedSongList fail,");
        sb.append(it.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long jLongValue;
        boolean zBooleanValue;
        C12M5 res = (C12M5) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (!TextUtils.isEmpty(((C0A5V) res.LIZJ).d)) {
            ToastUtil.centerToast(((C0A5V) res.LIZJ).d);
        }
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS889S0100000_5.l0;
        Long l = ((C0A5V) res.LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean bool = ((C0A5V) res.LIZJ).c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        baseOrderSongViewModel.jl1(jLongValue, ((C0A5V) res.LIZJ).e, zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long jLongValue;
        boolean zBooleanValue;
        C12M5 res = (C12M5) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (!TextUtils.isEmpty(((C0A5V) res.LIZJ).d)) {
            ToastUtil.centerToast(((C0A5V) res.LIZJ).d);
        }
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS889S0100000_5.l0;
        Long l = ((C0A5V) res.LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean bool = ((C0A5V) res.LIZJ).c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        baseOrderSongViewModel.jl1(jLongValue, ((C0A5V) res.LIZJ).e, zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        KtvActivityLinkResponse ktvActivityLinkResponse;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (ktvActivityLinkResponse = (KtvActivityLinkResponse) c12m5.LIZJ) != null) {
            BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS889S0100000_5.l0;
            Map<Long, LabelBannerUrl> bannerUrl_links = ktvActivityLinkResponse.getBannerUrl_links();
            if (bannerUrl_links != null && !bannerUrl_links.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Long, LabelBannerUrl> entry : bannerUrl_links.entrySet()) {
                    linkedHashMap.put(String.valueOf(entry.getKey().longValue()), entry.getValue());
                }
                baseOrderSongViewModel.f6686t.setValue(linkedHashMap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        List list = (List) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (list != null) {
            ChorusWidget chorusWidget = (ChorusWidget) aLambdaS889S0100000_5.l0;
            C307620Buv.f.getClass();
            if (C269530Aaa.LJ()) {
                chorusWidget.getClass();
                ArrayList arrayList = new ArrayList();
                if (list.size() >= 5) {
                    int i = 0;
                    do {
                        arrayList.add(list.get(i));
                        i++;
                    } while (i < 5);
                } else {
                    arrayList.addAll(list);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needDownloadList count: ");
                sb.append(arrayList.size());
                C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    KtvMusicManager.LJ(KtvMusicManager.LIZ, (MusicPanel) it.next(), chorusWidget.e, false, null, false, 24);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean audienceSingEnable = ((KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAudienceSingEnable();
        boolean zBooleanValue2 = false;
        if (audienceSingEnable != null) {
            zBooleanValue = audienceSingEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean multiChorusSwitch = ((KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getMultiChorusSwitch();
        KtvComponentSetting ktvComponentSetting = (KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ;
        boolean z = ktvComponentSetting.e;
        Boolean bool = ktvComponentSetting.f;
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        return C269730Aau.LIZ(setState, zBooleanValue, multiChorusSwitch, z, zBooleanValue2, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        ALogger.d("KtvComponentAnchorLogicWidget", "updateRealTimeChorusSwitch success");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m5, (C12M5<KtvComponentSetting>) 150));
        }
        if (!((C2585809y1) c12m5.LIZJ).b && ((C269690Aaq) aLambdaS889S0100000_5.l0).LIZIZ == 1) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
            }
        }
        ((C269690Aaq) aLambdaS889S0100000_5.l0).LJ.accept(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean audienceSingEnable = ((OpenKtvComponentResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAudienceSingEnable();
        boolean zBooleanValue5 = false;
        if (audienceSingEnable != null) {
            zBooleanValue = audienceSingEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean multiChorusEnable = ((OpenKtvComponentResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getMultiChorusEnable();
        if (multiChorusEnable != null) {
            zBooleanValue2 = multiChorusEnable.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Boolean autoOpenChallenge = ((OpenKtvComponentResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAutoOpenChallenge();
        if (autoOpenChallenge != null) {
            zBooleanValue3 = autoOpenChallenge.booleanValue();
        } else {
            zBooleanValue3 = false;
        }
        Boolean bool = ((OpenKtvComponentResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).e;
        if (bool != null) {
            zBooleanValue4 = bool.booleanValue();
        } else {
            zBooleanValue4 = false;
        }
        Boolean bool2 = ((OpenKtvComponentResponse) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).f;
        if (bool2 != null) {
            zBooleanValue5 = bool2.booleanValue();
        }
        setState.getClass();
        return new C269730Aau(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = (KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0;
        int i = ((C312290C5w) obj).LIZ;
        ktvComponentAnchorLogicWidget.getClass();
        if (i == 9) {
            z = true;
        } else {
            z = false;
        }
        ktvComponentAnchorLogicWidget.Bh(!z);
        if (z) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
                ktvComponentAnchorLogicWidget.Jg("function_switch", false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zBooleanValue;
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean audienceSingEnable = ((KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getAudienceSingEnable();
        boolean zBooleanValue2 = false;
        if (audienceSingEnable != null) {
            zBooleanValue = audienceSingEnable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean multiChorusSwitch = ((KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ).getMultiChorusSwitch();
        KtvComponentSetting ktvComponentSetting = (KtvComponentSetting) ((C12M5) aLambdaS889S0100000_5.l0).LIZJ;
        boolean z = ktvComponentSetting.e;
        Boolean bool = ktvComponentSetting.f;
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        return C269730Aau.LIZ(setState, zBooleanValue, multiChorusSwitch, z, zBooleanValue2, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MusicPanel musicPanelLJ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.getTag();
        if (tag == BusinessSwitchState.MULTI_CHORUS) {
            C0PSX.LJI(((KtvComponentTopBarControlContainer) aLambdaS889S0100000_5.l0).getContext(), true, 2);
            MusicPanel musicPanelLJ2 = C0PSX.LJ();
            if (musicPanelLJ2 != null) {
                KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aLambdaS889S0100000_5.l0;
                C271160AdD c271160AdD = C298690BgW.f;
                ALambdaS478S0200000_5 aLambdaS478S0200000_5 = new ALambdaS478S0200000_5(ktvComponentTopBarControlContainer, musicPanelLJ2, 30);
                AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = AFLambdaS357S0000000_5.get$arr$(102);
                c271160AdD.getClass();
                C271160AdD.LJFF(musicPanelLJ2, aLambdaS478S0200000_5, aFLambdaS357S0000000_5);
                if (!C0PSX.LIZIZ(musicPanelLJ2)) {
                    C271170AdE.LJ(musicPanelLJ2, "request_tab", "join_chorus");
                }
            }
        } else if (tag == BusinessSwitchState.NOT_SING && (musicPanelLJ = C0PSX.LJ()) != null) {
            KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer2 = (KtvComponentTopBarControlContainer) aLambdaS889S0100000_5.l0;
            C271160AdD c271160AdD2 = C298690BgW.f;
            ALambdaS478S0200000_5 aLambdaS478S0200000_52 = new ALambdaS478S0200000_5(ktvComponentTopBarControlContainer2, musicPanelLJ, 31);
            AFLambdaS357S0000000_5 aFLambdaS357S0000000_52 = AFLambdaS357S0000000_5.get$arr$(103);
            c271160AdD2.getClass();
            C271160AdD.LJI(musicPanelLJ, aLambdaS478S0200000_52, aFLambdaS357S0000000_52);
            if (!C0PSX.LIZIZ(musicPanelLJ)) {
                C271170AdE.LJ(musicPanelLJ, "request_tab", "leave_chorus");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String ktvStageMicPosTagText;
        String highScoreSongCountFlex;
        Integer numValueOf;
        KtvMicLabelAnimData setState = (KtvMicLabelAnimData) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InteractiveSongUserInfo interactiveSongUserInfo = (InteractiveSongUserInfo) aLambdaS889S0100000_5.l0;
        String idString = null;
        if (interactiveSongUserInfo != null) {
            ktvStageMicPosTagText = interactiveSongUserInfo.getKtvStageMicPosTagText();
        } else {
            ktvStageMicPosTagText = null;
        }
        InteractiveSongUserInfo interactiveSongUserInfo2 = (InteractiveSongUserInfo) aLambdaS889S0100000_5.l0;
        if (interactiveSongUserInfo2 != null) {
            highScoreSongCountFlex = interactiveSongUserInfo2.getHighScoreSongCountFlex();
        } else {
            highScoreSongCountFlex = null;
        }
        InteractiveSongUserInfo interactiveSongUserInfo3 = (InteractiveSongUserInfo) aLambdaS889S0100000_5.l0;
        if (interactiveSongUserInfo3 != null) {
            numValueOf = Integer.valueOf(interactiveSongUserInfo3.getKtvLyricTextFlex());
        } else {
            numValueOf = null;
        }
        InteractiveSongUserInfo interactiveSongUserInfo4 = (InteractiveSongUserInfo) aLambdaS889S0100000_5.l0;
        if (interactiveSongUserInfo4 != null) {
            idString = interactiveSongUserInfo4.getIdString();
        }
        return KtvMicLabelAnimData.copy$default(setState, true, ktvStageMicPosTagText, numValueOf, idString, null, Boolean.TRUE, false, highScoreSongCountFlex, null, 336, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChorusSetting failed ");
        sb.append(th.getMessage());
        C0AZG.LIZ("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        RealTimeChorusAnchorWidget realTimeChorusAnchorWidget = (RealTimeChorusAnchorWidget) aLambdaS889S0100000_5.l0;
        realTimeChorusAnchorWidget.F = realTimeChorusAnchorWidget.Li();
        String message = th.getMessage();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, message);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "GetChorusSettingFailed", 0, null, jSONObject, 88);
        C648850PQi.LJIIIIZZ(0, 0, 0, ((RealTimeChorusAnchorWidget) aLambdaS889S0100000_5.l0).F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            DrawRoomListModel drawRoomListModel = (DrawRoomListModel) aLambdaS889S0100000_5.l0;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                feedItem.pullType = 2;
                drawRoomListModel.getClass();
                DrawRoomListModel.LJIIIIZZ(feedItem);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            DrawRoomListModel drawRoomListModel = (DrawRoomListModel) aLambdaS889S0100000_5.l0;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                feedItem.pullType = 2;
                drawRoomListModel.getClass();
                DrawRoomListModel.LJIIIIZZ(feedItem);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            DrawRoomListModel drawRoomListModel = (DrawRoomListModel) aLambdaS889S0100000_5.l0;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                feedItem.pullType = 2;
                drawRoomListModel.getClass();
                DrawRoomListModel.LJIIIIZZ(feedItem);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Room room;
        LabelInfo labelInfo;
        LabelInfo labelInfo2;
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            Room room2 = ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).p;
            if (room2 != null && room2.assistLabel == null && room2 != null) {
                ILabelInfo.Companion.getClass();
                ILabelInfo.Companion.getClass();
                LabelInfo labelInfo3 = new LabelInfo(0L, 0L, null, null, null, null);
                labelInfo3.setLabelType(ILabelInfo.Companion.getTYPE_PAID_LIVE_ASSIST());
                room2.assistLabel = labelInfo3;
            }
            Room room3 = ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).p;
            if ((room3 == null || (labelInfo2 = room3.assistLabel) == null || labelInfo2.getLabelType() != ILabelInfo.Companion.getTYPE_PAID_LIVE_ASSIST()) && (room = ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).p) != null && (labelInfo = room.assistLabel) != null) {
                labelInfo.setLabelType(ILabelInfo.Companion.getTYPE_PAID_LIVE_ASSIST());
            }
            ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).G = str;
        } else {
            ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).G = "";
        }
        ((LivePreviewLabelWidget) aLambdaS889S0100000_5.l0).ui();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C2478709gk c2478709gk;
        Unit unit;
        String strOptString;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (c2478709gk = (C2478709gk) c12m5.LIZJ) != null) {
            List<String> list = c2478709gk.c;
            C288100BAv c288100BAv = null;
            List<String> list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(c2478709gk.b).optJSONArray("feedback");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("text")) != null) {
                                arrayList.add(strOptString);
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.n.int79", "gfeetag1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c2478709gk.c = arrayList;
                list2 = arrayList;
            }
            C288100BAv c288100BAv2 = ((InteractGameFeedbackDialog) aLambdaS889S0100000_5.l0).adapter;
            if (c288100BAv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c288100BAv = c288100BAv2;
            }
            c288100BAv.b = list2;
            c288100BAv.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Integer numValueOf;
        C2059707vM c2059707vM = (C2059707vM) obj;
        Map<Integer, C271290AdQ> map = c2059707vM.LIZ;
        if (map != null && !map.isEmpty()) {
            Map<Integer, C271290AdQ> map2 = c2059707vM.LIZ;
            InterfaceC271390Ada commonOrderSongViewModel = ((BaseFirstLevelTabFragment) aLambdaS889S0100000_5.l0).getCommonOrderSongViewModel();
            if (commonOrderSongViewModel != null) {
                numValueOf = Integer.valueOf(commonOrderSongViewModel.ls0());
            } else {
                numValueOf = null;
            }
            C271290AdQ c271290AdQ = map2.get(numValueOf);
            if (c271290AdQ != null && c271290AdQ.LIZIZ == ((BaseFirstLevelTabFragment) aLambdaS889S0100000_5.l0).getFirstLevelTab().getValue()) {
                ((BaseFirstLevelTabFragment) aLambdaS889S0100000_5.l0).checkDefaultSelectedSecondLevelTab(c271290AdQ.LIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C0ARH c0arh;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (c0arh = (C0ARH) c941030aUE.data) != null) {
            AnchorLinkmicUserSettings anchorLinkmicUserSettings = c0arh.LIZ;
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.ANCHOR_LINK_IS_TURN_ON;
            Boolean boolValueOf = Boolean.valueOf(anchorLinkmicUserSettings.isTurnOn);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.ANCHOR_LINK_ACCEPT_MULTI_LINKMIC;
            Boolean boolValueOf2 = Boolean.valueOf(anchorLinkmicUserSettings.acceptMultiAnchorLink);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.ANCHOR_LINK_ACCEPT_NOT_FOLLOWER_INVITE;
            Boolean boolValueOf3 = Boolean.valueOf(anchorLinkmicUserSettings.acceptNotFollowerInvite);
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
            PluginProperty<Boolean> pluginProperty4 = C0C07.LLIL;
            Boolean boolValueOf4 = Boolean.valueOf(anchorLinkmicUserSettings.allowGiftToOtherAnchors);
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf4);
        }
        ((ScreenLiveAnchorLinkSettingFragment) aLambdaS889S0100000_5.l0).zV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Collection onlineUserList;
        String idString;
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenterFV = ((BaseTalkInviteListFragmentV2) aLambdaS889S0100000_5.l0).FV();
        boolean z = true;
        if (iLinkUserInfoCenterFV != null && (onlineUserList = iLinkUserInfoCenterFV.getOnlineUserList()) != null) {
            if ((onlineUserList instanceof Collection) && onlineUserList.isEmpty()) {
                z = false;
            } else {
                Iterator it = onlineUserList.iterator();
                while (it.hasNext()) {
                    IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, uid)) {
                        break;
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean z;
        List onlineUserList;
        String idString;
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        ILinkUserInfoCenter iLinkUserInfoCenter = (ILinkUserInfoCenter) ((LinkInviteListWidget) aLambdaS889S0100000_5.l0).F.getValue();
        if (iLinkUserInfoCenter == null || (onlineUserList = iLinkUserInfoCenter.getOnlineUserList()) == null || ((onlineUserList instanceof Collection) && onlineUserList.isEmpty())) {
            z = true;
        } else {
            Iterator it = onlineUserList.iterator();
            while (it.hasNext()) {
                IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, uid)) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<ILinkmicInteractEntrance> bannerList;
        C0AZ5 viewInterface;
        List<ILinkmicEntranceList> entrancePosList;
        C0AZ5 viewInterface2;
        List<ILinkmicInteractEntrance> entranceList;
        C0AZ5 viewInterface3;
        C12M5 c12m5 = (C12M5) obj;
        IInteractEntranceResponse iInteractEntranceResponse = (IInteractEntranceResponse) c12m5.LIZJ;
        if (iInteractEntranceResponse != null && (entranceList = iInteractEntranceResponse.getEntranceList()) != null && (viewInterface3 = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface3.onFetchInteractEntranceSuccess(entranceList);
        }
        IInteractEntranceResponse iInteractEntranceResponse2 = (IInteractEntranceResponse) c12m5.LIZJ;
        if (iInteractEntranceResponse2 != null && (entrancePosList = iInteractEntranceResponse2.getEntrancePosList()) != null && (viewInterface2 = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface2.onFetchEntranceListSuccess(entrancePosList);
        }
        IInteractEntranceResponse iInteractEntranceResponse3 = (IInteractEntranceResponse) c12m5.LIZJ;
        if (iInteractEntranceResponse3 != null && (bannerList = iInteractEntranceResponse3.getBannerList()) != null && (!bannerList.isEmpty()) && (viewInterface = ((AbstractC311190C1q) aLambdaS889S0100000_5.l0).getViewInterface()) != null) {
            viewInterface.onFetchBannerListSuccess(bannerList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        List<PunchInfo> punchInfos = ((SelfDisciplinePunchInfoResponse) c12m5.LIZJ).getPunchInfos();
        if (punchInfos != null && !punchInfos.isEmpty()) {
            List<PunchInfo> punchInfos2 = ((SelfDisciplinePunchInfoResponse) c12m5.LIZJ).getPunchInfos();
            Intrinsics.checkNotNull(punchInfos2);
            PunchInfo punchInfo = punchInfos2.get(0);
            SelfDisciplineContext selfDisciplineContext = ((SelfDisciplineWidget) aLambdaS889S0100000_5.l0).mDataContext;
            if (selfDisciplineContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                selfDisciplineContext = null;
            }
            ((InterfaceC1162304Zu) selfDisciplineContext.h.LIZ(selfDisciplineContext, SelfDisciplineContext.j[5])).setValue(Integer.valueOf(punchInfo.getPunchStatus()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        String idString;
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        LinkPkUserInfoCenter linkPkUserInfoCenterCV = ((BasePkAudienceInviteListFragment) aLambdaS889S0100000_5.l0).CV();
        boolean z = true;
        if (linkPkUserInfoCenterCV != null && (copyOnWriteArrayList = linkPkUserInfoCenterCV.d) != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IBaseUser user = it.next().getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, uid)) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        C268910AZa c268910AZa = (C268910AZa) ((C12M5) obj).LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /webcast/microapp/private_msg_tab/show/ success, data = ");
        sb.append(c268910AZa);
        C268930AZc.LIZJ("AudiencePrivateMsgContextService", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(c268910AZa.getText())) {
            C1469760oF1.j.getClass();
            C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
            if (c1469760oF1LIZ != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ.al1()) != null) {
                interfaceC1162704ZyAl1.setValue(new C23532093v(c268910AZa.getText(), c268910AZa.getNickName(), c268910AZa.getDesc(), c268910AZa.getAvatar(), c268910AZa.LIZJ(), c268910AZa.getSchema(), c268910AZa.LIZIZ(), c268910AZa.LIZ(), c268910AZa.getExtra()));
            }
        } else {
            ((AudiencePrivateMsgContextService) aLambdaS889S0100000_5.l0).getClass();
            AudiencePrivateMsgContextService.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        IGameToolCounterMessage iGameToolCounterMessage = (IGameToolCounterMessage) obj;
        ScoreboardImClient scoreboardImClient = (ScoreboardImClient) aLambdaS889S0100000_5.l0;
        Intrinsics.checkNotNull(iGameToolCounterMessage);
        scoreboardImClient.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process counter message: roundId = ");
        sb.append(iGameToolCounterMessage.getRoundId());
        C21223317um.LIZLLL("ScoreboardImClient", StringBuilderCache.release(sb));
        String miniAppId = iGameToolCounterMessage.getMiniAppId();
        long roundId = iGameToolCounterMessage.getRoundId();
        List<GameToolCounterPlayer> players = iGameToolCounterMessage.getPlayers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(players, 10));
        for (GameToolCounterPlayer gameToolCounterPlayer : players) {
            arrayList.add(new C2522409nn(gameToolCounterPlayer.getRoomId(), gameToolCounterPlayer.getPoint()));
        }
        long updateTime = iGameToolCounterMessage.getUpdateTime();
        iGameToolCounterMessage.getStartTime();
        iGameToolCounterMessage.getExpectFinishTime();
        scoreboardImClient.a.LIZ().onNext(new C17Y4(miniAppId, roundId, arrayList, updateTime));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            C0BBM c0bbm = (C0BBM) aLambdaS889S0100000_5.l0;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                c0bbm.getClass();
                C0BBM.LIZ(feedItem);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MusicPanel musicPanel;
        int iLongValue;
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        DATA data = response.LIZJ;
        SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS889S0100000_5.l0;
        PersonalKaraokeAnchorGetSongInfoResponse personalKaraokeAnchorGetSongInfoResponse = (PersonalKaraokeAnchorGetSongInfoResponse) data;
        MutableLiveData<MusicPanel> mutableLiveData = soloKtvOrderSongViewModel.f;
        KtvMusic song = personalKaraokeAnchorGetSongInfoResponse.getSong();
        if (song != null) {
            int i = 0;
            Object[] objArr = 0;
            String strLIZIZ = song.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "推荐";
            }
            musicPanel = new MusicPanel(song, i, strLIZIZ, objArr == true ? 1 : 0, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 536870902);
        } else {
            musicPanel = null;
        }
        mutableLiveData.setValue(musicPanel);
        Long sungCount = personalKaraokeAnchorGetSongInfoResponse.getSungCount();
        if (sungCount != null) {
            iLongValue = (int) sungCount.longValue();
        } else {
            iLongValue = 0;
        }
        soloKtvOrderSongViewModel.e = iLongValue;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long jLongValue;
        boolean zBooleanValue;
        C12M5 res = (C12M5) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (!TextUtils.isEmpty(((C0A5V) res.LIZJ).d)) {
            ToastUtil.centerToast(((C0A5V) res.LIZJ).d);
        }
        SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS889S0100000_5.l0;
        Long l = ((C0A5V) res.LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean bool = ((C0A5V) res.LIZJ).c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        soloKtvOrderSongViewModel.Yk1(jLongValue, ((C0A5V) res.LIZJ).e, zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long jLongValue;
        boolean zBooleanValue;
        C12M5 res = (C12M5) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (!TextUtils.isEmpty(((C0A5V) res.LIZJ).d)) {
            ToastUtil.centerToast(((C0A5V) res.LIZJ).d);
        }
        SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS889S0100000_5.l0;
        Long l = ((C0A5V) res.LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Boolean bool = ((C0A5V) res.LIZJ).c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        soloKtvOrderSongViewModel.Yk1(jLongValue, ((C0A5V) res.LIZJ).e, zBooleanValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (Lists.notEmpty(((PersonalKaraokeTabListResponse) response.LIZJ).getTabList())) {
            ((SoloKtvOrderSongViewModel) aLambdaS889S0100000_5.l0).d.setValue(((PersonalKaraokeTabListResponse) response.LIZJ).getTabList());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncPersonalKaraokeTabList ;; successCallback ;;  response.data.tabList == ");
            sb.append(((PersonalKaraokeTabListResponse) response.LIZJ).getTabList());
            ALogger.i("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        ArrayList arrayList = new ArrayList();
        List<C2551509sU> list = ((GetInteractGiftPoolResponse) ((C12M5) obj).LIZJ).b;
        if (list != null) {
            for (C2551509sU c2551509sU : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("gift_icon", c2551509sU.e);
                jSONObject.put("gift_name", c2551509sU.c);
                jSONObject.put("gift_value", c2551509sU.d);
                jSONObject.put("sec_gift_id", c2551509sU.b);
                arrayList.add(jSONObject);
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("gift_pool", new JSONArray((Collection) arrayList));
        InterfaceC1459660nyj interfaceC1459660nyj = (InterfaceC1459660nyj) aLambdaS889S0100000_5.l0;
        if (interfaceC1459660nyj != null) {
            interfaceC1459660nyj.LIZ(C1459980nzF.LIZIZ(jSONObjectPut));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        boolean zIsAdmin;
        Object orNull;
        List<String> list;
        User user = (User) obj;
        ALogger.i("GlobalDSLMap", "update user.");
        HashMap<String, Object> map = ((LiveRoomEnvProvider) aLambdaS889S0100000_5.l0).LJ;
        String idString = user.getIdString();
        String str = "";
        if (idString == null) {
            idString = "";
        }
        map.put("user_id", idString);
        HashMap<String, Object> map2 = ((LiveRoomEnvProvider) aLambdaS889S0100000_5.l0).LJ;
        UserAttr userAttr = user.getUserAttr();
        if (userAttr != null) {
            zIsAdmin = userAttr.isAdmin();
        } else {
            zIsAdmin = false;
        }
        map2.put("is_admin", Boolean.valueOf(zIsAdmin));
        HashMap<String, Object> map3 = ((LiveRoomEnvProvider) aLambdaS889S0100000_5.l0).LJ;
        ImageModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb == null || (list = avatarThumb.mUrls) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            orNull = "";
        }
        map3.put("avatar_url", orNull);
        HashMap<String, Object> map4 = ((LiveRoomEnvProvider) aLambdaS889S0100000_5.l0).LJ;
        String nickName = user.getNickName();
        if (nickName != null) {
            str = nickName;
        }
        map4.put("nick_name", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtQQ;
        GamePublicScreenPlugin gamePublicScreenPlugin = (GamePublicScreenPlugin) aLambdaS889S0100000_5.l0;
        ArrayList arrayList = (ArrayList) gamePublicScreenPlugin.e;
        if ((!arrayList.isEmpty()) && (interfaceC1585630rFuLJIILJJIL = gamePublicScreenPlugin.LJIILJJIL()) != null && (interfaceC1162204ZtQQ = interfaceC1585630rFuLJIILJJIL.qQ()) != null && !interfaceC1162204ZtQQ.getValue().booleanValue()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC1588420rKP abstractC1588420rKP = (AbstractC1588420rKP) it.next();
                InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL2 = gamePublicScreenPlugin.LJIILJJIL();
                if (interfaceC1585630rFuLJIILJJIL2 != null) {
                    interfaceC1585630rFuLJIILJJIL2.Y8(abstractC1588420rKP);
                }
            }
            arrayList.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long id;
        Room room;
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        C1713006gX.LIZLLL().getClass();
        RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class);
        WeakReference<Room> weakReference = AudienceVideoResolutionManager.LJIILL;
        if (weakReference != null && (room = weakReference.get()) != null) {
            id = room.getId();
        } else {
            id = -1;
        }
        AudienceVideoResolutionManager.LJIJI = roomRetrofitApi.getRoomInfoByScene(id, "aweme_in_room_refresh").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5((Context) aLambdaS889S0100000_5.l0, 96), 19), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(50), 19));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        C2478509gi c2478509gi = (C2478509gi) c12m5.LIZJ;
        if (c2478509gi != null && (str = c2478509gi.c) != null && !StringsKt__StringsKt.isBlank(str)) {
            Gson gson = GsonHelper.get();
            DATA data = c12m5.LIZJ;
            Intrinsics.checkNotNull(data);
            RoomMessage roomMessageLIZJ = C2572909vw.LIZJ(((C920010ZwK) aLambdaS889S0100000_5.l0).a.LJIIL, ((C2533109pW) GsonProtectorUtils.fromJson(gson, ((C2478509gi) data).c, C2533109pW.class)).LIZ());
            Intrinsics.checkNotNullExpressionValue(roomMessageLIZJ, "getRoomMessage(...)");
            DataCenter dataCenter = ((C920010ZwK) aLambdaS889S0100000_5.l0).a.LJI;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_room_game_extra_status", roomMessageLIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473760oLT c1473760oLT, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473760oLT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        DataCenter dataCenter;
        IMessageManager iMessageManager;
        LiveCommerceTipsWidget liveCommerceTipsWidget = (LiveCommerceTipsWidget) aLambdaS889S0100000_5.l0;
        DataCenter dataCenter2 = liveCommerceTipsWidget.dataCenter;
        if ((dataCenter2 == null || (!liveCommerceTipsWidget.a && !((Boolean) dataCenter2.get("data_hide_screen", (String) Boolean.FALSE)).booleanValue())) && (dataCenter = liveCommerceTipsWidget.dataCenter) != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            C063I value = C15842062b.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String strLIZIZ = value.LIZIZ();
            C2536909q8 c2536909q8 = new C2536909q8();
            CommonMessageData commonMessageData = new CommonMessageData();
            commonMessageData.createTime = LiveNtpUtil.currentTimeMillis();
            commonMessageData.showMsg = true;
            c2536909q8.setBaseMessage(commonMessageData);
            c2536909q8.isLocalInsertMsg = true;
            c2536909q8.setSchema("");
            IText iText = (IText) C21248617yr.LIZLLL(IText.class);
            iText.setDefaultPattern(strLIZIZ);
            TextFormat textFormat = new TextFormat();
            textFormat.setColor("#FFFFFF");
            textFormat.setWeight(400);
            iText.setDefaultFormat(textFormat);
            commonMessageData.setDisplayText(iText);
            RoomNotifyMessageExtra roomNotifyMessageExtra = new RoomNotifyMessageExtra();
            ImageModel imageModel = new ImageModel();
            imageModel.width = 355;
            imageModel.height = 30;
            ArrayList arrayList = new ArrayList();
            arrayList.add("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/xigua_xitongtongzhi888.png_tplv-obj.image");
            arrayList.add("https://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/xigua_xitongtongzhi888.png_tplv-obj.image");
            imageModel.setUrls(arrayList);
            imageModel.setUri("webcast/xigua_xitongtongzhi888.png");
            roomNotifyMessageExtra.LIZLLL(imageModel);
            roomNotifyMessageExtra.LJ(5L);
            c2536909q8.LJIJI(roomNotifyMessageExtra);
            iMessageManager.insertMessage(c2536909q8, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<C2581409xJ> list;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            C2581609xL c2581609xL = (C2581609xL) c941030aUE.data;
            if (c2581609xL != null && (list = c2581609xL.LIZ) != null && !list.isEmpty()) {
                ((InteractivitySharePresenter) aLambdaS889S0100000_5.l0).getClass();
                Items items = new Items();
                for (C2581409xJ c2581409xJ : list) {
                    List<C2582309xS> itemList = c2581409xJ.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(itemList, "itemList");
                    Iterator<T> it = itemList.iterator();
                    while (it.hasNext()) {
                        ((C2582309xS) it.next()).LJIIJJI = c2581409xJ.LIZ;
                    }
                    List<C2582309xS> itemList2 = c2581409xJ.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(itemList2, "itemList");
                    C2582309xS c2582309xS = (C2582309xS) CollectionsKt___CollectionsKt.firstOrNull((List) itemList2);
                    if (c2582309xS != null) {
                        c2582309xS.LJIIL = true;
                    }
                    List<C2582309xS> itemList3 = c2581409xJ.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(itemList3, "itemList");
                    C2582309xS c2582309xS2 = (C2582309xS) CollectionsKt___CollectionsKt.lastOrNull((List) itemList3);
                    if (c2582309xS2 != null) {
                        c2582309xS2.LJIILIIL = true;
                    }
                    items.addAll(c2581409xJ.LIZIZ);
                    items.add(new Object() { // from class: X.0AaH
                    });
                }
                InterfaceC269330AaG viewInterface = ((InteractivitySharePresenter) aLambdaS889S0100000_5.l0).getViewInterface();
                if (viewInterface != null) {
                    viewInterface.Ke(items);
                }
                InteractivityShareAppLogger interactivityShareAppLogger = InteractivityShareAppLogger.LIZ;
                ALambdaS889S0100000_5 aLambdaS889S0100000_52 = new ALambdaS889S0100000_5(list, (List<InteractEntranceCell>) 114);
                interactivityShareAppLogger.getClass();
                C1577000r1z.LIZ("livesdk_room_share_panel_show", aLambdaS889S0100000_52);
            } else {
                InterfaceC269330AaG viewInterface2 = ((InteractivitySharePresenter) aLambdaS889S0100000_5.l0).getViewInterface();
                if (viewInterface2 != null) {
                    viewInterface2.bs();
                }
            }
        } else {
            InterfaceC269330AaG viewInterface3 = ((InteractivitySharePresenter) aLambdaS889S0100000_5.l0).getViewInterface();
            if (viewInterface3 != null) {
                viewInterface3.nS();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<C2494609jJ> list;
        Object next;
        C269410AaO c269410AaO = (C269410AaO) obj;
        if (c269410AaO != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiteInteractionPlugin receive event: ");
            sb.append(c269410AaO);
            C269430AaQ.LIZ(StringBuilderCache.release(sb));
            LiteInteractionPlugin liteInteractionPlugin = (LiteInteractionPlugin) aLambdaS889S0100000_5.l0;
            C260450A2m c260450A2m = c269410AaO.LIZIZ.LIZ.b;
            liteInteractionPlugin.getClass();
            if (c260450A2m != null && (list = c260450A2m.b) != null) {
                for (C2494609jJ c2494609jJ : list) {
                    Iterator it = ((List) liteInteractionPlugin.e.getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((AbstractC269400AaN) next).LIZIZ(c2494609jJ.b)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AbstractC269400AaN abstractC269400AaN = (AbstractC269400AaN) next;
                    if (abstractC269400AaN != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("processor ");
                        sb2.append(abstractC269400AaN.LIZ());
                        sb2.append(" match");
                        C269430AaQ.LIZ(StringBuilderCache.release(sb2));
                        abstractC269400AaN.LIZJ(c269410AaO, c2494609jJ, liteInteractionPlugin.d);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        List<SongUniqueInfo> listHl1;
        if (C0C7H.LJIIJ().LJIIJJI()) {
            C0PS0 c0ps0 = ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).c;
            if (c0ps0 != null) {
                listHl1 = c0ps0.hl1();
            } else {
                listHl1 = null;
            }
            BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS889S0100000_5.l0;
            Iterator it = ((ArrayList) baseOrderSongViewModel.i).iterator();
            while (it.hasNext()) {
                MusicPanel musicPanel = (MusicPanel) it.next();
                if (listHl1 != null) {
                    Iterator<T> it2 = listHl1.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (((SongUniqueInfo) next).getSongId() == musicPanel.getMusic().LJIILIIL()) {
                                if (next != null) {
                                    baseOrderSongViewModel.yY0(musicPanel, false, null);
                                }
                            }
                        }
                    }
                }
            }
            ((ArrayList) ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).i).clear();
        } else if (!((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).isAnchor() && C0C7H.LJIIJ().LJIILJJIL()) {
            ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).if0(false);
        } else if (!((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).isAnchor() && C0C7H.LJIIJ().LJIIL()) {
            ((ArrayList) ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).i).clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Long> nextLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        NextLiveData<Long> nextLiveData2;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        if (Intrinsics.areEqual(C1579790r6U.LIZIZ(abstractC1443570nYm), Boolean.FALSE)) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (nextLiveData2 = value2.b) != null) {
                nextLiveData2.setValue(0L);
            }
            C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
            if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.c) != null) {
                nextLiveData.setValue(0L);
            }
            C0AT4 c0at4 = ((KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0).U;
            c0at4.LIZLLL.setValue(new ArrayList());
            c0at4.LJ.setValue(null);
            c0at4.LIZIZ = false;
            c0at4.LJFF = false;
            C0AT4 c0at42 = ((KtvComponentOrderSongViewModel) aLambdaS889S0100000_5.l0).V;
            c0at42.LIZLLL.setValue(new ArrayList());
            c0at42.LJ.setValue(null);
            c0at42.LIZIZ = false;
            c0at42.LJFF = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        if (C1579790r6U.LIZIZ(abstractC1443570nYm) != null) {
            C269690Aaq c269690Aaq = (C269690Aaq) C1579790r6U.LIZIZ(abstractC1443570nYm);
            if (c269690Aaq != null && c269690Aaq.LIZ) {
                ((KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0).Ch();
            } else {
                C269690Aaq c269690Aaq2 = (C269690Aaq) C1579790r6U.LIZIZ(abstractC1443570nYm);
                if (c269690Aaq2 != null && !c269690Aaq2.LIZ) {
                    KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = (KtvComponentAnchorLogicWidget) aLambdaS889S0100000_5.l0;
                    C269690Aaq c269690Aaq3 = (C269690Aaq) C1579790r6U.LIZIZ(abstractC1443570nYm);
                    ktvComponentAnchorLogicWidget.getClass();
                    if (c269690Aaq3 != null) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d6c);
                        int i = c269690Aaq3.LIZIZ;
                        if (i == 1) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e9d);
                        } else if (i == 8) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d6c);
                        } else if (i == 12) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f2a);
                        }
                        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b1f4, strLJJIII);
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b1f2);
                        Context context = ktvComponentAnchorLogicWidget.context;
                        Intrinsics.checkNotNull(strLJJIIJ);
                        Intrinsics.checkNotNull(strLJJIII2);
                        LiveDialog liveDialogLJFF = C0PSX.LJFF(context, strLJJIIJ, strLJJIII2, new ALambdaS530S0200000_5(ktvComponentAnchorLogicWidget, c269690Aaq3, 3), new ALambdaS836S0100000_5(c269690Aaq3, 9));
                        if (liveDialogLJFF != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLJFF);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$193(kotlin.jvm.internal.ALambdaS889S0100000_5 r5, java.lang.Object r6) {
        /*
            com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData r6 = (com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ktvDressMidiSkinData change, singerId: "
            r1.append(r0)
            java.lang.String r0 = r6.getSingerIdString()
            r1.append(r0)
            java.lang.String r0 = ", songId: "
            r1.append(r0)
            java.lang.Long r0 = r6.getSongId()
            r1.append(r0)
            java.lang.String r0 = ", dressId: "
            r1.append(r0)
            com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo r0 = r6.getDressInfo()
            r3 = 0
            if (r0 == 0) goto Le1
            java.lang.String r0 = r0.getDressId()
        L2e:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KtvRoomViewModel"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo r0 = r6.getDressInfo()
            if (r0 == 0) goto Lde
            java.lang.String r0 = r0.getDressId()
        L44:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lce
            java.lang.Long r1 = r6.getSongId()
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel) r0
            com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData r0 = r0.D
            if (r0 == 0) goto Ldb
            java.lang.Long r0 = r0.getSongId()
        L5a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L82
            com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo r0 = r6.getDressInfo()
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getDressId()
        L6a:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel) r0
            com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData r0 = r0.D
            if (r0 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo r0 = r0.getDressInfo()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getDressId()
        L7c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lce
        L82:
            com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo r0 = r6.getDressInfo()
            if (r0 == 0) goto L8c
            java.lang.String r3 = r0.getDressId()
        L8c:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r1 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIJIIJIL()
            java.lang.String r0 = "user_type"
            r4.put(r0, r1)
            java.lang.String r0 = "show_page_name"
            java.lang.String r2 = ""
            r4.put(r0, r2)
            java.lang.String r0 = "tag_type"
            r4.put(r0, r2)
            java.lang.String r0 = "resource_name"
            r4.put(r0, r2)
            java.lang.String r1 = "resource_type"
            java.lang.String r0 = "midi"
            r4.put(r1, r0)
            if (r3 != 0) goto Lb5
            r3 = r2
        Lb5:
            java.lang.String r0 = "midi_id"
            r4.put(r0, r3)
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJII(r4)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_connection_audience_tag_show"
            r3.sendLog(r0, r4, r2)
        Lce:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel) r0
            r0.D = r6
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld7:
            r0 = r3
            goto L7c
        Ld9:
            r1 = r3
            goto L6a
        Ldb:
            r0 = r3
            goto L5a
        Lde:
            r0 = r3
            goto L44
        Le1:
            r0 = r3
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS889S0100000_5.invoke$193(kotlin.jvm.internal.ALambdaS889S0100000_5, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        MultiChorusCommonContent commonContent;
        MultiChorusCommonContent commonContent2;
        MultiChorusCommonContent commonContent3;
        Integer numValueOf;
        MultiChorusUpdateMessage multiChorusUpdateMessage = ((KtvMultiChorusSyncData) obj).getMultiChorusUpdateMessage();
        if (multiChorusUpdateMessage != null) {
            MultiChorusViewModel multiChorusViewModel = (MultiChorusViewModel) aLambdaS889S0100000_5.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiChorusUpdateMessage type : ");
            sb.append(multiChorusUpdateMessage.getUpdateType());
            C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb));
            int updateType = multiChorusUpdateMessage.getUpdateType();
            if (updateType != 1) {
                if (updateType != 2) {
                    if (updateType != 3) {
                        if (updateType == 4) {
                            FinishMultiChorusContent finishMultiChorusContent = multiChorusUpdateMessage.getFinishMultiChorusContent();
                            if (finishMultiChorusContent != null) {
                                multiChorusViewModel.o = finishMultiChorusContent.getCommonContent();
                                QmiHandler.removeMessages2(multiChorusViewModel.d, 1);
                                multiChorusViewModel.d.sendEmptyMessageDelayed(1, 500L);
                                String toast = finishMultiChorusContent.getToast();
                                if (toast != null && toast.length() != 0) {
                                    String toast2 = finishMultiChorusContent.getToast();
                                    Intrinsics.checkNotNull(toast2);
                                    ToastUtil.centerToast(toast2);
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("multiChorusUpdateMessage MultiChorusMsgType_START_SING reason : ");
                            FinishMultiChorusContent finishMultiChorusContent2 = multiChorusUpdateMessage.getFinishMultiChorusContent();
                            if (finishMultiChorusContent2 != null) {
                                numValueOf = Integer.valueOf(finishMultiChorusContent2.getFinishReason());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            C0A68.LIZ("MultiChorusViewModel", StringBuilderCache.release(sb2));
                        }
                    } else {
                        LeaveMultiChorusContent leaveMultiChorusContent = multiChorusUpdateMessage.getLeaveMultiChorusContent();
                        if (leaveMultiChorusContent != null && (commonContent3 = leaveMultiChorusContent.getCommonContent()) != null) {
                            multiChorusViewModel.o = commonContent3;
                            QmiHandler.removeMessages2(multiChorusViewModel.d, 1);
                            multiChorusViewModel.d.sendEmptyMessageDelayed(1, 500L);
                        }
                    }
                } else {
                    JoinMultiChorusContent joinMultiChorusContent = multiChorusUpdateMessage.getJoinMultiChorusContent();
                    if (joinMultiChorusContent != null && (commonContent2 = joinMultiChorusContent.getCommonContent()) != null) {
                        multiChorusViewModel.o = commonContent2;
                        QmiHandler.removeMessages2(multiChorusViewModel.d, 1);
                        multiChorusViewModel.d.sendEmptyMessageDelayed(1, 500L);
                    }
                }
            } else {
                StartSingMultiChorusContent startSingMultiChorusContent = multiChorusUpdateMessage.getStartSingMultiChorusContent();
                if (startSingMultiChorusContent != null && (commonContent = startSingMultiChorusContent.getCommonContent()) != null) {
                    multiChorusViewModel.o = commonContent;
                    QmiHandler.removeMessages2(multiChorusViewModel.d, 1);
                    multiChorusViewModel.d.sendEmptyMessageDelayed(1, 500L);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) throws JSONException {
        Set<Map.Entry<Long, C2573209vz>> setEntrySet;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        JSONObject jSONObject = new JSONObject();
        C1473870oLe c1473870oLe = (C1473870oLe) aLambdaS889S0100000_5.l0;
        Object obj2 = ((GetUserPropInfoResponse) extraResponse.LIZJ).a;
        if (obj2 == null) {
            obj2 = "";
        }
        jSONObject.put("openId", obj2);
        Map<Long, C2573209vz> map = ((GetUserPropInfoResponse) extraResponse.LIZJ).b;
        c1473870oLe.getClass();
        JSONArray jSONArray = new JSONArray();
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("propId", String.valueOf(((C2573209vz) entry.getValue()).a));
                jSONObject2.put("num", ((C2573209vz) entry.getValue()).b);
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("data", jSONArray);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on request success, data: ");
        sb.append(jSONObject);
        C1465310o7q.LJFF("GetUserPropInfoMethod", StringBuilderCache.release(sb));
        C1473870oLe c1473870oLe2 = (C1473870oLe) aLambdaS889S0100000_5.l0;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("propInfo", jSONObject);
        c1473870oLe2.LJIIZILJ(jSONObject3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        int size;
        List<Long> durationList;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        List<IGuestBattleScoreInfo> listSubList;
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [fetchGuestBattleConfig] success ");
        sb.append(c12m5.LIZJ);
        ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        IGuestBattleConfig iGuestBattleConfig = (IGuestBattleConfig) c12m5.LIZJ;
        if (iGuestBattleConfig != null) {
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) aLambdaS889S0100000_5.l0;
            List<IGuestBattleScoreInfo> scoreInfoList = iGuestBattleConfig.getScoreInfoList();
            if (scoreInfoList != null) {
                size = scoreInfoList.size();
            } else {
                size = 0;
            }
            if (size > 4) {
                List<IGuestBattleScoreInfo> scoreInfoList2 = iGuestBattleConfig.getScoreInfoList();
                if (scoreInfoList2 != null) {
                    listSubList = scoreInfoList2.subList(0, 4);
                } else {
                    listSubList = null;
                }
                iGuestBattleConfig.setScoreInfoList(listSubList);
            }
            C306580BtF c306580BtF = guestBattleWidget.o;
            if (c306580BtF != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c306580BtF.g.LIZ(c306580BtF, C306580BtF.l[5])) != null) {
                interfaceC1162304Zu2.setValue(iGuestBattleConfig);
            }
            C306580BtF c306580BtF2 = guestBattleWidget.o;
            if (c306580BtF2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtF2.j.LIZ(c306580BtF2, C306580BtF.l[8])) != null) {
                String dressId = iGuestBattleConfig.getDressId();
                if (dressId == null) {
                    dressId = "0";
                }
                interfaceC1162304Zu.setValue(dressId);
            }
            if (((Number) C0Q6W.k0.getValue(null, C0Q6W.LIZ[294])).intValue() > 0 && (durationList = iGuestBattleConfig.getDurationList()) != null) {
                durationList.add(0, Long.valueOf(((Number) r4.getValue(null, r3[294])).intValue()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((ToolbarMultiSceneGamePlayBehavior) aLambdaS889S0100000_5.l0).g = ((IGetLatestInteractResponse) response.LIZJ).getLatestMap();
        Map<Long, Boolean> map = ((ToolbarMultiSceneGamePlayBehavior) aLambdaS889S0100000_5.l0).g;
        if (map != null) {
            for (Map.Entry<Long, Boolean> entry : map.entrySet()) {
                PluginProperty<SparseArray<Boolean>> pluginProperty = LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT_MAP;
                SparseArray<Boolean> sparseArrayLIZ = pluginProperty.LIZ();
                if (sparseArrayLIZ.get((int) entry.getKey().longValue()) == null) {
                    sparseArrayLIZ.put((int) entry.getKey().longValue(), entry.getValue());
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, sparseArrayLIZ);
                    PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.LIVE_MULTI_SCENE_GAMEPLAY_TOOLBAR_RED_DOT;
                    Boolean value = entry.getValue();
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, value);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasLatestInteract: ");
        Map<Long, Boolean> map2 = ((ToolbarMultiSceneGamePlayBehavior) aLambdaS889S0100000_5.l0).g;
        boolean z = false;
        if (map2 != null && map2.size() > 0) {
            z = true;
        }
        sb.append(z);
        ALogger.w("ToolbarMultiSceneGamePlayBehavior", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$85(kotlin.jvm.internal.ALambdaS889S0100000_5 r5, java.lang.Object r6) {
        /*
            X.12M5 r6 = (X.C12M5) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "logid:"
            r1.append(r0)
            java.lang.String r0 = r6.logId
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "requestRemoteMvList"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.lang.Object r2 = r5.l0
            com.bytedance.android.live.soloktv.view.SoloKtvMvModel r2 = (com.bytedance.android.live.soloktv.view.SoloKtvMvModel) r2
            r0 = 0
            r2.LJIIIIZZ = r0
            DATA r4 = r6.LIZJ
            com.bytedance.android.live.soloktv.model.GetKaraokeBgMVListResponse r4 = (com.bytedance.android.live.soloktv.model.GetKaraokeBgMVListResponse) r4
            int r3 = r2.LIZ
            com.bytedance.android.livesdk.message.model.KtvTypetv r0 = com.bytedance.android.livesdk.message.model.KtvTypetv.KTVMVType_PERSONAL
            int r1 = r0.ordinal()
            r0 = 0
            if (r3 != r1) goto L7e
            r2.LIZLLL = r0
            long r0 = r4.getMaxCursor()
            r2.LJ = r0
        L37:
            boolean r0 = r4.getHasMore()
            r2.LJFF = r0
            java.util.ArrayList<com.bytedance.android.livesdk.message.model.KtvMVInfo> r0 = r2.LJII
            if (r0 != 0) goto L48
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.LJII = r0
        L48:
            java.util.List<com.bytedance.android.livesdk.message.model.KtvMVInfo> r6 = r4.b
            java.lang.String r0 = r2.LIZIZ
            if (r0 == 0) goto L8f
            java.util.ArrayList<com.bytedance.android.livesdk.message.model.KtvMVInfo> r0 = r2.LJII
            r1 = 1
            if (r0 == 0) goto L8f
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L8f
            if (r6 == 0) goto Lab
            java.util.Iterator r5 = r6.iterator()
            r4 = 0
        L62:
            boolean r0 = r5.hasNext()
            r3 = -1
            if (r0 == 0) goto L92
            java.lang.Object r0 = r5.next()
            com.bytedance.android.livesdk.message.model.KtvMVInfo r0 = (com.bytedance.android.livesdk.message.model.KtvMVInfo) r0
            java.lang.String r1 = r0.getVideoId()
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L93
            int r4 = r4 + 1
            goto L62
        L7e:
            long r0 = r4.getMinCursor()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZLLL = r0
            long r0 = r4.getMaxCursor()
            r2.LJ = r0
            goto L37
        L8f:
            if (r6 == 0) goto Lab
            goto La4
        L92:
            r4 = -1
        L93:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            int r0 = r1.intValue()
            if (r0 <= r3) goto La4
            int r0 = r1.intValue()
            r6.remove(r0)
        La4:
            java.util.ArrayList<com.bytedance.android.livesdk.message.model.KtvMVInfo> r0 = r2.LJII
            if (r0 == 0) goto Lab
            r0.addAll(r6)
        Lab:
            kotlin.jvm.functions.Function1<java.util.ArrayList<com.bytedance.android.livesdk.message.model.KtvMVInfo>, kotlin.Unit> r1 = r2.LIZJ
            java.util.ArrayList<com.bytedance.android.livesdk.message.model.KtvMVInfo> r0 = r2.LJII
            r1.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS889S0100000_5.invoke$85(kotlin.jvm.internal.ALambdaS889S0100000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$88(kotlin.jvm.internal.ALambdaS889S0100000_5 r7, java.lang.Object r8) {
        /*
            com.bytedance.android.livesdkapi.depend.model.live.Room r8 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r8
            java.lang.String r1 = "GlobalDSLMap"
            java.lang.String r0 = "update room."
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r8.paidLiveData
            r4 = 0
            if (r0 == 0) goto Lea
            int r1 = r0.paidType
            r0 = 1
            if (r1 != r0) goto Lea
        L13:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r0.LIZLLL
            java.lang.String r0 = "is_paidlive"
            r1.put(r0, r2)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.LIZLLL
            java.lang.String r1 = r8.getIdStr()
            java.lang.String r3 = ""
            if (r1 != 0) goto L31
            r1 = r3
        L31:
            java.lang.String r0 = "room_id"
            r2.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.LIZLLL
            int r0 = r8.getRoomLayout()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_layout"
            r2.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.LIZLLL
            long r0 = r8.getLiveRoomMode()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "live_room_mode"
            r2.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r6 = r0.LIZLLL
            X.04YF r5 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.y8
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.LIZ
            java.lang.Long r0 = r0.LIZIZ
            if (r0 == 0) goto Le7
            long r0 = r0.longValue()
        L6e:
            r5.getClass()
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C04YF.LIZ(r0, r2)
            if (r0 == 0) goto Le5
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto Le5
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L87:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_anchor"
            r6.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.LJFF
            com.bytedance.android.live.base.model.user.User r0 = r8.getOwner()
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto La3
        La2:
            r1 = r3
        La3:
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r0.LJFF
            com.bytedance.android.live.base.model.user.User r0 = r8.getOwner()
            if (r0 == 0) goto Lc4
            com.bytedance.android.live.base.model.ImageModel r0 = r0.getAvatarThumb()
            if (r0 == 0) goto Lc4
            java.util.List<java.lang.String> r0 = r0.mUrls
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            if (r1 != 0) goto Lc5
        Lc4:
            r1 = r3
        Lc5:
            java.lang.String r0 = "avatar_url"
            r2.put(r0, r1)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider r0 = (com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider) r0
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r0.LJFF
            com.bytedance.android.live.base.model.user.User r0 = r8.getOwner()
            if (r0 == 0) goto Ldd
            java.lang.String r0 = r0.getNickName()
            if (r0 == 0) goto Ldd
            r3 = r0
        Ldd:
            java.lang.String r0 = "nick_name"
            r1.put(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Le5:
            r0 = 0
            goto L87
        Le7:
            r0 = 0
            goto L6e
        Lea:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS889S0100000_5.invoke$88(kotlin.jvm.internal.ALambdaS889S0100000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(InteractivitySharePresenter interactivitySharePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = interactivitySharePresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        long jLongValue;
        String string;
        String string2;
        C12M5 res = (C12M5) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (!TextUtils.isEmpty(((C0A5V) res.LIZJ).d)) {
            ToastUtil.centerToast(((C0A5V) res.LIZJ).d);
        }
        Bundle bundle = new Bundle();
        EnterRtChorusRoomSource enterRtChorusRoomSource = EnterRtChorusRoomSource.ANCHOR_KSONG;
        bundle.putString("enter_from_merge", enterRtChorusRoomSource.getPair().getFirst());
        bundle.putString("enter_method", enterRtChorusRoomSource.getPair().getSecond());
        String str = "false";
        if (Intrinsics.areEqual(((C0A5V) res.LIZJ).c, Boolean.TRUE)) {
            Boolean bool = ((C0A5V) res.LIZJ).c;
            if (bool == null || (string2 = bool.toString()) == null) {
                string2 = "false";
            }
            bundle.putString("auto_link_mic", string2);
            bundle.putString("action", "join_chorus");
        }
        bundle.putString("enable_feed_drawer", ProfileManager.VERSION);
        JSONArray jSONArray = new JSONArray();
        C0A5V c0a5v = (C0A5V) res.LIZJ;
        List<Long> list = c0a5v.e;
        jSONArray.put(c0a5v.b);
        if (Lists.notEmpty(list) && list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Number) it.next()).longValue());
            }
        }
        String string3 = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        bundle.putString("room_id_list", string3);
        Bundle bundle2 = new Bundle();
        EnterRtChorusRoomSource enterRtChorusRoomSource2 = EnterRtChorusRoomSource.ANCHOR_KSONG;
        bundle2.putString("enter_from_merge", enterRtChorusRoomSource2.getPair().getFirst());
        bundle2.putString("enter_method", enterRtChorusRoomSource2.getPair().getSecond());
        if (Intrinsics.areEqual(((C0A5V) res.LIZJ).c, Boolean.TRUE)) {
            Boolean bool2 = ((C0A5V) res.LIZJ).c;
            if (bool2 != null && (string = bool2.toString()) != null) {
                str = string;
            }
            bundle2.putString("auto_link_mic", str);
            bundle2.putString("action", "join_chorus");
        }
        bundle2.putString("enable_feed_drawer", ProfileManager.VERSION);
        bundle2.putString("room_id_list", string3);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle("enter_room_data", bundle);
        Long l = ((C0A5V) res.LIZJ).b;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        bundle3.putLong("match_room_id", jLongValue);
        DataCenter dataCenter = (DataCenter) ((BaseOrderSongViewModel) aLambdaS889S0100000_5.l0).f.getValue();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_exit_room", bundle3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        int i;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PullData pullData;
        String streamData;
        List<LiveCoreSDKData.Quality> qualityList;
        String str;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData2;
        LiveCoreSDKData.PullData pullData2;
        String streamData2;
        List<LiveCoreSDKData.Quality> qualityList2;
        Integer numValueOf;
        LiveCoreSDKData liveCoreSDKData3;
        LiveCoreSDKData.PushData pushData;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (((Context) aLambdaS889S0100000_5.l0) != null) {
            AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
            Room room = (Room) c941030aUE.data;
            audienceVideoResolutionManager.getClass();
            if (room != null) {
                StreamUrl streamUrl2 = room.getStreamUrl();
                if (streamUrl2 != null && (liveCoreSDKData3 = streamUrl2.getLiveCoreSDKData()) != null && (pushData = liveCoreSDKData3.pushData) != null) {
                    i = pushData.pushStreamLevel;
                } else {
                    i = -1;
                }
                int i2 = AudienceVideoResolutionManager.LIZIZ;
                if (i2 != 0 && i != i2) {
                    AudienceVideoResolutionManager.LJIIZILJ("audience_anchor_change");
                    ArrayList arrayList = null;
                    if (i < AudienceVideoResolutionManager.LIZIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleAnchorDegreeStreamLevel -> newStreamLevel : ");
                        sb.append(i);
                        ALogger.d("audience_resolution", StringBuilderCache.release(sb));
                        if (AudienceVideoResolutionManager.LIZIZ() != null && (streamUrl = room.getStreamUrl()) != null && (liveCoreSDKData2 = streamUrl.getLiveCoreSDKData()) != null && (pullData2 = liveCoreSDKData2.getPullData()) != null && (streamData2 = pullData2.getStreamData()) != null) {
                            StreamUrl streamUrl3 = room.getStreamUrl();
                            if (streamUrl3 != null && (qualityList2 = streamUrl3.getQualityList()) != null) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(qualityList2, 10));
                                for (LiveCoreSDKData.Quality quality : qualityList2) {
                                    if (quality != null) {
                                        numValueOf = Integer.valueOf(quality.level);
                                    } else {
                                        numValueOf = null;
                                    }
                                    arrayList2.add(numValueOf);
                                }
                                arrayList = arrayList2;
                            }
                            Iterator<LiveCoreSDKData.Quality> it = AudienceVideoResolutionManager.LIZJ.iterator();
                            while (it.hasNext()) {
                                LiveCoreSDKData.Quality next = it.next();
                                if (arrayList != null) {
                                    next.enable = arrayList.contains(Integer.valueOf(next.level));
                                }
                            }
                            AudienceVideoResolutionManager.LJJIII(liveCoreSDKData2, streamData2, "anchor_degree_stream_level");
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleAnchorUpStreamLevel -> newStreamLevel : ");
                        sb2.append(i);
                        ALogger.d("audience_resolution", StringBuilderCache.release(sb2));
                        StreamUrl streamUrl4 = room.getStreamUrl();
                        if (streamUrl4 != null && (liveCoreSDKData = streamUrl4.getLiveCoreSDKData()) != null && (pullData = liveCoreSDKData.getPullData()) != null && (streamData = pullData.getStreamData()) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            StreamUrl streamUrl5 = room.getStreamUrl();
                            if (streamUrl5 != null) {
                                qualityList = streamUrl5.getQualityList();
                                if (qualityList != null) {
                                    arrayList3.addAll(qualityList);
                                }
                            } else {
                                qualityList = null;
                            }
                            Iterator<LiveCoreSDKData.Quality> it2 = AudienceVideoResolutionManager.LIZJ.iterator();
                            while (it2.hasNext()) {
                                LiveCoreSDKData.Quality next2 = it2.next();
                                if (qualityList != null) {
                                    Iterator<T> it3 = qualityList.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        Object next3 = it3.next();
                                        LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) next3;
                                        String str2 = next2.name;
                                        if (quality2 != null) {
                                            str = quality2.name;
                                        } else {
                                            str = null;
                                        }
                                        if (Intrinsics.areEqual(str2, str)) {
                                            if (next3 == null) {
                                            }
                                        }
                                    }
                                }
                                next2.enable = false;
                                arrayList3.add(next2);
                            }
                            AudienceVideoResolutionManager.LJJIIZ(arrayList3);
                            AudienceVideoResolutionManager.LJJIII(liveCoreSDKData, streamData, "anchor_up_stream_level");
                        } else {
                            ALogger.d("audience_resolution", "handleAnchorUpStreamLevel : null params");
                        }
                    }
                    AudienceVideoResolutionManager.LJIJJLI("anchor_cause", room);
                    AudienceVideoResolutionManager.LIZIZ = i;
                } else {
                    ALogger.d("audience_resolution", "handleRoomResolutionUpdate -> don't need change stream level");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(LiveCommerceTipsWidget liveCommerceTipsWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveCommerceTipsWidget;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0316 A[PHI: r2
      0x0316: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:113:0x0312, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031c A[PHI: r2 r15
      0x031c: PHI (r2v2 long) = (r2v1 long), (r2v8 long) binds: [B:116:0x0318, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x031c: PHI (r15v1 long) = (r15v0 long), (r15v7 long) binds: [B:116:0x0318, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0203  */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkResultContributeAvatarView] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS889S0100000_5 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS889S0100000_5.invoke$41(kotlin.jvm.internal.ALambdaS889S0100000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS889S0100000_5 aLambdaS889S0100000_5, Object obj) {
        Object objValueOf;
        Object objValueOf2;
        RecyclerView recyclerView;
        TabLayout.Tab tab;
        List list;
        TabLayout.Tab tab2;
        TabLayout.TabView tabView;
        boolean z;
        String str;
        TabLayout.TabView tabView2;
        TabLayout.TabView tabView3;
        TabLayout.TabView tabView4;
        List list2;
        List<GamePropInfo> list3;
        String str2;
        String str3;
        String str4;
        List list4;
        GameStageType gameStageTypeLIZ;
        Map<String, AnchorPromotionGamesInfo> map;
        C12M5 c12m5 = (C12M5) obj;
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS889S0100000_5.l0;
        boolean z2 = false;
        liveGamePromoteView.u = false;
        LoadingStatusView loadingStatusView = liveGamePromoteView.f5593t;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = liveGamePromoteView.f5593t;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(loadingStatusView2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPromoteList success onlineGames :");
        Map<String, AnchorPromotionGamesInfo> map2 = ((AnchorPromotionGamesData) c12m5.LIZJ).a;
        if (map2 != null) {
            objValueOf = Integer.valueOf(map2.size());
        } else {
            objValueOf = null;
        }
        sb.append(objValueOf);
        sb.append(",propGames: ");
        Map<String, AnchorPromotionGamesInfo> map3 = ((AnchorPromotionGamesData) c12m5.LIZJ).c;
        if (map3 != null) {
            objValueOf2 = Integer.valueOf(map3.size());
        } else {
            objValueOf2 = null;
        }
        sb.append(objValueOf2);
        sb.append(' ');
        FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", StringBuilderCache.release(sb));
        AnchorPromotionGamesData anchorPromotionGamesData = (AnchorPromotionGamesData) c12m5.LIZJ;
        if (anchorPromotionGamesData != null && (map = anchorPromotionGamesData.a) != null && map.isEmpty()) {
            TextView textView = ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).s;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
        } else {
            AnchorPromotionGamesData anchorPromotionGamesData2 = (AnchorPromotionGamesData) c12m5.LIZJ;
            if (anchorPromotionGamesData2 != null) {
                LiveGamePromoteView liveGamePromoteView2 = (LiveGamePromoteView) aLambdaS889S0100000_5.l0;
                liveGamePromoteView2.getClass();
                liveGamePromoteView2.LIZ();
                Map<String, AnchorPromotionGamesInfo> map4 = anchorPromotionGamesData2.a;
                if (map4 != null && (list4 = MapsKt___MapsKt.toList(map4)) != null && (!list4.isEmpty())) {
                    Iterator it = CollectionsKt___CollectionsKt.sortedWith(list4, new Comparator() { // from class: X.02CM
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        AnchorPromotionGamesInfo anchorPromotionGamesInfo = (AnchorPromotionGamesInfo) ((Pair) it.next()).getSecond();
                        liveGamePromoteView2.e.add(anchorPromotionGamesInfo);
                        C2549609sB c2549609sB = anchorPromotionGamesInfo.a;
                        if (c2549609sB != null) {
                            liveGamePromoteView2.f.add(c2549609sB);
                            ArrayList<C1458430nwk> arrayList = liveGamePromoteView2.h;
                            String str5 = c2549609sB.a;
                            String str6 = c2549609sB.d;
                            String str7 = c2549609sB.b;
                            String strValueOf = String.valueOf(anchorPromotionGamesInfo.b);
                            String str8 = c2549609sB.b;
                            C2549609sB c2549609sB2 = anchorPromotionGamesInfo.a;
                            if (c2549609sB2 != null) {
                                gameStageTypeLIZ = c2549609sB2.LIZ();
                            } else {
                                gameStageTypeLIZ = null;
                            }
                            arrayList.add(new C1458430nwk(str5, str6, str7, strValueOf, str8, gameStageTypeLIZ, null, 0 == true ? 1 : 0, 0L, 0 == true ? 1 : 0, anchorPromotionGamesInfo.h, z2, 3008));
                        }
                    }
                }
                Map<String, AnchorPromotionGamesInfo> map5 = anchorPromotionGamesData2.c;
                String str9 = "3";
                String str10 = "";
                if (map5 != null && (list2 = MapsKt___MapsKt.toList(map5)) != null && (!list2.isEmpty())) {
                    liveGamePromoteView2.x = true;
                    Iterator it2 = CollectionsKt___CollectionsKt.sortedWith(list2, new Comparator() { // from class: X.02CN
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                        }
                    }).iterator();
                    while (it2.hasNext()) {
                        AnchorPromotionGamesInfo anchorPromotionGamesInfo2 = (AnchorPromotionGamesInfo) ((Pair) it2.next()).getSecond();
                        PropListInfo propListInfo = anchorPromotionGamesInfo2.f;
                        if (propListInfo != null && (list3 = propListInfo.a) != null) {
                            for (GamePropInfo gamePropInfo : list3) {
                                liveGamePromoteView2.g.add(gamePropInfo);
                                ArrayList<C1458430nwk> arrayList2 = liveGamePromoteView2.i;
                                C2549609sB c2549609sB3 = anchorPromotionGamesInfo2.a;
                                if (c2549609sB3 == null || (str2 = c2549609sB3.a) == null) {
                                    str2 = "";
                                }
                                String strValueOf2 = String.valueOf(gamePropInfo.f);
                                String strValueOf3 = String.valueOf(gamePropInfo.c);
                                if (gamePropInfo.j) {
                                    str3 = "3";
                                } else {
                                    str3 = ProfileManager.VERSION;
                                }
                                C2549609sB c2549609sB4 = anchorPromotionGamesInfo2.a;
                                if (c2549609sB4 == null || (str4 = c2549609sB4.b) == null) {
                                    str4 = "";
                                }
                                arrayList2.add(new C1458430nwk(str2, strValueOf2, strValueOf3, str3, str4, null, String.valueOf(gamePropInfo.c), String.valueOf(gamePropInfo.a), 0L, 0 == true ? 1 : 0, anchorPromotionGamesInfo2.h, z2, 2848));
                            }
                        }
                    }
                }
                if (liveGamePromoteView2.b) {
                    if (liveGamePromoteView2.x) {
                        TabLayout.Tab tab3 = liveGamePromoteView2.p;
                        if (tab3 != null && (tabView4 = tab3.view) != null) {
                            UtilityKotlinExtentionsKt.LJIL(tabView4);
                        }
                    } else {
                        TabLayout.Tab tab4 = liveGamePromoteView2.p;
                        if (tab4 != null && (tabView3 = tab4.view) != null) {
                            UtilityKotlinExtentionsKt.LJIJI(tabView3);
                        }
                    }
                }
                if (liveGamePromoteView2.b) {
                    TabLayout.Tab tab5 = liveGamePromoteView2.q;
                    if (tab5 != null && (tabView2 = tab5.view) != null) {
                        UtilityKotlinExtentionsKt.LJIJI(tabView2);
                    }
                    Map<String, C2514009mR> map6 = anchorPromotionGamesData2.d;
                    if (map6 != null && (list = MapsKt___MapsKt.toList(map6)) != null && (!list.isEmpty())) {
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02CL
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
                            }
                        });
                        C2549609sB c2549609sB5 = (C2549609sB) CollectionsKt___CollectionsKt.getOrNull(liveGamePromoteView2.f, 0);
                        liveGamePromoteView2.x = true;
                        Iterator it3 = listSortedWith.iterator();
                        if (it3.hasNext()) {
                            C2514009mR c2514009mR = (C2514009mR) ((Pair) it3.next()).getSecond();
                            if (c2514009mR.a) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("item.teamPlayStatus:");
                                sb2.append(c2514009mR.b);
                                ALogger.d("team_apply_tag", StringBuilderCache.release(sb2));
                                int i = c2514009mR.b;
                                if ((i == 1 || i == 2 || i == 3) && (tab2 = liveGamePromoteView2.q) != null && (tabView = tab2.view) != null) {
                                    UtilityKotlinExtentionsKt.LJIL(tabView);
                                }
                                ArrayList<C1458430nwk> arrayList3 = liveGamePromoteView2.j;
                                if (c2549609sB5 != null && (str = c2549609sB5.a) != null) {
                                    str10 = str;
                                }
                                String str11 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/4186eh7pxhpqnuhog/live-android/ttlive_team_apply_game_icon.png";
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119906);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                if (!c2514009mR.c) {
                                    str9 = ProfileManager.VERSION;
                                }
                                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119906);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                                GameStageType gameStageType = null;
                                Object[] objArr = 0;
                                Object[] objArr2 = 0;
                                Object[] objArr3 = 0;
                                long j = 0;
                                if (c2514009mR.b == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList3.add(new C1458430nwk(str10, str11, strLJJIII, str9, strLJJIII2, gameStageType, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, j, objArr == true ? 1 : 0, z2, z, 2016));
                            }
                        }
                    }
                }
            }
            LiveGamePromoteView liveGamePromoteView3 = (LiveGamePromoteView) aLambdaS889S0100000_5.l0;
            if (liveGamePromoteView3.x) {
                TabLayout tabLayout = liveGamePromoteView3.n;
                if (tabLayout != null) {
                    UtilityKotlinExtentionsKt.LJIL(tabLayout);
                }
            } else {
                if (liveGamePromoteView3.b && (recyclerView = liveGamePromoteView3.getRecyclerView()) != null) {
                    recyclerView.setPadding(0, C1621630sBy.LIZJ(12.0f), 0, 0);
                }
                TabLayout tabLayout2 = ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).n;
                if (tabLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(tabLayout2);
                }
            }
            ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).LJIIIIZZ(1);
            TabLayout tabLayout3 = ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).n;
            if (tabLayout3 != null && tabLayout3.getVisibility() == 0 && (tab = ((LiveGamePromoteView) aLambdaS889S0100000_5.l0).o) != null) {
                tab.select();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS889S0100000_5(C1473900oLh c1473900oLh, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1473900oLh;
    }
}
