package kotlin.jvm.internal;

import X.AbstractC1721230umc;
import X.AbstractC1721600unD;
import X.C09DG;
import X.C0FEA;
import X.C0MOR;
import X.C0MXT;
import X.C12MR;
import X.C1435805cv;
import X.C1451405fR;
import X.C15NZ;
import X.C1702080uHj;
import X.C1703290uJg;
import X.C1705440uN9;
import X.C1706420uOj;
import X.C1706690uPA;
import X.C1706700uPB;
import X.C1706710uPC;
import X.C1707820uQz;
import X.C1707830uR0;
import X.C1707880uR5;
import X.C1707980uRF;
import X.C1708070uRO;
import X.C1708260uRh;
import X.C1708580uSD;
import X.C1708620uSH;
import X.C1708630uSI;
import X.C1708830uSc;
import X.C1709360uTT;
import X.C1709640uTv;
import X.C1709650uTw;
import X.C1710510uVK;
import X.C1710780uVl;
import X.C1711680uXD;
import X.C1711690uXE;
import X.C1712840uZ5;
import X.C1712920uZD;
import X.C1713180uZd;
import X.C1713300uZp;
import X.C1715910ue2;
import X.C1716730ufM;
import X.C1716840ufX;
import X.C1720090ukm;
import X.C1720120ukp;
import X.C1720320ul9;
import X.C1720970umC;
import X.C1721240umd;
import X.C1721420umv;
import X.C1721580unB;
import X.C1721590unC;
import X.C1721610unE;
import X.C1721670unK;
import X.C1722430uoY;
import X.C1722670uow;
import X.C1722680uox;
import X.C1723200upn;
import X.C1723230upq;
import X.C1723280upv;
import X.C1723450uqC;
import X.C1724890usW;
import X.C1728220uxt;
import X.C1729080uzH;
import X.C1729090uzI;
import X.C1729590v06;
import X.C1729700v0H;
import X.C1729780v0P;
import X.C1729820v0T;
import X.C1729860v0X;
import X.C1730260v1B;
import X.C1730850v28;
import X.C1730950v2I;
import X.C1731740v3Z;
import X.C1731780v3d;
import X.C1733170v5s;
import X.C1733300v65;
import X.C1733390v6E;
import X.C1733910v74;
import X.C1733920v75;
import X.C1733930v76;
import X.C1734240v7b;
import X.C1735930vAK;
import X.C1739510vG6;
import X.C1739620vGH;
import X.C1739790vGY;
import X.C1739920vGl;
import X.C1740710vI2;
import X.C1740810vIC;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1747320vSh;
import X.C1747460vSv;
import X.C1750190vXK;
import X.C1750240vXP;
import X.C1752000vaF;
import X.C1752030vaI;
import X.C1752310vak;
import X.C1753230vcE;
import X.C1753300vcL;
import X.C1753410vcW;
import X.C1754270vdu;
import X.C1835810xlQ;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1865790yXm;
import X.C198000il;
import X.C1AK7;
import X.C1AYN;
import X.C20453114tq;
import X.C20459814uv;
import X.C2143108La;
import X.C404110FmA;
import X.C404880FnP;
import X.C555440Ljf;
import X.C558270LoE;
import X.C558610Lom;
import X.C558620Lon;
import X.C568800MCl;
import X.C573210MTk;
import X.C577040MdP;
import X.C579200Mgt;
import X.C962480b2p;
import X.C970080bF5;
import X.C970260bFN;
import X.InterfaceC1702720uIl;
import X.InterfaceC1708560uSB;
import X.InterfaceC1709990uUU;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710680uVb;
import X.InterfaceC1725230ut4;
import X.InterfaceC1729100uzJ;
import X.InterfaceC1748040vTr;
import X.InterfaceC1749770vWe;
import X.InterfaceC1752660vbJ;
import X.InterfaceC1820250xMK;
import Y.ACListenerS42S0100000_4;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.opt.SendMessageMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.clonex.CloneXPageAdapter;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiSingleHeyCanResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiSingleHeyCanStruct;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder;
import com.ss.android.ugc.aweme.im.abtest.IMChatAwemeDetailRecEmojiExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgNotifyBugfixSetting;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.aichat.GuideUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnounceLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.SingleAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar.PigeonGuideTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.IMMayaPushGuideUseLocalWhenPSortFailed;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.warning.PushBannerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatVerifiedUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMsgViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.CommentStatusResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.MediaCommentCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.mentioncomment.MentionCommentCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.AuthorInfoState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.AuthorInfoUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.EnterpriseAutoReplyGuideResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.EnterpriseChatConfigMessage;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneFanVbStyle2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneGroupOwnerVb;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsHalfChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.AwemeCoverCheckAndUpdateHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.AddInviteFansGroupCardViewModel;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowUI;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchUI;
import com.ss.android.ugc.aweme.im.format.rips.topbar.AvatarStateStatus;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarLogic;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.SmallEmojiReplyComponent;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImImageRecordListExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare.ShareMLBBGameCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket.ShareRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BatchDetailList;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler.CompilationInfoCheckAndUpdateHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler.PlayletInfoCheckAndUpdateHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupSpeakPermissionManageActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.ReplyFeedbackPopup;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMOnceViewPictureFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMOnceViewVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.CommonListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarShowInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicAcbResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicFeaturePanelResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyPanelResult;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.im.streak.impl.PetElfServiceImpl;
import com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceWindow;
import com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder;
import com.ss.android.ugc.aweme.im.streak.pet.widget.PetFloatingWindow;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS507S0200000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(C1703290uJg c1703290uJg, C1703290uJg c1703290uJg2, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c1703290uJg;
        this.l0 = c1703290uJg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1706700uPB c1706700uPB, C573210MTk c573210MTk, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1706700uPB;
        this.l0 = c573210MTk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1707980uRF c1707980uRF, ConstValue$LeaveReason constValue$LeaveReason, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1707980uRF;
        this.l0 = constValue$LeaveReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(InterfaceC1710670uVa interfaceC1710670uVa, InterfaceC1710670uVa<?> interfaceC1710670uVa2, C1710780uVl c1710780uVl) {
        super(1);
        this.$t = c1710780uVl;
        this.l1 = interfaceC1710670uVa;
        this.l0 = interfaceC1710670uVa2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(InterfaceC1710680uVb interfaceC1710680uVb, C1710780uVl c1710780uVl, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1710680uVb;
        this.l0 = c1710780uVl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1713300uZp c1713300uZp, SmartAssistantCombinedLogic smartAssistantCombinedLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1713300uZp;
        this.l1 = smartAssistantCombinedLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1729780v0P c1729780v0P, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1729780v0P;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1729820v0T c1729820v0T, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1729820v0T;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1731780v3d c1731780v3d, ShareAwemeContent shareAwemeContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1731780v3d;
        this.l0 = shareAwemeContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1739620vGH c1739620vGH, RecyclerView.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1739620vGH;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1739790vGY c1739790vGY, RecyclerView.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1739790vGY;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1747320vSh c1747320vSh, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1747320vSh;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1753300vcL c1753300vcL, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1753300vcL;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Context context, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Context context, IMConversation iMConversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = iMConversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(View view, View view2, InterfaceC1708560uSB<C1708580uSD> interfaceC1708560uSB) {
        super(1);
        this.$t = interfaceC1708560uSB;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, Message message, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, GuideUI guideUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = guideUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, AdReportUI adReportUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = adReportUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, PushBannerUI pushBannerUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = pushBannerUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, StrongDangerTopBarUI strongDangerTopBarUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = strongDangerTopBarUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, StrangerBarUI strangerBarUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = strangerBarUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, SingleTypingUI singleTypingUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = singleTypingUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, ChatTitleUI chatTitleUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = chatTitleUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, ChatVerifiedUI chatVerifiedUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = chatVerifiedUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(View view, FormatTitleModeSwitchUI formatTitleModeSwitchUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = formatTitleModeSwitchUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FragmentActivity fragmentActivity, PetFansRedPacketViewHolder petFansRedPacketViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = petFansRedPacketViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FragmentActivity fragmentActivity, PetFansRedPacketCellUI petFansRedPacketCellUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = petFansRedPacketCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Conversation conversation, C1723200upn c1723200upn, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = c1723200upn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Conversation conversation, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Conversation conversation, GroupPetSpaceWindow groupPetSpaceWindow, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = groupPetSpaceWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Conversation conversation, PetFloatingWindow petFloatingWindow, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = petFloatingWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, C1716730ufM c1716730ufM, int i) {
        super(1);
        this.$t = i;
        this.l1 = message;
        this.l0 = c1716730ufM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, C1731740v3Z c1731740v3Z, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = c1731740v3Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, C1731780v3d c1731780v3d, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = c1731780v3d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(Message message, Message message2, IRequestListener<Message> iRequestListener) {
        super(1);
        this.$t = iRequestListener;
        this.l1 = message;
        this.l0 = message2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, TopMsgViewHolder topMsgViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = topMsgViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, IMChangeStoryImageFeedViewHolder iMChangeStoryImageFeedViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryImageFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(Message message, IMChangeStoryVideoFeedViewHolder iMChangeStoryVideoFeedViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryVideoFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(CloneXPageAdapter cloneXPageAdapter, CloneXPageAdapter cloneXPageAdapter2, List<BaseEmoji> list) {
        super(1);
        this.$t = list;
        this.l1 = cloneXPageAdapter;
        this.l0 = cloneXPageAdapter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(BaseRedPacketNewStyleViewHolder baseRedPacketNewStyleViewHolder, BaseRedPacketNewStyleViewHolder<T> baseRedPacketNewStyleViewHolder2, BaseRedPacketContent baseRedPacketContent) {
        super(1);
        this.$t = baseRedPacketContent;
        this.l1 = baseRedPacketNewStyleViewHolder;
        this.l0 = baseRedPacketNewStyleViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(SmartAssistantDialogFragment.EnterParams enterParams, SmartAssistantDialogFragment smartAssistantDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = enterParams;
        this.l1 = smartAssistantDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(ActionBarLogic actionBarLogic, ActionBarLogic actionBarLogic2, List<C1721670unK> list) {
        super(1);
        this.$t = list;
        this.l1 = actionBarLogic;
        this.l0 = actionBarLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(ActionBarLogic actionBarLogic, ActionBarLogic actionBarLogic2, Ref.ObjectRef<List<C1721670unK>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = actionBarLogic;
        this.l0 = actionBarLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GuideUI guideUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = guideUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(HighIntentionLogic highIntentionLogic, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = highIntentionLogic;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(PigeonGuideTopBarUI pigeonGuideTopBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = pigeonGuideTopBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(MoveMessageTopBarUI moveMessageTopBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = moveMessageTopBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(SingleChatListLogic singleChatListLogic, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l1 = singleChatListLogic;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(BirthdayBarUI birthdayBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = birthdayBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GreetingEmojiBarUI greetingEmojiBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = greetingEmojiBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(SayHelloBarUI sayHelloBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = sayHelloBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ChatCallSelectBottomChannel chatCallSelectBottomChannel, ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1 chatCallSelectBottomChannel$openChannel$bottomSheetDialog$1, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatCallSelectBottomChannel;
        this.l1 = chatCallSelectBottomChannel$openChannel$bottomSheetDialog$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(PushLoadAnimUI pushLoadAnimUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = pushLoadAnimUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(SingleTitleLogical singleTitleLogical, SingleTitleLogical singleTitleLogical2, Observer<IMUser> observer) {
        super(1);
        this.$t = observer;
        this.l1 = singleTitleLogical;
        this.l0 = singleTitleLogical2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(PriorityChatStickTopBarModel priorityChatStickTopBarModel, PriorityChatStickTopBarModel priorityChatStickTopBarModel2, PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        super(1);
        this.$t = priorityQueue;
        this.l1 = priorityChatStickTopBarModel;
        this.l0 = priorityChatStickTopBarModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(BasicViewHolder basicViewHolder, BasicViewHolder<SplitDataEx<? extends BaseContent>> basicViewHolder2, C1702080uHj c1702080uHj) {
        super(1);
        this.$t = c1702080uHj;
        this.l1 = basicViewHolder;
        this.l0 = basicViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(BasicViewHolder basicViewHolder, BasicViewHolder<T> basicViewHolder2, Message message) {
        super(1);
        this.$t = message;
        this.l1 = basicViewHolder;
        this.l0 = basicViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GifCellLogic gifCellLogic, C1730850v28 c1730850v28, int i) {
        super(1);
        this.$t = i;
        this.l1 = gifCellLogic;
        this.l0 = c1730850v28;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GeneralReplyEmojiCellLogic generalReplyEmojiCellLogic, C1705440uN9 c1705440uN9, int i) {
        super(1);
        this.$t = i;
        this.l1 = generalReplyEmojiCellLogic;
        this.l0 = c1705440uN9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(AIPlogCellUI aIPlogCellUI, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIPlogCellUI;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(AuthorInfoUI authorInfoUI, AuthorInfoState authorInfoState, int i) {
        super(1);
        this.$t = i;
        this.l1 = authorInfoUI;
        this.l0 = authorInfoState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ReplyEmojiCellLogic replyEmojiCellLogic, C1708260uRh c1708260uRh, int i) {
        super(1);
        this.$t = i;
        this.l1 = replyEmojiCellLogic;
        this.l0 = c1708260uRh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(DefaultLongClickHandler defaultLongClickHandler, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultLongClickHandler;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GifViewHolder gifViewHolder, C1730950v2I c1730950v2I, int i) {
        super(1);
        this.$t = i;
        this.l1 = gifViewHolder;
        this.l0 = c1730950v2I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(RipsHalfChatRoomFragment ripsHalfChatRoomFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = ripsHalfChatRoomFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(AwemeCoverCheckAndUpdateHandler awemeCoverCheckAndUpdateHandler, AwemeCoverCheckAndUpdateHandler awemeCoverCheckAndUpdateHandler2, Ref.ObjectRef<List<C1733170v5s>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = awemeCoverCheckAndUpdateHandler;
        this.l0 = awemeCoverCheckAndUpdateHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(AddInviteFansGroupCardViewModel addInviteFansGroupCardViewModel, C09DG c09dg, int i) {
        super(1);
        this.$t = i;
        this.l1 = addInviteFansGroupCardViewModel;
        this.l0 = c09dg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(MsgPublishPreviewFragment msgPublishPreviewFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = msgPublishPreviewFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FormatTitleFollowUI formatTitleFollowUI, ObjectAnimator objectAnimator, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatTitleFollowUI;
        this.l0 = objectAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FormatTitleFollowUI formatTitleFollowUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatTitleFollowUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FormatSingleChatTopbarLogic formatSingleChatTopbarLogic, AvatarStateStatus avatarStateStatus, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatSingleChatTopbarLogic;
        this.l0 = avatarStateStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(SmallEmojiReplyComponent smallEmojiReplyComponent, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = smallEmojiReplyComponent;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(SessionInfo sessionInfo, XrMobParams xrMobParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = sessionInfo;
        this.l1 = xrMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(SessionInfo sessionInfo, SessionInfo sessionInfo2, Function1<? super ServiceComponentConf, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = sessionInfo;
        this.l0 = sessionInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(BaseRedPacketNewStyleCellUI baseRedPacketNewStyleCellUI, BaseRedPacketNewStyleCellUI<S> baseRedPacketNewStyleCellUI2, BaseRedPacketContent baseRedPacketContent) {
        super(1);
        this.$t = baseRedPacketContent;
        this.l1 = baseRedPacketNewStyleCellUI;
        this.l0 = baseRedPacketNewStyleCellUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ShareMLBBGameCellUI shareMLBBGameCellUI, IMGameShareInviteContent iMGameShareInviteContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareMLBBGameCellUI;
        this.l0 = iMGameShareInviteContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ShareRedPacketCellUI shareRedPacketCellUI, BaseRedPacketContent baseRedPacketContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareRedPacketCellUI;
        this.l0 = baseRedPacketContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(CompilationInfoCheckAndUpdateHandler compilationInfoCheckAndUpdateHandler, CompilationInfoCheckAndUpdateHandler compilationInfoCheckAndUpdateHandler2, Ref.ObjectRef<List<C1733170v5s>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = compilationInfoCheckAndUpdateHandler;
        this.l0 = compilationInfoCheckAndUpdateHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(PlayletInfoCheckAndUpdateHandler playletInfoCheckAndUpdateHandler, PlayletInfoCheckAndUpdateHandler playletInfoCheckAndUpdateHandler2, Ref.ObjectRef<List<C1733170v5s>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = playletInfoCheckAndUpdateHandler;
        this.l0 = playletInfoCheckAndUpdateHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(BasicPushBannerUI basicPushBannerUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = basicPushBannerUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(GroupSpeakPermissionManageActivity groupSpeakPermissionManageActivity, SpeakPermissionMode speakPermissionMode, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupSpeakPermissionManageActivity;
        this.l0 = speakPermissionMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(FormatSessionViewHolder formatSessionViewHolder, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatSessionViewHolder;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(IMOnceViewPictureFeedViewHolder iMOnceViewPictureFeedViewHolder, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMOnceViewPictureFeedViewHolder;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder, IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = iMStoryVideoFeedViewHolder;
        this.l0 = iMStoryVideoFeedViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(IMChangeStoryVideoFeedViewHolder iMChangeStoryVideoFeedViewHolder, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMChangeStoryVideoFeedViewHolder;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(CommonListUserActiveViewModel commonListUserActiveViewModel, FollowStatus followStatus, int i) {
        super(1);
        this.$t = i;
        this.l1 = commonListUserActiveViewModel;
        this.l0 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ActionbarButtonConf actionbarButtonConf, ActionbarNetConfig actionbarNetConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = actionbarButtonConf;
        this.l1 = actionbarNetConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(IMUser iMUser, SingleAtMemberListViewModel singleAtMemberListViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMUser;
        this.l1 = singleAtMemberListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(StreakLabelUI streakLabelUI, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = streakLabelUI;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(PetElfServiceImpl petElfServiceImpl, PetElfServiceImpl petElfServiceImpl2, Function1<? super JSONObject, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = petElfServiceImpl;
        this.l0 = petElfServiceImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(PetFloatingWindow petFloatingWindow, DuxPopoverEntranceMenuView.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l1 = petFloatingWindow;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(User user, User user2, Set<C1724890usW> set) {
        super(1);
        this.$t = set;
        this.l1 = user;
        this.l0 = user2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(List list, List<Message> list2, MediaCommentCardRequestHandler mediaCommentCardRequestHandler) {
        super(1);
        this.$t = mediaCommentCardRequestHandler;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(List list, List<Message> list2, MentionCommentCardRequestHandler mentionCommentCardRequestHandler) {
        super(1);
        this.$t = mentionCommentCardRequestHandler;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(Pair pair, Pair<Integer, Integer> pair2, C1729090uzI c1729090uzI) {
        super(1);
        this.$t = c1729090uzI;
        this.l0 = pair;
        this.l1 = pair2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(Function2 function2, Function2<? super Boolean, ? super String, Unit> function22, InterfaceC1725230ut4 interfaceC1725230ut4) {
        super(1);
        this.$t = interfaceC1725230ut4;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(Ref.ObjectRef objectRef, Ref.ObjectRef<UrlModel> objectRef2, Ref.ObjectRef<String> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        super/*com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder*/.LIZ((Message) aLambdaS507S0200000_34.l0, (BaseContent) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        super/*com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder*/.LIZ((Message) aLambdaS507S0200000_34.l0, (BaseContent) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMError iMError = (IMError) obj;
        SendMessageMonitor.LIZJ((Message) aLambdaS507S0200000_34.l1, iMError);
        IRequestListener iRequestListener = (IRequestListener) aLambdaS507S0200000_34.l0;
        if (iRequestListener != null) {
            iRequestListener.onFailure(iMError);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        CommonListUserActiveViewModel commonListUserActiveViewModel = (CommonListUserActiveViewModel) aLambdaS507S0200000_34.l1;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        commonListUserActiveViewModel.cl1(secUid, (FollowStatus) aLambdaS507S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PetElfServiceImpl) aLambdaS507S0200000_34.l1).getClass();
        ((Function1) aLambdaS507S0200000_34.l0).invoke(PetElfServiceImpl.LJIILL(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        return Boolean.valueOf(ActionbarNetConfig.LJ((ActionbarButtonConf) aLambdaS507S0200000_34.l0, (ActionbarNetConfig) aLambdaS507S0200000_34.l1, (ActionbarShowInfo) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        return Boolean.valueOf(ActionbarNetConfig.LJ((ActionbarButtonConf) aLambdaS507S0200000_34.l0, (ActionbarNetConfig) aLambdaS507S0200000_34.l1, (ActionbarShowInfo) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        BaseEmoji it = (BaseEmoji) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1739620vGH) aLambdaS507S0200000_34.l1).LLLZI((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS507S0200000_34.l0), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1716840ufX setState = (C1716840ufX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1716840ufX.LIZ(setState, (Message) aLambdaS507S0200000_34.l1, (C1716730ufM) aLambdaS507S0200000_34.l0, true, 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        BaseEmoji it = (BaseEmoji) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((C1739620vGH) aLambdaS507S0200000_34.l1).LLLZIIL((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS507S0200000_34.l0), it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<? extends Emoji> list = (List) obj;
        if (list != null && !list.isEmpty()) {
            ((BirthdayBarUI) aLambdaS507S0200000_34.l1).initView((View) aLambdaS507S0200000_34.l0);
            ((BirthdayBarUI) aLambdaS507S0200000_34.l1).initData(list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((GreetingEmojiBarUI) aLambdaS507S0200000_34.l1).showWithAnimation();
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SayHelloBarUI) aLambdaS507S0200000_34.l1).showWithAnimation();
        } else {
            View view = (View) aLambdaS507S0200000_34.l0;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ((Function2) aLambdaS507S0200000_34.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()), ((C1735930vAK) ((InterfaceC1725230ut4) aLambdaS507S0200000_34.l1)).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ((Function2) aLambdaS507S0200000_34.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()), ((C1735930vAK) ((InterfaceC1725230ut4) aLambdaS507S0200000_34.l1)).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ((Function2) aLambdaS507S0200000_34.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()), ((C1735930vAK) ((InterfaceC1725230ut4) aLambdaS507S0200000_34.l1)).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ((Function2) aLambdaS507S0200000_34.l0).invoke(Boolean.valueOf(((Boolean) obj).booleanValue()), ((C1711690uXE) ((InterfaceC1725230ut4) aLambdaS507S0200000_34.l1)).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1722430uoY) aLambdaS507S0200000_34.l1).LJIILL((Context) aLambdaS507S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        BaseEmoji it = (BaseEmoji) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1739790vGY) aLambdaS507S0200000_34.l1).LLLZI((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS507S0200000_34.l0), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View chatAudio;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((!((ChatCallSelectBottomChannel) aLambdaS507S0200000_34.l0).LIZLLL || !zBooleanValue) && (chatAudio = ((ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1) aLambdaS507S0200000_34.l1).getChatAudio()) != null) {
            C1707880uR5.LIZLLL(chatAudio);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View chatVideo;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if ((!((ChatCallSelectBottomChannel) aLambdaS507S0200000_34.l0).LIZJ || !zBooleanValue) && (chatVideo = ((ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1) aLambdaS507S0200000_34.l1).getChatVideo()) != null) {
            C1707880uR5.LIZLLL(chatVideo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        BaseEmoji it = (BaseEmoji) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((C1739790vGY) aLambdaS507S0200000_34.l1).LLLZIIL((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS507S0200000_34.l0), it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View.OnClickListener it = (View.OnClickListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicViewHolder) aLambdaS507S0200000_34.l1).o3(true);
        ((C1702080uHj) aLambdaS507S0200000_34.l0).LJJIJ = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ReplyEmojiCellLogic replyEmojiCellLogic = (ReplyEmojiCellLogic) aLambdaS507S0200000_34.l1;
        C1708260uRh c1708260uRh = (C1708260uRh) aLambdaS507S0200000_34.l0;
        return replyEmojiCellLogic.showEmojiList(c1708260uRh.LIZJ, c1708260uRh.LJ, c1708260uRh.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ReplyEmojiCellLogic replyEmojiCellLogic = (ReplyEmojiCellLogic) aLambdaS507S0200000_34.l1;
        C1708260uRh c1708260uRh = (C1708260uRh) aLambdaS507S0200000_34.l0;
        return replyEmojiCellLogic.showEmojiList(c1708260uRh.LIZJ, c1708260uRh.LJ, c1708260uRh.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        ((InterfaceC1710670uVa) aLambdaS507S0200000_34.l1).preloadView(context, ((C1710780uVl) aLambdaS507S0200000_34.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        ((InterfaceC1710680uVb) aLambdaS507S0200000_34.l1).preloadView(context, ((C1710780uVl) aLambdaS507S0200000_34.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        boolean z;
        float fFloatValue = ((Number) obj).floatValue();
        RemoteImageView remoteImageView = ((GifViewHolder) aLambdaS507S0200000_34.l1).M4;
        C1730950v2I c1730950v2I = (C1730950v2I) aLambdaS507S0200000_34.l0;
        if (c1730950v2I != null) {
            z = c1730950v2I.LJJLIIIJLJLI;
        } else {
            z = false;
        }
        C2143108La.LIZ(fFloatValue, remoteImageView, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ServiceComponentConf serviceComponentConf = (ServiceComponentConf) obj;
        if (serviceComponentConf != null) {
            PlatformConfManager.LIZJ.put(((SessionInfo) aLambdaS507S0200000_34.l1).getConversationId(), serviceComponentConf);
        }
        ((Function1) aLambdaS507S0200000_34.l0).invoke(serviceComponentConf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        ImageView imageView = ((FormatTitleFollowUI) aLambdaS507S0200000_34.l1).followedView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedView");
            imageView = null;
        }
        imageView.setVisibility(0);
        ((ObjectAnimator) aLambdaS507S0200000_34.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.FORMAT, "update state success", null);
        ((FormatSingleChatTopbarLogic) aLambdaS507S0200000_34.l1).saveLocalGuideCache((AvatarStateStatus) aLambdaS507S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        Function0<Unit> function0 = ((C1703290uJg) aLambdaS507S0200000_34.l1).LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = (Function0) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element;
        if (function02 != null) {
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        long jLongValue;
        SuggestMsg suggestMsg = (SuggestMsg) obj;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        EventBus.getDefault().post(new C1715910ue2(suggestMsg));
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(((SmartAssistantDialogFragment.EnterParams) aLambdaS507S0200000_34.l0).c);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C20459814uv.LIZIZ(suggestMsg, "send", jLongValue, null);
        ((SmartAssistantDialogFragment) aLambdaS507S0200000_34.l1).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseRedPacketNewStyleCellUI) aLambdaS507S0200000_34.l1).unRegisterSubscriber();
        C1AYN.LJIIL(((BaseRedPacketNewStyleCellUI) aLambdaS507S0200000_34.l1).getCurrentMessage(), Integer.valueOf(((BaseRedPacketContent) aLambdaS507S0200000_34.l0).getRedPacketType()), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS507S0200000_34.l0;
        String conversationId = ((PetFansRedPacketCellUI) aLambdaS507S0200000_34.l1).getCurrentMessage().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        new C1734240v7b(fragmentActivity, (IMUser) obj, conversationId).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Pair pair = (Pair) obj;
        ((ShareMLBBGameCellUI) aLambdaS507S0200000_34.l1).logGameInviteCardClick(((Number) pair.getSecond()).intValue(), (IMGameShareInviteContent) aLambdaS507S0200000_34.l0);
        ((ShareMLBBGameCellUI) aLambdaS507S0200000_34.l1).reportServer((C1730260v1B) pair.getFirst(), ((Number) pair.getSecond()).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ShareRedPacketCellUI) aLambdaS507S0200000_34.l1).unRegisterSubscriber();
        C1AYN.LJIIL(((ShareRedPacketCellUI) aLambdaS507S0200000_34.l1).getCurrentMessage(), Integer.valueOf(((BaseRedPacketContent) aLambdaS507S0200000_34.l0).getRedPacketType()), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            int errorCode = ((ApiException) th).getErrorCode();
            boolean z = C1729080uzH.LIZ;
            if (errorCode == 2053) {
                ((CompilationInfoCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJI((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            int errorCode = ((ApiException) th).getErrorCode();
            boolean z = C1729080uzH.LIZ;
            if (errorCode == 2053) {
                ((PlayletInfoCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJI((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, !r0.isFirstShow, (List) aLambdaS507S0200000_34.l0, false, ((ActionBarLogic) aLambdaS507S0200000_34.l1).canShowByPriority, false, false, 108);
        c1720120ukpLIZ.i = "showWithCache";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        String secSender = ((Message) aLambdaS507S0200000_34.l0).getSecSender();
        secSender.toString();
        UrlModel avatarThumb = null;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(secSender, secUid)) {
            SimpleDraweeView simpleDraweeView = ((IMChangeStoryImageFeedViewHolder) aLambdaS507S0200000_34.l1).Q;
            if (iMUser != null) {
                UrlModel avatarLarger = iMUser.getAvatarLarger();
                if (avatarLarger == null && (avatarLarger = iMUser.getAvatarSmall()) == null) {
                    if (iMUser != null) {
                        avatarThumb = iMUser.getAvatarThumb();
                    }
                } else {
                    avatarThumb = avatarLarger;
                }
            }
            ImFrescoHelper.LIZ(simpleDraweeView, avatarThumb, "IMChangeStoryImageFeedViewHolder1");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        String secSender = ((Message) aLambdaS507S0200000_34.l0).getSecSender();
        UrlModel avatarThumb = null;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(secSender, secUid)) {
            AvatarImageView avatarImageView = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).p1;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            }
            ImFrescoHelper.LIZ(avatarImageView, avatarThumb, "IMChangeStoryVideoFeedViewHolder");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, !((ActionBarLogic) aLambdaS507S0200000_34.l1).isFirstShow, CollectionsKt___CollectionsKt.toMutableList((Collection) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element), false, ((ActionBarLogic) aLambdaS507S0200000_34.l1).canShowByPriority, false, false, 108);
        c1720120ukpLIZ.i = "showWithCache";
        return c1720120ukpLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException {
        C970260bFN c = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(c, "c");
        StreakLabelUI streakLabelUI = (StreakLabelUI) aLambdaS507S0200000_34.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS507S0200000_34.l0;
        C15NZ c15nz = (C15NZ) streakLabelUI.LJ.getValue();
        if (c15nz != null && Integer.valueOf(c15nz.LIZ) != null && c15nz.LIZ != StreakState.LIGHT_DOWN.getState()) {
            C1747460vSv.LIZJ(fragmentActivity, c.LIZ, null, "streak_head_icon", null, null, 52);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = ((Conversation) aLambdaS507S0200000_34.l0).getConversationId();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((GroupPetSpaceWindow) aLambdaS507S0200000_34.l1, 870);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Conversation conversation = it.LIZ;
        Message messageZ2 = ((BaseNoticeCardViewHolder) aLambdaS507S0200000_34.l1).Z2();
        Map<String, Object> map = IMChatMilestoneSetting.LIZ;
        C1747460vSv.LIZJ((Context) aLambdaS507S0200000_34.l0, conversation, messageZ2, "continued_chat_notice", null, IMChatMilestoneSetting.LIZ(((BaseNoticeCardViewHolder) aLambdaS507S0200000_34.l1).R4, it.LIZ.isGroupChat()), 16);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = ((Conversation) aLambdaS507S0200000_34.l0).getConversationId();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((PetFloatingWindow) aLambdaS507S0200000_34.l1, 884);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String displayName;
        UrlModel urlModel = (UrlModel) obj;
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        SingleChatAIMember singleChatAIMember = new SingleChatAIMember();
        IMUser iMUser = (IMUser) aLambdaS507S0200000_34.l0;
        SingleAtMemberListViewModel singleAtMemberListViewModel = (SingleAtMemberListViewModel) aLambdaS507S0200000_34.l1;
        singleChatAIMember.setImUser(iMUser);
        Conversation conversationXl1 = singleAtMemberListViewModel.xl1();
        if (conversationXl1 == null || (displayName = ConversationExtKt.LJJZZI(conversationXl1)) == null) {
            displayName = iMUser.getDisplayName();
        }
        singleChatAIMember.setTitle(displayName);
        singleChatAIMember.setAvatar(urlModel);
        return singleChatAIMember;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int i;
        C970080bF5 c970080bF5 = (C970080bF5) obj;
        View view = (View) aLambdaS507S0200000_34.l0;
        if (c970080bF5.a) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        ((View) aLambdaS507S0200000_34.l0).setPadding(0, 0, ZoomUtils.LJI((Context) ((AdReportUI) aLambdaS507S0200000_34.l1).getInjectionAware().get(Context.class, null), c970080bF5.b), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Conversation[] conversationArr;
        HighIntentionLogic highIntentionLogic = (HighIntentionLogic) aLambdaS507S0200000_34.l1;
        UpdateConversationInfo updateConversationInfo = ((C1710510uVK) obj).LIZIZ;
        Conversation conversation = null;
        if (updateConversationInfo != null) {
            if (updateConversationInfo.conversation != null) {
                if (updateConversationInfo != null) {
                    conversation = updateConversationInfo.conversation;
                }
            } else if (updateConversationInfo != null && (conversationArr = updateConversationInfo.conversations) != null) {
                SessionInfo sessionInfo = (SessionInfo) aLambdaS507S0200000_34.l0;
                int length = conversationArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Conversation conversation2 = conversationArr[i];
                    if (Intrinsics.areEqual(conversation2.getConversationId(), sessionInfo.getConversationId())) {
                        conversation = conversation2;
                        break;
                    }
                    i++;
                }
            }
        }
        highIntentionLogic.updateState(conversation);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1722680uox setState = (C1722680uox) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        SessionInfo sessionInfo = (SessionInfo) ((HighIntentionLogic) aLambdaS507S0200000_34.l1).getInjectionAware().get(SessionInfo.class, null);
        AbstractC1721230umc value = ((HighIntentionLogic) aLambdaS507S0200000_34.l1).getTitleController().getTitleScene().getValue();
        value.getClass();
        return C1722670uow.LIZ(sessionInfo, value instanceof C1721240umd, (Conversation) aLambdaS507S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        InfoOtherResponse infoOtherResponse = (InfoOtherResponse) obj;
        C0MOR c0morLJJZ = infoOtherResponse.LJJZ();
        if (c0morLJJZ != null) {
            ((SingleChatListLogic) aLambdaS507S0200000_34.l1).tryInsertExpressionTags(c0morLJJZ);
        }
        List<C1723280upv> listLJLJJL = infoOtherResponse.LJLJJL();
        if (listLJLJJL != null) {
            ((SingleChatListLogic) aLambdaS507S0200000_34.l1).tryInsertNotice(listLJLJJL, (Conversation) aLambdaS507S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadData net failed ");
        sb.append((Throwable) obj);
        sb.append(' ');
        IMLog.i("AutoGreetingEmojiBarLogic", StringBuilderCache.release(sb));
        ((AutoGreetingEmojiBarLogic) aLambdaS507S0200000_34.l1).fechFromMessage((Function1) aLambdaS507S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        C1712920uZD c1712920uZD = (C1712920uZD) obj;
        if (c1712920uZD == null) {
            C1712840uZ5 c1712840uZ5 = ((GreetingEmojiBarUI) aLambdaS507S0200000_34.l1).mView;
            if (c1712840uZ5 != null && (interceptTouchLinearLayout = c1712840uZ5.LJIIIIZZ) != null) {
                interceptTouchLinearLayout.setVisibility(8);
            }
        } else {
            GreetingEmojiBarUI greetingEmojiBarUI = (GreetingEmojiBarUI) aLambdaS507S0200000_34.l1;
            if (greetingEmojiBarUI.mView == null) {
                greetingEmojiBarUI.mView = new GreetingEmojiBarUI.GreetingEmojiBarViewHolder(greetingEmojiBarUI, (View) aLambdaS507S0200000_34.l0);
            }
            C1712840uZ5 c1712840uZ52 = ((GreetingEmojiBarUI) aLambdaS507S0200000_34.l1).mView;
            if (c1712840uZ52 != null) {
                c1712840uZ52.LIZ(c1712920uZD);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMLog.LIZIZ("TextPushGuideManager", "!canShow TextPushGuideMsg by psort");
        Lazy lazy = IMMayaPushGuideUseLocalWhenPSortFailed.LIZ;
        if (((Boolean) IMMayaPushGuideUseLocalWhenPSortFailed.LIZ.getValue()).booleanValue()) {
            r1.h--;
            ((C1747320vSh) aLambdaS507S0200000_34.l1).LJ((Message) aLambdaS507S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PushLoadAnimUI) aLambdaS507S0200000_34.l1).showLoading();
        } else {
            if (C198000il.LIZ == 1) {
                ThreadUtils.LIZ(((PushLoadAnimUI) aLambdaS507S0200000_34.l1).delayAnimator);
            }
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1AK7<IMUser> c1ak7LJIJ;
        AbsUserInfoServiceLogic singleUserInfoServiceLogic = ((SingleTitleLogical) aLambdaS507S0200000_34.l1).getSingleUserInfoServiceLogic();
        if (singleUserInfoServiceLogic != null && (c1ak7LJIJ = singleUserInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LJ((Observer) aLambdaS507S0200000_34.l0);
        }
        EventBusWrapper.unregister((SingleTitleLogical) aLambdaS507S0200000_34.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws Resources.NotFoundException {
        TextView textView;
        String string;
        int i = ((C1720090ukm) obj).a;
        if (i != 0 && (textView = (TextView) ((View) aLambdaS507S0200000_34.l0)) != null) {
            if (i == 2) {
                string = PetAIMemorySetting.LIZ().LJII();
            } else {
                string = C1740710vI2.LJFF().getString(R.string.__res_0x7f114304);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
        ((SingleTypingUI) aLambdaS507S0200000_34.l1).refreshSlot();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int i;
        AbstractC1721600unD abstractC1721600unD = (AbstractC1721600unD) obj;
        View view = (View) aLambdaS507S0200000_34.l0;
        if (!Intrinsics.areEqual(abstractC1721600unD, C1721610unE.LIZ)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (!(abstractC1721600unD instanceof C1721610unE)) {
            if (abstractC1721600unD instanceof C1721590unC) {
                ((ChatVerifiedUI) aLambdaS507S0200000_34.l1).setOfficial((C1721590unC) abstractC1721600unD);
            } else if (abstractC1721600unD instanceof C1721580unB) {
                ((ChatVerifiedUI) aLambdaS507S0200000_34.l1).setRoleType((C1721580unB) abstractC1721600unD);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, TuplesKt.to(-1, (PriorityChatStickTopBarModel) aLambdaS507S0200000_34.l1), 0, (PriorityQueue) aLambdaS507S0200000_34.l0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, TuplesKt.to(-1, (PriorityChatStickTopBarModel) aLambdaS507S0200000_34.l1), 0, (PriorityQueue) aLambdaS507S0200000_34.l0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, TuplesKt.to(0, (PriorityChatStickTopBarModel) aLambdaS507S0200000_34.l1), 0, (PriorityQueue) aLambdaS507S0200000_34.l0, 23);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RemoteImageView remoteImageView = ((BasicViewHolder) aLambdaS507S0200000_34.l1).P2;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(iIntValue);
        }
        BasicViewHolder basicViewHolder = (BasicViewHolder) aLambdaS507S0200000_34.l1;
        basicViewHolder.p2((C1702080uHj) aLambdaS507S0200000_34.l0, basicViewHolder.P2, basicViewHolder.G2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FrameLayout frameLayout = ((BasicViewHolder) aLambdaS507S0200000_34.l1).V2;
        if (frameLayout != null) {
            frameLayout.setVisibility(iIntValue);
        }
        C1702080uHj c1702080uHj = (C1702080uHj) aLambdaS507S0200000_34.l0;
        C0MXT.LIZ(c1702080uHj.LJJJLL, new ALambdaS507S0200000_34((BasicViewHolder) aLambdaS507S0200000_34.l1, (BasicViewHolder<SplitDataEx<? extends BaseContent>>) c1702080uHj, (C1702080uHj) 58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        final List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CloneXPageAdapter cloneXPageAdapter = (CloneXPageAdapter) aLambdaS507S0200000_34.l1;
        final List list = (List) aLambdaS507S0200000_34.l0;
        cloneXPageAdapter.getClass();
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, it) { // from class: X.0v8Y
            public final List<BaseEmoji> a;
            public final List<BaseEmoji> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                return "refresh";
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list, "oldList");
                Intrinsics.checkNotNullParameter(it, "items");
                this.a = list;
                this.b = it;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return this.a.get(i).equals(this.b.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                BaseEmoji baseEmoji = this.a.get(i);
                BaseEmoji baseEmoji2 = this.b.get(i2);
                baseEmoji.getClass();
                if (!(baseEmoji2 instanceof BaseEmoji)) {
                    return false;
                }
                BaseEmoji baseEmoji3 = baseEmoji2;
                if (baseEmoji.getDetailEmoji() != null) {
                    return baseEmoji.getDetailEmoji().isSameItem(baseEmoji3.getDetailEmoji());
                }
                int i3 = baseEmoji3.LIZ;
                if (i3 <= 0 || i3 != baseEmoji.LIZ || !TextUtils.equals(baseEmoji3.getText(), baseEmoji.getText())) {
                    return false;
                }
                return true;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        return diffResultCalculateDiff;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RemoteImageView remoteImageView = ((BasicViewHolder) aLambdaS507S0200000_34.l1).T2;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(iIntValue);
        }
        BasicViewHolder basicViewHolder = (BasicViewHolder) aLambdaS507S0200000_34.l1;
        basicViewHolder.p2((C1702080uHj) aLambdaS507S0200000_34.l0, basicViewHolder.T2, basicViewHolder.H2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        FrameLayout frameLayout = ((BasicViewHolder) aLambdaS507S0200000_34.l1).o3;
        if (frameLayout != null) {
            frameLayout.setVisibility(iIntValue);
        }
        C1702080uHj c1702080uHj = (C1702080uHj) aLambdaS507S0200000_34.l0;
        C0MXT.LIZ(c1702080uHj.LJJJLL, new ALambdaS507S0200000_34((BasicViewHolder) aLambdaS507S0200000_34.l1, (BasicViewHolder<SplitDataEx<? extends BaseContent>>) c1702080uHj, (C1702080uHj) 60));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        UrlModel it = (UrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImFrescoHelper.LIZ(((BasicViewHolder) aLambdaS507S0200000_34.l1).G2, it, "BasicViewHolder");
        C1435805cv.LIZJ(((BasicViewHolder) aLambdaS507S0200000_34.l1).G2, ((C1702080uHj) aLambdaS507S0200000_34.l0).LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        UrlModel it = (UrlModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImFrescoHelper.LIZ(((BasicViewHolder) aLambdaS507S0200000_34.l1).H2, it, "BasicViewHolder1");
        C1435805cv.LIZJ(((BasicViewHolder) aLambdaS507S0200000_34.l1).H2, ((C1702080uHj) aLambdaS507S0200000_34.l0).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        FrescoLoadParams it = (FrescoLoadParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicViewHolder) aLambdaS507S0200000_34.l1).o3(true);
        ViewGroup viewGroup = ((BasicViewHolder) aLambdaS507S0200000_34.l1).G;
        ImageView imageView = null;
        if (viewGroup != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RemoteImageView) {
            imageView = (ImageView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        it.LIZ = imageView;
        ImFrescoHelper.loadFresco(it);
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, ((C1702080uHj) aLambdaS507S0200000_34.l0).LJIILL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMMember iMMember = (IMMember) obj;
        InterfaceC1702720uIl interfaceC1702720uIl = ((BasicViewHolder) aLambdaS507S0200000_34.l1).v4;
        if (interfaceC1702720uIl != null) {
            String strValueOf = String.valueOf(((Message) aLambdaS507S0200000_34.l0).getSender());
            ((Message) aLambdaS507S0200000_34.l0).getSecSender();
            interfaceC1702720uIl.LIZ(strValueOf, iMMember, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, (UrlModel) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element, setState.resId, setState.showAiIcon, setState.uiEnable, (String) ((Ref.ObjectRef) aLambdaS507S0200000_34.l1).element, setState.visibility, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        GeneralReplyEmojiState setState = (GeneralReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean zIsWallpaperFinalSet = ((GeneralReplyEmojiCellLogic) aLambdaS507S0200000_34.l1).getCellInteract().isWallpaperFinalSet();
        C1705440uN9 c1705440uN9 = (C1705440uN9) aLambdaS507S0200000_34.l0;
        return setState.copy(true, zIsWallpaperFinalSet, c1705440uN9.LIZ, ((GeneralReplyEmojiCellLogic) aLambdaS507S0200000_34.l1).handleClick, c1705440uN9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ((AuthorInfoUI) aLambdaS507S0200000_34.l1).bindAuthorInfo(iMUser.getNickName(), iMUser.getAvatarThumb());
        } else {
            ((AuthorInfoUI) aLambdaS507S0200000_34.l1).bindAuthorInfo(((AuthorInfoState) aLambdaS507S0200000_34.l0).getContentName(), ((AuthorInfoState) aLambdaS507S0200000_34.l0).getContentThumb());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException {
        ReplyFeedbackPopup replyFeedbackPopup = (ReplyFeedbackPopup) obj;
        String schema = replyFeedbackPopup.getSchema();
        String content = replyFeedbackPopup.getContent();
        if (schema == null) {
            schema = C1709640uTv.LIZ;
        }
        C1709640uTv.LIZ = schema;
        if (content == null) {
            content = C1709640uTv.LIZIZ;
        }
        C1709640uTv.LIZIZ = content;
        C1709650uTw c1709650uTw = C1706420uOj.q;
        Context context = ((View) aLambdaS507S0200000_34.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Message message = (Message) aLambdaS507S0200000_34.l1;
        c1709650uTw.getClass();
        C1709650uTw.LIZ(message, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseRedPacketNewStyleViewHolder baseRedPacketNewStyleViewHolder = (BaseRedPacketNewStyleViewHolder) aLambdaS507S0200000_34.l1;
        EventCenter.unregisterJsEventSubscriber(baseRedPacketNewStyleViewHolder.Z4, baseRedPacketNewStyleViewHolder.a5);
        C1AYN.LJIIL(((BaseRedPacketNewStyleViewHolder) aLambdaS507S0200000_34.l1).Z2(), Integer.valueOf(((BaseRedPacketContent) aLambdaS507S0200000_34.l0).getRedPacketType()), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1752660vbJ interfaceC1752660vbJ = ((RipsHalfChatRoomFragment) aLambdaS507S0200000_34.l1).f10513t;
        boolean z = false;
        if (interfaceC1752660vbJ != null && interfaceC1752660vbJ.LIZJ(it, (View) aLambdaS507S0200000_34.l0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        ((AwemeCoverCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJII((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element, batchDetailList.getAwemeList(), batchDetailList.getFilterList());
        ((AwemeCoverCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJFF((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            int errorCode = ((ApiException) th).getErrorCode();
            boolean z = C1729080uzH.LIZ;
            if (errorCode == 2053) {
                ((AwemeCoverCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJII((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element, null, null);
            }
        }
        ((AwemeCoverCheckAndUpdateHandler) aLambdaS507S0200000_34.l1).LJFF((List) ((Ref.ObjectRef) aLambdaS507S0200000_34.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<C962480b2p> list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollPreload preload， ViewScrollPreload, preload msg ");
        sb.append((Pair) aLambdaS507S0200000_34.l0);
        IMLog.i(StringBuilderCache.release(sb));
        InterfaceC1729100uzJ interfaceC1729100uzJ = ((C1729090uzI) aLambdaS507S0200000_34.l1).LIZLLL;
        Intrinsics.checkNotNull(list);
        interfaceC1729100uzJ.LJ(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS507S0200000_34.l0;
        String conversationId = ((PetFansRedPacketViewHolder) aLambdaS507S0200000_34.l1).Z2().getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        new C1734240v7b(fragmentActivity, (IMUser) obj, conversationId).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "Format magicmsganim tryDownloadPlaySource ,success", null);
        ((Function2) aLambdaS507S0200000_34.l0).invoke(Boolean.valueOf(zBooleanValue), ((C1711680uXD) ((InterfaceC1725230ut4) aLambdaS507S0200000_34.l1)).LIZLLL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Pair pair = (Pair) obj;
        if (!((Boolean) pair.getSecond()).booleanValue()) {
            if (((Boolean) pair.getFirst()).booleanValue()) {
                ((BasicPushBannerUI) aLambdaS507S0200000_34.l1).getAnimatorHelper().LIZIZ();
                ((BasicPushBannerUI) aLambdaS507S0200000_34.l1).onBannerShow();
            } else {
                ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
            }
        } else if (((Boolean) pair.getFirst()).booleanValue()) {
            ((BasicPushBannerUI) aLambdaS507S0200000_34.l1).getAnimatorHelper().LIZJ();
            ((BasicPushBannerUI) aLambdaS507S0200000_34.l1).onBannerShow();
        } else {
            ((BasicPushBannerUI) aLambdaS507S0200000_34.l1).getAnimatorHelper().LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GroupSpeakPermissionManageActivity) aLambdaS507S0200000_34.l1).j = !it.isEmpty();
        GroupSpeakPermissionManageActivity groupSpeakPermissionManageActivity = (GroupSpeakPermissionManageActivity) aLambdaS507S0200000_34.l1;
        if (groupSpeakPermissionManageActivity.j || ((SpeakPermissionMode) aLambdaS507S0200000_34.l0) == SpeakPermissionMode.OWNER_AND_OTHERS) {
            ((TextView) groupSpeakPermissionManageActivity._$_findCachedViewById(R.id._1j9_res_0x7f0ab35a)).setText(((GroupSpeakPermissionManageActivity) aLambdaS507S0200000_34.l1).getString(R.string.__res_0x7f1141ff, Integer.valueOf(it.size())));
            ViewExtensionsKt.LJIIIIZZ(((GroupSpeakPermissionManageActivity) aLambdaS507S0200000_34.l1)._$_findCachedViewById(R.id.cdm));
            ViewExtensionsKt.LJII(((GroupSpeakPermissionManageActivity) aLambdaS507S0200000_34.l1)._$_findCachedViewById(R.id.mhi));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String strLJI;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null) {
            strLJI = C579200Mgt.LJI(iMMember, "message_card.content.welcome", ((Conversation) aLambdaS507S0200000_34.l0).getConversationId());
            if (strLJI != null && strLJI.length() > 7) {
                StringBuilder sb = StringBuilderCache.get();
                Intrinsics.checkNotNull(strLJI);
                String strSubstring = strLJI.substring(0, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("... ");
                strLJI = StringBuilderCache.release(sb);
            }
        } else {
            strLJI = null;
        }
        TextView textView = (TextView) aLambdaS507S0200000_34.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("欢迎加入");
        sb2.append(strLJI);
        sb2.append("的粉丝群");
        textView.setText(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Long l = (Long) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get network formatId success: formatId: ");
        sb.append(l);
        IMLog.i("FormatSessionViewHolder", StringBuilderCache.release(sb));
        if (l.longValue() > 0) {
            FormatSessionViewHolder formatSessionViewHolder = (FormatSessionViewHolder) aLambdaS507S0200000_34.l1;
            Intrinsics.checkNotNull(l);
            formatSessionViewHolder.P0 = l.longValue();
            Conversation conversation = (Conversation) aLambdaS507S0200000_34.l0;
            if (conversation != null) {
                ConversationExtKt.LLLFZ(conversation, "format_id", l.toString(), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            User user = (User) aLambdaS507S0200000_34.l1;
            Set set = (Set) aLambdaS507S0200000_34.l0;
            if (user != null && PlatformAbility.LIZIZ.getFamiliar().LJIIL()) {
                if (iMUser.getFollowStatus() != user.getFollowStatus()) {
                    iMUser.setFollowStatus(user.getFollowStatus());
                }
                if (iMUser.getFollowerStatus() != user.getFollowerStatus()) {
                    iMUser.setFollowerStatus(user.getFollowerStatus());
                }
            }
            if (iMUser.getFollowStatus() == 2 && (secUid = iMUser.getSecUid()) != null && secUid.length() != 0 && !C568800MCl.LJII(iMUser.getUid())) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveStatusManager.LIZ(set, iMUser);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Conversation conversation = ((PetFloatingWindow) aLambdaS507S0200000_34.l1).LJJIJIL;
        if (conversation != null) {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            String conversationId = conversation.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((DuxPopoverEntranceMenuView.Builder) aLambdaS507S0200000_34.l0, 883);
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
            Function0<Unit> function0 = ((PetFloatingWindow) aLambdaS507S0200000_34.l1).LJJIJL;
            if (function0 != null) {
                function0.invoke();
            }
            PetFloatingWindow petFloatingWindow = (PetFloatingWindow) aLambdaS507S0200000_34.l1;
            petFloatingWindow.LJJIJL = null;
            InterfaceC1748040vTr interfaceC1748040vTr = petFloatingWindow.LJI;
            if (interfaceC1748040vTr != null) {
                interfaceC1748040vTr.LIZ("ai_chat_set");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1708830uSc resp = (C1708830uSc) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.LIZ == 0 && resp.LIZIZ != null) {
            ((LRUCache) AwemeFastEmojiDataManager.LIZ.getValue()).LIZJ(Long.valueOf(((Message) aLambdaS507S0200000_34.l1).getMsgId()), resp.LIZIZ);
        } else {
            ((LRUCache) AwemeFastEmojiDataManager.LIZ.getValue()).LIZLLL(Long.valueOf(((Message) aLambdaS507S0200000_34.l1).getMsgId()));
        }
        ((Function1) aLambdaS507S0200000_34.l0).invoke(resp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Map<String, DynamicStrategyAcbResult> dynamicResult;
        GetDynamicStrategyResponse getDynamicStrategyResponse = (GetDynamicStrategyResponse) obj;
        DynamicAcbResponse dynamicAcbResponseLJJLIIIJLJLI = getDynamicStrategyResponse.LJJLIIIJLJLI();
        if (dynamicAcbResponseLJJLIIIJLJLI != null && (dynamicResult = dynamicAcbResponseLJJLIIIJLJLI.getDynamicResult()) != null) {
            getDynamicStrategyResponse.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
            ((C1729780v0P) aLambdaS507S0200000_34.l1).LIZIZ = dynamicResult;
            String conversationId = ((SessionInfo) aLambdaS507S0200000_34.l0).getConversationId();
            getDynamicStrategyResponse.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
            C1729860v0X.LJIIIZ(getDynamicStrategyResponse, conversationId, ConfType.DYNAMIC_STRATEGY_ACB.getType());
            boolean z = false;
            EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, z, 0 == true ? 1 : 0, z, 58));
            ((C1729780v0P) aLambdaS507S0200000_34.l1).LIZLLL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        View view;
        C558270LoE c558270LoE = (C558270LoE) obj;
        SessionInfo sessionInfo = ((GuideUI) aLambdaS507S0200000_34.l1).sessionInfo;
        if (sessionInfo != null && (!ImChatBgNotifyBugfixSetting.LIZ() || !sessionInfo.getFromHalfScreen())) {
            boolean zLIZLLL = false;
            if (!c558270LoE.LIZIZ && (view = (View) aLambdaS507S0200000_34.l0) != null) {
                view.setPadding(0, 0, 0, 0);
            }
            Context context = (Context) ((GuideUI) aLambdaS507S0200000_34.l1).getInjectionAware().get(Context.class, null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS507S0200000_34.l0, R.id._2ek_res_0x7f0ab8c1);
            ChatWallpaperHelper wallpaperHelper = ((GuideUI) aLambdaS507S0200000_34.l1).getWallpaperHelper();
            if (wallpaperHelper != null) {
                zLIZLLL = wallpaperHelper.LIZLLL();
            }
            MessageViewHelper.LIZJ(textView, context, zLIZLLL, R.color.__res_0x7f060198);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<SuggestMsg> list;
        List<RecommendQuickReply> listEmptyList;
        C1713180uZd setState = (C1713180uZd) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (!((C1713300uZp) aLambdaS507S0200000_34.l0).LIZ.isEmpty()) {
            list = ((C1713300uZp) aLambdaS507S0200000_34.l0).LIZ;
        } else {
            list = setState.b;
        }
        Long l = ((C1713300uZp) aLambdaS507S0200000_34.l0).LIZIZ;
        if (!r0.LIZLLL.isEmpty()) {
            listEmptyList = ((C1713300uZp) aLambdaS507S0200000_34.l0).LIZLLL;
        } else if (!((C1713300uZp) aLambdaS507S0200000_34.l0).LIZ.isEmpty()) {
            listEmptyList = setState.d;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return C1713180uZd.LIZ(setState, null, list, l, listEmptyList, Boolean.valueOf(((SmartAssistantCombinedLogic) aLambdaS507S0200000_34.l1).isShowing()), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1709360uTT c1709360uTT = (C1709360uTT) obj;
        DmtTextView dmtTextView = ((MoveMessageTopBarUI) aLambdaS507S0200000_34.l1).contentTv;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            dmtTextView = null;
        }
        dmtTextView.setText(c1709360uTT.c);
        DmtButton dmtButton = ((MoveMessageTopBarUI) aLambdaS507S0200000_34.l1).barBtn;
        if (dmtButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barBtn");
            dmtButton = null;
        }
        dmtButton.setText(c1709360uTT.d);
        if (c1709360uTT.b) {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(0);
            IMLog2.LJIIJ(IMModuleTag.NewFloatingBar, "MoveMessageTopBarUI show", null);
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
            IMLog2.LJIIJ(IMModuleTag.NewFloatingBar, "MoveMessageTopBarUI gone", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Map<String, DynamicStrategyPanelResult> dynamicResult;
        GetDynamicStrategyResponse getDynamicStrategyResponse = (GetDynamicStrategyResponse) obj;
        DynamicFeaturePanelResponse dynamicFeaturePanelResponseLJJLIIIJLLLLLLLZ = getDynamicStrategyResponse.LJJLIIIJLLLLLLLZ();
        if (dynamicFeaturePanelResponseLJJLIIIJLLLLLLLZ != null && (dynamicResult = dynamicFeaturePanelResponseLJJLIIIJLLLLLLLZ.getDynamicResult()) != null) {
            getDynamicStrategyResponse.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
            ((C1729820v0T) aLambdaS507S0200000_34.l1).LIZIZ = dynamicResult;
            String conversationId = ((SessionInfo) aLambdaS507S0200000_34.l0).getConversationId();
            getDynamicStrategyResponse.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
            C1729860v0X.LJIIIZ(getDynamicStrategyResponse, conversationId, ConfType.DYNAMIC_STRATEGY_PANEL.getType());
            EventBusWrapper.post(new Object() { // from class: X.0v0V
            });
            ((C1729820v0T) aLambdaS507S0200000_34.l1).LIZLLL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int i;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Boolean bool = (Boolean) obj;
        View view = (View) aLambdaS507S0200000_34.l0;
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (bool.booleanValue()) {
            CoverOffsetServiceLogic coverOffsetServiceLogic = ((PushBannerUI) aLambdaS507S0200000_34.l1).getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic != null && (mutableLiveData2 = coverOffsetServiceLogic.c) != null) {
                mutableLiveData2.setValue(Integer.valueOf((int) ((PushBannerUI) aLambdaS507S0200000_34.l1).getBarHeight()));
            }
        } else {
            CoverOffsetServiceLogic coverOffsetServiceLogic2 = ((PushBannerUI) aLambdaS507S0200000_34.l1).getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic2 != null && (mutableLiveData = coverOffsetServiceLogic2.c) != null) {
                mutableLiveData.setValue(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        if (((Boolean) obj).booleanValue()) {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(0);
            CoverOffsetServiceLogic coverOffsetServiceLogic = ((StrangerBarUI) aLambdaS507S0200000_34.l1).getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic != null && (mutableLiveData2 = coverOffsetServiceLogic.d) != null) {
                Context context = ((View) aLambdaS507S0200000_34.l0).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mutableLiveData2.setValue(Integer.valueOf(ZoomUtils.LJI(context, 70)));
            }
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
            CoverOffsetServiceLogic coverOffsetServiceLogic2 = ((StrangerBarUI) aLambdaS507S0200000_34.l1).getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic2 != null && (mutableLiveData = coverOffsetServiceLogic2.d) != null) {
                mutableLiveData.setValue(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String str;
        C1720970umC c1720970umC = (C1720970umC) obj;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS507S0200000_34.l0, R.id.v02);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1720970umC.a);
        if (c1720970umC.b > 0 && !((ChatTitleUI) aLambdaS507S0200000_34.l1).inViewZoom) {
            str = " ";
        } else {
            str = "";
        }
        sb.append(str);
        textView.setText(StringBuilderCache.release(sb));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS507S0200000_34.l0, R.id.p1n);
        Intrinsics.checkNotNull(textView2);
        int i = 0;
        if (c1720970umC.b <= 0) {
            i = 8;
        }
        textView2.setVisibility(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('(');
        sb2.append(c1720970umC.b);
        sb2.append(')');
        textView2.setText(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            String strLIZ = C1729590v06.LIZ((Message) aLambdaS507S0200000_34.l0);
            TextView textViewLIZJ = ((TopMsgViewHolder) aLambdaS507S0200000_34.l1).LIZJ();
            TopMsgViewHolder topMsgViewHolder = (TopMsgViewHolder) aLambdaS507S0200000_34.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1729700v0H.LJIILL(iMUser, true, "session.name.stick_on_top", ((Message) aLambdaS507S0200000_34.l0).getConversationId()));
            sb.append(": ");
            sb.append(strLIZ);
            CharSequence charSequenceRelease = StringBuilderCache.release(sb);
            topMsgViewHolder.getClass();
            if (C404880FnP.LIZIZ) {
                charSequenceRelease = EmojiServiceProxy.get().LJIL(topMsgViewHolder.LIZJ(), charSequenceRelease);
            }
            textViewLIZJ.setText(charSequenceRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Integer num;
        C1708580uSD c1708580uSD = (C1708580uSD) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyy state = ");
        sb.append(c1708580uSD);
        sb.append(' ');
        sb.append(((View) aLambdaS507S0200000_34.l0).getHeight());
        IMLog.LIZ(StringBuilderCache.release(sb));
        final InterfaceC1708560uSB interfaceC1708560uSB = (InterfaceC1708560uSB) aLambdaS507S0200000_34.l1;
        boolean zLIZ = c1708580uSD.LIZ();
        final View view = (View) aLambdaS507S0200000_34.l0;
        if (zLIZ && interfaceC1708560uSB.getGlobalLayoutListener() == null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view");
            ChatListStillServiceLogic chatStillServiceLogic = interfaceC1708560uSB.getChatStillServiceLogic();
            if (chatStillServiceLogic != null && (num = chatStillServiceLogic.d) != null && num.intValue() > 0) {
                interfaceC1708560uSB.setMarginTopForFirstView(recyclerView);
            }
            interfaceC1708560uSB.setGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uSC
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Long l;
                    int height;
                    int height2 = view.getHeight();
                    boolean zIsShown = view.isShown();
                    Ref.IntRef intRef2 = intRef;
                    if (height2 == intRef2.element && zIsShown == booleanRef.element) {
                        return;
                    }
                    intRef2.element = height2;
                    booleanRef.element = zIsShown;
                    ChatListStillServiceLogic chatStillServiceLogic2 = interfaceC1708560uSB.getChatStillServiceLogic();
                    if (chatStillServiceLogic2 != null) {
                        if (!zIsShown) {
                            height = 0;
                        } else {
                            height = view.getHeight();
                        }
                        chatStillServiceLogic2.d = Integer.valueOf(height);
                    }
                    ChatListStillServiceLogic chatStillServiceLogic3 = interfaceC1708560uSB.getChatStillServiceLogic();
                    if (chatStillServiceLogic3 != null && (l = chatStillServiceLogic3.c) != null) {
                        InterfaceC1708560uSB<C1708580uSD> interfaceC1708560uSB2 = interfaceC1708560uSB;
                        RecyclerView recyclerView2 = recyclerView;
                        l.longValue();
                        interfaceC1708560uSB2.setMarginTopForFirstView(recyclerView2);
                    }
                    if (!zIsShown) {
                        interfaceC1708560uSB.reset(view);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), interfaceC1708560uSB.getGlobalLayoutListener());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<C1733300v65> listLIZ;
        CommentStatusResponse commentStatusResponse = (CommentStatusResponse) obj;
        ArrayList arrayList = new ArrayList();
        List<Message> list = (List) aLambdaS507S0200000_34.l0;
        MediaCommentCardRequestHandler mediaCommentCardRequestHandler = (MediaCommentCardRequestHandler) aLambdaS507S0200000_34.l1;
        for (Message message : list) {
            C1733390v6E c1733390v6ELJJLIIIJLJLI = commentStatusResponse.LJJLIIIJLJLI();
            if (c1733390v6ELJJLIIIJLJLI != null && (listLIZ = c1733390v6ELJJLIIIJLJLI.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        String strLIZ = ((C1733300v65) next).LIZ();
                        mediaCommentCardRequestHandler.getClass();
                        if (Intrinsics.areEqual(strLIZ, MediaCommentCardRequestHandler.LJIILL(message))) {
                            if (next != null) {
                                arrayList.add(new C20453114tq(mediaCommentCardRequestHandler, message, next, true, 0L, 56));
                            }
                        }
                    }
                }
            }
        }
        ((MediaCommentCardRequestHandler) aLambdaS507S0200000_34.l1).LJIILJJIL(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1733390v6E c1733390v6ELJJLIIIJLJLI;
        List<C1733300v65> listLIZ;
        CommentStatusResponse commentStatusResponse = (CommentStatusResponse) obj;
        ArrayList arrayList = new ArrayList();
        List<Message> list = (List) aLambdaS507S0200000_34.l0;
        MentionCommentCardRequestHandler mentionCommentCardRequestHandler = (MentionCommentCardRequestHandler) aLambdaS507S0200000_34.l1;
        for (Message message : list) {
            mentionCommentCardRequestHandler.getClass();
            String strLJIILL = MentionCommentCardRequestHandler.LJIILL(message);
            if (strLJIILL.length() != 0 && (c1733390v6ELJJLIIIJLJLI = commentStatusResponse.LJJLIIIJLJLI()) != null && (listLIZ = c1733390v6ELJJLIIIJLJLI.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C1733300v65) next).LIZ(), strLJIILL)) {
                            if (next != null) {
                                arrayList.add(new C20453114tq(mentionCommentCardRequestHandler, message, next, true, 0L, 56));
                            }
                        }
                    }
                }
            }
        }
        ((MentionCommentCardRequestHandler) aLambdaS507S0200000_34.l1).LJIILJJIL(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<EmojiSingleHeyCanStruct> listLJJLIIIJLJLI;
        EmojiSingleHeyCanStruct emojiSingleHeyCanStruct;
        Author author;
        String name;
        EmojiSingleHeyCanResponse emojiSingleHeyCanResponse = (EmojiSingleHeyCanResponse) obj;
        if (emojiSingleHeyCanResponse != null && (listLJJLIIIJLJLI = emojiSingleHeyCanResponse.LJJLIIIJLJLI()) != null && (emojiSingleHeyCanStruct = listLJJLIIIJLJLI.get(0)) != null && (author = emojiSingleHeyCanStruct.getAuthor()) != null && (name = author.getName()) != null) {
            ((EmojiSimilarHeadVh) aLambdaS507S0200000_34.l1).i2().setText(((EmojiSimilarHeadVh) aLambdaS507S0200000_34.l1).itemView.getContext().getString(R.string.__res_0x7f112adc, name));
            C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
            C1739510vG6 c1739510vG6 = new C1739510vG6();
            c1739510vG6.LIZ = ((EmojiDetailParams) aLambdaS507S0200000_34.l0).LJIIIZ;
            c1739510vG6.LIZIZ = name;
            c1739510vG6.LIZJ = System.currentTimeMillis();
            c1739920vGlLIZ.LJ(c1739510vG6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        GifState setState = (GifState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        GifCellLogic gifCellLogic = (GifCellLogic) aLambdaS507S0200000_34.l1;
        EmojiContent emojiContent = gifCellLogic.content;
        Message currentMessage = gifCellLogic.getCurrentMessage();
        Boolean boolValueOf = Boolean.valueOf(((GifCellLogic) aLambdaS507S0200000_34.l1).isSelfMessage());
        C1730850v28 c1730850v28 = (C1730850v28) aLambdaS507S0200000_34.l0;
        C1702080uHj c1702080uHj = c1730850v28.LIZLLL;
        boolean zUseCropViewOutlineRoundCorner = ((GifCellLogic) aLambdaS507S0200000_34.l1).useCropViewOutlineRoundCorner();
        boolean zIsWallpaperFinalSet = ((GifCellLogic) aLambdaS507S0200000_34.l1).isWallpaperFinalSet();
        GifCellLogic gifCellLogic2 = (GifCellLogic) aLambdaS507S0200000_34.l1;
        float pictureRoundCornerRadius = gifCellLogic2.getPictureRoundCornerRadius(gifCellLogic2.getContext());
        String etraMentionTips = ((GifCellLogic) aLambdaS507S0200000_34.l1).getEtraMentionTips();
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34((GifCellLogic) aLambdaS507S0200000_34.l1, 478);
        GifCellLogic gifCellLogic3 = (GifCellLogic) aLambdaS507S0200000_34.l1;
        return setState.copy(emojiContent, currentMessage, boolValueOf, c1730850v28, c1702080uHj, zUseCropViewOutlineRoundCorner, zIsWallpaperFinalSet, pictureRoundCornerRadius, etraMentionTips, aLambdaS865S0100000_34, gifCellLogic3.onMob, gifCellLogic3.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error stream ");
        sb.append(((AIPlogCellUI) aLambdaS507S0200000_34.l1).taskId);
        sb.append(" error:");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        ((AIPlogCellUI) aLambdaS507S0200000_34.l1).getSpanProvider().LIZ();
        AIPlogCellUI aIPlogCellUI = (AIPlogCellUI) aLambdaS507S0200000_34.l1;
        aIPlogCellUI.contentRender(aIPlogCellUI.renderPlogElement, (Message) aLambdaS507S0200000_34.l0, true);
        ((AIPlogCellUI) aLambdaS507S0200000_34.l1).disposable = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources resource;
        String str;
        String conversationId;
        List list = (List) obj;
        if (list != null && !list.isEmpty() && (resource = ((ResourceInfo) list.get(0)).getResource()) != null) {
            Long lValueOf = Long.valueOf(resource.getId());
            DefaultLongClickHandler defaultLongClickHandler = (DefaultLongClickHandler) aLambdaS507S0200000_34.l1;
            View view = (View) aLambdaS507S0200000_34.l0;
            long jLongValue = lValueOf.longValue();
            SessionInfo sessionInfo = defaultLongClickHandler.LIZLLL;
            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "chat";
            }
            EmojiServiceProxy.get().LJIILL();
            C1740810vIC c1740810vIC = C1740810vIC.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SessionInfo sessionInfo2 = defaultLongClickHandler.LIZLLL;
            if (sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            } else {
                conversationId = null;
            }
            c1740810vIC.LIZJ(context, str, jLongValue, conversationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Integer numLJJLIIIJLJLI;
        CardEntryResponse cardEntryResponse = (CardEntryResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the response is ");
        sb.append(cardEntryResponse);
        IMLog.i(StringBuilderCache.release(sb));
        if (cardEntryResponse != null && cardEntryResponse.LJJLIIIJLJLI() != null && (numLJJLIIIJLJLI = cardEntryResponse.LJJLIIIJLJLI()) != null && numLJJLIIIJLJLI.intValue() > 0) {
            ((LiveData) ((AddInviteFansGroupCardViewModel) aLambdaS507S0200000_34.l1).c.getValue()).postValue(cardEntryResponse);
        } else {
            ((C09DG) aLambdaS507S0200000_34.l0).onMessageCardCreatedFail((AddInviteFansGroupCardViewModel) aLambdaS507S0200000_34.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1707980uRF c1707980uRF = (C1707980uRF) aLambdaS507S0200000_34.l1;
        String str = ((C12MR) obj).logId;
        ConstValue$LeaveReason constValue$LeaveReason = (ConstValue$LeaveReason) aLambdaS507S0200000_34.l0;
        c1707980uRF.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logid", str);
            jSONObject.put("leave_reason", constValue$LeaveReason.name());
            ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
            C1707820uQz.LJII(FormatMonitorData.LeaveRoom, new C1707830uR0((String) null, jSONObject, 6));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.for4.ta.lea7", "moapisu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Throwable th = (Throwable) obj;
        C1707980uRF c1707980uRF = (C1707980uRF) aLambdaS507S0200000_34.l1;
        ConstValue$LeaveReason constValue$LeaveReason = (ConstValue$LeaveReason) aLambdaS507S0200000_34.l0;
        c1707980uRF.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("leave_reason", constValue$LeaveReason.name());
            Pair pairLJIIIIZZ = C1707820uQz.LJIIIIZZ(th, jSONObject);
            C1707820uQz.LJFF(FormatMonitorData.LeaveRoom, new C1707830uR0(((Number) pairLJIIIIZZ.getFirst()).intValue(), (String) pairLJIIIIZZ.getSecond(), jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.ch.for4.ta.lea7", "moapifa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1708630uSI c1708630uSI = (C1708630uSI) obj;
        int i = C1708620uSH.LIZ[c1708630uSI.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && c1708630uSI.b) {
                    ((FormatTitleFollowUI) aLambdaS507S0200000_34.l1).changeToRequesting();
                    ConstraintLayout constraintLayout = ((FormatTitleFollowUI) aLambdaS507S0200000_34.l1).followContainer;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followContainer");
                        constraintLayout = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, null);
                } else {
                    ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
                }
            } else {
                ((FormatTitleFollowUI) aLambdaS507S0200000_34.l1).changeToUnFollow();
            }
        } else if (c1708630uSI.b) {
            ((FormatTitleFollowUI) aLambdaS507S0200000_34.l1).startFollowAnim();
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        C1708070uRO c1708070uRO = (C1708070uRO) obj;
        if (c1708070uRO.a != FormatChatMode.INVALID) {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(0);
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        if (c1708070uRO.a == FormatChatMode.VOICE) {
            ImageView imageView = ((FormatTitleModeSwitchUI) aLambdaS507S0200000_34.l1).chatModeSwitchView;
            if (imageView != null) {
                imageView.setBackground(((View) aLambdaS507S0200000_34.l0).getContext().getDrawable(R.drawable.__res_0x7f082056));
            }
        } else {
            ImageView imageView2 = ((FormatTitleModeSwitchUI) aLambdaS507S0200000_34.l1).chatModeSwitchView;
            if (imageView2 != null) {
                imageView2.setBackground(((View) aLambdaS507S0200000_34.l0).getContext().getDrawable(R.drawable.__res_0x7f082060));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            Object value = ((C1731780v3d) aLambdaS507S0200000_34.l1).f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ImFrescoHelper.LIZ((SimpleDraweeView) value, iMUser.getAvatarThumb(), "updateBottomShareContent");
            Object value2 = ((C1731780v3d) aLambdaS507S0200000_34.l1).g.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(iMUser.getNickName());
        } else {
            Object value3 = ((C1731780v3d) aLambdaS507S0200000_34.l1).f.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ImFrescoHelper.LIZ((SimpleDraweeView) value3, ((ShareAwemeContent) aLambdaS507S0200000_34.l0).getContentThumb(), "updateBottomShareContent");
            Object value4 = ((C1731780v3d) aLambdaS507S0200000_34.l1).g.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((TextView) value4).setText(((ShareAwemeContent) aLambdaS507S0200000_34.l0).getContentName());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws Resources.NotFoundException {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
        Context context = (Context) aLambdaS507S0200000_34.l0;
        String conversationId = ((IMConversation) aLambdaS507S0200000_34.l1).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        iMIncentiveChatInvitePanelServiceImpl.getClass();
        if (c1835810xlQ != null && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{301, 302, 300}).contains(Integer.valueOf(c1835810xlQ.LIZ))) {
            String string = context.getResources().getString(R.string.__res_0x7f11424a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1838840xqJ.LIZIZ.quit().LIZLLL(context, string, conversationId, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<String> urlList;
        final UrlModel urlModel = (UrlModel) obj;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUI start ");
        sb.append(((Message) aLambdaS507S0200000_34.l0).getMsgId());
        sb.append(" urlList ");
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        sb.append(urlList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1731740v3Z c1731740v3Z = (C1731740v3Z) aLambdaS507S0200000_34.l1;
        final Message message = (Message) aLambdaS507S0200000_34.l0;
        ((FrescoLoadParams) c1731740v3Z.e.getValue()).setUrlModel(urlModel);
        if (((Boolean) ImImageRecordListExp.LIZ.getValue()).booleanValue()) {
            ((FrescoLoadParams) c1731740v3Z.e.getValue()).setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0LnG
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    List<String> urlList2;
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" showCover onFailure msg id ");
                    sb2.append(message.getMsgId());
                    sb2.append(" urlList ");
                    UrlModel urlModel2 = urlModel;
                    if (urlModel2 != null) {
                        urlList2 = urlModel2.getUrlList();
                    } else {
                        urlList2 = null;
                    }
                    sb2.append(urlList2);
                    sb2.append("  trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            });
            ((FrescoLoadParams) c1731740v3Z.e.getValue()).LJIILIIL = new BaseRequestListener() { // from class: X.0vA2
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    List<String> urlList2;
                    String path;
                    Uri sourceUri;
                    super.onRequestFailure(imageRequest, str, th, z);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" showCover onRequestFailure msg id ");
                    sb2.append(message.getMsgId());
                    sb2.append(" urlList ");
                    UrlModel urlModel2 = urlModel;
                    if (urlModel2 != null) {
                        urlList2 = urlModel2.getUrlList();
                    } else {
                        urlList2 = null;
                    }
                    sb2.append(urlList2);
                    sb2.append(" path ");
                    if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null) {
                        path = sourceUri.getPath();
                    } else {
                        path = null;
                    }
                    sb2.append(path);
                    sb2.append("  trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            };
            ImFrescoHelper.loadFresco((FrescoLoadParams) c1731740v3Z.e.getValue());
        } else {
            ImFrescoHelper.LJJIJIIJI((FrescoLoadParams) c1731740v3Z.e.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        UrlModel avatarThumb;
        IMUser iMUser = (IMUser) obj;
        IMChangeStoryVideoFeedViewHolder iMChangeStoryVideoFeedViewHolder = (IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1;
        String strLJIIJ = null;
        if (!iMChangeStoryVideoFeedViewHolder.L1) {
            EllipsizeLayout ellipsizeLayout = iMChangeStoryVideoFeedViewHolder.v2;
            if (ellipsizeLayout != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout);
            }
            AvatarImageView avatarImageView = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).V1;
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImFrescoHelper.LIZ(avatarImageView, avatarThumb, "IMChangeStoryImageFeedViewHolder");
            DuxTextView duxTextView = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).p2;
            if (duxTextView != null) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                if (iMUser != null) {
                    strLJIIJ = C1729700v0H.LJIIJ((Message) aLambdaS507S0200000_34.l0, iMUser, ((Message) aLambdaS507S0200000_34.l0).getConversationId());
                }
                duxTextView.setText(GroupPFPHelper.LIZJ(strLJIIJ));
            }
            DuxTextView duxTextView2 = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).u2;
            if (duxTextView2 != null) {
                duxTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f114640));
            }
        } else {
            EllipsizeLayout ellipsizeLayout2 = iMChangeStoryVideoFeedViewHolder.v2;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LJFF(ellipsizeLayout2);
            }
            DuxTextView duxTextView3 = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).x2;
            if (duxTextView3 != null) {
                GroupPFPHelper groupPFPHelper2 = GroupPFPHelper.a;
                if (iMUser != null) {
                    strLJIIJ = C1729700v0H.LJIIJ((Message) aLambdaS507S0200000_34.l0, iMUser, ((Message) aLambdaS507S0200000_34.l0).getConversationId());
                }
                duxTextView3.setText(GroupPFPHelper.LIZJ(strLJIIJ));
            }
            DuxTextView duxTextView4 = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).x2;
            if (duxTextView4 != null) {
                C1707880uR5.LJFF(duxTextView4);
            }
            DuxTextView duxTextView5 = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).y2;
            if (duxTextView5 != null) {
                duxTextView5.setText(C0FEA.LIZ(R.string.__res_0x7f114637));
            }
            DuxTextView duxTextView6 = ((IMChangeStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).y2;
            if (duxTextView6 != null) {
                C1707880uR5.LJFF(duxTextView6);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            C1707880uR5.LJFF((View) aLambdaS507S0200000_34.l0);
            if (ConversationExtKt.LJZL(((GuideUI) aLambdaS507S0200000_34.l1).sessionInfo)) {
                GuideUI guideUI = (GuideUI) aLambdaS507S0200000_34.l1;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS507S0200000_34.l0, R.id._2ek_res_0x7f0ab8c1);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                String strLJ = IMAbAIChatFoundationSetting.LIZJ().LJ();
                if (strLJ == null) {
                    strLJ = ((View) aLambdaS507S0200000_34.l0).getContext().getString(R.string.__res_0x7f113b13);
                    Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
                }
                String strLJIIIIZZ = IMAbAIChatFoundationSetting.LIZJ().LJIIIIZZ();
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = ((View) aLambdaS507S0200000_34.l0).getContext().getString(R.string.__res_0x7f113eb3);
                    Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getString(...)");
                }
                guideUI.handleGuideText(duxTextView, strLJ, strLJIIIIZZ);
            } else {
                GuideUI guideUI2 = (GuideUI) aLambdaS507S0200000_34.l1;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS507S0200000_34.l0, R.id._2ek_res_0x7f0ab8c1);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                String strLJ2 = IMAbAIChatFoundationSetting.LIZJ().LJ();
                if (strLJ2 == null) {
                    strLJ2 = ((View) aLambdaS507S0200000_34.l0).getContext().getString(R.string.__res_0x7f113b13);
                    Intrinsics.checkNotNullExpressionValue(strLJ2, "getString(...)");
                }
                String strLIZLLL = IMAbAIChatFoundationSetting.LIZJ().LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = ((View) aLambdaS507S0200000_34.l0).getContext().getString(R.string.__res_0x7f113b12);
                    Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getString(...)");
                }
                guideUI2.handleGuideText(duxTextView2, strLJ2, strLIZLLL);
            }
        } else {
            C1707880uR5.LIZLLL((View) aLambdaS507S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        String str;
        C1750240vXP c1750240vXP = (C1750240vXP) obj;
        SimpleDraweeView simpleDraweeView = ((PigeonGuideTopBarUI) aLambdaS507S0200000_34.l1).vIconView;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vIconView");
            simpleDraweeView = null;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        c555440Ljf.LIZ("PigeonGuideTopBarUI-icon");
        if (C1865790yXm.LJIILJJIL()) {
            str = c1750240vXP.c;
        } else {
            str = c1750240vXP.d;
        }
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView = ((PigeonGuideTopBarUI) aLambdaS507S0200000_34.l1).vContentTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vContentTv");
            duxTextView = null;
        }
        duxTextView.setText(c1750240vXP.e);
        DuxTextView duxTextView2 = ((PigeonGuideTopBarUI) aLambdaS507S0200000_34.l1).vBarBtn;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vBarBtn");
            duxTextView2 = null;
        }
        duxTextView2.setText(c1750240vXP.f);
        if (c1750240vXP.h) {
            DuxImageView duxImageView = ((PigeonGuideTopBarUI) aLambdaS507S0200000_34.l1).vCloseBtn;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCloseBtn");
                duxImageView = null;
            }
            duxImageView.setVisibility(0);
        } else {
            DuxImageView duxImageView2 = ((PigeonGuideTopBarUI) aLambdaS507S0200000_34.l1).vCloseBtn;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vCloseBtn");
                duxImageView2 = null;
            }
            duxImageView2.setVisibility(8);
        }
        if (c1750240vXP.b) {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(0);
            IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarUI_onViewCreated show", null);
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
            IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarUI_onViewCreated hide", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws NumberFormatException {
        EnterpriseChatConfigMessage enterpriseChatConfigMessageLIZ;
        String text;
        SystemContent.Key[] keyArr;
        int i;
        String str;
        EnterpriseAutoReplyGuideResponse message;
        List<SystemContent.Key> links;
        EnterpriseAutoReplyGuideResponse message2;
        C1723230upq c1723230upq = (C1723230upq) obj;
        if (c1723230upq != null && (enterpriseChatConfigMessageLIZ = c1723230upq.LIZ()) != null && enterpriseChatConfigMessageLIZ.getMessage() != null) {
            SystemContent systemContent = new SystemContent();
            C1723200upn c1723200upn = (C1723200upn) aLambdaS507S0200000_34.l1;
            EnterpriseChatConfigMessage enterpriseChatConfigMessageLIZ2 = c1723230upq.LIZ();
            if (enterpriseChatConfigMessageLIZ2 != null && (message2 = enterpriseChatConfigMessageLIZ2.getMessage()) != null) {
                text = message2.getText();
            } else {
                text = null;
            }
            systemContent.setTips(text);
            EnterpriseChatConfigMessage enterpriseChatConfigMessageLIZ3 = c1723230upq.LIZ();
            if (enterpriseChatConfigMessageLIZ3 != null && (message = enterpriseChatConfigMessageLIZ3.getMessage()) != null && (links = message.getLinks()) != null) {
                keyArr = (SystemContent.Key[]) links.toArray(new SystemContent.Key[0]);
            } else {
                keyArr = null;
            }
            systemContent.setTemplate(keyArr);
            SystemContent.Key[] template = systemContent.getTemplate();
            c1723200upn.getClass();
            if (template != null) {
                Iterator it = ArrayIteratorKt.iterator(template);
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SystemContent.Key key = (SystemContent.Key) it.next();
                    if (!TextUtils.isEmpty(key.getKey())) {
                        Map<String, String> extra = key.getExtra();
                        if (extra != null) {
                            extra.put("is_enterprise_user_notice", ProfileManager.VERSION);
                        }
                        Map<String, String> extra2 = key.getExtra();
                        if (extra2 == null || (str = extra2.get("awe_type")) == null) {
                            break;
                        }
                        i = Integer.parseInt(str);
                    }
                }
                i = 111;
                systemContent.setType(i);
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = ((Conversation) aLambdaS507S0200000_34.l0).getConversationId();
                c1743650vMmLIZIZ.LJIIJ(systemContent);
                final Conversation conversation = (Conversation) aLambdaS507S0200000_34.l0;
                c1743650vMmLIZIZ.LJIIIZ(new InterfaceC1709990uUU() { // from class: X.0uge
                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation2, Message message3, IMError iMError) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation2, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation2, Message message3) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation2, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation2, Message message3) {
                        Map<String, String> localExt = conversation.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:s_enterprise_shown_auto_reply_guide", ProfileManager.VERSION);
                        ConversationExtKt.LLLI(conversation2, localExt);
                    }
                });
            } else {
                i = 111;
                systemContent.setType(i);
                C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ2.LIZ.LIZIZ = ((Conversation) aLambdaS507S0200000_34.l0).getConversationId();
                c1743650vMmLIZIZ2.LJIIJ(systemContent);
                final Conversation conversation2 = (Conversation) aLambdaS507S0200000_34.l0;
                c1743650vMmLIZIZ2.LJIIIZ(new InterfaceC1709990uUU() { // from class: X.0uge
                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation22, Message message3, IMError iMError) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation22, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation22, Message message3) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation22, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation22, Message message3) {
                        Map<String, String> localExt = conversation2.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("a:s_enterprise_shown_auto_reply_guide", ProfileManager.VERSION);
                        ConversationExtKt.LLLI(conversation22, localExt);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BirthdayBarUI) aLambdaS507S0200000_34.l1).showWithAnimation();
            IMKevaConfig.Companion.getClass();
            if (DateUtils.isToday(C1750190vXK.LIZ().getLastBirthdayTime())) {
                List<Long> lastBirthdayUserList = C1750190vXK.LIZ().getLastBirthdayUserList();
                if (lastBirthdayUserList == null) {
                    lastBirthdayUserList = new ArrayList<>();
                }
                if (!lastBirthdayUserList.contains(Long.valueOf(((BirthdayBarUI) aLambdaS507S0200000_34.l1).getToUserId()))) {
                    lastBirthdayUserList.add(Long.valueOf(((BirthdayBarUI) aLambdaS507S0200000_34.l1).getToUserId()));
                    C1750190vXK.LIZ().setLastBirthdayUserList(lastBirthdayUserList);
                }
            } else {
                C1750190vXK.LIZ().setLastBirthdayTime(System.currentTimeMillis());
                C1750190vXK.LIZ().setLastBirthdayUserList(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((BirthdayBarUI) aLambdaS507S0200000_34.l1).getToUserId())));
            }
            C1750190vXK.LIZ().setLastBirthdayEmojiShowTime(((BirthdayBarUI) aLambdaS507S0200000_34.l1).getToUserId());
            String conversationId = ((BirthdayBarUI) aLambdaS507S0200000_34.l1).sessionInfo.getConversationId();
            C1733930v76.LIZ.getClass();
            C1733930v76.LIZJ(conversationId);
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Object objCreateFailure;
        C1721420umv c1721420umv = (C1721420umv) obj;
        if (c1721420umv.a) {
            ((ChatHintUI) aLambdaS507S0200000_34.l1).hintPerfMonitor.LIZ();
            ((ChatHintUI) aLambdaS507S0200000_34.l1).updateTitleHint(c1721420umv.b, c1721420umv.e, c1721420umv.f);
            ((View) aLambdaS507S0200000_34.l0).setVisibility(0);
            if (c1721420umv.d) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aLambdaS507S0200000_34.l0, new ACListenerS42S0100000_4((ChatHintUI) aLambdaS507S0200000_34.l1, 331));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aLambdaS507S0200000_34.l0, new View.OnClickListener() { // from class: X.04jK
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1220704jK.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1220704jK viewOnClickListenerC1220704jK, View view) {
                        String simpleName;
                        viewOnClickListenerC1220704jK.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1220704jK.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatHintUI$onViewCreated$2$2", "com_ss_android_ugc_aweme_im_business_chat_feature_title_component_ChatHintUI$onViewCreated$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view = (View) aLambdaS507S0200000_34.l0;
            try {
                String str = c1721420umv.c;
                if (str != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                    ((DmtTextView) view).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.tit1.com3.ChatHintUI$onViewCreated$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            ((View) aLambdaS507S0200000_34.l0).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws NumberFormatException {
        long j;
        String singleChatFromUserId;
        String nickName;
        IMUser iMUser = (IMUser) obj;
        ArrayList arrayList = new ArrayList();
        SessionInfo sessionInfo = (SessionInfo) aLambdaS507S0200000_34.l0;
        if (sessionInfo != null && (singleChatFromUserId = sessionInfo.getSingleChatFromUserId()) != null) {
            Long lValueOf = Long.valueOf(Long.parseLong(singleChatFromUserId));
            if (iMUser != null) {
                nickName = iMUser.getNickName();
            } else {
                nickName = null;
            }
            arrayList.add(new Pair(lValueOf, nickName));
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String uid = platformAbility.getAccount().getCurUser().getUid();
        if (uid != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        arrayList.add(new Pair(Long.valueOf(j), platformAbility.getAccount().getCurUser().getNickname()));
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            platformAbility.getFeedLiveShare().LJII();
            xrtcProxy.LJJIJL(-1L, arrayList, "chat", "chat_card", "personal", "chat_feed_invite_message_card", (XrMobParams) aLambdaS507S0200000_34.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        List<String> urlList;
        int i;
        final UrlModel urlModel = (UrlModel) obj;
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUI start ");
        sb.append(((Message) aLambdaS507S0200000_34.l0).getMsgId());
        sb.append(" urlList ");
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        sb.append(urlList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1731780v3d c1731780v3d = (C1731780v3d) aLambdaS507S0200000_34.l1;
        final Message message = (Message) aLambdaS507S0200000_34.l0;
        c1731780v3d.h2().setUrlModel(urlModel);
        if (C1731780v3d.l2(message)) {
            int msgType = message.getMsgType();
            if (msgType != 2 && msgType != 27 && msgType != 141 && msgType != 153) {
                i = R.drawable.im_ic_video_invalid;
            } else {
                i = R.drawable.im_ic_pic_invalid;
            }
            c1731780v3d.h2().LJ = i;
            c1731780v3d.h2().LJJIIZ = ContextCompat.getDrawable(c1731780v3d.itemView.getContext(), i);
        }
        if (((Boolean) ImImageRecordListExp.LIZ.getValue()).booleanValue()) {
            c1731780v3d.h2().setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0LnF
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    List<String> urlList2;
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" showCover onFailure msg id ");
                    sb2.append(message.getMsgId());
                    sb2.append(" urlList ");
                    UrlModel urlModel2 = urlModel;
                    if (urlModel2 != null) {
                        urlList2 = urlModel2.getUrlList();
                    } else {
                        urlList2 = null;
                    }
                    sb2.append(urlList2);
                    sb2.append("  trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            });
            c1731780v3d.h2().LJIILIIL = new BaseRequestListener() { // from class: X.0vA1
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    List<String> urlList2;
                    String path;
                    Uri sourceUri;
                    super.onRequestFailure(imageRequest, str, th, z);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" showCover onRequestFailure msg id ");
                    sb2.append(message.getMsgId());
                    sb2.append(" urlList ");
                    UrlModel urlModel2 = urlModel;
                    if (urlModel2 != null) {
                        urlList2 = urlModel2.getUrlList();
                    } else {
                        urlList2 = null;
                    }
                    sb2.append(urlList2);
                    sb2.append(" path ");
                    if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null) {
                        path = sourceUri.getPath();
                    } else {
                        path = null;
                    }
                    sb2.append(path);
                    sb2.append("  trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }
            };
            ImFrescoHelper.loadFresco(c1731780v3d.h2());
        } else {
            ImFrescoHelper.LJJIJIIJI(c1731780v3d.h2());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        C1708830uSc resp = (C1708830uSc) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.LIZ == 1) {
            ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZLLL.invoke();
        } else {
            Message message = (Message) aLambdaS507S0200000_34.l0;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            Message messageLJIIL = ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZIZ.LJIIL();
            if (messageLJIIL != null) {
                lValueOf2 = Long.valueOf(messageLJIIL.getMsgId());
            } else {
                lValueOf2 = null;
            }
            if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshFastEmoji msgId != ");
                Message messageLJIIL2 = ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZIZ.LJIIL();
                if (messageLJIIL2 != null) {
                    lValueOf3 = Long.valueOf(messageLJIIL2.getMsgId());
                } else {
                    lValueOf3 = null;
                }
                sb.append(lValueOf3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } else if (!IMChatAwemeDetailRecEmojiExp.LIZ()) {
                if (resp.LIZ == 3) {
                    ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZ(resp);
                } else {
                    ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZLLL.invoke();
                }
            } else {
                C1708260uRh c1708260uRh = resp.LIZIZ;
                int i = resp.LIZ;
                if (i == 3) {
                    ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZ(resp);
                } else if (i == 4 || i == 2) {
                    ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZLLL.invoke();
                } else if (c1708260uRh != null) {
                    List<String> list = c1708260uRh.LIZJ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (String str : list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(str);
                        sb2.append(']');
                        arrayList.add(StringBuilderCache.release(sb2));
                    }
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    int size = mutableList.size();
                    String str2 = c1708260uRh.LJFF;
                    if (mutableList.size() < 3) {
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "refreshFastEmoji emojiList.size < FAST_EMOJI_COUNT", null);
                        for (String str3 : EmojiServiceProxy.get().getSmallService().LIZJ(3)) {
                            if (!mutableList.contains(str3)) {
                                mutableList.add(str3);
                                if (mutableList.size() >= 3) {
                                    break;
                                }
                            }
                        }
                    }
                    ((SmallEmojiReplyComponent) aLambdaS507S0200000_34.l1).LIZIZ(size, str2, EmojiServiceProxy.get().getSmallService().LIZIZ(null, mutableList, 3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException, UnsupportedEncodingException {
        String conversationId;
        boolean z;
        FormatData aiFormatData;
        IMUser iMUser = (IMUser) obj;
        HashMap map = new HashMap();
        Bundle formatCommonLogParams = C1754270vdu.LJ().getFormatCommonLogParams((Context) aLambdaS507S0200000_34.l0);
        String str = "";
        if (formatCommonLogParams != null) {
            String string = formatCommonLogParams.getString("format_enter_from");
            if (string == null) {
                string = "";
            }
            map.put("format_enter_from", string);
            String string2 = formatCommonLogParams.getString("format_enter_method");
            if (string2 == null) {
                string2 = "";
            }
            map.put("format_enter_method", string2);
            String string3 = formatCommonLogParams.getString("chat_id");
            if (string3 == null) {
                string3 = "";
            }
            map.put("format_chat_id", string3);
        }
        Context context = (Context) aLambdaS507S0200000_34.l0;
        Conversation conversation = (Conversation) aLambdaS507S0200000_34.l1;
        String string4 = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        boolean zLLJILJIL = ConversationExtKt.LLJILJIL((Conversation) aLambdaS507S0200000_34.l1, true);
        int followStatus = C1754270vdu.LJ().getFollowStatus((Context) aLambdaS507S0200000_34.l0);
        if (iMUser != null && iMUser.isAiDoubleMain()) {
            z = true;
        } else {
            z = false;
        }
        C404110FmA c404110FmA = new C404110FmA(zLLJILJIL, followStatus, map, z);
        Intrinsics.checkNotNullParameter(context, "context");
        if (iMUser == null) {
            DuxToast.showText(context, "网络错误，请稍后重试");
        } else {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            String curUserId = platformAbility.getAccount().getCurUserId();
            FormatData aiFormatData2 = iMUser.getAiFormatData();
            if (aiFormatData2 != null) {
                string4 = Long.valueOf(aiFormatData2.getOwnerUid()).toString();
            }
            if (Intrinsics.areEqual(curUserId, string4) && (c404110FmA.LIZLLL || ((aiFormatData = iMUser.getAiFormatData()) != null && aiFormatData.getTeamType() == 0))) {
                IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", "chat");
                linkedHashMap.put("enter_method", "ai_group_chat");
                iIMInternalFormatServiceLJ.openMyManagerPage(context, linkedHashMap);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("conversation_id", conversationId);
                String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8");
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("enter_from", "chat");
                map2.put("enter_method", "ai_group_chat");
                map2.put("action_type", "click_ai_information");
                map2.put("log_extra", strEncode);
                if (conversationId == null) {
                    conversationId = "";
                }
                map2.put("conversation_id", conversationId);
                if (c404110FmA.LIZ) {
                    map2.put("follow_status", String.valueOf(c404110FmA.LIZIZ));
                    map2.putAll(c404110FmA.LIZJ);
                }
                InterfaceC1820250xMK format = platformAbility.getFormat();
                String uid = iMUser.getUid();
                if (uid != null) {
                    str = uid;
                }
                format.launchUserProfile(str, context, true, map2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws JSONException {
        String tosKey;
        String secretKey;
        Boolean boolValueOf;
        String skey;
        String uuid;
        Boolean boolValueOf2;
        String avaliableSkey;
        String playUrl;
        String tosKey2;
        String uuid2;
        C1733920v75 c1733920v75LIZIZ;
        C1733920v75 c1733920v75LIZIZ2;
        String secretKey2;
        EncryptModel encryptModelLIZIZ;
        EncryptModel encryptModelLIZIZ2;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb tokKey ");
        EncryptedVideoContent encryptedVideoContent = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).P;
        String uuid3 = null;
        if (encryptedVideoContent != null) {
            tosKey = encryptedVideoContent.getTosKey();
        } else {
            tosKey = null;
        }
        sb.append(tosKey);
        sb.append(" cur secretKey ");
        EncryptedVideoContent encryptedVideoContent2 = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).P;
        if (encryptedVideoContent2 != null) {
            secretKey = encryptedVideoContent2.getSecretKey();
        } else {
            secretKey = null;
        }
        sb.append(secretKey);
        sb.append(" isNewTranscodeType: ");
        if (c1752000vaF != null && (encryptModelLIZIZ2 = c1752000vaF.LIZIZ()) != null) {
            boolValueOf = Boolean.valueOf(encryptModelLIZIZ2.isNewTranscodeType());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" new key: ");
        if (c1752000vaF != null && (encryptModelLIZIZ = c1752000vaF.LIZIZ()) != null) {
            skey = encryptModelLIZIZ.getSkey();
        } else {
            skey = null;
        }
        sb.append(skey);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c1752000vaF != null && c1752000vaF.LJFF()) {
            ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).LJJI(c1752000vaF);
            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = (IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1;
            iMStoryVideoFeedViewHolder.U = true;
            C1752030vaI c1752030vaI = iMStoryVideoFeedViewHolder.R;
            EncryptModel encryptModelLIZIZ3 = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ3 != null) {
                EncryptedVideoContent encryptedVideoContent3 = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).P;
                if (encryptedVideoContent3 != null) {
                    secretKey2 = encryptedVideoContent3.getSecretKey();
                } else {
                    secretKey2 = null;
                }
                avaliableSkey = encryptModelLIZIZ3.getAvaliableSkey(secretKey2);
            } else {
                avaliableSkey = null;
            }
            c1752030vaI.LJIIIIZZ = avaliableSkey;
            C1752030vaI c1752030vaI2 = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).R;
            EncryptModel encryptModelLIZIZ4 = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ4 != null) {
                playUrl = encryptModelLIZIZ4.getPlayUrl();
            } else {
                playUrl = null;
            }
            c1752030vaI2.LJI = playUrl;
            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder2 = (IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1;
            C1752030vaI c1752030vaI3 = iMStoryVideoFeedViewHolder2.R;
            EncryptedVideoContent encryptedVideoContent4 = iMStoryVideoFeedViewHolder2.P;
            if (encryptedVideoContent4 != null) {
                tosKey2 = encryptedVideoContent4.getTosKey();
            } else {
                tosKey2 = null;
            }
            c1752030vaI3.LJII = tosKey2;
            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder3 = (IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1;
            iMStoryVideoFeedViewHolder3.x = iMStoryVideoFeedViewHolder3.R.LJI;
            C1733910v74 c1733910v74 = C1733910v74.a;
            Message message = iMStoryVideoFeedViewHolder3.c;
            if (message != null) {
                uuid2 = message.getUuid();
            } else {
                uuid2 = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1733910v74.getClass();
            if (uuid2 != null && (c1733920v75LIZIZ2 = C1733910v74.LIZIZ(uuid2)) != null) {
                c1733920v75LIZIZ2.LJI = Long.valueOf(jCurrentTimeMillis);
            }
            Message message2 = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).c;
            if (message2 != null) {
                uuid3 = message2.getUuid();
            }
            boolean z = c1752000vaF.LJ;
            if (uuid3 != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid3)) != null) {
                c1733920v75LIZIZ.LJ = z;
            }
            ((Function0) aLambdaS507S0200000_34.l0).invoke();
        } else {
            IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder4 = (IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1;
            iMStoryVideoFeedViewHolder4.R.LJI = "";
            C1733910v74 c1733910v742 = C1733910v74.a;
            Message message3 = iMStoryVideoFeedViewHolder4.c;
            if (message3 != null) {
                uuid = message3.getUuid();
            } else {
                uuid = null;
            }
            c1733910v742.getClass();
            C1733920v75 c1733920v75LIZIZ3 = C1733910v74.LIZIZ(uuid);
            if (c1733920v75LIZIZ3 != null) {
                c1733920v75LIZIZ3.LJFF = null;
            }
            String strLJJII = ((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).LJJII();
            C558610Lom c558610Lom = new C558610Lom(-1000);
            c558610Lom.LIZ(-1002L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "getVideoUrlWithCached";
            C1752310vak.LIZIZ(strLJJII, c558620Lon);
            C1752310vak.LJFF(((IMStoryVideoFeedViewHolder) aLambdaS507S0200000_34.l1).LJJII(), UGCMonitor.TYPE_VIDEO, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ch.kb  getVideoUrlWithCached fail ");
            if (c1752000vaF != null) {
                boolValueOf2 = Boolean.valueOf(c1752000vaF.LJFF());
            } else {
                boolValueOf2 = null;
            }
            sb2.append(boolValueOf2);
            sb2.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) {
        int i;
        String str;
        Integer numValueOf;
        String str2;
        if (!((Boolean) obj).booleanValue()) {
            AnnouncementInfo announcementInfo = ((C1753300vcL) aLambdaS507S0200000_34.l1).LJ;
            if (announcementInfo != null && announcementInfo.getType() == 1) {
                i = 1;
            } else {
                i = 0;
            }
            Fragment fragmentLIZ = C1728220uxt.LIZ(10, (View) aLambdaS507S0200000_34.l0);
            Long lValueOf = null;
            if (((C1753300vcL) aLambdaS507S0200000_34.l1).LIZIZ.getSessionInfo().getFromHalfScreen()) {
                C1753410vcW c1753410vcW = GroupAnnouncementDialog.Companion;
                Context context = ((View) aLambdaS507S0200000_34.l0).getContext();
                String conversationId = ((C1753300vcL) aLambdaS507S0200000_34.l1).LIZIZ.getSessionInfo().getConversationId();
                c1753410vcW.getClass();
                if (context != null && conversationId != null) {
                    GroupAnnouncementDialog groupAnnouncementDialog = new GroupAnnouncementDialog(context, conversationId, i);
                    C1451405fR.LIZ(groupAnnouncementDialog, 10, fragmentLIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(groupAnnouncementDialog);
                }
            } else if (((C1753300vcL) aLambdaS507S0200000_34.l1).LIZIZ instanceof GroupAnnounceLogicNew) {
                InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
                Context context2 = ((C1753300vcL) aLambdaS507S0200000_34.l1).LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                interfaceC1749770vWeLJFF.LJII(context2, ((C1753300vcL) aLambdaS507S0200000_34.l1).LIZIZ.getSessionInfo().getConversationId());
            }
            ((C1753300vcL) aLambdaS507S0200000_34.l1).LIZIZ.onRemoved();
            C1753300vcL c1753300vcL = (C1753300vcL) aLambdaS507S0200000_34.l1;
            AnnouncementInfo announcementInfo2 = c1753300vcL.LJ;
            if (announcementInfo2 != null && announcementInfo2.getType() == 1) {
                str = "live_notice";
            } else {
                str = "group_notice";
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1753300vcL.LIZIZ.getSessionInfo().getConversationId());
            if (conversationLJII != null) {
                Member member = conversationLJII.getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                } else {
                    numValueOf = null;
                }
                int value = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    str2 = "owner";
                } else {
                    int value2 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value2) {
                        str2 = "manager";
                    } else {
                        str2 = "member";
                    }
                }
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo != null) {
                    lValueOf = Long.valueOf(coreInfo.getOwner());
                }
                C1848800y6N.LJIL(String.valueOf(lValueOf), c1753300vcL.LIZIZ.getSessionInfo().getConversationId(), str, "read", ConversationExtKt.LJJJLZIJ(conversationLJII), str2, null, null, null, null, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS507S0200000_34 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS507S0200000_34.invoke$46(kotlin.jvm.internal.ALambdaS507S0200000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS507S0200000_34 aLambdaS507S0200000_34, Object obj) throws Throwable {
        UrlModel displayAvatar;
        boolean z;
        DmtTextView dmtTextView;
        String nickName;
        FansGroupMileStoneContent fansGroupMileStoneContent;
        ViewGroup.LayoutParams layoutParams;
        String cardTitle;
        DmtTextView dmtTextView2;
        String nickName2;
        IMMember iMMember = (IMMember) obj;
        final C1706700uPB c1706700uPB = (C1706700uPB) aLambdaS507S0200000_34.l1;
        C573210MTk c573210MTk = (C573210MTk) aLambdaS507S0200000_34.l0;
        SmartAvatarBorderView smartAvatarBorderView = c1706700uPB.M4;
        String cardHint = null;
        if (iMMember != null) {
            displayAvatar = iMMember.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        ImFrescoHelper.LIZ(smartAvatarBorderView, displayAvatar, "FansGroupMileStoneVH");
        BaseContent baseContent = (BaseContent) c573210MTk.LIZIZ;
        if (baseContent != null && baseContent.getType() == 99921) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1706710uPC c1706710uPC = c1706700uPB.S4;
            if (c1706710uPC != null) {
                c1706710uPC.setVisibility(0);
            }
            C1706710uPC c1706710uPC2 = c1706700uPB.S4;
            if (c1706710uPC2 != null) {
                T t2 = c573210MTk.LIZIZ;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                c1706710uPC2.LIZJ((FansGroupMileStoneContent) t2, c573210MTk.LIZ, iMMember);
            }
            DmtTextView dmtTextView3 = c1706700uPB.Q4;
            if (dmtTextView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                if (iMMember != null) {
                    nickName2 = iMMember.getNickName();
                } else {
                    nickName2 = null;
                }
                sb.append(nickName2);
                dmtTextView3.setText(StringBuilderCache.release(sb));
            }
            if (!c1706700uPB.Y4 && (dmtTextView2 = c1706700uPB.Q4) != null) {
                TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0uPF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextPaint paint;
                        float fMeasureText;
                        DmtTextView dmtTextView4 = c1706700uPB.Q4;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setVisibility(0);
                        }
                        DmtTextView dmtTextView5 = c1706700uPB.Q4;
                        if (dmtTextView5 != null) {
                            paint = dmtTextView5.getPaint();
                        } else {
                            paint = null;
                        }
                        if (paint != null) {
                            fMeasureText = paint.measureText("@");
                            if (fMeasureText >= 0.0f) {
                            }
                            c1706700uPB.Y4 = true;
                        }
                        fMeasureText = 0.0f;
                        DmtTextView dmtTextView6 = c1706700uPB.Q4;
                        if (dmtTextView6 != null) {
                            dmtTextView6.setMaxWidth(((int) fMeasureText) * 9);
                        }
                        c1706700uPB.Y4 = true;
                    }
                });
            }
        } else {
            BaseContent baseContent2 = (BaseContent) c573210MTk.LIZIZ;
            if (baseContent2 != null && baseContent2.getType() == 99922) {
                FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle2 = c1706700uPB.T4;
                if (fansGroupMileStoneFanVbStyle2 != null) {
                    fansGroupMileStoneFanVbStyle2.setVisibility(0);
                }
                FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle22 = c1706700uPB.T4;
                if (fansGroupMileStoneFanVbStyle22 != null) {
                    T t3 = c573210MTk.LIZIZ;
                    Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                    fansGroupMileStoneFanVbStyle22.LIZJ((FansGroupMileStoneContent) t3, c573210MTk.LIZ);
                }
                DmtTextView dmtTextView4 = c1706700uPB.Q4;
                if (dmtTextView4 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('@');
                    if (iMMember != null) {
                        nickName = iMMember.getNickName();
                    } else {
                        nickName = null;
                    }
                    sb2.append(nickName);
                    dmtTextView4.setText(StringBuilderCache.release(sb2));
                }
                if (!c1706700uPB.Y4 && (dmtTextView = c1706700uPB.Q4) != null) {
                    TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.0uPF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TextPaint paint;
                            float fMeasureText;
                            DmtTextView dmtTextView42 = c1706700uPB.Q4;
                            if (dmtTextView42 != null) {
                                dmtTextView42.setVisibility(0);
                            }
                            DmtTextView dmtTextView5 = c1706700uPB.Q4;
                            if (dmtTextView5 != null) {
                                paint = dmtTextView5.getPaint();
                            } else {
                                paint = null;
                            }
                            if (paint != null) {
                                fMeasureText = paint.measureText("@");
                                if (fMeasureText >= 0.0f) {
                                }
                                c1706700uPB.Y4 = true;
                            }
                            fMeasureText = 0.0f;
                            DmtTextView dmtTextView6 = c1706700uPB.Q4;
                            if (dmtTextView6 != null) {
                                dmtTextView6.setMaxWidth(((int) fMeasureText) * 9);
                            }
                            c1706700uPB.Y4 = true;
                        }
                    });
                }
            } else {
                BaseContent baseContent3 = (BaseContent) c573210MTk.LIZIZ;
                if (baseContent3 != null && baseContent3.getType() == 99923) {
                    FansGroupMileStoneGroupOwnerVb fansGroupMileStoneGroupOwnerVb = c1706700uPB.U4;
                    if (fansGroupMileStoneGroupOwnerVb != null) {
                        fansGroupMileStoneGroupOwnerVb.setVisibility(0);
                    }
                    FansGroupMileStoneGroupOwnerVb fansGroupMileStoneGroupOwnerVb2 = c1706700uPB.U4;
                    if (fansGroupMileStoneGroupOwnerVb2 != null) {
                        SessionInfo sessionInfo = c1706700uPB.n4;
                        T t4 = c573210MTk.LIZIZ;
                        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                        fansGroupMileStoneGroupOwnerVb2.LIZJ(sessionInfo, (FansGroupMileStoneContent) t4, c573210MTk.LIZ);
                    }
                    DmtTextView dmtTextView5 = c1706700uPB.Q4;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setVisibility(8);
                    }
                }
            }
        }
        FansGroupMileStoneContent fansGroupMileStoneContent2 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
        if ((fansGroupMileStoneContent2 != null && fansGroupMileStoneContent2.getMileStoneType() == 4) || ((fansGroupMileStoneContent = (FansGroupMileStoneContent) c573210MTk.LIZIZ) != null && fansGroupMileStoneContent.getMileStoneType() == 5)) {
            C1706690uPA c1706690uPA = c1706700uPB.X4;
            if (c1706690uPA != null) {
                c1706690uPA.setVisibility(0);
            }
            C1706690uPA c1706690uPA2 = c1706700uPB.X4;
            if (c1706690uPA2 != null) {
                T t5 = c573210MTk.LIZIZ;
                Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
                c1706690uPA2.LIZJ((FansGroupMileStoneContent) t5, c573210MTk.LIZ);
            }
        }
        FansGroupMileStoneContent fansGroupMileStoneContent3 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
        if (fansGroupMileStoneContent3 != null && fansGroupMileStoneContent3.getAvatarDecor() != null) {
            RemoteImageView remoteImageView = c1706700uPB.V4;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(c1706700uPB.V4);
            T t6 = c573210MTk.LIZIZ;
            Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent");
            frescoLoadParams.setUrlModel(((FansGroupMileStoneContent) t6).getAvatarDecor());
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            frescoLoadParams.setCallerId("cause_FansGroupMileStoneVH");
            frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(c1706700uPB.itemView.getContext(), R.color.transparent);
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else {
            RemoteImageView remoteImageView2 = c1706700uPB.V4;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
            ConstraintLayout constraintLayout = c1706700uPB.W4;
            if (constraintLayout != null) {
                layoutParams = constraintLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            ConstraintLayout constraintLayout2 = c1706700uPB.W4;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
            }
        }
        DmtTextView dmtTextView6 = c1706700uPB.P4;
        if (dmtTextView6 != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent4 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
            if (fansGroupMileStoneContent4 != null) {
                cardTitle = fansGroupMileStoneContent4.getCardTitle();
            } else {
                cardTitle = null;
            }
            dmtTextView6.setText(cardTitle);
        }
        DmtTextView dmtTextView7 = c1706700uPB.R4;
        if (dmtTextView7 != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent5 = (FansGroupMileStoneContent) c573210MTk.LIZIZ;
            if (fansGroupMileStoneContent5 != null) {
                cardHint = fansGroupMileStoneContent5.getCardHint();
            }
            dmtTextView7.setText(cardHint);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033d  */
    /* JADX WARN: Type inference failed for: r21v1, types: [X.0Mkb] */
    /* JADX WARN: Type inference failed for: r22v1, types: [X.0uIn] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.ALambdaS507S0200000_34 r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS507S0200000_34.invoke$89(kotlin.jvm.internal.ALambdaS507S0200000_34, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(EmojiSimilarHeadVh emojiSimilarHeadVh, EmojiDetailParams emojiDetailParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = emojiSimilarHeadVh;
        this.l0 = emojiDetailParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(Message message, Message message2, Function1<? super C1708830uSc, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = message;
        this.l0 = message2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(BaseNoticeCardViewHolder baseNoticeCardViewHolder, BaseNoticeCardViewHolder<C577040MdP<? extends SystemContent>> baseNoticeCardViewHolder2, Context context) {
        super(1);
        this.$t = context;
        this.l1 = baseNoticeCardViewHolder;
        this.l0 = baseNoticeCardViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(HighIntentionLogic highIntentionLogic, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l1 = highIntentionLogic;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(C1722430uoY c1722430uoY, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1722430uoY;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(ChatHintUI chatHintUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatHintUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS507S0200000_34(IMOnceViewVideoFeedViewHolder iMOnceViewVideoFeedViewHolder, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMOnceViewVideoFeedViewHolder;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS507S0200000_34(AutoGreetingEmojiBarLogic autoGreetingEmojiBarLogic, AutoGreetingEmojiBarLogic autoGreetingEmojiBarLogic2, Function1<? super GreetEmojiList, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = autoGreetingEmojiBarLogic;
        this.l0 = autoGreetingEmojiBarLogic2;
    }
}
