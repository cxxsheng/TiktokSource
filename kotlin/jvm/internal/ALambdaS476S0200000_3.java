package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC904960ZVj;
import X.AbstractC909630Zfa;
import X.C06B8;
import X.C06EV;
import X.C06H2;
import X.C06H9;
import X.C06HF;
import X.C06I8;
import X.C06LS;
import X.C06N3;
import X.C06O9;
import X.C06OA;
import X.C06OH;
import X.C06U4;
import X.C06V1;
import X.C06V3;
import X.C06V4;
import X.C06VF;
import X.C06VG;
import X.C06VI;
import X.C06VK;
import X.C06WE;
import X.C06X9;
import X.C06YA;
import X.C06YB;
import X.C06YW;
import X.C06YX;
import X.C070F;
import X.C070G;
import X.C078C;
import X.C078M;
import X.C078W;
import X.C07A5;
import X.C07AJ;
import X.C07AM;
import X.C07BH;
import X.C07C4;
import X.C07CP;
import X.C07D8;
import X.C07HB;
import X.C07HE;
import X.C07JV;
import X.C07L1;
import X.C07L2;
import X.C07M8;
import X.C07NN;
import X.C07OB;
import X.C07P7;
import X.C07PZ;
import X.C07U5;
import X.C07U7;
import X.C07VM;
import X.C07VR;
import X.C07W3;
import X.C07W4;
import X.C07Z9;
import X.C12M5;
import X.C1359905Du;
import X.C1430760nE7;
import X.C1567205y7;
import X.C1567305y8;
import X.C1576005zX;
import X.C1579790r6U;
import X.C1612306Cw;
import X.C1612450rxA;
import X.C1618306Fe;
import X.C1619606Fr;
import X.C1619906Fu;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1635206Lr;
import X.C1665706Xk;
import X.C1666406Xr;
import X.C1669806Yz;
import X.C1673506aA;
import X.C1673606aB;
import X.C1673706aC;
import X.C1687506cQ;
import X.C1687606cR;
import X.C1697206dz;
import X.C1704906fE;
import X.C1718006hL;
import X.C1719606hb;
import X.C1722006hz;
import X.C1734306jy;
import X.C1743606lT;
import X.C1753206n1;
import X.C1777406qv;
import X.C1787906sc;
import X.C1788006sd;
import X.C1828606zB;
import X.C18485075s;
import X.C18518076z;
import X.C1863207Bj;
import X.C1873007Fd;
import X.C1873907Fm;
import X.C1881607Il;
import X.C1881707Im;
import X.C1882907Iy;
import X.C1888507Lc;
import X.C1893607Nb;
import X.C1910007Tj;
import X.C1910207Tl;
import X.C1915807Vp;
import X.C1926407Zr;
import X.C1936707bW;
import X.C1940607c9;
import X.C1958807f5;
import X.C2359291HGy;
import X.C2476909gS;
import X.C2488309iI;
import X.C2516809mt;
import X.C274780Aj3;
import X.C289860BHp;
import X.C849740XEz;
import X.C909610ZfY;
import X.C909620ZfZ;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1612480rxD;
import X.InterfaceC1625206Hv;
import X.InterfaceC1650206Rl;
import X.InterfaceC1665506Xi;
import X.InterfaceC1669606Yx;
import X.InterfaceC1673906aE;
import X.InterfaceC1675206aR;
import X.InterfaceC1679906bC;
import X.InterfaceC1693706dQ;
import X.InterfaceC1695206df;
import X.InterfaceC1697106dy;
import X.InterfaceC1735506kA;
import X.InterfaceC1831706zg;
import X.InterfaceC18377071o;
import X.InterfaceC1865507Cg;
import X.InterfaceC1910407Tn;
import X.InterfaceC1910607Tp;
import X.InterfaceC1913307Uq;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS37S0110000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.panel.AnchorBizPanelTetris;
import com.bytedance.android.live.broadcast.panel.AnchorStatusPanelTetris;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveRightBottomWidget;
import com.bytedance.android.live.componentsmarket.impl.components.close.RoomCloseWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.component.ComponentCenter;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.draggablecomponent.DraggableComponentPresenter;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.live.room.navi.tetris.AudienceRoomNavigatorTetris;
import com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor;
import com.bytedance.android.live.room.navi.userinfo_p.mvi.UserInfoDataSource;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.UserContext;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.padandpc.PadAndPcPlayDeviceListDialog;
import com.bytedance.android.livesdk.castscreen.views.bytecast.CastFeedBackBehavior;
import com.bytedance.android.livesdk.castscreen.views.bytecast.CastRefreshBehavior;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenEntryWidgetForByteCast;
import com.bytedance.android.livesdk.castscreen.views.bytecast.MultiDeviceEntryWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.ForceInterceptConstraintLayout;
import com.bytedance.android.livesdk.chatroom.progressbar.VSRoomPlayTipsWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.progressbar.utils.LivePlaybackContext;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendUserHelper;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayerVisibilityControllerWidget;
import com.bytedance.android.livesdk.chatroom.replay.hdr.ReplayResolutionActionSheetAdapter;
import com.bytedance.android.livesdk.chatroom.replay.highlight.ReplayInnerHighLightService;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessViewHolder$loadThumbs$2;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayResolutionServiceWidget;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.tips.rec.PlayerRecResolutionTips;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.PortraitRightBottomBannerTetris;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris;
import com.bytedance.android.livesdk.chatroom.tetris.vr.ui.RecenterGuideView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarVideoQualityBehavior;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ext.ExtShareEnhancePanel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.MorePanelButtonLogNameHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarBlockBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper$createSaasGestureManager$1;
import com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController;
import com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.api.ReplayListApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.data.ReplayPlayListProvider;
import com.bytedance.android.livesdk.chatroom.vs_host.business.VSEventService;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdk.chatroom.widget.LiveVisibilityControlWidget;
import com.bytedance.android.livesdk.chatroom.widget.PlayerVisibilityControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeRestoreTetris;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.common.BottomSheetActionPickerDialog;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.action.FollowAction;
import com.bytedance.android.livesdk.event.ICommentEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.event.SendVSTextEvent;
import com.bytedance.android.livesdk.gameguess.toolbar.ToolbarPredictorTempAreaBehavior;
import com.bytedance.android.livesdk.interactivity.multicamera.MultiCameraServiceWidget;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.AdminRecordMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.InfoBoxMessage;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdk.microom.MicRoomAnchorTimeControlWidget;
import com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget;
import com.bytedance.android.livesdk.model.PaidShowShareTicketInfo;
import com.bytedance.android.livesdk.record.admin.AdminRecordApiService;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.share.FansGroupDialog;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitHorizontalLinkedCameraTetris;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitVerticalMultiCameraLinkRoomDialog;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.TouchEventFrameLayout;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleWidget;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.ToolbarTicketSaleBehavior;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.shareticket.PaidShareTicketAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.SubscribeRoomScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay.PaidReplayPrivilegeMultiCameraScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.widget.PaidPlayerTipServiceWidget;
import com.bytedance.android.livesdk.vscore_impl.paidlive.widget.replay.PaidReplayPlayerTipServiceWidget;
import com.bytedance.android.livesdk.widget.FollowStatusServiceWidget;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.LiveThumbProcessViewHolder;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widget.ScreenShotShareDialog;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.Portrait2ndDelegate;
import com.bytedance.android.livesdk.widgetdescriptor.showstrategy.LiveComponentShowDelegate;
import com.bytedance.android.livesdk.widgetdescriptor.template.container.Landscape1_1Container;
import com.bytedance.android.livesdk.widgetdescriptor.template.container.Landscape1_2Container;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.social.shootwaychecker.ShootWayRegisterDialog;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.SeriesReplayInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ALambdaS476S0200000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1567305y8 c1567305y8, Ref.FloatRef floatRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1567305y8;
        this.l1 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(C1619606Fr c1619606Fr, C1619606Fr c1619606Fr2, Element<?> element) {
        super(1);
        this.$t = element;
        this.l1 = c1619606Fr;
        this.l0 = c1619606Fr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C06H9 c06h9, AudienceRoomNavigatorTetris audienceRoomNavigatorTetris, int i) {
        super(1);
        this.$t = i;
        this.l0 = c06h9;
        this.l1 = audienceRoomNavigatorTetris;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1635206Lr c1635206Lr, RoomCloseWidget roomCloseWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1635206Lr;
        this.l1 = roomCloseWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C06V1 c06v1, C06V3 c06v3, int i) {
        super(1);
        this.$t = i;
        this.l1 = c06v1;
        this.l0 = c06v3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C06V3 c06v3, C06V1 c06v1, int i) {
        super(1);
        this.$t = i;
        this.l0 = c06v3;
        this.l1 = c06v1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C06X9 c06x9, AnchorBizPanelTetris anchorBizPanelTetris, int i) {
        super(1);
        this.$t = i;
        this.l0 = c06x9;
        this.l1 = anchorBizPanelTetris;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1666406Xr c1666406Xr, VsPlayerProgressBarWidget vsPlayerProgressBarWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1666406Xr;
        this.l1 = vsPlayerProgressBarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1718006hL c1718006hL, MatchHighLightWidget matchHighLightWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1718006hL;
        this.l1 = matchHighLightWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1718006hL c1718006hL, ReplayInnerHighLightService replayInnerHighLightService, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1718006hL;
        this.l1 = replayInnerHighLightService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C070F c070f, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c070f;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C18485075s c18485075s, C1893607Nb c1893607Nb, int i) {
        super(1);
        this.$t = i;
        this.l0 = c18485075s;
        this.l1 = c1893607Nb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(C078M c078m, C078M c078m2, SingleSubject<Boolean> singleSubject) {
        super(1);
        this.$t = singleSubject;
        this.l0 = c078m;
        this.l1 = c078m2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07AJ c07aj, UserContext userContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07aj;
        this.l1 = userContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07AM c07am, C07A5 c07a5, int i) {
        super(1);
        this.$t = i;
        this.l1 = c07am;
        this.l0 = c07a5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07BH c07bh, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07bh;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1863207Bj c1863207Bj, ExtendedToolbarButton extendedToolbarButton, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1863207Bj;
        this.l0 = extendedToolbarButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1881607Il c1881607Il, C1881707Im c1881707Im, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1881607Il;
        this.l1 = c1881707Im;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07JV c07jv, PortraitVerticalMultiCameraLinkRoomDialog portraitVerticalMultiCameraLinkRoomDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07jv;
        this.l1 = portraitVerticalMultiCameraLinkRoomDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07L2 c07l2, MultiTabBubbleWidget multiTabBubbleWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07l2;
        this.l1 = multiTabBubbleWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1888507Lc c1888507Lc, BottomToolbarHandler bottomToolbarHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1888507Lc;
        this.l1 = bottomToolbarHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1888507Lc c1888507Lc, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1888507Lc;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1910007Tj c1910007Tj, PaidSceneEnum paidSceneEnum, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1910007Tj;
        this.l0 = paidSceneEnum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C1910207Tl c1910207Tl, PaidSceneEnum paidSceneEnum, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1910207Tl;
        this.l0 = paidSceneEnum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(C07U7 c07u7, PaidSceneEnum paidSceneEnum, int i) {
        super(1);
        this.$t = i;
        this.l1 = c07u7;
        this.l0 = paidSceneEnum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(C2488309iI c2488309iI, C2488309iI c2488309iI2, Ref.ObjectRef<List<C1777406qv>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c2488309iI;
        this.l0 = c2488309iI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(AbstractC904960ZVj abstractC904960ZVj, AbstractC904960ZVj abstractC904960ZVj2, Ref.ObjectRef<CompositeDisposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = abstractC904960ZVj;
        this.l0 = abstractC904960ZVj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Context context, UserInfoDataSource userInfoDataSource, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = userInfoDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Context context, ToolbarPredictorTempAreaBehavior toolbarPredictorTempAreaBehavior, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = toolbarPredictorTempAreaBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Bitmap bitmap, C1958807f5 c1958807f5, int i) {
        super(1);
        this.$t = i;
        this.l0 = bitmap;
        this.l1 = c1958807f5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Bundle bundle, PaidCameraScene paidCameraScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = paidCameraScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Bundle bundle, PaidRoomScene paidRoomScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = paidRoomScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Bundle bundle, PrivilegeMultiCameraScene privilegeMultiCameraScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = privilegeMultiCameraScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Bundle bundle, SubscribeRoomScene subscribeRoomScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = subscribeRoomScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(View view, Object obj, Object obj2) {
        super(1);
        this.$t = obj2;
        this.l1 = view;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(View view, AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = absAudienceToolbarButtonMoreDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(View view, AnchorToolbarButtonMoreDialog anchorToolbarButtonMoreDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = anchorToolbarButtonMoreDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(View view, View view2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Ref.ObjectRef<DoubleBallLoadingDialog> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(AnchorStatusPanelTetris anchorStatusPanelTetris, C06X9 c06x9, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorStatusPanelTetris;
        this.l0 = c06x9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(AnchorStatusViewModel anchorStatusViewModel, C06B8 c06b8, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorStatusViewModel;
        this.l0 = c06b8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(PreviewLiveRightBottomWidget previewLiveRightBottomWidget, PreviewLiveRightBottomWidget previewLiveRightBottomWidget2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = previewLiveRightBottomWidget;
        this.l0 = previewLiveRightBottomWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ComponentCenter componentCenter, LayerDescriptorList layerDescriptorList, int i) {
        super(1);
        this.$t = i;
        this.l1 = componentCenter;
        this.l0 = layerDescriptorList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Element element, Element<?> element2, InterfaceC1625206Hv<LayerContext> interfaceC1625206Hv) {
        super(1);
        this.$t = interfaceC1625206Hv;
        this.l1 = element;
        this.l0 = element2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DraggableComponentPresenter draggableComponentPresenter, IMessage iMessage, int i) {
        super(1);
        this.$t = i;
        this.l1 = draggableComponentPresenter;
        this.l0 = iMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2, SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher22, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = simpleIndicatorTextSwitcher2;
        this.l0 = simpleIndicatorTextSwitcher22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(UserInfoDataSource userInfoDataSource, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = userInfoDataSource;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PadAndPcPlayDeviceListDialog padAndPcPlayDeviceListDialog, C07HB c07hb, int i) {
        super(1);
        this.$t = i;
        this.l1 = padAndPcPlayDeviceListDialog;
        this.l0 = c07hb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(CastFeedBackBehavior castFeedBackBehavior, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = castFeedBackBehavior;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(CastRefreshBehavior castRefreshBehavior, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = castRefreshBehavior;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(RoomContext roomContext, GameCastScreenEntryWidgetForByteCast gameCastScreenEntryWidgetForByteCast, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomContext;
        this.l1 = gameCastScreenEntryWidgetForByteCast;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(RoomContext roomContext, MultiDeviceEntryWidget multiDeviceEntryWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomContext;
        this.l1 = multiDeviceEntryWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(RoomContext roomContext, GestureWidget gestureWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomContext;
        this.l1 = gestureWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ForceInterceptConstraintLayout forceInterceptConstraintLayout, VsPlayerProgressBarWidget vsPlayerProgressBarWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = forceInterceptConstraintLayout;
        this.l1 = vsPlayerProgressBarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(VSRoomPlayTipsWidget vSRoomPlayTipsWidget, VSRoomPlayTipsWidget vSRoomPlayTipsWidget2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = vSRoomPlayTipsWidget;
        this.l0 = vSRoomPlayTipsWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PlayerProgressBridge playerProgressBridge, InterfaceC1675206aR interfaceC1675206aR, int i) {
        super(1);
        this.$t = i;
        this.l1 = playerProgressBridge;
        this.l0 = interfaceC1675206aR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LivePlaybackContext livePlaybackContext, IPlayerProgressService iPlayerProgressService, int i) {
        super(1);
        this.$t = i;
        this.l1 = livePlaybackContext;
        this.l0 = iPlayerProgressService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayCastScreenToolbarBehaviorForByteCast replayCastScreenToolbarBehaviorForByteCast, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayCastScreenToolbarBehaviorForByteCast;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayBackgroundWidget replayBackgroundWidget, HSImageView hSImageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayBackgroundWidget;
        this.l0 = hSImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget, C06YB c06yb, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayPlayerVisibilityControllerWidget;
        this.l0 = c06yb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayResolutionActionSheetAdapter replayResolutionActionSheetAdapter, C1734306jy c1734306jy, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayResolutionActionSheetAdapter;
        this.l0 = c1734306jy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ThumbProcessViewHolder$loadThumbs$2 thumbProcessViewHolder$loadThumbs$2, ThumbProcessViewHolder thumbProcessViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = thumbProcessViewHolder$loadThumbs$2;
        this.l1 = thumbProcessViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ThumbProcessViewHolder thumbProcessViewHolder, C1718006hL c1718006hL, int i) {
        super(1);
        this.$t = i;
        this.l1 = thumbProcessViewHolder;
        this.l0 = c1718006hL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayPlayerBackgroundWidget replayPlayerBackgroundWidget, C1666406Xr c1666406Xr, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayPlayerBackgroundWidget;
        this.l0 = c1666406Xr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayResolutionServiceWidget replayResolutionServiceWidget, VideoResolutionItem videoResolutionItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayResolutionServiceWidget;
        this.l0 = videoResolutionItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter, C1881607Il c1881607Il, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveRoomAdminManageListPresenter;
        this.l0 = c1881607Il;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PortraitRightBottomBannerTetris portraitRightBottomBannerTetris, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = portraitRightBottomBannerTetris;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(VrModeAudienceTetris vrModeAudienceTetris, C06VI c06vi, int i) {
        super(1);
        this.$t = i;
        this.l1 = vrModeAudienceTetris;
        this.l0 = c06vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ToolbarVideoQualityBehavior toolbarVideoQualityBehavior, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolbarVideoQualityBehavior;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(GestureWidget gestureWidget, MotionEvent motionEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = gestureWidget;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(GestureWidget gestureWidget, RoomContext roomContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = gestureWidget;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(BubbleController bubbleController, InterfaceC1865507Cg interfaceC1865507Cg, int i) {
        super(1);
        this.$t = i;
        this.l1 = bubbleController;
        this.l0 = interfaceC1865507Cg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ExtShareEnhancePanel extShareEnhancePanel, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = extShareEnhancePanel;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ToolbarBlockBehavior toolbarBlockBehavior, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolbarBlockBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(VSGestureViewManagerHelper$createSaasGestureManager$1 vSGestureViewManagerHelper$createSaasGestureManager$1, MotionEvent motionEvent, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSGestureViewManagerHelper$createSaasGestureManager$1;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(AdaptDelayLayerController adaptDelayLayerController, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = adaptDelayLayerController;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(VSMultiCameraLayerController vSMultiCameraLayerController, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSMultiCameraLayerController;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(VSRoomLandscapeResetPlayerViewWidget vSRoomLandscapeResetPlayerViewWidget, C06YB c06yb, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSRoomLandscapeResetPlayerViewWidget;
        this.l0 = c06yb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PlayerVisibilityControllerWidget playerVisibilityControllerWidget, C06YB c06yb, int i) {
        super(1);
        this.$t = i;
        this.l1 = playerVisibilityControllerWidget;
        this.l0 = c06yb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LandscapeQuickShotLayerWidget landscapeQuickShotLayerWidget, Bitmap bitmap, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeQuickShotLayerWidget;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LandscapeRestoreTetris landscapeRestoreTetris, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscapeRestoreTetris;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ToolbarPredictorTempAreaBehavior toolbarPredictorTempAreaBehavior, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolbarPredictorTempAreaBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(MultiCameraServiceWidget multiCameraServiceWidget, IconBubbleCommand iconBubbleCommand, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiCameraServiceWidget;
        this.l0 = iconBubbleCommand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(BaseLiveMessage baseLiveMessage, LifecycleOwner lifecycleOwner, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseLiveMessage;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(MicRoomAnchorTimeControlWidget micRoomAnchorTimeControlWidget, C2476909gS c2476909gS, int i) {
        super(1);
        this.$t = i;
        this.l1 = micRoomAnchorTimeControlWidget;
        this.l0 = c2476909gS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = micRoomAudienceTimeControlWidget;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(FansGroupDialog fansGroupDialog, FansGroupDialog fansGroupDialog2, Set<String> set) {
        super(1);
        this.$t = set;
        this.l1 = fansGroupDialog;
        this.l0 = fansGroupDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(TouchEventFrameLayout touchEventFrameLayout, PortraitHorizontalLinkedCameraTetris portraitHorizontalLinkedCameraTetris, int i) {
        super(1);
        this.$t = i;
        this.l0 = touchEventFrameLayout;
        this.l1 = portraitHorizontalLinkedCameraTetris;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ToolbarTicketSaleBehavior toolbarTicketSaleBehavior, Drawable drawable, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolbarTicketSaleBehavior;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ToolbarTicketSaleBehavior toolbarTicketSaleBehavior, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = toolbarTicketSaleBehavior;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(PaidShareTicketAbility paidShareTicketAbility, PaidShareTicketAbility paidShareTicketAbility2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = paidShareTicketAbility;
        this.l0 = paidShareTicketAbility2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(PaidReplayCameraScene paidReplayCameraScene, PaidReplayCameraScene paidReplayCameraScene2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = paidReplayCameraScene;
        this.l0 = paidReplayCameraScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(PaidReplayPrivilegeMultiCameraScene paidReplayPrivilegeMultiCameraScene, PaidReplayPrivilegeMultiCameraScene paidReplayPrivilegeMultiCameraScene2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = paidReplayPrivilegeMultiCameraScene;
        this.l0 = paidReplayPrivilegeMultiCameraScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PaidPlayerTipServiceWidget paidPlayerTipServiceWidget, C1666406Xr c1666406Xr, int i) {
        super(1);
        this.$t = i;
        this.l1 = paidPlayerTipServiceWidget;
        this.l0 = c1666406Xr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PaidReplayPlayerTipServiceWidget paidReplayPlayerTipServiceWidget, C1666406Xr c1666406Xr, int i) {
        super(1);
        this.$t = i;
        this.l1 = paidReplayPlayerTipServiceWidget;
        this.l0 = c1666406Xr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LiveThumbProcessViewHolder liveThumbProcessViewHolder, C1718006hL c1718006hL, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveThumbProcessViewHolder;
        this.l0 = c1718006hL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Portrait2ndDelegate portrait2ndDelegate, Portrait2ndDelegate portrait2ndDelegate2, Element<?> element) {
        super(1);
        this.$t = element;
        this.l1 = portrait2ndDelegate;
        this.l0 = portrait2ndDelegate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LiveComponentShowDelegate liveComponentShowDelegate, ViewProxy viewProxy, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveComponentShowDelegate;
        this.l0 = viewProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Landscape1_1Container landscape1_1Container, C1567305y8 c1567305y8, int i) {
        super(1);
        this.$t = i;
        this.l1 = landscape1_1Container;
        this.l0 = c1567305y8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(ILiveDouPlusService iLiveDouPlusService, ILiveDouPlusService iLiveDouPlusService2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = iLiveDouPlusService;
        this.l1 = iLiveDouPlusService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Room room, FollowStatusServiceWidget followStatusServiceWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = followStatusServiceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Room room, Room room2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = room;
        this.l0 = room2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ILivePreviewBusinessBridge iLivePreviewBusinessBridge, C1888507Lc c1888507Lc, int i) {
        super(1);
        this.$t = i;
        this.l0 = iLivePreviewBusinessBridge;
        this.l1 = c1888507Lc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(ToolbarMatchInterface toolbarMatchInterface, ToolbarMatchInterface toolbarMatchInterface2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = toolbarMatchInterface;
        this.l0 = toolbarMatchInterface2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(IRoomEventHub iRoomEventHub, LivePlaybackContext livePlaybackContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = iRoomEventHub;
        this.l1 = livePlaybackContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DataCenter dataCenter, C06H2 c06h2, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = c06h2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DataCenter dataCenter, RoomContext roomContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = dataCenter;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DataCenter dataCenter, ReplayAbsToolbarMoreBehavior replayAbsToolbarMoreBehavior, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = replayAbsToolbarMoreBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DataCenter dataCenter, ToolbarVideoQualityBehavior toolbarVideoQualityBehavior, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = toolbarVideoQualityBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(DataCenter dataCenter, PullStreamChangeMessage pullStreamChangeMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l1 = pullStreamChangeMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ShootWayRegisterDialog shootWayRegisterDialog, InterfaceC1650206Rl interfaceC1650206Rl, int i) {
        super(1);
        this.$t = i;
        this.l1 = shootWayRegisterDialog;
        this.l0 = interfaceC1650206Rl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Object obj, InterfaceC1673906aE interfaceC1673906aE, int i) {
        super(1);
        this.$t = i;
        this.l1 = obj;
        this.l0 = interfaceC1673906aE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(List list, List<C06VK> list2, C1627510sLS c1627510sLS) {
        super(1);
        this.$t = c1627510sLS;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(List list, List<Long> list2, PaidReplayManager paidReplayManager) {
        super(1);
        this.$t = paidReplayManager;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(List list, List<Long> list2, PaidReplayInteractAbility paidReplayInteractAbility) {
        super(1);
        this.$t = paidReplayInteractAbility;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function1 function1, Function1<? super C07C4, Unit> function12, MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel) {
        super(1);
        this.$t = morePanelDynamicControllerViewModel;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function1 function1, Function1<? super SendReplayTextEvent, Unit> function12, VSEventService vSEventService) {
        super(1);
        this.$t = vSEventService;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function1 function1, Function1<? super Map<String, ? extends Object>, Unit> function12, FollowAction followAction) {
        super(1);
        this.$t = followAction;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function2 function2, Function2<? super VSSeekBarMarkRepelStack, ? super String, Unit> function22, VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack) {
        super(1);
        this.$t = vSSeekBarMarkRepelStack;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function2 function2, Function2<? super String, ? super LiveToolbarData, Unit> function22, Room room) {
        super(1);
        this.$t = room;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(Ref.FloatRef floatRef, C1567205y7 c1567205y7, int i) {
        super(1);
        this.$t = i;
        this.l1 = floatRef;
        this.l0 = c1567205y7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Ref.ObjectRef objectRef, Ref.ObjectRef<HSImageView> objectRef2, C1936707bW c1936707bW) {
        super(1);
        this.$t = c1936707bW;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS476S0200000_3(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<io.reactivex.disposables.Disposable> r4, kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.lang.String>, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.<init>(kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function1, int):void");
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((LandscapeRestoreTetris) aLambdaS476S0200000_3.l1).LJJJJ((TextView) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((LandscapeRestoreTetris) aLambdaS476S0200000_3.l1).LJJJJ((TextView) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((MicRoomAnchorTimeControlWidget) aLambdaS476S0200000_3.l1).Jg((C2476909gS) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((AnchorStatusViewModel) aLambdaS476S0200000_3.l1).jl1((C06B8) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ReplayCastScreenToolbarBehaviorForByteCast) aLambdaS476S0200000_3.l1).LIZIZ((View) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((Function1) aLambdaS476S0200000_3.l0).invoke((MorePanelDynamicControllerViewModel) aLambdaS476S0200000_3.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((LandscapeQuickShotLayerWidget) aLambdaS476S0200000_3.l1).Ig((Bitmap) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((LandscapeQuickShotLayerWidget) aLambdaS476S0200000_3.l1).Ig((Bitmap) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        RxBus.LIZJ().LIZ((C06X9) aLambdaS476S0200000_3.l0);
        C07Z9 c07z9LJJJJIZL = ((AnchorBizPanelTetris) aLambdaS476S0200000_3.l1).LJJJJIZL();
        if (c07z9LJJJJIZL != null) {
            c07z9LJJJJIZL.LIZLLL("down");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C06U4.LIZ((Room) aLambdaS476S0200000_3.l1, true, (Map) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ToolbarPredictorTempAreaBehavior toolbarPredictorTempAreaBehavior = (ToolbarPredictorTempAreaBehavior) aLambdaS476S0200000_3.l1;
        Context context = ((View) aLambdaS476S0200000_3.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        toolbarPredictorTempAreaBehavior.LIZIZ(context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS476S0200000_3((View) aLambdaS476S0200000_3.l1, (View) aLambdaS476S0200000_3.l0, (Function0<Unit>) 106));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ToolbarMatchInterface toolbarMatchInterface = (ToolbarMatchInterface) aLambdaS476S0200000_3.l1;
            Function0 function0 = (Function0) aLambdaS476S0200000_3.l0;
            toolbarMatchInterface.setExtraDataAfterCheck(new BitmapDrawable(bitmap));
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS476S0200000_3((TouchEventFrameLayout) aLambdaS476S0200000_3.l0, (PortraitHorizontalLinkedCameraTetris) aLambdaS476S0200000_3.l1, 117));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS476S0200000_3((TouchEventFrameLayout) aLambdaS476S0200000_3.l0, (PortraitHorizontalLinkedCameraTetris) aLambdaS476S0200000_3.l1, 119));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        PadOrientation value;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII = ((C07JV) aLambdaS476S0200000_3.l0).LJII();
        if (interfaceC1162704ZyLJII != null) {
            value = interfaceC1162704ZyLJII.getValue();
        } else {
            value = null;
        }
        if (value == PadOrientation.PORTRAIT) {
            ((PortraitVerticalMultiCameraLinkRoomDialog) aLambdaS476S0200000_3.l1).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> it = (AbstractC909630Zfa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1910207Tl) aLambdaS476S0200000_3.l1).LIZLLL((PaidSceneEnum) aLambdaS476S0200000_3.l0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        View view = ((ToolbarTicketSaleBehavior) aLambdaS476S0200000_3.l1).g;
        if (view != null) {
            view.setBackground(new BitmapDrawable(((View) aLambdaS476S0200000_3.l0).getResources(), bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        View view = ((ToolbarTicketSaleBehavior) aLambdaS476S0200000_3.l1).g;
        if (view != null) {
            view.setBackground((Drawable) aLambdaS476S0200000_3.l0);
        }
        ALogger.e("ToolbarTicketSaleBehavior", "load remote img error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        DelegateWidgetLoadTaskScheduler it = (DelegateWidgetLoadTaskScheduler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C06H9 c06h9 = (C06H9) aLambdaS476S0200000_3.l0;
        final AudienceRoomNavigatorTetris audienceRoomNavigatorTetris = (AudienceRoomNavigatorTetris) aLambdaS476S0200000_3.l1;
        it.scheduleP0WidgetLoadTask(c06h9, new IWidgetVisibilityControl() { // from class: X.06HE
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                ImageView imageView = audienceRoomNavigatorTetris.r;
                if (imageView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                ImageView imageView = audienceRoomNavigatorTetris.r;
                if (imageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(imageView);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ScreenShotShareDialog) aLambdaS476S0200000_3.l1).getMultiSearchAnimController((View) aLambdaS476S0200000_3.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ArrayList) ((Portrait2ndDelegate) aLambdaS476S0200000_3.l1).r).add(((Element) aLambdaS476S0200000_3.l0).LJII());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        LiveComponentShowDelegate liveComponentShowDelegate = (LiveComponentShowDelegate) aLambdaS476S0200000_3.l1;
        ViewProxy viewProxy = (ViewProxy) aLambdaS476S0200000_3.l0;
        liveComponentShowDelegate.getClass();
        LiveComponentShowDelegate.LIZLLL(viewProxy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ShootWayRegisterDialog) aLambdaS476S0200000_3.l1).dismiss();
        ((InterfaceC1650206Rl) aLambdaS476S0200000_3.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Throwable th = (Throwable) obj;
        if (((UserInfoDataSource) aLambdaS476S0200000_3.l1).a.isViewValid()) {
            ExceptionUtils.handleException((Context) aLambdaS476S0200000_3.l0, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ViewModel it = (ViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS476S0200000_3.l1;
        T tInvoke = 0;
        tInvoke = 0;
        if ((it instanceof C07VR) && it != null) {
            tInvoke = ((Function1) aLambdaS476S0200000_3.l0).invoke(it);
        }
        objectRef.element = tInvoke;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        List<C07HE> list = (List) obj;
        PadAndPcPlayDeviceListDialog padAndPcPlayDeviceListDialog = (PadAndPcPlayDeviceListDialog) aLambdaS476S0200000_3.l1;
        C07HB c07hb = (C07HB) aLambdaS476S0200000_3.l0;
        Intrinsics.checkNotNull(list);
        padAndPcPlayDeviceListDialog.handleListChange(c07hb, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Boolean bool = (Boolean) obj;
        CastFeedBackBehavior castFeedBackBehavior = (CastFeedBackBehavior) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(bool);
        castFeedBackBehavior.LIZ(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Boolean bool = (Boolean) obj;
        CastRefreshBehavior castRefreshBehavior = (CastRefreshBehavior) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(bool);
        castRefreshBehavior.LIZ(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) aLambdaS476S0200000_3.l0;
        if (iLiveDouPlusService != null) {
            iLiveDouPlusService.logEvent(true, "live_ad", "effective_play", (Map) aLambdaS476S0200000_3.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) aLambdaS476S0200000_3.l0;
        if (iLiveDouPlusService != null) {
            Map<String, String> map = (Map) aLambdaS476S0200000_3.l1;
            map.put("refer", "live_automatic");
            iLiveDouPlusService.logEvent(true, "live_ad", "click", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ReplayPlayerBackgroundWidget) aLambdaS476S0200000_3.l1).Jg(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        DelegateWidgetLoadTaskScheduler it = (DelegateWidgetLoadTaskScheduler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1635206Lr c1635206Lr = (C1635206Lr) aLambdaS476S0200000_3.l0;
        final RoomCloseWidget roomCloseWidget = (RoomCloseWidget) aLambdaS476S0200000_3.l1;
        it.scheduleP0WidgetLoadTask(c1635206Lr, new IWidgetVisibilityControl() { // from class: X.06KM
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                ViewGroup viewGroupLJJJJI = roomCloseWidget.LJJJJI();
                if (viewGroupLJJJJI != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroupLJJJJI);
                }
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                ViewGroup viewGroupLJJJJI = roomCloseWidget.LJJJJI();
                if (viewGroupLJJJJI != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroupLJJJJI);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ReplayPlayerBackgroundWidget) aLambdaS476S0200000_3.l1).Jg(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        C06N3 c06n3 = (C06N3) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (c06n3 != null) {
            ((PlayerRecResolutionTips) aLambdaS476S0200000_3.l1).LIZ((Context) aLambdaS476S0200000_3.l0, c06n3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((GestureWidget) aLambdaS476S0200000_3.l1).Xh((MotionEvent) aLambdaS476S0200000_3.l0);
        ((GestureWidget) aLambdaS476S0200000_3.l1).f6357t = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        ALogger.d("enterRoomInPlayback", "subscribe mRoom setted ");
        Intrinsics.checkNotNull(abstractC1443570nYm);
        C06HF.LJ((RoomContext) aLambdaS476S0200000_3.l0, (IRoom) C1579790r6U.LIZIZ(abstractC1443570nYm), (DataCenter) aLambdaS476S0200000_3.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C06LS it = (C06LS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJ((Element) aLambdaS476S0200000_3.l1, (InterfaceC1625206Hv) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((View) aLambdaS476S0200000_3.l0).setBackgroundDrawable(new BitmapDrawable(((AbsAudienceToolbarButtonMoreDialog) aLambdaS476S0200000_3.l1).getContext().getResources(), (Bitmap) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        View view = (View) aLambdaS476S0200000_3.l0;
        if (view != null) {
            view.setBackgroundDrawable(new BitmapDrawable(((AnchorToolbarButtonMoreDialog) aLambdaS476S0200000_3.l1).getContext().getResources(), bitmap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C06LS it = (C06LS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ComponentCenter) aLambdaS476S0200000_3.l1).getClass();
        it.LJIIIIZZ((LayerDescriptorList) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((ILivePreviewBusinessBridge) aLambdaS476S0200000_3.l0).sendLogger("livesdk_toolbar_icon_show", new ALambdaS916S0100000_32((C1888507Lc) aLambdaS476S0200000_3.l1, 206));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C1722006hz c1722006hz = (C1722006hz) obj;
        ToolbarBlockBehavior toolbarBlockBehavior = (ToolbarBlockBehavior) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(c1722006hz);
        toolbarBlockBehavior.onEvent(c1722006hz, (View) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        MotionEvent it = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(super/*X.1H19*/.handleOnTouchEvent((MotionEvent) aLambdaS476S0200000_3.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AdaptDelayLayerController) aLambdaS476S0200000_3.l1).LJI((Runnable) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        final VSMultiCameraLayerController vSMultiCameraLayerController = (VSMultiCameraLayerController) aLambdaS476S0200000_3.l1;
        final Runnable runnable = (Runnable) aLambdaS476S0200000_3.l0;
        vSMultiCameraLayerController.LJI(new Runnable() { // from class: X.06F7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (vSMultiCameraLayerController.LIZIZ.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    runnable.run();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C06LS it = (C06LS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIIZ((Element) aLambdaS476S0200000_3.l1, (InterfaceC1625206Hv) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Function2 function2 = (Function2) aLambdaS476S0200000_3.l0;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack = (VSSeekBarMarkRepelStack) aLambdaS476S0200000_3.l1;
        function2.invoke(vSSeekBarMarkRepelStack, vSSeekBarMarkRepelStack.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) aLambdaS476S0200000_3.l0;
        if (bitmap != null) {
            ((C1958807f5) aLambdaS476S0200000_3.l1).Ig(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) aLambdaS476S0200000_3.l0;
        if (bitmap != null) {
            ((C1958807f5) aLambdaS476S0200000_3.l1).Ig(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C06O9 viewInterface = ((DraggableComponentPresenter) aLambdaS476S0200000_3.l1).getViewInterface();
        InfoBoxMessage draggableData = (InfoBoxMessage) ((IMessage) aLambdaS476S0200000_3.l0);
        Intrinsics.checkNotNullParameter(draggableData, "draggableData");
        viewInterface.Z8(new C06OA(1L, draggableData));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && c12m5.LIZJ != 0) {
            C2516809mt c2516809mt = (C2516809mt) c12m5.LIZJ;
            Intrinsics.checkNotNull(c2516809mt);
            if (c2516809mt.LIZ) {
                Context context = (Context) aLambdaS476S0200000_3.l0;
                DataCenter dataCenter = ((ToolbarPredictorTempAreaBehavior) aLambdaS476S0200000_3.l1).a;
                C07M8.LIZLLL(context, dataCenter, C07M8.LIZJ(dataCenter, false, false, false, true, false), "more", "more");
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11ab4e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS476S0200000_3.l1));
        play.setDuration(0L);
        play.setOnEnd((Function0) aLambdaS476S0200000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        MultiCameraServiceWidget multiCameraServiceWidget = (MultiCameraServiceWidget) aLambdaS476S0200000_3.l1;
        IconBubbleCommand iconBubbleCommand = (IconBubbleCommand) aLambdaS476S0200000_3.l0;
        multiCameraServiceWidget.getClass();
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MULTI_CAMERA, iconBubbleCommand);
        ((C289860BHp) ((MultiCameraServiceWidget) aLambdaS476S0200000_3.l1).i.getValue()).LIZIZ(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ALogger.d(MicRoomAudienceTimeControlWidget.f, "mic room: trick count down.");
        C1687506cQ c1687506cQLIZ = C1687606cR.LIZ(((MicRoomAudienceTimeControlWidget) aLambdaS476S0200000_3.l1).dataCenter);
        Room nextRoom = (Room) aLambdaS476S0200000_3.l0;
        Intrinsics.checkNotNullParameter(nextRoom, "nextRoom");
        c1687506cQLIZ.c.LIZJ(nextRoom);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        AdminRecordMessage adminRecordMessage = (AdminRecordMessage) ((BaseLiveMessage) aLambdaS476S0200000_3.l1);
        if (adminRecordMessage != null) {
            adminRecordMessage.videoUrl = ((AdminRecordApiService.PreviewDraftInfo) c941030aUE.data).getPlayUrl();
        }
        AdminRecordManager adminRecordManager = AdminRecordManager.LIZ;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS476S0200000_3.l0;
        adminRecordManager.getClass();
        AdminRecordManager.LJIIJJI(lifecycleOwner);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Animatable animatable;
        DraweeController controller = ((DraweeView) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element).getController();
        if (controller != null && controller.getAnimatable() != null) {
            DraweeController controller2 = ((DraweeView) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element).getController();
            if (controller2 != null && (animatable = controller2.getAnimatable()) != null) {
                animatable.start();
            }
        } else {
            Disposable disposable = ((C1936707bW) aLambdaS476S0200000_3.l1).e;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((TouchEventFrameLayout) aLambdaS476S0200000_3.l0, 874));
        together.setOnStart(new ALambdaS834S0100000_3((PortraitHorizontalLinkedCameraTetris) aLambdaS476S0200000_3.l1, 382));
        together.setOnEnd(new ALambdaS834S0100000_3((PortraitHorizontalLinkedCameraTetris) aLambdaS476S0200000_3.l1, 383));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((TouchEventFrameLayout) aLambdaS476S0200000_3.l0, 877));
        together.setOnStart(new ALambdaS834S0100000_3((PortraitHorizontalLinkedCameraTetris) aLambdaS476S0200000_3.l1, 385));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("subscribe_room", true);
        InterfaceC1913307Uq interfaceC1913307Uq = (InterfaceC1913307Uq) C07NN.LIZIZ(((SubscribeRoomScene) aLambdaS476S0200000_3.l1).a).Kg(InterfaceC1913307Uq.class);
        if (interfaceC1913307Uq != null) {
            interfaceC1913307Uq.LLJJ((Bundle) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        InterfaceC1910607Tp interfaceC1910607Tp = (InterfaceC1910607Tp) ((PaidReplayCameraScene) aLambdaS476S0200000_3.l1).getAbility(InterfaceC1910607Tp.class);
        if (interfaceC1910607Tp != null) {
            interfaceC1910607Tp.rk0((Map) aLambdaS476S0200000_3.l0, "live_machine_try_buyticket_bar", true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        InterfaceC1910607Tp interfaceC1910607Tp = (InterfaceC1910607Tp) ((PaidReplayPrivilegeMultiCameraScene) aLambdaS476S0200000_3.l1).getAbility(InterfaceC1910607Tp.class);
        if (interfaceC1910607Tp != null) {
            interfaceC1910607Tp.rk0((Map) aLambdaS476S0200000_3.l0, "live_machine_try_buyticket_bar", true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(AFLambdaS355S0000000_3.get$arr$(553));
        ((C1567305y8) aLambdaS476S0200000_3.l0).getElementList();
        ElementType elementType = ElementType.LIZLLL;
        constraint.LJI(elementType, AFLambdaS355S0000000_3.get$arr$(554));
        constraint.LJIIL(elementType, new ALambdaS887S0100000_3((Ref.FloatRef) aLambdaS476S0200000_3.l1, 969));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS476S0200000_3.l0;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            try {
                DoubleBallLoadingDialog doubleBallLoadingDialog = (DoubleBallLoadingDialog) ((Ref.ObjectRef) aLambdaS476S0200000_3.l1).element;
                if (doubleBallLoadingDialog != null) {
                    doubleBallLoadingDialog.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.se.AdsPaymentUIUtilsService$loadAdChargeAd$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((View) aLambdaS476S0200000_3.l1, 133));
        together.play(new ALambdaS887S0100000_3((View) aLambdaS476S0200000_3.l0, 134));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((View) aLambdaS476S0200000_3.l1, 135));
        together.play(new ALambdaS887S0100000_3((View) aLambdaS476S0200000_3.l0, 136));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        IMiddlewareBroadcastService iMiddlewareBroadcastService;
        if (((AnchorStatusPanelTetris) aLambdaS476S0200000_3.l1).I.get() && (iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && !iMiddlewareBroadcastService.isPlayingGame()) {
            RxBus.LIZJ().LIZ((C06X9) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        User user;
        IBaseUser iBaseUser = (IBaseUser) obj;
        ((C07AJ) aLambdaS476S0200000_3.l0).LIZIZ(DataType.RequestSuccess, Boolean.TRUE);
        if ((iBaseUser instanceof User) && (user = (User) iBaseUser) != null) {
            ((UserContext) aLambdaS476S0200000_3.l1).al1(user, UpdateUserReason.BIZ_UPDATE_USER, (C07AJ) aLambdaS476S0200000_3.l0, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        User user;
        C1430760nE7 response = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((C07AJ) aLambdaS476S0200000_3.l0).LIZIZ(DataType.RequestSuccess, Boolean.TRUE);
        T t2 = response.data;
        if ((t2 instanceof User) && (user = (User) t2) != null) {
            ((UserContext) aLambdaS476S0200000_3.l1).al1(user, UpdateUserReason.REV_UPDATE, (C07AJ) aLambdaS476S0200000_3.l0, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        if (!ClearScreenHelper.LJI((RoomContext) aLambdaS476S0200000_3.l0, ((GameCastScreenEntryWidgetForByteCast) aLambdaS476S0200000_3.l1).dataCenter) && (roomContext = (RoomContext) aLambdaS476S0200000_3.l0) != null && (interfaceC1162204ZtNn1 = roomContext.Nn1()) != null) {
            interfaceC1162204ZtNn1.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        if (!ClearScreenHelper.LJI((RoomContext) aLambdaS476S0200000_3.l0, ((MultiDeviceEntryWidget) aLambdaS476S0200000_3.l1).dataCenter) && (roomContext = (RoomContext) aLambdaS476S0200000_3.l0) != null && (interfaceC1162204ZtNn1 = roomContext.Nn1()) != null) {
            interfaceC1162204ZtNn1.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(((VSRoomPlayTipsWidget) aLambdaS476S0200000_3.l1).dataCenter);
        if (interfaceC1665506XiProvideVSPlayerTipService != null) {
            interfaceC1665506XiProvideVSPlayerTipService.hidePlayerTip((String) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        IRoomEventHub iRoomEventHub;
        MutableLiveData<Boolean> stopped;
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual((Boolean) obj, bool) && (iRoomEventHub = (IRoomEventHub) aLambdaS476S0200000_3.l0) != null && (stopped = iRoomEventHub.getStopped()) != null && Intrinsics.areEqual(stopped.getValue(), bool)) {
            IVisibilityControlService iVisibilityControlServiceZk1 = ((LivePlaybackContext) aLambdaS476S0200000_3.l1).Zk1();
            if (iVisibilityControlServiceZk1 != null) {
                iVisibilityControlServiceZk1.startPlayBackTimer();
            }
        } else {
            IVisibilityControlService iVisibilityControlServiceZk12 = ((LivePlaybackContext) aLambdaS476S0200000_3.l1).Zk1();
            if (iVisibilityControlServiceZk12 != null) {
                iVisibilityControlServiceZk12.pausePlayBackTimer();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Boolean bool = (Boolean) obj;
        ((ForceInterceptConstraintLayout) aLambdaS476S0200000_3.l0).setIntercept(!bool.booleanValue());
        if (bool.booleanValue()) {
            ((VsPlayerProgressBarWidget) aLambdaS476S0200000_3.l1).xh().invalidate();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        IImageModel avatarThumb;
        IBaseUser owner;
        Bitmap bitmap = (Bitmap) obj;
        ReplayBackgroundWidget replayBackgroundWidget = (ReplayBackgroundWidget) aLambdaS476S0200000_3.l1;
        HSImageView hSImageView = (HSImageView) aLambdaS476S0200000_3.l0;
        Intrinsics.checkNotNull(hSImageView);
        Intrinsics.checkNotNull(bitmap);
        Episode episode = ((ReplayBackgroundWidget) aLambdaS476S0200000_3.l1).b;
        if (episode != null && (owner = episode.getOwner()) != null) {
            avatarThumb = owner.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        replayBackgroundWidget.Kg(hSImageView, bitmap, avatarThumb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1735506kA mItemSelectedListener = ((ReplayResolutionActionSheetAdapter) aLambdaS476S0200000_3.l1).b.getMItemSelectedListener();
        if (mItemSelectedListener != null) {
            mItemSelectedListener.LIZ((C1734306jy) aLambdaS476S0200000_3.l0);
        }
        ((ReplayResolutionActionSheetAdapter) aLambdaS476S0200000_3.l1).b.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        C070F c070f = (C070F) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(th);
        Context context = (Context) aLambdaS476S0200000_3.l0;
        c070f.getClass();
        if (context != null) {
            if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null && (prompt = apiServerException.getPrompt()) != null) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, prompt, 0, true, false, 16, (Object) null);
            } else {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, R.string.__res_0x7f11ade7, 0, true, false, 16, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        if (((Boolean) obj).booleanValue() && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ((DataCenter) aLambdaS476S0200000_3.l0)) != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener((ReplayAbsToolbarMoreBehavior) aLambdaS476S0200000_3.l1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        if (C1704906fE.LJ().provideVSPlayerTipService(((ReplayResolutionServiceWidget) aLambdaS476S0200000_3.l1).dataCenter) != null) {
            ((ReplayResolutionServiceWidget) aLambdaS476S0200000_3.l1).uh((VideoResolutionItem) aLambdaS476S0200000_3.l0, 3, 0L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Pair pair = (Pair) obj;
        if (pair.getFirst() == PaidSceneEnum.PAID_ROOM || pair.getFirst() == PaidSceneEnum.PAID_CAMERA || pair.getFirst() == PaidSceneEnum.PAID_PRIVILEGE_CAMERA) {
            ((LiveRoomMetrics) aLambdaS476S0200000_3.l1).onPaidStateChange((PaidSceneState) pair.getSecond(), (IRoom) aLambdaS476S0200000_3.l0, (PaidSceneEnum) pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        LiveZygoteEventHub liveZygoteEventHub;
        MutableLiveData<Integer> mutableLiveData;
        AbstractC904960ZVj abstractC904960ZVj = (AbstractC904960ZVj) aLambdaS476S0200000_3.l1;
        if (abstractC904960ZVj != null && (liveZygoteEventHub = abstractC904960ZVj.LJ) != null && (mutableLiveData = liveZygoteEventHub.LJJII) != null) {
            mutableLiveData.setValue(2);
        }
        CompositeDisposable compositeDisposable = (CompositeDisposable) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = (LiveRoomAdminManageListPresenter) aLambdaS476S0200000_3.l1;
        liveRoomAdminManageListPresenter.LJIIIZ.a++;
        ((C1881607Il) aLambdaS476S0200000_3.l0).LJII = true;
        liveRoomAdminManageListPresenter.LJI();
        ((LiveRoomAdminManageListPresenter) aLambdaS476S0200000_3.l1).LJII = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C06H2 c06h2;
        FrameLayout frameLayout;
        if (C07NN.LIZLLL((DataCenter) aLambdaS476S0200000_3.l0).Dg(PaidSceneEnum.PAID_ROOM, null) && (frameLayout = (c06h2 = (C06H2) aLambdaS476S0200000_3.l1).q) != null) {
            c06h2.LJJJJ(frameLayout, PlayerViewControl.KEY.InteractiveWidget);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(AFLambdaS355S0000000_3.get$arr$(30));
        ElementType elementType = ElementType.LIZLLL;
        constraint.LJIIL(elementType, new ALambdaS887S0100000_3((Ref.FloatRef) aLambdaS476S0200000_3.l1, 57));
        constraint.LJIIIZ(elementType, new ALambdaS887S0100000_3((C1567205y7) aLambdaS476S0200000_3.l0, 58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        PortraitRightBottomBannerTetris portraitRightBottomBannerTetris;
        FrameLayout frameLayout;
        PortraitRightBottomBannerTetris portraitRightBottomBannerTetris2 = (PortraitRightBottomBannerTetris) aLambdaS476S0200000_3.l1;
        FrameLayout frameLayout2 = portraitRightBottomBannerTetris2.f6334t;
        if (frameLayout2 != null) {
            portraitRightBottomBannerTetris2.LJJJJLI(frameLayout2, PlayerViewControl.KEY.RightBottomBanner);
        }
        if (C07NN.LIZLLL((DataCenter) aLambdaS476S0200000_3.l0).Dg(PaidSceneEnum.ALL, null) && (frameLayout = (portraitRightBottomBannerTetris = (PortraitRightBottomBannerTetris) aLambdaS476S0200000_3.l1).D) != null) {
            portraitRightBottomBannerTetris.LJJJJLI(frameLayout, PlayerViewControl.KEY.InteractiveWidget);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Boolean bool = (Boolean) obj;
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        if (!LiveByteCastUIHelper.LJIIJJI((DataCenter) aLambdaS476S0200000_3.l0)) {
            View view = null;
            if (bool.booleanValue()) {
                View view2 = ((ToolbarVideoQualityBehavior) aLambdaS476S0200000_3.l1).e;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("view");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
            } else {
                View view3 = ((ToolbarVideoQualityBehavior) aLambdaS476S0200000_3.l1).e;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("view");
                } else {
                    view = view3;
                }
                view.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C1873007Fd castScreen = (C1873007Fd) obj;
        Intrinsics.checkNotNullParameter(castScreen, "castScreen");
        if (castScreen.LIZIZ() && (aLambdaS476S0200000_3.l1 instanceof C078W)) {
            ALogger.e("liveRefinedDegrade", "auth castScreen update to hide castscreentoolbar");
            ((InterfaceC1673906aE) aLambdaS476S0200000_3.l0).LJFF((C078W) aLambdaS476S0200000_3.l1, ToolbarButton.GAME_CAST_SCREEN);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Unit aLong = (Unit) obj;
        Intrinsics.checkNotNullParameter(aLong, "aLong");
        ALogger.d("timerTag", "AbsInteractionFragment.java # onSingleTapConfirmed # timer done, execute cast invisible");
        if (((GestureWidget) aLambdaS476S0200000_3.l1).dataContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1 = ((RoomContext) aLambdaS476S0200000_3.l0).Nn1();
            Boolean bool = Boolean.FALSE;
            interfaceC1162204ZtNn1.setValue(bool);
            if (((GestureWidget) aLambdaS476S0200000_3.l1).Hh()) {
                ((RoomContext) aLambdaS476S0200000_3.l0).Rn1().setValue(bool);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Unit aLong = (Unit) obj;
        Intrinsics.checkNotNullParameter(aLong, "aLong");
        ALogger.d("timerTag", "AbsInteractionFragment.java # onSingleTapConfirmed # timer done, execute cast invisible");
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1 = ((RoomContext) aLambdaS476S0200000_3.l0).Nn1();
        Boolean bool = Boolean.FALSE;
        interfaceC1162204ZtNn1.setValue(bool);
        if (((GestureWidget) aLambdaS476S0200000_3.l1).Hh()) {
            ((RoomContext) aLambdaS476S0200000_3.l0).Rn1().setValue(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            C07BH c07bh = (C07BH) aLambdaS476S0200000_3.l0;
            if (c07bh != null) {
                c07bh.LIZIZ(SkinLoadResultType.SUCCESS, "");
            }
            ((View) aLambdaS476S0200000_3.l1).setBackground(new BitmapDrawable(bitmap));
        } else {
            C07BH c07bh2 = (C07BH) aLambdaS476S0200000_3.l0;
            if (c07bh2 != null) {
                c07bh2.LIZIZ(SkinLoadResultType.ERROR, "bitmap is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            VrUtils.LIZIZ(true, (List) aLambdaS476S0200000_3.l1, (C1627510sLS) aLambdaS476S0200000_3.l0);
        } else {
            VrUtils.LIZIZ(false, (List) aLambdaS476S0200000_3.l1, (C1627510sLS) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((C078M) aLambdaS476S0200000_3.l0).isShowing()) {
            if (zBooleanValue) {
                ALogger.i("MorePanelDynamic", "update");
                ((C078M) aLambdaS476S0200000_3.l0).LIZ();
            } else {
                ALogger.i("MorePanelDynamic", "not change");
            }
        } else {
            ALogger.i("MorePanelDynamic", "open after req");
            ((SingleSubject) aLambdaS476S0200000_3.l1).onSuccess(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((C078M) aLambdaS476S0200000_3.l0).isShowing()) {
            ALogger.i("MorePanelDynamic", "open local panel when req error");
            ((SingleSubject) aLambdaS476S0200000_3.l1).onSuccess(Boolean.TRUE);
        }
        ((C078M) aLambdaS476S0200000_3.l0).onFailed(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Double Check Toolbar Data Error: ");
        sb.append((Throwable) obj);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        ((Function2) aLambdaS476S0200000_3.l0).invoke("Double Check Error", ((Room) aLambdaS476S0200000_3.l1).toolbarData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1940607c9.LIZ(String.valueOf(((C1888507Lc) aLambdaS476S0200000_3.l0).LIZ), ((BottomToolbarHandler) aLambdaS476S0200000_3.l1).d, ((C1888507Lc) aLambdaS476S0200000_3.l0).LJIIJJI.LIZIZ, reason, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1940607c9.LIZ(String.valueOf(((C1888507Lc) aLambdaS476S0200000_3.l0).LIZ), (DataCenter) aLambdaS476S0200000_3.l1, ((C1888507Lc) aLambdaS476S0200000_3.l0).LJIIJJI.LIZIZ, reason, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.ALambdaS476S0200000_3 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget r0 = (com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget) r0
            android.view.View r3 = r0.contentView
            boolean r0 = r5.booleanValue()
            if (r0 != 0) goto L2e
            java.lang.Object r0 = r4.l0
            X.06YB r0 = (X.C06YB) r0
            r2 = 0
            if (r0 == 0) goto L2e
            X.04Zt r0 = r0.bl1()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L2e
        L28:
            r3.setVisibility(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            r2 = 8
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$89(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String str;
        Object objCreateFailure;
        List list = (List) obj;
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("if_eqry_bag_success", "success");
        if (list.isEmpty()) {
            str = "no";
        } else {
            str = "yes";
        }
        pairArr[1] = TuplesKt.to("if_have_bag", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            try {
                objCreateFailure = C1753206n1.LIZ(list);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$getInstallParams$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = "";
            }
            mapMutableMapOf.put("have_bag_name", objCreateFailure);
        }
        ((Function1) aLambdaS476S0200000_3.l1).invoke(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        int iIntValue;
        if (((Boolean) obj).booleanValue()) {
            Pair[] pairArr = new Pair[3];
            ItemType itemType = ItemType.UNFOLLOW;
            pairArr[0] = TuplesKt.to(MiPushMessage.KEY_TITLE, itemType.getDesc());
            pairArr[1] = TuplesKt.to("option_action", new ALambdaS887S0100000_3((FollowAction) aLambdaS476S0200000_3.l1, 755));
            Integer imgRes = itemType.getImgRes();
            if (imgRes != null) {
                iIntValue = imgRes.intValue();
            } else {
                iIntValue = R.drawable.__res_0x7f087235;
            }
            pairArr[2] = TuplesKt.to("icon", C1621630sBy.LJIIJJI(iIntValue));
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            Function1 function1 = (Function1) aLambdaS476S0200000_3.l0;
            if (function1 != null) {
                function1.invoke(mapHashMapOf);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$109(kotlin.jvm.internal.ALambdaS476S0200000_3 r5, java.lang.Object r6) {
        /*
            X.0aUE r6 = (X.C941030aUE) r6
            T r0 = r6.data
            X.07cc r0 = (X.C1943507cc) r0
            r4 = 0
            if (r0 == 0) goto L4a
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L4a
        L10:
            r3 = 0
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r5.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            T r0 = r6.data
            X.07cc r0 = (X.C1943507cc) r0
            if (r0 == 0) goto L21
            java.lang.String r3 = r0.LIZ()
        L21:
            r1.invoke(r3)
            java.lang.String r0 = "发布成功"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            java.lang.Object r2 = r5.l0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = "发布失败"
            r2.invoke(r1, r0)
            com.bytedance.android.live.network.response.RequestError r0 = r6.error
            if (r0 == 0) goto L3f
            java.lang.String r3 = r0.prompts
        L3f:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r3)
            java.lang.String r1 = "send comment failed, status code = 200, success = false}"
            java.lang.String r0 = "VSMsgBoard"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            goto L29
        L4a:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$109(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String str;
        Long l = (Long) obj;
        ArrayList<C1926407Zr> arrayList = ((SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1).b;
        if (arrayList != null && !arrayList.isEmpty()) {
            ((SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1).setCurrentIndex(((int) l.longValue()) % ((SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1).b.size());
            SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = (SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1;
            C1926407Zr c1926407Zr = simpleIndicatorTextSwitcher2.b.get(simpleIndicatorTextSwitcher2.getCurrentIndex());
            if (c1926407Zr == null || (str = c1926407Zr.LIZ) == null) {
                str = "";
            }
            simpleIndicatorTextSwitcher2.setText(str);
            UtilityKotlinExtentionsKt.LJIL((SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1);
            ((Function1) aLambdaS476S0200000_3.l0).invoke(Integer.valueOf(((SimpleIndicatorTextSwitcher2) aLambdaS476S0200000_3.l1).getCurrentIndex()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String id = (String) obj;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!TextUtils.isEmpty(((FansGroupDialog) aLambdaS476S0200000_3.l1).shareText) && !TextUtils.isEmpty(id) && ((Set) aLambdaS476S0200000_3.l0).contains(id)) {
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            c1873907Fm.LJI = id;
            String str = ((FansGroupDialog) aLambdaS476S0200000_3.l1).shareText;
            if (str == null) {
                str = "";
            }
            c1873907Fm.LJII = str;
            iLiveShareService.share(c1873907Fm.LIZ(), "FansGroupDialog", LiveShareType.SHARE_TEXT2FANSGROUP, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Disposable disposable;
        TextView textView;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ImageView imageView = ((C06V1) aLambdaS476S0200000_3.l1).b;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            Disposable disposable2 = ((C06V1) aLambdaS476S0200000_3.l1).f;
            if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = ((C06V1) aLambdaS476S0200000_3.l1).f) != null) {
                disposable.dispose();
            }
            C06V1 c06v1 = (C06V1) aLambdaS476S0200000_3.l1;
            C06V3 c06v3 = (C06V3) aLambdaS476S0200000_3.l0;
            c06v1.getClass();
            if (c06v3.LIZ && (textView = c06v1.c) != null) {
                TimonTransmit.android_view_View_post(textView, new C06V4(c06v1, c06v3));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Long l = (Long) C1579790r6U.LIZIZ(abstractC1443570nYm);
        long showTabId = ((C07L2) aLambdaS476S0200000_3.l0).LIZIZ.getShowTabId();
        if (l != null && l.longValue() == showTabId && ((MultiTabBubbleWidget) aLambdaS476S0200000_3.l1).contentView.getVisibility() == 0) {
            LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C07L2) aLambdaS476S0200000_3.l0).LIZIZ.getBubbleId());
            sb.append(" hide bubble because it has been clicked");
            sb.append(C1579790r6U.LIZIZ(abstractC1443570nYm));
            MultiTabBubbleManager.LIZIZ(StringBuilderCache.release(sb));
            ((MultiTabBubbleWidget) aLambdaS476S0200000_3.l1).Ig("tab_show");
            MultiTabBubbleWidget multiTabBubbleWidget = (MultiTabBubbleWidget) aLambdaS476S0200000_3.l1;
            C07L1 c07l1 = multiTabBubbleWidget.b;
            if (c07l1 != null) {
                QmiHandler.removeCallbacks2(multiTabBubbleWidget.a, c07l1);
            }
            multiTabBubbleWidget.b = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Long l = (Long) C1579790r6U.LIZIZ(abstractC1443570nYm);
        long showTabId = ((C07L2) aLambdaS476S0200000_3.l0).LIZIZ.getShowTabId();
        if (l != null && l.longValue() == showTabId && ((MultiTabBubbleWidget) aLambdaS476S0200000_3.l1).contentView.getVisibility() == 0) {
            LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C07L2) aLambdaS476S0200000_3.l0).LIZIZ.getBubbleId());
            sb.append(" hide bubble because it has been clicked");
            sb.append(C1579790r6U.LIZIZ(abstractC1443570nYm));
            MultiTabBubbleManager.LIZIZ(StringBuilderCache.release(sb));
            ((MultiTabBubbleWidget) aLambdaS476S0200000_3.l1).Ig("tab_show");
            MultiTabBubbleWidget multiTabBubbleWidget = (MultiTabBubbleWidget) aLambdaS476S0200000_3.l1;
            C07L1 c07l1 = multiTabBubbleWidget.b;
            if (c07l1 != null) {
                QmiHandler.removeCallbacks2(multiTabBubbleWidget.a, c07l1);
            }
            multiTabBubbleWidget.b = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String string;
        Disposable disposable;
        TextView textView;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download icon error, ImageMode: ");
        ImageModel imageModel = ((C06V3) aLambdaS476S0200000_3.l0).LIZIZ;
        String string2 = null;
        if (imageModel != null) {
            string = imageModel.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", error: ");
        if (th != null) {
            string2 = th.toString();
        }
        sb.append(string2);
        ALogger.e("OfficialInspectorWidget", StringBuilderCache.release(sb));
        ImageView imageView = ((C06V1) aLambdaS476S0200000_3.l1).b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        Disposable disposable2 = ((C06V1) aLambdaS476S0200000_3.l1).f;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = ((C06V1) aLambdaS476S0200000_3.l1).f) != null) {
            disposable.dispose();
        }
        C06V1 c06v1 = (C06V1) aLambdaS476S0200000_3.l1;
        C06V3 c06v3 = (C06V3) aLambdaS476S0200000_3.l0;
        c06v1.getClass();
        if (c06v3.LIZ && (textView = c06v1.c) != null) {
            TimonTransmit.android_view_View_post(textView, new C06V4(c06v1, c06v3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_room", true);
        Room roomLJJJJLI = ((PaidCameraScene) aLambdaS476S0200000_3.l1).LJJJJLI();
        if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1 && ((PaidCameraScene) aLambdaS476S0200000_3.l1).d.fl1().getValue().booleanValue()) {
            ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_share_stream_url_invalid", true);
        }
        InterfaceC1913307Uq interfaceC1913307Uq = (InterfaceC1913307Uq) C07NN.LIZIZ(((PaidCameraScene) aLambdaS476S0200000_3.l1).a).Kg(InterfaceC1913307Uq.class);
        if (interfaceC1913307Uq != null) {
            interfaceC1913307Uq.LLJJ((Bundle) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_room", true);
        Room roomLJJJJLI = ((PaidRoomScene) aLambdaS476S0200000_3.l1).LJJJJLI();
        if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1 && ((PaidRoomScene) aLambdaS476S0200000_3.l1).d.fl1().getValue().booleanValue()) {
            ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_share_stream_url_invalid", true);
        }
        InterfaceC1913307Uq interfaceC1913307Uq = (InterfaceC1913307Uq) C07NN.LIZIZ(((PaidRoomScene) aLambdaS476S0200000_3.l1).a).Kg(InterfaceC1913307Uq.class);
        if (interfaceC1913307Uq != null) {
            interfaceC1913307Uq.LLJJ((Bundle) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        Bundle it = (Bundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_room", true);
        Room roomLJJJJLI = ((PrivilegeMultiCameraScene) aLambdaS476S0200000_3.l1).LJJJJLI();
        if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1 && ((PrivilegeMultiCameraScene) aLambdaS476S0200000_3.l1).d.fl1().getValue().booleanValue()) {
            ((Bundle) aLambdaS476S0200000_3.l0).putBoolean("paid_share_stream_url_invalid", true);
        }
        InterfaceC1913307Uq interfaceC1913307Uq = (InterfaceC1913307Uq) C07NN.LIZIZ(((PrivilegeMultiCameraScene) aLambdaS476S0200000_3.l1).a).Kg(InterfaceC1913307Uq.class);
        if (interfaceC1913307Uq != null) {
            interfaceC1913307Uq.LLJJ((Bundle) aLambdaS476S0200000_3.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C1665706Xk c1665706Xk = (C1665706Xk) obj;
        if (Intrinsics.areEqual(c1665706Xk.LIZ, "paid_live_temp_watch")) {
            ((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(true);
        } else if (c1665706Xk.LIZ.length() > 0) {
            ((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c = c1665706Xk.LIZ;
        }
        PaidPlayerTipServiceWidget paidPlayerTipServiceWidget = (PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive player tip show event:");
        sb.append(c1665706Xk.LIZ);
        sb.append(", currentShowing:");
        sb.append(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        sb.append(", conflictKey:");
        sb.append(((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c);
        paidPlayerTipServiceWidget.Jg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String str = (String) obj;
        if (Intrinsics.areEqual(str, "paid_live_temp_watch")) {
            ((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(false);
        } else if (Intrinsics.areEqual(((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c, str)) {
            ((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(false);
            ((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c = "";
        }
        PaidPlayerTipServiceWidget paidPlayerTipServiceWidget = (PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive player tip hide event:");
        sb.append(str);
        sb.append(", currentShowing:");
        sb.append(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        sb.append(", conflictKey:");
        sb.append(((PaidPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c);
        paidPlayerTipServiceWidget.Jg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C1665706Xk c1665706Xk = (C1665706Xk) obj;
        if (Intrinsics.areEqual(c1665706Xk.LIZ, "PaidReplayPlayerTipServiceWidget")) {
            ((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(true);
        } else if (c1665706Xk.LIZ.length() > 0) {
            ((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c = c1665706Xk.LIZ;
        }
        PaidReplayPlayerTipServiceWidget paidReplayPlayerTipServiceWidget = (PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive player tip show event:");
        sb.append(c1665706Xk.LIZ);
        sb.append(", currentShowing:");
        sb.append(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        sb.append(", conflictKey:");
        sb.append(((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c);
        paidReplayPlayerTipServiceWidget.Jg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String str = (String) obj;
        if (Intrinsics.areEqual(str, "PaidReplayPlayerTipServiceWidget")) {
            ((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(false);
        } else if (Intrinsics.areEqual(((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c, str)) {
            ((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).Kg(false);
            ((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c = "";
        }
        PaidReplayPlayerTipServiceWidget paidReplayPlayerTipServiceWidget = (PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive player tip hide event:");
        sb.append(str);
        sb.append(", currentShowing:");
        sb.append(((C1666406Xr) aLambdaS476S0200000_3.l0).bl1());
        sb.append(", conflictKey:");
        sb.append(((PaidReplayPlayerTipServiceWidget) aLambdaS476S0200000_3.l1).c);
        paidReplayPlayerTipServiceWidget.Jg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r5.getFollowStatus() == 0) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$142(kotlin.jvm.internal.ALambdaS476S0200000_3 r4, java.lang.Object r5) {
        /*
            com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair r5 = (com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair) r5
            r3 = 1
            if (r5 == 0) goto L53
            int r0 = r5.getFollowStatus()
            if (r0 != 0) goto L4c
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            io.reactivex.subjects.PublishSubject r1 = r0.onFollowStatusChange()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.onNext(r0)
        L1c:
            if (r5 == 0) goto L49
        L1e:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            java.lang.Object r2 = r4.l1
            com.bytedance.android.livesdk.widget.FollowStatusServiceWidget r2 = (com.bytedance.android.livesdk.widget.FollowStatusServiceWidget) r2
            if (r0 == 0) goto L35
            com.bytedance.android.live.base.model.user.User r1 = r0.getOwner()
            if (r1 == 0) goto L35
            int r0 = r5.getFollowStatus()
            r1.setFollowStatus(r0)
        L35:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r2.dataCenter
            if (r2 == 0) goto L49
            int r0 = r5.getFollowStatus()
            if (r0 != 0) goto L40
            r3 = 0
        L40:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            java.lang.String r0 = "data_is_followed"
            r2.lambda$put$1(r0, r1)
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            int r0 = r5.getFollowStatus()
            if (r0 != 0) goto L53
            goto L1e
        L53:
            java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            io.reactivex.subjects.PublishSubject r1 = r0.onFollowStatusChange()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.onNext(r0)
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$142(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Long l = (Long) obj;
        if (!((LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJFF()) {
            TextView textViewLIZJ = ((LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LIZJ();
            int i = C1828606zB.LIZ;
            Intrinsics.checkNotNull(l);
            textViewLIZJ.setText(C1828606zB.LIZ(l.longValue()));
            if (l.longValue() >= 3600000) {
                LayoutParamExtensionsKt.LJIILL(((LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LIZJ(), UtilityKotlinExtentionsKt.LJIIJ(105));
            } else {
                LayoutParamExtensionsKt.LJIILL(((LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LIZJ(), UtilityKotlinExtentionsKt.LJIIJ(70));
            }
            PlayerSeekBar playerSeekBarLIZIZ = ((LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LIZIZ();
            if (playerSeekBarLIZIZ != null) {
                playerSeekBarLIZIZ.LJIIJJI(l.longValue(), ((C1718006hL) aLambdaS476S0200000_3.l0).pl1().getValue().longValue(), false, 0L, true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.live.core.tetris.layer.LayerContext] */
    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Float f = (Float) obj;
        if (f.floatValue() > 0.0f) {
            UIUtils uIUtils = UIUtils.INSTANCE;
            Context context = ((C1619606Fr) aLambdaS476S0200000_3.l1).LJFF().LIZ;
            Intrinsics.checkNotNull(f);
            ((C1619606Fr) aLambdaS476S0200000_3.l1).LJIIIZ(((Element) aLambdaS476S0200000_3.l0).e, Landscape1_2Container.Companion.LIZ(uIUtils.px2dip(context, f.floatValue()), (C1567305y8) ((C1619606Fr) aLambdaS476S0200000_3.l1).LJFF()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS476S0200000_3 r3, java.lang.Object r4) {
        /*
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r2 = r3.l1
            com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor$A11yInteractionTetris r2 = (com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor.A11yInteractionTetris) r2
            boolean r0 = r4.booleanValue()
            r1 = 1
            if (r0 != 0) goto L6e
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor$A11yInteractionTetris r0 = (com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor.A11yInteractionTetris) r0
            android.widget.Button r0 = r0.p
            if (r0 == 0) goto L6c
            android.content.Context r0 = r0.getContext()
        L19:
            boolean r0 = com.bytedance.android.livesdk.LiveAccessibilityHelper.LJIIIZ(r0)
            if (r0 == 0) goto L6e
            r0 = 1
        L20:
            r2.LJJIZ(r0)
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor$A11yInteractionTetris r0 = (com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor.A11yInteractionTetris) r0
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r0.LJJIJIIJI()
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = (com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext) r0
            boolean r0 = X.C1619206Fn.LJII(r0)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor$A11yInteractionTetris r0 = (com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor.A11yInteractionTetris) r0
            X.04Zt r0 = r0.LJJJ()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L6a
        L49:
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor$A11yInteractionTetris r0 = (com.bytedance.android.live.room.navi.tetris.desc.A11yInteractionShowDescriptor.A11yInteractionTetris) r0
            r0.LJJIL(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r0
            X.04Zt r0 = r0.Nn1()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L6a
            goto L49
        L6a:
            r1 = 0
            goto L49
        L6c:
            r0 = 0
            goto L19
        L6e:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$15(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ITemplateContext templateContext;
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(AFLambdaS355S0000000_3.get$arr$(624));
        Landscape1_1Container landscape1_1Container = (Landscape1_1Container) aLambdaS476S0200000_3.l1;
        C1567305y8 c1567305y8 = (C1567305y8) aLambdaS476S0200000_3.l0;
        landscape1_1Container.getClass();
        boolean z = false;
        if (C1618306Fe.LJII(c1567305y8) && (LandscapeNewStyleUtils.LIZIZ() || ((templateContext = c1567305y8.getTemplateContext()) != null && templateContext.needHideOldElement(c1567305y8.getElementList().getLandscapeMediaView())))) {
            z = true;
        }
        if (z) {
            constraint.LJII(((C1567305y8) aLambdaS476S0200000_3.l0).getElementList().getLandscapeNavigator(), null);
        } else {
            constraint.LJI(ElementType.LIZLLL, null);
        }
        constraint.LJIIL(ElementType.LIZLLL, new ALambdaS887S0100000_3((C1567305y8) aLambdaS476S0200000_3.l0, 992));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        FragmentActivity fragmentActivity;
        InterfaceC1693706dQ livePushPermissionHelper;
        IFollowPair iFollowPair = (IFollowPair) obj;
        if (LiveAccessibilityHelper.LJIIIZ((Context) aLambdaS476S0200000_3.l0)) {
            LiveAccessibilityHelper.LJIILL((Context) aLambdaS476S0200000_3.l0, C1621630sBy.LJJIII(R.string.__res_0x7f115353));
        }
        UserInfoDataSource userInfoDataSource = (UserInfoDataSource) aLambdaS476S0200000_3.l1;
        Context context = userInfoDataSource.a.getContext();
        String ownerUserIdString = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (livePushPermissionHelper = iNavigationProxyService.getLivePushPermissionHelper()) != null) {
            IRoom room = userInfoDataSource.a.getRoom();
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            livePushPermissionHelper.Sb(fragmentActivity, ownerUserIdString);
        }
        ((UserInfoDataSource) aLambdaS476S0200000_3.l1).LIZ(iFollowPair);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Room room;
        C941030aUE c941030aUE = (C941030aUE) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestStreamChange result: ");
        sb.append(c941030aUE.statusCode);
        ALogger.i("RoomGamePlayerHelper", StringBuilderCache.release(sb));
        if (c941030aUE.statusCode == 0 && c941030aUE != null && (room = (Room) c941030aUE.data) != null) {
            DataCenter dataCenter = (DataCenter) aLambdaS476S0200000_3.l0;
            PullStreamChangeMessage pullStreamChangeMessage = (PullStreamChangeMessage) aLambdaS476S0200000_3.l1;
            room.init();
            AudienceVideoResolutionManager.LIZ.getClass();
            AudienceVideoResolutionManager.LJJIIJZLJL(room);
            dataCenter.lambda$put$1("data_pull_stream_change", room);
            if (Intrinsics.areEqual(pullStreamChangeMessage.getSubScene(), "screen_play")) {
                ToastUtil.centerToast("直播画面升级中…", 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        long jLongValue;
        long jLongValue2 = ((Number) obj).longValue();
        List<EpisodeHighLight> value = ((C1718006hL) aLambdaS476S0200000_3.l0).cl1().getValue();
        if (value == null || !value.isEmpty()) {
            Long l = ((MatchHighLightWidget) aLambdaS476S0200000_3.l1).h;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = jLongValue2;
            }
            if (Math.abs(jLongValue2 - jLongValue) > PageSessionHandleDelay.DEFAULT) {
                ((MatchHighLightWidget) aLambdaS476S0200000_3.l1).h = Long.valueOf(jLongValue2);
                IPlayerProgressService iPlayerProgressService = ((MatchHighLightWidget) aLambdaS476S0200000_3.l1).b;
                if (iPlayerProgressService != null) {
                    iPlayerProgressService.updateHighLightTotalTime();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Integer num = (Integer) obj;
        C06YA c06ya = (C06YA) ((LivePlaybackContext) aLambdaS476S0200000_3.l1).e.getValue();
        if (c06ya != null && c06ya.al1()) {
            int id = ClearScreenConst$InteractType.INTERACT_SHOW.getId();
            if (num != null && num.intValue() == id && DataCenterExtensionsKt.isPortrait(((LivePlaybackContext) aLambdaS476S0200000_3.l1).b, true) && !((LivePlaybackContext) aLambdaS476S0200000_3.l1).cl1()) {
                RxUtilKt.LIZIZ(Observable.timer(800L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3((IPlayerProgressService) aLambdaS476S0200000_3.l0, 233), 138)), ((LivePlaybackContext) aLambdaS476S0200000_3.l1).g);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS476S0200000_3 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r4.l0
            X.06Xr r0 = (X.C1666406Xr) r0
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = r0.d
            java.lang.String r0 = "from_highlight"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r2 = 0
            if (r0 != 0) goto L35
            java.lang.Object r0 = r4.l0
            X.06Xr r0 = (X.C1666406Xr) r0
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = r0.d
            if (r1 == 0) goto L4f
            java.lang.String r0 = "paid_live_temp_watch"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L4f
        L35:
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget r0 = (com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget) r0
            android.view.View r1 = r0.zh()
            r0 = 0
            r1.setAlpha(r0)
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget r0 = (com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget) r0
            android.view.View r0 = r0.zh()
            r0.setClickable(r2)
        L4c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget r0 = (com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget) r0
            android.view.View r1 = r0.zh()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget r0 = (com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget) r0
            android.view.View r1 = r0.zh()
            r0 = 1
            r1.setClickable(r0)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$38(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        long jLongValue;
        Long l = (Long) obj;
        C1718006hL c1718006hL = (C1718006hL) aLambdaS476S0200000_3.l0;
        if (c1718006hL != null && (interfaceC1162204ZtPl1 = c1718006hL.pl1()) != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            interfaceC1162204ZtPl1.setValue(Long.valueOf(jLongValue));
        }
        IReplayInnerProgressService iReplayInnerProgressService = (IReplayInnerProgressService) ((ReplayInnerHighLightService) aLambdaS476S0200000_3.l1).g.getValue();
        if (iReplayInnerProgressService != null) {
            ReplayInnerHighLightService replayInnerHighLightService = (ReplayInnerHighLightService) aLambdaS476S0200000_3.l1;
            iReplayInnerProgressService.setHighLightList(replayInnerHighLightService.j);
            C1743606lT c1743606lT = replayInnerHighLightService.h;
            if (c1743606lT != null) {
                c1743606lT.b = true;
            }
            ALogger.d("ReplayInnerHighLightService", "setHighLightList success");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Disposable disposable = ((ThumbProcessViewHolder$loadThumbs$2) aLambdaS476S0200000_3.l0).a;
        if (disposable != null && !disposable.isDisposed()) {
            ThumbProcessViewHolder thumbProcessViewHolder = (ThumbProcessViewHolder) aLambdaS476S0200000_3.l1;
            thumbProcessViewHolder.LJJ = RangesKt___RangesKt.coerceAtLeast(thumbProcessViewHolder.LJJ - 1, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reach Time Out,now runningCount:");
            sb.append(((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJJ);
            ALogger.w("ThumbProcessViewHolder", StringBuilderCache.release(sb));
            Disposable disposable2 = ((ThumbProcessViewHolder$loadThumbs$2) aLambdaS476S0200000_3.l0).a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = ((ThumbProcessViewHolder$loadThumbs$2) aLambdaS476S0200000_3.l0).b;
            if (disposable3 != null) {
                disposable3.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        ((ToolbarVideoQualityBehavior) aLambdaS476S0200000_3.l1).getClass();
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (eventHub2 = currentClient.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame2.getValue(), Boolean.TRUE)) {
            ((ToolbarVideoQualityBehavior) aLambdaS476S0200000_3.l1).LIZLLL();
        } else {
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                firstFrame.observe(((DataCenter) aLambdaS476S0200000_3.l0).lifecycleOwner, ((ToolbarVideoQualityBehavior) aLambdaS476S0200000_3.l1).k);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$72(kotlin.jvm.internal.ALambdaS476S0200000_3 r4, java.lang.Object r5) {
        /*
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r3 = r4.l1
            X.07AM r3 = (X.C07AM) r3
            java.lang.Object r0 = r4.l0
            X.07A5 r0 = (X.C07A5) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r3.getClass()
            X.07Ah r0 = r0.isAdmin()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r5.iterator()
        L34:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r1.next()
            X.07AL r0 = (X.C07AL) r0
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = r0.LIZ
            r2.add(r0)
            goto L34
        L46:
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJJI
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L5e
        L4e:
            java.lang.String r1 = r3.c
            java.lang.String r0 = "录屏权限被下掉了"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r3.b
            if (r1 == 0) goto L5e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$72(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        SendReplayTextEvent.Sender sender;
        ICommentEvent iCommentEvent = (ICommentEvent) obj;
        if (iCommentEvent instanceof SendVSTextEvent) {
            Function1 function1 = (Function1) aLambdaS476S0200000_3.l0;
            SendTextEvent sendTextEvent = (SendTextEvent) iCommentEvent;
            ((VSEventService) aLambdaS476S0200000_3.l1).getClass();
            SendReplayTextEvent sendReplayTextEvent = new SendReplayTextEvent();
            String content = sendTextEvent.getContent();
            Intrinsics.checkNotNullParameter(content, "<set-?>");
            sendReplayTextEvent.LIZ = content;
            int i = C18518076z.LIZIZ[sendTextEvent.getSender().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            sender = SendReplayTextEvent.Sender.Unknown;
                        } else {
                            sender = SendReplayTextEvent.Sender.Unknown;
                        }
                    } else {
                        sender = SendReplayTextEvent.Sender.VsPlusOne;
                    }
                } else {
                    sender = SendReplayTextEvent.Sender.Lottery;
                }
            } else {
                sender = SendReplayTextEvent.Sender.CommentWidget;
            }
            Intrinsics.checkNotNullParameter(sender, "<set-?>");
            sendReplayTextEvent.LIZIZ = sender;
            Map<String, ? extends Object> args = sendTextEvent.getArgs();
            Intrinsics.checkNotNullParameter(args, "<set-?>");
            sendReplayTextEvent.LIZJ = args;
            function1.invoke(sendReplayTextEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        UserProfileEvent userProfileEvent = (UserProfileEvent) obj;
        Function1 function1 = (Function1) aLambdaS476S0200000_3.l0;
        VSEventService vSEventService = (VSEventService) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(userProfileEvent);
        vSEventService.getClass();
        C070G c070g = new C070G();
        c070g.LIZ = userProfileEvent.user;
        c070g.LIZIZ = userProfileEvent.getClickUserPosition();
        c070g.LIZJ = userProfileEvent.secUserId;
        c070g.LIZLLL = userProfileEvent.mSource;
        c070g.LJ = userProfileEvent.mReportSource;
        c070g.LJFF = userProfileEvent.mReportTypeForLog;
        userProfileEvent.isFallbackFromLynx();
        String vsFollowPosition = userProfileEvent.vsFollowPosition;
        Intrinsics.checkNotNullExpressionValue(vsFollowPosition, "vsFollowPosition");
        c070g.LJI = vsFollowPosition;
        String toCommentCategory = userProfileEvent.toCommentCategory;
        Intrinsics.checkNotNullExpressionValue(toCommentCategory, "toCommentCategory");
        c070g.LJII = toCommentCategory;
        c070g.LJIIIIZZ = userProfileEvent.isFromUserNickname;
        String toDiscussionBoardCommentId = userProfileEvent.toDiscussionBoardCommentId;
        Intrinsics.checkNotNullExpressionValue(toDiscussionBoardCommentId, "toDiscussionBoardCommentId");
        c070g.LJIIIZ = toDiscussionBoardCommentId;
        String requestPage = userProfileEvent.requestPage;
        Intrinsics.checkNotNullExpressionValue(requestPage, "requestPage");
        String reportType = userProfileEvent.reportType;
        Intrinsics.checkNotNullExpressionValue(reportType, "reportType");
        String userIdStr = userProfileEvent.getUserIdStr();
        Intrinsics.checkNotNullExpressionValue(userIdStr, "getUserIdStr(...)");
        c070g.LJIIJ = userIdStr;
        c070g.LJIIJJI = userProfileEvent.forceNoRotate;
        function1.invoke(c070g);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C909620ZfZ c909620ZfZ;
        Object obj2;
        C909610ZfY c909610ZfY;
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu;
        AbstractC909630Zfa it = (AbstractC909630Zfa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1910007Tj c1910007Tj = (C1910007Tj) aLambdaS476S0200000_3.l1;
        PaidSceneEnum paidSceneEnum = (PaidSceneEnum) aLambdaS476S0200000_3.l0;
        c1910007Tj.getClass();
        Object obj3 = null;
        C07U5 c07u5RL0 = null;
        if ((it instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) it) != null) {
            PaidSceneState paidSceneState = (PaidSceneState) c909610ZfY.LIZJ;
            InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(c1910007Tj.a).Pg(paidSceneEnum);
            if (interfaceC1910407TnPg != null) {
                c07u5RL0 = interfaceC1910407TnPg.RL0();
            }
            if (paidSceneState.hasFullRight()) {
                i = 2;
            } else if (paidSceneState.hasBuyTicket() && !paidSceneState.hasFullRight()) {
                if (c07u5RL0 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c07u5RL0.j.LIZ(c07u5RL0, C07U5.y[8])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (paidSceneState.isTempWatchEnd()) {
                i = 1;
            } else {
                i = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTransition for ");
            sb.append(paidSceneEnum);
            sb.append(", curState = ");
            sb.append(i);
            c1910007Tj.LIZ(StringBuilderCache.release(sb));
            PaidReplayCallback paidReplayCallback = c1910007Tj.b;
            if (paidReplayCallback != null) {
                paidReplayCallback.onStateUpdate(i);
            }
        } else {
            if (it instanceof C909620ZfZ) {
                c909620ZfZ = (C909620ZfZ) it;
            } else {
                c909620ZfZ = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onStateTransition, InValid transition from: ");
            if (c909620ZfZ != null) {
                obj2 = c909620ZfZ.LIZ;
            } else {
                obj2 = null;
            }
            sb2.append(obj2);
            sb2.append(",event: ");
            if (c909620ZfZ != null) {
                obj3 = c909620ZfZ.LIZIZ;
            }
            sb2.append(obj3);
            c1910007Tj.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        TicketData ticketData;
        List list = (List) obj;
        if (list != null) {
            List list2 = (List) aLambdaS476S0200000_3.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<Episode> list3 = ((EpisodeGroup) it.next()).episodes;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        FlexModelBase flexModelBase = (FlexModelBase) obj2;
                        if (((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).isPaidCameraReplay() && ((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).getReplayPaidInfo() != null) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ReplayPaidInfo replayPaidInfo = ((IMainEpisode) ((FlexModelBase) it2.next()).castTo(IMainEpisode.class)).getReplayPaidInfo();
                        if (replayPaidInfo != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                            list2.add(Long.valueOf(ticketData.ticketId));
                        }
                    }
                }
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS476S0200000_3.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        ((PaidReplayInteractAbility) aLambdaS476S0200000_3.l1).a.getSceneContext().Zk1().setValue(strJoinToString$default);
        PaidReplayInteractAbility paidReplayInteractAbility = (PaidReplayInteractAbility) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh ticket Ids to ");
        sb.append(((PaidReplayInteractAbility) aLambdaS476S0200000_3.l1).a.getSceneContext().Zk1().getValue());
        paidReplayInteractAbility.LJIIIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        boolean z;
        String strLIZJ;
        DataCenter dataCenter;
        String strLIZLLL;
        C941030aUE c941030aUE = (C941030aUE) obj;
        PaidShareTicketAbility paidShareTicketAbility = (PaidShareTicketAbility) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get share ticket success! total count : ");
        sb.append(((C07W3) c941030aUE.data).LJFF());
        sb.append(" , receive count : ");
        sb.append(((C07W3) c941030aUE.data).LJ());
        sb.append(" , panel url : ");
        String strLIZLLL2 = ((C07W3) c941030aUE.data).LIZLLL();
        String str = "";
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        sb.append(strLIZLLL2);
        sb.append(" investorUrl :");
        sb.append(((C07W3) c941030aUE.data).LIZJ());
        paidShareTicketAbility.LIZ(StringBuilderCache.release(sb));
        ((PaidShareTicketAbility) aLambdaS476S0200000_3.l1).a.getSceneContext().jl1().setValue(c941030aUE.data);
        C07U5 sceneContext = ((PaidShareTicketAbility) aLambdaS476S0200000_3.l1).a.getSceneContext();
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) sceneContext.n.LIZ(sceneContext, C07U5.y[12]);
        if (((C07W3) c941030aUE.data).LIZ() && (strLIZLLL = ((C07W3) c941030aUE.data).LIZLLL()) != null && strLIZLLL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        if (((C07W3) c941030aUE.data).LJ() < ((C07W3) c941030aUE.data).LJFF() && (strLIZJ = ((C07W3) c941030aUE.data).LIZJ()) != null && strLIZJ.length() != 0 && (dataCenter = ((PaidShareTicketAbility) aLambdaS476S0200000_3.l1).a.getPaidScopeDataProvider().getDataCenter()) != null) {
            String strLIZJ2 = ((C07W3) c941030aUE.data).LIZJ();
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            dataCenter.lambda$put$1("paid_live_show_share_ticket_panel", new PaidShowShareTicketInfo(str, true));
        }
        ((Function0) aLambdaS476S0200000_3.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String strLIZLLL;
        C941030aUE c941030aUE = (C941030aUE) obj;
        PaidShareTicketAbility paidShareTicketAbility = (PaidShareTicketAbility) aLambdaS476S0200000_3.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get share ticket success! total count : ");
        sb.append(((C07W3) c941030aUE.data).LJFF());
        sb.append(" , receive count : ");
        sb.append(((C07W3) c941030aUE.data).LJ());
        sb.append(" , panel url : ");
        String strLIZLLL2 = ((C07W3) c941030aUE.data).LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        sb.append(strLIZLLL2);
        paidShareTicketAbility.LIZ(StringBuilderCache.release(sb));
        ((PaidShareTicketAbility) aLambdaS476S0200000_3.l1).a.getSceneContext().jl1().setValue(c941030aUE.data);
        C07U5 sceneContext = ((PaidShareTicketAbility) aLambdaS476S0200000_3.l1).a.getSceneContext();
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) sceneContext.n.LIZ(sceneContext, C07U5.y[12]);
        boolean z = false;
        if (((C07W3) c941030aUE.data).LIZ() && (strLIZLLL = ((C07W3) c941030aUE.data).LIZLLL()) != null && strLIZLLL.length() > 0) {
            z = true;
        }
        interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        ((Function0) aLambdaS476S0200000_3.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", "live_machine_go_buy_card"), TuplesKt.to("from_content_type", "live_replay"), TuplesKt.to("buyticket_module_form", "live_machine_try_buyticket_bar"));
        Map<String, Object> map = ((C18485075s) aLambdaS476S0200000_3.l0).LIZIZ;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                mapMutableMapOf.put(entry.getKey(), String.valueOf(entry.getValue()));
                if (Intrinsics.areEqual(entry.getKey(), "ticket_entrance")) {
                    mapMutableMapOf.put("buyticket_module_form", String.valueOf(entry.getValue()));
                }
            }
        }
        C07NN.LIZLLL(((C1893607Nb) aLambdaS476S0200000_3.l1).getDataCenter()).yg(((C1893607Nb) aLambdaS476S0200000_3.l1).a.getSceneEnum(), mapMutableMapOf, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        RoomContext roomContextLIZIZ = ((C1567305y8) aLambdaS476S0200000_3.l0).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.Yb()) {
            constraint.LJIIIIZZ = true;
        }
        constraint.LJIIJ(new ALambdaS887S0100000_3((C1567305y8) aLambdaS476S0200000_3.l0, 1002));
        constraint.LJIIIIZZ(C1612306Cw.LIZLLL, null);
        if (C06I8.LIZ(((C1567305y8) aLambdaS476S0200000_3.l0).getDataCenter()) && !C1618306Fe.LJIIIZ((C1567305y8) aLambdaS476S0200000_3.l0)) {
            constraint.LJIIIIZZ(ElementType.LJ, null);
        }
        if (C1619906Fu.LIZ((C1567305y8) aLambdaS476S0200000_3.l0)) {
            ((C1567305y8) aLambdaS476S0200000_3.l0).getElementList().getClass();
            constraint.LJII(MiddlewareBaseLayerContext.MiddlewareElements.l, null);
            constraint.setLeftPadding(C1621630sBy.LIZJ(-12.0f));
        } else {
            constraint.LJI(ElementType.LIZLLL, null);
        }
        constraint.LJIIL(ElementType.LIZLLL, new ALambdaS887S0100000_3((Ref.FloatRef) aLambdaS476S0200000_3.l1, 1003));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        User userLIZ;
        boolean z;
        boolean z2;
        ElementMiddleVM elementMiddleVMNg0;
        ElementMiddleVM elementMiddleVMNg02;
        InterfaceC1697106dy rechargeServiceExternal;
        RechargeCurrentCacheData currentRechargeCacheDataObject;
        User owner;
        IFollowInfo followInfo;
        InterfaceC1695206df userService;
        IBaseUser iBaseUser = (IBaseUser) obj;
        if (((UserInfoDataSource) aLambdaS476S0200000_3.l1).a.isViewValid()) {
            INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
            FollowInfo followInfo2 = null;
            if (iNavigationProxyService != null && (userService = iNavigationProxyService.getUserService()) != null) {
                userLIZ = userService.LIZ(iBaseUser);
            } else {
                userLIZ = null;
            }
            Room room = (Room) ((DataCenter) aLambdaS476S0200000_3.l0).get("data_room");
            if (room != null && (owner = room.getOwner()) != null) {
                if (userLIZ != null) {
                    followInfo = userLIZ.getFollowInfo();
                } else {
                    followInfo = null;
                }
                if (followInfo instanceof FollowInfo) {
                    followInfo2 = (FollowInfo) followInfo;
                }
                owner.setFollowInfo(followInfo2);
            }
            DataCenter dataCenter = (DataCenter) aLambdaS476S0200000_3.l0;
            if (userLIZ != null && userLIZ.isFollowing()) {
                z = true;
            } else {
                z = false;
            }
            dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(z));
            if (userLIZ != null && userLIZ.isFollowing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                INavigationProxyService iNavigationProxyService2 = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
                if (iNavigationProxyService2 != null && (rechargeServiceExternal = iNavigationProxyService2.getRechargeServiceExternal()) != null && (currentRechargeCacheDataObject = rechargeServiceExternal.getCurrentRechargeCacheDataObject()) != null) {
                    currentRechargeCacheDataObject.setFollowed(true);
                }
                InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
                if (interfaceC1612480rxDLIZ != null && (elementMiddleVMNg02 = interfaceC1612480rxDLIZ.ng0()) != null) {
                    elementMiddleVMNg02.cl1(new C1697206dz(true));
                }
            } else {
                UserInfoDataSource userInfoDataSource = (UserInfoDataSource) aLambdaS476S0200000_3.l1;
                if (userInfoDataSource.g) {
                    userInfoDataSource.LIZJ(false);
                } else {
                    InterfaceC1612480rxD interfaceC1612480rxDLIZ2 = C1612450rxA.LIZ();
                    if (interfaceC1612480rxDLIZ2 != null && (elementMiddleVMNg0 = interfaceC1612480rxDLIZ2.ng0()) != null) {
                        elementMiddleVMNg0.cl1(new C1697206dz(false));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String strLIZ;
        if (((Boolean) obj).booleanValue()) {
            PlayerProgressBridge playerProgressBridge = (PlayerProgressBridge) aLambdaS476S0200000_3.l1;
            if (!playerProgressBridge.LJIIJ && !playerProgressBridge.LJIILLIIL) {
                playerProgressBridge.LJIIL = true;
                playerProgressBridge.LJIIJJI = LiveNtpUtil.currentTimeMillis();
                PlayerProgressBridge playerProgressBridge2 = (PlayerProgressBridge) aLambdaS476S0200000_3.l1;
                playerProgressBridge2.LIZ.C = null;
                C07P7 c07p7LIZJ = C07NN.LIZLLL(playerProgressBridge2.LIZJ).LIZJ();
                if (c07p7LIZJ.LIZLLL(((PlayerProgressBridge) aLambdaS476S0200000_3.l1).LIZJ) && (strLIZ = c07p7LIZJ.LIZ(((PlayerProgressBridge) aLambdaS476S0200000_3.l1).LIZJ)) != null) {
                    InterfaceC1675206aR interfaceC1675206aR = (InterfaceC1675206aR) aLambdaS476S0200000_3.l0;
                    PlayerProgressBridge playerProgressBridge3 = (PlayerProgressBridge) aLambdaS476S0200000_3.l1;
                    NextLiveData<Boolean> nextLiveDataLIZJ = interfaceC1675206aR.LIZJ(playerProgressBridge3.LIZJ);
                    ILivePlayerClient iLivePlayerClientLIZJ = PlayerProgressBridge.LIZJ();
                    Pair[] pairArr = new Pair[4];
                    String str = "0";
                    pairArr[0] = TuplesKt.to("is_preview", "0");
                    pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "click_at_latest");
                    if (C07NN.LIZLLL(playerProgressBridge3.LIZJ).Hg(PaidSceneEnum.ALL)) {
                        str = ProfileManager.VERSION;
                    }
                    pairArr[2] = TuplesKt.to("view_right", str);
                    pairArr[3] = TuplesKt.to("current_camera_id", String.valueOf(C07NN.LIZLLL(playerProgressBridge3.LIZJ).LIZJ().LJJ(playerProgressBridge3.LIZJ)));
                    c07p7LIZJ.LIZIZ(iLivePlayerClientLIZJ, strLIZ, nextLiveDataLIZJ, MapsKt__MapsKt.mutableMapOf(pairArr), null);
                }
                ((PlayerProgressBridge) aLambdaS476S0200000_3.l1).getClass();
                ILivePlayerClient iLivePlayerClientLIZJ2 = PlayerProgressBridge.LIZJ();
                if (iLivePlayerClientLIZJ2 != null) {
                    iLivePlayerClientLIZJ2.seekBy(0, ((PlayerProgressBridge) aLambdaS476S0200000_3.l1).LJIILJJIL);
                }
                Iterator it = ((ArrayList) ((PlayerProgressBridge) aLambdaS476S0200000_3.l1).LJIJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1831706zg) it.next()).LIZLLL();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String string;
        Long l;
        long jLongValue;
        long j;
        Map<String, Long> roomIds;
        Map<String, Long> roomIds2;
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchBeanFromMessage->fetchBeanFromMessage ");
        LiveRoomIDData liveRoomIDData = (LiveRoomIDData) it.data;
        if (liveRoomIDData != null && (roomIds2 = liveRoomIDData.getRoomIds()) != null) {
            string = roomIds2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        Logger.i("RecommendUserHelper", StringBuilderCache.release(sb));
        List<C07PZ> list = ((C2488309iI) aLambdaS476S0200000_3.l1).h;
        if (list != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS476S0200000_3.l0;
            for (C07PZ c07pz : list) {
                Intrinsics.checkNotNull(c07pz);
                C1777406qv c1777406qvLIZJ = RecommendUserHelper.LIZJ(c07pz);
                LiveRoomIDData liveRoomIDData2 = (LiveRoomIDData) it.data;
                if (liveRoomIDData2 != null && (roomIds = liveRoomIDData2.getRoomIds()) != null) {
                    l = roomIds.get(c1777406qvLIZJ.LIZJ.getIdStr());
                } else {
                    l = null;
                }
                Room room = new Room();
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                room.setId(jLongValue);
                c1777406qvLIZJ.LIZIZ = room;
                if (l != null) {
                    j = 1;
                } else {
                    j = 2;
                }
                c1777406qvLIZJ.LIZ = j;
                ((List) objectRef.element).add(c1777406qvLIZJ);
            }
        }
        return (List) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!Intrinsics.areEqual(bool, Boolean.valueOf(((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).x))) {
            ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = (ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1;
            Intrinsics.checkNotNull(bool);
            replayPlayerVisibilityControllerWidget.x = bool.booleanValue();
            ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget2 = (ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1;
            if (!replayPlayerVisibilityControllerWidget2.c) {
                replayPlayerVisibilityControllerWidget2.d = true;
            } else {
                Boolean bool2 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool, bool2) && !((C06YB) aLambdaS476S0200000_3.l0).fl1().getValue().booleanValue()) {
                    C06YW.LIZ(((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).g);
                    C06YW.LIZ(((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).h);
                    C06YW.LIZ(((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).i);
                    C06YW.LIZ(((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).j);
                    ((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).Fh();
                }
                ((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).Kg(300L, bool.booleanValue());
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    ((ReplayPlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).Jh();
                }
                if (Intrinsics.areEqual(bool, bool2)) {
                    ((C06YB) aLambdaS476S0200000_3.l0).dl1().setValue(bool2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        TicketData ticketData;
        List list = (List) obj;
        if (list != null) {
            List list2 = (List) aLambdaS476S0200000_3.l0;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<Episode> list3 = ((EpisodeGroup) it.next()).episodes;
                if (list3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        FlexModelBase flexModelBase = (FlexModelBase) obj2;
                        if (((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).isPaidCameraReplay() && ((IMainEpisode) flexModelBase.castTo(IMainEpisode.class)).getReplayPaidInfo() != null) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ReplayPaidInfo replayPaidInfo = ((IMainEpisode) ((FlexModelBase) it2.next()).castTo(IMainEpisode.class)).getReplayPaidInfo();
                        if (replayPaidInfo != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                            list2.add(Long.valueOf(ticketData.ticketId));
                        }
                    }
                }
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) aLambdaS476S0200000_3.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        ((PaidReplayManager) aLambdaS476S0200000_3.l1).p = strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh ticket Ids to ");
        sb.append(((PaidReplayManager) aLambdaS476S0200000_3.l1).p);
        ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Long l = (Long) obj;
        Object value = ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Intrinsics.checkNotNull(l);
        ((TextView) value).setText(C1719606hb.LIZIZ(l.longValue()));
        if (l.longValue() >= 3600000) {
            Object value2 = ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJIIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            C1669806Yz.LJFF((View) value2, com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LIZJ(105));
        } else {
            Object value3 = ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJIIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            C1669806Yz.LJFF((View) value3, com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LIZJ(70));
        }
        ReplaySeekBar replaySeekBarLJ = ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJ();
        if (replaySeekBarLJ != null) {
            ReplaySeekBar.LJIIJJI(replaySeekBarLJ, l.longValue(), ((C1718006hL) aLambdaS476S0200000_3.l0).pl1().getValue().longValue(), false, false, 28);
        }
        if (((C1718006hL) aLambdaS476S0200000_3.l0).rl1().getValue().booleanValue()) {
            ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        int i;
        boolean z;
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        C1881607Il c1881607Il = (C1881607Il) aLambdaS476S0200000_3.l0;
        if (!c1881607Il.LJII) {
            ((C1881707Im) aLambdaS476S0200000_3.l1).h2(c1881607Il);
        } else {
            final boolean zLIZ = c1881607Il.LIZ();
            if (zLIZ) {
                i = R.string.__res_0x7f11a49b;
            } else {
                i = R.string.__res_0x7f11a49a;
            }
            if (!zLIZ && !((C1881707Im) aLambdaS476S0200000_3.l1).a.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1882907Iy[]{new C1882907Iy(i, z, 0, 4), new C1882907Iy(R.string.__res_0x7f11a490, false, 0, 6)});
            final C1881707Im c1881707Im = (C1881707Im) aLambdaS476S0200000_3.l1;
            final C1881607Il c1881607Il2 = (C1881607Il) aLambdaS476S0200000_3.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BottomSheetActionPickerDialog(context, R.string.__res_0x7f11a48e, listListOf, CollectionsKt__CollectionsKt.listOf((Object[]) new PopupMenu.OnMenuItemClickListener[]{new PopupMenu.OnMenuItemClickListener() { // from class: X.07IH
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter = c1881707Im.a;
                    if (zLIZ) {
                        C1881607Il adminUser = c1881607Il2;
                        liveRoomAdminManageListPresenter.getClass();
                        Intrinsics.checkNotNullParameter(adminUser, "adminUser");
                        liveRoomAdminManageListPresenter.LJ(true, adminUser);
                        return true;
                    }
                    C1881607Il adminUser2 = c1881607Il2;
                    liveRoomAdminManageListPresenter.getClass();
                    Intrinsics.checkNotNullParameter(adminUser2, "adminUser");
                    if (!liveRoomAdminManageListPresenter.LIZ()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11b166);
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        C066Z c066z = PrompterDataContext.f;
                        User user = adminUser2.LIZ;
                        c066z.getClass();
                        Map<String, String> mapLIZIZ = C066Z.LIZIZ(user);
                        mapLIZIZ.put("event_page", "live_room");
                        iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_no_more_toast", mapLIZIZ, Room.class);
                        return true;
                    }
                    liveRoomAdminManageListPresenter.LJ(false, adminUser2);
                    return true;
                }
            }, new PopupMenu.OnMenuItemClickListener() { // from class: X.07Ik
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    c1881707Im.h2(c1881607Il2);
                    return true;
                }
            }}), R.string.__res_0x7f11921e, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn12;
        Boolean bool = (Boolean) obj;
        RoomContext roomContext = ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).G;
        boolean zBooleanValue = false;
        if (roomContext != null && (interfaceC1162204ZtLn1 = roomContext.ln1()) != null && interfaceC1162204ZtLn1.getValue().booleanValue()) {
            RoomContext roomContext2 = ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).G;
            if (roomContext2 != null && (interfaceC1162204ZtLn12 = roomContext2.ln1()) != null) {
                interfaceC1162204ZtLn12.setValue(Boolean.FALSE);
            }
        } else {
            zBooleanValue = ((C06VI) aLambdaS476S0200000_3.l0).kh0().getValue().booleanValue();
        }
        VrModeAudienceTetris vrModeAudienceTetris = (VrModeAudienceTetris) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(bool);
        vrModeAudienceTetris.LJJJJLI(bool.booleanValue(), zBooleanValue);
        if (bool.booleanValue() || ((C06VI) aLambdaS476S0200000_3.l0).kh0().getValue().booleanValue()) {
            ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).LJJJJLL();
        } else if (!SettingKeyUtils.LJI() || !SettingKeyUtils.LJFF()) {
            ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).LJJJJJL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.ALambdaS476S0200000_3 r8, java.lang.Object r9) {
        /*
            android.view.View r9 = (android.view.View) r9
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r0 = r8.l1
            X.07Bj r0 = (X.C1863207Bj) r0
            X.078V r1 = r0.h
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton) r0
            X.078W r3 = r1.LJIIL(r0)
            if (r3 == 0) goto L7b
            r3.onClick(r9)
            X.06vT r7 = X.C1806106vY.LIZ
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton) r0
            java.lang.String r0 = r0.LJFF()
            r7.LIZIZ(r0)
            java.lang.Object r2 = r8.l1
            X.07Bj r2 = (X.C1863207Bj) r2
            java.lang.Object r1 = r8.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r1 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton) r1
            r2.getClass()
            r0 = 2131398285(0x7f0a8e8d, float:1.8417363E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r4 = 0
            if (r6 == 0) goto L5c
            boolean r0 = r2.f
            boolean r0 = X.C07C6.LIZ(r0)
            r5 = 8
            if (r0 == 0) goto L87
            boolean r0 = r6 instanceof com.bytedance.android.livesdk.chatroom.ui.RedDotView
            if (r0 == 0) goto L7e
            r0 = r6
            com.bytedance.android.livesdk.chatroom.ui.RedDotView r0 = (com.bytedance.android.livesdk.chatroom.ui.RedDotView) r0
            r0.LJ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L59
        L58:
            r5 = 0
        L59:
            r6.setVisibility(r5)
        L5c:
            X.06RT r2 = X.C1673506aA.LIZLLL()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.MORE
            X.07BA r0 = new X.07BA
            r0.<init>(r4)
            r2.LIZLLL(r1, r0)
            boolean r0 = r3 instanceof X.C1771906q2
            if (r0 != 0) goto L7b
            java.lang.Object r0 = r8.l1
            X.07Bj r0 = (X.C1863207Bj) r0
            kotlin.jvm.functions.Function1<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton, kotlin.Unit> r1 = r0.e
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton) r0
            r1.invoke(r0)
        L7b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7e:
            X.078V r0 = r2.h
            boolean r0 = r7.LIZLLL(r1, r0)
            if (r0 == 0) goto L59
            goto L58
        L87:
            X.078V r0 = r2.h
            X.078W r0 = r0.LJIIL(r1)
            if (r0 == 0) goto Lb1
            boolean r2 = r0.showRedDot()
        L93:
            java.lang.String r1 = r1.LJFF()
            java.util.ArrayList<X.06vU> r0 = r7.LIZIZ
            X.06vU r0 = X.C1805606vT.LIZ(r1, r0)
            if (r0 == 0) goto Laf
            int r1 = r0.LIZJ
            int r0 = r0.LIZIZ
            if (r1 >= r0) goto Laf
            r0 = 1
        La6:
            if (r2 != 0) goto Laa
            if (r0 == 0) goto Lab
        Laa:
            r5 = 0
        Lab:
            r6.setVisibility(r5)
            goto L5c
        Laf:
            r0 = 0
            goto La6
        Lb1:
            r2 = 0
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS476S0200000_3.invoke$75(kotlin.jvm.internal.ALambdaS476S0200000_3, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String ownerUserIdString;
        Room room;
        String idStr;
        Room room2;
        ToolbarBubbleManager.BubbleInfo.State state = (ToolbarBubbleManager.BubbleInfo.State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == ToolbarBubbleManager.BubbleInfo.State.SHOWING) {
            BubbleController bubbleController = (BubbleController) aLambdaS476S0200000_3.l1;
            InterfaceC1865507Cg interfaceC1865507Cg = (InterfaceC1865507Cg) aLambdaS476S0200000_3.l0;
            C07D8 c07d8LJFF = bubbleController.LIZ.LIZ().LJFF(interfaceC1865507Cg.getId());
            if (c07d8LJFF == null) {
                c07d8LJFF = new C07D8(interfaceC1865507Cg.getId(), interfaceC1865507Cg.LIZ().getId());
            }
            c07d8LJFF.LJIIIZ();
            bubbleController.LIZ.LIZ().LJ(c07d8LJFF);
            bubbleController.LIZ.LIZ().LJI(c07d8LJFF);
            C07CP callback = interfaceC1865507Cg.getCallback();
            if (callback != null) {
                callback.LIZJ(interfaceC1865507Cg);
            }
            MorePanelButtonLogNameHelper morePanelButtonLogNameHelper = MorePanelButtonLogNameHelper.LIZ;
            DataCenter dataCenter = bubbleController.LIZ.LIZIZ;
            C1673706aC c1673706aC = ExtendedToolbarButton.g;
            ToolbarButton toolbarButtonLIZ = interfaceC1865507Cg.LIZ();
            c1673706aC.getClass();
            C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButtonLIZ);
            morePanelButtonLogNameHelper.getClass();
            String strLIZ = MorePanelButtonLogNameHelper.LIZ(dataCenter, c1673606aBLIZ);
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr = new Pair[3];
            DataCenter dataCenter2 = bubbleController.LIZ.LIZIZ;
            if (dataCenter2 == null || (room2 = DataCenterExtensionsKt.room(dataCenter2)) == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            pairArr[0] = TuplesKt.to("anchor_id", ownerUserIdString);
            DataCenter dataCenter3 = bubbleController.LIZ.LIZIZ;
            if (dataCenter3 != null && (room = DataCenterExtensionsKt.room(dataCenter3)) != null && (idStr = room.getIdStr()) != null) {
                str = idStr;
            }
            pairArr[1] = TuplesKt.to("room_id", str);
            pairArr[2] = TuplesKt.to("bubble_type", strLIZ);
            iLiveLoggerLIZLLL.sendLog("livesdk_guide_bubble_show", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        ((ReplayPlayListProvider) aLambdaS476S0200000_3.l1).LJIIIZ.setValue(Boolean.FALSE);
        NextLiveData<List<EpisodeGroup>> nextLiveData = ((ReplayPlayListProvider) aLambdaS476S0200000_3.l1).LIZLLL;
        List<EpisodeGroup> value = nextLiveData.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        InterfaceC18377071o interfaceC18377071o = (InterfaceC18377071o) aLambdaS476S0200000_3.l0;
        ReplayPlayListProvider replayPlayListProvider = (ReplayPlayListProvider) aLambdaS476S0200000_3.l1;
        ReplayListApi.GetSeriesReplayListResponse getSeriesReplayListResponse = (ReplayListApi.GetSeriesReplayListResponse) c12m5.LIZJ;
        List<SeriesReplayInfo> list = getSeriesReplayListResponse.b;
        if (list != null && !list.isEmpty()) {
            EpisodeGroup episodeGroup = new EpisodeGroup();
            episodeGroup.groupName = getSeriesReplayListResponse.c;
            episodeGroup.extra = getSeriesReplayListResponse.d;
            List<SeriesReplayInfo> list2 = getSeriesReplayListResponse.b;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    List list3 = ((SeriesReplayInfo) it.next()).b;
                    if (list3 != null) {
                        List<Episode> list4 = episodeGroup.episodes;
                        if (list4 == 0) {
                            episodeGroup.episodes = list3;
                        } else {
                            list4.addAll(list3);
                        }
                    }
                }
            }
            value.add(episodeGroup);
            replayPlayListProvider.LJIIJJI = true;
            ALogger.e("ReplayListDataProvider", "fetch series success");
        } else {
            if (interfaceC18377071o != null) {
                interfaceC18377071o.LIZ();
            }
            ALogger.e("ReplayListDataProvider", "fetch series none data------ tryloadingmore now");
        }
        nextLiveData.setValue(value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        boolean z;
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final LiveThumbProcessViewHolder liveThumbProcessViewHolder = (LiveThumbProcessViewHolder) aLambdaS476S0200000_3.l1;
        final boolean zBooleanValue = ((C1718006hL) aLambdaS476S0200000_3.l0).ll1().getValue().booleanValue();
        Animator animator = liveThumbProcessViewHolder.LJIIJJI;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = liveThumbProcessViewHolder.LJIIL;
        if (animator2 != null) {
            animator2.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        if (it.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(90L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(liveThumbProcessViewHolder, 37));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06yx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    PlayerSeekBar playerSeekBarLIZIZ = liveThumbProcessViewHolder.LIZIZ();
                    if (playerSeekBarLIZIZ != null) {
                        UtilityKotlinExtentionsKt.LJIL(playerSeekBarLIZIZ);
                    }
                }
            });
            liveThumbProcessViewHolder.LJIIJJI = valueAnimatorOfFloat;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(90L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(liveThumbProcessViewHolder, 38));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.06yv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    UtilityKotlinExtentionsKt.LJIL(liveThumbProcessViewHolder.LIZLLL());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    liveThumbProcessViewHolder.LIZLLL().setText(it);
                    UtilityKotlinExtentionsKt.LJIJI(liveThumbProcessViewHolder.LIZLLL());
                    View view = (View) liveThumbProcessViewHolder.LJIIIIZZ.getValue();
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view);
                    }
                    super.onAnimationEnd(animation);
                }
            });
            liveThumbProcessViewHolder.LJIIL = valueAnimatorOfFloat2;
            animatorSet.playSequentially(valueAnimatorOfFloat2, liveThumbProcessViewHolder.LJIIJJI);
            animatorSet.start();
            liveThumbProcessViewHolder.LJIILIIL = "title_empty";
        } else {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat3.setDuration(90L);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS191S0100000_3(liveThumbProcessViewHolder, 39));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.06yu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PlayerSeekBar playerSeekBarLIZIZ = liveThumbProcessViewHolder.LIZIZ();
                    if (playerSeekBarLIZIZ != null) {
                        UtilityKotlinExtentionsKt.LJIJI(playerSeekBarLIZIZ);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    PlayerSeekBar playerSeekBarLIZIZ;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    if (!Intrinsics.areEqual(liveThumbProcessViewHolder.LJIILIIL, "title_not_empty") && (playerSeekBarLIZIZ = liveThumbProcessViewHolder.LIZIZ()) != null) {
                        UtilityKotlinExtentionsKt.LJIL(playerSeekBarLIZIZ);
                    }
                }
            });
            liveThumbProcessViewHolder.LJIIJJI = valueAnimatorOfFloat3;
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat4.setDuration(90L);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS37S0110000_3(liveThumbProcessViewHolder, zBooleanValue, 3));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.06yw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    liveThumbProcessViewHolder.LIZLLL().setText(it);
                    UtilityKotlinExtentionsKt.LJIL(liveThumbProcessViewHolder.LIZLLL());
                    View view = (View) liveThumbProcessViewHolder.LJIIIIZZ.getValue();
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJJIFFI(view, zBooleanValue);
                    }
                }
            });
            liveThumbProcessViewHolder.LJIIL = valueAnimatorOfFloat4;
            animatorSet.playSequentially(liveThumbProcessViewHolder.LJIIJJI, valueAnimatorOfFloat4);
            animatorSet.start();
            liveThumbProcessViewHolder.LJIILIIL = "title_not_empty";
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        String userId;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Pair[] pairArr = new Pair[2];
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str2 = null;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            userId = currentUser.getUserId();
        } else {
            userId = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(userId));
        StartLiveViewModel startLiveViewModelZh = ((PreviewLiveRightBottomWidget) aLambdaS476S0200000_3.l1).zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str2 = value.sceneName;
        }
        String str3 = "";
        if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
            str = "video_live";
        } else if (!Intrinsics.areEqual(str2, "audio")) {
            str = "";
        } else {
            str = "voice_live";
        }
        pairArr[1] = TuplesKt.to("live_type", str);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        try {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS476S0200000_3.l0;
            String str4 = (String) objectRef.element;
            if (str4 != null) {
                Uri.Builder builderBuildUpon = Uri.parse(str4).buildUpon();
                for (Map.Entry entry : mapHashMapOf.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                Uri uriBuild = builderBuildUpon.build();
                T t2 = str3;
                if (uriBuild != null) {
                    String string = uriBuild.toString();
                    t2 = str3;
                    if (string != null) {
                        t2 = string;
                    }
                }
                objectRef.element = t2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.livepreview.PreviewLiveRightBottomWidget$onCreate$interactActionMap$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PreviewLiveRightBottomWidget", "lotterySchema parse error", e);
        }
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((PreviewLiveRightBottomWidget) aLambdaS476S0200000_3.l1).context, (String) ((Ref.ObjectRef) aLambdaS476S0200000_3.l0).element);
        }
        mapHashMapOf.put("event_page", "live_take_preview");
        mapHashMapOf.put("icon_type", "lottery");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_lottery_click", mapHashMapOf, new Object[0]);
        C1359905Du.LIZ("livesdk_takepage_preview_interaction_panel_icon_click", mapHashMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        boolean z;
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ThumbProcessViewHolder thumbProcessViewHolder = (ThumbProcessViewHolder) aLambdaS476S0200000_3.l1;
        int i = thumbProcessViewHolder.LJ;
        int i2 = 0;
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    TextView textViewLJI = thumbProcessViewHolder.LJI();
                    if (textViewLJI != null) {
                        if (it.length() <= 0) {
                            z2 = false;
                        }
                        TransmitHandler transmitHandler = com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LIZ;
                        if (!z2) {
                            i2 = 4;
                        }
                        textViewLJI.setVisibility(i2);
                    }
                    ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJI().setText(it);
                }
            } else {
                TextView textViewLJI2 = thumbProcessViewHolder.LJI();
                if (textViewLJI2 != null) {
                    if (it.length() <= 0) {
                        z2 = false;
                    }
                    TransmitHandler transmitHandler2 = com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LIZ;
                    if (!z2) {
                        i2 = 4;
                    }
                    textViewLJI2.setVisibility(i2);
                }
                ((ThumbProcessViewHolder) aLambdaS476S0200000_3.l1).LJI().setText(it);
            }
        } else {
            final boolean zBooleanValue = ((C1718006hL) aLambdaS476S0200000_3.l0).ll1().getValue().booleanValue();
            Animator animator = thumbProcessViewHolder.LJJIFFI;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = thumbProcessViewHolder.LJJII;
            if (animator2 != null) {
                animator2.cancel();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (it.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(90L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(thumbProcessViewHolder, 27));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06jX
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        ReplaySeekBar replaySeekBarLJ = thumbProcessViewHolder.LJ();
                        if (replaySeekBarLJ != null) {
                            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIZ(replaySeekBarLJ);
                        }
                    }
                });
                thumbProcessViewHolder.LJJIFFI = valueAnimatorOfFloat;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat2.setDuration(90L);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(thumbProcessViewHolder, 28));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.06jp
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIZ(thumbProcessViewHolder.LJI());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        thumbProcessViewHolder.LJI().setText(it);
                        com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJII(thumbProcessViewHolder.LJI());
                        View viewLJFF = thumbProcessViewHolder.LJFF();
                        if (viewLJFF != null) {
                            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJII(viewLJFF);
                        }
                        super.onAnimationEnd(animation);
                    }
                });
                thumbProcessViewHolder.LJJII = valueAnimatorOfFloat2;
                animatorSet.playSequentially(valueAnimatorOfFloat2, thumbProcessViewHolder.LJJIFFI);
                animatorSet.start();
                thumbProcessViewHolder.LJJIII = "title_empty";
            } else {
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat3.setDuration(90L);
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS191S0100000_3(thumbProcessViewHolder, 29));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.06jr
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ReplaySeekBar replaySeekBarLJ = thumbProcessViewHolder.LJ();
                        if (replaySeekBarLJ != null) {
                            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJII(replaySeekBarLJ);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        ReplaySeekBar replaySeekBarLJ;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        if (!Intrinsics.areEqual(thumbProcessViewHolder.LJJIII, "title_not_empty") && (replaySeekBarLJ = thumbProcessViewHolder.LJ()) != null) {
                            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIZ(replaySeekBarLJ);
                        }
                    }
                });
                thumbProcessViewHolder.LJJIFFI = valueAnimatorOfFloat3;
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setDuration(90L);
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS37S0110000_3(thumbProcessViewHolder, zBooleanValue, 2));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.06jq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        thumbProcessViewHolder.LJI().setText(it);
                        com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIZ(thumbProcessViewHolder.LJI());
                        View viewLJFF = thumbProcessViewHolder.LJFF();
                        if (viewLJFF != null) {
                            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIJ(viewLJFF, zBooleanValue);
                        }
                    }
                });
                thumbProcessViewHolder.LJJII = valueAnimatorOfFloat4;
                animatorSet.playSequentially(thumbProcessViewHolder.LJJIFFI, valueAnimatorOfFloat4);
                animatorSet.start();
                thumbProcessViewHolder.LJJIII = "title_not_empty";
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [X.06OH, X.06VF] */
    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) throws JSONException {
        Room value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        int iHashCode;
        InterfaceC1162204Zt<Room> room;
        Boolean bool = (Boolean) obj;
        VrModeAudienceTetris vrModeAudienceTetris = (VrModeAudienceTetris) aLambdaS476S0200000_3.l1;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        vrModeAudienceTetris.getClass();
        if (SettingKeyUtils.LJFF()) {
            VrUtils.LIZIZ(zBooleanValue, vrModeAudienceTetris.L, ((C1567205y7) vrModeAudienceTetris.LJJIJIIJI()).LIZIZ());
        }
        String str = null;
        boolean z = false;
        if (zBooleanValue) {
            final View view = vrModeAudienceTetris.B;
            if (view != null) {
                if (vrModeAudienceTetris.q == null) {
                    C06VG c06vg = new C06VG(vrModeAudienceTetris.LJJIJIIJI().LIZ, vrModeAudienceTetris.H, view, vrModeAudienceTetris.getDataCenter());
                    vrModeAudienceTetris.q = c06vg;
                    C1576005zX.LIZ(vrModeAudienceTetris.getDataCenter(), c06vg);
                }
                if (vrModeAudienceTetris.r == null) {
                    final C06VI c06vi = vrModeAudienceTetris.H;
                    final DataCenter dataCenter = vrModeAudienceTetris.getDataCenter();
                    ?? r7 = new C06OH(c06vi, view, dataCenter) { // from class: X.06VF
                        public final C06VI LIZ;
                        public final View LIZIZ;
                        public final DataCenter LIZJ;
                        public WeakReference<LiveVerticalViewPager> LIZLLL;
                        public WeakReference<GestureDetectLayout> LJ;
                        public float LJFF;
                        public float LJI;
                        public boolean LJII;
                        public final int LJIIIIZZ;
                        public boolean LJIIIZ;
                        public final Rect LJIIJ;
                        public final C06VR LJIIJJI;

                        @Override // X.C06OH
                        public final C06OM getConfig() {
                            return this.LJIIJJI;
                        }

                        @Override // X.C06OH
                        public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
                            Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                            return false;
                        }

                        public final ViewGroup LJFF(View view2) {
                            if (view2 instanceof LiveVerticalViewPager) {
                                return (ViewGroup) view2;
                            }
                            Object parent = view2.getParent();
                            if (parent instanceof View) {
                                return LJFF((View) parent);
                            }
                            return null;
                        }

                        public final boolean LJ(MotionEvent motionEvent) {
                            boolean z2;
                            InterfaceC1162704Zy<ArrayList<C06VK>> interfaceC1162704ZyJn1;
                            ArrayList<C06VK> value2;
                            C06VI c06vi2 = this.LIZ;
                            if (c06vi2 != null && c06vi2.JG()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z3 = !z2;
                            boolean z4 = !VrUtils.LJIIZILJ(this.LIZJ, false);
                            if (z3 && z4) {
                                return false;
                            }
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL == null || (interfaceC1162704ZyJn1 = roomContextLIZLLL.jn1()) == null || (value2 = interfaceC1162704ZyJn1.getValue()) == null) {
                                return true;
                            }
                            Iterator<C06VK> it = value2.iterator();
                            while (it.hasNext()) {
                                View view2 = it.next().LIZ.get();
                                if (view2 != null && view2.getVisibility() == 0) {
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                                    int i = iArr[0];
                                    Rect rect = new Rect(i, iArr[1], view2.getWidth() + i, iArr[1] + view2.getHeight());
                                    if (view2.getGlobalVisibleRect(new Rect()) && rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                        int id = view2.getId();
                                        if (id == R.id._42c_res_0x7f0ac91f) {
                                            return this.LJIIIZ;
                                        }
                                        if (id == R.id.nt__res_0x7f0a5caa) {
                                            return true;
                                        }
                                        return false;
                                    }
                                }
                            }
                            return true;
                        }

                        @Override // X.C06OH
                        public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
                            C1542005u3.LIZ(viewGroup, motionEvent);
                            return false;
                        }

                        @Override // X.C06OH
                        public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
                            boolean zLJ;
                            C06VI c06vi2;
                            C06VI c06vi3;
                            Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                            Intrinsics.checkNotNullParameter(ev, "ev");
                            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
                                zLJ = LJ(ev);
                                if (zLJ) {
                                }
                                return zLJ;
                            }
                            C06VI c06vi4 = this.LIZ;
                            if (c06vi4 != null && c06vi4.JG() && this.LJIIIZ && VrUtils.LJFF()) {
                                zLJ = true;
                            } else {
                                return false;
                            }
                            if (this.LJIIIZ && (c06vi2 = this.LIZ) != null && c06vi2.JG() && (c06vi3 = this.LIZ) != null) {
                                c06vi3.Uk(ev);
                            }
                            return zLJ;
                        }

                        @Override // X.C06OH
                        public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
                            C06VI c06vi2;
                            C06VI c06vi3;
                            LiveVerticalViewPager liveVerticalViewPager;
                            boolean zIsSubStream;
                            String str2;
                            String str3;
                            InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
                            SubStreamState subStreamState;
                            WeakReference<GestureDetectLayout> weakReference;
                            LiveVerticalViewPager liveVerticalViewPager2;
                            LiveVerticalViewPager liveVerticalViewPager3;
                            Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                            Intrinsics.checkNotNullParameter(ev, "ev");
                            float x = ev.getX();
                            float y = ev.getY();
                            int action = ev.getAction() & 255;
                            if (action != 0) {
                                if (action != 2) {
                                    if (action == 3) {
                                        this.LJII = false;
                                        this.LJIIIZ = false;
                                    }
                                } else {
                                    if (this.LJFF == Float.MIN_VALUE) {
                                        this.LJFF = x;
                                    }
                                    if (this.LJI == Float.MIN_VALUE) {
                                        this.LJI = y;
                                    }
                                    float f = y - this.LJI;
                                    float f2 = x - this.LJFF;
                                    if (this.LJIIIZ) {
                                        WeakReference<LiveVerticalViewPager> weakReference2 = this.LIZLLL;
                                        if (weakReference2 != null && (liveVerticalViewPager3 = weakReference2.get()) != null) {
                                            liveVerticalViewPager3.requestDisallowInterceptTouchEvent(true);
                                        }
                                        if (Math.abs(f) > this.LJIIIIZZ || Math.abs(f2) > this.LJIIIIZZ) {
                                            this.LJII = true;
                                        }
                                    } else {
                                        WeakReference<LiveVerticalViewPager> weakReference3 = this.LIZLLL;
                                        if (weakReference3 != null && (liveVerticalViewPager2 = weakReference3.get()) != null) {
                                            liveVerticalViewPager2.requestDisallowInterceptTouchEvent(false);
                                        }
                                    }
                                }
                            } else {
                                this.LJFF = ev.getX();
                                this.LJI = ev.getY();
                                this.LJII = false;
                                this.LJIIIZ = false;
                                WeakReference<LiveVerticalViewPager> weakReference4 = this.LIZLLL;
                                if (weakReference4 == null || weakReference4.get() == null) {
                                    ViewGroup viewGroupLJFF = LJFF(gestureDetectLayout);
                                    if (viewGroupLJFF instanceof LiveVerticalViewPager) {
                                        this.LIZLLL = new WeakReference<>(viewGroupLJFF);
                                    }
                                }
                                if ((gestureDetectLayout instanceof GestureDetectLayout) && ((weakReference = this.LJ) == null || weakReference.get() == null)) {
                                    this.LJ = new WeakReference<>(gestureDetectLayout);
                                }
                                float f3 = this.LJFF;
                                float f4 = this.LJI;
                                C0QIG.LIZ(gestureDetectLayout, this.LIZIZ, this.LJIIJ);
                                try {
                                    boolean zContains = this.LJIIJ.contains((int) f3, (int) f4);
                                    this.LJIIJ.setEmpty();
                                    this.LJIIIZ = zContains;
                                    if (zContains) {
                                        DataCenter dataCenter2 = this.LIZJ;
                                        Object obj2 = null;
                                        if (dataCenter2 != null) {
                                            obj2 = dataCenter2.get("cmd_current_sub_camera_state");
                                        }
                                        if ((obj2 instanceof SubStreamState) && (subStreamState = (SubStreamState) obj2) != null) {
                                            zIsSubStream = subStreamState.isSubStream();
                                        } else {
                                            zIsSubStream = false;
                                        }
                                        boolean z2 = !zIsSubStream;
                                        HashMap map = new HashMap();
                                        C059H.LIZ(this.LIZJ, map, true);
                                        map.put("vr_icon_type", "bearing");
                                        if (z2) {
                                            str2 = ProfileManager.VERSION;
                                        } else {
                                            str2 = "0";
                                        }
                                        map.put("is_original_vr", str2);
                                        C06VI c06vi4 = this.LIZ;
                                        if (c06vi4 != null && (interfaceC1162204ZtAw0 = c06vi4.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
                                            str3 = "on";
                                        } else {
                                            str3 = "off";
                                        }
                                        map.put("gyroscope_state", str3);
                                        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_toolbar_click", map, new Object[0]);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("是否点击了方向指示器：");
                                    sb.append(this.LJIIIZ);
                                    ALogger.d("behavior-VrDirectionIndicatorGestureBehavior", StringBuilderCache.release(sb));
                                    WeakReference<LiveVerticalViewPager> weakReference5 = this.LIZLLL;
                                    if (weakReference5 != null && (liveVerticalViewPager = weakReference5.get()) != null) {
                                        liveVerticalViewPager.requestDisallowInterceptTouchEvent(true);
                                    }
                                    if (this.LJIIIZ && (c06vi2 = this.LIZ) != null && c06vi2.JG() && (c06vi3 = this.LIZ) != null) {
                                        c06vi3.Uk(ev);
                                    }
                                } catch (Throwable th) {
                                    this.LJIIJ.setEmpty();
                                    throw th;
                                }
                            }
                            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
                                return LJ(ev);
                            }
                            C06VI c06vi5 = this.LIZ;
                            if (c06vi5 != null && c06vi5.JG() && this.LJII && VrUtils.LJFF()) {
                                return true;
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(view, "vrDirectionIndicator");
                            this.LIZ = c06vi;
                            this.LIZIZ = view;
                            this.LIZJ = dataCenter;
                            this.LJFF = Float.MIN_VALUE;
                            this.LJI = Float.MIN_VALUE;
                            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("touchSlop:");
                            sb.append(scaledTouchSlop);
                            ALogger.d("behavior-VrDirectionIndicatorGestureBehavior", StringBuilderCache.release(sb));
                            this.LJIIIIZZ = scaledTouchSlop;
                            this.LJIIJ = new Rect();
                            this.LJIIJJI = C06VR.LIZJ;
                        }
                    };
                    vrModeAudienceTetris.r = r7;
                    C1576005zX.LIZ(vrModeAudienceTetris.getDataCenter(), r7);
                }
            }
            C06WE.LIZ.LIZIZ(vrModeAudienceTetris.f6341t.getValue());
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(true, false));
            vrModeAudienceTetris.f6340O = true;
            vrModeAudienceTetris.N = System.currentTimeMillis();
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null) {
                ILivePlayerVRController.LLLLIIL.getClass();
                currentClient.vrWatchMode(1);
            }
        } else {
            C06VG c06vg2 = vrModeAudienceTetris.q;
            if (c06vg2 != null) {
                C1576005zX.LIZIZ(vrModeAudienceTetris.getDataCenter(), c06vg2);
            }
            vrModeAudienceTetris.q = null;
            C06VF c06vf = vrModeAudienceTetris.r;
            if (c06vf != null) {
                C1576005zX.LIZIZ(vrModeAudienceTetris.getDataCenter(), c06vf);
            }
            vrModeAudienceTetris.r = null;
            C06WE c06we = C06WE.LIZ;
            vrModeAudienceTetris.f6341t.getValue().getClass();
            c06we.LIZ(ClearScreenConst$InteractType.VR_MODE);
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, false));
            RecenterGuideView recenterGuideView = vrModeAudienceTetris.E;
            if (recenterGuideView != null) {
                recenterGuideView.LIZIZ();
            }
            vrModeAudienceTetris.LJJJJJ(1);
            vrModeAudienceTetris.f6340O = false;
        }
        RoomContext roomContext = vrModeAudienceTetris.G;
        if (roomContext != null && (room = roomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (LandscapePublicScreenUtils.isSpiltMode(false, value)) {
            RxBus.LIZJ().LIZ(new C1722006hz(zBooleanValue, str, 6));
        }
        if (VrUtils.LJIILLIIL(vrModeAudienceTetris.getDataCenter(), false)) {
            DataCenter dataCenter2 = vrModeAudienceTetris.getDataCenter();
            if (dataCenter2 != null) {
                iHashCode = dataCenter2.hashCode();
            } else {
                iHashCode = 0;
            }
            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(iHashCode));
            if (c1631206KdLIZ != null) {
                DataCenter dataCenter3 = vrModeAudienceTetris.getDataCenter();
                if (dataCenter3 != null && DataCenterExtensionsKt.isAnchor(dataCenter3, false)) {
                    z = true;
                }
                c1631206KdLIZ.LIZIZ(new C06EV(zBooleanValue, z));
            }
            RxBus.LIZJ().LIZ(new VrLandscapeEnterImmersedMode(zBooleanValue));
        }
        RoomContext roomContext2 = vrModeAudienceTetris.G;
        if (roomContext2 != null && (interfaceC1162204ZtKn1 = roomContext2.kn1()) != null) {
            interfaceC1162204ZtKn1.setValue(Boolean.valueOf(zBooleanValue));
        }
        DataCenter dataCenter4 = vrModeAudienceTetris.getDataCenter();
        if (dataCenter4 != null) {
            dataCenter4.lambda$put$1("cmd_vr_in_immersed_mode", Boolean.valueOf(zBooleanValue));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (zBooleanValue) {
                jSONObject.put("enter_vr_mode", true);
            } else {
                jSONObject.put("exit_vr_mode", true);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.vrm", "renvrmod1", "org/json/JSONException", ProfileManager.VERSION);
        }
        LiveTraceLogger.inst().LJIIL("LiveVRMonitor_live_play", jSONObject);
        if (bool.booleanValue() || ((C06VI) aLambdaS476S0200000_3.l0).aw0().getValue().booleanValue()) {
            ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).LJJJJLL();
        } else {
            ((VrModeAudienceTetris) aLambdaS476S0200000_3.l1).LJJJJJL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        Room room;
        String ownerUserIdString;
        String str;
        User owner;
        List list = (List) obj;
        ExtShareEnhancePanel extShareEnhancePanel = (ExtShareEnhancePanel) aLambdaS476S0200000_3.l1;
        extShareEnhancePanel.f = true;
        DouyinLoadingLayout douyinLoadingLayout = extShareEnhancePanel.d;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.LIZJ();
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && (!list.isEmpty())) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            String idStr = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1788006sd) next).LIZ, "share_to_story")) {
                if (next != null) {
                    ExtShareEnhancePanel extShareEnhancePanel2 = (ExtShareEnhancePanel) aLambdaS476S0200000_3.l1;
                    DataCenter dataCenter = (DataCenter) aLambdaS476S0200000_3.l0;
                    extShareEnhancePanel2.getClass();
                    if (dataCenter != null) {
                        room = (Room) dataCenter.get("data_room", (String) null);
                    } else {
                        room = null;
                    }
                    HashMap map = new HashMap();
                    if (room != null) {
                        ownerUserIdString = room.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    map.put("anchor_id", String.valueOf(ownerUserIdString));
                    if (room != null) {
                        idStr = room.getIdStr();
                    }
                    map.put("room_id", String.valueOf(idStr));
                    map.put("enter_from_merge", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge")));
                    map.put("enter_method", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_method")));
                    map.put("event_page", "live_detail");
                    map.put("request_page", "more");
                    if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map.put("is_fans", str);
                    C2359291HGy.LIZLLL().sendLog("livesdk_share_to_diary_show", map, new C274780Aj3(), Room.class);
                }
            }
        }
        if (arrayList.size() > 3) {
            View view = ((ExtShareEnhancePanel) aLambdaS476S0200000_3.l1).c;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = ((ExtShareEnhancePanel) aLambdaS476S0200000_3.l1).c;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view2);
            }
            ((ExtShareEnhancePanel) aLambdaS476S0200000_3.l1).getClass();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6da);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            arrayList.add(new C1787906sc("host_share_dialog", strLJJIII, Integer.valueOf(R.drawable.__res_0x7f08678b)));
        }
        C849740XEz c849740XEz = ((ExtShareEnhancePanel) aLambdaS476S0200000_3.l1).e;
        if (c849740XEz != null) {
            c849740XEz.a = arrayList;
            c849740XEz.notifyDataSetChanged();
        }
        ALogger.i("ExtShareEnhancePanel", "load success.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        long jLongValue;
        Boolean value;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in LiveVisibility, subscribe value is  ");
        sb.append(bool);
        ALogger.d("visibilityControlTag", StringBuilderCache.release(sb));
        LiveVisibilityControlWidget liveVisibilityControlWidget = (LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1;
        if (!liveVisibilityControlWidget.c) {
            liveVisibilityControlWidget.d = true;
        } else {
            Boolean bool2 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool, bool2) && !((C06YA) aLambdaS476S0200000_3.l0).gl1().getValue().booleanValue()) {
                LiveVisibilityControlWidget.Dh(((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).g);
                LiveVisibilityControlWidget.Dh(((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).h);
                LiveVisibilityControlWidget.Dh(((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).i);
                LiveVisibilityControlWidget.Dh(((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).j);
                ((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).Ch();
            }
            if (((C06YA) aLambdaS476S0200000_3.l0).bl1().getValue().longValue() != -1) {
                jLongValue = ((C06YA) aLambdaS476S0200000_3.l0).bl1().getValue().longValue();
                ((C06YA) aLambdaS476S0200000_3.l0).bl1().setValue(-1L);
            } else {
                jLongValue = 200;
            }
            final LiveVisibilityControlWidget liveVisibilityControlWidget2 = (LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1;
            Intrinsics.checkNotNull(bool);
            final boolean zBooleanValue = bool.booleanValue();
            if (liveVisibilityControlWidget2.isViewValid()) {
                String str2 = liveVisibilityControlWidget2.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" start changeInteractionVisibility to ");
                sb2.append(zBooleanValue);
                sb2.append(",lock state=");
                C06YA c06ya = liveVisibilityControlWidget2.p;
                if (c06ya != null && (interfaceC1162204ZtGl1 = c06ya.gl1()) != null) {
                    value = interfaceC1162204ZtGl1.getValue();
                } else {
                    value = null;
                }
                sb2.append(value);
                ALogger.d(str2, StringBuilderCache.release(sb2));
                ((ArrayList) liveVisibilityControlWidget2.v).clear();
                liveVisibilityControlWidget2.xh(zBooleanValue, jLongValue, liveVisibilityControlWidget2.e, false);
                liveVisibilityControlWidget2.vh(zBooleanValue, jLongValue, liveVisibilityControlWidget2.f, false);
                liveVisibilityControlWidget2.Bh(zBooleanValue, jLongValue, liveVisibilityControlWidget2.g, false);
                liveVisibilityControlWidget2.wh(zBooleanValue, jLongValue, liveVisibilityControlWidget2.h, false);
                liveVisibilityControlWidget2.zh(zBooleanValue, jLongValue, liveVisibilityControlWidget2.i, false);
                liveVisibilityControlWidget2.Ah(zBooleanValue, jLongValue, liveVisibilityControlWidget2.j, false);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(liveVisibilityControlWidget2.v);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06YJ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        InterfaceC1616790s4A interfaceC1616790s4A;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C06YA c06ya2 = liveVisibilityControlWidget2.p;
                        if (c06ya2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c06ya2.n.LIZ(c06ya2, C06YA.q[9])) != null) {
                            interfaceC1616790s4A.LIZ(Boolean.valueOf(zBooleanValue));
                        }
                        animatorSet.removeAllListeners();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        InterfaceC1616790s4A interfaceC1616790s4A;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C06YA c06ya2 = liveVisibilityControlWidget2.p;
                        if (c06ya2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c06ya2.n.LIZ(c06ya2, C06YA.q[9])) != null) {
                            interfaceC1616790s4A.LIZ(Boolean.valueOf(zBooleanValue));
                        }
                        animatorSet.removeAllListeners();
                    }
                });
                animatorSet.start();
                if (LiveAccessibilityHelper.LJIIIZ(liveVisibilityControlWidget2.context)) {
                    Context context = liveVisibilityControlWidget2.context;
                    if (zBooleanValue) {
                        str = "已显示播放控制栏";
                    } else {
                        str = "已隐藏播放控制栏";
                    }
                    LiveAccessibilityHelper.LJIILL(context, str);
                }
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                ((LiveVisibilityControlWidget) aLambdaS476S0200000_3.l1).Eh();
            }
            if (Intrinsics.areEqual(bool, bool2)) {
                C06YA c06ya2 = (C06YA) aLambdaS476S0200000_3.l0;
                ((InterfaceC1162304Zu) c06ya2.j.LIZ(c06ya2, C06YA.q[6])).setValue(bool2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        long jLongValue;
        Boolean value;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Boolean bool = (Boolean) obj;
        PlayerVisibilityControllerWidget playerVisibilityControllerWidget = (PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1;
        if (!playerVisibilityControllerWidget.c) {
            playerVisibilityControllerWidget.d = true;
        } else {
            Boolean bool2 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool, bool2) && !((C06YB) aLambdaS476S0200000_3.l0).fl1().getValue().booleanValue()) {
                C06YX.LIZ(((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).g);
                C06YX.LIZ(((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).h);
                C06YX.LIZ(((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).i);
                C06YX.LIZ(((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).j);
                ((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).Dh();
            }
            if (((C06YB) aLambdaS476S0200000_3.l0).al1().getValue().longValue() != -1) {
                jLongValue = ((C06YB) aLambdaS476S0200000_3.l0).al1().getValue().longValue();
                ((C06YB) aLambdaS476S0200000_3.l0).al1().setValue(-1L);
            } else {
                jLongValue = 300;
            }
            final PlayerVisibilityControllerWidget playerVisibilityControllerWidget2 = (PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1;
            Intrinsics.checkNotNull(bool);
            final boolean zBooleanValue = bool.booleanValue();
            if (playerVisibilityControllerWidget2.isViewValid()) {
                DataCenter dataCenter = playerVisibilityControllerWidget2.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                if (!com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                    if (zBooleanValue) {
                        playerVisibilityControllerWidget2.x = System.currentTimeMillis();
                        playerVisibilityControllerWidget2.w++;
                    } else if (playerVisibilityControllerWidget2.x != 0) {
                        playerVisibilityControllerWidget2.y += System.currentTimeMillis() - playerVisibilityControllerWidget2.x;
                        playerVisibilityControllerWidget2.x = 0L;
                    }
                }
                String str2 = playerVisibilityControllerWidget2.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" start changeInteractionVisibility to ");
                sb.append(zBooleanValue);
                sb.append(",lock state=");
                C06YB c06yb = playerVisibilityControllerWidget2.o;
                if (c06yb != null && (interfaceC1162204ZtFl1 = c06yb.fl1()) != null) {
                    value = interfaceC1162204ZtFl1.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                ALogger.d(str2, StringBuilderCache.release(sb));
                ((ArrayList) playerVisibilityControllerWidget2.u).clear();
                playerVisibilityControllerWidget2.zh(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.e, false);
                playerVisibilityControllerWidget2.wh(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.f, false);
                playerVisibilityControllerWidget2.Ch(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.g, false);
                playerVisibilityControllerWidget2.xh(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.h, false);
                playerVisibilityControllerWidget2.Ah(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.i, false);
                playerVisibilityControllerWidget2.Bh(zBooleanValue, jLongValue, playerVisibilityControllerWidget2.j, false);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(playerVisibilityControllerWidget2.u);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06YL
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C06YB c06yb2 = playerVisibilityControllerWidget2.o;
                        if (c06yb2 != null && (interfaceC1616790s4AZk1 = c06yb2.Zk1()) != null) {
                            interfaceC1616790s4AZk1.LIZ(Boolean.valueOf(zBooleanValue));
                        }
                        animatorSet.removeAllListeners();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C06YB c06yb2 = playerVisibilityControllerWidget2.o;
                        if (c06yb2 != null && (interfaceC1616790s4AZk1 = c06yb2.Zk1()) != null) {
                            interfaceC1616790s4AZk1.LIZ(Boolean.valueOf(zBooleanValue));
                        }
                        animatorSet.removeAllListeners();
                    }
                });
                animatorSet.start();
                if (LiveAccessibilityHelper.LJIIIZ(playerVisibilityControllerWidget2.context)) {
                    Context context = playerVisibilityControllerWidget2.context;
                    if (zBooleanValue) {
                        str = "已显示播放控制栏";
                    } else {
                        str = "已隐藏播放控制栏";
                    }
                    LiveAccessibilityHelper.LJIILL(context, str);
                }
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                ((PlayerVisibilityControllerWidget) aLambdaS476S0200000_3.l1).Fh();
            }
            if (Intrinsics.areEqual(bool, bool2)) {
                ((C06YB) aLambdaS476S0200000_3.l0).dl1().setValue(bool2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS476S0200000_3 aLambdaS476S0200000_3, Object obj) {
        C909620ZfZ c909620ZfZ;
        Object obj2;
        C909610ZfY c909610ZfY;
        C07U5 c07u5RL0;
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Long third;
        String strLJJIII;
        Integer value;
        ILivePlayerClient iLivePlayerClientInvoke;
        Map<String, String> liveStreamBaseInfo;
        C07OB roomContext;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value2;
        PaidLiveData paidLiveData;
        InterfaceC1162204Zt<Triple<Long, Long, Long>> interfaceC1162204ZtHl1;
        Triple<Long, Long, Long> value3;
        AbstractC909630Zfa it = (AbstractC909630Zfa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C07U7 c07u7 = (C07U7) aLambdaS476S0200000_3.l1;
        PaidSceneEnum paidSceneEnum = (PaidSceneEnum) aLambdaS476S0200000_3.l0;
        c07u7.getClass();
        Object obj3 = null;
        if ((it instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) it) != null) {
            PaidSceneState paidSceneState = (PaidSceneState) c909610ZfY.LIZJ;
            InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(c07u7.a).Pg(paidSceneEnum);
            if (interfaceC1910407TnPg != null) {
                c07u5RL0 = interfaceC1910407TnPg.RL0();
            } else {
                c07u5RL0 = null;
            }
            boolean z = false;
            if (paidSceneState.hasFullRight()) {
                i = 2;
            } else if (paidSceneState.hasBuyTicket() && !paidSceneState.hasFullRight()) {
                if (c07u5RL0 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c07u5RL0.j.LIZ(c07u5RL0, C07U5.y[8])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                    i = 3;
                } else {
                    i = 4;
                }
            } else if (paidSceneState.isTempWatchEnd()) {
                i = 1;
            } else {
                i = 0;
            }
            if (c07u5RL0 != null && (interfaceC1162204ZtHl1 = c07u5RL0.hl1()) != null && (value3 = interfaceC1162204ZtHl1.getValue()) != null) {
                third = value3.getThird();
            } else {
                third = null;
            }
            if (paidSceneState.hasBuyTicket()) {
                if (paidSceneEnum == PaidSceneEnum.SUBSCRIBE_ROOM) {
                    strLJJIII = "";
                } else if (c07u7.a.getPaidSceneViewEntry() == PaidSceneViewEntry.FEED_PREVIEW && (roomContext = c07u7.a.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value2 = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value2.paidLiveData) != null && paidLiveData.viewRight == 9) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a991);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a990);
                }
            } else if (paidSceneState.isTempWatchEnd()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9b4);
            } else if (third != null && third.longValue() != -1) {
                if (third.longValue() <= 0) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9b4);
                } else {
                    long jLongValue = third.longValue();
                    long j = 60;
                    String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((jLongValue / j) % j), Long.valueOf(jLongValue % j)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    strLJJIII = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a9b5, str);
                }
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9b6);
            }
            c07u7.LIZ("onTransition for " + paidSceneEnum + ", curState = " + i + ", remainTime = " + third + ", assetStr = " + strLJJIII);
            if (third != null && third.longValue() < 0) {
                third = 0L;
                c07u7.LIZ("adjust remain time to 0 ");
            }
            PaidLiveCallback paidLiveCallback = c07u7.b;
            if (paidLiveCallback != null) {
                if (LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LJFF() && (value = new SSettingKey<Integer>() { // from class: X.07U6
                }.getValue()) != null && value.intValue() == 1) {
                    Function0<ILivePlayerClient> playerClient = c07u7.a.getPaidScopeDataProvider().getPlayerClient();
                    if (playerClient != null) {
                        iLivePlayerClientInvoke = playerClient.invoke();
                    } else {
                        iLivePlayerClientInvoke = null;
                    }
                    if (iLivePlayerClientInvoke != null && (liveStreamBaseInfo = iLivePlayerClientInvoke.getLiveStreamBaseInfo()) != null) {
                        obj3 = liveStreamBaseInfo.get("enable_off_screen_render");
                    }
                    if (Intrinsics.areEqual(obj3, "yes")) {
                        z = true;
                    }
                }
                paidLiveCallback.LIZ(i, third, strLJJIII, !z);
            }
        } else {
            if (it instanceof C909620ZfZ) {
                c909620ZfZ = (C909620ZfZ) it;
            } else {
                c909620ZfZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStateTransition, InValid transition from: ");
            if (c909620ZfZ != null) {
                obj2 = c909620ZfZ.LIZ;
            } else {
                obj2 = null;
            }
            sb.append(obj2);
            sb.append(",event: ");
            if (c909620ZfZ != null) {
                obj3 = c909620ZfZ.LIZIZ;
            }
            sb.append(obj3);
            c07u7.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ScreenShotShareDialog screenShotShareDialog, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = screenShotShareDialog;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(ReplayPlayListProvider replayPlayListProvider, InterfaceC18377071o interfaceC18377071o, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayPlayListProvider;
        this.l0 = interfaceC18377071o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LiveVisibilityControlWidget liveVisibilityControlWidget, C06YA c06ya, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveVisibilityControlWidget;
        this.l0 = c06ya;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(LiveRoomMetrics liveRoomMetrics, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveRoomMetrics;
        this.l0 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(A11yInteractionShowDescriptor.A11yInteractionTetris a11yInteractionTetris, MiddlewareRoomContext middlewareRoomContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = a11yInteractionTetris;
        this.l0 = middlewareRoomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS476S0200000_3(Function1 function1, Function1<? super String, Unit> function12, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(UserInfoDataSource userInfoDataSource, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = userInfoDataSource;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS476S0200000_3(PlayerRecResolutionTips playerRecResolutionTips, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = playerRecResolutionTips;
        this.l0 = context;
    }
}
