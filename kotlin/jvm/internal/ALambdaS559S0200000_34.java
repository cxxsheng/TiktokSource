package kotlin.jvm.internal;

import X.AbstractC1740950vIQ;
import X.AbstractC1744600vOJ;
import X.AbstractViewOnClickListenerC1702500uIP;
import X.C02WO;
import X.C0IRD;
import X.C0IRJ;
import X.C1702160uHr;
import X.C1706920uPX;
import X.C1709240uTH;
import X.C1709250uTI;
import X.C1709360uTT;
import X.C1710440uVD;
import X.C1710570uVQ;
import X.C1710880uVv;
import X.C1710920uVz;
import X.C1711300uWb;
import X.C1715990ueA;
import X.C1716010ueC;
import X.C1716080ueJ;
import X.C1716330uei;
import X.C1716960ufj;
import X.C1717030ufq;
import X.C1718790uig;
import X.C1718900uir;
import X.C1718910uis;
import X.C1718920uit;
import X.C1718940uiv;
import X.C1720200ukx;
import X.C1720840ulz;
import X.C1721390ums;
import X.C1721670unK;
import X.C1722340uoP;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1727110uw6;
import X.C1727130uw8;
import X.C1728090uxg;
import X.C1731580v3J;
import X.C1731590v3K;
import X.C1731980v3x;
import X.C1732130v4C;
import X.C1733130v5o;
import X.C1734610v8C;
import X.C1736750vBe;
import X.C1736830vBm;
import X.C1737400vCh;
import X.C1737900vDV;
import X.C1738320vEB;
import X.C1744480vO7;
import X.C1744490vO8;
import X.C1744520vOB;
import X.C1744610vOK;
import X.C1750240vXP;
import X.C1750250vXQ;
import X.C1750410vXg;
import X.C1750700vY9;
import X.C1752300vaj;
import X.C1753230vcE;
import X.C1753580vcn;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1844970y0C;
import X.C1848990y6g;
import X.C1855070yGU;
import X.C1857810yKu;
import X.C1857860yKz;
import X.C1857930yL6;
import X.C555440Ljf;
import X.C562910Lvi;
import X.C574430MYc;
import X.C574440MYd;
import X.C575160MaN;
import X.C575280MaZ;
import X.C577040MdP;
import X.C577070MdS;
import X.C779990Uby;
import X.C831880WdT;
import X.C970100bF7;
import X.InterfaceC1709370uTU;
import X.InterfaceC1722550uok;
import X.InterfaceC1728110uxi;
import X.InterfaceC1731670v3S;
import X.InterfaceC1732010v40;
import X.InterfaceC1732180v4H;
import X.InterfaceC1742070vKE;
import X.InterfaceC1742080vKF;
import X.InterfaceC1745860vQL;
import X.InterfaceC831900WdV;
import Y.ACListenerS558S0100000_36;
import Y.ACallableS127S0200000_34;
import Y.ACallableS4S2200000_34;
import Y.AComparatorS62S0000000_8;
import Y.AObjectS126S0000000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.DisplayTagSwitch;
import com.bd.im.model.group.tag.TagCustomizedType;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.alligator.tools.now.camera.publish.Tap2TextOnTouchListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiPageVM;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt;
import com.ss.android.ugc.aweme.im.abtest.SingleTopBarDrawerSetting;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.view.ShowImCameraAnimHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.SingleEnterpriseUserServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar.PigeonGuideTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar.PigeonGuideTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ThreadChatBottomArea;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.GroupChatTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.OfficalTopBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.OfficialGroupExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chattoparea.SingleChatTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifSearchPanelLayout;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.friend.FriendTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUILazy;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.warning.PushBannerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.refmsg.RefMessageWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.noticetopbar.StrangerChatNoticeTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.noticetopbar.StrangerChatNoticeTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold.UnFoldStrangerBoxUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.MsgResolveOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayoutKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.GuideStickTopMsgViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeMergedViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.GroupChatRoomRootUI2;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfGroupChatRoomRootUI2;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.SingleChatRoomRootUI2;
import com.ss.android.ugc.aweme.im.business.chat.root.half.HalfSingleChatRoomRootUI2;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.GroupChatInvalidServiceLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.PhotoMessageSenderAction;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeViewModel;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.HalfFormatSingleChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatAvatarGuideMsgViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.TagApplicationCellRender;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMultimediaTrackOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ecommerce.IMVideoPlayViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.SpecificMsgListViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.ChatMediaFragment;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.view.ImBottomSheetDeleteDialog;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.experiment.ABAddMateBannerExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS559S0200000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1718900uir c1718900uir, InterfaceC1728110uxi interfaceC1728110uxi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1718900uir;
        this.l0 = interfaceC1728110uxi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1718910uis c1718910uis, InterfaceC1728110uxi interfaceC1728110uxi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1718910uis;
        this.l0 = interfaceC1728110uxi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1718940uiv c1718940uiv, InterfaceC1728110uxi interfaceC1728110uxi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1718940uiv;
        this.l0 = interfaceC1728110uxi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1727130uw8 c1727130uw8, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1727130uw8;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(InterfaceC1728110uxi interfaceC1728110uxi, C1718900uir c1718900uir, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1728110uxi;
        this.l1 = c1718900uir;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(InterfaceC1732010v40 interfaceC1732010v40, ReplyInputManager replyInputManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1732010v40;
        this.l1 = replyInputManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1732130v4C c1732130v4C, IMDetailFeedContextImpl iMDetailFeedContextImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1732130v4C;
        this.l1 = iMDetailFeedContextImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1737400vCh c1737400vCh, VideoParam videoParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1737400vCh;
        this.l1 = videoParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1737400vCh c1737400vCh, PhotoParam photoParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1737400vCh;
        this.l1 = photoParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1738320vEB c1738320vEB, MessagesFragment3 messagesFragment3, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1738320vEB;
        this.l1 = messagesFragment3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(AbstractC1740950vIQ abstractC1740950vIQ, AudioEmojiPageVM audioEmojiPageVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1740950vIQ;
        this.l1 = audioEmojiPageVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(AbstractC1744600vOJ abstractC1744600vOJ, C1744610vOK c1744610vOK, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1744600vOJ;
        this.l0 = c1744610vOK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1753580vcn c1753580vcn, ViewPager viewPager, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1753580vcn;
        this.l0 = viewPager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1848990y6g c1848990y6g, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1848990y6g;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Activity activity, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Activity activity, DefaultLongClickHandler defaultLongClickHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = defaultLongClickHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Context context, C1844970y0C c1844970y0C, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1844970y0C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Context context, XrMobParams xrMobParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = xrMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Context context, Tap2TextOnTouchListener tap2TextOnTouchListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = tap2TextOnTouchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Context context, PinchImageView pinchImageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = pinchImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(View view, GuideStickTopMsgViewHolder guideStickTopMsgViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = guideStickTopMsgViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(View view, UrgeMergedViewHolder urgeMergedViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = urgeMergedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(View view, FormatAvatarGuideMsgViewHolder formatAvatarGuideMsgViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = formatAvatarGuideMsgViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(View view, IMVideoPlayViewHolder iMVideoPlayViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = iMVideoPlayViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(View view, IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = iMStoryVideoFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ShowImCameraAnimHelper showImCameraAnimHelper, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l1 = showImCameraAnimHelper;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ThreadChatBottomArea threadChatBottomArea, DisplayTiming displayTiming, int i) {
        super(0);
        this.$t = i;
        this.l1 = threadChatBottomArea;
        this.l0 = displayTiming;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(EditingMessageWidgetUI editingMessageWidgetUI, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = editingMessageWidgetUI;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(GifRecomReplyUI gifRecomReplyUI, GifSearchPanelLayout gifSearchPanelLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = gifRecomReplyUI;
        this.l0 = gifSearchPanelLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(DisableInputActionUI disableInputActionUI, C970100bF7 c970100bF7, int i) {
        super(0);
        this.$t = i;
        this.l1 = disableInputActionUI;
        this.l0 = c970100bF7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(InputPanelUI inputPanelUI, C1734610v8C c1734610v8C, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputPanelUI;
        this.l0 = c1734610v8C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(InputPanelUI inputPanelUI, InterfaceC1742080vKF interfaceC1742080vKF, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputPanelUI;
        this.l0 = interfaceC1742080vKF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ThreadAnchorData threadAnchorData, ThreadMsgAnchorLogic threadMsgAnchorLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = threadAnchorData;
        this.l1 = threadMsgAnchorLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ThreadMsgAnchorLogic threadMsgAnchorLogic, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = threadMsgAnchorLogic;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(QuickReplyWidgetUI quickReplyWidgetUI, HalfFastReplyInfo halfFastReplyInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = quickReplyWidgetUI;
        this.l0 = halfFastReplyInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(TopMessageLogic topMessageLogic, TopMessageLogic topMessageLogic2, List<C1733130v5o> list) {
        super(0);
        this.$t = list;
        this.l1 = topMessageLogic;
        this.l0 = topMessageLogic2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(BasicViewHolder basicViewHolder, BasicViewHolder<T> basicViewHolder2, View view) {
        super(0);
        this.$t = view;
        this.l1 = basicViewHolder;
        this.l0 = basicViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(AbsCellUI absCellUI, AbsCellUI<S> absCellUI2, ViewGroup viewGroup) {
        super(0);
        this.$t = viewGroup;
        this.l1 = absCellUI;
        this.l0 = absCellUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(CellAdapterController.CellInteractWrapper cellInteractWrapper, CellAdapterController cellAdapterController, int i) {
        super(0);
        this.$t = i;
        this.l0 = cellInteractWrapper;
        this.l1 = cellAdapterController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(BulletCardCellUI bulletCardCellUI, BulletCardState bulletCardState, int i) {
        super(0);
        this.$t = i;
        this.l1 = bulletCardCellUI;
        this.l0 = bulletCardState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ReadStateUI readStateUI, C1706920uPX c1706920uPX, int i) {
        super(0);
        this.$t = i;
        this.l1 = readStateUI;
        this.l0 = c1706920uPX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(GroupChatInvalidServiceLogic groupChatInvalidServiceLogic, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupChatInvalidServiceLogic;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(PhotoMessageSenderAction photoMessageSenderAction, StoryPictureContent storyPictureContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = photoMessageSenderAction;
        this.l0 = storyPictureContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(PhotoMessageSenderAction photoMessageSenderAction, PhotoParam photoParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = photoMessageSenderAction;
        this.l0 = photoParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(MsgPublishPreviewFragment msgPublishPreviewFragment, CellAdapterController cellAdapterController, int i) {
        super(0);
        this.$t = i;
        this.l1 = msgPublishPreviewFragment;
        this.l0 = cellAdapterController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(RefMsgApi refMsgApi, QuickReplyApi quickReplyApi, int i) {
        super(0);
        this.$t = i;
        this.l1 = refMsgApi;
        this.l0 = quickReplyApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ShareMergeViewModel shareMergeViewModel, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareMergeViewModel;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(IMConsultSession iMConsultSession, IMConsultSession iMConsultSession2, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMConsultSession;
        this.l0 = iMConsultSession2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(SessionInfo sessionInfo, SingleChatTopBarUI singleChatTopBarUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = sessionInfo;
        this.l1 = singleChatTopBarUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(IMVideoPlayViewHolder iMVideoPlayViewHolder, C1752300vaj c1752300vaj, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMVideoPlayViewHolder;
        this.l0 = c1752300vaj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(VideoParam videoParam, StoryVideoContent storyVideoContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoParam;
        this.l0 = storyVideoContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(RichEditText richEditText, Range range, int i) {
        super(0);
        this.$t = i;
        this.l1 = richEditText;
        this.l0 = range;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(SpecificMsgListViewModel specificMsgListViewModel, SpecificMsgListViewModel specificMsgListViewModel2, List<Message> list) {
        super(0);
        this.$t = list;
        this.l1 = specificMsgListViewModel;
        this.l0 = specificMsgListViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ChatMediaFragment chatMediaFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatMediaFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(TagApplication tagApplication, TagApplicationCellRender tagApplicationCellRender, int i) {
        super(0);
        this.$t = i;
        this.l0 = tagApplication;
        this.l1 = tagApplicationCellRender;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(RipsSessionListLiveViewModel ripsSessionListLiveViewModel, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = ripsSessionListLiveViewModel;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(MessagesFragment3 messagesFragment3, ChatRoomEvent chatRoomEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = messagesFragment3;
        this.l0 = chatRoomEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(IMUser iMUser, SingleEnterpriseUserServiceLogic singleEnterpriseUserServiceLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMUser;
        this.l1 = singleEnterpriseUserServiceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(RipsBackPressDispatcher ripsBackPressDispatcher, RipsUI ripsUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = ripsBackPressDispatcher;
        this.l1 = ripsUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(Object obj, RecommendQuestionWidgetUI recommendQuestionWidgetUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
        this.l1 = recommendQuestionWidgetUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(List list, List<Message> list2, C1731580v3J c1731580v3J) {
        super(0);
        this.$t = c1731580v3J;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(List list, List<Object> list2, SimplePaging<Object> simplePaging) {
        super(0);
        this.$t = simplePaging;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(Function0 function0, Function0<? extends AbstractViewOnClickListenerC1702500uIP<?>> function02, AdapterFirstFrameHelper adapterFirstFrameHelper) {
        super(0);
        this.$t = adapterFirstFrameHelper;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(Function1 function1, Function1<? super Boolean, Unit> function12, AggregationBarUI aggregationBarUI) {
        super(0);
        this.$t = aggregationBarUI;
        this.l0 = function1;
        this.l1 = function12;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        final AbstractC1740950vIQ abstractC1740950vIQ = (AbstractC1740950vIQ) aLambdaS559S0200000_34.l0;
        final AudioEmojiPageVM audioEmojiPageVM = (AudioEmojiPageVM) aLambdaS559S0200000_34.l1;
        return new InterfaceC1742070vKE() { // from class: X.0vH2
            @Override // X.InterfaceC1742070vKE
            public final void LIZ(C1740410vHY updateCase) {
                List<? extends Emoji> arrayList;
                List<Emoji> listLIZ;
                Intrinsics.checkNotNullParameter(updateCase, "updateCase");
                AbstractC1740950vIQ abstractC1740950vIQ2 = abstractC1740950vIQ;
                if (abstractC1740950vIQ2 == null || (listLIZ = abstractC1740950vIQ2.LIZ()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) == null) {
                    arrayList = new ArrayList<>();
                }
                if (arrayList.isEmpty()) {
                    audioEmojiPageVM.LJFF.setValue(new C1739970vGq(C1740520vHj.LIZ, CollectionsKt__CollectionsKt.emptyList()));
                    return;
                }
                AudioEmojiPageVM audioEmojiPageVM2 = audioEmojiPageVM;
                MutableStateFlow<C1739970vGq> mutableStateFlow = audioEmojiPageVM2.LJFF;
                C1740530vHk c1740530vHk = C1740530vHk.LIZ;
                List<BaseEmoji> listLJIILIIL = audioEmojiPageVM2.LJIILIIL(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILIIL, 10));
                Iterator it = ((ArrayList) listLJIILIIL).iterator();
                while (it.hasNext()) {
                    BaseEmoji baseEmoji = (BaseEmoji) it.next();
                    baseEmoji.LJIIJ = 10;
                    arrayList2.add(baseEmoji);
                }
                mutableStateFlow.setValue(new C1739970vGq(c1740530vHk, arrayList2));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).refMessageCome((Message) aLambdaS559S0200000_34.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        View view = (View) aLambdaS559S0200000_34.l0;
        return new C1722340uoP(((GuideStickTopMsgViewHolder) aLambdaS559S0200000_34.l1).O4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new C1731980v3x((InterfaceC1732010v40) aLambdaS559S0200000_34.l0, ((ReplyInputManager) aLambdaS559S0200000_34.l1).f10443t);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((ShowImCameraAnimHelper) aLambdaS559S0200000_34.l1).LJIIJJI((TextView) aLambdaS559S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((ShareMergeViewModel) aLambdaS559S0200000_34.l1).b.setValue((Message) aLambdaS559S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        View view = (View) aLambdaS559S0200000_34.l0;
        return new C1722340uoP(((FormatAvatarGuideMsgViewHolder) aLambdaS559S0200000_34.l1).O4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return super/*androidx.fragment.app.Fragment*/.onGetLayoutInflater((Bundle) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new CameraWidgetUI(((ThreadChatBottomArea) aLambdaS559S0200000_34.l1).getRipsContext(), (DisplayTiming) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new AudioWidgetUI(((ThreadChatBottomArea) aLambdaS559S0200000_34.l1).getRipsContext(), (DisplayTiming) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new EmojiWidgetUI(((ThreadChatBottomArea) aLambdaS559S0200000_34.l1).getRipsContext(), (DisplayTiming) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new PlusPanelWidgetUI(((ThreadChatBottomArea) aLambdaS559S0200000_34.l1).getRipsContext(), (DisplayTiming) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        EditingMessageWidgetUI editingMessageWidgetUI = (EditingMessageWidgetUI) aLambdaS559S0200000_34.l1;
        C1718790uig.LIZ(editingMessageWidgetUI, new ALambdaS559S0200000_34(editingMessageWidgetUI, (Message) aLambdaS559S0200000_34.l0, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1848990y6g) aLambdaS559S0200000_34.l0);
        final View view = (View) aLambdaS559S0200000_34.l1;
        final C1848990y6g c1848990y6g = (C1848990y6g) aLambdaS559S0200000_34.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0uhq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1848990y6g.LIZLLL(c1848990y6g, view, false, 6);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        InputPanelUI inputPanelUI = (InputPanelUI) aLambdaS559S0200000_34.l1;
        InterfaceC1742080vKF interfaceC1742080vKF = (InterfaceC1742080vKF) aLambdaS559S0200000_34.l0;
        inputPanelUI.emojiPanelTabChangeListener = interfaceC1742080vKF;
        IEmojiChoosePanel iEmojiChoosePanel = inputPanelUI.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.registerTabChangeListener(interfaceC1742080vKF);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (!((ThreadAnchorData) aLambdaS559S0200000_34.l0).LIZ()) {
            ThreadMsgAnchorLogic threadMsgAnchorLogic = (ThreadMsgAnchorLogic) aLambdaS559S0200000_34.l1;
            threadMsgAnchorLogic.tryUpdateDisplay(threadMsgAnchorLogic.preOrderIndex);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((TopMessageLogic) aLambdaS559S0200000_34.l1).setState(new ALambdaS918S0100000_34((List) aLambdaS559S0200000_34.l0, (List<C1721670unK>) 477));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((BasicViewHolder) aLambdaS559S0200000_34.l1).H3 = true;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS559S0200000_34.l0, R.id.he_);
        if (viewStub != null) {
            return viewStub.inflate();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        GifCellUI gifCellUI = (GifCellUI) aLambdaS559S0200000_34.l1;
        EmojiContent emojiContent = (EmojiContent) aLambdaS559S0200000_34.l0;
        Message message = gifCellUI.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        gifCellUI.bindAnimateImage(emojiContent, message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        GifCellUI gifCellUI = (GifCellUI) aLambdaS559S0200000_34.l1;
        EmojiContent emojiContent = (EmojiContent) aLambdaS559S0200000_34.l0;
        Message message = gifCellUI.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        gifCellUI.bindAnimateImage(emojiContent, message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1754270vdu.LJFF().LJIILJJIL((FragmentActivity) ((Activity) aLambdaS559S0200000_34.l0), ((DefaultLongClickHandler) aLambdaS559S0200000_34.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1754270vdu.LJFF().LJIILIIL((FragmentActivity) ((Activity) aLambdaS559S0200000_34.l1), (Message) aLambdaS559S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        return new C1722340uoP(((UrgeMergedViewHolder) aLambdaS559S0200000_34.l1).S4, (View) aLambdaS559S0200000_34.l0, ((UrgeMergedViewHolder) aLambdaS559S0200000_34.l1).H2(R.id.content));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718900uir c1718900uir = (C1718900uir) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718900uir.LIZJ) {
            return new HalfGroupChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new GroupChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718900uir c1718900uir = (C1718900uir) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718900uir.LIZJ) {
            return new HalfGroupChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new GroupChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718900uir c1718900uir = (C1718900uir) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718900uir.LIZJ) {
            return new HalfGroupChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new GroupChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718910uis c1718910uis = (C1718910uis) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718910uis.LIZJ) {
            return new HalfSingleChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new SingleChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718910uis c1718910uis = (C1718910uis) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718910uis.LIZJ) {
            return new HalfSingleChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new SingleChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718910uis c1718910uis = (C1718910uis) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718910uis.LIZJ) {
            return new HalfSingleChatRoomRootUI2(interfaceC1728110uxi);
        }
        return new SingleChatRoomRootUI2(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        RefMsgApi refMsgApi = (RefMsgApi) aLambdaS559S0200000_34.l1;
        if (refMsgApi != null) {
            refMsgApi.clear(true);
        }
        QuickReplyApi quickReplyApi = (QuickReplyApi) aLambdaS559S0200000_34.l0;
        if (quickReplyApi != null) {
            quickReplyApi.clear(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        String str = ((C1737400vCh) aLambdaS559S0200000_34.l0).LIZLLL;
        if (str == null) {
            str = "";
        }
        return C1736750vBe.LIZIZ(str, (VideoParam) aLambdaS559S0200000_34.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        IMConsultSession iMConsultSession = (IMConsultSession) aLambdaS559S0200000_34.l1;
        IMConsultSession iMConsultSession2 = (IMConsultSession) aLambdaS559S0200000_34.l0;
        iMConsultSession.getClass();
        IMConsultSession.LJJLIIJ(iMConsultSession2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718920uit c1718920uit = (C1718920uit) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718920uit.LIZJ) {
            return new HalfFormatSingleChatRoomRootUI(interfaceC1728110uxi);
        }
        return new FormatSingleChatRoomRootUI(interfaceC1728110uxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1718920uit c1718920uit = (C1718920uit) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        if (c1718920uit.LIZJ) {
            return new HalfFormatSingleChatRoomRootUI(interfaceC1728110uxi);
        }
        return new FormatSingleChatRoomRootUI(interfaceC1728110uxi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((Function1) aLambdaS559S0200000_34.l0).invoke(Boolean.FALSE);
        ((AggregationBarLogic) ((AggregationBarUI) aLambdaS559S0200000_34.l1).getLogic()).updateFoldStatus();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Function0<Unit> function0 = ((C1732130v4C) aLambdaS559S0200000_34.l0).LJII;
        if (function0 != null) {
            function0.invoke();
        }
        InterfaceC1732180v4H interfaceC1732180v4H = ((IMDetailFeedContextImpl) aLambdaS559S0200000_34.l1).l;
        if (interfaceC1732180v4H != null) {
            interfaceC1732180v4H.LIZ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Function0<Unit> function0 = ((C1732130v4C) aLambdaS559S0200000_34.l0).LJII;
        if (function0 != null) {
            function0.invoke();
        }
        InterfaceC1732180v4H interfaceC1732180v4H = ((IMDetailFeedContextImpl) aLambdaS559S0200000_34.l1).l;
        if (interfaceC1732180v4H != null) {
            interfaceC1732180v4H.LIZ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        InterfaceC1722550uok interfaceC1722550uokLJIILJJIL = C1754270vdu.LIZIZ().LJIILJJIL((Context) aLambdaS559S0200000_34.l0);
        if (interfaceC1722550uokLJIILJJIL != null) {
            interfaceC1722550uokLJIILJJIL.clickGameCall((XrMobParams) aLambdaS559S0200000_34.l1, "action_bar");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Editable text = ((RichEditText) aLambdaS559S0200000_34.l1).getText();
        if (text != null) {
            text.delete(((Range) aLambdaS559S0200000_34.l0).getFrom(), ((Range) aLambdaS559S0200000_34.l0).getTo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Editable text = ((RichEditText) aLambdaS559S0200000_34.l1).getText();
        if (text != null) {
            text.delete(((Range) aLambdaS559S0200000_34.l0).getFrom(), ((Range) aLambdaS559S0200000_34.l0).getTo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C0IRD c0ird = C0IRJ.LIZ;
        if (C0IRJ.LIZIZ) {
            ((SpecificMsgListViewModel) aLambdaS559S0200000_34.l1).el1((List) aLambdaS559S0200000_34.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((RipsSessionListLiveViewModel) aLambdaS559S0200000_34.l1).g.remove(Long.valueOf(((Conversation) aLambdaS559S0200000_34.l0).getConversationShortId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((RipsSessionListLiveViewModel) aLambdaS559S0200000_34.l1).g.remove(Long.valueOf(((Conversation) aLambdaS559S0200000_34.l0).getConversationShortId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((RipsSessionListLiveViewModel) aLambdaS559S0200000_34.l1).g.remove(Long.valueOf(((Conversation) aLambdaS559S0200000_34.l0).getConversationShortId()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Context context = (Context) aLambdaS559S0200000_34.l0;
        final Tap2TextOnTouchListener tap2TextOnTouchListener = (Tap2TextOnTouchListener) aLambdaS559S0200000_34.l1;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0uIx
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<? super MotionEvent, Boolean> function1 = tap2TextOnTouchListener.a;
                if (function1 != null) {
                    return function1.invoke(e).booleanValue();
                }
                return super.onSingleTapConfirmed(e);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Tap2TextOnTouchListener$gestureDetector$2_invoke");
        return new GestureDetectorCompat(context, simpleOnGestureListener, transmitHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Context context = (Context) aLambdaS559S0200000_34.l0;
        final PinchImageView pinchImageView = (PinchImageView) aLambdaS559S0200000_34.l1;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0uJX
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<MotionEvent, Boolean> onSingleTap = pinchImageView.getOnSingleTap();
                if (onSingleTap != null) {
                    return onSingleTap.invoke(e).booleanValue();
                }
                return super.onSingleTapConfirmed(e);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PinchImageView$gestureDetector$2_invoke");
        return new GestureDetectorCompat(context, simpleOnGestureListener, transmitHandler);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).ensureMsgPanelInit();
        C1710440uVD c1710440uVD = ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).editingMsgPanel;
        if (c1710440uVD != null) {
            c1710440uVD.bindView((Message) aLambdaS559S0200000_34.l0);
        }
        ChatBottomApi chatBottomApi = ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeBgByRef(0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).ensureMsgPanelInit();
        C1710440uVD c1710440uVD = ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).editingMsgPanel;
        if (c1710440uVD != null) {
            c1710440uVD.bindView((Message) aLambdaS559S0200000_34.l0);
        }
        ChatBottomApi chatBottomApi = ((EditingMessageWidgetUI) aLambdaS559S0200000_34.l1).getChatBottomApi();
        if (chatBottomApi != null) {
            chatBottomApi.changeBgByRef(0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        String str;
        int length;
        InputMobMonitor.LIZLLL("after");
        SearchableEditText searchableEditTextM868getEditText = ((InputDrawerUI) aLambdaS559S0200000_34.l1).m868getEditText();
        if (searchableEditTextM868getEditText == null || (str = searchableEditTextM868getEditText.getsetTextfrom()) == null) {
            str = "input";
        }
        Editable editable = (Editable) aLambdaS559S0200000_34.l0;
        if (editable != null) {
            length = editable.length();
        } else {
            length = 0;
        }
        InputMobMonitor.LJFF(length, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        InputPanelUI inputPanelUI = (InputPanelUI) aLambdaS559S0200000_34.l1;
        C1734610v8C c1734610v8C = (C1734610v8C) aLambdaS559S0200000_34.l0;
        inputPanelUI.landingEmojiTypeIfNeed(c1734610v8C.LIZIZ, c1734610v8C.LIZJ, null);
        ((InputPanelUI) aLambdaS559S0200000_34.l1).switchPanel(1, ((C1734610v8C) aLambdaS559S0200000_34.l0).LIZJ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((ThreadMsgAnchorLogic) aLambdaS559S0200000_34.l1).getListLogicApi().jumpToSpecifiedMsg(((Message) aLambdaS559S0200000_34.l0).getOrderIndex(), 0, true, new ALambdaS610S0200000_34((ThreadMsgAnchorLogic) aLambdaS559S0200000_34.l1, (Message) aLambdaS559S0200000_34.l0, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(((C1727130uw8) aLambdaS559S0200000_34.l1).LIZIZ, new AComparatorS62S0000000_8(9));
        C1727110uw6 c1727110uw6 = MsgPublishPreviewFragment.A;
        Activity activity = (Activity) aLambdaS559S0200000_34.l0;
        Intrinsics.checkNotNull(activity);
        ActionType actionType = ActionType.JOIN_GROUP;
        C1727130uw8 c1727130uw8 = (C1727130uw8) aLambdaS559S0200000_34.l1;
        SessionInfo sessionInfo = (SessionInfo) c1727130uw8.LIZ;
        String str = c1727130uw8.LIZJ;
        String str2 = c1727130uw8.LIZLLL;
        String str3 = c1727130uw8.LJ;
        c1727110uw6.getClass();
        C1727110uw6.LIZ(activity, actionType, sessionInfo, listSortedWith, str, str2, str3, "group_message_publish_preview_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((QuickReplyWidgetUI) aLambdaS559S0200000_34.l1).initPanelIfNeed();
        QuickReplyWidgetUI quickReplyWidgetUI = (QuickReplyWidgetUI) aLambdaS559S0200000_34.l1;
        C1717030ufq c1717030ufq = quickReplyWidgetUI.externalRefPanel;
        if (c1717030ufq != null) {
            c1717030ufq.bindView((HalfFastReplyInfo) aLambdaS559S0200000_34.l0);
            c1717030ufq.showNow();
            c1717030ufq.onActivateStatusChange(true);
            quickReplyWidgetUI.updateRefInputBg();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((InteractiveResourceLoader) aLambdaS559S0200000_34.l1).LJFF((List) aLambdaS559S0200000_34.l0);
        InteractiveResourceLoader interactiveResourceLoader = (InteractiveResourceLoader) aLambdaS559S0200000_34.l1;
        List list = (List) aLambdaS559S0200000_34.l0;
        interactiveResourceLoader.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRemoteResourcesInner start,size ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS127S0200000_34(list, interactiveResourceLoader, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).initRefMsgPanelIfNeed();
        C1716960ufj c1716960ufj = ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).refMsgPanel;
        if (c1716960ufj != null) {
            c1716960ufj.bindView((Message) aLambdaS559S0200000_34.l0);
        }
        C1716960ufj c1716960ufj2 = ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).refMsgPanel;
        if (c1716960ufj2 != null) {
            c1716960ufj2.showNow();
        }
        C1716960ufj c1716960ufj3 = ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).refMsgPanel;
        if (c1716960ufj3 != null) {
            c1716960ufj3.onActivateStatusChange(true);
        }
        ((RefMessageWidgetUI) aLambdaS559S0200000_34.l1).updateRefInputBg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (ConversationExtKt.LLJJJ(((BasicViewHolder) aLambdaS559S0200000_34.l1).n4)) {
            Context context = ((View) aLambdaS559S0200000_34.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return (AIChatStatusServiceLogic) RipsDslKt.getRipsService(context, AIChatStatusServiceLogic.class, RipsScene.ChatRoom);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        int i;
        if (((BasicViewHolder) aLambdaS559S0200000_34.l1).y3()) {
            i = R.id.yjs;
        } else {
            i = R.id.yjr;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS559S0200000_34.l0, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            return new C1702160uHr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((BulletCardCellUI) aLambdaS559S0200000_34.l1).markSampleLoad(false);
        InterfaceC1745860vQL interfaceC1745860vQL = ((BulletCardCellUI) aLambdaS559S0200000_34.l1).bulletContainer;
        if (interfaceC1745860vQL != null) {
            interfaceC1745860vQL.LIZIZ(((BulletCardState) aLambdaS559S0200000_34.l0).getImBulletParams(), ((BulletCardCellUI) aLambdaS559S0200000_34.l1).getMHolderContext().getLifecycleOwner(), ((BulletCardCellUI) aLambdaS559S0200000_34.l1).getItemView().getContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ((ReplyEditManager) aLambdaS559S0200000_34.l1).LIZJ((View) aLambdaS559S0200000_34.l0, EmojiServiceProxy.get().getSmallService().LIZIZ(null, EmojiServiceProxy.get().getSmallService().LIZJ(((ReplyEditManager) aLambdaS559S0200000_34.l1).k), Integer.valueOf(((ReplyEditManager) aLambdaS559S0200000_34.l1).k)), 0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (Intrinsics.areEqual(((C1718900uir) aLambdaS559S0200000_34.l1).LIZ, "official_group")) {
            Lazy lazy = OfficialGroupExp.LIZ;
            if (((Number) OfficialGroupExp.LIZ.getValue()).intValue() != 1) {
                return new OfficalTopBar((InterfaceC1728110uxi) aLambdaS559S0200000_34.l0);
            }
        }
        return new GroupChatTopBarUI((InterfaceC1728110uxi) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        String conversationId;
        InterfaceC1728110uxi interfaceC1728110uxi = (InterfaceC1728110uxi) aLambdaS559S0200000_34.l0;
        GroupSessionInfo groupSessionInfo = ((C1718900uir) aLambdaS559S0200000_34.l1).LIZIZ;
        AObjectS126S0000000_34 aObjectS126S0000000_34 = null;
        if (groupSessionInfo != null) {
            conversationId = groupSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        if (C575160MaN.LIZ(conversationId)) {
            aObjectS126S0000000_34 = C1716080ueJ.LIZ;
        }
        return new NewMsgTipsUILazy(interfaceC1728110uxi, new C1716330uei(interfaceC1728110uxi, aObjectS126S0000000_34));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        DmtStatusView dmtStatusView = ((MsgPublishPreviewFragment) aLambdaS559S0200000_34.l1).q;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = ((MsgPublishPreviewFragment) aLambdaS559S0200000_34.l1).q;
        if (dmtStatusView2 != null) {
            ViewExtensionsKt.makeGone(dmtStatusView2);
        }
        RecyclerView recyclerView = ((MsgPublishPreviewFragment) aLambdaS559S0200000_34.l1).p;
        if (recyclerView != null) {
            recyclerView.setAdapter(((CellAdapterController) aLambdaS559S0200000_34.l0).l);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Context context = ((View) aLambdaS559S0200000_34.l0).getContext();
        Context context2 = ((View) aLambdaS559S0200000_34.l0).getContext();
        final View view = (View) aLambdaS559S0200000_34.l0;
        final IMVideoPlayViewHolder iMVideoPlayViewHolder = (IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1;
        C831880WdT.LIZ(context, context2, new InterfaceC831900WdV() { // from class: X.0vae
            @Override // X.InterfaceC831900WdV
            public final void LIZ(Configuration configuration) {
                int i;
                ScreenUtils.initScreenSize(view.getContext());
                IMVideoPlayViewHolder iMVideoPlayViewHolder2 = iMVideoPlayViewHolder;
                C1752300vaj c1752300vaj = iMVideoPlayViewHolder2.r;
                int i2 = 0;
                if (c1752300vaj != null) {
                    i = c1752300vaj.LIZIZ;
                    i2 = c1752300vaj.LIZJ;
                } else {
                    i = 0;
                }
                iMVideoPlayViewHolder2.k2(ScreenUtils.getScreenWidth(view.getContext()), ScreenUtils.getScreenHeight(view.getContext()), i, i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Integer numValueOf;
        ThreadSessionInfo threadSessionInfo = ((C1718940uiv) aLambdaS559S0200000_34.l1).LIZ;
        if (threadSessionInfo != null) {
            numValueOf = Integer.valueOf(threadSessionInfo.getChatType());
        } else {
            numValueOf = null;
        }
        if (ImInputDrawerExp.LIZ(numValueOf)) {
            return new ThreadChatBottomArea((InterfaceC1728110uxi) aLambdaS559S0200000_34.l0);
        }
        return C1838840xqJ.LIZIZ.LJ().LIZIZ((InterfaceC1728110uxi) aLambdaS559S0200000_34.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Context context = ((View) aLambdaS559S0200000_34.l0).getContext();
        Context context2 = ((View) aLambdaS559S0200000_34.l0).getContext();
        final View view = (View) aLambdaS559S0200000_34.l0;
        final IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = (IMStoryVideoFeedViewHolder) aLambdaS559S0200000_34.l1;
        C831880WdT.LIZ(context, context2, new InterfaceC831900WdV() { // from class: X.0va9
            @Override // X.InterfaceC831900WdV
            public final void LIZ(Configuration configuration) {
                int width;
                Integer numValueOf;
                Integer numValueOf2;
                ScreenUtils.initScreenSize(view.getContext());
                IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder2 = iMStoryVideoFeedViewHolder;
                BaseContent baseContent = iMStoryVideoFeedViewHolder2.e;
                int height = 0;
                Integer numValueOf3 = null;
                if (baseContent instanceof StoryReplyContent) {
                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent");
                    StoryContent storyContent = ((StoryReplyContent) baseContent).getStoryContent();
                    if (storyContent != null) {
                        numValueOf2 = Integer.valueOf(storyContent.getVideoWidth());
                    } else {
                        numValueOf2 = null;
                    }
                    width = C0G0D.LJI(numValueOf2);
                } else if (baseContent instanceof SelfStoryReplyContent) {
                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent");
                    StoryContent storyContent2 = ((SelfStoryReplyContent) baseContent).getStoryContent();
                    if (storyContent2 != null) {
                        numValueOf = Integer.valueOf(storyContent2.getVideoWidth());
                    } else {
                        numValueOf = null;
                    }
                    width = C0G0D.LJI(numValueOf);
                } else if (baseContent instanceof StoryVideoContent) {
                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
                    width = ((StoryVideoContent) baseContent).getWidth();
                } else {
                    width = 0;
                }
                BaseContent baseContent2 = iMStoryVideoFeedViewHolder.e;
                if (baseContent2 instanceof StoryReplyContent) {
                    Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent");
                    StoryContent storyContent3 = ((StoryReplyContent) baseContent2).getStoryContent();
                    if (storyContent3 != null) {
                        numValueOf3 = Integer.valueOf(storyContent3.getVideoHeight());
                    }
                    height = C0G0D.LJI(numValueOf3);
                } else if (baseContent2 instanceof SelfStoryReplyContent) {
                    Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent");
                    StoryContent storyContent4 = ((SelfStoryReplyContent) baseContent2).getStoryContent();
                    if (storyContent4 != null) {
                        numValueOf3 = Integer.valueOf(storyContent4.getVideoHeight());
                    }
                    height = C0G0D.LJI(numValueOf3);
                } else if (baseContent2 instanceof StoryVideoContent) {
                    Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
                    height = ((StoryVideoContent) baseContent2).getHeight();
                }
                iMStoryVideoFeedViewHolder2.LJJIJLIJ(ScreenUtils.getScreenWidth(view.getContext()), ScreenUtils.getScreenHeight(view.getContext()), width, height);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS559S0200000_34 aLambdaS559S0200000_34) throws Resources.NotFoundException {
        ((C1753580vcn) aLambdaS559S0200000_34.l1).c.LIZJ = true;
        ViewPager viewPager = (ViewPager) aLambdaS559S0200000_34.l0;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, ((C1753580vcn) aLambdaS559S0200000_34.l1).a);
        ((C1753580vcn) aLambdaS559S0200000_34.l1).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (aLambdaS559S0200000_34.l0 instanceof RecommendQuestion) {
            DmtTextView dmtTextView = ((RecommendQuestionWidgetUI) aLambdaS559S0200000_34.l1).titleTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = ((RecommendQuestionWidgetUI) aLambdaS559S0200000_34.l1).titleTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(((RecommendQuestion) aLambdaS559S0200000_34.l0).getTitle());
            }
            DmtTextView dmtTextView3 = ((RecommendQuestionWidgetUI) aLambdaS559S0200000_34.l1).hintTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(((RecommendQuestion) aLambdaS559S0200000_34.l0).getSubTitle());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        boolean zOnBackPressed;
        if (((RipsUI) aLambdaS559S0200000_34.l1).getViewInstalled()) {
            zOnBackPressed = ((RipsUI) aLambdaS559S0200000_34.l1).onBackPressed();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RipsUI call onBackPressed ");
            sb.append((RipsBackPressDispatcher) aLambdaS559S0200000_34.l0);
            sb.append(" with ");
            sb.append(zOnBackPressed);
            C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        } else {
            zOnBackPressed = false;
        }
        return Boolean.valueOf(zOnBackPressed);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialCallback size is ");
        sb.append(((List) aLambdaS559S0200000_34.l0).size());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        ((ArrayList) ((SimplePaging) aLambdaS559S0200000_34.l1).LJIIL).addAll((List) aLambdaS559S0200000_34.l0);
        Object obj = ((SimplePaging) aLambdaS559S0200000_34.l1).LIZLLL;
        if (obj != null) {
            List<Message> list = (List) aLambdaS559S0200000_34.l0;
            C1716010ueC c1716010ueC = (C1716010ueC) obj;
            String str = c1716010ueC.LIZ.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("paging notifyXX Initial with ");
            sb2.append(list.size());
            IMLog.i(str, StringBuilderCache.release(sb2));
            C1715990ueA c1715990ueA = c1716010ueC.LIZ;
            c1715990ueA.b.refresh(list, 4, c1715990ueA.l);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Slide(80));
        transitionSet.addTransition(new Fade(1));
        transitionSet.setDuration(((GifRecomReplyUI) aLambdaS559S0200000_34.l1).getAnimateDuration());
        transitionSet.addTarget((View) aLambdaS559S0200000_34.l0);
        View myView = ((GifRecomReplyUI) aLambdaS559S0200000_34.l1).getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
        ((GifSearchPanelLayout) aLambdaS559S0200000_34.l0).setVisibility(4);
        GifRecomReplyUI gifRecomReplyUI = (GifRecomReplyUI) aLambdaS559S0200000_34.l1;
        return Boolean.valueOf(gifRecomReplyUI.mainHandler.sendEmptyMessageDelayed(1, gifRecomReplyUI.getAnimateDuration()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Slide(80));
        transitionSet.addTransition(new Fade(1));
        transitionSet.setDuration(((GifRecomReplyUI) aLambdaS559S0200000_34.l1).getAnimateDuration());
        transitionSet.addTarget((View) aLambdaS559S0200000_34.l0);
        View myView = ((GifRecomReplyUI) aLambdaS559S0200000_34.l1).getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
        ((GifSearchPanelLayout) aLambdaS559S0200000_34.l0).setVisibility(0);
        GifRecomReplyUI gifRecomReplyUI = (GifRecomReplyUI) aLambdaS559S0200000_34.l1;
        return Boolean.valueOf(gifRecomReplyUI.mainHandler.sendEmptyMessageDelayed(2, gifRecomReplyUI.getAnimateDuration()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Conversation conversation;
        String conversationId;
        GroupChatInvalidServiceLogic groupChatInvalidServiceLogic = (GroupChatInvalidServiceLogic) aLambdaS559S0200000_34.l1;
        groupChatInvalidServiceLogic.d = false;
        Fragment fragment = (Fragment) groupChatInvalidServiceLogic.getInjectionAware().get(Fragment.class, null);
        if (fragment instanceof RipsChatRoomFragment) {
            ((RipsChatRoomFragment) fragment).w(true);
        } else {
            ((Activity) groupChatInvalidServiceLogic.getInjectionAware().get(Activity.class, null)).finish();
        }
        Conversation conversation2 = (Conversation) aLambdaS559S0200000_34.l0;
        if ((conversation2 == null || !conversation2.isDissolved() || !C1838840xqJ.LIZIZ.LIZJ().LJ((Conversation) aLambdaS559S0200000_34.l0)) && (conversation = (Conversation) aLambdaS559S0200000_34.l0) != null && (conversationId = conversation.getConversationId()) != null) {
            C1723450uqC.LIZ().LIZLLL(conversationId, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        PhotoMessageSenderAction photoMessageSenderAction = (PhotoMessageSenderAction) aLambdaS559S0200000_34.l1;
        StoryPictureContent storyPictureContent = (StoryPictureContent) aLambdaS559S0200000_34.l0;
        photoMessageSenderAction.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (storyPictureContent != null) {
            String picturePath = storyPictureContent.getPicturePath(null);
            String str = "";
            if (picturePath == null) {
                picturePath = "";
            }
            linkedHashMap.put("ext_picture_local_path", picturePath);
            String compressPath = storyPictureContent.getCompressPath(null);
            if (compressPath == null) {
                compressPath = "";
            }
            linkedHashMap.put("ext_picture_local_compress_path", compressPath);
            String originFileLocalUri = storyPictureContent.getOriginFileLocalUri();
            if (originFileLocalUri != null) {
                str = originFileLocalUri;
            }
            linkedHashMap.put("l:media_file_origin_uri", str);
        }
        if (SettingsMultimediaTrackOpt.LIZ()) {
            linkedHashMap.put("l:attachment_uploaded", ProfileManager.VERSION);
        }
        ABMediaMessageFailureOpt.LIZ.getClass();
        if (ABMediaMessageFailureOpt.LIZJ().LIZIZ()) {
            linkedHashMap.put("l:send_process_id", String.valueOf(Process.myPid()));
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        C1744520vOB c1744520vOB;
        C1744490vO8 c1744490vO8;
        VideoMsgSender videoMsgSender = VideoMsgSender.LJFF;
        C1744480vO7 c1744480vO7 = ((C1744610vOK) aLambdaS559S0200000_34.l1).LIZ;
        ImageUploadLogParams imageUploadLogParams = null;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null && (c1744490vO8 = c1744520vOB.LJIILLIIL) != null) {
            imageUploadLogParams = c1744490vO8.LJIIIZ;
        }
        boolean edited = ((StoryVideoContent) aLambdaS559S0200000_34.l0).getEdited();
        videoMsgSender.getClass();
        C1724620us5 c1724620us5 = new C1724620us5();
        if (imageUploadLogParams != null) {
            String enterMethod = imageUploadLogParams.getEnterMethod();
            if (enterMethod != null && enterMethod.length() != 0) {
                c1724620us5.LIZIZ = imageUploadLogParams.getEnterMethod();
                if (Intrinsics.areEqual("chat_panel_album", imageUploadLogParams.getEnterMethod())) {
                    c1724620us5.LJJ = edited;
                }
            }
            String enterFrom = imageUploadLogParams.getEnterFrom();
            if (enterFrom != null && enterFrom.length() != 0) {
                c1724620us5.LIZ = imageUploadLogParams.getEnterFrom();
            }
            c1724620us5.LJIJI = imageUploadLogParams.getMobParams();
            c1724620us5.LJJII = imageUploadLogParams.getSendMessageResponseMobParams();
            c1724620us5.LJJIFFI = imageUploadLogParams.getSendMessageMobParams();
            c1724620us5.LIZLLL = imageUploadLogParams.getUserPressTime();
        }
        return c1724620us5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        int type;
        String str = DisplayTagSwitch.OPEN.getSwitch();
        String tagKey = ((TagApplication) aLambdaS559S0200000_34.l0).getTagKey();
        String category = DisplayTagCategory.CUSTOMIZED_ITEM.getCategory();
        String applicationId = ((TagApplication) aLambdaS559S0200000_34.l0).getApplicationId();
        Integer customizedType = ((TagApplication) aLambdaS559S0200000_34.l0).getCustomizedType();
        if (customizedType != null) {
            type = customizedType.intValue();
        } else {
            type = TagCustomizedType.DEFAULT.getType();
        }
        ((TagApplicationCellRender) aLambdaS559S0200000_34.l1).LJIIZILJ(new DisplayTagSetting(str, tagKey, category, applicationId, Integer.valueOf(type)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Boolean bool;
        IMVideoPlayViewHolder iMVideoPlayViewHolder = (IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1;
        if (IMExtensionsKt.isNonNullOrEmpty(((C1752300vaj) aLambdaS559S0200000_34.l0).LIZ)) {
            ((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i2().LJIL(((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i, "");
            ((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i2().LJIJ(((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i, ((C1752300vaj) aLambdaS559S0200000_34.l0).LIZ);
            bool = Boolean.TRUE;
        } else {
            ((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i2().LJIJ(((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i, "");
            ((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i2().LJIL(((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i, "");
            ((IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1).i2().LJIILLIIL("");
            bool = Boolean.FALSE;
        }
        iMVideoPlayViewHolder.k = bool;
        IMVideoPlayViewHolder iMVideoPlayViewHolder2 = (IMVideoPlayViewHolder) aLambdaS559S0200000_34.l1;
        if (iMVideoPlayViewHolder2.l) {
            iMVideoPlayViewHolder2.j2();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        MutableLiveData<Boolean> mutableLiveData;
        if (Intrinsics.areEqual(((C1738320vEB) aLambdaS559S0200000_34.l0).LIZ, "event_closed")) {
            MutableLiveData<Boolean> mutableLiveData2 = ((MessagesFragment3) aLambdaS559S0200000_34.l1).g;
            if (mutableLiveData2 != null) {
                mutableLiveData2.setValue(Boolean.TRUE);
            }
        } else if (Intrinsics.areEqual(((C1738320vEB) aLambdaS559S0200000_34.l0).LIZ, "event_open") && (mutableLiveData = ((MessagesFragment3) aLambdaS559S0200000_34.l1).g) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            boolean zAreEqual = Intrinsics.areEqual(((C1738320vEB) aLambdaS559S0200000_34.l0).LIZ, "event_open");
            C1750700vY9.LIZ = zAreEqual;
            if (zAreEqual) {
                IMFluencyTaskPoolMgr.LIZIZ("session_list");
            } else if (C1750700vY9.LIZIZ) {
                IMFluencyTaskPoolMgr.LJ("session_list");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Context contextRequireContext;
        ImTask.callInBackground("logLiveWindowShow3", new ACallableS127S0200000_34((ChatRoomEvent) aLambdaS559S0200000_34.l0, (MessagesFragment3) aLambdaS559S0200000_34.l1, 29));
        if (ImEnterChatRipsOptExp.LIZ()) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            if (((MessagesFragment3) aLambdaS559S0200000_34.l1).enableContextProvider()) {
                contextRequireContext = (Context) ((MessagesFragment3) aLambdaS559S0200000_34.l1).y.getValue();
            } else {
                contextRequireContext = ((MessagesFragment3) aLambdaS559S0200000_34.l1).requireContext();
                Intrinsics.checkNotNull(contextRequireContext);
            }
            iChatRoomServiceLIZIZ.LLIZ(contextRequireContext);
        }
        if (Intrinsics.areEqual(((ChatRoomEvent) aLambdaS559S0200000_34.l0).getEvent(), "event_destroy_page")) {
            ((MessagesFragment3) aLambdaS559S0200000_34.l1).OV();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ImBottomSheetDeleteDialog imBottomSheetDeleteDialog = new ImBottomSheetDeleteDialog((Context) aLambdaS559S0200000_34.l0);
        Context context = (Context) aLambdaS559S0200000_34.l0;
        C1844970y0C c1844970y0C = (C1844970y0C) aLambdaS559S0200000_34.l1;
        String string = ContextCompat.getString(context, R.string.__res_0x7f113d68);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        imBottomSheetDeleteDialog.setTitleText(string);
        String string2 = ContextCompat.getString(context, R.string.__res_0x7f113e4e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        imBottomSheetDeleteDialog.setConfirmText(string2);
        String string3 = ContextCompat.getString(context, R.string.__res_0x7f114839);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        imBottomSheetDeleteDialog.setCancelText(string3);
        imBottomSheetDeleteDialog.setClickListener(new ACListenerS558S0100000_36(c1844970y0C, 13));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomSheetDeleteDialog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        RemoteImageView remoteImageViewLJJJIL = ((IMShareIconFlipPresenter) aLambdaS559S0200000_34.l1).LJJJIL();
        UrlModel displayAvatar = ((IMContact) aLambdaS559S0200000_34.l0).getDisplayAvatar();
        BasePostprocessor basePostprocessor = new BasePostprocessor() { // from class: X.0wE4
            public final float LIZ = 36.0f;
            public final Drawable LIZIZ = C672860QKr.LIZ().getDrawable(R.drawable.im_ic_incentive_chat_share_icon_flip);
            public final int LIZJ = R.drawable.im_ic_incentive_chat_share_icon_flip_mask;
            public final float LIZLLL = 13.0f;
            public final float LJ = 17.0f;

            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final String getName() {
                return "IncentiveChatShareProcessor";
            }

            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final CacheKey getPostprocessorCacheKey() {
                return new SimpleCacheKey("IncentiveChatShareProcessor");
            }

            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                int width = sourceBitmap.getWidth();
                int height = sourceBitmap.getHeight();
                CloseableReference<Bitmap> closeableReferenceCreateBitmap = bitmapFactory.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(closeableReferenceCreateBitmap.get());
                    Paint paint = new Paint();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint.setShader(new BitmapShader(sourceBitmap, tileMode, tileMode));
                    canvas.drawCircle(width / 2, height / 2, width / 2, paint);
                    paint.reset();
                    paint.setAntiAlias(true);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    float f = width;
                    float f2 = height;
                    canvas.drawBitmap(BitmapFactory.decodeResource(C672860QKr.LIZ(), this.LIZJ), (Rect) null, new RectF(0.0f, 0.0f, f, f2), paint);
                    Drawable drawable = this.LIZIZ;
                    if (drawable != null) {
                        float f3 = 1;
                        float f4 = this.LIZLLL;
                        float f5 = this.LIZ;
                        drawable.setBounds((int) (f * (f3 - (f4 / f5))), (int) (f2 * (f3 - (this.LJ / f5))), width, height);
                        this.LIZIZ.draw(canvas);
                    }
                    CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                    Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                    return closeableReferenceCloneOrNull;
                } finally {
                    CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                }
            }
        };
        final IMShareIconFlipPresenter iMShareIconFlipPresenter = (IMShareIconFlipPresenter) aLambdaS559S0200000_34.l1;
        C779990Uby c779990Uby = new C779990Uby() { // from class: X.1CtY
            @Override // X.C779990Uby, com.facebook.imagepipeline.producers.ProducerListener
            public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
                RemoteImageView remoteImageViewLJJJIL2 = iMShareIconFlipPresenter.LJJJIL();
                if (remoteImageViewLJJJIL2 != null) {
                    ViewExtensionFunctionsKt.setMargin(remoteImageViewLJJJIL2, 0, 0, 0, 2);
                }
                TextView textViewLJJJJJL = iMShareIconFlipPresenter.LJJJJJL();
                if (textViewLJJJJJL != null) {
                    textViewLJJJJJL.setText(IMShareIconFlipExp.LIZ().LJI());
                }
            }
        };
        if (remoteImageViewLJJJIL != null) {
            if (C562910Lvi.LIZ(displayAvatar)) {
                ImFrescoHelper.LIZ.getClass();
                ImFrescoHelper.LJI(remoteImageViewLJJJIL, "IMShareIconFlipPresenter", -1, -1);
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(remoteImageViewLJJJIL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cause_");
                sb.append("IMShareIconFlipPresenter");
                c555440Ljf.LIZ(StringBuilderCache.release(sb));
                c555440Ljf.LIZ.setUrlModel(displayAvatar);
                c555440Ljf.LIZ.setPostprocessor(basePostprocessor);
                c555440Ljf.LIZ.LJIILIIL = c779990Uby;
                c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LJIJJ = true;
                frescoLoadParams.LJJI = true;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS559S0200000_34 r7) {
        /*
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            boolean r0 = r0.isSilent
            r2 = 8
            if (r0 != 0) goto Lb9
            java.lang.Object r0 = r7.l0
            X.0bF7 r0 = (X.C970100bF7) r0
            java.lang.Boolean r0 = r0.c
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Lb9
            java.lang.Object r0 = r7.l0
            X.0bF7 r0 = (X.C970100bF7) r0
            java.lang.Boolean r0 = r0.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            android.view.View r0 = r0.getMyView()
            r2 = 0
            r0.setVisibility(r2)
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            android.view.View r1 = r0.getMyView()
            r0 = 2131409344(0x7f0ab9c0, float:1.8439793E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L52
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMDisableActionSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0uj5 r0 = (X.C1719040uj5) r0
            java.lang.String r0 = r0.LIZ()
            r6.setText(r0)
        L52:
            boolean r0 = com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager.LIZIZ()
            if (r0 == 0) goto La4
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            android.view.View r0 = r0.getMyView()
            r0.setVisibility(r2)
            X.0bFU r0 = com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager.LIZ()
            r5 = 0
            if (r0 == 0) goto Lb7
            X.0bFX r4 = r0.LIZJ()
        L6e:
            r3 = 1
            if (r4 == 0) goto L94
            if (r6 == 0) goto L94
            java.lang.String r0 = r4.LIZIZ()
            if (r0 == 0) goto La7
            java.lang.String r0 = r4.LIZIZ()
            if (r0 == 0) goto La7
            int r0 = r0.length()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r2 = X.C1754270vdu.LIZIZ()
            java.lang.String r1 = r4.LIZIZ()
            java.util.List r0 = r4.LIZ()
            r2.LJJLIIIJLJLI(r6, r1, r0, r5)
        L94:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi r2 = r0.getPanelApi()
            if (r2 == 0) goto La4
            java.lang.String r1 = "disableIMAction"
            r0 = 0
            r2.resetPanel(r0, r1, r3, r0)
        La4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La7:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMDisableActionSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0uj5 r0 = (X.C1719040uj5) r0
            java.lang.String r0 = r0.LIZ()
            r6.setText(r0)
            goto L94
        Lb7:
            r4 = r5
            goto L6e
        Lb9:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI) r0
            android.view.View r0 = r0.getMyView()
            r0.setVisibility(r2)
            goto La4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS559S0200000_34.invoke$22(kotlin.jvm.internal.ALambdaS559S0200000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (C1728090uxg.LJFF == 0) {
            C1728090uxg.LJFF = System.currentTimeMillis();
        }
        long jNanoTime = System.nanoTime();
        AbstractViewOnClickListenerC1702500uIP abstractViewOnClickListenerC1702500uIP = (AbstractViewOnClickListenerC1702500uIP) ((Function0) aLambdaS559S0200000_34.l0).invoke();
        long j = 1000;
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / j;
        long j2 = jNanoTime2 / j;
        if (ImPerfMonitor.LJIIIZ(((AdapterFirstFrameHelper) aLambdaS559S0200000_34.l1).LIZIZ.getConversationId())) {
            Object tag = abstractViewOnClickListenerC1702500uIP.itemView.getTag(R.id.le9);
            int iHashCode = abstractViewOnClickListenerC1702500uIP.hashCode();
            int i = (int) j2;
            if (tag == null) {
                tag = 0;
            }
            C1710920uVz c1710920uVz = new C1710920uVz(iHashCode, i, ((Integer) tag).intValue());
            if (abstractViewOnClickListenerC1702500uIP instanceof C1710570uVQ) {
                C1710570uVQ c1710570uVQ = (C1710570uVQ) abstractViewOnClickListenerC1702500uIP;
                c1710920uVz.LJI = c1710570uVQ.d;
                c1710920uVz.LJII = c1710570uVQ.b.LIZ;
            }
            String conversationId = ((AdapterFirstFrameHelper) aLambdaS559S0200000_34.l1).LIZIZ.getConversationId();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            ImPerfMonitor.LJIJ(conversationId).LIZIZ.LJIIIZ.put(Integer.valueOf(iHashCode), c1710920uVz);
        }
        abstractViewOnClickListenerC1702500uIP.a = j2;
        abstractViewOnClickListenerC1702500uIP.itemView.setTag(R.id.lep, Long.valueOf(jNanoTime2));
        return abstractViewOnClickListenerC1702500uIP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        SplitDataEx c574430MYc;
        C577040MdP c577040MdP;
        CellAdapterController.CellInteractWrapper cellInteractWrapper = (CellAdapterController.CellInteractWrapper) aLambdaS559S0200000_34.l0;
        Message message = cellInteractWrapper.LIZ;
        CellAdapterController cellAdapterController = cellInteractWrapper.LIZLLL;
        if (cellAdapterController.g == null) {
            cellAdapterController.g = (MsgResolveOpt) InjectionViewModelKt.LIZIZ(cellAdapterController.b, "message_resolve");
        }
        if (cellAdapterController.g == null) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            c574430MYc = ImPreloadHelper.LIZJ(message);
            if (c574430MYc == null && (c574430MYc = C574440MYd.LIZJ(message)) == null) {
                c574430MYc = new C574430MYc(message);
            }
        } else {
            CellAdapterController cellAdapterController2 = cellInteractWrapper.LIZLLL;
            if (cellAdapterController2.g == null) {
                cellAdapterController2.g = (MsgResolveOpt) InjectionViewModelKt.LIZIZ(cellAdapterController2.b, "message_resolve");
            }
            if (cellAdapterController2.g != null) {
                c574430MYc = MsgResolveOpt.LIZ(message, null);
            } else {
                c574430MYc = new C574430MYc(message);
            }
        }
        if ((c574430MYc instanceof C577040MdP) && (c577040MdP = (C577040MdP) c574430MYc) != null) {
            c577040MdP.LJI = cellInteractWrapper.LIZLLL.c;
        }
        CellInteract cellInteractLJI = c574430MYc.LJFF;
        if (cellInteractLJI == null || (!C1710880uVv.LIZIZ() && !cellInteractLJI.o.get())) {
            cellInteractLJI = c574430MYc.LJI(((CellAdapterController) aLambdaS559S0200000_34.l1).a);
            if (cellInteractLJI == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create interact failed...msg = ");
                sb.append(((CellAdapterController.CellInteractWrapper) aLambdaS559S0200000_34.l0).LIZ);
                sb.append(", baseData = ");
                sb.append(c574430MYc);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        } else {
            ((CellAdapterController.CellInteractWrapper) aLambdaS559S0200000_34.l0).LIZJ = true;
        }
        ((CellAdapterController.CellInteractWrapper) aLambdaS559S0200000_34.l0).LIZIZ = cellInteractLJI;
        c574430MYc.LJFF = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        String str;
        String string;
        SharePackage sharePackage;
        Bundle extras;
        HashMap<String, String> ext;
        String effectUGCId;
        String shootWay;
        String effectUGCId2;
        C1737400vCh c1737400vCh = (C1737400vCh) aLambdaS559S0200000_34.l0;
        String str2 = c1737400vCh.LIZLLL;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        PhotoParam photoParam = (PhotoParam) aLambdaS559S0200000_34.l1;
        Map mapLIZ = C577070MdS.LIZ(str2);
        Message message = LightCameraInteractiveHelper.LIZ;
        String shootWay2 = null;
        if (photoParam != null) {
            str = photoParam.shootEntrance;
        } else {
            str = null;
        }
        Map mapLIZLLL = LightCameraInteractiveHelper.LIZLLL(str);
        if (mapLIZLLL != null) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            mapLIZ.putAll(mapLIZLLL);
        }
        if (photoParam == null || (string = photoParam.getStickerId()) == null) {
            C1736830vBm c1736830vBm = c1737400vCh.LJIIIIZZ;
            if (c1736830vBm != null && (sharePackage = c1736830vBm.LIZLLL) != null && (extras = sharePackage.getExtras()) != null) {
                string = extras.getString("sticker_id");
            } else {
                string = null;
            }
        }
        if (IMExtensionsKt.isNonNullOrEmpty(string)) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            if (string == null) {
                string = "";
            }
            mapLIZ.put("a:sticker_id", string);
            if (photoParam != null) {
                effectUGCId = photoParam.getEffectUGCId();
            } else {
                effectUGCId = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(effectUGCId)) {
                if (photoParam != null && (effectUGCId2 = photoParam.getEffectUGCId()) != null) {
                    str3 = effectUGCId2;
                }
                mapLIZ.put("a:effect_ugc_id", str3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mango/share, photo shootWay = ");
            if (photoParam != null) {
                shootWay = photoParam.getShootWay();
            } else {
                shootWay = null;
            }
            sb.append(shootWay);
            IMLog.i(StringBuilderCache.release(sb));
            if (IMMangoNewYearGreetingExp.LIZ()) {
                if (photoParam != null) {
                    shootWay2 = photoParam.getShootWay();
                }
                if (Intrinsics.areEqual(shootWay2, "im_mango")) {
                    mapLIZ.put("a:effect_biz_scene", "pattern_new_year");
                }
            }
        }
        if (photoParam != null && (ext = photoParam.getExt()) != null) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            mapLIZ.putAll(ext);
        }
        return mapLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        ImageUploadLogParams imageUploadLogParams;
        PhotoMessageSenderAction photoMessageSenderAction = (PhotoMessageSenderAction) aLambdaS559S0200000_34.l1;
        PhotoParam photoParam = (PhotoParam) aLambdaS559S0200000_34.l0;
        photoMessageSenderAction.getClass();
        C1724620us5 c1724620us5 = new C1724620us5();
        if (photoParam != null && (imageUploadLogParams = photoParam.logParams) != null) {
            if (!TextUtils.isEmpty(imageUploadLogParams.getEnterMethod())) {
                c1724620us5.LIZIZ = imageUploadLogParams.getEnterMethod();
                if (Intrinsics.areEqual("chat_panel_album", imageUploadLogParams.getEnterMethod())) {
                    c1724620us5.LJJ = photoParam.isEdited();
                }
            }
            if (!TextUtils.isEmpty(imageUploadLogParams.getEnterFrom())) {
                c1724620us5.LIZ = imageUploadLogParams.getEnterFrom();
            }
            c1724620us5.LIZLLL = imageUploadLogParams.getUserPressTime();
            c1724620us5.LJIJI = imageUploadLogParams.getMobParams();
            c1724620us5.LJJIFFI = imageUploadLogParams.getSendMessageMobParams();
            c1724620us5.LJJII = imageUploadLogParams.getSendMessageResponseMobParams();
        }
        Map<String, String> map = c1724620us5.LJJIFFI;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mango/send, sendMsgFillParams key = ");
                sb.append(entry.getKey());
                sb.append(", value = ");
                sb.append(entry.getValue());
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
        return c1724620us5;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$63(kotlin.jvm.internal.ALambdaS559S0200000_34 r7) throws java.lang.Throwable {
        /*
            java.lang.Object r4 = r7.l1
            com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r4 = (com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam) r4
            com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper r1 = com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper.INSTANCE
            r0 = 2
            java.lang.String r0 = r1.getAvailableUploadPath(r4, r0)
            r3 = 0
            if (r0 == 0) goto Lb9
            java.lang.String r1 = X.C0IF4.LIZIZ(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lb9
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r2 = com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.ImMediaPreHandleManager.LIZ(r1)
            boolean r0 = X.C1900090zR6.LIZ(r2)
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.String r0 = "getVideoFirstFramePath checkFileExists"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
        L2c:
            boolean r0 = X.C1900090zR6.LIZ(r2)
            if (r0 != 0) goto L33
            r2 = r3
        L33:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto La7
            r0 = 1
        L3a:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.lang.String r5 = "1"
            if (r0 == 0) goto La4
            r1 = r5
        L44:
            java.lang.String r0 = "from_pre_cover"
            r6.put(r0, r1)
            if (r2 == 0) goto L66
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fillVideoMessageLocalExt coverPath "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r3)
            java.lang.String r0 = "origin_video_poster_local_path"
            r6.put(r0, r2)
            r3 = r6
        L66:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r1
            if (r3 != 0) goto L71
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
        L71:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMultimediaTrackOpt.LIZ()
            if (r0 == 0) goto L7c
            java.lang.String r0 = "l:attachment_uploaded"
            r3.put(r0, r5)
        L7c:
            java.lang.String r1 = r1.getOriginFileLocalUri()
            if (r1 == 0) goto L87
            java.lang.String r0 = "l:media_file_origin_uri"
            r3.put(r0, r1)
        L87:
            com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt r0 = com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt.LIZ
            r0.getClass()
            X.0vPJ r0 = com.ss.android.ugc.aweme.im.abtest.ABMediaMessageFailureOpt.LIZJ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto La3
            int r0 = android.os.Process.myPid()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "l:send_process_id"
            r3.put(r0, r1)
        La3:
            return r3
        La4:
            java.lang.String r1 = "0"
            goto L44
        La7:
            if (r4 == 0) goto Laf
            java.lang.String r2 = r4.getThumbnailPath()
            r0 = 0
            goto L3a
        Laf:
            r0 = 0
            r2 = r3
            goto L3a
        Lb2:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.String r0 = "getVideoFirstFramePath null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r3)
        Lb9:
            r2 = r3
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS559S0200000_34.invoke$63(kotlin.jvm.internal.ALambdaS559S0200000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadNewer: ");
        List list = (List) aLambdaS559S0200000_34.l0;
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(((C1731580v3J) aLambdaS559S0200000_34.l1).LJIJI().size());
        sb.append(", hasMore: ");
        sb.append(((C1731580v3J) aLambdaS559S0200000_34.l1).i);
        IMLog.i("IMShareMergeAwemeProvider", StringBuilderCache.release(sb));
        List<Integer> list2 = C575280MaZ.LIZ;
        List<Message> listLIZ = C575280MaZ.LIZ((List) aLambdaS559S0200000_34.l0, ((C1731580v3J) aLambdaS559S0200000_34.l1).l, null);
        C1731580v3J c1731580v3J = (C1731580v3J) aLambdaS559S0200000_34.l1;
        c1731580v3J.getClass();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoadNewer: ");
            if (listLIZ != null) {
                numValueOf2 = Integer.valueOf(listLIZ.size());
            }
            sb2.append(numValueOf2);
            sb2.append(", ");
            sb2.append(c1731580v3J.LJIJI().size());
            IMLog.i(StringBuilderCache.release(sb2));
            C1731590v3K.LIZ(listLIZ);
            c1731580v3J.LJIJI().addAll(listLIZ);
            c1731580v3J.h = ((Message) CollectionsKt___CollectionsKt.last((List) c1731580v3J.LJIJI())).getIndex();
        }
        C1731580v3J c1731580v3J2 = (C1731580v3J) aLambdaS559S0200000_34.l1;
        InterfaceC1731670v3S interfaceC1731670v3S = c1731580v3J2.f;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadNewerResult(c1731580v3J2.LJIJJLI(listLIZ, c1731580v3J2.i, false));
        }
        ((C1731580v3J) aLambdaS559S0200000_34.l1).g = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        IMUser iMUser = (IMUser) aLambdaS559S0200000_34.l0;
        if (iMUser != null) {
            SingleEnterpriseUserServiceLogic singleEnterpriseUserServiceLogic = (SingleEnterpriseUserServiceLogic) aLambdaS559S0200000_34.l1;
            List<Long> roleIds = iMUser.getRoleIds();
            if (roleIds == null || !roleIds.contains(51L)) {
                List<OfflineInfo> offlineInfoList = iMUser.getOfflineInfoList();
                String uid = iMUser.getUid();
                String secUid = iMUser.getSecUid();
                singleEnterpriseUserServiceLogic.getClass();
                if (uid != null && uid.length() != 0 && secUid != null && secUid.length() != 0 && offlineInfoList != null && !offlineInfoList.isEmpty()) {
                    OfflineInfo offlineInfo = offlineInfoList.get(0);
                    if (offlineInfo.getOfflineInfoType() == 12 && !C1754050vdY.LJ().LJJLIIIJILLIZJL(uid)) {
                        Keva keva = C1754050vdY.LJ().LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(uid);
                        sb.append("_");
                        sb.append("enterprise_user_notice");
                        keva.storeBoolean(StringBuilderCache.release(sb), true);
                        ImTask.callInBackground("insert_notice", new ACallableS4S2200000_34(singleEnterpriseUserServiceLogic, uid, secUid, offlineInfo, 0));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        try {
            View mMyView = ((AbsCellUI) aLambdaS559S0200000_34.l1).getMMyView();
            if (mMyView instanceof ViewStub) {
                final AbsCellUI absCellUI = (AbsCellUI) aLambdaS559S0200000_34.l1;
                ((ViewStub) mMyView).setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.0uVp
                    @Override // android.view.ViewStub.OnInflateListener
                    public final void onInflate(ViewStub viewStub, View view) {
                        AbsCellUI<S> absCellUI2 = absCellUI;
                        Intrinsics.checkNotNull(view);
                        absCellUI2.onViewStubInflated(view);
                    }
                });
            }
            ((AbsCellUI) aLambdaS559S0200000_34.l1).onViewCreated((ViewGroup) aLambdaS559S0200000_34.l0);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.AbsCellUI$viewCreated$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder();
            sb.append(" child count = " + ((ViewGroup) aLambdaS559S0200000_34.l0).getChildCount());
            sb.append("\n");
            Iterator<View> it = new C02WO((ViewGroup) aLambdaS559S0200000_34.l0).iterator();
            while (it.hasNext()) {
                View next = it.next();
                sb.append("child = " + next + ", id = " + next.getId());
                sb.append("\n");
                for (View view : CellLayoutKt.LIZLLL(next)) {
                    sb.append("child = " + view + ", id = " + view.getId());
                    sb.append("\n");
                    for (View view2 : CellLayoutKt.LIZLLL(view)) {
                        sb.append("child = " + view2 + ", id = " + view2.getId());
                        sb.append("\n");
                    }
                }
            }
            sb.append("error = ");
            sb.append("\n");
            sb.append(String.valueOf(Log.getStackTraceString(e)));
            IMLog2.LIZJ(IMModuleTag.CHAT_PROFILE_CELL, "parent = " + ((ViewGroup) aLambdaS559S0200000_34.l0) + ", info = " + ((Object) sb));
            throw new RuntimeException("parent = " + ((ViewGroup) aLambdaS559S0200000_34.l0) + ", this = " + ((AbsCellUI) aLambdaS559S0200000_34.l1) + ", info = " + ((Object) sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.ALambdaS559S0200000_34 r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS559S0200000_34.invoke$42(kotlin.jvm.internal.ALambdaS559S0200000_34):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS559S0200000_34 aLambdaS559S0200000_34) {
        if (((SessionInfo) aLambdaS559S0200000_34.l0).getPreloadMsgSerialId() > 0 && ImEnterChatPushLoadingExp.LIZ()) {
            ((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).setDisplayTiming(DisplayTiming.WithFirstFrame);
            SingleChatTopBarUI singleChatTopBarUI = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
            PushLoadAnimUI pushLoadAnimUI = new PushLoadAnimUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext(), false);
            singleChatTopBarUI.linkToParent(pushLoadAnimUI);
            singleChatTopBarUI.getRipsContext().bindInternal(pushLoadAnimUI, R.id._0wp_res_0x7f0aaf09, PushLoadAnimUI.class, PushLoadAnimLogic.class, C1750410vXg.class);
        }
        if (((Boolean) SingleTopBarDrawerSetting.LIZ.getValue()).booleanValue()) {
            SingleChatTopBarUI singleChatTopBarUI2 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
            ChatStickTopBarUI chatStickTopBarUI = new ChatStickTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext(), new C1750250vXQ(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext(), new ALambdaS896S0100000_12((SingleChatTopBarUI) aLambdaS559S0200000_34.l1, 370)));
            singleChatTopBarUI2.linkToParent(chatStickTopBarUI);
            singleChatTopBarUI2.getRipsContext().bindInternal(chatStickTopBarUI, R.id._0wn_res_0x7f0aaf07, ChatStickTopBarUI.class, ChatStickTopBarLogic.class, C1753230vcE.class);
        }
        SingleChatTopBarUI singleChatTopBarUI3 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        SkyEyeBarUI skyEyeBarUI = new SkyEyeBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI3.linkToParent(skyEyeBarUI);
        singleChatTopBarUI3.getRipsContext().bindInternal(skyEyeBarUI, R.id._0wu_res_0x7f0aaf0e, SkyEyeBarUI.class, SkyEyeBarLogic.class, C1857930yL6.class);
        SingleChatTopBarUI singleChatTopBarUI4 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        StrongDangerTopBarUI strongDangerTopBarUI = new StrongDangerTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI4.linkToParent(strongDangerTopBarUI);
        singleChatTopBarUI4.getRipsContext().bindInternal(strongDangerTopBarUI, R.id._0ww_res_0x7f0aaf10, StrongDangerTopBarUI.class, StrongDangerTopBarLogic.class, C1720840ulz.class);
        SingleChatTopBarUI singleChatTopBarUI5 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        StrangerChatNoticeTopBarUI strangerChatNoticeTopBarUI = new StrangerChatNoticeTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI5.linkToParent(strangerChatNoticeTopBarUI);
        singleChatTopBarUI5.getRipsContext().bindInternal(strangerChatNoticeTopBarUI, R.id._0wv_res_0x7f0aaf0f, StrangerChatNoticeTopBarUI.class, StrangerChatNoticeTopBarLogic.class, C1709250uTI.class);
        SingleChatTopBarUI singleChatTopBarUI6 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        InterfaceC1728110uxi ripsContext = ((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext();
        final InterfaceC1728110uxi ripsContext2 = ((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext();
        MoveMessageTopBarUI moveMessageTopBarUI = new MoveMessageTopBarUI(ripsContext, new InterfaceC1709370uTU(ripsContext2) { // from class: X.0uSF
            public final InterfaceC1728110uxi a;

            @Override // X.InterfaceC1709370uTU
            public final boolean CN(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return true;
            }

            @Override // X.InterfaceC1709370uTU
            public final boolean Dx() {
                return false;
            }

            public final InterfaceC1728110uxi LIZ() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.rips.DI
            public final InjectionAware getInjectionAware() {
                return LIZ().LJI();
            }

            {
                Intrinsics.checkNotNullParameter(ripsContext2, "ripsContext");
                this.a = ripsContext2;
            }
        });
        singleChatTopBarUI6.linkToParent(moveMessageTopBarUI);
        singleChatTopBarUI6.getRipsContext().bindInternal(moveMessageTopBarUI, R.id._0wh_res_0x7f0aaf01, MoveMessageTopBarUI.class, MoveMessageTopBarLogic.class, C1709360uTT.class);
        SingleChatTopBarUI singleChatTopBarUI7 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        PigeonGuideTopBarUI pigeonGuideTopBarUI = new PigeonGuideTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI7.linkToParent(pigeonGuideTopBarUI);
        singleChatTopBarUI7.getRipsContext().bindInternal(pigeonGuideTopBarUI, R.id._0wm_res_0x7f0aaf06, PigeonGuideTopBarUI.class, PigeonGuideTopBarLogic.class, C1750240vXP.class);
        if (C1720200ukx.LIZJ) {
            SingleChatTopBarUI singleChatTopBarUI8 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
            UnFoldStrangerBoxUI unFoldStrangerBoxUI = new UnFoldStrangerBoxUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
            singleChatTopBarUI8.linkToParent(unFoldStrangerBoxUI);
            singleChatTopBarUI8.getRipsContext().bindInternal(unFoldStrangerBoxUI, R.id._0w1_res_0x7f0aaf15, UnFoldStrangerBoxUI.class, UnFoldStrangerBoxLogic.class, C1711300uWb.class);
        }
        SingleChatTopBarUI singleChatTopBarUI9 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        FollowTopBarUI followTopBarUI = new FollowTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI9.linkToParent(followTopBarUI);
        singleChatTopBarUI9.getRipsContext().bindInternal(followTopBarUI, R.id._0wa_res_0x7f0aaefa, FollowTopBarUI.class, FollowTopBarLogic.class, C1857810yKu.class);
        if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LIZIZ(), Boolean.TRUE)) {
            C1855070yGU.LIZIZ.ui().LIZJ(new C1721390ums((SingleChatTopBarUI) aLambdaS559S0200000_34.l1));
        }
        DefaultFlavorService.LIZIZ().LJJIIJZLJL();
        SingleChatTopBarUI singleChatTopBarUI10 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
        PushBannerUI pushBannerUI = new PushBannerUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
        singleChatTopBarUI10.linkToParent(pushBannerUI);
        singleChatTopBarUI10.getRipsContext().bindInternal(pushBannerUI, R.id.sc6, PushBannerUI.class, BasicPushBannerLogic.class, C1709240uTH.class);
        if (ABAddMateBannerExp.LIZ()) {
            SingleChatTopBarUI singleChatTopBarUI11 = (SingleChatTopBarUI) aLambdaS559S0200000_34.l1;
            FriendTopBarUI friendTopBarUI = new FriendTopBarUI(((SingleChatTopBarUI) aLambdaS559S0200000_34.l1).getRipsContext());
            singleChatTopBarUI11.linkToParent(friendTopBarUI);
            singleChatTopBarUI11.getRipsContext().bindInternal(friendTopBarUI, R.id._0wb_res_0x7f0aaefb, FriendTopBarUI.class, FriendTopBarLogic.class, C1857860yKz.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022c A[Catch: Exception -> 0x023a, TryCatch #1 {Exception -> 0x023a, blocks: (B:105:0x022c, B:106:0x0231, B:102:0x0215, B:104:0x021b), top: B:115:0x0215 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS559S0200000_34 r16) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS559S0200000_34.invoke$57(kotlin.jvm.internal.ALambdaS559S0200000_34):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS559S0200000_34(InteractiveResourceLoader interactiveResourceLoader, InteractiveResourceLoader interactiveResourceLoader2, List<InteractiveEmojiResource> list) {
        super(0);
        this.$t = list;
        this.l1 = interactiveResourceLoader;
        this.l0 = interactiveResourceLoader2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(ReplyEditManager replyEditManager, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = replyEditManager;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(IMShareIconFlipPresenter iMShareIconFlipPresenter, IMContact iMContact, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMShareIconFlipPresenter;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(GifCellUI gifCellUI, EmojiContent emojiContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = gifCellUI;
        this.l0 = emojiContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1744610vOK c1744610vOK, StoryVideoContent storyVideoContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1744610vOK;
        this.l0 = storyVideoContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(RefMessageWidgetUI refMessageWidgetUI, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = refMessageWidgetUI;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(InputDrawerUI inputDrawerUI, Editable editable, int i) {
        super(0);
        this.$t = i;
        this.l1 = inputDrawerUI;
        this.l0 = editable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS559S0200000_34(C1718920uit c1718920uit, InterfaceC1728110uxi interfaceC1728110uxi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1718920uit;
        this.l0 = interfaceC1728110uxi;
    }
}
